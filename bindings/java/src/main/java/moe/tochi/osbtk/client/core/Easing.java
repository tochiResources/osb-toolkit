package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.EasingAPI;
import moe.tochi.osbtk.model.EasingHelperRequest;
import moe.tochi.osbtk.model.EasingSegmentInput;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.client.EasingHelperOptions;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The OsbClient `Easing` client.
 */
public final class Easing {
    private final EasingAPI api;

    /**
     * Creates a Easing OsbClient.
     *
     * @param api the Easing API
     */
    public Easing(EasingAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Easing` client.
     *
     * @param value the value to test
     * @return true when the value is a `Easing` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Easing;
    }

    /**
     * Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.amplifyBezier helper result
     */
    public Object amplifyBezier(EasingHelperOptions options) throws ApiException {
        return api.amplifyBezier(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.amplifyEasing helper result
     */
    public Object amplifyEasing(EasingHelperOptions options) throws ApiException {
        return api.amplifyEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Evaluate a cubic-bezier easing curve at normalized time t.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.bezierValue helper result
     */
    public Object bezierValue(EasingHelperOptions options) throws ApiException {
        return api.bezierValue(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Blend the outputs of two easing functions by an amount in 0..1.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.blendEasing helper result
     */
    public Object blendEasing(EasingHelperOptions options) throws ApiException {
        return api.blendEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The easing helper result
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
     * @return The easing helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw easing helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The easing helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Compose two easing functions as outer(inner(t)).
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.composeEasing helper result
     */
    public Object composeEasing(EasingHelperOptions options) throws ApiException {
        return api.composeEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Mirror an easing about t = 0.5 while keeping the endpoints fixed.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.mirrorEasing helper result
     */
    public Object mirrorEasing(EasingHelperOptions options) throws ApiException {
        return api.mirrorEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Run an easing forward over the first half and backward over the second.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.pingPongEasing helper result
     */
    public Object pingPongEasing(EasingHelperOptions options) throws ApiException {
        return api.pingPongEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Evaluate a piecewise easing remap defined by segments.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.remapEasing helper result
     */
    public Object remapEasing(EasingHelperOptions options) throws ApiException {
        return api.remapEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Tile an easing function a number of times across normalized time.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.repeatEasing helper result
     */
    public Object repeatEasing(EasingHelperOptions options) throws ApiException {
        return api.repeatEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Time-reverse an easing function while keeping the endpoints fixed.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.reverseEasing helper result
     */
    public Object reverseEasing(EasingHelperOptions options) throws ApiException {
        return api.reverseEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Sample a cubic-bezier easing curve into a list of values.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.sampleBezier helper result
     */
    public Object sampleBezier(EasingHelperOptions options) throws ApiException {
        return api.sampleBezier(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Sample a named easing function into a list of evenly spaced values.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.sampleEasing helper result
     */
    public Object sampleEasing(EasingHelperOptions options) throws ApiException {
        return api.sampleEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.staggerEasing helper result
     */
    public Object staggerEasing(EasingHelperOptions options) throws ApiException {
        return api.staggerEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Evaluate an easing over a subrange by remapping normalized time before applying it.
     *
     * @param options An easing helper's typed input.
     *
     * @return The Easing.stretchEasing helper result
     */
    public Object stretchEasing(EasingHelperOptions options) throws ApiException {
        return api.stretchEasing(new EasingHelperRequest()
            .a(options.a)
            .amount(options.amount)
            .b(options.b)
            .count(options.count)
            .easing(options.easing)
            .from(options.from)
            .index(options.index)
            .inner(options.inner)
            .outer(options.outer)
            .segments(options.segments)
            .step(options.step)
            .t(options.t)
            .to(options.to)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }
}
