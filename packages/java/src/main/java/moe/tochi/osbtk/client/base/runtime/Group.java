package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.GroupAPI;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CreateAnimationRequest;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.GroupAddIndexRequest;
import moe.tochi.osbtk.model.GroupBoundsRequest;
import moe.tochi.osbtk.model.GroupChangePositionRequest;
import moe.tochi.osbtk.model.GroupClearCommandsRequest;
import moe.tochi.osbtk.model.GroupClearRequest;
import moe.tochi.osbtk.model.GroupCommandRequest;
import moe.tochi.osbtk.model.GroupIndexesResult;
import moe.tochi.osbtk.model.GroupInitialStateRequest;
import moe.tochi.osbtk.model.GroupRequest;
import moe.tochi.osbtk.model.GroupReverseDepthRequest;
import moe.tochi.osbtk.model.GroupTimeRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.LayerObjectRequest;
import moe.tochi.osbtk.model.LayerTextCreateRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SamplesResult;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.SpriteState;
import moe.tochi.osbtk.model.SpritesResult;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.TextGroup;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.client.GroupAddIndexOptions;
import moe.tochi.osbtk.client.GroupBoundsOptions;
import moe.tochi.osbtk.client.GroupChangePositionOptions;
import moe.tochi.osbtk.client.GroupClearCommandsOptions;
import moe.tochi.osbtk.client.GroupClearOptions;
import moe.tochi.osbtk.client.GroupCommandOptions;
import moe.tochi.osbtk.client.GroupInitialStateOptions;
import moe.tochi.osbtk.client.GroupReverseDepthOptions;
import moe.tochi.osbtk.client.GroupTimeOptions;
import moe.tochi.osbtk.client.LayerObjectOptions;
import moe.tochi.osbtk.client.LayerTextCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Group` base client.
 */
public abstract class Group implements AutoCloseable {
    private final GroupAPI api;
    private final int handle;

    /**
     * Creates a group base client bound to a group handle.
     *
     * @param configuration the client configuration
     * @param api the group API
     * @param handle the group handle
     */
    protected Group(ApiClient configuration, GroupAPI api, int handle) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.handle = handle;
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
     * Returns the group handle.
     *
     * @return the handle
     */
    public int handle() {
        return this.handle;
    }

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);

    /**
     * Creates the public animation client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public animation client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Animation createAnimationClient(int layer, int sprite);

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);

    /**
     * Creates the public group client for a child group handle.
     *
     * @param handle the child group handle
     * @return the public group client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);

    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     */
    public void addIndex(Double index) throws ApiException {
        addIndex(GroupAddIndexOptions.builder().index(index).build());
    }

    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     */
    public void addIndex(GroupAddIndexOptions options) throws ApiException {
        api.addIndex(new GroupAddIndexRequest()
            .index(options.index)
            .layer(this.handle));
    }

    /**
     * Move the group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     */
    public void changePosition(OsbLayer osbLayer) throws ApiException {
        changePosition(GroupChangePositionOptions.builder().osbLayer(osbLayer).build());
    }

    /**
     * Move the group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     */
    public void changePosition(GroupChangePositionOptions options) throws ApiException {
        api.changePosition(new GroupChangePositionRequest()
            .layer(this.handle)
            .osbLayer(options.osbLayer));
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands() throws ApiException {
        return clearAllCommands(GroupClearOptions.builder().build());
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut) throws ApiException {
        return clearAllCommands(GroupClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut, GroupClearOptions.Builder options) throws ApiException {
        return clearAllCommands(options.cleanCut(cleanCut).build());
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(GroupClearOptions options) throws ApiException {
        return api.clearAllCommands(new GroupClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .layer(this.handle)
            .toTime(options.toTime)).getValue();
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind) throws ApiException {
        return clearCommands(GroupClearCommandsOptions.builder().kind(kind).build());
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind, GroupClearCommandsOptions.Builder options) throws ApiException {
        return clearCommands(options.kind(kind).build());
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(GroupClearCommandsOptions options) throws ApiException {
        return api.clearCommands(new GroupClearCommandsRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            .layer(this.handle)
            .toTime(options.toTime)).getValue();
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing, CommandValue start) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandValue start) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing, CommandValue start) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing, CommandValue start, CommandValue end) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandValue start, CommandValue end) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing, CommandValue start, CommandValue end) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     * @param parameter The parameter kind for a `parameter` command.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     * @param parameter The parameter kind for a `parameter` command.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     * @param parameter The parameter kind for a `parameter` command.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing, CommandValue start, CommandValue end, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param options Append a transform command to a group.
     */
    public void command(GroupCommandOptions options) throws ApiException {
        api.command(new GroupCommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .kind(options.kind)
            .layer(this.handle)
            .parameter(options.parameter)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the group transform.
     *
     * @return The group's command statistics
     */
    public moe.tochi.osbtk.model.SpriteCommandStats commandStats() throws ApiException {
        return api.commandStats(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Return the group's transform commands, loops and triggers.
     *
     * @return The group's commands, loops and triggers
     */
    public moe.tochi.osbtk.model.SpriteCommandsResult commands() throws ApiException {
        return api.commands(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @return The new animation handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).build());
    }

    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name.
     *
     * @return The new animation handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(String path, Integer frames, Double frameDelay, OsbLoopType loopType, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createAnimation(CreateAnimationOptions.builder().path(path).frames(frames).frameDelay(frameDelay).loopType(loopType).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @return The new animation handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Animation createAnimation(CreateAnimationOptions options) throws ApiException {
        Handle handle = api.createAnimation(new CreateAnimationRequest()
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .layer(options.layer)
            .layerHandle(this.handle)
            .loopType(options.loopType)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return createAnimationClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Create a nested child group inside this group and return its handle.
     *
     * @return The created nested group handle under the layer or group
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup() throws ApiException {
        LayerHandle handle = api.createGroup(new GroupRequest()
            .layer(this.handle));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The new sample handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @return The new sample handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time, Double volume) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @return The new sample handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(String path, Double time, Double volume, String layer) throws ApiException {
        return createSample(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The new sample handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sample createSample(CreateSampleOptions options) throws ApiException {
        SampleHandle handle = api.createSample(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
        return createSampleClient(handle.getLayer(), handle.getSample());
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @return The new sprite handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).build());
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @return The new sprite handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin, Vector2 position) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).build());
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name.
     *
     * @return The new sprite handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(String path, OsbOrigin origin, Vector2 position, String layer) throws ApiException {
        return createSprite(CreateSpriteOptions.builder().path(path).origin(origin).position(position).layer(layer).build());
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @return The new sprite handle inside the group
     */
    public moe.tochi.osbtk.client.runtime.Sprite createSprite(CreateSpriteOptions options) throws ApiException {
        Handle handle = api.createSprite(new CreateSpriteRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .origin(options.origin)
            .path(options.path)
            .position(options.position));
        return createSpriteClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(String text) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).build());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(String text, Vector2 position) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).build());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(String text, Vector2 position, TextUnit unit) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).unit(unit).build());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(String text, Vector2 position, TextUnit unit, TextStyle style) throws ApiException {
        return createText(LayerTextCreateOptions.builder().text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(String text, Vector2 position, TextUnit unit, TextStyle style, LayerTextCreateOptions.Builder options) throws ApiException {
        return createText(options.text(text).position(position).unit(unit).style(style).build());
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a group placed at `position`, so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @return The text group, its unit sprites and the layout
     */
    public moe.tochi.osbtk.model.TextGroup createText(LayerTextCreateOptions options) throws ApiException {
        return api.createText(new LayerTextCreateRequest()
            .anchor(options.anchor)
            .directory(options.directory)
            .layer(this.handle)
            .position(options.position)
            .style(options.style)
            .text(options.text)
            .unit(options.unit));
    }

    /**
     * Discard the group and its contents from the storyboard, returning the top-level layer count.
     *
     * @return The remaining top-level layer count
     */
    public int discard() throws ApiException {
        return api.discard(new GroupRequest()
            .layer(this.handle)).getLayerCount();
    }

    /**
     * Exclude a direct child sprite of the group from output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @return Whether the sprite was discarded
     */
    public boolean discardSprite(int sprite) throws ApiException {
        return api.discardSprite(new HandleRequest()
            .layer(this.handle)
            .sprite(sprite)).getValue();
    }

    /**
     * Flush zero-duration sprites from the group and return the removed count.
     *
     * @return The number of sprites removed
     */
    public int flush() throws ApiException {
        return api.flush(new GroupRequest()
            .layer(this.handle)).getRemoved();
    }

    /**
     * Look up a animation on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The animation handle
     */
    public moe.tochi.osbtk.client.runtime.Animation getAnimation(Integer index) throws ApiException {
        return getAnimation(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a animation on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The animation handle
     */
    public moe.tochi.osbtk.client.runtime.Animation getAnimation(LayerObjectOptions options) throws ApiException {
        Handle handle = api.getAnimation(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createAnimationClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Look up a sample on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample getSample(Integer index) throws ApiException {
        return getSample(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a sample on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample getSample(LayerObjectOptions options) throws ApiException {
        SampleHandle handle = api.getSample(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createSampleClient(handle.getLayer(), handle.getSample());
    }

    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @return The sprite handle
     */
    public moe.tochi.osbtk.client.runtime.Sprite getSprite(Integer index) throws ApiException {
        return getSprite(LayerObjectOptions.builder().index(index).build());
    }

    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @return The sprite handle
     */
    public moe.tochi.osbtk.client.runtime.Sprite getSprite(LayerObjectOptions options) throws ApiException {
        Handle handle = api.getSprite(new LayerObjectRequest()
            .index(options.index)
            .layer(this.handle));
        return createSpriteClient(handle.getLayer(), handle.getSprite());
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     *
     * @return Whether the group's bounds intersect the screen
     */
    public boolean inScreenBounds(Double time, Vector2 size) throws ApiException {
        return inScreenBounds(GroupBoundsOptions.builder().time(time).size(size).build());
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether the group's bounds intersect the screen
     */
    public boolean inScreenBounds(Double time, Vector2 size, GroupBoundsOptions.Builder options) throws ApiException {
        return inScreenBounds(options.time(time).size(size).build());
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @return Whether the group's bounds intersect the screen
     */
    public boolean inScreenBounds(GroupBoundsOptions options) throws ApiException {
        return api.inScreenBounds(new GroupBoundsRequest()
            .bounds(options.bounds)
            .layer(this.handle)
            .originOffset(options.originOffset)
            .size(options.size)
            .time(options.time)).getValue();
    }

    /**
     * Return the group's recorded depth indexes with their lowest and highest bounds.
     *
     * @return The group's indexes and bounds
     */
    public moe.tochi.osbtk.model.GroupIndexesResult indexes() throws ApiException {
        return api.indexes(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Whether a group command is active
     */
    public boolean isActive(Double time) throws ApiException {
        return isActive(GroupTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @return Whether a group command is active
     */
    public boolean isActive(GroupTimeOptions options) throws ApiException {
        return api.isActive(new GroupTimeRequest()
            .layer(this.handle)
            .time(options.time)).getValue();
    }

    /**
     * Move the group first among its siblings so it draws below them.
     */
    public void moveToBottom() throws ApiException {
        api.moveToBottom(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Move the group last among its siblings so it draws above them.
     */
    public void moveToTop() throws ApiException {
        api.moveToTop(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     */
    public void reverseDepth(Boolean value) throws ApiException {
        reverseDepth(GroupReverseDepthOptions.builder().value(value).build());
    }

    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     */
    public void reverseDepth(GroupReverseDepthOptions options) throws ApiException {
        api.reverseDepth(new GroupReverseDepthRequest()
            .layer(this.handle)
            .value(options.value));
    }

    /**
     * Return the sound samples directly attached to this group.
     *
     * @return The group's sound samples
     */
    public moe.tochi.osbtk.model.SamplesResult samples() throws ApiException {
        return api.samples(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @return The updated group state
     */
    public moe.tochi.osbtk.model.SpriteState setInitialState() throws ApiException {
        return setInitialState(GroupInitialStateOptions.builder().build());
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @return The updated group state
     */
    public moe.tochi.osbtk.model.SpriteState setInitialState(Boolean additive) throws ApiException {
        return setInitialState(GroupInitialStateOptions.builder().additive(additive).build());
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The updated group state
     */
    public moe.tochi.osbtk.model.SpriteState setInitialState(Boolean additive, GroupInitialStateOptions.Builder options) throws ApiException {
        return setInitialState(options.additive(additive).build());
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param options Update a group's initial transform state.
     *
     * @return The updated group state
     */
    public moe.tochi.osbtk.model.SpriteState setInitialState(GroupInitialStateOptions options) throws ApiException {
        return api.setInitialState(new GroupInitialStateRequest()
            .additive(options.additive)
            .anchor(options.anchor)
            .color(options.color)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(this.handle)
            .opacity(options.opacity)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale));
    }

    /**
     * Return the sprites directly attached to this group.
     *
     * @return The group's sprites
     */
    public moe.tochi.osbtk.model.SpritesResult sprites() throws ApiException {
        return api.sprites(new GroupRequest()
            .layer(this.handle));
    }

    /**
     * Sample the group's transform state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled group state
     */
    public moe.tochi.osbtk.model.SpriteState stateAt(Double time) throws ApiException {
        return stateAt(GroupTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the group's transform state at a time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @return The sampled group state
     */
    public moe.tochi.osbtk.model.SpriteState stateAt(GroupTimeOptions options) throws ApiException {
        return api.stateAt(new GroupTimeRequest()
            .layer(this.handle)
            .time(options.time));
    }

    /**
     * Return the group's transform command time span.
     *
     * @return The group's transform time span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new GroupRequest()
            .layer(this.handle));
    }

    /** Adds a `moveX` command with a named easing. */
    public void moveX(OsbEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startX)).end(CommandValue.scalar(endX)).build());
    }

    /** Adds a `moveX` command with an intensified named easing. */
    public void moveX(Easing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startX)).end(CommandValue.scalar(endX)).build());
    }

    /** Adds a `moveX` command with a cubic-bezier easing. */
    public void moveX(CubicBezierEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startX)).end(CommandValue.scalar(endX)).build());
    }

    /** Adds a `moveX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void moveX(double[] easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(cubicBezier(easing), startTime, endTime, startX, endX);
    }

    /** Adds a `moveX` command using a wire easing x. */
    public void moveX(EasingValue easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startX)).end(CommandValue.scalar(endX)).build());
    }

    /** Adds a `moveX` command with linear easing. */
    public void moveX(Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        moveX(OsbEasing.NONE, startTime, endTime, startX, endX);
    }

    /** Adds a `moveX` command using an easing and a scalar range. */
    public void moveX(Double time, Double x) throws ApiException {
        moveX(OsbEasing.NONE, time, time, x, x);
    }

    /** Adds a `moveY` command with a named easing. */
    public void moveY(OsbEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startY)).end(CommandValue.scalar(endY)).build());
    }

    /** Adds a `moveY` command with an intensified named easing. */
    public void moveY(Easing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startY)).end(CommandValue.scalar(endY)).build());
    }

    /** Adds a `moveY` command with a cubic-bezier easing. */
    public void moveY(CubicBezierEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startY)).end(CommandValue.scalar(endY)).build());
    }

    /** Adds a `moveY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void moveY(double[] easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(cubicBezier(easing), startTime, endTime, startY, endY);
    }

    /** Adds a `moveY` command using a wire easing y. */
    public void moveY(EasingValue easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startY)).end(CommandValue.scalar(endY)).build());
    }

    /** Adds a `moveY` command with linear easing. */
    public void moveY(Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        moveY(OsbEasing.NONE, startTime, endTime, startY, endY);
    }

    /** Adds a `moveY` command using an easing and a scalar range. */
    public void moveY(Double time, Double y) throws ApiException {
        moveY(OsbEasing.NONE, time, time, y, y);
    }

    /** Adds a `scale` command with a named easing. */
    public void scale(OsbEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScale)).end(CommandValue.scalar(endScale)).build());
    }

    /** Adds a `scale` command with an intensified named easing. */
    public void scale(Easing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScale)).end(CommandValue.scalar(endScale)).build());
    }

    /** Adds a `scale` command with a cubic-bezier easing. */
    public void scale(CubicBezierEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScale)).end(CommandValue.scalar(endScale)).build());
    }

    /** Adds a `scale` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scale(double[] easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(cubicBezier(easing), startTime, endTime, startScale, endScale);
    }

    /** Adds a `scale` command using a wire easing scale. */
    public void scale(EasingValue easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startScale)).end(CommandValue.scalar(endScale)).build());
    }

    /** Adds a `scale` command with linear easing. */
    public void scale(Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        scale(OsbEasing.NONE, startTime, endTime, startScale, endScale);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scale(Double time, Double scale) throws ApiException {
        scale(OsbEasing.NONE, time, time, scale, scale);
    }

    /** Adds a `scaleX` command with a named easing. */
    public void scaleX(OsbEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleX)).end(CommandValue.scalar(endScaleX)).build());
    }

    /** Adds a `scaleX` command with an intensified named easing. */
    public void scaleX(Easing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleX)).end(CommandValue.scalar(endScaleX)).build());
    }

    /** Adds a `scaleX` command with a cubic-bezier easing. */
    public void scaleX(CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleX)).end(CommandValue.scalar(endScaleX)).build());
    }

    /** Adds a `scaleX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleX(double[] easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(cubicBezier(easing), startTime, endTime, startScaleX, endScaleX);
    }

    /** Adds a `scaleX` command using a wire easing scaleX. */
    public void scaleX(EasingValue easing, Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startScaleX)).end(CommandValue.scalar(endScaleX)).build());
    }

    /** Adds a `scaleX` command with linear easing. */
    public void scaleX(Double startTime, Double endTime, Double startScaleX, Double endScaleX) throws ApiException {
        scaleX(OsbEasing.NONE, startTime, endTime, startScaleX, endScaleX);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scaleX(Double time, Double scaleX) throws ApiException {
        scaleX(OsbEasing.NONE, time, time, scaleX, scaleX);
    }

    /** Adds a `scaleY` command with a named easing. */
    public void scaleY(OsbEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleY)).end(CommandValue.scalar(endScaleY)).build());
    }

    /** Adds a `scaleY` command with an intensified named easing. */
    public void scaleY(Easing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleY)).end(CommandValue.scalar(endScaleY)).build());
    }

    /** Adds a `scaleY` command with a cubic-bezier easing. */
    public void scaleY(CubicBezierEasing easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startScaleY)).end(CommandValue.scalar(endScaleY)).build());
    }

    /** Adds a `scaleY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleY(double[] easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(cubicBezier(easing), startTime, endTime, startScaleY, endScaleY);
    }

    /** Adds a `scaleY` command using a wire easing scaleY. */
    public void scaleY(EasingValue easing, Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startScaleY)).end(CommandValue.scalar(endScaleY)).build());
    }

    /** Adds a `scaleY` command with linear easing. */
    public void scaleY(Double startTime, Double endTime, Double startScaleY, Double endScaleY) throws ApiException {
        scaleY(OsbEasing.NONE, startTime, endTime, startScaleY, endScaleY);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scaleY(Double time, Double scaleY) throws ApiException {
        scaleY(OsbEasing.NONE, time, time, scaleY, scaleY);
    }

    /** Adds a `rotate` command with a named easing. */
    public void rotate(OsbEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotation)).end(CommandValue.scalar(endRotation)).build());
    }

    /** Adds a `rotate` command with an intensified named easing. */
    public void rotate(Easing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotation)).end(CommandValue.scalar(endRotation)).build());
    }

    /** Adds a `rotate` command with a cubic-bezier easing. */
    public void rotate(CubicBezierEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotation)).end(CommandValue.scalar(endRotation)).build());
    }

    /** Adds a `rotate` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotate(double[] easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(cubicBezier(easing), startTime, endTime, startRotation, endRotation);
    }

    /** Adds a `rotate` command using a wire easing rotation. */
    public void rotate(EasingValue easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startRotation)).end(CommandValue.scalar(endRotation)).build());
    }

    /** Adds a `rotate` command with linear easing. */
    public void rotate(Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        rotate(OsbEasing.NONE, startTime, endTime, startRotation, endRotation);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotate(Double time, Double rotation) throws ApiException {
        rotate(OsbEasing.NONE, time, time, rotation, rotation);
    }

    /** Adds a `rotateX` command with a named easing. */
    public void rotateX(OsbEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationX)).end(CommandValue.scalar(endRotationX)).build());
    }

    /** Adds a `rotateX` command with an intensified named easing. */
    public void rotateX(Easing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationX)).end(CommandValue.scalar(endRotationX)).build());
    }

    /** Adds a `rotateX` command with a cubic-bezier easing. */
    public void rotateX(CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationX)).end(CommandValue.scalar(endRotationX)).build());
    }

    /** Adds a `rotateX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotateX(double[] easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(cubicBezier(easing), startTime, endTime, startRotationX, endRotationX);
    }

    /** Adds a `rotateX` command using a wire easing rotationX. */
    public void rotateX(EasingValue easing, Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startRotationX)).end(CommandValue.scalar(endRotationX)).build());
    }

    /** Adds a `rotateX` command with linear easing. */
    public void rotateX(Double startTime, Double endTime, Double startRotationX, Double endRotationX) throws ApiException {
        rotateX(OsbEasing.NONE, startTime, endTime, startRotationX, endRotationX);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotateX(Double time, Double rotationX) throws ApiException {
        rotateX(OsbEasing.NONE, time, time, rotationX, rotationX);
    }

    /** Adds a `rotateY` command with a named easing. */
    public void rotateY(OsbEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationY)).end(CommandValue.scalar(endRotationY)).build());
    }

    /** Adds a `rotateY` command with an intensified named easing. */
    public void rotateY(Easing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationY)).end(CommandValue.scalar(endRotationY)).build());
    }

    /** Adds a `rotateY` command with a cubic-bezier easing. */
    public void rotateY(CubicBezierEasing easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startRotationY)).end(CommandValue.scalar(endRotationY)).build());
    }

    /** Adds a `rotateY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotateY(double[] easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(cubicBezier(easing), startTime, endTime, startRotationY, endRotationY);
    }

    /** Adds a `rotateY` command using a wire easing rotationY. */
    public void rotateY(EasingValue easing, Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startRotationY)).end(CommandValue.scalar(endRotationY)).build());
    }

    /** Adds a `rotateY` command with linear easing. */
    public void rotateY(Double startTime, Double endTime, Double startRotationY, Double endRotationY) throws ApiException {
        rotateY(OsbEasing.NONE, startTime, endTime, startRotationY, endRotationY);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotateY(Double time, Double rotationY) throws ApiException {
        rotateY(OsbEasing.NONE, time, time, rotationY, rotationY);
    }

    /** Adds a `fade` command with a named easing. */
    public void fade(OsbEasing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startFade)).end(CommandValue.scalar(endFade)).build());
    }

    /** Adds a `fade` command with an intensified named easing. */
    public void fade(Easing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startFade)).end(CommandValue.scalar(endFade)).build());
    }

    /** Adds a `fade` command with a cubic-bezier easing. */
    public void fade(CubicBezierEasing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(startFade)).end(CommandValue.scalar(endFade)).build());
    }

    /** Adds a `fade` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void fade(double[] easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        fade(cubicBezier(easing), startTime, endTime, startFade, endFade);
    }

    /** Adds a `fade` command using a wire easing fade. */
    public void fade(EasingValue easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(startFade)).end(CommandValue.scalar(endFade)).build());
    }

    /** Adds a `fade` command with linear easing. */
    public void fade(Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        fade(OsbEasing.NONE, startTime, endTime, startFade, endFade);
    }

    /** Adds a `fade` command using an easing and a scalar range. */
    public void fade(Double time, Double fade) throws ApiException {
        fade(OsbEasing.NONE, time, time, fade, fade);
    }

    /** Adds a `move` command with a named easing. */
    public void move(OsbEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startPosition)).end(CommandValue.vector2(endPosition)).build());
    }

    /** Adds a `move` command with an intensified named easing. */
    public void move(Easing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startPosition)).end(CommandValue.vector2(endPosition)).build());
    }

    /** Adds a `move` command with a cubic-bezier easing. */
    public void move(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startPosition)).end(CommandValue.vector2(endPosition)).build());
    }

    /** Adds a `move` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void move(double[] easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(cubicBezier(easing), startTime, endTime, startPosition, endPosition);
    }

    /** Adds a `move` command using a wire easing position. */
    public void move(EasingValue easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(startPosition)).end(CommandValue.vector2(endPosition)).build());
    }

    /** Adds a `move` command with linear easing. */
    public void move(Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        move(OsbEasing.NONE, startTime, endTime, startPosition, endPosition);
    }

    /** Sets `move` at a single time. */
    public void move(Double time, Vector2 position) throws ApiException {
        move(OsbEasing.NONE, time, time, position, position);
    }

    /** Adds a `scaleVec` command with a named easing. */
    public void scaleVec(OsbEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startScale)).end(CommandValue.vector2(endScale)).build());
    }

    /** Adds a `scaleVec` command with an intensified named easing. */
    public void scaleVec(Easing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startScale)).end(CommandValue.vector2(endScale)).build());
    }

    /** Adds a `scaleVec` command with a cubic-bezier easing. */
    public void scaleVec(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startScale)).end(CommandValue.vector2(endScale)).build());
    }

    /** Adds a `scaleVec` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleVec(double[] easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(cubicBezier(easing), startTime, endTime, startScale, endScale);
    }

    /** Adds a `scaleVec` command using a wire easing scale. */
    public void scaleVec(EasingValue easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(startScale)).end(CommandValue.vector2(endScale)).build());
    }

    /** Adds a `scaleVec` command with linear easing. */
    public void scaleVec(Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        scaleVec(OsbEasing.NONE, startTime, endTime, startScale, endScale);
    }

    /** Sets `scaleVec` at a single time. */
    public void scaleVec(Double time, Vector2 scale) throws ApiException {
        scaleVec(OsbEasing.NONE, time, time, scale, scale);
    }

    /** Adds a `anchorX` command with a named easing. */
    public void anchorX(OsbEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(startAnchorX, 0.0))).end(CommandValue.vector2(new Vector2(endAnchorX, 0.0))).build());
    }

    /** Adds a `anchorX` command with an intensified named easing. */
    public void anchorX(Easing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(startAnchorX, 0.0))).end(CommandValue.vector2(new Vector2(endAnchorX, 0.0))).build());
    }

    /** Adds a `anchorX` command with a cubic-bezier easing. */
    public void anchorX(CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(startAnchorX, 0.0))).end(CommandValue.vector2(new Vector2(endAnchorX, 0.0))).build());
    }

    /** Adds a `anchorX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchorX(double[] easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(cubicBezier(easing), startTime, endTime, startAnchorX, endAnchorX);
    }

    /** Adds a `anchorX` command using a wire easing anchorX. */
    public void anchorX(EasingValue easing, Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(new Vector2(startAnchorX, 0.0))).end(CommandValue.vector2(new Vector2(endAnchorX, 0.0))).build());
    }

    /** Adds a `anchorX` command with linear easing. */
    public void anchorX(Double startTime, Double endTime, Double startAnchorX, Double endAnchorX) throws ApiException {
        anchorX(OsbEasing.NONE, startTime, endTime, startAnchorX, endAnchorX);
    }

    /** Sets the X axis at a single time. */
    public void anchorX(Double time, Double anchorX) throws ApiException {
        anchorX(OsbEasing.NONE, time, time, anchorX, anchorX);
    }

    /** Adds a `anchorY` command with a named easing. */
    public void anchorY(OsbEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, startAnchorY))).end(CommandValue.vector2(new Vector2(0.0, endAnchorY))).build());
    }

    /** Adds a `anchorY` command with an intensified named easing. */
    public void anchorY(Easing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, startAnchorY))).end(CommandValue.vector2(new Vector2(0.0, endAnchorY))).build());
    }

    /** Adds a `anchorY` command with a cubic-bezier easing. */
    public void anchorY(CubicBezierEasing easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, startAnchorY))).end(CommandValue.vector2(new Vector2(0.0, endAnchorY))).build());
    }

    /** Adds a `anchorY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchorY(double[] easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(cubicBezier(easing), startTime, endTime, startAnchorY, endAnchorY);
    }

    /** Adds a `anchorY` command using a wire easing anchorY. */
    public void anchorY(EasingValue easing, Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(new Vector2(0.0, startAnchorY))).end(CommandValue.vector2(new Vector2(0.0, endAnchorY))).build());
    }

    /** Adds a `anchorY` command with linear easing. */
    public void anchorY(Double startTime, Double endTime, Double startAnchorY, Double endAnchorY) throws ApiException {
        anchorY(OsbEasing.NONE, startTime, endTime, startAnchorY, endAnchorY);
    }

    /** Sets the Y axis at a single time. */
    public void anchorY(Double time, Double anchorY) throws ApiException {
        anchorY(OsbEasing.NONE, time, time, anchorY, anchorY);
    }

    /** Adds a `anchor` command with a named easing. */
    public void anchor(OsbEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startAnchor)).end(CommandValue.vector2(endAnchor)).build());
    }

    /** Adds a `anchor` command with an intensified named easing. */
    public void anchor(Easing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startAnchor)).end(CommandValue.vector2(endAnchor)).build());
    }

    /** Adds a `anchor` command with a cubic-bezier easing. */
    public void anchor(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(startAnchor)).end(CommandValue.vector2(endAnchor)).build());
    }

    /** Adds a `anchor` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchor(double[] easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(cubicBezier(easing), startTime, endTime, startAnchor, endAnchor);
    }

    /** Adds a `anchor` command using a wire easing anchor. */
    public void anchor(EasingValue easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(startAnchor)).end(CommandValue.vector2(endAnchor)).build());
    }

    /** Adds a `anchor` command with linear easing. */
    public void anchor(Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        anchor(OsbEasing.NONE, startTime, endTime, startAnchor, endAnchor);
    }

    /** Sets `anchor` at a single time. */
    public void anchor(Double time, Vector2 anchor) throws ApiException {
        anchor(OsbEasing.NONE, time, time, anchor, anchor);
    }

    /** Adds a `color` command with a named easing. */
    public void color(OsbEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `color` command with an intensified named easing. */
    public void color(Easing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `color` command with a cubic-bezier easing. */
    public void color(CubicBezierEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `color` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void color(double[] easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        color(cubicBezier(easing), startTime, endTime, startColor, endColor);
    }

    /** Adds a `color` command using a wire easing color. */
    public void color(EasingValue easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `color` command with linear easing. */
    public void color(Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        color(OsbEasing.NONE, startTime, endTime, startColor, endColor);
    }

    /** Sets `color` at a single time. */
    public void color(Double time, Color4 color) throws ApiException {
        color(OsbEasing.NONE, time, time, color, color);
    }

    /** Adds a `colorHsb` command with a named easing. */
    public void colorHsb(OsbEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `colorHsb` command with an intensified named easing. */
    public void colorHsb(Easing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `colorHsb` command with a cubic-bezier easing. */
    public void colorHsb(CubicBezierEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `colorHsb` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void colorHsb(double[] easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        colorHsb(cubicBezier(easing), startTime, endTime, startColor, endColor);
    }

    /** Adds a `colorHsb` command using a wire easing color. */
    public void colorHsb(EasingValue easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.color(startColor)).end(CommandValue.color(endColor)).build());
    }

    /** Adds a `colorHsb` command with linear easing. */
    public void colorHsb(Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        colorHsb(OsbEasing.NONE, startTime, endTime, startColor, endColor);
    }

    /** Sets `colorHsb` at a single time. */
    public void colorHsb(Double time, Color4 color) throws ApiException {
        colorHsb(OsbEasing.NONE, time, time, color, color);
    }

    /** Adds a `ADDITIVE` parameter command. */
    public void additive(Double startTime, Double endTime) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.ADDITIVE).build());
    }

    /** Sets the `ADDITIVE` parameter at a single time. */
    public void additive(Double time) throws ApiException {
        additive(time, time);
    }

    /** Adds a `FLIP_HORIZONTAL` parameter command. */
    public void flipH(Double startTime, Double endTime) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.FLIP_HORIZONTAL).build());
    }

    /** Sets the `FLIP_HORIZONTAL` parameter at a single time. */
    public void flipH(Double time) throws ApiException {
        flipH(time, time);
    }

    /** Adds a `FLIP_VERTICAL` parameter command. */
    public void flipV(Double startTime, Double endTime) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.FLIP_VERTICAL).build());
    }

    /** Sets the `FLIP_VERTICAL` parameter at a single time. */
    public void flipV(Double time) throws ApiException {
        flipV(time, time);
    }

    /** Adds a `parameter` command with an explicit parameter kind. */
    public void parameter(OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command with an intensified named easing. */
    public void parameter(Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command with a cubic-bezier easing. */
    public void parameter(CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command using a wire easing value. */
    public void parameter(EasingValue easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(GroupCommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Builds a cubic-bezier easing from `[x1, y1, x2, y2]` control points. */
    private static CubicBezierEasing cubicBezier(double[] points) {
        if (points.length != 4) throw new IllegalArgumentException("Cubic-bezier easing needs four control points");
        return new CubicBezierEasing(points[0], points[1], points[2], points[3]);
    }

    /** The group position at `time`. */
    public Vector2 positionAt(double time) throws ApiException { return stateAt(time).getPosition(); }

    /** The group X position at `time`. */
    public double positionXAt(double time) throws ApiException { return stateAt(time).getPosition().getX(); }

    /** The group Y position at `time`. */
    public double positionYAt(double time) throws ApiException { return stateAt(time).getPosition().getY(); }

    /** The group scale at `time`. */
    public Vector2 scaleAt(double time) throws ApiException { return stateAt(time).getScale(); }

    /** The group X scale at `time`. */
    public double scaleXAt(double time) throws ApiException { return stateAt(time).getScale().getX(); }

    /** The group Y scale at `time`. */
    public double scaleYAt(double time) throws ApiException { return stateAt(time).getScale().getY(); }

    /** The group rotation at `time` in radians. */
    public double rotationAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The group rotation at `time` in radians. */
    public double rotationXAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The group rotation at `time` in radians. */
    public double rotationYAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The group opacity at `time`. */
    public double opacityAt(double time) throws ApiException { return stateAt(time).getOpacity(); }

    /** The group color at `time`. */
    public Color4 colorAt(double time) throws ApiException { return stateAt(time).getColor(); }

    /** The group origin anchor offset at `time`. */
    public Vector2 anchorAt(double time) throws ApiException { return stateAt(time).getAnchor(); }

    /** The group X anchor offset at `time`. */
    public double anchorXAt(double time) throws ApiException { return stateAt(time).getAnchor().getX(); }

    /** The group Y anchor offset at `time`. */
    public double anchorYAt(double time) throws ApiException { return stateAt(time).getAnchor().getY(); }

    /** Whether the group is additive at `time`. */
    public boolean additiveAt(double time) throws ApiException { return stateAt(time).getAdditive(); }

    /** Whether the group is horizontally flipped at `time`. */
    public boolean flipHAt(double time) throws ApiException { return stateAt(time).getFlipH(); }

    /** Whether the group is vertically flipped at `time`. */
    public boolean flipVAt(double time) throws ApiException { return stateAt(time).getFlipV(); }
}
