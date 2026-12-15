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
 * The clean `Color` client.
 */
public final class Color {
    private final ColorAPI api;

    public Color(ColorAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Color;
    }

    /**
     * The Color.adjustHue helper result
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue() throws ApiException {
        return adjustHue(ColorOptions.builder().build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.adjustHue helper result
     */
    public Object adjustHue(Double alpha) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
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
     * The Color.adjustHue helper result
     *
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.adjustHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object adjustHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return adjustHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.adjustHue helper result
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
     * The Color.apply helper result
     *
     * @return The Color.apply helper result
     */
    public Object apply() throws ApiException {
        return apply(ColorOptions.builder().build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.apply helper result
     */
    public Object apply(Double alpha) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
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
     * The Color.apply helper result
     *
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.apply helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object apply(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return apply(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.apply helper result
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
     * The Color.applyChannel helper result
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel() throws ApiException {
        return applyChannel(ColorOptions.builder().build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.applyChannel helper result
     */
    public Object applyChannel(Double alpha) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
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
     * The Color.applyChannel helper result
     *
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.applyChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object applyChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return applyChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.applyChannel helper result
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
     * The color helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The color helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * The color helper result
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
     * The color helper result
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
     * The Color.complement helper result
     *
     * @return The Color.complement helper result
     */
    public Object complement() throws ApiException {
        return complement(ColorOptions.builder().build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.complement helper result
     */
    public Object complement(Double alpha) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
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
     * The Color.complement helper result
     *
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.complement helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object complement(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return complement(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.complement helper result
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
     * The Color.darken helper result
     *
     * @return The Color.darken helper result
     */
    public Object darken() throws ApiException {
        return darken(ColorOptions.builder().build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.darken helper result
     */
    public Object darken(Double alpha) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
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
     * The Color.darken helper result
     *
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.darken helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object darken(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return darken(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.darken helper result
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
     * The Color.desaturate helper result
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate() throws ApiException {
        return desaturate(ColorOptions.builder().build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.desaturate helper result
     */
    public Object desaturate(Double alpha) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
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
     * The Color.desaturate helper result
     *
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.desaturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object desaturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return desaturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.desaturate helper result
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
     * The Color.fade helper result
     *
     * @return The Color.fade helper result
     */
    public Object fade() throws ApiException {
        return fade(ColorOptions.builder().build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fade helper result
     */
    public Object fade(Double alpha) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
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
     * The Color.fade helper result
     *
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.fade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.fade helper result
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
     * The Color.fadeIn helper result
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn() throws ApiException {
        return fadeIn(ColorOptions.builder().build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fadeIn helper result
     */
    public Object fadeIn(Double alpha) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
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
     * The Color.fadeIn helper result
     *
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.fadeIn helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeIn(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fadeIn(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.fadeIn helper result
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
     * The Color.fadeOut helper result
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut() throws ApiException {
        return fadeOut(ColorOptions.builder().build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fadeOut helper result
     */
    public Object fadeOut(Double alpha) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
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
     * The Color.fadeOut helper result
     *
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.fadeOut helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fadeOut(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fadeOut(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.fadeOut helper result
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
     * The Color.fromSpace helper result
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace() throws ApiException {
        return fromSpace(ColorOptions.builder().build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.fromSpace helper result
     */
    public Object fromSpace(Double alpha) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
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
     * The Color.fromSpace helper result
     *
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.fromSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object fromSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return fromSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.fromSpace helper result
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
     * The Color.gradient helper result
     *
     * @return The Color.gradient helper result
     */
    public Object gradient() throws ApiException {
        return gradient(ColorOptions.builder().build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.gradient helper result
     */
    public Object gradient(Double alpha) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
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
     * The Color.gradient helper result
     *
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.gradient helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradient(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return gradient(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.gradient helper result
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
     * The Color.gradientChannel helper result
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel() throws ApiException {
        return gradientChannel(ColorOptions.builder().build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.gradientChannel helper result
     */
    public Object gradientChannel(Double alpha) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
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
     * The Color.gradientChannel helper result
     *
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.gradientChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object gradientChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return gradientChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.gradientChannel helper result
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
     * The Color.grayscale helper result
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale() throws ApiException {
        return grayscale(ColorOptions.builder().build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.grayscale helper result
     */
    public Object grayscale(Double alpha) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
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
     * The Color.grayscale helper result
     *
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.grayscale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object grayscale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return grayscale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.grayscale helper result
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
     * The Color.invert helper result
     *
     * @return The Color.invert helper result
     */
    public Object invert() throws ApiException {
        return invert(ColorOptions.builder().build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.invert helper result
     */
    public Object invert(Double alpha) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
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
     * The Color.invert helper result
     *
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.invert helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object invert(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return invert(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.invert helper result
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
     * The Color.lighten helper result
     *
     * @return The Color.lighten helper result
     */
    public Object lighten() throws ApiException {
        return lighten(ColorOptions.builder().build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.lighten helper result
     */
    public Object lighten(Double alpha) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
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
     * The Color.lighten helper result
     *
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.lighten helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object lighten(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return lighten(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.lighten helper result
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
     * The Color.mix helper result
     *
     * @return The Color.mix helper result
     */
    public Object mix() throws ApiException {
        return mix(ColorOptions.builder().build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.mix helper result
     */
    public Object mix(Double alpha) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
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
     * The Color.mix helper result
     *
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.mix helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object mix(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return mix(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.mix helper result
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
     * The Color.offset helper result
     *
     * @return The Color.offset helper result
     */
    public Object offset() throws ApiException {
        return offset(ColorOptions.builder().build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.offset helper result
     */
    public Object offset(Double alpha) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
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
     * The Color.offset helper result
     *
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.offset helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offset(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return offset(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.offset helper result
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
     * The Color.offsetChannel helper result
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel() throws ApiException {
        return offsetChannel(ColorOptions.builder().build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.offsetChannel helper result
     */
    public Object offsetChannel(Double alpha) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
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
     * The Color.offsetChannel helper result
     *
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.offsetChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object offsetChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return offsetChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.offsetChannel helper result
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
     * The Color.opacify helper result
     *
     * @return The Color.opacify helper result
     */
    public Object opacify() throws ApiException {
        return opacify(ColorOptions.builder().build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.opacify helper result
     */
    public Object opacify(Double alpha) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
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
     * The Color.opacify helper result
     *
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.opacify helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object opacify(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return opacify(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.opacify helper result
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
     * The Color.randomize helper result
     *
     * @return The Color.randomize helper result
     */
    public Object randomize() throws ApiException {
        return randomize(ColorOptions.builder().build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.randomize helper result
     */
    public Object randomize(Double alpha) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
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
     * The Color.randomize helper result
     *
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.randomize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return randomize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.randomize helper result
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
     * The Color.randomizeChannel helper result
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel() throws ApiException {
        return randomizeChannel(ColorOptions.builder().build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.randomizeChannel helper result
     */
    public Object randomizeChannel(Double alpha) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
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
     * The Color.randomizeChannel helper result
     *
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.randomizeChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object randomizeChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return randomizeChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.randomizeChannel helper result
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
     * The Color.rotateHue helper result
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue() throws ApiException {
        return rotateHue(ColorOptions.builder().build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.rotateHue helper result
     */
    public Object rotateHue(Double alpha) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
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
     * The Color.rotateHue helper result
     *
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.rotateHue helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object rotateHue(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return rotateHue(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.rotateHue helper result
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
     * The Color.saturate helper result
     *
     * @return The Color.saturate helper result
     */
    public Object saturate() throws ApiException {
        return saturate(ColorOptions.builder().build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.saturate helper result
     */
    public Object saturate(Double alpha) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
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
     * The Color.saturate helper result
     *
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.saturate helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object saturate(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return saturate(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.saturate helper result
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
     * The Color.scale helper result
     *
     * @return The Color.scale helper result
     */
    public Object scale() throws ApiException {
        return scale(ColorOptions.builder().build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.scale helper result
     */
    public Object scale(Double alpha) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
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
     * The Color.scale helper result
     *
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.scale helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scale(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return scale(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.scale helper result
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
     * The Color.scaleChannel helper result
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel() throws ApiException {
        return scaleChannel(ColorOptions.builder().build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.scaleChannel helper result
     */
    public Object scaleChannel(Double alpha) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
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
     * The Color.scaleChannel helper result
     *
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.scaleChannel helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object scaleChannel(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return scaleChannel(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.scaleChannel helper result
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
     * The Color.setComponent helper result
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent() throws ApiException {
        return setComponent(ColorOptions.builder().build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.setComponent helper result
     */
    public Object setComponent(Double alpha) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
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
     * The Color.setComponent helper result
     *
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.setComponent helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object setComponent(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return setComponent(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.setComponent helper result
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
     * The Color.shade helper result
     *
     * @return The Color.shade helper result
     */
    public Object shade() throws ApiException {
        return shade(ColorOptions.builder().build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.shade helper result
     */
    public Object shade(Double alpha) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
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
     * The Color.shade helper result
     *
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.shade helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object shade(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return shade(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.shade helper result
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
     * The Color.tint helper result
     *
     * @return The Color.tint helper result
     */
    public Object tint() throws ApiException {
        return tint(ColorOptions.builder().build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.tint helper result
     */
    public Object tint(Double alpha) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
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
     * The Color.tint helper result
     *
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.tint helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object tint(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return tint(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.tint helper result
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
     * The Color.toSpace helper result
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace() throws ApiException {
        return toSpace(ColorOptions.builder().build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.toSpace helper result
     */
    public Object toSpace(Double alpha) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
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
     * The Color.toSpace helper result
     *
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.toSpace helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object toSpace(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return toSpace(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.toSpace helper result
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
     * The Color.transparentize helper result
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize() throws ApiException {
        return transparentize(ColorOptions.builder().build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.transparentize helper result
     */
    public Object transparentize(Double alpha) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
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
     * The Color.transparentize helper result
     *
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.transparentize helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object transparentize(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return transparentize(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.transparentize helper result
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
     * The Color.withAlpha helper result
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha() throws ApiException {
        return withAlpha(ColorOptions.builder().build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     *
     * @return The Color.withAlpha helper result
     */
    public Object withAlpha(Double alpha) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).build());
    }

    /**
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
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
     * The Color.withAlpha helper result
     *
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).build());
    }

    /**
     * The Color.withAlpha helper result
     *
     * @param alpha The target alpha.
     * @param amount The operation amount/weight.
     * @param channel A color keyframe channel.
     * @param color The `color` value.
     * @param component The component index for setComponent.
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
    public Object withAlpha(Double alpha, Double amount, Object channel, Color4 color, Integer component, Integer count, Double degrees, Object delta, Double end, Object factor, Object max, Object min, String op, Color4 other, Boolean repeat, Integer seed, String space, Double start, List<ColorStopInput> stops, Double t, Object value, Double weight) throws ApiException {
        return withAlpha(ColorOptions.builder().alpha(alpha).amount(amount).channel(channel).color(color).component(component).count(count).degrees(degrees).delta(delta).end(end).factor(factor).max(max).min(min).op(op).other(other).repeat(repeat).seed(seed).space(space).start(start).stops(stops).t(t).value(value).weight(weight).build());
    }

    /**
     * The Color.withAlpha helper result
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
