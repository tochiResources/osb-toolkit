package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object3dAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.Object3dAddChildRequest;
import moe.tochi.osbtk.model.Object3dAddChildrenRequest;
import moe.tochi.osbtk.model.Object3dColorRequest;
import moe.tochi.osbtk.model.Object3dConfigureRequest;
import moe.tochi.osbtk.model.Object3dExcludeRequest;
import moe.tochi.osbtk.model.Object3dFadeRequest;
import moe.tochi.osbtk.model.Object3dInfo;
import moe.tochi.osbtk.model.Object3dRemoveChildRequest;
import moe.tochi.osbtk.model.Object3dRemoveChildrenRequest;
import moe.tochi.osbtk.model.Object3dRequest;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.Object3dTimeRangeRequest;
import moe.tochi.osbtk.model.Object3dTimeRequest;
import moe.tochi.osbtk.model.OptionalObject3dResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.ParentRequest;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.Object3dAddChildOptions;
import moe.tochi.osbtk.client.Object3dAddChildrenOptions;
import moe.tochi.osbtk.client.Object3dColorOptions;
import moe.tochi.osbtk.client.Object3dConfigureOptions;
import moe.tochi.osbtk.client.Object3dExcludeOptions;
import moe.tochi.osbtk.client.Object3dFadeOptions;
import moe.tochi.osbtk.client.Object3dRemoveChildOptions;
import moe.tochi.osbtk.client.Object3dRemoveChildrenOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.Object3dTimeOptions;
import moe.tochi.osbtk.client.ParentOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Object3d` base client.
 */
public abstract class Object3d implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final Object3dAPI api;

    /**
     * Creates a Object3d base client.
     *
     * @param configuration the client configuration
     * @param api the Object3d API
     * @param value the bound runtime value model
     */
    protected Object3d(ApiClient configuration, Object3dAPI api, Object value) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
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

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /** Coerces the bound runtime value model to a generated request property model. */
    protected static <T> T bindValue(Class<T> model, Object value) {
        if (value == null) {
            return null;
        }
        if (model.isInstance(value)) {
            return model.cast(value);
        }
        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();
        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();
        com.google.gson.JsonObject merged;
        try {
            java.lang.reflect.Field field = model.getField("openapiFields");
            @SuppressWarnings("unchecked")
            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);
            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();
            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {
                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {
                    merged.add(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception error) {
            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);
        }
        return gson.fromJson(merged, model);
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState stateAt(Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().time(time).build());
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return The sampled 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node3d.class, this.value))
            .time(options.time));
    }

    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChild(moe.tochi.osbtk.model.StoryboardSprite child) throws ApiException {
        return addChild(Object3dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChild(moe.tochi.osbtk.model.StoryboardLayer child) throws ApiException {
        return addChild(Object3dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChild(moe.tochi.osbtk.model.Node3d child) throws ApiException {
        return addChild(Object3dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @return Append a child object to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChild(Object3dAddChildOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.addChild(new Object3dAddChildRequest()
            .child(options.child)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))));
    }

    /**
     * Append several children to a 2D (3D) parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @return Append several children to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChildren(List<Node3dChild> children) throws ApiException {
        return addChildren(Object3dAddChildrenOptions.builder().children(children).build());
    }

    /**
     * Append several children to a 2D (3D) parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @return Append several children to a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d addChildren(Object3dAddChildrenOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.addChildren(new Object3dAddChildrenRequest()
            .children(options.children)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))));
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's local anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 anchorAt(Double time) throws ApiException {
        return anchorAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's local anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 anchorAt(Object3dTimeOptions options) throws ApiException {
        return api.anchorAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     */
    public void color() throws ApiException {
        color(Object3dColorOptions.builder().build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     */
    public void color(Color4 color) throws ApiException {
        color(Object3dColorOptions.builder().color(color).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start, Double startTime) throws ApiException {
        color(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).startTime(startTime).build());
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     */
    public void color(Object3dColorOptions options) throws ApiException {
        api.color(new Object3dColorRequest()
            .color(options.color)
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Object3dTimeOptions options) throws ApiException {
        return api.colorAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    public void colorHsb() throws ApiException {
        colorHsb(Object3dColorOptions.builder().build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     */
    public void colorHsb(Color4 color) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param startTime The command start time in milliseconds.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start, Double startTime) throws ApiException {
        colorHsb(Object3dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).startTime(startTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     */
    public void colorHsb(Object3dColorOptions options) throws ApiException {
        api.colorHsb(new Object3dColorRequest()
            .color(options.color)
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's color-HSB value at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorHsbAt(Double time) throws ApiException {
        return colorHsbAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's color-HSB value at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorHsbAt(Object3dTimeOptions options) throws ApiException {
        return api.colorHsbAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 2D (3D) object's state, flags and children and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Configure the 2D (3D) object's state, flags and children and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo configure(Object3dConfigureOptions options) throws ApiException {
        return api.configure(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
            .zDepth(options.zDepth));
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    public void fade() throws ApiException {
        fade(Object3dFadeOptions.builder().build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     */
    public void fade(Easing easing) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     */
    public void fade(Easing easing, Double end) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).end(end).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void fade(Easing easing, Double end, Double endTime) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity, Double start) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).start(start).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     * @param startTime The command start time in milliseconds.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity, Double start, Double startTime) throws ApiException {
        fade(Object3dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).start(start).startTime(startTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     */
    public void fade(Object3dFadeOptions options) throws ApiException {
        api.fade(new Object3dFadeRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return the 2D (3D) object's identity, hierarchy and configuration information.
     *
     * @return Return the 2D (3D) object's identity, hierarchy and configuration information.
     */
    public moe.tochi.osbtk.model.Object3dInfo info() throws ApiException {
        return api.info(new Object3dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return whether the 2D (3D) object has active commands at a time.
     */
    public boolean isActive(Double time) throws ApiException {
        return isActive(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Return whether the 2D (3D) object has active commands at a time.
     */
    public boolean isActive(Object3dTimeOptions options) throws ApiException {
        return api.isActive(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's opacity at a time.
     */
    public double opacityAt(Object3dTimeOptions options) throws ApiException {
        return api.opacityAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @return Return the 2D (3D) object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject3dResult parent() throws ApiException {
        return parent(ParentOptions.builder().build());
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @return Return the 2D (3D) object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject3dResult parent(Scene2d scene) throws ApiException {
        return parent(ParentOptions.builder().scene(scene).build());
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param scene3d The root 3D scene, when resolving a scene child parent.
     *
     * @return Return the 2D (3D) object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject3dResult parent(Scene2d scene, Scene3d scene3d) throws ApiException {
        return parent(ParentOptions.builder().scene(scene).scene3d(scene3d).build());
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @return Return the 2D (3D) object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject3dResult parent(ParentOptions options) throws ApiException {
        return api.parent(new ParentRequest()
            .child(null)
            .child3d(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .scene(options.scene)
            .scene3d(options.scene3d));
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's local position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Double time) throws ApiException {
        return positionAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's local position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 positionAt(Object3dTimeOptions options) throws ApiException {
        return api.positionAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Remove a child by index from a 2D (3D) parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @return Remove a child by index from a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d removeChild(Integer index) throws ApiException {
        return removeChild(Object3dRemoveChildOptions.builder().index(index).build());
    }

    /**
     * Remove a child by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @return Remove a child by index from a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d removeChild(Object3dRemoveChildOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.removeChild(new Object3dRemoveChildRequest()
            .index(options.index)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))));
    }

    /**
     * Remove several children by index from a 2D (3D) parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @return Remove several children by index from a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d removeChildren(List<Integer> indexes) throws ApiException {
        return removeChildren(Object3dRemoveChildrenOptions.builder().indexes(indexes).build());
    }

    /**
     * Remove several children by index from a 2D (3D) parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @return Remove several children by index from a 2D (3D) parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object3d removeChildren(Object3dRemoveChildrenOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.removeChildren(new Object3dRemoveChildrenRequest()
            .indexes(options.indexes)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))));
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's local rotation at a time.
     */
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's local rotation at a time.
     */
    public double rotationAt(Object3dTimeOptions options) throws ApiException {
        return api.rotationAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's local scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 scaleAt(Double time) throws ApiException {
        return scaleAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's local scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 scaleAt(Object3dTimeOptions options) throws ApiException {
        return api.scaleAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(Object3dExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     */
    public void setExclude(Object3dExcludeOptions options) throws ApiException {
        api.setExclude(new Object3dExcludeRequest()
            .exclude(options.exclude)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState() throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices, Double zDepth) throws ApiException {
        return setInitialState(Object3dConfigureOptions.builder().additive(additive).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dimensions(dimensions).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).orientation(orientation).origin(origin).pivot(pivot).points(points).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).zDepth(zDepth).build());
    }

    /**
     * Update the 2D (3D) object's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @return Update the 2D (3D) object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object3dInfo setInitialState(Object3dConfigureOptions options) throws ApiException {
        return api.setInitialState(new Object3dConfigureRequest()
            .additive(options.additive)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dimensions(options.dimensions)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .opacity(options.opacity)
            .orientation(options.orientation)
            .origin(options.origin)
            .pivot(options.pivot)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices)
            .zDepth(options.zDepth));
    }

    /**
     * Return the 2D (3D) object subtree's keyframed time span.
     *
     * @return Return the 2D (3D) object subtree's keyframed time span.
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new Object3dTimeRangeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value)));
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldAnchorAt(Double time) throws ApiException {
        return worldAnchorAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldAnchorAt(Object3dTimeOptions options) throws ApiException {
        return api.worldAnchorAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Double time) throws ApiException {
        return worldColorAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Object3dTimeOptions options) throws ApiException {
        return api.worldColorAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world opacity at a time.
     */
    public double worldOpacityAt(Double time) throws ApiException {
        return worldOpacityAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world opacity at a time.
     */
    public double worldOpacityAt(Object3dTimeOptions options) throws ApiException {
        return api.worldOpacityAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldPositionAt(Object3dTimeOptions options) throws ApiException {
        return api.worldPositionAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world rotation at a time.
     */
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world rotation at a time.
     */
    public double worldRotationAt(Object3dTimeOptions options) throws ApiException {
        return api.worldRotationAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D (3D) object's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldScaleAt(Double time) throws ApiException {
        return worldScaleAt(Object3dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @return Sample the 2D (3D) object's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector3 worldScaleAt(Object3dTimeOptions options) throws ApiException {
        return api.worldScaleAt(new Object3dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object3d.class, this.value))
            .time(options.time)).getValue();
    }
}
