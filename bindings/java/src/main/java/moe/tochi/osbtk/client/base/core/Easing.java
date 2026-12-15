package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.EasingAPI;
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
import moe.tochi.osbtk.model.EasingSegmentInput;
import moe.tochi.osbtk.model.EasingStaggerEasingRequest;
import moe.tochi.osbtk.model.EasingStretchEasingRequest;
import moe.tochi.osbtk.model.HelperRequest;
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
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The abstract OsbClient `Easing` base client.
 */
public abstract class Easing implements AutoCloseable {
    private final EasingAPI api;

    /**
     * Creates a Easing base client.
     *
     * @param api the Easing API
     */
    protected Easing(EasingAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public double amplifyBezier(Double t, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return amplifyBezier(EasingAmplifyBezierOptions.builder().t(t).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param amount The amplification amount (default `2`).
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public double amplifyBezier(Double t, Double x1, Double x2, Double y1, Double y2, Double amount) throws ApiException {
        return amplifyBezier(EasingAmplifyBezierOptions.builder().t(t).x1(x1).x2(x2).y1(y1).y2(y2).amount(amount).build());
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @return The amplified cubic-bezier easing value at `t`
     */
    public double amplifyBezier(EasingAmplifyBezierOptions options) throws ApiException {
        return api.amplifyBezier(new EasingAmplifyBezierRequest()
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
     * @param options Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @return The amplified easing value
     */
    public double amplifyEasing(EasingAmplifyEasingOptions options) throws ApiException {
        return api.amplifyEasing(new EasingAmplifyEasingRequest()
            .amount(options.amount)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param t The normalized time.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The cubic-bezier easing value at `t`
     */
    public double bezierValue(Double t, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return bezierValue(EasingBezierValueOptions.builder().t(t).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @return The cubic-bezier easing value at `t`
     */
    public double bezierValue(EasingBezierValueOptions options) throws ApiException {
        return api.bezierValue(new EasingBezierValueRequest()
            .t(options.t)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @return The blended easing value
     */
    public double blendEasing(EasingBlendEasingOptions options) throws ApiException {
        return api.blendEasing(new EasingBlendEasingRequest()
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
    public Object call(String name) throws ApiException {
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
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The scalar easing value or sample list returned by the invoked easing helper
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options Compose two easing functions as outer(inner(t)).
     *
     * @return The composed easing value
     */
    public double composeEasing(EasingComposeEasingOptions options) throws ApiException {
        return api.composeEasing(new EasingComposeEasingRequest()
            .inner(options.inner)
            .outer(options.outer)
            .t(options.t)).getValue();
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @return The mirrored easing value
     */
    public double mirrorEasing(EasingMirrorEasingOptions options) throws ApiException {
        return api.mirrorEasing(new EasingMirrorEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options Run an easing forward over the first half and backward over the second.
     *
     * @return The ping-ponged easing value
     */
    public double pingPongEasing(EasingPingPongEasingOptions options) throws ApiException {
        return api.pingPongEasing(new EasingPingPongEasingRequest()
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
    public double remapEasing(List<EasingSegmentInput> segments, Double t) throws ApiException {
        return remapEasing(EasingRemapEasingOptions.builder().segments(segments).t(t).build());
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options Evaluate a piecewise easing remap defined by segments.
     *
     * @return The remapped easing value
     */
    public double remapEasing(EasingRemapEasingOptions options) throws ApiException {
        return api.remapEasing(new EasingRemapEasingRequest()
            .segments(options.segments)
            .t(options.t)).getValue();
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options Tile an easing function a number of times across normalized time.
     *
     * @return The repeated easing value
     */
    public double repeatEasing(EasingRepeatEasingOptions options) throws ApiException {
        return api.repeatEasing(new EasingRepeatEasingRequest()
            .count(options.count)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @return The time-reversed easing value
     */
    public double reverseEasing(EasingReverseEasingOptions options) throws ApiException {
        return api.reverseEasing(new EasingReverseEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public List<Double> sampleBezier(Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return sampleBezier(EasingSampleBezierOptions.builder().x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param count The sample count (default `8`).
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public List<Double> sampleBezier(Double x1, Double x2, Double y1, Double y2, Integer count) throws ApiException {
        return sampleBezier(EasingSampleBezierOptions.builder().x1(x1).x2(x2).y1(y1).y2(y2).count(count).build());
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options Sample a cubic-bezier easing curve into a list of values.
     *
     * @return The evenly spaced cubic-bezier samples
     */
    public List<Double> sampleBezier(EasingSampleBezierOptions options) throws ApiException {
        return api.sampleBezier(new EasingSampleBezierRequest()
            .count(options.count)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options Sample a named easing function into a list of evenly spaced values.
     *
     * @return The evenly spaced easing samples
     */
    public List<Double> sampleEasing(EasingSampleEasingOptions options) throws ApiException {
        return api.sampleEasing(new EasingSampleEasingRequest()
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
    public double staggerEasing(Integer index, Double step) throws ApiException {
        return staggerEasing(EasingStaggerEasingOptions.builder().index(index).step(step).build());
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @return The stagger offset in milliseconds
     */
    public double staggerEasing(EasingStaggerEasingOptions options) throws ApiException {
        return api.staggerEasing(new EasingStaggerEasingRequest()
            .index(options.index)
            .step(options.step)).getValue();
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @return The eased value over the remapped subrange
     */
    public double stretchEasing(EasingStretchEasingOptions options) throws ApiException {
        return api.stretchEasing(new EasingStretchEasingRequest()
            .easing(options.easing)
            .from(options.from)
            .t(options.t)
            .to(options.to)).getValue();
    }
}
