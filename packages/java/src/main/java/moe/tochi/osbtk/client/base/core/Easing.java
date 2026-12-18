package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.EasingAPI;
import moe.tochi.osbtk.model.ApplyEasingRequest;
import moe.tochi.osbtk.model.EasingAmplifyBezierRequest;
import moe.tochi.osbtk.model.EasingAmplifyEasingRequest;
import moe.tochi.osbtk.model.EasingBezierValueRequest;
import moe.tochi.osbtk.model.EasingBlendEasingRequest;
import moe.tochi.osbtk.model.EasingComposeEasingRequest;
import moe.tochi.osbtk.model.EasingMirrorEasingRequest;
import moe.tochi.osbtk.model.EasingPingPongEasingRequest;
import moe.tochi.osbtk.model.EasingRemapEasingRequest;
import moe.tochi.osbtk.model.EasingRepeatEasingRequest;
import moe.tochi.osbtk.model.EasingReverseEasingRequest;
import moe.tochi.osbtk.model.EasingSampleBezierRequest;
import moe.tochi.osbtk.model.EasingSampleEasingRequest;
import moe.tochi.osbtk.model.EasingSegment;
import moe.tochi.osbtk.model.EasingStaggerEasingRequest;
import moe.tochi.osbtk.model.EasingStretchEasingRequest;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.EasingValueRequest;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.client.ApplyEasingOptions;
import moe.tochi.osbtk.client.EasingAmplifyBezierOptions;
import moe.tochi.osbtk.client.EasingAmplifyEasingOptions;
import moe.tochi.osbtk.client.EasingBezierValueOptions;
import moe.tochi.osbtk.client.EasingBlendEasingOptions;
import moe.tochi.osbtk.client.EasingComposeEasingOptions;
import moe.tochi.osbtk.client.EasingMirrorEasingOptions;
import moe.tochi.osbtk.client.EasingPingPongEasingOptions;
import moe.tochi.osbtk.client.EasingRemapEasingOptions;
import moe.tochi.osbtk.client.EasingRepeatEasingOptions;
import moe.tochi.osbtk.client.EasingReverseEasingOptions;
import moe.tochi.osbtk.client.EasingSampleBezierOptions;
import moe.tochi.osbtk.client.EasingSampleEasingOptions;
import moe.tochi.osbtk.client.EasingStaggerEasingOptions;
import moe.tochi.osbtk.client.EasingStretchEasingOptions;
import moe.tochi.osbtk.client.EasingValueOptions;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Easing` base client.
 */
public abstract class Easing {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public static double amplifyBezier(Double x1, Double y1, Double x2, Double y2, Double t) throws ApiException {
        return amplifyBezier(EasingAmplifyBezierOptions.builder().x1(x1).y1(y1).x2(x2).y2(y2).t(t).build());
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public static double amplifyBezier(Double x1, Double y1, Double x2, Double y2, Double t, EasingAmplifyBezierOptions.Builder options) throws ApiException {
        return amplifyBezier(options.x1(x1).y1(y1).x2(x2).y2(y2).t(t).build());
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public static double amplifyBezier(EasingAmplifyBezierOptions options) throws ApiException {
        return new EasingAPI(configuration()).amplifyBezier(new EasingAmplifyBezierRequest()
            .amount(options.amount)
            .t(options.t)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param amount The amplification amount.
     *
     * @return The amplified easing value
     */
    public static double amplifyEasing(OsbEasing easing, Double t, Double amount) throws ApiException {
        return amplifyEasing(EasingAmplifyEasingOptions.builder().easing(easing).t(t).amount(amount).build());
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @return The amplified easing value
     */
    public static double amplifyEasing(EasingAmplifyEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).amplifyEasing(new EasingAmplifyEasingRequest()
            .amount(options.amount)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value at `t`
     */
    public static double applyEasing(OsbEasing easing, Double t) throws ApiException {
        return applyEasing(ApplyEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @return The eased value at `t`
     */
    public static double applyEasing(ApplyEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).applyEasing(new ApplyEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param t The normalized time.
     *
     * @return The cubic-bezier easing value at `t`
     */
    public static double bezierValue(Double x1, Double y1, Double x2, Double y2, Double t) throws ApiException {
        return bezierValue(EasingBezierValueOptions.builder().x1(x1).y1(y1).x2(x2).y2(y2).t(t).build());
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @return The cubic-bezier easing value at `t`
     */
    public static double bezierValue(EasingBezierValueOptions options) throws ApiException {
        return new EasingAPI(configuration()).bezierValue(new EasingBezierValueRequest()
            .t(options.t)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     *
     * @return The blended easing value
     */
    public static double blendEasing(OsbEasing a, OsbEasing b, Double t) throws ApiException {
        return blendEasing(EasingBlendEasingOptions.builder().a(a).b(b).t(t).build());
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param a The first easing.
     * @param b The second easing.
     * @param t The normalized time.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The blended easing value
     */
    public static double blendEasing(OsbEasing a, OsbEasing b, Double t, EasingBlendEasingOptions.Builder options) throws ApiException {
        return blendEasing(options.a(a).b(b).t(t).build());
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @return The blended easing value
     */
    public static double blendEasing(EasingBlendEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).blendEasing(new EasingBlendEasingRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .t(options.t)).getValue();
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The scalar easing value or sample list returned by the invoked easing helper
     */
    public static Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The scalar easing value or sample list returned by the invoked easing helper
     */
    public static Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The scalar easing value or sample list returned by the invoked easing helper
     */
    public static Object call(HelperOptions options) throws ApiException {
        return new EasingAPI(configuration()).call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param outer The outer easing.
     * @param inner The inner easing.
     * @param t The normalized time.
     *
     * @return The composed easing value
     */
    public static double composeEasing(OsbEasing outer, OsbEasing inner, Double t) throws ApiException {
        return composeEasing(EasingComposeEasingOptions.builder().outer(outer).inner(inner).t(t).build());
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @return The composed easing value
     */
    public static double composeEasing(EasingComposeEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).composeEasing(new EasingComposeEasingRequest()
            .inner(options.inner)
            .outer(options.outer)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public static double easingValue(Double t) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public static double easingValue(Double t, moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public static double easingValue(Double t, moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public static double easingValue(Double t, moe.tochi.osbtk.model.Easing easing) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public static double easingValue(EasingValueOptions options) throws ApiException {
        return new EasingAPI(configuration()).easingValue(new EasingValueRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @return The mirrored easing value
     */
    public static double mirrorEasing(OsbEasing easing, Double t) throws ApiException {
        return mirrorEasing(EasingMirrorEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @return The mirrored easing value
     */
    public static double mirrorEasing(EasingMirrorEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).mirrorEasing(new EasingMirrorEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @return The ping-ponged easing value
     */
    public static double pingPongEasing(OsbEasing easing, Double t) throws ApiException {
        return pingPongEasing(EasingPingPongEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @return The ping-ponged easing value
     */
    public static double pingPongEasing(EasingPingPongEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).pingPongEasing(new EasingPingPongEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param segments The piecewise remap segments.
     * @param t The normalized time.
     *
     * @return The remapped easing value
     */
    public static double remapEasing(List<EasingSegment> segments, Double t) throws ApiException {
        return remapEasing(EasingRemapEasingOptions.builder().segments(segments).t(t).build());
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @return The remapped easing value
     */
    public static double remapEasing(EasingRemapEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).remapEasing(new EasingRemapEasingRequest()
            .segments(options.segments)
            .t(options.t)).getValue();
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @return The repeated easing value
     */
    public static double repeatEasing(OsbEasing easing, Double t) throws ApiException {
        return repeatEasing(EasingRepeatEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The repeated easing value
     */
    public static double repeatEasing(OsbEasing easing, Double t, EasingRepeatEasingOptions.Builder options) throws ApiException {
        return repeatEasing(options.easing(easing).t(t).build());
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @return The repeated easing value
     */
    public static double repeatEasing(EasingRepeatEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).repeatEasing(new EasingRepeatEasingRequest()
            .count(options.count)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     *
     * @return The time-reversed easing value
     */
    public static double reverseEasing(OsbEasing easing, Double t) throws ApiException {
        return reverseEasing(EasingReverseEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @return The time-reversed easing value
     */
    public static double reverseEasing(EasingReverseEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).reverseEasing(new EasingReverseEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public static List<Double> sampleBezier(Double x1, Double y1, Double x2, Double y2) throws ApiException {
        return sampleBezier(EasingSampleBezierOptions.builder().x1(x1).y1(y1).x2(x2).y2(y2).build());
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public static List<Double> sampleBezier(Double x1, Double y1, Double x2, Double y2, EasingSampleBezierOptions.Builder options) throws ApiException {
        return sampleBezier(options.x1(x1).y1(y1).x2(x2).y2(y2).build());
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public static List<Double> sampleBezier(EasingSampleBezierOptions options) throws ApiException {
        return new EasingAPI(configuration()).sampleBezier(new EasingSampleBezierRequest()
            .count(options.count)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     *
     * @return The evenly spaced easing samples
     */
    public static List<Double> sampleEasing(OsbEasing easing) throws ApiException {
        return sampleEasing(EasingSampleEasingOptions.builder().easing(easing).build());
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The evenly spaced easing samples
     */
    public static List<Double> sampleEasing(OsbEasing easing, EasingSampleEasingOptions.Builder options) throws ApiException {
        return sampleEasing(options.easing(easing).build());
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @return The evenly spaced easing samples
     */
    public static List<Double> sampleEasing(EasingSampleEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).sampleEasing(new EasingSampleEasingRequest()
            .count(options.count)
            .easing(options.easing)).getValue();
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @return The stagger offset in milliseconds
     */
    public static double staggerEasing(Integer index, Double step) throws ApiException {
        return staggerEasing(EasingStaggerEasingOptions.builder().index(index).step(step).build());
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @return The stagger offset in milliseconds
     */
    public static double staggerEasing(EasingStaggerEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).staggerEasing(new EasingStaggerEasingRequest()
            .index(options.index)
            .step(options.step)).getValue();
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param easing The easing function.
     * @param t The normalized time.
     * @param from The remap range start.
     * @param to The remap range end.
     *
     * @return The eased value over the remapped subrange
     */
    public static double stretchEasing(OsbEasing easing, Double t, Double from, Double to) throws ApiException {
        return stretchEasing(EasingStretchEasingOptions.builder().easing(easing).t(t).from(from).to(to).build());
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @return The eased value over the remapped subrange
     */
    public static double stretchEasing(EasingStretchEasingOptions options) throws ApiException {
        return new EasingAPI(configuration()).stretchEasing(new EasingStretchEasingRequest()
            .easing(options.easing)
            .from(options.from)
            .t(options.t)
            .to(options.to)).getValue();
    }
}
