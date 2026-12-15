package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.OriginAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.OriginHelperRequest;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.OriginHelperOptions;
import java.util.List;

/**
 * The clean `Origin` client.
 */
public final class Origin {
    private final OriginAPI api;

    public Origin(OriginAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Origin;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The origin helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The origin helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The origin helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * An origin helper's typed input.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector() throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     * @param width The image width.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size, Double width) throws ApiException {
        return getOriginVector(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).width(width).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param options An origin helper's typed input.
     *
     * @return The Origin.getOriginVector helper result
     */
    public Object getOriginVector(OriginHelperOptions options) throws ApiException {
        return api.getOriginVector(new OriginHelperRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .originOffset(options.originOffset)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)
            .width(options.width)).getValue();
    }

    /**
     * An origin helper's typed input.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds() throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     * @param width The image width.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size, Double width) throws ApiException {
        return inScreenBounds(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).width(width).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param options An origin helper's typed input.
     *
     * @return The Origin.inScreenBounds helper result
     */
    public Object inScreenBounds(OriginHelperOptions options) throws ApiException {
        return api.inScreenBounds(new OriginHelperRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .originOffset(options.originOffset)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)
            .width(options.width)).getValue();
    }

    /**
     * An origin helper's typed input.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor() throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     * @param width The image width.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size, Double width) throws ApiException {
        return resolveAnchor(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).width(width).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param options An origin helper's typed input.
     *
     * @return The Origin.resolveAnchor helper result
     */
    public Object resolveAnchor(OriginHelperOptions options) throws ApiException {
        return api.resolveAnchor(new OriginHelperRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .originOffset(options.originOffset)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)
            .width(options.width)).getValue();
    }

    /**
     * An origin helper's typed input.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d() throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param anchor The anchor offset (2D or 3D) in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin enum.
     * @param originOffset The resolved origin vector for inScreenBounds.
     * @param position The sprite centre for inScreenBounds.
     * @param rotation The rotation in radians for inScreenBounds.
     * @param size The sprite size for inScreenBounds.
     * @param width The image width.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(Vector3 anchor, Double height, OsbOrigin origin, Vector2 originOffset, Vector2 position, Double rotation, Vector2 size, Double width) throws ApiException {
        return resolveAnchor3d(OriginHelperOptions.builder().anchor(anchor).height(height).origin(origin).originOffset(originOffset).position(position).rotation(rotation).size(size).width(width).build());
    }

    /**
     * An origin helper's typed input.
     *
     * @param options An origin helper's typed input.
     *
     * @return The Origin.resolveAnchor3d helper result
     */
    public Object resolveAnchor3d(OriginHelperOptions options) throws ApiException {
        return api.resolveAnchor3d(new OriginHelperRequest()
            .anchor(options.anchor)
            .height(options.height)
            .origin(options.origin)
            .originOffset(options.originOffset)
            .position(options.position)
            .rotation(options.rotation)
            .size(options.size)
            .width(options.width)).getValue();
    }
}
