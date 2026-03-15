package com.ektoplasm.ygoholograms.clientutil;

import com.ektoplasm.ygoholograms.YGOHolograms;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class YGOHResourcePackFinder implements RepositorySource
{
    public YGOHResourcePackFinder()
    {
    }

    @Override
    public void loadPacks(Consumer<Pack> infoConsumer, Pack.PackConstructor infoFactory)
    {
        infoConsumer.accept(Pack.create(YGOHolograms.MOD_ID, true, makePackSupplier(), infoFactory, Pack.Position.TOP, PackSource.DEFAULT));
    }

    private Supplier<PackResources> makePackSupplier()
    {
        return () -> new YGOHResourcePack();
    }
}