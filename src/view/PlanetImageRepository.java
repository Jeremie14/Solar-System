package view;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public final class PlanetImageRepository {

    private static final String RESOURCE_DIRECTORY = "/planets/";
    private static final String IMAGE_EXTENSION = ".png";

    private static final Map<String, BufferedImage> images = new HashMap<>();
    private static final Map<IconKey, ImageIcon> icons = new HashMap<>();

    private PlanetImageRepository() {
    }

    public static BufferedImage getImage(String name) {
        return images.computeIfAbsent(name, PlanetImageRepository::loadImage);
    }

    private static BufferedImage loadImage(String name) {
        String path = RESOURCE_DIRECTORY + name.toLowerCase(Locale.ROOT) + IMAGE_EXTENSION;

        try (InputStream stream = PlanetImageRepository.class.getResourceAsStream(path)) {
            if (stream == null) {
                throw new IOException("Image not found: " + path);
            }

            BufferedImage image = ImageIO.read(stream);

            if (image == null) {
                throw new IOException("Invalid image: " + path);
            }

            return image;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load image for " + name, e);
        }
    }

    public static ImageIcon getIcon(String name, int width, int height) {
        IconKey key = new IconKey(name, width, height);
        return icons.computeIfAbsent(key, PlanetImageRepository::createIcon);
    }

    private static ImageIcon createIcon(IconKey key) {
        BufferedImage original = getImage(key.name());
        double scale = Math.min((double) key.width() / original.getWidth(), (double) key.height() / original.getHeight());

        int width = Math.max(1, (int) Math.round(original.getWidth() * scale));
        int height = Math.max(1, (int) Math.round(original.getHeight() * scale));

        BufferedImage scaled = new BufferedImage(key.width(), key.height(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = scaled.createGraphics();

        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.drawImage(original, (key.width() - width) / 2, (key.height() - height) / 2, width, height, null);
        g2.dispose();

        return new ImageIcon(scaled);
    }

    private record IconKey(String name, int width, int height) {
    }
}
