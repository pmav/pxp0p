package eu.pmav.pxp0p.framerendered.forms.imlp;

import eu.pmav.pxp0p.frameconfiguration.model.FrameConfiguration;
import eu.pmav.pxp0p.framerendered.forms.Form;
import eu.pmav.pxp0p.framerendered.forms.FormType;
import eu.pmav.pxp0p.framerendered.model.ObjectConfiguration;
import eu.pmav.pxp0p.utils.Utils;
import processing.core.PApplet;

public class LineForm extends Form
{
    public LineForm()
    {
        super();
    }

    @Override
    public void draw(PApplet applet, FrameConfiguration frameConfiguration, ObjectConfiguration objectConfiguration)
    {
        // Frame index
        final int frameIndex = objectConfiguration.getFrameIndex();

        int x = objectConfiguration.getX() // Get top left coordinate
                + (frameConfiguration.getxVariationFunction() != null ? frameConfiguration.getxVariationFunction().run(frameIndex) : 0); // Position variation
        int y = objectConfiguration.getY() // Get top left coordinate
                + (frameConfiguration.getyVariationFunction() != null ? frameConfiguration.getyVariationFunction().run(frameIndex) : 0); // Position variation

        // Size transform
        final int size = (int)(
                frameConfiguration.getSizeTransformFunction() != null
                        ? objectConfiguration.getSize() * frameConfiguration.getSizeTransformFunction().run(frameIndex)
                        : objectConfiguration.getSize());

        // Transparency
        final int alpha = frameConfiguration.getAlphaFunction() != null
                ? frameConfiguration.getAlphaFunction().run(frameIndex)
                : 255;

        final float rotation = frameConfiguration.getRotateFunction() != null
                ? frameConfiguration.getRotateFunction().run(frameIndex)
                : 0f;
        final float angle = PApplet.radians(45f + rotation);
        final float directionX = PApplet.cos(angle);
        final float directionY = PApplet.sin(angle);
        final float halfExtent = size / 2f;
        final float halfLength = halfExtent
                / Math.max(Math.abs(directionX), Math.abs(directionY));
        final float centerX = x + halfExtent;
        final float centerY = y + halfExtent;

        // Draw
        int[] colors = frameConfiguration.getColorsForm().get(FormType.LINE);
        applet.pushStyle();
        applet.stroke(colors[Utils.getRandomInt(colors.length)], alpha);
        applet.strokeWeight(Math.max(1, frameConfiguration.getStrokeSize()));
        applet.line(
                centerX - directionX * halfLength,
                centerY - directionY * halfLength,
                centerX + directionX * halfLength,
                centerY + directionY * halfLength);

        applet.popStyle();
    }
}
