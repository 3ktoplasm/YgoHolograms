package com.ektoplasm.ygoholograms.clientutil;

import com.ektoplasm.ygoholograms.Config;
import com.ektoplasm.ygoholograms.YGOHolograms;
import com.google.gson.*;
import de.cas_ual_ty.ydm.YDM;
import de.cas_ual_ty.ydm.YdmDatabase;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.Properties;
import de.cas_ual_ty.ydm.clientutil.ClientTask;
import de.cas_ual_ty.ydm.clientutil.ImageHandler;
import de.cas_ual_ty.ydm.task.Task;
import de.cas_ual_ty.ydm.task.TaskPriority;
import de.cas_ual_ty.ydm.task.TaskQueue;
import de.cas_ual_ty.ydm.util.YdmIOUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Class that manages local files for hologram models.
 */

public class LocalResourceFiles {
    public static File rootFolder;
    public static File mainFolder;
    public static File cardTexturesFolder;
    public static File monsterAnimationsFolder;
    public static File monsterGeoFolder;
    public static File monsterTexturesFolder;
    public static ImageHandler.ImageList CARD_TEXTURES_LIST = new ImageHandler.ImageList();
    public static ImageHandler.ImageList MONSTER_FILES_LIST = new ImageHandler.ImageList();

    public static String modelsDbUrl;

    public static JsonObject localYdmDbInfo = null;
    public static int localYdmVersionIteration = Integer.MIN_VALUE;
    public static String localYdmVersionId = null;

    public static JsonObject localCardsDbInfo = null;
    public static int localCardsVersionIteration = Integer.MIN_VALUE;
    public static String localCardsVersionId = null;

    public static JsonObject localModelsDbInfo = null;
    public static int localModelsVersionIteration = Integer.MIN_VALUE;
    public static String localModelsVersionId = null;

    public static JsonObject remoteModelsDbInfo = null;
    public static int remoteModelsVersionIteration = Integer.MIN_VALUE;
    public static String remoteModelsVersionId = null;

    public static boolean initialisedFolders = false;

    public static void initFolders() {
        rootFolder = new File("ygoh_resources");
        YdmIOUtil.createDirIfNonExistant(rootFolder);
        File assetsFolder = new File(rootFolder, "assets");
        YdmIOUtil.createDirIfNonExistant(assetsFolder);
        mainFolder = new File(assetsFolder, "ygoholograms");
        YdmIOUtil.createDirIfNonExistant(mainFolder);

        cardTexturesFolder = new File(mainFolder, "card_textures");
        YdmIOUtil.createDirIfNonExistant(cardTexturesFolder);
        monsterAnimationsFolder = new File(mainFolder, "animations");
        YdmIOUtil.createDirIfNonExistant(monsterAnimationsFolder);
        monsterGeoFolder = new File(mainFolder, "geo");
        YdmIOUtil.createDirIfNonExistant(monsterGeoFolder);
        monsterTexturesFolder = new File(mainFolder, "textures");
        YdmIOUtil.createDirIfNonExistant(monsterTexturesFolder);

        // Create pack.mcmeta file if non-existent
        File metaFile = new File(rootFolder, "pack.mcmeta");
        if (!metaFile.exists()) {
            try {
                if (metaFile.createNewFile()) {
                    FileWriter fw = new FileWriter(metaFile);
                    JsonObject jsonInfos = new JsonObject();
                    jsonInfos.addProperty("pack_format", 9);
                    jsonInfos.addProperty("description", "Runtime resources for YGO Holograms");
                    JsonObject packJson = new JsonObject();
                    packJson.add("pack", jsonInfos);
                    fw.write(packJson.toString());
                    fw.flush();
                    fw.close();
                    YGOHolograms.log("Created pack.mcmeta");
                } else {
                    YGOHolograms.log("pack.mcmeta file could not be created");
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to create pack.mcmeta", e);
            }
        }

        initialisedFolders = true;
    }

    public static String getRepoTreeJson() throws Exception {
        String url = "https://api.github.com/repos/" + Config.modelsDbRepo + "/git/trees/" + Config.modelsDbBranch + "?recursive=1";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/vnd.github.v3+json")
                .build();

        HttpResponse<String> response =
                HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException("GitHub API error: " + response.statusCode());
        }

        return response.body();
    }

    public static List<String> getMissingMonsterFiles() {
        try {
            String json = getRepoTreeJson();
            JsonObject root = JsonParser.parseString(json).getAsJsonObject();
            JsonArray tree = root.getAsJsonArray("tree");

            List<String> paths = new ArrayList<>();

            for (JsonElement el : tree) {
                JsonObject obj = el.getAsJsonObject();

                if (!"blob".equals(obj.get("type").getAsString()))
                    continue;

                String path = obj.get("path").getAsString();

                if (path.startsWith("animations") || path.startsWith("geo") || path.startsWith("textures")) {
                    File file = new File(mainFolder, path);
                    if (!file.exists()) {
                        paths.add(path);
                    }
                }
            }

            return paths;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static Task makeMissingMonsterFileTask(String path, File targetFile) {
        if(MONSTER_FILES_LIST.isFinished(path) ||
                MONSTER_FILES_LIST.isInProgress(path) ||
                MONSTER_FILES_LIST.isFailed(path))
        {
            return null;
        }

        boolean exists = targetFile.exists();

        if(exists)
        {
            MONSTER_FILES_LIST.setImmediateFinished(path);
            return null;
        }

        MONSTER_FILES_LIST.setInProgress(path);

        Task task = new ClientTask(TaskPriority.IMG_DOWNLOAD, () ->
        {
            try
            {
                URL url = new URL(modelsDbUrl + path);
                YdmIOUtil.downloadFile(url, targetFile);
                MONSTER_FILES_LIST.setFinished(path);
            }
            catch(IOException e)
            {
                e.printStackTrace();
                MONSTER_FILES_LIST.setFailed(path);
            }
        })
                .setCancelable(() -> !MONSTER_FILES_LIST.isInProgress(path))
                .setOnCancel(() -> MONSTER_FILES_LIST.unInProgress(path));

        return task;
    }

    public static void downloadMonsterFiles(List<String> paths) {
        for (String path : paths) {
            Task t = makeMissingMonsterFileTask(path, new File(mainFolder, path));
            if (t != null) {
                TaskQueue.addTask(t);
            }
        }
    }

    public static File getCardTextureFile(CardHolder holder) {
        return new File(cardTexturesFolder, holder.getImageName() + ".png");
    }

    public static File getCardTextureFile(Properties card, byte imageIndex) {
        return new File(cardTexturesFolder, card.getImageName(imageIndex) + ".png");
    }

    public static ResourceLocation getEmptyTextureLocation() {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID, "textures/card/layout/empty_card.png");
    }

    public static List<CardHolder> getMissingCardTextures() {
        List<CardHolder> list = new LinkedList<>();

        YdmDatabase.forAllCardVariants((card, imageIndex) ->
        {
            if(!card.getIsHardcoded() && !getCardTextureFile(card, imageIndex).exists())
            {
                list.add(new CardHolder(card, imageIndex, null, null));
            }
        });

        return list;
    }

    public static void setExistingRawImagesToFinished() {
        YdmDatabase.forAllCardVariants((card, imageIndex) -> {
            if (ImageHandler.getRawCardImageFile(card.getImageName(imageIndex)).exists()) {
                ImageHandler.RAW_IMAGE_LIST.setImmediateFinished(card.getImageName(imageIndex));
            }
        });
    }

    public static void makeTexture(File rawImage, File texture) throws IOException {
        ResourceLocation resource = getEmptyTextureLocation();
        BufferedImage emptyTextureBI = ImageIO.read(Minecraft.getInstance().getResourceManager().getResource(resource).orElseThrow().open());
        BufferedImage rawImageBI = ImageIO.read(rawImage);
        BufferedImage textureBI = new BufferedImage(emptyTextureBI.getWidth(), emptyTextureBI.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = textureBI.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(emptyTextureBI, 0, 0, null);
        g.drawImage(rawImageBI, 0, 0, 30, 44, null);
        g.dispose();
        ImageIO.write(textureBI, "png", texture);
    }

    public static Task makeMissingTextureTask(String imageName, File rawImage, File texture) {
        if(CARD_TEXTURES_LIST.isFinished(imageName) ||
                CARD_TEXTURES_LIST.isInProgress(imageName) ||
                CARD_TEXTURES_LIST.isFailed(imageName))
        {
            return null;
        }

        boolean exists = texture.exists();

        if(exists)
        {
            CARD_TEXTURES_LIST.setImmediateFinished(imageName);
            return null;
        }

        CARD_TEXTURES_LIST.setInProgress(imageName);

        Task task = new ClientTask(TaskPriority.IMG_ADJUSTMENT, () ->
        {
            try
            {
                makeTexture(rawImage, texture);
                CARD_TEXTURES_LIST.setFinished(imageName);
            }
            catch(IOException e)
            {
                e.printStackTrace();
                CARD_TEXTURES_LIST.setFailed(imageName);
            }
        })
                .setDependency(() -> ImageHandler.RAW_IMAGE_LIST.isFinished(imageName))
                .setCancelable(() -> ImageHandler.RAW_IMAGE_LIST.isFailed(imageName) ||
                        (!ImageHandler.RAW_IMAGE_LIST.isFinished(imageName) && !ImageHandler.RAW_IMAGE_LIST.isInProgress(imageName)))
                .setOnCancel(() -> CARD_TEXTURES_LIST.unInProgress(imageName));

        return task;
    }

    public static void generateCardTextures(List<CardHolder> list) {
        for (CardHolder card : list) {
            Task t = makeMissingTextureTask(card.getImageName(), ImageHandler.getRawCardImageFile(card.getImageName()), getCardTextureFile(card));
            if (t != null) {
                TaskQueue.addTask(t);
            }
        }
    }
    private static boolean readLocalYdmVersion() {
        try {
            File version = new File(YDM.mainFolder, "db.json");
            if (!version.exists()) {
                YDM.log("Local db.json file does not exist: " + version.getAbsolutePath());
                return false;
            }

            YDM.log("Reading local db.json file: " + version.getAbsolutePath());
            localYdmDbInfo = YdmIOUtil.parseJsonFile(version).getAsJsonObject();
            localYdmVersionIteration = localYdmDbInfo.get("version_iteration").getAsInt();
            localYdmVersionId = localYdmDbInfo.get("id").getAsString();
            return true;
        } catch (IOException e) {
            YDM.log("Cannot read local db.json file.");
            e.printStackTrace();
        } catch (JsonParseException e) {
            YDM.log("Cannot parse local db.json file.");
            e.printStackTrace();
        }

        return false;
    }

    private static boolean readLocalCardsVersion() {
        try {
            File version = new File(rootFolder, "cards_db.json");
            if (!version.exists()) {
                YGOHolograms.log("Local cards_db.json file does not exist: " + version.getAbsolutePath());
                return false;
            }

            YGOHolograms.log("Reading local cards_db.json file: " + version.getAbsolutePath());
            localCardsDbInfo = YdmIOUtil.parseJsonFile(version).getAsJsonObject();
            localCardsVersionIteration = localCardsDbInfo.get("version_iteration").getAsInt();
            localCardsVersionId = localCardsDbInfo.get("id").getAsString();
            return true;
        } catch (IOException e) {
            YGOHolograms.log("Cannot read local cards_db.json file.");
            e.printStackTrace();
        } catch (JsonParseException e) {
            YGOHolograms.log("Cannot parse local cards_db.json file.");
            e.printStackTrace();
        }

        return false;
    }

    private static boolean readLocalModelsVersion() {
        try {
            File version = new File(rootFolder, "models_db.json");
            if (!version.exists()) {
                YGOHolograms.log("Local models_db.json file does not exist: " + version.getAbsolutePath());
                return false;
            }

            YGOHolograms.log("Reading local models_db.json file: " + version.getAbsolutePath());
            localModelsDbInfo = YdmIOUtil.parseJsonFile(version).getAsJsonObject();
            localModelsVersionIteration = localModelsDbInfo.get("version_iteration").getAsInt();
            localModelsVersionId = localModelsDbInfo.get("id").getAsString();
            return true;
        } catch (IOException e) {
            YGOHolograms.log("Cannot read local models_db.json file.");
            e.printStackTrace();
        } catch (JsonParseException e) {
            YGOHolograms.log("Cannot parse local models_db.json file.");
            e.printStackTrace();
        }

        return false;
    }

    private static boolean readRemoteModelsVersion() {
        try {
            YGOHolograms.log("Reading remote models_db.json file");
            URL url = new URL(modelsDbUrl + "models_db.json");

            try (InputStream in = YdmIOUtil.urlInputStream(url)) {
                remoteModelsDbInfo = YdmIOUtil.parseJsonFile(new InputStreamReader(in)).getAsJsonObject();
                remoteModelsVersionIteration = remoteModelsDbInfo.get("version_iteration").getAsInt();
                remoteModelsVersionId = remoteModelsDbInfo.get("id").getAsString();
            }

            return true;
        } catch (IOException e) {
            YDM.log("Cannot read remote models_db.json file. Staying on current database...");
            e.printStackTrace();
        } catch (NullPointerException | JsonParseException e) {
            YDM.log("Cannot parse remote models_db.json file. Staying on current database...");
            ((RuntimeException)e).printStackTrace();
        }

        return false;
    }

    public static void init() {
        if (!initialisedFolders) {
            initFolders();
        }
//        // Check if card_textures is up to date
//        boolean readYdm = readLocalYdmVersion();
//        boolean readCards = readLocalCardsVersion();
//        if (!(readYdm && readCards && localCardsVersionIteration >= localYdmVersionIteration && localCardsVersionId.equals(localYdmVersionId))) {
//            // Remove all existing card textures
//            YdmIOUtil.deleteRecursively(cardTexturesFolder);
//            YdmIOUtil.createDirIfNonExistant(cardTexturesFolder);
//            // Update cards_db.json
//            if (readYdm) {
//                File cardsDbFile = new File(rootFolder, "cards_db.json");
//                try {
//                    if (cardsDbFile.exists() || (!cardsDbFile.exists() && cardsDbFile.createNewFile())) {
//                        FileWriter fw = new FileWriter(cardsDbFile);
//                        fw.write(localYdmDbInfo.toString());
//                        fw.flush();
//                        fw.close();
//                    }
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }
        if (Config.useMonsterModels) {
            // Check if models are up to date
            modelsDbUrl = "https://raw.githubusercontent.com/" + Config.modelsDbRepo + "/" + Config.modelsDbBranch + "/";
            boolean readModels = readLocalModelsVersion();
            boolean readRemoteModels = readRemoteModelsVersion();
            if (!(readModels && readRemoteModels && localModelsVersionIteration >= remoteModelsVersionIteration && localModelsVersionId.equals(remoteModelsVersionId))) {
                // Remove all existing models
                YdmIOUtil.deleteRecursively(monsterTexturesFolder);
                YdmIOUtil.createDirIfNonExistant(monsterTexturesFolder);
                YdmIOUtil.deleteRecursively(monsterGeoFolder);
                YdmIOUtil.createDirIfNonExistant(monsterGeoFolder);
                YdmIOUtil.deleteRecursively(monsterAnimationsFolder);
                YdmIOUtil.createDirIfNonExistant(monsterAnimationsFolder);
                // Update models_db.json
                if (readRemoteModels) {
                    File modelsDbFile = new File(rootFolder, "models_db.json");
                    try {
                        if (modelsDbFile.exists() || (!modelsDbFile.exists() && modelsDbFile.createNewFile())) {
                            FileWriter fw = new FileWriter(modelsDbFile);
                            fw.write(remoteModelsDbInfo.toString());
                            fw.flush();
                            fw.close();
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            try {
                List<String> missingMonsterFiles = getMissingMonsterFiles();
                if (missingMonsterFiles.isEmpty()) {
                    YGOHolograms.log("No missing monster models!");
                } else {
                    YGOHolograms.log("Still missing " + missingMonsterFiles.size() + " files for monster models. Downloading in progress...");
                    downloadMonsterFiles(missingMonsterFiles);
                }
            } catch (Exception e) {
                YGOHolograms.log("Failed checking missing monster models!");
                e.printStackTrace();
            }
        }

        if (Config.useSpecCardTextures) {
            try {
                List<CardHolder> missingCardTextures = getMissingCardTextures();
                setExistingRawImagesToFinished(); // Elements of ImageHandler.RAW_IMAGE_LIST are not set to Finished if everything had already been downloaded
                if (missingCardTextures.isEmpty()) {
                    YGOHolograms.log("No missing card textures!");
                } else {
                    YGOHolograms.log("Still missing " + missingCardTextures.size() + " card textures. Generation in progress...");
                    generateCardTextures(missingCardTextures);
                }
            } catch (Exception e) {
                YGOHolograms.log("Failed checking missing card textures!");
                e.printStackTrace();
            }
        }
    }
}
