package eu.pmav.pxp0p.frameconfiguration.impl;

import eu.pmav.pxp0p.frameconfiguration.FrameConfigurationGenerator;
import eu.pmav.pxp0p.frameconfiguration.model.FrameConfiguration;
import eu.pmav.pxp0p.framerendered.forms.FormType;

import java.util.Collections;
import java.util.List;

public class LineFrameConfigurationGenerator extends FrameConfigurationGenerator
{
    private final String ID = "LineFormShowcase";

    @Override
    public List<FrameConfiguration> generateConfigurations() throws Exception {
        // Set colors
        int colorBackground = 0xff101010;
        int[] lineColors = {
                0xff00c2ff,
                0xffff4f9a,
                0xffffd166,
                0xff7cff6b
        };

        // Initial configuration
        List<FrameConfiguration> configurations = Collections.singletonList(new FrameConfiguration(ID));

        // Canvas and grid
        configurations = applyParameter(configurations, List.of(1000), (c, v) -> c.setCanvasWidth((int) v));
        configurations = applyParameter(configurations, List.of(1000), (c, v) -> c.setCanvasHeight((int) v));
        configurations = applyParameter(configurations, List.of(800), (c, v) -> c.setGridWidth((int) v));
        configurations = applyParameter(configurations, List.of(800), (c, v) -> c.setGridHeight((int) v));

        // Layout
        configurations = applyParameter(configurations, List.of(4), (c, v) -> c.setObjectColumns((int) v));
        configurations = applyParameter(configurations, List.of(4), (c, v) -> c.setObjectLines((int) v));
        configurations = applyParameter(configurations, List.of(40), (c, v) -> c.setObjectSpacing((int) v));

        // Background color
        configurations = applyParameter(configurations, List.of(colorBackground), (c, v) -> c.setColorBackground((int) v));

        // Blur value
        configurations = applyParameter(configurations, List.of(0.2f), (c, v) -> c.setBlurValue((float) v));

        // Object and colors
        List<FormType> formTypes = List.of(FormType.LINE);
        configurations = applyParameter(configurations, List.of(formTypes), (c, v) -> c.setFormTypes((List<FormType>) v));
        configurations = applyParameter(configurations, List.of(lineColors), (c, v) -> c.addColorsForm(FormType.LINE, (int[]) v));

        // Stroke sizes
        configurations = applyParameter(configurations, List.of(2, 6, 12), (c, v) -> c.setStrokeSize((int) v));

        // Size
        FrameConfiguration.FloatFunction sizeTransformFunction = frameIndex -> 0.65f + (frameIndex % 4) * 0.1f;
        configurations = applyParameter(configurations, List.of(sizeTransformFunction), (c, v) -> c.setSizeTransformFunction((FrameConfiguration.FloatFunction) v));

        // Rotation
        FrameConfiguration.FloatFunction rotationFunction = frameIndex -> ((frameIndex % 5) - 2) * 8f;
        configurations = applyParameter(configurations, List.of(rotationFunction), (c, v) -> c.setRotateFunction((FrameConfiguration.FloatFunction) v));

        // Alpha
        FrameConfiguration.IntFunction alphaFunction = frameIndex -> 96 + (frameIndex % 4) * 48;
        configurations = applyParameter(configurations, List.of(alphaFunction), (c, v) -> c.setAlphaFunction((FrameConfiguration.IntFunction) v));

        // Variation
        FrameConfiguration.IntFunction xVariationFunction = frameIndex -> ((frameIndex % 3) - 1) * 6;
        configurations = applyParameter(configurations, List.of(xVariationFunction), (c, v) -> c.setxVariationFunction((FrameConfiguration.IntFunction) v));

        FrameConfiguration.IntFunction yVariationFunction = frameIndex -> (((frameIndex / 3) % 3) - 1) * 6;
        configurations = applyParameter(configurations, List.of(yVariationFunction), (c, v) -> c.setyVariationFunction((FrameConfiguration.IntFunction) v));

        System.out.printf("Generated %s Frame configurations...%n", configurations.size());
        configurations.forEach(c -> System.out.printf(c.toString()));

        return configurations;
    }
}
