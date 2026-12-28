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
import moe.tochi.osbtk.model.ColorApplyOp;
import moe.tochi.osbtk.model.ColorSpace;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.model.ColorStop;
import examples.Examples;

/** Color helper client: adjustments, mixing, gradients, spaces and channels. */
public final class Color {
    private Color() {}

    public static void main(String[] args) throws Exception {
        Color4 rgb = Examples.rgb();
        Channel2d channel = Examples.colorChannel();

        List<ColorStop> stops =
                List.of(
                        new ColorStop()

                                // `offset` adds to and `scale` multiplies the components in the
                                // given space; the `...Channel` forms change every keyframe of a
                                // color channel.
                                .offset(0.0)
                                .color(new Color4().r(0.0).g(0.0).b(0.0).a(1.0)),

                        new ColorStop()
                                .offset(1.0)
                                .color(new Color4().r(1.0).g(1.0).b(1.0).a(1.0)));

        // Hue: `adjustHue` and `rotateHue` turn the color around the color wheel by degrees.
        Map<String, Object> results =
                Examples.map(
                        "adjustHue",
                                moe.tochi.osbtk.client.core.Color.adjustHue(
                                        ColorAdjustHueOptions.builder()
                                                .color(rgb)
                                                .degrees(120.0)
                                                .build()),
                        // The typed `Color.apply` request `op` field collides with the flattened bridge
                        // operation key, so these two calls are reported as unavailable; the
                        // equivalent working path is `osb.Helpers.lighten(...)`.
                        "apply",
                                Examples.attempt(
                                        "Color.apply",
                                        () ->
                                                moe.tochi.osbtk.client.core.Color.apply(
                                                        ColorApplyOptions.builder().color(rgb)
                                                                .op(ColorApplyOp.LIGHTEN)
                                                                .amount(0.2)
                                                                .build())),

                        "applyChannel",
                                Examples.attempt(
                                        "Color.applyChannel",
                                        () ->
                                                moe.tochi.osbtk.client.core.Color.applyChannel(
                                                        ColorApplyChannelOptions.builder()
                                                                .channel(channel)
                                                                .op(ColorApplyOp.LIGHTEN)
                                                                .amount(0.2)
                                                                .build())),

                        "call",
                                moe.tochi.osbtk.client.core.Color.call(
                                        "color.grayscale", Map.of("color", rgb)),

                        // `complement`, `grayscale` and `invert` need only the color.
                        "complement",
                        moe.tochi.osbtk.client.core.Color.complement(
                                ColorComplementOptions.builder().color(rgb).build()),

                        // `lighten`, `darken`, `saturate` and `desaturate` move one HSL component
                        // by an amount from 0 to 1.
                        "darken",
                                moe.tochi.osbtk.client.core.Color.darken(
                                        ColorDarkenOptions.builder()
                                                .color(rgb)
                                                .amount(0.2)
                                                .build()),

                        "desaturate",
                                moe.tochi.osbtk.client.core.Color.desaturate(
                                        ColorDesaturateOptions.builder()
                                                .color(rgb)
                                                .amount(0.2)
                                                .build()),

                        "fade",
                        moe.tochi.osbtk.client.core.Color.fade(
                                ColorFadeOptions.builder().color(rgb).alpha(0.2).build()),

                        // Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
                        // `fadeOut`/`transparentize` lower it.
                        "fadeIn",
                        moe.tochi.osbtk.client.core.Color.fadeIn(
                                ColorFadeInOptions.builder().color(rgb).amount(0.2).build()),

                        "fadeOut",
                        moe.tochi.osbtk.client.core.Color.fadeOut(
                                ColorFadeOutOptions.builder().color(rgb).amount(0.2).build()),

                        // Color spaces: `toSpace` converts to HSL or another space and `fromSpace`
                        // back, the components held in x, y, z and w.
                        "fromSpace",
                                moe.tochi.osbtk.client.core.Color.fromSpace(
                                        ColorFromSpaceOptions.builder().value(
                                                new Vector4().w(1.0).x(1.0).y(0.0).z(0.0))
                                                .space(ColorSpace.RGB)
                                                .build()),

                        // A gradient samples its color stops at a position from 0 to 1;
                        // `gradientChannel` bakes it into keyframes over a time range.
                        "gradient",
                                moe.tochi.osbtk.client.core.Color.gradient(
                                        ColorGradientOptions.builder()
                                                .stops(stops)
                                                .t(0.5)
                                                .space(ColorSpace.RGB)
                                                .build()),

                        "gradientChannel",
                                moe.tochi.osbtk.client.core.Color.gradientChannel(
                                        ColorGradientChannelOptions.builder()
                                                .stops(stops)
                                                .count(5)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),

                        "grayscale",
                        moe.tochi.osbtk.client.core.Color.grayscale(
                                ColorGrayscaleOptions.builder().color(rgb).build()),

                        "invert",
                        moe.tochi.osbtk.client.core.Color.invert(
                                ColorInvertOptions.builder().color(rgb).build()),

                        "lighten",
                        moe.tochi.osbtk.client.core.Color.lighten(
                                ColorLightenOptions.builder().color(rgb).amount(0.2).build()),

                        // `mix` blends toward another color by a weight; `shade` and `tint` blend
                        // toward black and white.
                        "mix",
                                moe.tochi.osbtk.client.core.Color.mix(
                                        ColorMixOptions.builder().color(rgb)
                                                .other(new Color4().r(0.0).g(0.0).b(1.0).a(1.0))
                                                .weight(0.5)
                                                .build()),

                        "offset",
                                moe.tochi.osbtk.client.core.Color.offset(
                                        ColorOffsetOptions.builder().color(rgb)
                                                .space(ColorSpace.RGB)
                                                .delta(new Vector4().w(0.0).x(0.1).y(0.0).z(0.0))
                                                .build()),

                        "offsetChannel",
                                moe.tochi.osbtk.client.core.Color.offsetChannel(
                                        ColorOffsetChannelOptions.builder()
                                                .channel(channel)
                                                .space(ColorSpace.RGB)
                                                .delta(new Vector4().w(0.0).x(0.1).y(0.0).z(0.0))
                                                .build()),

                        "opacify",
                        moe.tochi.osbtk.client.core.Color.opacify(
                                ColorOpacifyOptions.builder().color(rgb).amount(0.2).build()),

                        // `randomize` picks each component between min and max from a seed, so the
                        // same seed gives the same color.
                        "randomize",
                                moe.tochi.osbtk.client.core.Color.randomize(
                                        ColorRandomizeOptions.builder().color(rgb)
                                                .seed(1L)
                                                .min(new Vector4().w(0.0).x(0.0).y(0.0).z(0.0))
                                                .max(new Vector4().w(1.0).x(1.0).y(1.0).z(1.0))
                                                .build()),

                        "randomizeChannel",
                                moe.tochi.osbtk.client.core.Color.randomizeChannel(
                                        ColorRandomizeChannelOptions.builder()
                                                .channel(channel)
                                                .seed(1L)
                                                .min(new Vector4().w(0.0).x(0.0).y(0.0).z(0.0))
                                                .max(new Vector4().w(1.0).x(1.0).y(1.0).z(1.0))
                                                .build()),

                        "rotateHue",
                                moe.tochi.osbtk.client.core.Color.rotateHue(
                                        ColorRotateHueOptions.builder()
                                                .color(rgb)
                                                .degrees(45.0)
                                                .build()),

                        "saturate",
                                moe.tochi.osbtk.client.core.Color.saturate(
                                        ColorSaturateOptions.builder()
                                                .color(rgb)
                                                .amount(0.2)
                                                .build()),

                        "scale",
                                moe.tochi.osbtk.client.core.Color.scale(
                                        ColorScaleOptions.builder().color(rgb)
                                                .space(ColorSpace.RGB)
                                                .factor(new Vector4().w(1.0).x(1.1).y(1.0).z(1.0))
                                                .build()),

                        "scaleChannel",
                                moe.tochi.osbtk.client.core.Color.scaleChannel(
                                        ColorScaleChannelOptions.builder()
                                                .channel(channel)
                                                .space(ColorSpace.RGB)
                                                .factor(new Vector4().w(1.0).x(1.1).y(1.0).z(1.0))
                                                .build()),

                        // `setComponent` replaces one component by index (0 = red).
                        "setComponent",
                                moe.tochi.osbtk.client.core.Color.setComponent(
                                        ColorSetComponentOptions.builder()
                                                .color(rgb)
                                                .component(0)
                                                .value(0.5)
                                                .build()),

                        "shade",
                        moe.tochi.osbtk.client.core.Color.shade(
                                ColorShadeOptions.builder().color(rgb).weight(0.5).build()),

                        "tint",
                        moe.tochi.osbtk.client.core.Color.tint(
                                ColorTintOptions.builder().color(rgb).weight(0.5).build()),

                        "toSpace",
                                moe.tochi.osbtk.client.core.Color.toSpace(
                                        ColorToSpaceOptions.builder()
                                                .color(rgb)
                                                .space(ColorSpace.HSL)
                                                .build()),

                        "transparentize",
                                moe.tochi.osbtk.client.core.Color.transparentize(
                                        ColorTransparentizeOptions.builder()
                                                .color(rgb)
                                                .amount(0.2)
                                                .build()),

                        "withAlpha",
                                moe.tochi.osbtk.client.core.Color.withAlpha(
                                        ColorWithAlphaOptions.builder()
                                                .color(rgb)
                                                .alpha(0.5)
                                                .build()));

        System.out.println(results);
    }
}
