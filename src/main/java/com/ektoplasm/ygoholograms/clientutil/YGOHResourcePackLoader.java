package com.ektoplasm.ygoholograms.clientutil;

import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.PackRepository;


public class YGOHResourcePackLoader {
    public static void register() {
        Minecraft mc = Minecraft.getInstance();
        PackRepository repository = mc.getResourcePackRepository();
        repository.addPackFinder(new YGOHResourcePackFinder());
        mc.reloadResourcePacks();
    }
}
