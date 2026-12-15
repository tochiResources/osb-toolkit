package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.CoreAPI;
import moe.tochi.osbtk.model.ApplyEasingRequest;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.EasingValueRequest;
import moe.tochi.osbtk.model.GetOriginVectorRequest;
import moe.tochi.osbtk.model.InScreenBoundsRequest;
import moe.tochi.osbtk.model.MathRequest;
import moe.tochi.osbtk.model.MathResult;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.ApplyEasingOptions;
import moe.tochi.osbtk.client.EasingValueOptions;
import moe.tochi.osbtk.client.GetOriginVectorOptions;
import moe.tochi.osbtk.client.InScreenBoundsOptions;
import moe.tochi.osbtk.client.MathOptions;
import java.util.List;

/**
 * The OsbClient `Core` client.
 */
public final class Core {
    private final CoreAPI api;

    /**
     * Creates a Core OsbClient.
     *
     * @param api the Core API
     */
    public Core(CoreAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Core` client.
     *
     * @param value the value to test
     * @return true when the value is a `Core` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Core;
    }

    /**
     * The eased value
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value
     */
    public double applyEasing(Easing easing, Double t) throws ApiException {
        return applyEasing(ApplyEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * The eased value
     *
     * @param options An easing evaluation request.
     *
     * @return The eased value
     */
    public double applyEasing(ApplyEasingOptions options) throws ApiException {
        return api.applyEasing(new ApplyEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * The eased value (named easing or cubic-bezier)
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value (named easing or cubic-bezier)
     */
    public double easingValue(Double t) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).build());
    }

    /**
     * The eased value (named easing or cubic-bezier)
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The `easing` value.
     *
     * @return The eased value (named easing or cubic-bezier)
     */
    public double easingValue(Double t, Easing easing) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).build());
    }

    /**
     * The eased value (named easing or cubic-bezier)
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing The `easing` value.
     * @param cubicBezier A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`.
     *
     * @return The eased value (named easing or cubic-bezier)
     */
    public double easingValue(Double t, Easing easing, List<Double> cubicBezier) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).cubicBezier(cubicBezier).build());
    }

    /**
     * The eased value (named easing or cubic-bezier)
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @return The eased value (named easing or cubic-bezier)
     */
    public double easingValue(EasingValueOptions options) throws ApiException {
        return api.easingValue(new EasingValueRequest()
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * The anchor offset for the origin
     *
     * @param origin The sprite anchor origin.
     * @param width The sprite width.
     * @param height The sprite height.
     *
     * @return The anchor offset for the origin
     */
    public moe.tochi.osbtk.model.Vector2 getOriginVector(OsbOrigin origin, Double width, Double height) throws ApiException {
        return getOriginVector(GetOriginVectorOptions.builder().origin(origin).width(width).height(height).build());
    }

    /**
     * The anchor offset for the origin
     *
     * @param options The anchor offset for an origin.
     *
     * @return The anchor offset for the origin
     */
    public moe.tochi.osbtk.model.Vector2 getOriginVector(GetOriginVectorOptions options) throws ApiException {
        return api.getOriginVector(new GetOriginVectorRequest()
            .height(options.height)
            .origin(options.origin)
            .width(options.width));
    }

    /**
     * Whether the sprite's bounds intersect the screen
     *
     * @param position The sprite centre position.
     * @param size The sprite size.
     * @param rotation The rotation in radians.
     * @param origin The anchor offset (from `GetOriginVector`).
     *
     * @return Whether the sprite's bounds intersect the screen
     */
    public boolean inScreenBounds(Vector2 position, Vector2 size, Double rotation, Vector2 origin) throws ApiException {
        return inScreenBounds(InScreenBoundsOptions.builder().position(position).size(size).rotation(rotation).origin(origin).build());
    }

    /**
     * Whether the sprite's bounds intersect the screen
     *
     * @param options Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
     *
     * @return Whether the sprite's bounds intersect the screen
     */
    public boolean inScreenBounds(InScreenBoundsOptions options) throws ApiException {
        return api.inScreenBounds(new InScreenBoundsRequest()
            .origin(options.origin)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)).getValue();
    }

    /**
     * The stateless math result
     *
     * @param name The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     *
     * @return The stateless math result
     */
    public moe.tochi.osbtk.model.MathResult math(String name) throws ApiException {
        return math(MathOptions.builder().name(name).build());
    }

    /**
     * The stateless math result
     *
     * @param name The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     * @param args The positional arguments (numbers, vectors, matrices, quaternions, ...).
     *
     * @return The stateless math result
     */
    public moe.tochi.osbtk.model.MathResult math(String name, List<Object> args) throws ApiException {
        return math(MathOptions.builder().name(name).args(args).build());
    }

    /**
     * The stateless math result
     *
     * @param options A stateless math operation: a function name plus its positional arguments.
     *
     * @return The stateless math result
     */
    public moe.tochi.osbtk.model.MathResult math(MathOptions options) throws ApiException {
        return api.math(new MathRequest()
            .args(options.args)
            .name(options.name));
    }

    /**
     * The runtime version
     *
     * @return The runtime version
     */
    public String version() throws ApiException {
        return api.version().getVersion();
    }
}
