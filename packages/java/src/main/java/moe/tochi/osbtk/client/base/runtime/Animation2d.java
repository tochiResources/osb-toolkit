package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Animation2dAPI;
import moe.tochi.osbtk.model.Animation2dInfo;
import moe.tochi.osbtk.model.Animation2dState;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.Object2dConfigureRequest;
import moe.tochi.osbtk.model.Object2dRequest;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.model.Object2dTimeRequest;
import moe.tochi.osbtk.model.OptionalStringResult;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.Object2dConfigureOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Object2dTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Animation2d` base client.
 */
public abstract class Animation2d extends Sprite2d implements AutoCloseable {
    private final Animation2dAPI api;

    /**
     * Creates a Animation2d base client.
     *
     * @param configuration the client configuration
     * @param api the Animation2d API
     * @param value the bound runtime value model
     */
    protected Animation2d(ApiClient configuration, Animation2dAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.Sprite2dAPI(configuration), value);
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

    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Double time) throws ApiException {
        return animationFrameAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation's active frame index at a time.
     */
    public moe.tochi.osbtk.model.IntResult animationFrameAt(Object2dTimeOptions options) throws ApiException {
        return api.animationFrameAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Double time) throws ApiException {
        return animationFrameTexturePathAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation's active frame texture path at a time.
     */
    public moe.tochi.osbtk.model.OptionalStringResult animationFrameTexturePathAt(Object2dTimeOptions options) throws ApiException {
        return api.animationFrameTexturePathAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Configure the 2d animation sprite's state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Configure the 2d animation sprite's state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo configure(Object2dConfigureOptions options) throws ApiException {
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
     * Return the effective end time of the 2d animation sprite.
     *
     * @return Return the effective end time of the 2d animation sprite.
     */
    public double endTime() throws ApiException {
        return api.endTime(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))).getValue();
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Return the 2d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Double time) throws ApiException {
        return frameAt(Object2dTimeOptions.builder().time(time).build());
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @return Return the 2d animation frame active at a time.
     */
    public moe.tochi.osbtk.model.IntResult frameAt(Object2dTimeOptions options) throws ApiException {
        return api.frameAt(new Object2dTimeRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))
            .time(options.time));
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * @return Return the 2d animation sprite's identity, animation and frame information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo info() throws ApiException {
        return api.info(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value)));
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * @return Return one 2d animation loop duration in milliseconds.
     */
    public double loopDuration() throws ApiException {
        return api.loopDuration(new Object2dRequest()
            ._object(bindValue(moe.tochi.osbtk.model.Object2d.class, this.value))).getValue();
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState() throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness, List<Vector2> vertices) throws ApiException {
        return setInitialState(Object2dConfigureOptions.builder().additive(additive).anchor(anchor).bitmapSize(bitmapSize).color(color).commandSplitThreshold(commandSplitThreshold).dofDisabled(dofDisabled).dofLevel(dofLevel).end(end).exclude(exclude).faces(faces).flipH(flipH).flipV(flipV).layer(layer).lodDisabled(lodDisabled).lodLevel(lodLevel).materials(materials).name(name).opacity(opacity).origin(origin).points(points).position(position).rotation(rotation).scale(scale).start(start).texturePath(texturePath).thickness(thickness).vertices(vertices).build());
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @return Update the 2d animation sprite's initial state and return its information.
     */
    public moe.tochi.osbtk.model.Animation2dInfo setInitialState(Object2dConfigureOptions options) throws ApiException {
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
     * Sample the 2d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Sample the 2d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation2dState stateAt(Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().time(time).build());
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return Sample the 2d animation sprite's state at a time.
     */
    public moe.tochi.osbtk.model.Animation2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(bindValue(moe.tochi.osbtk.model.Node2d.class, this.value))
            .time(options.time));
    }
}
