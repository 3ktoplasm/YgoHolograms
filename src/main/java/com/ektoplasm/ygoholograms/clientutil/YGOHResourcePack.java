package com.ektoplasm.ygoholograms.clientutil;

import com.ektoplasm.ygoholograms.YGOHolograms;
import com.google.common.base.CharMatcher;
import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonObject;
import net.minecraft.Util;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.ResourcePackFileNotFoundException;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.util.GsonHelper;

import javax.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.function.Predicate;

public class YGOHResourcePack extends FilePackResources
{
    public static final String PATH_RELATIVE = "textures/entity/card/";
    public static final String PATH_PREFIX = "assets/" + YGOHolograms.MOD_ID + "/" + PATH_RELATIVE;

    private static final boolean OS_WINDOWS = Util.getPlatform() == Util.OS.WINDOWS;
    private static final CharMatcher BACKSLASH_MATCHER = CharMatcher.is('\\');

    private JsonObject packMeta;

    public YGOHResourcePack()
    {
        super(null);
        packMeta = new JsonObject();
        JsonObject pack = new JsonObject();
        pack.addProperty("description", "All dynamically processed textures for the card holograms of Ygo Holograms.");
        pack.addProperty("pack_format", 6);
        packMeta.add("pack", pack);
    }

    public static String convertPath(String s)
    {
        if(YGOHResourcePack.OS_WINDOWS)
        {
            s = YGOHResourcePack.BACKSLASH_MATCHER.replaceFrom(s, '/');
        }

        return s;
    }

    @Override
    protected InputStream getResource(String resourcePath) throws IOException
    {
        //TODO pack.png needs to be returned as well

        // We get system dependent resource paths here (so eg. \ for windows, / for mac) so we need to convert
        File image = getFile(YGOHResourcePack.convertPath(resourcePath));

        if(image == null)
        {
            throw new ResourcePackFileNotFoundException(CardTextureFiles.mainFolder, resourcePath);
        }
        else
        {
            return new FileInputStream(image);
        }
    }

    @Override
    public boolean hasResource(String resourcePath)
    {
        return getFile(resourcePath) != null;
    }

    @Nullable
    private File getFile(String filename)
    {
        if(!filename.endsWith(".png"))
        {
            return null;
        }

        // We only look for assets with this path as prefix (so eg. no models)
        if(!filename.startsWith(YGOHResourcePack.PATH_PREFIX))
        {
            return null;
        }

        // We remove that prefix part
        filename = filename.substring(YGOHResourcePack.PATH_PREFIX.length());

        // Get the file
        File image = new File(CardTextureFiles.mainFolder, filename);

        if(image.exists())
        {
            return image;
        }
        else
        {
            return null;
        }
    }

    @Override
    public Set<String> getNamespaces(PackType type)
    {
        return type == PackType.CLIENT_RESOURCES ? ImmutableSet.of(YGOHolograms.MOD_ID) : ImmutableSet.of();
    }

    @Override
    public void close()
    {
    }

    @Override
    public Collection<ResourceLocation> getResources(PackType type, String namespaceIn, String pathIn, Predicate<ResourceLocation> filterIn)
    {
        return Collections.emptyList();
    }

    @Override
    public <T> T getMetadataSection(MetadataSectionSerializer<T> deserializer) throws IOException
    {
        if(deserializer.getMetadataSectionName().equals("pack"))
        {
            return deserializer.fromJson(GsonHelper.getAsJsonObject(packMeta, deserializer.getMetadataSectionName()));
        }
        return null;
    }

    @Override
    public String getName()
    {
        return "YGOH Textures";
    }
}
