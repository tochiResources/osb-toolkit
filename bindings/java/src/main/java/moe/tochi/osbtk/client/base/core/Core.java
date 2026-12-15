package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.CoreAPI;
import moe.tochi.osbtk.model.ApplyEasingRequest;
import moe.tochi.osbtk.model.CubicBezierEasing;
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
 * The abstract OsbClient `Core` base client.
 */
public abstract class Core implements AutoCloseable {
    private final CoreAPI api;

    /**
     * Creates a Core base client.
     *
     * @param api the Core API
     */
    protected Core(CoreAPI api) {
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
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param easing The easing function.
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value at `t`
     */
    public double applyEasing(Easing easing, Double t) throws ApiException {
        return applyEasing(ApplyEasingOptions.builder().easing(easing).t(t).build());
    }

    /**
     * Evaluate a named easing function at a normalized time in 0..1.
     *
     * @param options An easing evaluation request.
     *
     * @return The eased value at `t`
     */
    public double applyEasing(ApplyEasingOptions options) throws ApiException {
        return api.applyEasing(new ApplyEasingRequest()
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public double easingValue(Double t) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public double easingValue(Double t, Easing easing) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param t The normalized time in `0.0..=1.0`.
     * @param easing A named easing (used when `cubicBezier` is absent).
     * @param cubicBezier A CSS-style cubic-bezier easing.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public double easingValue(Double t, Easing easing, CubicBezierEasing cubicBezier) throws ApiException {
        return easingValue(EasingValueOptions.builder().t(t).easing(easing).cubicBezier(cubicBezier).build());
    }

    /**
     * Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
     *
     * @param options A named-or-custom easing evaluation request.
     *
     * @return The eased value at `t` for the named or cubic-bezier easing
     */
    public double easingValue(EasingValueOptions options) throws ApiException {
        return api.easingValue(new EasingValueRequest()
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .t(options.t)).getValue();
    }

    /**
     * Return the anchor offset vector for an osu! origin at the given image size.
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
     * Return the anchor offset vector for an osu! origin at the given image size.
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
     * Check whether a rotated sprite's bounds intersect the screen.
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
     * Check whether a rotated sprite's bounds intersect the screen.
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
     * Evaluate a scalar or vector math operation through the stateless math surface.
     *
     * @param name The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
     *
     * @return The stateless math result
     */
    public moe.tochi.osbtk.model.MathResult math(String name) throws ApiException {
        return math(MathOptions.builder().name(name).build());
    }

    /**
     * Evaluate a scalar or vector math operation through the stateless math surface.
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
     * Evaluate a scalar or vector math operation through the stateless math surface.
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
     * Return the native osbTK engine version string.
     *
     * @return The runtime version
     */
    public String version() throws ApiException {
        return api.version().getVersion();
    }
}
