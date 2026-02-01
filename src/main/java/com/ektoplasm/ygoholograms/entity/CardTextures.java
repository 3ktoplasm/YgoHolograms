package com.ektoplasm.ygoholograms.entity;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class CardTextures {

    private static final List<String> CARD_TEXTURE_NAMES = new ArrayList<>();

    public static void init() {
        ResourceManager resourceManager = Minecraft.getInstance().getResourceManager();

        String basePath = "textures/entity/card";

        Map<ResourceLocation, Resource> resources =
                resourceManager.listResources(
                        basePath,
                        rl ->
                                rl.getPath().endsWith(".png")
                );

//        System.out.println("Content of CARD_TEXTURE_NAMES:");
        for (ResourceLocation rl : resources.keySet()) {
            // textures/entity/card/ace_of_spades.png
            String path = rl.getPath();
//            System.out.println(path);
            String fileName = path.substring(path.lastIndexOf('/') + 1, path.length() - 12);

            CARD_TEXTURE_NAMES.add(fileName);
        }
    }

    public static boolean hasTexture(String name) {
        for (String s : CARD_TEXTURE_NAMES) {
            if (s.equals(name)) {
                return true;
            }
        }
        return false;
    }

    public static List<String> getAllTextureNames() {
        return CARD_TEXTURE_NAMES;
    }
}
