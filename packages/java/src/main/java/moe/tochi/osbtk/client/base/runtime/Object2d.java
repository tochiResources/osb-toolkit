package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object2dAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.Object2dAddChildRequest;
import moe.tochi.osbtk.model.Object2dAddChildrenRequest;
import moe.tochi.osbtk.model.Object2dColorRequest;
import moe.tochi.osbtk.model.Object2dConfigureRequest;
import moe.tochi.osbtk.model.Object2dExcludeRequest;
import moe.tochi.osbtk.model.Object2dFadeRequest;
import moe.tochi.osbtk.model.Object2dInfo;
import moe.tochi.osbtk.model.Object2dRemoveChildRequest;
import moe.tochi.osbtk.model.Object2dRemoveChildrenRequest;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRangeRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OptionalObject2dResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParentRequest;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Object2dAddChildOptions;
import moe.tochi.osbtk.client.Object2dAddChildrenOptions;
import moe.tochi.osbtk.client.Object2dColorOptions;
import moe.tochi.osbtk.client.Object2dConfigureOptions;
import moe.tochi.osbtk.client.Object2dExcludeOptions;
import moe.tochi.osbtk.client.Object2dFadeOptions;
import moe.tochi.osbtk.client.Object2dRemoveChildOptions;
import moe.tochi.osbtk.client.Object2dRemoveChildrenOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import moe.tochi.osbtk.client.ParentOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Object2d` base client.
 */
public abstract class Object2d implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final Object2dAPI api;

    /**
     * Creates a Object2d base client.
     *
     * @param configuration the client configuration
     * @param api the Object2d API
     * @param value the bound runtime value model
     */
    protected Object2d(ApiClient configuration, Object2dAPI api, Object value) {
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
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 2D object state
     */
    public moe.tochi.osbtk.model.Object2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return The sampled 2D object state
     */
    public moe.tochi.osbtk.model.Object2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChild(moe.tochi.osbtk.model.StoryboardSprite child) throws ApiException {
        return addChild(Object2dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChild(moe.tochi.osbtk.model.StoryboardLayer child) throws ApiException {
        return addChild(Object2dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @return Append a child object to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChild(moe.tochi.osbtk.model.Node2d child) throws ApiException {
        return addChild(Object2dAddChildOptions.builder().child(child).build());
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @return Append a child object to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChild(Object2dAddChildOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.addChild(new Object2dAddChildRequest()
            .child(options.child)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))));
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @return Append several children to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChildren(List<Node2dChild> children) throws ApiException {
        return addChildren(Object2dAddChildrenOptions.builder().children(children).build());
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @return Append several children to a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d addChildren(Object2dAddChildrenOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.addChildren(new Object2dAddChildrenRequest()
            .children(options.children)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))));
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 anchorAt(Double time) throws ApiException {
        return anchorAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 anchorAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     */
    public void color() throws ApiException {
        color(Object2dColorOptions.builder().build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     */
    public void color(Color4 color) throws ApiException {
        color(Object2dColorOptions.builder().color(color).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier) throws ApiException {
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing) throws ApiException {
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end) throws ApiException {
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime) throws ApiException {
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void color(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start) throws ApiException {
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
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
        color(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).startTime(startTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     */
    public void color(Object2dColorOptions options) throws ApiException {
        api.color(new Object2dColorRequest()
            .color(options.color)
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Double time) throws ApiException {
        return colorAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's color at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorAt(Object2dTimeOptions options) throws ApiException {
        return api.colorAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     */
    public void colorHsb() throws ApiException {
        colorHsb(Object2dColorOptions.builder().build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     */
    public void colorHsb(Color4 color) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param color A constant color value.
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The color at the end.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void colorHsb(Color4 color, CubicBezierEasing cubicBezier, Easing easing, Color4 end, Double endTime, Color4 start) throws ApiException {
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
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
        colorHsb(Object2dColorOptions.builder().color(color).cubicBezier(cubicBezier).easing(easing).end(end).endTime(endTime).start(start).startTime(startTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     */
    public void colorHsb(Object2dColorOptions options) throws ApiException {
        api.colorHsb(new Object2dColorRequest()
            .color(options.color)
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's color-HSB value at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorHsbAt(Double time) throws ApiException {
        return colorHsbAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's color-HSB value at a time.
     */
    public moe.tochi.osbtk.model.Color4 colorHsbAt(Object2dTimeOptions options) throws ApiException {
        return api.colorHsbAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Configure the 2D object's state, flags and children and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Configure the 2D object's state, flags and children and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo configure(Object2dConfigureOptions options) throws ApiException {
        return api.configure(new Object2dConfigureRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices));
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     */
    public void fade() throws ApiException {
        fade(Object2dFadeOptions.builder().build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void fade(Easing easing) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     */
    public void fade(Easing easing, Double end) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).end(end).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     */
    public void fade(Easing easing, Double end, Double endTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).end(end).endTime(endTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity, Double start) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).start(start).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param end The opacity at the end.
     * @param endTime The command end time in milliseconds.
     * @param opacity A constant opacity value.
     * @param start The opacity at the start.
     * @param startTime The command start time in milliseconds.
     */
    public void fade(Easing easing, Double end, Double endTime, Double opacity, Double start, Double startTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).end(end).endTime(endTime).opacity(opacity).start(start).startTime(startTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     */
    public void fade(Object2dFadeOptions options) throws ApiException {
        api.fade(new Object2dFadeRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return the 2D object's identity, hierarchy and configuration information.
     *
     * @return Return the 2D object's identity, hierarchy and configuration information.
     */
    public moe.tochi.osbtk.model.Object2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return whether the 2D object has active commands at a time.
     */
    public boolean isActive(Double time) throws ApiException {
        return isActive(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return whether the 2D object has active commands at a time.
     */
    public boolean isActive(Object2dTimeOptions options) throws ApiException {
        return api.isActive(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's opacity at a time.
     */
    public double opacityAt(Double time) throws ApiException {
        return opacityAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's opacity at a time.
     */
    public double opacityAt(Object2dTimeOptions options) throws ApiException {
        return api.opacityAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @return Return the 2D object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject2dResult parent() throws ApiException {
        return parent(ParentOptions.builder().build());
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @return Return the 2D object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject2dResult parent(Scene2d scene) throws ApiException {
        return parent(ParentOptions.builder().scene(scene).build());
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param scene3d The root 3D scene, when resolving a scene child parent.
     *
     * @return Return the 2D object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject2dResult parent(Scene2d scene, Scene3d scene3d) throws ApiException {
        return parent(ParentOptions.builder().scene(scene).scene3d(scene3d).build());
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @return Return the 2D object's parent in its scene tree, when present.
     */
    public moe.tochi.osbtk.model.OptionalObject2dResult parent(ParentOptions options) throws ApiException {
        return api.parent(new ParentRequest()
            .child(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .child3d(null)
            .scene(options.scene)
            .scene3d(options.scene3d));
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Double time) throws ApiException {
        return positionAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 positionAt(Object2dTimeOptions options) throws ApiException {
        return api.positionAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @return Remove a child by index from a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d removeChild(Integer index) throws ApiException {
        return removeChild(Object2dRemoveChildOptions.builder().index(index).build());
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @return Remove a child by index from a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d removeChild(Object2dRemoveChildOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.removeChild(new Object2dRemoveChildRequest()
            .index(options.index)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))));
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @return Remove several children by index from a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d removeChildren(List<Integer> indexes) throws ApiException {
        return removeChildren(Object2dRemoveChildrenOptions.builder().indexes(indexes).build());
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @return Remove several children by index from a 2D parent object and return the updated object.
     */
    public moe.tochi.osbtk.client.runtime.Object2d removeChildren(Object2dRemoveChildrenOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.removeChildren(new Object2dRemoveChildrenRequest()
            .indexes(options.indexes)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))));
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local rotation at a time.
     */
    public double rotationAt(Double time) throws ApiException {
        return rotationAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local rotation at a time.
     */
    public double rotationAt(Object2dTimeOptions options) throws ApiException {
        return api.rotationAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 scaleAt(Double time) throws ApiException {
        return scaleAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 scaleAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(Object2dExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     */
    public void setExclude(Object2dExcludeOptions options) throws ApiException {
        api.setExclude(new Object2dExcludeRequest()
            .exclude(options.exclude)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState() throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness, List<Vector2> vertices) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 2D object's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Update the 2D object's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Object2dInfo setInitialState(Object2dConfigureOptions options) throws ApiException {
        return api.setInitialState(new Object2dConfigureRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .end(options.end)
            .exclude(options.exclude)
            .faces(options.faces)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .materials(options.materials)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .opacity(options.opacity)
            .origin(options.origin)
            .points(options.points)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .start(options.start)
            .texturePath(options.texturePath)
            .thickness(options.thickness)
            .vertices(options.vertices));
    }

    /**
     * Return the 2D object subtree's keyframed time span.
     *
     * @return Return the 2D object subtree's keyframed time span.
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new Object2dTimeRangeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldAnchorAt(Double time) throws ApiException {
        return worldAnchorAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world anchor at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldAnchorAt(Object2dTimeOptions options) throws ApiException {
        return api.worldAnchorAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Double time) throws ApiException {
        return worldColorAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world color at a time.
     */
    public moe.tochi.osbtk.model.Color4 worldColorAt(Object2dTimeOptions options) throws ApiException {
        return api.worldColorAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world opacity at a time.
     */
    public double worldOpacityAt(Double time) throws ApiException {
        return worldOpacityAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world opacity at a time.
     */
    public double worldOpacityAt(Object2dTimeOptions options) throws ApiException {
        return api.worldOpacityAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Double time) throws ApiException {
        return worldPositionAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world position at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldPositionAt(Object2dTimeOptions options) throws ApiException {
        return api.worldPositionAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world rotation at a time.
     */
    public double worldRotationAt(Double time) throws ApiException {
        return worldRotationAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world rotation at a time.
     */
    public double worldRotationAt(Object2dTimeOptions options) throws ApiException {
        return api.worldRotationAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldScaleAt(Double time) throws ApiException {
        return worldScaleAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's world scale at a time.
     */
    public moe.tochi.osbtk.model.Vector2 worldScaleAt(Object2dTimeOptions options) throws ApiException {
        return api.worldScaleAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }
}
