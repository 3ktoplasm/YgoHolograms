package com.ektoplasm.ygoholograms.resources;

import com.ektoplasm.ygoholograms.Config;
import com.ektoplasm.ygoholograms.YgoHolograms;
import com.google.common.io.Files;
import com.google.gson.*;
import de.cas_ual_ty.ydm.YDM;
import de.cas_ual_ty.ydm.YdmDatabase;
import de.cas_ual_ty.ydm.card.CardHolder;
import de.cas_ual_ty.ydm.card.properties.Properties;
import de.cas_ual_ty.ydm.clientutil.ClientProxy;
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
import java.net.URL;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Class that manages local files for hologram models.
 */

public class LocalHologramFiles {
    public static File rootFolder;
    public static File mainFolder;
    public static File cardTexturesFolder;
    public static File monsterAnimationsFolder;
    public static File monsterGeoFolder;
    public static File monsterTexturesFolder;
    public static ImageHandler.ImageList CARD_TEXTURES_LIST = new ImageHandler.ImageList();

    public static JsonObject localModelsDbInfo = null;
    public static int localModelsVersionIteration = Integer.MIN_VALUE;
    public static String localModelsVersionId = null;

    public static JsonObject remoteModelsDbInfo = null;
    public static int remoteModelsVersionIteration = Integer.MIN_VALUE;
    public static String remoteModelsVersionId = null;
    public static String remoteDownloadLink = null;

    public static boolean initialisedFolders = false;

    public static void initFolders() {
        rootFolder = new File("yh_resources");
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
                    jsonInfos.addProperty("description", "Runtime resources for Ygo Holograms");
                    JsonObject packJson = new JsonObject();
                    packJson.add("pack", jsonInfos);
                    fw.write(packJson.toString());
                    fw.flush();
                    fw.close();
                    YgoHolograms.log("Created pack.mcmeta");
                } else {
                    YgoHolograms.log("pack.mcmeta file could not be created");
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to create pack.mcmeta", e);
            }
        }

        initialisedFolders = true;
    }

    public static File getCardTextureFile(CardHolder holder) {
        return new File(cardTexturesFolder, holder.getImageName() + ".png");
    }

    public static File getCardTextureFile(Properties card, byte imageIndex) {
        return new File(cardTexturesFolder, card.getImageName(imageIndex) + ".png");
    }

    public static ResourceLocation getEmptyTextureLocation() {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID, "textures/card_layout/empty_card.png");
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

    private static boolean readLocalModelsInfo() {
        try {
            File version = new File(rootFolder, "models_db.json");
            if (!version.exists()) {
                YgoHolograms.log("Local models_db.json file does not exist: " + version.getAbsolutePath());
                return false;
            }

            YgoHolograms.log("Reading local models_db.json file: " + version.getAbsolutePath());
            localModelsDbInfo = YdmIOUtil.parseJsonFile(version).getAsJsonObject();
            localModelsVersionIteration = localModelsDbInfo.get("version_iteration").getAsInt();
            localModelsVersionId = localModelsDbInfo.get("id").getAsString();
            return true;
        } catch (IOException e) {
            YgoHolograms.log("Cannot read local models_db.json file.");
            e.printStackTrace();
        } catch (JsonParseException e) {
            YgoHolograms.log("Cannot parse local models_db.json file.");
            e.printStackTrace();
        }

        return false;
    }

    private static boolean readRemoteModelsInfo() {
        try {
            YgoHolograms.log("Reading remote models_db.json file: " + Config.modelsDbSourceUrl);
            URL url = new URL(Config.modelsDbSourceUrl);

            try (InputStream in = YdmIOUtil.urlInputStream(url)) {
                remoteModelsDbInfo = YdmIOUtil.parseJsonFile(new InputStreamReader(in)).getAsJsonObject();
                remoteModelsVersionIteration = remoteModelsDbInfo.get("version_iteration").getAsInt();
                remoteDownloadLink = remoteModelsDbInfo.get("download_link").getAsString();
                remoteModelsVersionId = remoteModelsDbInfo.get("id").getAsString();
            }

            return true;
        } catch (IOException e) {
            YgoHolograms.log("Cannot read remote models_db.json file. Staying on current database...");
            e.printStackTrace();
        } catch (NullPointerException | JsonParseException e) {
            YgoHolograms.log("Cannot parse remote models_db.json file. Staying on current database...");
            ((RuntimeException)e).printStackTrace();
        }

        return false;
    }

    public static void deleteRecursivelyIfExistant(File file) {
        if (file.exists()) {
            YdmIOUtil.deleteRecursively(file);
        }
    }

    public static void moveSpecificDescendantFile(File from, File to) {
        YdmIOUtil.doForDeepSearched(from, (file) -> file.getName().equals(to.getName()), (file) ->
        {
            try
            {
                Files.move(file, to);
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        });
    }

    // The code of the following method is largely based on YdmDatabase.downloadDatabase() from YDM.
    public static void downloadModelsDatabase() throws IOException
    {
        YgoHolograms.log("Downloading models database from " + remoteDownloadLink);

        // remove models folders and contents
        deleteRecursivelyIfExistant(monsterTexturesFolder);
        deleteRecursivelyIfExistant(monsterGeoFolder);
        deleteRecursivelyIfExistant(monsterAnimationsFolder);

        URL url = new URL(remoteDownloadLink);

        // archive containing the files
        File zip = new File("ygo_holograms_temp.zip");
        if(zip.exists())
        {
            zip.delete();
        }

        // archive to unpack to
        File temp = new File("ygo_holograms_temp");
        if(temp.exists())
        {
            temp.delete();
        }
        temp.mkdir();

        // download the zipped db
        YdmIOUtil.downloadFile(url, zip);

        // --- zip unpack ---

        ZipInputStream zipIn = new ZipInputStream(new FileInputStream(zip));
        ZipEntry entry = zipIn.getNextEntry();

        byte[] buffer = new byte[1024];

        File currentFile;
        FileOutputStream zipOut;
        int length;

        while(entry != null)
        {
            currentFile = new File(temp, entry.getName());

            if(entry.isDirectory())
            {
                currentFile.mkdir();
            }
            else
            {
                zipOut = new FileOutputStream(currentFile);

                while((length = zipIn.read(buffer)) > 0)
                {
                    zipOut.write(buffer, 0, length);
                }

                zipOut.close();
            }

            entry = zipIn.getNextEntry();
        }

        zipIn.closeEntry();
        zipIn.close();

        zip.delete();

        // --- zip unpack end ---

        // now move the files out
        moveSpecificDescendantFile(temp, monsterTexturesFolder);
        moveSpecificDescendantFile(temp, monsterGeoFolder);
        moveSpecificDescendantFile(temp, monsterAnimationsFolder);

        // now delete temp folder
        YdmIOUtil.deleteRecursively(temp);

        //finally recreate the db.json file
        File modelsDbFile = new File(rootFolder, "models_db.json");
        try {
            if (modelsDbFile.exists() || (!modelsDbFile.exists() && modelsDbFile.createNewFile())) {
                FileWriter fw = new FileWriter(modelsDbFile);
                YdmIOUtil.GSON.toJson(remoteModelsDbInfo, fw);
                fw.flush();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        YgoHolograms.log("Finished downloading models database!");
    }

    public static void init() {
        if (!initialisedFolders) {
            initFolders();
        }
        if (Config.useMonsterModels) {
            // Check if models are up to date
            boolean readLocalModelsInfo = readLocalModelsInfo();
            boolean readRemoteModelsInfo = readRemoteModelsInfo();
            if (readRemoteModelsInfo && (!readLocalModelsInfo ||
                    localModelsVersionIteration < remoteModelsVersionIteration ||
                    !localModelsVersionId.equals(remoteModelsVersionId))) {
                try
                {
                    downloadModelsDatabase();
                }
                catch(IOException e)
                {
                    YgoHolograms.log("Failed downloading models database.");
                    e.printStackTrace();
                    return;
                }
            } else {
                YgoHolograms.log("Models database already up to date.");
            }
        }

        if (Config.useSpecCardTextures) {
            try {
                List<CardHolder> missingCardTextures = getMissingCardTextures();
                setExistingRawImagesToFinished(); // Elements of ImageHandler.RAW_IMAGE_LIST are not set to Finished if everything had already been downloaded
                if (missingCardTextures.isEmpty()) {
                    YgoHolograms.log("No missing card textures!");
                } else {
                    YgoHolograms.log("Still missing " + missingCardTextures.size() + " card textures. Generation in progress...");
                    generateCardTextures(missingCardTextures);
                }
            } catch (Exception e) {
                YgoHolograms.log("Failed checking missing card textures.");
                e.printStackTrace();
            }
        }
    }
}
