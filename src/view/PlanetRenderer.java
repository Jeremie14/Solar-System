package view;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class PlanetRenderer {

    private final Map<String, BufferedImage> images = new HashMap<>();

    public PlanetRenderer() {
        String[] planetNames = {
                "Sun", "Mercury", "Venus", "Earth", "Mars",
                "Jupiter", "Saturn", "Uranus", "Neptune"
        };

        for (String name : planetNames) {
            loadImage(name);
        }
    }

    private void loadImage(String name) {
        String path = "/planets/" + name.toLowerCase(Locale.ROOT) + ".png";
        try (InputStream stream = getClass().getResourceAsStream(path)) {
            if (stream == null) {
                throw new IOException("Image not found: " + path);
            }
            BufferedImage image = ImageIO.read(stream);
            if (image == null) {
                throw new IOException("Invalid image: " + path);
            }
            images.put(name, image);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load image for " + name, e);
        }
    }

    public void drawPlanet(Graphics2D g2d, String name, int centerX, int centerY, int width, int height) {
        BufferedImage image = images.get(name);
        if (image == null) {
            return;
        }
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.drawImage(image, centerX - width / 2, centerY - height / 2, width, height, null);
    }
}
