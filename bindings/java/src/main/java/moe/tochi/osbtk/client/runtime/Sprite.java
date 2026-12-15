package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.model.Box2;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CommandRequest;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.ExportSettingsInput;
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
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

/**
 * The clean `Sprite` client.
 */
public final class Sprite {
    private final SpriteAPI api;
    private final int layer;
    private final int sprite;

    public Sprite(SpriteAPI api, int layer, int sprite) {
        this.api = api;
        this.layer = layer;
        this.sprite = sprite;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Sprite;
    }

    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands() throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().build());
    }

    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @return Whether any commands were cleared
     */
    public boolean clearAllCommands(Boolean cleanCut) throws ApiException {
        return clearAllCommands(SpriteClearOptions.builder().cleanCut(cleanCut).build());
    }

    /**
     * Clear all commands on a sprite, optionally within a time range.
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
     * Clear all commands on a sprite, optionally within a time range.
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
     * Clear all commands on a sprite, optionally within a time range.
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
     * Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @param kind The command kind to clear.
     *
     * @return Whether any commands were cleared
     */
    public boolean clearCommands(StoryboardCommandKind kind) throws ApiException {
        return clearCommands(SpriteClearCommandsOptions.builder().kind(kind).build());
    }

    /**
     * Clear commands of one kind on a sprite, optionally within a time range.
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
     * Clear commands of one kind on a sprite, optionally within a time range.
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
     * Clear commands of one kind on a sprite, optionally within a time range.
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
     * Clear commands of one kind on a sprite, optionally within a time range.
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
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, List<Double> cubicBezier) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).cubicBezier(cubicBezier).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     * @param endValue A typed end value (preferred over the legacy raw `end` field).
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, List<Double> cubicBezier, CommandValue endValue) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).cubicBezier(cubicBezier).endValue(endValue).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     * @param endValue A typed end value (preferred over the legacy raw `end` field).
     * @param startValue A typed start value (preferred over the legacy raw `start` field).
     */
    public void command(String kind, Double startTime, Double endTime, Easing easing, Object start, Object end, ParameterType parameter, List<Double> cubicBezier, CommandValue endValue, CommandValue startValue) throws ApiException {
        command(CommandOptions.builder().kind(kind).startTime(startTime).endTime(endTime).easing(easing).start(start).end(end).parameter(parameter).cubicBezier(cubicBezier).endValue(endValue).startValue(startValue).build());
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param options A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     */
    public void command(CommandOptions options) throws ApiException {
        api.command(new CommandRequest()
            .cubicBezier(options.cubicBezier)
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .endValue(options.endValue)
            .kind(options.kind)
            .layer(this.layer)
            .parameter(options.parameter)
            .sprite(this.sprite)
            .start(options.start)
            .startTime(options.startTime)
            .startValue(options.startValue));
    }

    /**
     * A sprite handle pair.
     *
     * @return The sprite's command counts, costs, bounds and diagnostics
     */
    public moe.tochi.osbtk.model.SpriteCommandStats commandStats() throws ApiException {
        return api.commandStats(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * A sprite handle pair.
     *
     * @return The sprite's commands, loops and triggers
     */
    public moe.tochi.osbtk.model.SpriteCommandsResult commands() throws ApiException {
        return api.commands(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * A sprite handle pair.
     */
    public void endGroup() throws ApiException {
        api.endGroup(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * An instance screen-bounds query.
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
     * An instance screen-bounds query.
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
     * An instance screen-bounds query.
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
     * An instance screen-bounds query.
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
     * A sprite handle pair.
     *
     * @return The sprite's initial state
     */
    public moe.tochi.osbtk.model.SpriteInfo info() throws ApiException {
        return api.info(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return Whether any command is active at the time
     */
    public boolean isActive(Double time) throws ApiException {
        return isActive(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * A sprite handle pair plus a sample time.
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
     * Set a sprite's excluded flag.
     *
     * @param exclude Whether the sprite is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(SpriteExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set a sprite's excluded flag.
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
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState() throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().build());
    }

    /**
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @param additive The new initial additive flag.
     *
     * @return The updated sprite state
     */
    public moe.tochi.osbtk.model.SpriteInfo setInitialState(Boolean additive) throws ApiException {
        return setInitialState(SpriteInitialStateOptions.builder().additive(additive).build());
    }

    /**
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Set a sprite's name.
     *
     * @param name The new sprite name.
     */
    public void setName(String name) throws ApiException {
        setName(SpriteNameOptions.builder().name(name).build());
    }

    /**
     * Set a sprite's name.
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
     * Start a loop group.
     *
     * @param startTime The loop start time in milliseconds.
     * @param count The number of iterations.
     */
    public void startLoopGroup(Double startTime, Double count) throws ApiException {
        startLoopGroup(StartLoopGroupOptions.builder().startTime(startTime).count(count).build());
    }

    /**
     * Start a loop group.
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
     * Start a trigger group.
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
     * Start a trigger group.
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
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @return The sampled sprite state
     */
    public moe.tochi.osbtk.model.SpriteState stateAt(Double time) throws ApiException {
        return stateAt(SpriteTimeOptions.builder().time(time).build());
    }

    /**
     * A sprite handle pair plus a sample time.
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
     * A sprite handle pair.
     *
     * @return The sprite's command time span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new HandleRequest()
            .layer(this.layer)
            .sprite(this.sprite));
    }

    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb() throws ApiException {
        return writeOsb(SpriteWriteOsbOptions.builder().build());
    }

    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @param export Optional writer/export settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb(ExportSettingsInput export) throws ApiException {
        return writeOsb(SpriteWriteOsbOptions.builder().export(export).build());
    }

    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @return The sprite's `.osb` text
     */
    public String writeOsb(SpriteWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new SpriteWriteOsbRequest()
            .export(options.export)
            .layer(this.layer)
            .sprite(this.sprite)).getValue();
    }

    public void moveX(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("moveX", startTime, endTime, easing, start, end);
    }

    public void moveX(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveX(Easing.NONE, startTime, endTime, start, end);
    }

    public void moveX(Double time, Double value) throws ApiException {
        moveX(Easing.NONE, time, time, value, value);
    }

    public void moveY(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("moveY", startTime, endTime, easing, start, end);
    }

    public void moveY(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        moveY(Easing.NONE, startTime, endTime, start, end);
    }

    public void moveY(Double time, Double value) throws ApiException {
        moveY(Easing.NONE, time, time, value, value);
    }

    public void scale(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("scale", startTime, endTime, easing, start, end);
    }

    public void scale(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        scale(Easing.NONE, startTime, endTime, start, end);
    }

    public void scale(Double time, Double value) throws ApiException {
        scale(Easing.NONE, time, time, value, value);
    }

    public void rotate(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("rotate", startTime, endTime, easing, start, end);
    }

    public void rotate(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        rotate(Easing.NONE, startTime, endTime, start, end);
    }

    public void rotate(Double time, Double value) throws ApiException {
        rotate(Easing.NONE, time, time, value, value);
    }

    public void fade(Easing easing, Double startTime, Double endTime, Double start, Double end) throws ApiException {
        command("fade", startTime, endTime, easing, start, end);
    }

    public void fade(Double startTime, Double endTime, Double start, Double end) throws ApiException {
        fade(Easing.NONE, startTime, endTime, start, end);
    }

    public void fade(Double time, Double value) throws ApiException {
        fade(Easing.NONE, time, time, value, value);
    }

    public void move(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command("move", startTime, endTime, easing, start, end);
    }

    public void move(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        move(Easing.NONE, startTime, endTime, start, end);
    }

    public void move(Double time, Vector2 value) throws ApiException {
        move(Easing.NONE, time, time, value, value);
    }

    public void scaleVec(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command("scaleVec", startTime, endTime, easing, start, end);
    }

    public void scaleVec(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        scaleVec(Easing.NONE, startTime, endTime, start, end);
    }

    public void scaleVec(Double time, Vector2 value) throws ApiException {
        scaleVec(Easing.NONE, time, time, value, value);
    }

    public void anchor(Easing easing, Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        command("anchor", startTime, endTime, easing, start, end);
    }

    public void anchor(Double startTime, Double endTime, Vector2 start, Vector2 end) throws ApiException {
        anchor(Easing.NONE, startTime, endTime, start, end);
    }

    public void anchor(Double time, Vector2 value) throws ApiException {
        anchor(Easing.NONE, time, time, value, value);
    }

    public void color(Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command("color", startTime, endTime, easing, start, end);
    }

    public void color(Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        color(Easing.NONE, startTime, endTime, start, end);
    }

    public void color(Double time, Color4 value) throws ApiException {
        color(Easing.NONE, time, time, value, value);
    }

    public void colorHsb(Easing easing, Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        command("colorHsb", startTime, endTime, easing, start, end);
    }

    public void colorHsb(Double startTime, Double endTime, Color4 start, Color4 end) throws ApiException {
        colorHsb(Easing.NONE, startTime, endTime, start, end);
    }

    public void colorHsb(Double time, Color4 value) throws ApiException {
        colorHsb(Easing.NONE, time, time, value, value);
    }

    public void additive(Double startTime, Double endTime) throws ApiException {
        command("parameter", startTime, endTime, Easing.NONE, 1, 1, ParameterType.ADDITIVE);
    }

    public void additive(Double time) throws ApiException {
        additive(time, time);
    }

    public void flipH(Double startTime, Double endTime) throws ApiException {
        command("parameter", startTime, endTime, Easing.NONE, 1, 1, ParameterType.FLIP_HORIZONTAL);
    }

    public void flipH(Double time) throws ApiException {
        flipH(time, time);
    }

    public void flipV(Double startTime, Double endTime) throws ApiException {
        command("parameter", startTime, endTime, Easing.NONE, 1, 1, ParameterType.FLIP_VERTICAL);
    }

    public void flipV(Double time) throws ApiException {
        flipV(time, time);
    }

    public void parameter(Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        command("parameter", startTime, endTime, easing, 1, 1, parameter);
    }
}
