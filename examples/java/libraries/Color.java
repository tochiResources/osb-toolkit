package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.ColorAPI;
import moe.tochi.osbtk.client.ColorOptions;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorStopInput;
import shared.Examples;

/** Color helper client: adjustments, mixing, gradients, spaces and channels. */
public final class Color {
    private Color() {}

    private static ColorOptions.Builder colorOption(Color4 color) {
        return ColorOptions.builder().color(color);
    }

    public static void main(String[] args) throws Exception {
        var color =
                new moe.tochi.osbtk.client.core.Color(new ColorAPI(Examples.statelessClient()));
        Color4 rgb = Examples.rgb();
        Map<String, Object> channel =
                Map.of(
                        "keys",
                        List.of(
                                Map.of("time", 0.0, "value", List.of(1.0, 0.0, 0.0, 1.0)),
                                Map.of("time", 100.0, "value", List.of(0.0, 0.0, 1.0, 1.0))));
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
                                        colorOption(rgb).degrees(120.0).build()),
                        // The typed `ColorRequest.op` field collides with the flattened bridge
                        // operation key, so these two calls are reported as unavailable; the
                        // equivalent working path is `osb.Helpers.lighten(...)`.
                        "apply",
                                Examples.attempt(
                                        "Color.apply",
                                        () ->
                                                color.apply(
                                                        colorOption(rgb)
                                                                .op("lighten")
                                                                .amount(0.2)
                                                                .build())),
                        "applyChannel",
                                Examples.attempt(
                                        "Color.applyChannel",
                                        () ->
                                                color.applyChannel(
                                                        ColorOptions.builder()
                                                                .channel(channel)
                                                                .op("lighten")
                                                                .amount(0.2)
                                                                .build())),
                        "call",
                                color.call(
                                        "color.grayscale", Map.of("color", rgb)),
                        "complement", color.complement(colorOption(rgb).build()),
                        "darken",
                                color.darken(colorOption(rgb).amount(0.2).build()),
                        "desaturate",
                                color.desaturate(colorOption(rgb).amount(0.2).build()),
                        "fade", color.fade(colorOption(rgb).amount(0.2).build()),
                        "fadeIn", color.fadeIn(colorOption(rgb).amount(0.2).build()),
                        "fadeOut", color.fadeOut(colorOption(rgb).amount(0.2).build()),
                        "fromSpace",
                                color.fromSpace(
                                        colorOption(rgb)
                                                .value(List.of(1.0, 0.0, 0.0, 1.0))
                                                .space("rgb")
                                                .build()),
                        "gradient",
                                color.gradient(
                                        ColorOptions.builder()
                                                .stops(stops)
                                                .t(0.5)
                                                .space("rgb")
                                                .build()),
                        "gradientChannel",
                                color.gradientChannel(
                                        ColorOptions.builder()
                                                .stops(stops)
                                                .count(5)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "grayscale", color.grayscale(colorOption(rgb).build()),
                        "invert", color.invert(colorOption(rgb).build()),
                        "lighten", color.lighten(colorOption(rgb).amount(0.2).build()),
                        "mix",
                                color.mix(
                                        colorOption(rgb)
                                                .other(new Color4().r(0.0).g(0.0).b(1.0).a(1.0))
                                                .weight(0.5)
                                                .build()),
                        "offset",
                                color.offset(
                                        colorOption(rgb)
                                                .space("rgb")
                                                .delta(List.of(0.1, 0.0, 0.0, 0.0))
                                                .build()),
                        "offsetChannel",
                                color.offsetChannel(
                                        ColorOptions.builder()
                                                .channel(channel)
                                                .space("rgb")
                                                .delta(List.of(0.1, 0.0, 0.0, 0.0))
                                                .build()),
                        "opacify", color.opacify(colorOption(rgb).amount(0.2).build()),
                        "randomize",
                                color.randomize(
                                        colorOption(rgb)
                                                .seed(1L)
                                                .min(List.of(0.0, 0.0, 0.0, 0.0))
                                                .max(List.of(1.0, 1.0, 1.0, 1.0))
                                                .build()),
                        "randomizeChannel",
                                color.randomizeChannel(
                                        ColorOptions.builder()
                                                .channel(channel)
                                                .seed(1L)
                                                .min(List.of(0.0, 0.0, 0.0, 0.0))
                                                .max(List.of(1.0, 1.0, 1.0, 1.0))
                                                .build()),
                        "rotateHue",
                                color.rotateHue(colorOption(rgb).degrees(45.0).build()),
                        "saturate",
                                color.saturate(colorOption(rgb).amount(0.2).build()),
                        "scale",
                                color.scale(
                                        colorOption(rgb)
                                                .space("rgb")
                                                .factor(List.of(1.1, 1.0, 1.0, 1.0))
                                                .build()),
                        "scaleChannel",
                                color.scaleChannel(
                                        ColorOptions.builder()
                                                .channel(channel)
                                                .space("rgb")
                                                .factor(List.of(1.1, 1.0, 1.0, 1.0))
                                                .build()),
                        "setComponent",
                                color.setComponent(
                                        colorOption(rgb).component(0).value(0.5).build()),
                        "shade", color.shade(colorOption(rgb).weight(0.5).build()),
                        "tint", color.tint(colorOption(rgb).weight(0.5).build()),
                        "toSpace",
                                color.toSpace(colorOption(rgb).space("hsl").build()),
                        "transparentize",
                                color.transparentize(colorOption(rgb).amount(0.2).build()),
                        "withAlpha",
                                color.withAlpha(colorOption(rgb).alpha(0.5).build()));

        System.out.println(results);
    }
}
