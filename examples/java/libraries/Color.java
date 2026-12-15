package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.ColorAPI;
import moe.tochi.osbtk.client.ColorApplyChannelOptions;
import moe.tochi.osbtk.client.ColorAdjustHueOptions;
import moe.tochi.osbtk.client.ColorApplyOptions;
import moe.tochi.osbtk.client.ColorComplementOptions;
import moe.tochi.osbtk.client.ColorDarkenOptions;
import moe.tochi.osbtk.client.ColorDesaturateOptions;
import moe.tochi.osbtk.client.ColorFadeInOptions;
import moe.tochi.osbtk.client.ColorFadeOptions;
import moe.tochi.osbtk.client.ColorFadeOutOptions;
import moe.tochi.osbtk.client.ColorFromSpaceOptions;
import moe.tochi.osbtk.client.ColorGrayscaleOptions;
import moe.tochi.osbtk.client.ColorInvertOptions;
import moe.tochi.osbtk.client.ColorLightenOptions;
import moe.tochi.osbtk.client.ColorMixOptions;
import moe.tochi.osbtk.client.ColorOffsetOptions;
import moe.tochi.osbtk.client.ColorOpacifyOptions;
import moe.tochi.osbtk.client.ColorRandomizeOptions;
import moe.tochi.osbtk.client.ColorRotateHueOptions;
import moe.tochi.osbtk.client.ColorSaturateOptions;
import moe.tochi.osbtk.client.ColorScaleOptions;
import moe.tochi.osbtk.client.ColorSetComponentOptions;
import moe.tochi.osbtk.client.ColorShadeOptions;
import moe.tochi.osbtk.client.ColorTintOptions;
import moe.tochi.osbtk.client.ColorToSpaceOptions;
import moe.tochi.osbtk.client.ColorTransparentizeOptions;
import moe.tochi.osbtk.client.ColorWithAlphaOptions;
import moe.tochi.osbtk.client.ColorGradientChannelOptions;
import moe.tochi.osbtk.client.ColorGradientOptions;
import moe.tochi.osbtk.client.ColorOffsetChannelOptions;
import moe.tochi.osbtk.client.ColorRandomizeChannelOptions;
import moe.tochi.osbtk.client.ColorScaleChannelOptions;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorStopInput;
import shared.Examples;

/** Color helper client: adjustments, mixing, gradients, spaces and channels. */
public final class Color {
    private Color() {}

    public static void main(String[] args) throws Exception {
        var color =
                new moe.tochi.osbtk.client.core.Color(new ColorAPI(Examples.statelessClient()));
        Color4 rgb = Examples.rgb();
        Channel2d channel = Examples.colorChannel();
        List<ColorStopInput> stops =
                List.of(
                        new ColorStopInput()
                                .offset(0.0)
                                .color(new Color4().r(0.0).g(0.0).b(0.0).a(1.0)),
                        new ColorStopInput()
                                .offset(1.0)
                                .color(new Color4().r(1.0).g(1.0).b(1.0).a(1.0)));

        Map<String, Object> results =
                Examples.map(
                        "adjustHue",
                                color.adjustHue(
                                        ColorAdjustHueOptions.builder().color(rgb).degrees(120.0).build()),
                        // The typed `Color.apply` request `op` field collides with the flattened bridge
                        // operation key, so these two calls are reported as unavailable; the
                        // equivalent working path is `osb.Helpers.lighten(...)`.
                        "apply",
                                Examples.attempt(
                                        "Color.apply",
                                        () ->
                                                color.apply(
                                                        ColorApplyOptions.builder().color(rgb)
                                                                .op("lighten")
                                                                .amount(0.2)
                                                                .build())),
                        "applyChannel",
                                Examples.attempt(
                                        "Color.applyChannel",
                                        () ->
                                                color.applyChannel(
                                                        ColorApplyChannelOptions.builder()
                                                                .channel(channel)
                                                                .op("lighten")
                                                                .amount(0.2)
                                                                .build())),
                        "call",
                                color.call(
                                        "color.grayscale", Map.of("color", rgb)),
                        "complement", color.complement(ColorComplementOptions.builder().color(rgb).build()),
                        "darken",
                                color.darken(ColorDarkenOptions.builder().color(rgb).amount(0.2).build()),
                        "desaturate",
                                color.desaturate(ColorDesaturateOptions.builder().color(rgb).amount(0.2).build()),
                        "fade", color.fade(ColorFadeOptions.builder().color(rgb).alpha(0.2).build()),
                        "fadeIn", color.fadeIn(ColorFadeInOptions.builder().color(rgb).amount(0.2).build()),
                        "fadeOut", color.fadeOut(ColorFadeOutOptions.builder().color(rgb).amount(0.2).build()),
                        "fromSpace",
                                color.fromSpace(
                                        ColorFromSpaceOptions.builder().value(List.of(1.0, 0.0, 0.0, 1.0))
                                                .space("rgb")
                                                .build()),
                        "gradient",
                                color.gradient(
                                        ColorGradientOptions.builder()
                                                .stops(stops)
                                                .t(0.5)
                                                .space("rgb")
                                                .build()),
                        "gradientChannel",
                                color.gradientChannel(
                                        ColorGradientChannelOptions.builder()
                                                .stops(stops)
                                                .count(5)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "grayscale", color.grayscale(ColorGrayscaleOptions.builder().color(rgb).build()),
                        "invert", color.invert(ColorInvertOptions.builder().color(rgb).build()),
                        "lighten", color.lighten(ColorLightenOptions.builder().color(rgb).amount(0.2).build()),
                        "mix",
                                color.mix(
                                        ColorMixOptions.builder().color(rgb)
                                                .other(new Color4().r(0.0).g(0.0).b(1.0).a(1.0))
                                                .weight(0.5)
                                                .build()),
                        "offset",
                                color.offset(
                                        ColorOffsetOptions.builder().color(rgb)
                                                .space("rgb")
                                                .delta(List.of(0.1, 0.0, 0.0, 0.0))
                                                .build()),
                        "offsetChannel",
                                color.offsetChannel(
                                        ColorOffsetChannelOptions.builder()
                                                .channel(channel)
                                                .space("rgb")
                                                .delta(List.of(0.1, 0.0, 0.0, 0.0))
                                                .build()),
                        "opacify", color.opacify(ColorOpacifyOptions.builder().color(rgb).amount(0.2).build()),
                        "randomize",
                                color.randomize(
                                        ColorRandomizeOptions.builder().color(rgb)
                                                .seed(1L)
                                                .min(List.of(0.0, 0.0, 0.0, 0.0))
                                                .max(List.of(1.0, 1.0, 1.0, 1.0))
                                                .build()),
                        "randomizeChannel",
                                color.randomizeChannel(
                                        ColorRandomizeChannelOptions.builder()
                                                .channel(channel)
                                                .seed(1L)
                                                .min(List.of(0.0, 0.0, 0.0, 0.0))
                                                .max(List.of(1.0, 1.0, 1.0, 1.0))
                                                .build()),
                        "rotateHue",
                                color.rotateHue(ColorRotateHueOptions.builder().color(rgb).degrees(45.0).build()),
                        "saturate",
                                color.saturate(ColorSaturateOptions.builder().color(rgb).amount(0.2).build()),
                        "scale",
                                color.scale(
                                        ColorScaleOptions.builder().color(rgb)
                                                .space("rgb")
                                                .factor(List.of(1.1, 1.0, 1.0, 1.0))
                                                .build()),
                        "scaleChannel",
                                color.scaleChannel(
                                        ColorScaleChannelOptions.builder()
                                                .channel(channel)
                                                .space("rgb")
                                                .factor(List.of(1.1, 1.0, 1.0, 1.0))
                                                .build()),
                        "setComponent",
                                color.setComponent(
                                        ColorSetComponentOptions.builder().color(rgb).component(0).value(0.5).build()),
                        "shade", color.shade(ColorShadeOptions.builder().color(rgb).weight(0.5).build()),
                        "tint", color.tint(ColorTintOptions.builder().color(rgb).weight(0.5).build()),
                        "toSpace",
                                color.toSpace(ColorToSpaceOptions.builder().color(rgb).space("hsl").build()),
                        "transparentize",
                                color.transparentize(ColorTransparentizeOptions.builder().color(rgb).amount(0.2).build()),
                        "withAlpha",
                                color.withAlpha(ColorWithAlphaOptions.builder().color(rgb).alpha(0.5).build()));

        System.out.println(results);
    }
}
