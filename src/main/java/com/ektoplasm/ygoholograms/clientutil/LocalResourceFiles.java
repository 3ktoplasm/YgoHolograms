package com.ektoplasm.ygoholograms.clientutil;

import com.ektoplasm.ygoholograms.YGOHolograms;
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

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class LocalResourceFiles {
    public static File mainFolder;
    public static File cardTexturesFolder;
    public static File monsterModelsFolder;
    public static File monsterAnimationsFoler;
    public static File monsterGeoFolder;
    public static File monsterTexturesFolder;
    public static ImageHandler.ImageList TEXTURE_LIST = new ImageHandler.ImageList();

    public static void initFolders() {
        mainFolder = new File("ygoh_resources");
        YdmIOUtil.createDirIfNonExistant(mainFolder);
        cardTexturesFolder = new File(mainFolder, "card_textures");
        YdmIOUtil.createDirIfNonExistant(cardTexturesFolder);

        monsterModelsFolder = new File(mainFolder, "monster_models");
        YdmIOUtil.createDirIfNonExistant(monsterModelsFolder);
        monsterAnimationsFoler = new File(monsterModelsFolder, "animations");
        YdmIOUtil.createDirIfNonExistant(monsterAnimationsFoler);
        monsterGeoFolder = new File(monsterModelsFolder, "geo");
        YdmIOUtil.createDirIfNonExistant(monsterGeoFolder);
        monsterTexturesFolder = new File(monsterModelsFolder, "textures");
        YdmIOUtil.createDirIfNonExistant(monsterTexturesFolder);
    }

    public static File getCardTextureFile(CardHolder holder) {
        return new File(cardTexturesFolder, holder.getImageName() + ".png");
    }

    public static File getCardTextureFile(Properties card, byte imageIndex) {
        return new File(cardTexturesFolder, card.getImageName(imageIndex) + ".png");
    }

    public static File getEmptyTextureFile() {
        return new File(YDM.mainFolder, "utils/empty_card_texture.png");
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
            if (ImageHandler.getCardImageFile(card.getItemImageName(imageIndex)).exists()) {
                ImageHandler.RAW_IMAGE_LIST.setImmediateFinished(card.getImageName(imageIndex));
            }
        });
    }

    public static void makeTexture(File rawImage, File texture) throws IOException {
        BufferedImage emptyTextureBI = ImageIO.read(getEmptyTextureFile());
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
        if(TEXTURE_LIST.isFinished(imageName) ||
                TEXTURE_LIST.isInProgress(imageName) ||
                TEXTURE_LIST.isFailed(imageName))
        {
            return null;
        }

        boolean exists = texture.exists();

        if(exists)
        {
            TEXTURE_LIST.setImmediateFinished(imageName);
            return null;
        }

        TEXTURE_LIST.setInProgress(imageName);

        Task task = new ClientTask(TaskPriority.IMG_ADJUSTMENT, () ->
        {
            try
            {
                makeTexture(rawImage, texture);
                TEXTURE_LIST.setFinished(imageName);
            }
            catch(IOException e)
            {
                e.printStackTrace();
                TEXTURE_LIST.setFailed(imageName);
            }
        })
                .setDependency(() -> ImageHandler.RAW_IMAGE_LIST.isFinished(imageName))
                .setCancelable(() -> ImageHandler.RAW_IMAGE_LIST.isFailed(imageName) ||
                        (!ImageHandler.RAW_IMAGE_LIST.isFinished(imageName) && !ImageHandler.RAW_IMAGE_LIST.isInProgress(imageName)))
                .setOnCancel(() -> TEXTURE_LIST.unInProgress(imageName));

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

    public static void init() {
        YGOHolograms.log("Initialisation of card textures processing...");
        try {
            List<CardHolder> list = getMissingCardTextures();
            setExistingRawImagesToFinished(); // Elements of ImageHandler.RAW_IMAGE_LIST are not set to Finished if everything had already been downloaded

            if (list.size() == 0) {
                YGOHolograms.log("No missing card textures!");
            } else {
                YGOHolograms.log("Still missing " + list.size() + " card textures. Generation in progress...");
                generateCardTextures(list);
            }
        } catch (Exception e) {
            YGOHolograms.log("Failed checking missing card textures!");
            e.printStackTrace();
        }
    }
}
