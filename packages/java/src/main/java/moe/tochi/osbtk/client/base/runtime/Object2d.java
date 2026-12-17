package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object2dAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.EasingValue;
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
     * Sample the 2D object's local X anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local X anchor at a time.
     */
    public double anchorXAt(Double time) throws ApiException {
        return anchorXAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local X anchor at a time.
     */
    public double anchorXAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorXAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local Y anchor at a time.
     */
    public double anchorYAt(Double time) throws ApiException {
        return anchorYAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local Y anchor at a time.
     */
    public double anchorYAt(Object2dTimeOptions options) throws ApiException {
        return api.anchorYAt(new Object2dTimeRequest()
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
     * @param easing The easing function.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void color(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void color(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void color(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void color(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void color(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void color(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void color(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        color(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     */
    public void color(Object2dColorOptions options) throws ApiException {
        api.color(new Object2dColorRequest()
            .color(options.color)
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
     * @param easing The easing function.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void colorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void colorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The color at the start.
     * @param end The color at the end.
     * @param color A constant color value.
     */
    public void colorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 start, Color4 end, Color4 color) throws ApiException {
        colorHsb(Object2dColorOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).color(color).build());
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     */
    public void colorHsb(Object2dColorOptions options) throws ApiException {
        api.colorHsb(new Object2dColorRequest()
            .color(options.color)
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
            .commandSplitThreshold(options.commandSplitThreshold)
            .dofDisabled(options.dofDisabled)
            .dofLevel(options.dofLevel)
            .exclude(options.exclude)
            .layer(options.layer)
            .lodDisabled(options.lodDisabled)
            .lodLevel(options.lodLevel)
            .name(options.name)
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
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
    public void fade(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing, Double startTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     */
    public void fade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     */
    public void fade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     * @param opacity A constant opacity value.
     */
    public void fade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double start, Double end, Double opacity) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).opacity(opacity).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     * @param opacity A constant opacity value.
     */
    public void fade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end, Double opacity) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).opacity(opacity).build());
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The opacity at the start.
     * @param end The opacity at the end.
     * @param opacity A constant opacity value.
     */
    public void fade(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double start, Double end, Double opacity) throws ApiException {
        fade(Object2dFadeOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(start).end(end).opacity(opacity).build());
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
     * Sample the 2D object's local X position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local X position at a time.
     */
    public double positionXAt(Double time) throws ApiException {
        return positionXAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local X position at a time.
     */
    public double positionXAt(Object2dTimeOptions options) throws ApiException {
        return api.positionXAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local Y position at a time.
     */
    public double positionYAt(Double time) throws ApiException {
        return positionYAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local Y position at a time.
     */
    public double positionYAt(Object2dTimeOptions options) throws ApiException {
        return api.positionYAt(new Object2dTimeRequest()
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
     * Sample the 2D object's local X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local X rotation at a time.
     */
    public double rotationXAt(Double time) throws ApiException {
        return rotationXAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local X rotation at a time.
     */
    public double rotationXAt(Object2dTimeOptions options) throws ApiException {
        return api.rotationXAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local Y rotation at a time.
     */
    public double rotationYAt(Double time) throws ApiException {
        return rotationYAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local Y rotation at a time.
     */
    public double rotationYAt(Object2dTimeOptions options) throws ApiException {
        return api.rotationYAt(new Object2dTimeRequest()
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
     * Sample the 2D object's local X scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local X scale at a time.
     */
    public double scaleXAt(Double time) throws ApiException {
        return scaleXAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local X scale at a time.
     */
    public double scaleXAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleXAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time)).getValue();
    }

    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2D object's local Y scale at a time.
     */
    public double scaleYAt(Double time) throws ApiException {
        return scaleYAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Sample the 2D object's local Y scale at a time.
     */
    public double scaleYAt(Object2dTimeOptions options) throws ApiException {
        return api.scaleYAt(new Object2dTimeRequest()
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
