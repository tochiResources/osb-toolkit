package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OriginAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.OriginGetOriginVectorRequest;
import moe.tochi.osbtk.model.OriginInScreenBoundsRequest;
import moe.tochi.osbtk.model.OriginResolveAnchor3dRequest;
import moe.tochi.osbtk.model.OriginResolveAnchorRequest;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.OriginGetOriginVectorOptions;
import moe.tochi.osbtk.client.OriginInScreenBoundsOptions;
import moe.tochi.osbtk.client.OriginResolveAnchor3dOptions;
import moe.tochi.osbtk.client.OriginResolveAnchorOptions;
import java.util.List;

/**
 * The stateless OsbClient `Origin` base client.
 */
public class Origin {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Origin` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static OriginAPI api() {
        return new OriginAPI(configuration());
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The vector or boolean returned by the invoked origin helper
     */
    public static Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The vector or boolean returned by the invoked origin helper
     */
    public static Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The vector or boolean returned by the invoked origin helper
     */
    public static Object call(HelperOptions options) throws ApiException {
        return api().call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @return The anchor offset vector for the origin
     */
    public static moe.tochi.osbtk.model.Vector2 getOriginVector(Double height, OsbOrigin origin, Double width) throws ApiException {
        return getOriginVector(OriginGetOriginVectorOptions.builder().height(height).origin(origin).width(width).build());
    }

    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @return The anchor offset vector for the origin
     */
    public static moe.tochi.osbtk.model.Vector2 getOriginVector(OriginGetOriginVectorOptions options) throws ApiException {
        return api().getOriginVector(new OriginGetOriginVectorRequest()
            .height(options.height)
            .origin(options.origin)
            .width(options.width)).getValue();
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param origin The resolved origin offset.
     * @param position The sprite centre.
     * @param rotation The rotation in radians.
     * @param size The sprite size.
     *
     * @return Whether the sampled sprite bounds intersect the screen
     */
    public static boolean inScreenBounds(Vector2 origin, Vector2 position, Double rotation, Vector2 size) throws ApiException {
        return inScreenBounds(OriginInScreenBoundsOptions.builder().origin(origin).position(position).rotation(rotation).size(size).build());
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @return Whether the sampled sprite bounds intersect the screen
     */
    public static boolean inScreenBounds(OriginInScreenBoundsOptions options) throws ApiException {
        return api().inScreenBounds(new OriginInScreenBoundsRequest()
            .origin(options.origin)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)).getValue();
    }

    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param anchor The anchor offset in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @return The resolved 2D anchor point
     */
    public static moe.tochi.osbtk.model.Vector2 resolveAnchor(Vector2 anchor, Double height, OsbOrigin origin, Double width) throws ApiException {
        return resolveAnchor(OriginResolveAnchorOptions.builder().anchor(anchor).height(height).origin(origin).width(width).build());
    }

    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @return The resolved 2D anchor point
     */
    public static moe.tochi.osbtk.model.Vector2 resolveAnchor(OriginResolveAnchorOptions options) throws ApiException {
        return api().resolveAnchor(new OriginResolveAnchorRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .width(options.width)).getValue();
    }

    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param anchor The anchor offset in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @return The resolved 3D anchor point
     */
    public static moe.tochi.osbtk.model.Vector3 resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Double width) throws ApiException {
        return resolveAnchor3d(OriginResolveAnchor3dOptions.builder().anchor(anchor).height(height).origin(origin).width(width).build());
    }

    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @return The resolved 3D anchor point
     */
    public static moe.tochi.osbtk.model.Vector3 resolveAnchor3d(OriginResolveAnchor3dOptions options) throws ApiException {
        return api().resolveAnchor3d(new OriginResolveAnchor3dRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .width(options.width)).getValue();
    }
}
