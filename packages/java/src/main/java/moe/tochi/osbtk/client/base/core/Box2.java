package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Box2API;
import moe.tochi.osbtk.model.Box2CenterRequest;
import moe.tochi.osbtk.model.Box2ContainsRequest;
import moe.tochi.osbtk.model.Box2FromCenterSizeRequest;
import moe.tochi.osbtk.model.Box2SizeRequest;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Box2CenterOptions;
import moe.tochi.osbtk.client.Box2ContainsOptions;
import moe.tochi.osbtk.client.Box2FromCenterSizeOptions;
import moe.tochi.osbtk.client.Box2SizeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Box2` base client.
 */
public abstract class Box2 {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param value The input box.
     *
     * @return Return the center point of a 2D bounding box.
     */
    public static moe.tochi.osbtk.model.Vector2 center(moe.tochi.osbtk.model.Box2 value) throws ApiException {
        return center(Box2CenterOptions.builder().value(value).build());
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @return Return the center point of a 2D bounding box.
     */
    public static moe.tochi.osbtk.model.Vector2 center(Box2CenterOptions options) throws ApiException {
        return new Box2API(configuration()).center(new Box2CenterRequest()
            .value(options.value)).getValue();
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @return Return whether a point lies inside or on a 2D bounding box.
     */
    public static boolean contains(Vector2 point, moe.tochi.osbtk.model.Box2 value) throws ApiException {
        return contains(Box2ContainsOptions.builder().point(point).value(value).build());
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @return Return whether a point lies inside or on a 2D bounding box.
     */
    public static boolean contains(Box2ContainsOptions options) throws ApiException {
        return new Box2API(configuration()).contains(new Box2ContainsRequest()
            .point(options.point)
            .value(options.value)).getValue();
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @return Build a 2D bounding box from its center and size.
     */
    public static moe.tochi.osbtk.model.Box2 fromCenterSize(Vector2 center, Vector2 size) throws ApiException {
        return fromCenterSize(Box2FromCenterSizeOptions.builder().center(center).size(size).build());
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @return Build a 2D bounding box from its center and size.
     */
    public static moe.tochi.osbtk.model.Box2 fromCenterSize(Box2FromCenterSizeOptions options) throws ApiException {
        return new Box2API(configuration()).fromCenterSize(new Box2FromCenterSizeRequest()
            .center(options.center)
            .size(options.size)).getValue();
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param value The input box.
     *
     * @return Return the width and height of a 2D bounding box as a vector.
     */
    public static moe.tochi.osbtk.model.Vector2 size(moe.tochi.osbtk.model.Box2 value) throws ApiException {
        return size(Box2SizeOptions.builder().value(value).build());
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @return Return the width and height of a 2D bounding box as a vector.
     */
    public static moe.tochi.osbtk.model.Vector2 size(Box2SizeOptions options) throws ApiException {
        return new Box2API(configuration()).size(new Box2SizeRequest()
            .value(options.value)).getValue();
    }
}
