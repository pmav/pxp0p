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

        // Draw
        int[] colors = frameConfiguration.getColorsForm().get(FormType.LINE);
        applet.pushStyle();
        applet.pushMatrix();

        // Rotate (first translate to center of object)
        if (frameConfiguration.getRotateFunction() != null)
        {
            final int xCenter = x + size / 2;
            final int yCenter = y + size / 2;
            applet.translate(xCenter, yCenter);
            applet.rotate(PApplet.radians(frameConfiguration.getRotateFunction().run(frameIndex)));
            x = x - xCenter; // Offset x based on translation
            y = y - yCenter; // Offset y based on translation
        }

        applet.stroke(colors[Utils.getRandomInt(colors.length)], alpha);
        applet.strokeWeight(Math.max(1, frameConfiguration.getStrokeSize()));
        applet.line(x, y, x + size, y + size);

        applet.popMatrix();
        applet.popStyle();
    }
}
