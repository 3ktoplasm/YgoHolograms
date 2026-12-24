package com.ektoplasm.ygoholograms.resources;

import com.ektoplasm.ygoholograms.YgoHolograms;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraftforge.resource.PathPackResources;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class HologramPackSource implements RepositorySource {

    private final Path root;

    public HologramPackSource(Path root) {
        this.root = root;
    }

    @Override
    public void loadPacks(Consumer<Pack> consumer, Pack.PackConstructor constructor) {

        if (!LocalHologramFiles.initialisedFolders) {
            LocalHologramFiles.initFolders();
        }

        // Ensure folder exists
        if (!Files.exists(root.resolve("pack.mcmeta"))) {
            YgoHolograms.log("Missing pack.mcmeta at " + root);
            return;
        }

        String packId = "YH resources";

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
            YgoHolograms.log("Registered: " + root);
        } else {
            YgoHolograms.log("Failed to create pack");
        }
    }
}