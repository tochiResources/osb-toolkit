package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CommandRequest;
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.HandleRequest;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.SpriteBoundsRequest;
import moe.tochi.osbtk.model.SpriteClearCommandsRequest;
import moe.tochi.osbtk.model.SpriteClearRequest;
import moe.tochi.osbtk.model.SpriteCommandStats;
import moe.tochi.osbtk.model.SpriteCommandsResult;
import moe.tochi.osbtk.model.SpriteExcludeRequest;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.SpriteInitialStateRequest;
import moe.tochi.osbtk.model.SpriteNameRequest;
import moe.tochi.osbtk.model.SpriteState;
import moe.tochi.osbtk.model.SpriteTimeRequest;
import moe.tochi.osbtk.model.SpriteWriteOsbRequest;
import moe.tochi.osbtk.model.StartLoopGroupRequest;
import moe.tochi.osbtk.model.StartTriggerGroupRequest;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CommandOptions;
import moe.tochi.osbtk.client.SpriteBoundsOptions;
import moe.tochi.osbtk.client.SpriteClearCommandsOptions;
import moe.tochi.osbtk.client.SpriteClearOptions;
import moe.tochi.osbtk.client.SpriteExcludeOptions;
import moe.tochi.osbtk.client.SpriteInitialStateOptions;
import moe.tochi.osbtk.client.SpriteNameOptions;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import moe.tochi.osbtk.client.SpriteWriteOsbOptions;
import moe.tochi.osbtk.client.StartLoopGroupOptions;
import moe.tochi.osbtk.client.StartTriggerGroupOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Sprite` base client.
 */
public abstract class Sprite implements AutoCloseable {
    private final SpriteAPI api;
    /** The bound layer handle. */
    protected final int layer;
    /** The bound sprite handle. */
    protected final int sprite;

    /**
     * Creates a sprite base client bound to a layer/sprite handle pair.
     *
     * @param configuration the client configuration
     * @param api the sprite API
     * @param layer the layer handle
     * @param sprite the sprite handle
     */
    protected Sprite(ApiClient configuration, SpriteAPI api, int layer, int sprite) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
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
     * Returns the layer handle.
     *
     * @return the layer handle
     */
    public int layer() {
        return this.layer;
    }

    /**
     * Returns the sprite handle.
     *
     * @return the sprite handle
     */
    public int sprite() {
        return this.sprite;
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands() throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().build());
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut) throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime) throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut, Double fromTime, Double toTime) throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().cleanCut(cleanCut).fromTime(fromTime).toTime(toTime).build());
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(SpriteClearOptions options) throws ApiException {
        return api.clearAllCommands(new SpriteClearRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .layer(this.layer)
            .sprite(this.sprite)
            .toTime(options.toTime)).getValue();
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind) throws ApiException {
        return clearCommands(SpriteClearCommandsOptions.builder().kind(kind).build());
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind, Boolean cleanCut) throws ApiException {
        return clearCommands(SpriteClearCommandsOptions.builder().kind(kind).cleanCut(cleanCut).build());
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind, Boolean cleanCut, Double fromTime) throws ApiException {
        return clearCommands(SpriteClearCommandsOptions.builder().kind(kind).cleanCut(cleanCut).fromTime(fromTime).build());
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind, Boolean cleanCut, Double fromTime, Double toTime) throws ApiException {
        return clearCommands(SpriteClearCommandsOptions.builder().kind(kind).cleanCut(cleanCut).fromTime(fromTime).toTime(toTime).build());
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(SpriteClearCommandsOptions options) throws ApiException {
        return api.clearCommands(new SpriteClearCommandsRequest()
            .cleanCut(options.cleanCut)
            .fromTime(options.fromTime)
            .kind(options.kind)
            .layer(this.layer)
            .sprite(this.sprite)
            .toTime(options.toTime)).getValue();
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing, CommandValue start) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandValue start) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing, CommandValue start) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.OsbEasing easing, CommandValue start, CommandValue end) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandValue start, CommandValue end) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     */
    public void command(CommandRequestKind kind, Double startTime, Double endTime, moe.tochi.osbtk.model.Easing easing, CommandValue start, CommandValue end) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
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
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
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
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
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
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param options A sprite command with typed endpoint values.
     */
    public void command(CommandOptions options) throws ApiException {
        api.command(new CommandRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .kind(options.kind)
            .layer(this.layer)
            .parameter(options.parameter)
            .sprite(this.sprite)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the sprite.
     *
     * @return The sprite's command counts, costs, bounds and diagnostics
     */
    public moe.tochi.osbtk.model.SpriteCommandStats commandStats() throws ApiException {
        return api.commandStats(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Return the sprite's top-level commands, loop groups and trigger groups.
     *
     * @return The sprite's commands, loops and triggers
     */
    public moe.tochi.osbtk.model.SpriteCommandsResult commands() throws ApiException {
        return api.commands(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Close the most recent loop or trigger command group on the sprite.
     */
    public void endGroup() throws ApiException {
        api.endGroup(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     *
     * @return Whether the sprite's sampled bounds intersect the screen
     */
    public boolean inScreenBounds(Vector2 size, Double time) throws ApiException {
        return inScreenBounds(SpriteBoundsOptions.builder().size(size).time(time).build());
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     *
     * @return Whether the sprite's sampled bounds intersect the screen
     */
    public boolean inScreenBounds(Vector2 size, Double time, Box2 bounds) throws ApiException {
        return inScreenBounds(SpriteBoundsOptions.builder().size(size).time(time).bounds(bounds).build());
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     * @param originOffset An additional origin offset in texture pixels.
     *
     * @return Whether the sprite's sampled bounds intersect the screen
     */
    public boolean inScreenBounds(Vector2 size, Double time, Box2 bounds, Vector2 originOffset) throws ApiException {
        return inScreenBounds(SpriteBoundsOptions.builder().size(size).time(time).bounds(bounds).originOffset(originOffset).build());
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param options An instance screen-bounds query.
     *
     * @return Whether the sprite's sampled bounds intersect the screen
     */
    public boolean inScreenBounds(SpriteBoundsOptions options) throws ApiException {
        return api.inScreenBounds(new SpriteBoundsRequest()
            .bounds(options.bounds)
            .layer(this.layer)
            .originOffset(options.originOffset)
            .size(options.size)
            .sprite(this.sprite)
            .time(options.time)).getValue();
    }

    /**
     * Return the sprite's identifier, texture, origin and initial state.
     *
     * @return The sprite's initial state
     */
    public moe.tochi.osbtk.model.SpriteInfo info() throws ApiException {
        return api.info(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Whether any command is active at the time
     */
    public boolean isActive(Double time) throws ApiException {
        return isActive(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @return Whether any command is active at the time
     */
    public boolean isActive(SpriteTimeOptions options) throws ApiException {
        return api.isActive(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time)).getValue();
    }

    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param exclude Whether the sprite is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(SpriteExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param options Set a sprite's excluded flag.
     */
    public void setExclude(SpriteExcludeOptions options) throws ApiException {
        api.setExclude(new SpriteExcludeRequest()
            .exclude(options.exclude)
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState() throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).origin(origin).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).origin(origin).position(position).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).origin(origin).position(position).rotation(rotation).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     * @param scale The new initial scale.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation, Vector2 scale) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).origin(origin).position(position).rotation(rotation).scale(scale).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     * @param scale The new initial scale.
     * @param texturePath The new texture path.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation, Vector2 scale, String texturePath) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).color(color).commandSplitThreshold(commandSplitThreshold).exclude(exclude).flipH(flipH).flipV(flipV).name(name).opacity(opacity).origin(origin).position(position).rotation(rotation).scale(scale).texturePath(texturePath).build());
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(SpriteInitialStateOptions options) throws ApiException {
        return api.setInitialState(new SpriteInitialStateRequest()
            .additive(options.additive)
            .color(options.color)
            .commandSplitThreshold(options.commandSplitThreshold)
            .exclude(options.exclude)
            .flipH(options.flipH)
            .flipV(options.flipV)
            .layer(this.layer)
            .name(options.name)
            .opacity(options.opacity)
            .origin(options.origin)
            .position(options.position)
            .rotation(options.rotation)
            .scale(options.scale)
            .sprite(this.sprite)
            .texturePath(options.texturePath));
    }

    /**
     * Set the sprite's display name.
     *
     * @param name The new sprite name.
     */
    public void setName(String name) throws ApiException {
        setName(SpriteNameOptions.builder().name(name).build());
    }

    /**
     * Set the sprite's display name.
     *
     * @param options Set a sprite's name.
     */
    public void setName(SpriteNameOptions options) throws ApiException {
        api.setName(new SpriteNameRequest()
            .layer(this.layer)
            .name(options.name)
            .sprite(this.sprite));
    }

    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param startTime The loop start time in milliseconds.
     * @param count The number of iterations.
     */
    public void startLoopGroup(Double startTime, Double count) throws ApiException {
        startLoopGroup(StartLoopGroupOptions.builder().startTime(startTime).count(count).build());
    }

    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param options Start a loop group.
     */
    public void startLoopGroup(StartLoopGroupOptions options) throws ApiException {
        api.startLoopGroup(new StartLoopGroupRequest()
            .count(options.count)
            .layer(this.layer)
            .sprite(this.sprite)
            .startTime(options.startTime));
    }

    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param name The trigger name (matches a hit object).
     * @param startTime The trigger start time in milliseconds.
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     */
    public void startTriggerGroup(String name, Double startTime, Double endTime, Integer group) throws ApiException {
        startTriggerGroup(StartTriggerGroupOptions.builder().name(name).startTime(startTime).endTime(endTime).group(group).build());
    }

    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param options Start a trigger group.
     */
    public void startTriggerGroup(StartTriggerGroupOptions options) throws ApiException {
        api.startTriggerGroup(new StartTriggerGroupRequest()
            .endTime(options.endTime)
            .group(options.group)
            .layer(this.layer)
            .name(options.name)
            .sprite(this.sprite)
            .startTime(options.startTime));
    }

    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled sprite state
     */
    public moe.tochi.osbtk.model.SpriteState stateAt(Double time) throws ApiException {
        return stateAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @return The sampled sprite state
     */
    public moe.tochi.osbtk.model.SpriteState stateAt(SpriteTimeOptions options) throws ApiException {
        return api.stateAt(new SpriteTimeRequest()
            .layer(this.layer)
            .sprite(this.sprite)
            .time(options.time));
    }

    /**
     * Return the sprite's effective command time span.
     *
     * @return The sprite's command time span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb() throws ApiException {
        return writeOsb(SpriteWriteOsbOptions.builder().build());
    }

    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb(ExportSettings exportSettings) throws ApiException {
        return writeOsb(SpriteWriteOsbOptions.builder().exportSettings(exportSettings).build());
    }

    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb(SpriteWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new SpriteWriteOsbRequest()
            .exportSettings(options.exportSettings)
            .layer(this.layer)
            .sprite(this.sprite)).getValue();
    }

    /** Adds a `moveX` command with a named easing. */
    public void moveX(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveX` command with an intensified named easing. */
    public void moveX(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveX` command with a cubic-bezier easing. */
    public void moveX(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void moveX(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `moveX` command using a wire easing value. */
    public void moveX(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_X).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveX` command with linear easing. */
    public void moveX(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `moveX` command using an easing and a scalar range. */
    public void moveX(Double time, Double value) throws ApiException {
        moveX(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `moveY` command with a named easing. */
    public void moveY(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveY` command with an intensified named easing. */
    public void moveY(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveY` command with a cubic-bezier easing. */
    public void moveY(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void moveY(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `moveY` command using a wire easing value. */
    public void moveY(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE_Y).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `moveY` command with linear easing. */
    public void moveY(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `moveY` command using an easing and a scalar range. */
    public void moveY(Double time, Double value) throws ApiException {
        moveY(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `scale` command with a named easing. */
    public void scale(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scale` command with an intensified named easing. */
    public void scale(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scale` command with a cubic-bezier easing. */
    public void scale(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scale` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scale(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `scale` command using a wire easing value. */
    public void scale(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scale` command with linear easing. */
    public void scale(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scale(Double time, Double value) throws ApiException {
        scale(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `scaleX` command with a named easing. */
    public void scaleX(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleX` command with an intensified named easing. */
    public void scaleX(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleX` command with a cubic-bezier easing. */
    public void scaleX(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleX(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `scaleX` command using a wire easing value. */
    public void scaleX(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleX` command with linear easing. */
    public void scaleX(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleX(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scaleX(Double time, Double value) throws ApiException {
        scaleX(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `scaleY` command with a named easing. */
    public void scaleY(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleY` command with an intensified named easing. */
    public void scaleY(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleY` command with a cubic-bezier easing. */
    public void scaleY(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleY(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `scaleY` command using a wire easing value. */
    public void scaleY(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `scaleY` command with linear easing. */
    public void scaleY(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scaleY(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `scale` command using an easing and a scalar range. */
    public void scaleY(Double time, Double value) throws ApiException {
        scaleY(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `rotate` command with a named easing. */
    public void rotate(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotate` command with an intensified named easing. */
    public void rotate(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotate` command with a cubic-bezier easing. */
    public void rotate(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotate` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotate(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `rotate` command using a wire easing value. */
    public void rotate(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotate` command with linear easing. */
    public void rotate(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotate(Double time, Double value) throws ApiException {
        rotate(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `rotateX` command with a named easing. */
    public void rotateX(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateX` command with an intensified named easing. */
    public void rotateX(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateX` command with a cubic-bezier easing. */
    public void rotateX(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotateX(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `rotateX` command using a wire easing value. */
    public void rotateX(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateX` command with linear easing. */
    public void rotateX(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateX(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotateX(Double time, Double value) throws ApiException {
        rotateX(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `rotateY` command with a named easing. */
    public void rotateY(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateY` command with an intensified named easing. */
    public void rotateY(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateY` command with a cubic-bezier easing. */
    public void rotateY(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void rotateY(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `rotateY` command using a wire easing value. */
    public void rotateY(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ROTATE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `rotateY` command with linear easing. */
    public void rotateY(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotateY(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `rotate` command using an easing and a scalar range. */
    public void rotateY(Double time, Double value) throws ApiException {
        rotateY(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `fade` command with a named easing. */
    public void fade(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `fade` command with an intensified named easing. */
    public void fade(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `fade` command with a cubic-bezier easing. */
    public void fade(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `fade` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void fade(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `fade` command using a wire easing value. */
    public void fade(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.FADE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(start)).end(CommandValue.scalar(end)).build());
    }

    /** Adds a `fade` command with linear easing. */
    public void fade(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Adds a `fade` command using an easing and a scalar range. */
    public void fade(Double time, Double value) throws ApiException {
        fade(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `move` command with a named easing. */
    public void move(OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `move` command with an intensified named easing. */
    public void move(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `move` command with a cubic-bezier easing. */
    public void move(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `move` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void move(double[] easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `move` command using a wire easing value. */
    public void move(EasingValue easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.MOVE).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `move` command with linear easing. */
    public void move(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets `move` at a single time. */
    public void move(Double time, Vector2 value) throws ApiException {
        move(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `scaleVec` command with a named easing. */
    public void scaleVec(OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `scaleVec` command with an intensified named easing. */
    public void scaleVec(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `scaleVec` command with a cubic-bezier easing. */
    public void scaleVec(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `scaleVec` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void scaleVec(double[] easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `scaleVec` command using a wire easing value. */
    public void scaleVec(EasingValue easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.SCALE_VEC).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `scaleVec` command with linear easing. */
    public void scaleVec(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets `scaleVec` at a single time. */
    public void scaleVec(Double time, Vector2 value) throws ApiException {
        scaleVec(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `anchorX` command with a named easing. */
    public void anchorX(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(start, 0.0))).end(CommandValue.vector2(new Vector2(end, 0.0))).build());
    }

    /** Adds a `anchorX` command with an intensified named easing. */
    public void anchorX(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(start, 0.0))).end(CommandValue.vector2(new Vector2(end, 0.0))).build());
    }

    /** Adds a `anchorX` command with a cubic-bezier easing. */
    public void anchorX(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(start, 0.0))).end(CommandValue.vector2(new Vector2(end, 0.0))).build());
    }

    /** Adds a `anchorX` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchorX(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `anchorX` command using a wire easing value. */
    public void anchorX(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(new Vector2(start, 0.0))).end(CommandValue.vector2(new Vector2(end, 0.0))).build());
    }

    /** Adds a `anchorX` command with linear easing. */
    public void anchorX(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorX(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets the X axis at a single time. */
    public void anchorX(Double time, Double value) throws ApiException {
        anchorX(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `anchorY` command with a named easing. */
    public void anchorY(OsbEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, start))).end(CommandValue.vector2(new Vector2(0.0, end))).build());
    }

    /** Adds a `anchorY` command with an intensified named easing. */
    public void anchorY(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, start))).end(CommandValue.vector2(new Vector2(0.0, end))).build());
    }

    /** Adds a `anchorY` command with a cubic-bezier easing. */
    public void anchorY(CubicBezierEasing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(new Vector2(0.0, start))).end(CommandValue.vector2(new Vector2(0.0, end))).build());
    }

    /** Adds a `anchorY` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchorY(double[] easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `anchorY` command using a wire easing value. */
    public void anchorY(EasingValue easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(new Vector2(0.0, start))).end(CommandValue.vector2(new Vector2(0.0, end))).build());
    }

    /** Adds a `anchorY` command with linear easing. */
    public void anchorY(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        anchorY(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets the Y axis at a single time. */
    public void anchorY(Double time, Double value) throws ApiException {
        anchorY(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `anchor` command with a named easing. */
    public void anchor(OsbEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `anchor` command with an intensified named easing. */
    public void anchor(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `anchor` command with a cubic-bezier easing. */
    public void anchor(CubicBezierEasing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `anchor` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void anchor(double[] easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `anchor` command using a wire easing value. */
    public void anchor(EasingValue easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.ANCHOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.vector2(start)).end(CommandValue.vector2(end)).build());
    }

    /** Adds a `anchor` command with linear easing. */
    public void anchor(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets `anchor` at a single time. */
    public void anchor(Double time, Vector2 value) throws ApiException {
        anchor(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `color` command with a named easing. */
    public void color(OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `color` command with an intensified named easing. */
    public void color(Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `color` command with a cubic-bezier easing. */
    public void color(CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `color` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void color(double[] easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `color` command using a wire easing value. */
    public void color(EasingValue easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `color` command with linear easing. */
    public void color(Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets `color` at a single time. */
    public void color(Double time, Color4 value) throws ApiException {
        color(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `colorHsb` command with a named easing. */
    public void colorHsb(OsbEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `colorHsb` command with an intensified named easing. */
    public void colorHsb(Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `colorHsb` command with a cubic-bezier easing. */
    public void colorHsb(CubicBezierEasing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(new EasingValue(easing)).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `colorHsb` command from [x1, y1, x2, y2] cubic-bezier control points. */
    public void colorHsb(double[] easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(cubicBezier(easing), startTime, endTime, start, end);
    }

    /** Adds a `colorHsb` command using a wire easing value. */
    public void colorHsb(EasingValue easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.COLOR_HSB).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.color(start)).end(CommandValue.color(end)).build());
    }

    /** Adds a `colorHsb` command with linear easing. */
    public void colorHsb(Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(OsbEasing.NONE, startTime, endTime, start, end);
    }

    /** Sets `colorHsb` at a single time. */
    public void colorHsb(Double time, Color4 value) throws ApiException {
        colorHsb(OsbEasing.NONE, time, time, value, value);
    }

    /** Adds a `ADDITIVE` parameter command. */
    public void additive(Double startTime, Double endTime) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.ADDITIVE).build());
    }

    /** Sets the `ADDITIVE` parameter at a single time. */
    public void additive(Double time) throws ApiException {
        additive(time, time);
    }

    /** Adds a `FLIP_HORIZONTAL` parameter command. */
    public void flipH(Double startTime, Double endTime) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.FLIP_HORIZONTAL).build());
    }

    /** Sets the `FLIP_HORIZONTAL` parameter at a single time. */
    public void flipH(Double time) throws ApiException {
        flipH(time, time);
    }

    /** Adds a `FLIP_VERTICAL` parameter command. */
    public void flipV(Double startTime, Double endTime) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(OsbEasing.NONE).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(ParameterType.FLIP_VERTICAL).build());
    }

    /** Sets the `FLIP_VERTICAL` parameter at a single time. */
    public void flipV(Double time) throws ApiException {
        flipV(time, time);
    }

    /** Adds a `parameter` command with an explicit parameter kind. */
    public void parameter(OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command with an intensified named easing. */
    public void parameter(Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command with a cubic-bezier easing. */
    public void parameter(CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Adds a `parameter` command using a wire easing value. */
    public void parameter(EasingValue easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(CommandRequestKind.PARAMETER).startTime(startTime).endTime(endTime).easing(easing).start(CommandValue.scalar(1)).end(CommandValue.scalar(1)).parameter(parameter).build());
    }

    /** Builds a cubic-bezier easing from `[x1, y1, x2, y2]` control points. */
    private static CubicBezierEasing cubicBezier(double[] points) {
        if (points.length != 4) throw new IllegalArgumentException("Cubic-bezier easing needs four control points");
        return new CubicBezierEasing(points[0], points[1], points[2], points[3]);
    }

    /** The sprite position at `time`. */
    public Vector2 positionAt(double time) throws ApiException { return stateAt(time).getPosition(); }

    /** The sprite X position at `time`. */
    public double positionXAt(double time) throws ApiException { return stateAt(time).getPosition().getX(); }

    /** The sprite Y position at `time`. */
    public double positionYAt(double time) throws ApiException { return stateAt(time).getPosition().getY(); }

    /** The sprite scale at `time`. */
    public Vector2 scaleAt(double time) throws ApiException { return stateAt(time).getScale(); }

    /** The sprite X scale at `time`. */
    public double scaleXAt(double time) throws ApiException { return stateAt(time).getScale().getX(); }

    /** The sprite Y scale at `time`. */
    public double scaleYAt(double time) throws ApiException { return stateAt(time).getScale().getY(); }

    /** The sprite rotation at `time` in radians. */
    public double rotationAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The sprite rotation at `time` in radians. */
    public double rotationXAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The sprite rotation at `time` in radians. */
    public double rotationYAt(double time) throws ApiException { return stateAt(time).getRotation(); }

    /** The sprite opacity at `time`. */
    public double opacityAt(double time) throws ApiException { return stateAt(time).getOpacity(); }

    /** The sprite color at `time`. */
    public Color4 colorAt(double time) throws ApiException { return stateAt(time).getColor(); }

    /** The sprite origin anchor offset at `time`. */
    public Vector2 anchorAt(double time) throws ApiException { return stateAt(time).getAnchor(); }

    /** The sprite X anchor offset at `time`. */
    public double anchorXAt(double time) throws ApiException { return stateAt(time).getAnchor().getX(); }

    /** The sprite Y anchor offset at `time`. */
    public double anchorYAt(double time) throws ApiException { return stateAt(time).getAnchor().getY(); }

    /** Whether the sprite is additive at `time`. */
    public boolean additiveAt(double time) throws ApiException { return stateAt(time).getAdditive(); }

    /** Whether the sprite is horizontally flipped at `time`. */
    public boolean flipHAt(double time) throws ApiException { return stateAt(time).getFlipH(); }

    /** Whether the sprite is vertically flipped at `time`. */
    public boolean flipVAt(double time) throws ApiException { return stateAt(time).getFlipV(); }
}
