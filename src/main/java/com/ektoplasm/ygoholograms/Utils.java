package com.ektoplasm.ygoholograms;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public class Utils {

    // This function converts the original name of a card (with uppercase letters, spaces, and special symbols)
    // into the corresponding name used in the texture/geo/animation files (which must be compliant with the
    // restrictions on the naming of such resources i.e. only lowercase alphanumeric symbols and underscore).
    public static String simplifyName(String name) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            int codePoint = name.codePointAt(i);
            if (Character.isAlphabetic(codePoint) || Character.isDigit(codePoint)) {
                sb.append(Character.toLowerCase(name.charAt(i)));
            } else {
                sb.append('_');
            }
        }
        return sb.toString();
    }

    public static ResourceLocation getMonsterTextureFromName(String name) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,"textures/entity/monster/" + simplifyName(name) + ".png");
    }

    public static ResourceLocation getMonsterGeoFromName(String name) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,"geo/monster/" + simplifyName(name) + ".geo.json");
    }

    public static ResourceLocation getMonsterAnimationFromName(String name) {
        return ResourceLocation.fromNamespaceAndPath(YGOHolograms.MOD_ID,"animations/monster/" + simplifyName(name) + ".animation.json");
    }

    public static boolean monsterHasModel(String name) {
        ResourceManager manager = Minecraft.getInstance().getResourceManager();
        return manager.getResource(getMonsterTextureFromName(name)).isPresent() &&
                manager.getResource(getMonsterGeoFromName(name)).isPresent() &&
                manager.getResource(getMonsterAnimationFromName(name)).isPresent();
    }
}
