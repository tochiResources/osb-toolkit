package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TimelineContextAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.OptionalBeatmapResult;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.TimelineContextAddSceneRequest;
import moe.tochi.osbtk.model.TimelineContextAssignDifficultyRequest;
import moe.tochi.osbtk.model.TimelineContextAssignMapsetRequest;
import moe.tochi.osbtk.model.TimelineContextCreateRequest;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.TimelineContextRequest;
import moe.tochi.osbtk.model.TimelineContextSelectDifficultyRequest;
import moe.tochi.osbtk.model.TimelineContextSelectMapsetRequest;
import moe.tochi.osbtk.model.TimelineContextTimeRequest;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextSelectMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `TimelineContext` base client.
 */
public abstract class TimelineContext {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param timeline The timeline to inspect.
     *
     * @return The active beatmap selected by the timeline context
     */
    public static moe.tochi.osbtk.model.OptionalBeatmapResult activeBeatmap(moe.tochi.osbtk.model.TimelineContext timeline) throws ApiException {
        return activeBeatmap(TimelineContextOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @return The active beatmap selected by the timeline context
     */
    public static moe.tochi.osbtk.model.OptionalBeatmapResult activeBeatmap(TimelineContextOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).activeBeatmap(new TimelineContextRequest()
            .timeline(options.timeline));
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param timeline The timeline to update.
     * @param scene The scene to add.
     *
     * @return The timeline with the scene added
     */
    public static moe.tochi.osbtk.model.TimelineContext addScene(moe.tochi.osbtk.model.TimelineContext timeline, Scene scene) throws ApiException {
        return addScene(TimelineContextAddSceneOptions.builder().timeline(timeline).scene(scene).build());
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @return The timeline with the scene added
     */
    public static moe.tochi.osbtk.model.TimelineContext addScene(TimelineContextAddSceneOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).addScene(new TimelineContextAddSceneRequest()
            .scene(options.scene)
            .timeline(options.timeline));
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     *
     * @return The timeline with the difficulty assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignDifficulty(moe.tochi.osbtk.model.TimelineContext timeline, Beatmap beatmap) throws ApiException {
        return assignDifficulty(TimelineContextAssignDifficultyOptions.builder().timeline(timeline).beatmap(beatmap).build());
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The timeline with the difficulty assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignDifficulty(moe.tochi.osbtk.model.TimelineContext timeline, Beatmap beatmap, TimelineContextAssignDifficultyOptions.Builder options) throws ApiException {
        return assignDifficulty(options.timeline(timeline).beatmap(beatmap).build());
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @return The timeline with the difficulty assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignDifficulty(TimelineContextAssignDifficultyOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).assignDifficulty(new TimelineContextAssignDifficultyRequest()
            .beatmap(options.beatmap)
            .mapset(options.mapset)
            .select(options.select)
            .timeline(options.timeline));
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param mapset The mapset to assign (replaces a same-named mapset).
     *
     * @return The timeline with the mapset assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignMapset(moe.tochi.osbtk.model.TimelineContext timeline, Mapset mapset) throws ApiException {
        return assignMapset(TimelineContextAssignMapsetOptions.builder().timeline(timeline).mapset(mapset).build());
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param timeline The timeline to update.
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The timeline with the mapset assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignMapset(moe.tochi.osbtk.model.TimelineContext timeline, Mapset mapset, TimelineContextAssignMapsetOptions.Builder options) throws ApiException {
        return assignMapset(options.timeline(timeline).mapset(mapset).build());
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @return The timeline with the mapset assigned
     */
    public static moe.tochi.osbtk.model.TimelineContext assignMapset(TimelineContextAssignMapsetOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).assignMapset(new TimelineContextAssignMapsetRequest()
            .mapset(options.mapset)
            .select(options.select)
            .timeline(options.timeline));
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     *
     * @return The timeline context information
     */
    public static moe.tochi.osbtk.model.TimelineContextInfo contextInfo(moe.tochi.osbtk.model.TimelineContext timeline) throws ApiException {
        return contextInfo(TimelineContextTimeOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The timeline context information
     */
    public static moe.tochi.osbtk.model.TimelineContextInfo contextInfo(moe.tochi.osbtk.model.TimelineContext timeline, TimelineContextTimeOptions.Builder options) throws ApiException {
        return contextInfo(options.timeline(timeline).build());
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @return The timeline context information
     */
    public static moe.tochi.osbtk.model.TimelineContextInfo contextInfo(TimelineContextTimeOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).contextInfo(new TimelineContextTimeRequest()
            .time(options.time)
            .timeline(options.timeline));
    }

    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @return The new timeline context
     */
    public static moe.tochi.osbtk.model.TimelineContext create() throws ApiException {
        return create(TimelineContextCreateOptions.builder().build());
    }

    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     *
     * @return The new timeline context
     */
    public static moe.tochi.osbtk.model.TimelineContext create(Double endTime) throws ApiException {
        return create(TimelineContextCreateOptions.builder().endTime(endTime).build());
    }

    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The new timeline context
     */
    public static moe.tochi.osbtk.model.TimelineContext create(Double endTime, TimelineContextCreateOptions.Builder options) throws ApiException {
        return create(options.endTime(endTime).build());
    }

    /**
     * Create an empty timeline context that can host scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @return The new timeline context
     */
    public static moe.tochi.osbtk.model.TimelineContext create(TimelineContextCreateOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).create(new TimelineContextCreateRequest()
            .endTime(options.endTime)
            .index(options.index)
            .name(options.name)
            .startTime(options.startTime));
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param timeline The timeline to update.
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @return The timeline with the difficulty selected
     */
    public static moe.tochi.osbtk.model.TimelineContext selectDifficulty(moe.tochi.osbtk.model.TimelineContext timeline, String difficulty) throws ApiException {
        return selectDifficulty(TimelineContextSelectDifficultyOptions.builder().timeline(timeline).difficulty(difficulty).build());
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param timeline The timeline to update.
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The timeline with the difficulty selected
     */
    public static moe.tochi.osbtk.model.TimelineContext selectDifficulty(moe.tochi.osbtk.model.TimelineContext timeline, String difficulty, TimelineContextSelectDifficultyOptions.Builder options) throws ApiException {
        return selectDifficulty(options.timeline(timeline).difficulty(difficulty).build());
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @return The timeline with the difficulty selected
     */
    public static moe.tochi.osbtk.model.TimelineContext selectDifficulty(TimelineContextSelectDifficultyOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).selectDifficulty(new TimelineContextSelectDifficultyRequest()
            .difficulty(options.difficulty)
            .mapset(options.mapset)
            .timeline(options.timeline));
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param timeline The timeline to update.
     * @param name The mapset name to activate.
     *
     * @return The timeline with the mapset selected
     */
    public static moe.tochi.osbtk.model.TimelineContext selectMapset(moe.tochi.osbtk.model.TimelineContext timeline, String name) throws ApiException {
        return selectMapset(TimelineContextSelectMapsetOptions.builder().timeline(timeline).name(name).build());
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @return The timeline with the mapset selected
     */
    public static moe.tochi.osbtk.model.TimelineContext selectMapset(TimelineContextSelectMapsetOptions options) throws ApiException {
        return new TimelineContextAPI(configuration()).selectMapset(new TimelineContextSelectMapsetRequest()
            .name(options.name)
            .timeline(options.timeline));
    }
}
