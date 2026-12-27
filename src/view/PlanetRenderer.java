package view;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class PlanetRenderer {

    public void drawPlanet(Graphics2D g2d, String name, int centerX, int centerY, int width, int height) {
        BufferedImage image = PlanetImageRepository.getImage(name);

        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.drawImage(image, centerX - width / 2, centerY - height / 2, width, height, null);
    }
}
