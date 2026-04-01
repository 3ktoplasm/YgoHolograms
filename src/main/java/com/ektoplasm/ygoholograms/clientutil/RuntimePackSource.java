package com.ektoplasm.ygoholograms.clientutil;

import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraftforge.resource.PathPackResources;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class RuntimePackSource implements RepositorySource {

    private final Path root;

    public RuntimePackSource(Path root) {
        this.root = root;
    }

    @Override
    public void loadPacks(Consumer<Pack> consumer, Pack.PackConstructor constructor) {

        if (!LocalResourceFiles.initialisedFolders) {
            LocalResourceFiles.initFolders();
        }

        // Ensure folder exists
        if (!Files.exists(root.resolve("pack.mcmeta"))) {
            System.err.println("Missing pack.mcmeta at " + root);
            return;
        }

        String packId = "YGOH resources";

        Supplier<PackResources> supplier =
                () -> new PathPackResources(packId, root);

        Pack pack = Pack.create(
                packId,
                true,
                supplier,
                constructor,
                Pack.Position.TOP,
                PackSource.DEFAULT
        );

        if (pack != null) {
            consumer.accept(pack);
            System.out.println("Registered: " + root);
        } else {
            System.err.println("Failed to create pack");
        }
    }
}