package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ColorAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorRequest;
import moe.tochi.osbtk.model.ColorStopInput;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.client.ColorOptions;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The OsbClient `Color` client.
 */
public final class Color {
    private final ColorAPI api;

    /**
     * Creates a Color OsbClient.
     *
     * @param api the Color API
     */
    public Color(ColorAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Color` client.
     *
     * @param value the value to test
     * @return true when the value is a `Color` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Color;
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue() throws ApiException {
        return adjustHue(ColorOptions.builder().build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(ColorOptions options) throws ApiException {
        return api.adjustHue(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @return The Color.apply helper result
     */
    public Object apply() throws ApiException {
        return apply(ColorOptions.builder().build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.apply helper result
     */
    public Object apply(ColorOptions options) throws ApiException {
        return api.apply(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel() throws ApiException {
        return applyChannel(ColorOptions.builder().build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(ColorOptions options) throws ApiException {
        return api.applyChannel(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The color helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The color helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw color helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The color helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @return The Color.complement helper result
     */
    public Object complement() throws ApiException {
        return complement(ColorOptions.builder().build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.complement helper result
     */
    public Object complement(ColorOptions options) throws ApiException {
        return api.complement(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @return The Color.darken helper result
     */
    public Object darken() throws ApiException {
        return darken(ColorOptions.builder().build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.darken helper result
     */
    public Object darken(ColorOptions options) throws ApiException {
        return api.darken(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate() throws ApiException {
        return desaturate(ColorOptions.builder().build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(ColorOptions options) throws ApiException {
        return api.desaturate(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @return The Color.fade helper result
     */
    public Object fade() throws ApiException {
        return fade(ColorOptions.builder().build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.fade helper result
     */
    public Object fade(ColorOptions options) throws ApiException {
        return api.fade(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn() throws ApiException {
        return fadeIn(ColorOptions.builder().build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(ColorOptions options) throws ApiException {
        return api.fadeIn(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut() throws ApiException {
        return fadeOut(ColorOptions.builder().build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(ColorOptions options) throws ApiException {
        return api.fadeOut(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace() throws ApiException {
        return fromSpace(ColorOptions.builder().build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(ColorOptions options) throws ApiException {
        return api.fromSpace(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient() throws ApiException {
        return gradient(ColorOptions.builder().build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(ColorOptions options) throws ApiException {
        return api.gradient(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel() throws ApiException {
        return gradientChannel(ColorOptions.builder().build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(ColorOptions options) throws ApiException {
        return api.gradientChannel(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale() throws ApiException {
        return grayscale(ColorOptions.builder().build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(ColorOptions options) throws ApiException {
        return api.grayscale(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @return The Color.invert helper result
     */
    public Object invert() throws ApiException {
        return invert(ColorOptions.builder().build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.invert helper result
     */
    public Object invert(ColorOptions options) throws ApiException {
        return api.invert(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten() throws ApiException {
        return lighten(ColorOptions.builder().build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(ColorOptions options) throws ApiException {
        return api.lighten(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @return The Color.mix helper result
     */
    public Object mix() throws ApiException {
        return mix(ColorOptions.builder().build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.mix helper result
     */
    public Object mix(ColorOptions options) throws ApiException {
        return api.mix(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @return The Color.offset helper result
     */
    public Object offset() throws ApiException {
        return offset(ColorOptions.builder().build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.offset helper result
     */
    public Object offset(ColorOptions options) throws ApiException {
        return api.offset(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel() throws ApiException {
        return offsetChannel(ColorOptions.builder().build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(ColorOptions options) throws ApiException {
        return api.offsetChannel(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify() throws ApiException {
        return opacify(ColorOptions.builder().build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(ColorOptions options) throws ApiException {
        return api.opacify(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize() throws ApiException {
        return randomize(ColorOptions.builder().build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(ColorOptions options) throws ApiException {
        return api.randomize(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel() throws ApiException {
        return randomizeChannel(ColorOptions.builder().build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(ColorOptions options) throws ApiException {
        return api.randomizeChannel(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue() throws ApiException {
        return rotateHue(ColorOptions.builder().build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(ColorOptions options) throws ApiException {
        return api.rotateHue(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate() throws ApiException {
        return saturate(ColorOptions.builder().build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(ColorOptions options) throws ApiException {
        return api.saturate(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @return The Color.scale helper result
     */
    public Object scale() throws ApiException {
        return scale(ColorOptions.builder().build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.scale helper result
     */
    public Object scale(ColorOptions options) throws ApiException {
        return api.scale(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel() throws ApiException {
        return scaleChannel(ColorOptions.builder().build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(ColorOptions options) throws ApiException {
        return api.scaleChannel(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent() throws ApiException {
        return setComponent(ColorOptions.builder().build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(ColorOptions options) throws ApiException {
        return api.setComponent(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @return The Color.shade helper result
     */
    public Object shade() throws ApiException {
        return shade(ColorOptions.builder().build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.shade helper result
     */
    public Object shade(ColorOptions options) throws ApiException {
        return api.shade(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @return The Color.tint helper result
     */
    public Object tint() throws ApiException {
        return tint(ColorOptions.builder().build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.tint helper result
     */
    public Object tint(ColorOptions options) throws ApiException {
        return api.tint(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace() throws ApiException {
        return toSpace(ColorOptions.builder().build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(ColorOptions options) throws ApiException {
        return api.toSpace(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize() throws ApiException {
        return transparentize(ColorOptions.builder().build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(ColorOptions options) throws ApiException {
        return api.transparentize(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha() throws ApiException {
        return withAlpha(ColorOptions.builder().build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
     * @param count The gradient channel sample count.
     * @param degrees The hue rotation in degrees.
     * @param delta A vec4 delta for offset/offsetChannel/randomize.
     * @param end The gradient channel range end.
     * @param factor A vec4 factor for scale/scaleChannel.
     * @param max The maximum vec4 for randomize.
     * @param min The minimum vec4 for randomize.
     * @param op The named color operation for `apply`/`applyChannel`.
     * @param other The `other` value.
     * @param repeat Whether gradients repeat.
     * @param seed The randomization seed.
     * @param space The color space (`rgb`, `hsl`, `hsv`, `oklab`).
     * @param start The gradient channel range start.
     * @param stops Gradient stops.
     * @param t The gradient sample time.
     * @param value A numeric value (setComponent/fromSpace vector).
     * @param weight The mixing/tint weight.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Long seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options A color helper's typed input.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(ColorOptions options) throws ApiException {
        return api.withAlpha(new ColorRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .color(options.color)
            .component(options.component)
            .count(options.count)
            .degrees(options.degrees)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .max(options.max)
            .min(options.min)
            .op(options.op)
            .other(options.other)
            .repeat(options.repeat)
            .seed(options.seed)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)
            .t(options.t)
            .value(options.value)
            .weight(options.weight)).getValue();
    }
}
