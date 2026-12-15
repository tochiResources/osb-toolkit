package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ColorAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ColorAdjustHueRequest;
import moe.tochi.osbtk.model.ColorApplyChannelRequest;
import moe.tochi.osbtk.model.ColorApplyRequest;
import moe.tochi.osbtk.model.ColorComplementRequest;
import moe.tochi.osbtk.model.ColorDarkenRequest;
import moe.tochi.osbtk.model.ColorDesaturateRequest;
import moe.tochi.osbtk.model.ColorFadeInRequest;
import moe.tochi.osbtk.model.ColorFadeOutRequest;
import moe.tochi.osbtk.model.ColorFadeRequest;
import moe.tochi.osbtk.model.ColorFromSpaceRequest;
import moe.tochi.osbtk.model.ColorGradientChannelRequest;
import moe.tochi.osbtk.model.ColorGradientRequest;
import moe.tochi.osbtk.model.ColorGrayscaleRequest;
import moe.tochi.osbtk.model.ColorInvertRequest;
import moe.tochi.osbtk.model.ColorLightenRequest;
import moe.tochi.osbtk.model.ColorMixRequest;
import moe.tochi.osbtk.model.ColorOffsetChannelRequest;
import moe.tochi.osbtk.model.ColorOffsetRequest;
import moe.tochi.osbtk.model.ColorOpacifyRequest;
import moe.tochi.osbtk.model.ColorRandomizeChannelRequest;
import moe.tochi.osbtk.model.ColorRandomizeRequest;
import moe.tochi.osbtk.model.ColorRotateHueRequest;
import moe.tochi.osbtk.model.ColorSaturateRequest;
import moe.tochi.osbtk.model.ColorScaleChannelRequest;
import moe.tochi.osbtk.model.ColorScaleRequest;
import moe.tochi.osbtk.model.ColorSetComponentRequest;
import moe.tochi.osbtk.model.ColorShadeRequest;
import moe.tochi.osbtk.model.ColorStopInput;
import moe.tochi.osbtk.model.ColorTintRequest;
import moe.tochi.osbtk.model.ColorToSpaceRequest;
import moe.tochi.osbtk.model.ColorTransparentizeRequest;
import moe.tochi.osbtk.model.ColorWithAlphaRequest;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.client.ColorAdjustHueOptions;
import moe.tochi.osbtk.client.ColorApplyChannelOptions;
import moe.tochi.osbtk.client.ColorApplyOptions;
import moe.tochi.osbtk.client.ColorComplementOptions;
import moe.tochi.osbtk.client.ColorDarkenOptions;
import moe.tochi.osbtk.client.ColorDesaturateOptions;
import moe.tochi.osbtk.client.ColorFadeInOptions;
import moe.tochi.osbtk.client.ColorFadeOptions;
import moe.tochi.osbtk.client.ColorFadeOutOptions;
import moe.tochi.osbtk.client.ColorFromSpaceOptions;
import moe.tochi.osbtk.client.ColorGradientChannelOptions;
import moe.tochi.osbtk.client.ColorGradientOptions;
import moe.tochi.osbtk.client.ColorGrayscaleOptions;
import moe.tochi.osbtk.client.ColorInvertOptions;
import moe.tochi.osbtk.client.ColorLightenOptions;
import moe.tochi.osbtk.client.ColorMixOptions;
import moe.tochi.osbtk.client.ColorOffsetChannelOptions;
import moe.tochi.osbtk.client.ColorOffsetOptions;
import moe.tochi.osbtk.client.ColorOpacifyOptions;
import moe.tochi.osbtk.client.ColorRandomizeChannelOptions;
import moe.tochi.osbtk.client.ColorRandomizeOptions;
import moe.tochi.osbtk.client.ColorRotateHueOptions;
import moe.tochi.osbtk.client.ColorSaturateOptions;
import moe.tochi.osbtk.client.ColorScaleChannelOptions;
import moe.tochi.osbtk.client.ColorScaleOptions;
import moe.tochi.osbtk.client.ColorSetComponentOptions;
import moe.tochi.osbtk.client.ColorShadeOptions;
import moe.tochi.osbtk.client.ColorTintOptions;
import moe.tochi.osbtk.client.ColorToSpaceOptions;
import moe.tochi.osbtk.client.ColorTransparentizeOptions;
import moe.tochi.osbtk.client.ColorWithAlphaOptions;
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
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.adjustHue helper result
     */
    public moe.tochi.osbtk.model.Color4 adjustHue(Color4 color, Double degrees) throws ApiException {
        return adjustHue(ColorAdjustHueOptions.builder().color(color).degrees(degrees).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.adjustHue` request.
     *
     * @return The Color.adjustHue helper result
     */
    public moe.tochi.osbtk.model.Color4 adjustHue(ColorAdjustHueOptions options) throws ApiException {
        return api.adjustHue(new ColorAdjustHueRequest()
            .color(options.color)
            .degrees(options.degrees)).getValue();
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component, Double degrees) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space, Double value) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).value(value).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param color The input color.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     * @param weight The mixing weight.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(Color4 color, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space, Double value, Double weight) throws ApiException {
        return apply(ColorApplyOptions.builder().color(color).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).value(value).weight(weight).build());
    }

    /**
     * Apply a named color operation to a single color.
     *
     * @param options A `Color.apply` request.
     *
     * @return The Color.apply helper result
     */
    public moe.tochi.osbtk.model.Color4 apply(ColorApplyOptions options) throws ApiException {
        return api.apply(new ColorApplyRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .color(options.color)
            .component(options.component)
            .degrees(options.degrees)
            .op(options.op)
            .other(options.other)
            .space(options.space)
            .value(options.value)
            .weight(options.weight)).getValue();
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component, Double degrees) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space, Double value) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).value(value).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param channel The color keyframe channel.
     * @param op The named color operation.
     * @param alpha The target alpha.
     * @param amount The operation amount.
     * @param component The component index.
     * @param degrees The hue rotation in degrees.
     * @param other The `other` value.
     * @param space The color space.
     * @param value The component value.
     * @param weight The mixing weight.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(Channel2d channel, String op, Double alpha, Double amount, Integer component, Double degrees, Color4 other, String space, Double value, Double weight) throws ApiException {
        return applyChannel(ColorApplyChannelOptions.builder().channel(channel).op(op).alpha(alpha).amount(amount).component(component).degrees(degrees).other(other).space(space).value(value).weight(weight).build());
    }

    /**
     * Apply a named color operation to every keyframe in a color channel.
     *
     * @param options A `Color.applyChannel` request.
     *
     * @return The Color.applyChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d applyChannel(ColorApplyChannelOptions options) throws ApiException {
        return api.applyChannel(new ColorApplyChannelRequest()
            .alpha(options.alpha)
            .amount(options.amount)
            .channel(options.channel)
            .component(options.component)
            .degrees(options.degrees)
            .op(options.op)
            .other(options.other)
            .space(options.space)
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
     * @param color The input color.
     *
     * @return The Color.complement helper result
     */
    public moe.tochi.osbtk.model.Color4 complement(Color4 color) throws ApiException {
        return complement(ColorComplementOptions.builder().color(color).build());
    }

    /**
     * Return the color with its HSL hue rotated by 180 degrees.
     *
     * @param options A `Color.complement` request.
     *
     * @return The Color.complement helper result
     */
    public moe.tochi.osbtk.model.Color4 complement(ColorComplementOptions options) throws ApiException {
        return api.complement(new ColorComplementRequest()
            .color(options.color)).getValue();
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.darken helper result
     */
    public moe.tochi.osbtk.model.Color4 darken(Double amount, Color4 color) throws ApiException {
        return darken(ColorDarkenOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Reduce a color's HSL lightness by the given amount.
     *
     * @param options A `Color.darken` request.
     *
     * @return The Color.darken helper result
     */
    public moe.tochi.osbtk.model.Color4 darken(ColorDarkenOptions options) throws ApiException {
        return api.darken(new ColorDarkenRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.desaturate helper result
     */
    public moe.tochi.osbtk.model.Color4 desaturate(Double amount, Color4 color) throws ApiException {
        return desaturate(ColorDesaturateOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Reduce a color's HSL saturation by the given amount.
     *
     * @param options A `Color.desaturate` request.
     *
     * @return The Color.desaturate helper result
     */
    public moe.tochi.osbtk.model.Color4 desaturate(ColorDesaturateOptions options) throws ApiException {
        return api.desaturate(new ColorDesaturateRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @return The Color.fade helper result
     */
    public moe.tochi.osbtk.model.Color4 fade(Double alpha, Color4 color) throws ApiException {
        return fade(ColorFadeOptions.builder().alpha(alpha).color(color).build());
    }

    /**
     * Set a color's alpha channel to the given alpha value.
     *
     * @param options A `Color.fade` request.
     *
     * @return The Color.fade helper result
     */
    public moe.tochi.osbtk.model.Color4 fade(ColorFadeOptions options) throws ApiException {
        return api.fade(new ColorFadeRequest()
            .alpha(options.alpha)
            .color(options.color)).getValue();
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.fadeIn helper result
     */
    public moe.tochi.osbtk.model.Color4 fadeIn(Double amount, Color4 color) throws ApiException {
        return fadeIn(ColorFadeInOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Raise a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeIn` request.
     *
     * @return The Color.fadeIn helper result
     */
    public moe.tochi.osbtk.model.Color4 fadeIn(ColorFadeInOptions options) throws ApiException {
        return api.fadeIn(new ColorFadeInRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.fadeOut helper result
     */
    public moe.tochi.osbtk.model.Color4 fadeOut(Double amount, Color4 color) throws ApiException {
        return fadeOut(ColorFadeOutOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Lower a color's alpha channel by the given amount.
     *
     * @param options A `Color.fadeOut` request.
     *
     * @return The Color.fadeOut helper result
     */
    public moe.tochi.osbtk.model.Color4 fadeOut(ColorFadeOutOptions options) throws ApiException {
        return api.fadeOut(new ColorFadeOutRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     *
     * @return The Color.fromSpace helper result
     */
    public moe.tochi.osbtk.model.Color4 fromSpace(List<Double> value) throws ApiException {
        return fromSpace(ColorFromSpaceOptions.builder().value(value).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param value The color components in the source space.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.fromSpace helper result
     */
    public moe.tochi.osbtk.model.Color4 fromSpace(List<Double> value, String space) throws ApiException {
        return fromSpace(ColorFromSpaceOptions.builder().value(value).space(space).build());
    }

    /**
     * Convert an (x, y, z, w) tuple from the chosen color space back to a color.
     *
     * @param options A `Color.fromSpace` request.
     *
     * @return The Color.fromSpace helper result
     */
    public moe.tochi.osbtk.model.Color4 fromSpace(ColorFromSpaceOptions options) throws ApiException {
        return api.fromSpace(new ColorFromSpaceRequest()
            .space(options.space)
            .value(options.value)).getValue();
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     *
     * @return The Color.gradient helper result
     */
    public moe.tochi.osbtk.model.Color4 gradient(List<ColorStopInput> stops, Double t) throws ApiException {
        return gradient(ColorGradientOptions.builder().stops(stops).t(t).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     *
     * @return The Color.gradient helper result
     */
    public moe.tochi.osbtk.model.Color4 gradient(List<ColorStopInput> stops, Double t, Boolean repeat) throws ApiException {
        return gradient(ColorGradientOptions.builder().stops(stops).t(t).repeat(repeat).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param stops The gradient stops.
     * @param t The sample time.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.gradient helper result
     */
    public moe.tochi.osbtk.model.Color4 gradient(List<ColorStopInput> stops, Double t, Boolean repeat, String space) throws ApiException {
        return gradient(ColorGradientOptions.builder().stops(stops).t(t).repeat(repeat).space(space).build());
    }

    /**
     * Sample a multi-stop gradient at a normalized time in the chosen color space.
     *
     * @param options A `Color.gradient` request.
     *
     * @return The Color.gradient helper result
     */
    public moe.tochi.osbtk.model.Color4 gradient(ColorGradientOptions options) throws ApiException {
        return api.gradient(new ColorGradientRequest()
            .repeat(options.repeat)
            .space(options.space)
            .stops(options.stops)
            .t(options.t)).getValue();
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops, Integer count) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).count(count).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops, Integer count, Double end) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).count(count).end(end).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops, Integer count, Double end, Boolean repeat) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).count(count).end(end).repeat(repeat).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops, Integer count, Double end, Boolean repeat, String space) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).count(count).end(end).repeat(repeat).space(space).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param stops The gradient stops.
     * @param count The sample count (default `16`).
     * @param end The range end.
     * @param repeat Whether the gradient repeats.
     * @param space The color space (default `rgb`).
     * @param start The range start.
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(List<ColorStopInput> stops, Integer count, Double end, Boolean repeat, String space, Double start) throws ApiException {
        return gradientChannel(ColorGradientChannelOptions.builder().stops(stops).count(count).end(end).repeat(repeat).space(space).start(start).build());
    }

    /**
     * Build a color keyframe channel by sampling a gradient across a time range.
     *
     * @param options A `Color.gradientChannel` request.
     *
     * @return The Color.gradientChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d gradientChannel(ColorGradientChannelOptions options) throws ApiException {
        return api.gradientChannel(new ColorGradientChannelRequest()
            .count(options.count)
            .end(options.end)
            .repeat(options.repeat)
            .space(options.space)
            .start(options.start)
            .stops(options.stops)).getValue();
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param color The input color.
     *
     * @return The Color.grayscale helper result
     */
    public moe.tochi.osbtk.model.Color4 grayscale(Color4 color) throws ApiException {
        return grayscale(ColorGrayscaleOptions.builder().color(color).build());
    }

    /**
     * Drop HSL saturation to zero while preserving lightness and alpha.
     *
     * @param options A `Color.grayscale` request.
     *
     * @return The Color.grayscale helper result
     */
    public moe.tochi.osbtk.model.Color4 grayscale(ColorGrayscaleOptions options) throws ApiException {
        return api.grayscale(new ColorGrayscaleRequest()
            .color(options.color)).getValue();
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param color The input color.
     *
     * @return The Color.invert helper result
     */
    public moe.tochi.osbtk.model.Color4 invert(Color4 color) throws ApiException {
        return invert(ColorInvertOptions.builder().color(color).build());
    }

    /**
     * Invert RGB channels while keeping alpha unchanged.
     *
     * @param options A `Color.invert` request.
     *
     * @return The Color.invert helper result
     */
    public moe.tochi.osbtk.model.Color4 invert(ColorInvertOptions options) throws ApiException {
        return api.invert(new ColorInvertRequest()
            .color(options.color)).getValue();
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.lighten helper result
     */
    public moe.tochi.osbtk.model.Color4 lighten(Double amount, Color4 color) throws ApiException {
        return lighten(ColorLightenOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Raise a color's HSL lightness by the given amount.
     *
     * @param options A `Color.lighten` request.
     *
     * @return The Color.lighten helper result
     */
    public moe.tochi.osbtk.model.Color4 lighten(ColorLightenOptions options) throws ApiException {
        return api.lighten(new ColorLightenRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     *
     * @return The Color.mix helper result
     */
    public moe.tochi.osbtk.model.Color4 mix(Color4 color, Color4 other) throws ApiException {
        return mix(ColorMixOptions.builder().color(color).other(other).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.mix helper result
     */
    public moe.tochi.osbtk.model.Color4 mix(Color4 color, Color4 other, String space) throws ApiException {
        return mix(ColorMixOptions.builder().color(color).other(other).space(space).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param color The input color.
     * @param other The second color.
     * @param space The color space (default `rgb`).
     * @param weight The mixing weight (default `0.5`).
     *
     * @return The Color.mix helper result
     */
    public moe.tochi.osbtk.model.Color4 mix(Color4 color, Color4 other, String space, Double weight) throws ApiException {
        return mix(ColorMixOptions.builder().color(color).other(other).space(space).weight(weight).build());
    }

    /**
     * Blend two colors using a weighted mix that accounts for alpha.
     *
     * @param options A `Color.mix` request.
     *
     * @return The Color.mix helper result
     */
    public moe.tochi.osbtk.model.Color4 mix(ColorMixOptions options) throws ApiException {
        return api.mix(new ColorMixRequest()
            .color(options.color)
            .other(options.other)
            .space(options.space)
            .weight(options.weight)).getValue();
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     *
     * @return The Color.offset helper result
     */
    public moe.tochi.osbtk.model.Color4 offset(Color4 color, List<Double> delta) throws ApiException {
        return offset(ColorOffsetOptions.builder().color(color).delta(delta).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param color The input color.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.offset helper result
     */
    public moe.tochi.osbtk.model.Color4 offset(Color4 color, List<Double> delta, String space) throws ApiException {
        return offset(ColorOffsetOptions.builder().color(color).delta(delta).space(space).build());
    }

    /**
     * Add a per-component (x, y, z, w) delta to a color in the chosen color space.
     *
     * @param options A `Color.offset` request.
     *
     * @return The Color.offset helper result
     */
    public moe.tochi.osbtk.model.Color4 offset(ColorOffsetOptions options) throws ApiException {
        return api.offset(new ColorOffsetRequest()
            .color(options.color)
            .delta(options.delta)
            .space(options.space)).getValue();
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     *
     * @return The Color.offsetChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d offsetChannel(Channel2d channel, List<Double> delta) throws ApiException {
        return offsetChannel(ColorOffsetChannelOptions.builder().channel(channel).delta(delta).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param channel The color keyframe channel.
     * @param delta The per-component delta.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.offsetChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d offsetChannel(Channel2d channel, List<Double> delta, String space) throws ApiException {
        return offsetChannel(ColorOffsetChannelOptions.builder().channel(channel).delta(delta).space(space).build());
    }

    /**
     * Offset every keyframe in a color channel by a per-component delta.
     *
     * @param options A `Color.offsetChannel` request.
     *
     * @return The Color.offsetChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d offsetChannel(ColorOffsetChannelOptions options) throws ApiException {
        return api.offsetChannel(new ColorOffsetChannelRequest()
            .channel(options.channel)
            .delta(options.delta)
            .space(options.space)).getValue();
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.opacify helper result
     */
    public moe.tochi.osbtk.model.Color4 opacify(Double amount, Color4 color) throws ApiException {
        return opacify(ColorOpacifyOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Increase a color's alpha channel by the given amount.
     *
     * @param options A `Color.opacify` request.
     *
     * @return The Color.opacify helper result
     */
    public moe.tochi.osbtk.model.Color4 opacify(ColorOpacifyOptions options) throws ApiException {
        return api.opacify(new ColorOpacifyRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(Color4 color) throws ApiException {
        return randomize(ColorRandomizeOptions.builder().color(color).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(Color4 color, List<Double> max) throws ApiException {
        return randomize(ColorRandomizeOptions.builder().color(color).max(max).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(Color4 color, List<Double> max, List<Double> min) throws ApiException {
        return randomize(ColorRandomizeOptions.builder().color(color).max(max).min(min).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(Color4 color, List<Double> max, List<Double> min, Long seed) throws ApiException {
        return randomize(ColorRandomizeOptions.builder().color(color).max(max).min(min).seed(seed).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param color The input color.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(Color4 color, List<Double> max, List<Double> min, Long seed, String space) throws ApiException {
        return randomize(ColorRandomizeOptions.builder().color(color).max(max).min(min).seed(seed).space(space).build());
    }

    /**
     * Jitter a color's components within seeded per-component ranges in the chosen space.
     *
     * @param options A `Color.randomize` request.
     *
     * @return The Color.randomize helper result
     */
    public moe.tochi.osbtk.model.Color4 randomize(ColorRandomizeOptions options) throws ApiException {
        return api.randomize(new ColorRandomizeRequest()
            .color(options.color)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)
            .space(options.space)).getValue();
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(Channel2d channel) throws ApiException {
        return randomizeChannel(ColorRandomizeChannelOptions.builder().channel(channel).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(Channel2d channel, List<Double> max) throws ApiException {
        return randomizeChannel(ColorRandomizeChannelOptions.builder().channel(channel).max(max).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(Channel2d channel, List<Double> max, List<Double> min) throws ApiException {
        return randomizeChannel(ColorRandomizeChannelOptions.builder().channel(channel).max(max).min(min).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(Channel2d channel, List<Double> max, List<Double> min, Long seed) throws ApiException {
        return randomizeChannel(ColorRandomizeChannelOptions.builder().channel(channel).max(max).min(min).seed(seed).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param channel The color keyframe channel.
     * @param max The maximum component offset.
     * @param min The minimum component offset.
     * @param seed The deterministic randomization seed.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(Channel2d channel, List<Double> max, List<Double> min, Long seed, String space) throws ApiException {
        return randomizeChannel(ColorRandomizeChannelOptions.builder().channel(channel).max(max).min(min).seed(seed).space(space).build());
    }

    /**
     * Jitter every keyframe of a color channel within seeded per-component ranges.
     *
     * @param options A `Color.randomizeChannel` request.
     *
     * @return The Color.randomizeChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d randomizeChannel(ColorRandomizeChannelOptions options) throws ApiException {
        return api.randomizeChannel(new ColorRandomizeChannelRequest()
            .channel(options.channel)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)
            .space(options.space)).getValue();
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param color The input color.
     * @param degrees The hue rotation in degrees.
     *
     * @return The Color.rotateHue helper result
     */
    public moe.tochi.osbtk.model.Color4 rotateHue(Color4 color, Double degrees) throws ApiException {
        return rotateHue(ColorRotateHueOptions.builder().color(color).degrees(degrees).build());
    }

    /**
     * Rotate a color's HSL hue by the given angle in degrees.
     *
     * @param options A `Color.rotateHue` request.
     *
     * @return The Color.rotateHue helper result
     */
    public moe.tochi.osbtk.model.Color4 rotateHue(ColorRotateHueOptions options) throws ApiException {
        return api.rotateHue(new ColorRotateHueRequest()
            .color(options.color)
            .degrees(options.degrees)).getValue();
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.saturate helper result
     */
    public moe.tochi.osbtk.model.Color4 saturate(Double amount, Color4 color) throws ApiException {
        return saturate(ColorSaturateOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Raise a color's HSL saturation by the given amount.
     *
     * @param options A `Color.saturate` request.
     *
     * @return The Color.saturate helper result
     */
    public moe.tochi.osbtk.model.Color4 saturate(ColorSaturateOptions options) throws ApiException {
        return api.saturate(new ColorSaturateRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     *
     * @return The Color.scale helper result
     */
    public moe.tochi.osbtk.model.Color4 scale(Color4 color, List<Double> factor) throws ApiException {
        return scale(ColorScaleOptions.builder().color(color).factor(factor).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param color The input color.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.scale helper result
     */
    public moe.tochi.osbtk.model.Color4 scale(Color4 color, List<Double> factor, String space) throws ApiException {
        return scale(ColorScaleOptions.builder().color(color).factor(factor).space(space).build());
    }

    /**
     * Multiply a color's components by a per-component factor in the chosen color space.
     *
     * @param options A `Color.scale` request.
     *
     * @return The Color.scale helper result
     */
    public moe.tochi.osbtk.model.Color4 scale(ColorScaleOptions options) throws ApiException {
        return api.scale(new ColorScaleRequest()
            .color(options.color)
            .factor(options.factor)
            .space(options.space)).getValue();
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     *
     * @return The Color.scaleChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d scaleChannel(Channel2d channel, List<Double> factor) throws ApiException {
        return scaleChannel(ColorScaleChannelOptions.builder().channel(channel).factor(factor).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param channel The color keyframe channel.
     * @param factor The per-component factor.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.scaleChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d scaleChannel(Channel2d channel, List<Double> factor, String space) throws ApiException {
        return scaleChannel(ColorScaleChannelOptions.builder().channel(channel).factor(factor).space(space).build());
    }

    /**
     * Multiply every keyframe of a color channel by a per-component factor.
     *
     * @param options A `Color.scaleChannel` request.
     *
     * @return The Color.scaleChannel helper result
     */
    public moe.tochi.osbtk.model.Channel2d scaleChannel(ColorScaleChannelOptions options) throws ApiException {
        return api.scaleChannel(new ColorScaleChannelRequest()
            .channel(options.channel)
            .factor(options.factor)
            .space(options.space)).getValue();
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     *
     * @return The Color.setComponent helper result
     */
    public moe.tochi.osbtk.model.Color4 setComponent(Color4 color, Integer component, Double value) throws ApiException {
        return setComponent(ColorSetComponentOptions.builder().color(color).component(component).value(value).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param color The input color.
     * @param component The component index.
     * @param value The new component value.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.setComponent helper result
     */
    public moe.tochi.osbtk.model.Color4 setComponent(Color4 color, Integer component, Double value, String space) throws ApiException {
        return setComponent(ColorSetComponentOptions.builder().color(color).component(component).value(value).space(space).build());
    }

    /**
     * Replace one component of a color in the chosen color space.
     *
     * @param options A `Color.setComponent` request.
     *
     * @return The Color.setComponent helper result
     */
    public moe.tochi.osbtk.model.Color4 setComponent(ColorSetComponentOptions options) throws ApiException {
        return api.setComponent(new ColorSetComponentRequest()
            .color(options.color)
            .component(options.component)
            .space(options.space)
            .value(options.value)).getValue();
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     *
     * @return The Color.shade helper result
     */
    public moe.tochi.osbtk.model.Color4 shade(Color4 color) throws ApiException {
        return shade(ColorShadeOptions.builder().color(color).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.shade helper result
     */
    public moe.tochi.osbtk.model.Color4 shade(Color4 color, String space) throws ApiException {
        return shade(ColorShadeOptions.builder().color(color).space(space).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The shade weight (default `0.5`).
     *
     * @return The Color.shade helper result
     */
    public moe.tochi.osbtk.model.Color4 shade(Color4 color, String space, Double weight) throws ApiException {
        return shade(ColorShadeOptions.builder().color(color).space(space).weight(weight).build());
    }

    /**
     * Mix a color toward black by the given weight.
     *
     * @param options A `Color.shade` request.
     *
     * @return The Color.shade helper result
     */
    public moe.tochi.osbtk.model.Color4 shade(ColorShadeOptions options) throws ApiException {
        return api.shade(new ColorShadeRequest()
            .color(options.color)
            .space(options.space)
            .weight(options.weight)).getValue();
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     *
     * @return The Color.tint helper result
     */
    public moe.tochi.osbtk.model.Color4 tint(Color4 color) throws ApiException {
        return tint(ColorTintOptions.builder().color(color).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.tint helper result
     */
    public moe.tochi.osbtk.model.Color4 tint(Color4 color, String space) throws ApiException {
        return tint(ColorTintOptions.builder().color(color).space(space).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     * @param weight The tint weight (default `0.5`).
     *
     * @return The Color.tint helper result
     */
    public moe.tochi.osbtk.model.Color4 tint(Color4 color, String space, Double weight) throws ApiException {
        return tint(ColorTintOptions.builder().color(color).space(space).weight(weight).build());
    }

    /**
     * Mix a color toward white by the given weight.
     *
     * @param options A `Color.tint` request.
     *
     * @return The Color.tint helper result
     */
    public moe.tochi.osbtk.model.Color4 tint(ColorTintOptions options) throws ApiException {
        return api.tint(new ColorTintRequest()
            .color(options.color)
            .space(options.space)
            .weight(options.weight)).getValue();
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     *
     * @return The Color.toSpace helper result
     */
    public List<Double> toSpace(Color4 color) throws ApiException {
        return toSpace(ColorToSpaceOptions.builder().color(color).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param color The input color.
     * @param space The color space (default `rgb`).
     *
     * @return The Color.toSpace helper result
     */
    public List<Double> toSpace(Color4 color, String space) throws ApiException {
        return toSpace(ColorToSpaceOptions.builder().color(color).space(space).build());
    }

    /**
     * Convert a color to an (x, y, z, w) tuple in the chosen color space.
     *
     * @param options A `Color.toSpace` request.
     *
     * @return The Color.toSpace helper result
     */
    public List<Double> toSpace(ColorToSpaceOptions options) throws ApiException {
        return api.toSpace(new ColorToSpaceRequest()
            .color(options.color)
            .space(options.space)).getValue();
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param amount The operation amount.
     * @param color The input color.
     *
     * @return The Color.transparentize helper result
     */
    public moe.tochi.osbtk.model.Color4 transparentize(Double amount, Color4 color) throws ApiException {
        return transparentize(ColorTransparentizeOptions.builder().amount(amount).color(color).build());
    }

    /**
     * Decrease a color's alpha channel by the given amount.
     *
     * @param options A `Color.transparentize` request.
     *
     * @return The Color.transparentize helper result
     */
    public moe.tochi.osbtk.model.Color4 transparentize(ColorTransparentizeOptions options) throws ApiException {
        return api.transparentize(new ColorTransparentizeRequest()
            .amount(options.amount)
            .color(options.color)).getValue();
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param alpha The target alpha.
     * @param color The input color.
     *
     * @return The Color.withAlpha helper result
     */
    public moe.tochi.osbtk.model.Color4 withAlpha(Double alpha, Color4 color) throws ApiException {
        return withAlpha(ColorWithAlphaOptions.builder().alpha(alpha).color(color).build());
    }

    /**
     * Return a color with its alpha channel set to the given value.
     *
     * @param options A `Color.withAlpha` request.
     *
     * @return The Color.withAlpha helper result
     */
    public moe.tochi.osbtk.model.Color4 withAlpha(ColorWithAlphaOptions options) throws ApiException {
        return api.withAlpha(new ColorWithAlphaRequest()
            .alpha(options.alpha)
            .color(options.color)).getValue();
    }
}
