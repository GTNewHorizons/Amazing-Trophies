package glowredman.amazingtrophies;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Set;

import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

public class AssetHandler implements IResourcePack {

    public static ResourceLocation getResourceLocation(String location, String dir) {
        if (location.indexOf(':') == -1) {
            return new ResourceLocation(AmazingTrophies.MODID, dir + location);
        }
        return new ResourceLocation(location);
    }

    @Override
    public InputStream getInputStream(ResourceLocation location) throws IOException {
        try {
            return Files.newInputStream(resolve(location));
        } catch (InvalidPathException e) {
            throw new IOException(e);
        }
    }

    @Override
    public boolean resourceExists(ResourceLocation location) {
        try {
            return Files.exists(resolve(location));
        } catch (InvalidPathException ignored) {
            return false;
        }
    }

    private static Path resolve(ResourceLocation location) {
        Path root = AmazingTrophies.CONFIG_DIR.normalize();
        Path path = root.resolve(location.getResourcePath())
            .normalize();
        if (!path.startsWith(root)) {
            throw new InvalidPathException(location.getResourcePath(), "Not inside the config folder");
        }
        return path;
    }

    @Override
    public Set<String> getResourceDomains() {
        return Collections.singleton(AmazingTrophies.MODID);
    }

    @Override
    public IMetadataSection getPackMetadata(IMetadataSerializer p_135058_1_, String p_135058_2_) throws IOException {
        return null;
    }

    @Override
    public BufferedImage getPackImage() throws IOException {
        return null;
    }

    @Override
    public String getPackName() {
        return "Amazing Trophies Custom Assets";
    }

}
