package com.ektoplasm.ygoholograms.resources;

import com.ektoplasm.ygoholograms.YgoHolograms;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib3.resource.GeckoLibCache;

public class ResourceProvider {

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

    public static ResourceLocation getMonsterTexture(String name) {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID,"textures/" + simplifyName(name) + ".png");
    }

    public static ResourceLocation getMonsterGeo(String name) {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID,"geo/" + simplifyName(name) + ".geo.json");
    }

    public static ResourceLocation getMonsterAnimation(String name) {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID,"animations/" + simplifyName(name) + ".animation.json");
    }

    public static boolean monsterHasTexture(String name) {
        return Minecraft.getInstance().getResourceManager().getResource(getMonsterTexture(name)).isPresent();
    }

    public static boolean monsterHasGeo(String name) {
        return Minecraft.getInstance().getResourceManager().getResource(getMonsterGeo(name)).isPresent() &&
                GeckoLibCache.getInstance().getGeoModels().containsKey(getMonsterGeo(name));
    }

    public static boolean monsterHasAnimation(String name) {
        return Minecraft.getInstance().getResourceManager().getResource(getMonsterAnimation(name)).isPresent() &&
                GeckoLibCache.getInstance().getAnimations().containsKey(getMonsterAnimation(name));
    }

    public static boolean monsterHasModel(String name) {
        return monsterHasTexture(name) && monsterHasGeo(name) && monsterHasAnimation(name);
    }

    public static ResourceLocation getCardTexture(String name) {
        return ResourceLocation.fromNamespaceAndPath(YgoHolograms.MOD_ID, "card_textures/" + name + ".png");
    }

    public static boolean cardHasTexture(String name) {
        return Minecraft.getInstance().getResourceManager().getResource(getCardTexture(name)).isPresent();
    }

}
