package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.TimelineContextAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.MapsetInput;
import moe.tochi.osbtk.model.OptionalBeatmapResult;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.TimelineContextAddCameraRequest;
import moe.tochi.osbtk.model.TimelineContextAddSceneRequest;
import moe.tochi.osbtk.model.TimelineContextAssignDifficultyRequest;
import moe.tochi.osbtk.model.TimelineContextAssignMapsetRequest;
import moe.tochi.osbtk.model.TimelineContextCreateRequest;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.TimelineContextInput;
import moe.tochi.osbtk.model.TimelineContextRequest;
import moe.tochi.osbtk.model.TimelineContextSelectDifficultyRequest;
import moe.tochi.osbtk.model.TimelineContextSelectMapsetRequest;
import moe.tochi.osbtk.model.TimelineContextTimeRequest;
import moe.tochi.osbtk.client.TimelineContextAddCameraOptions;
import moe.tochi.osbtk.client.TimelineContextAddSceneOptions;
import moe.tochi.osbtk.client.TimelineContextAssignDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextAssignMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextCreateOptions;
import moe.tochi.osbtk.client.TimelineContextOptions;
import moe.tochi.osbtk.client.TimelineContextSelectDifficultyOptions;
import moe.tochi.osbtk.client.TimelineContextSelectMapsetOptions;
import moe.tochi.osbtk.client.TimelineContextTimeOptions;
import java.util.List;

/**
 * The abstract OsbClient `TimelineContext` base client.
 */
public abstract class TimelineContext implements AutoCloseable {
    private final TimelineContextAPI api;

    /**
     * Creates a TimelineContext base client.
     *
     * @param api the TimelineContext API
     */
    protected TimelineContext(TimelineContextAPI api) {
        this.api = api;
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
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param timeline The timeline to inspect.
     *
     * @return The active beatmap selected by the timeline context
     */
    public moe.tochi.osbtk.model.OptionalBeatmapResult activeBeatmap(TimelineContextInput timeline) throws ApiException {
        return activeBeatmap(TimelineContextOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
     *
     * @param options A timeline inspection request.
     *
     * @return The active beatmap selected by the timeline context
     */
    public moe.tochi.osbtk.model.OptionalBeatmapResult activeBeatmap(TimelineContextOptions options) throws ApiException {
        return api.activeBeatmap(new TimelineContextRequest()
            .timeline(options.timeline));
    }

    /**
     * Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
     *
     * @param camera The camera to add.
     * @param timeline The timeline to update.
     *
     * @return The timeline with the camera added
     */
    public moe.tochi.osbtk.model.TimelineContextInput addCamera(SceneCameraValue camera, TimelineContextInput timeline) throws ApiException {
        return addCamera(TimelineContextAddCameraOptions.builder().camera(camera).timeline(timeline).build());
    }

    /**
     * Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `TimelineContext.addCamera` with its payload fields.
     *
     * @return The timeline with the camera added
     */
    public moe.tochi.osbtk.model.TimelineContextInput addCamera(TimelineContextAddCameraOptions options) throws ApiException {
        return api.addCamera(new TimelineContextAddCameraRequest()
            .camera(options.camera)
            .timeline(options.timeline));
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param scene The scene to add.
     * @param timeline The timeline to update.
     *
     * @return The timeline with the scene added
     */
    public moe.tochi.osbtk.model.TimelineContextInput addScene(SceneInput scene, TimelineContextInput timeline) throws ApiException {
        return addScene(TimelineContextAddSceneOptions.builder().scene(scene).timeline(timeline).build());
    }

    /**
     * Add a scene to a timeline context; scenes may belong to worlds and timelines.
     *
     * @param options Wire request for `TimelineContext.addScene` with its payload fields.
     *
     * @return The timeline with the scene added
     */
    public moe.tochi.osbtk.model.TimelineContextInput addScene(TimelineContextAddSceneOptions options) throws ApiException {
        return api.addScene(new TimelineContextAddSceneRequest()
            .scene(options.scene)
            .timeline(options.timeline));
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     *
     * @return The timeline with the difficulty assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignDifficulty(Beatmap beatmap, TimelineContextInput timeline) throws ApiException {
        return assignDifficulty(TimelineContextAssignDifficultyOptions.builder().beatmap(beatmap).timeline(timeline).build());
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     * @param mapset The target mapset name (defaults to the active mapset).
     *
     * @return The timeline with the difficulty assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignDifficulty(Beatmap beatmap, TimelineContextInput timeline, String mapset) throws ApiException {
        return assignDifficulty(TimelineContextAssignDifficultyOptions.builder().beatmap(beatmap).timeline(timeline).mapset(mapset).build());
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap to assign as a difficulty.
     * @param timeline The timeline to update.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to select the newly assigned difficulty (default `true`).
     *
     * @return The timeline with the difficulty assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignDifficulty(Beatmap beatmap, TimelineContextInput timeline, String mapset, Boolean select) throws ApiException {
        return assignDifficulty(TimelineContextAssignDifficultyOptions.builder().beatmap(beatmap).timeline(timeline).mapset(mapset).select(select).build());
    }

    /**
     * Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignDifficulty` with its payload fields.
     *
     * @return The timeline with the difficulty assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignDifficulty(TimelineContextAssignDifficultyOptions options) throws ApiException {
        return api.assignDifficulty(new TimelineContextAssignDifficultyRequest()
            .beatmap(options.beatmap)
            .mapset(options.mapset)
            .select(options.select)
            .timeline(options.timeline));
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param timeline The timeline to update.
     *
     * @return The timeline with the mapset assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignMapset(MapsetInput mapset, TimelineContextInput timeline) throws ApiException {
        return assignMapset(TimelineContextAssignMapsetOptions.builder().mapset(mapset).timeline(timeline).build());
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param mapset The mapset to assign (replaces a same-named mapset).
     * @param timeline The timeline to update.
     * @param select Whether to select the newly assigned mapset (default `true`).
     *
     * @return The timeline with the mapset assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignMapset(MapsetInput mapset, TimelineContextInput timeline, Boolean select) throws ApiException {
        return assignMapset(TimelineContextAssignMapsetOptions.builder().mapset(mapset).timeline(timeline).select(select).build());
    }

    /**
     * Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
     *
     * @param options Wire request for `TimelineContext.assignMapset` with its payload fields.
     *
     * @return The timeline with the mapset assigned
     */
    public moe.tochi.osbtk.model.TimelineContextInput assignMapset(TimelineContextAssignMapsetOptions options) throws ApiException {
        return api.assignMapset(new TimelineContextAssignMapsetRequest()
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
    public moe.tochi.osbtk.model.TimelineContextInfo contextInfo(TimelineContextInput timeline) throws ApiException {
        return contextInfo(TimelineContextTimeOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param timeline The timeline to inspect.
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @return The timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo contextInfo(TimelineContextInput timeline, Double time) throws ApiException {
        return contextInfo(TimelineContextTimeOptions.builder().timeline(timeline).time(time).build());
    }

    /**
     * Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
     *
     * @param options A timeline context info query at a time.
     *
     * @return The timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo contextInfo(TimelineContextTimeOptions options) throws ApiException {
        return api.contextInfo(new TimelineContextTimeRequest()
            .time(options.time)
            .timeline(options.timeline));
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create() throws ApiException {
        return create(TimelineContextCreateOptions.builder().build());
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create(Double endTime) throws ApiException {
        return create(TimelineContextCreateOptions.builder().endTime(endTime).build());
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create(Double endTime, Long index) throws ApiException {
        return create(TimelineContextCreateOptions.builder().endTime(endTime).index(index).build());
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     * @param name An optional label for the timeline.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create(Double endTime, Long index, String name) throws ApiException {
        return create(TimelineContextCreateOptions.builder().endTime(endTime).index(index).name(name).build());
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param endTime The timeline's end time in milliseconds.
     * @param index The timeline's selection index.
     * @param name An optional label for the timeline.
     * @param startTime The timeline's start time in milliseconds.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create(Double endTime, Long index, String name, Double startTime) throws ApiException {
        return create(TimelineContextCreateOptions.builder().endTime(endTime).index(index).name(name).startTime(startTime).build());
    }

    /**
     * Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
     *
     * @param options Wire request for `TimelineContext.create` with its payload fields.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContextInput create(TimelineContextCreateOptions options) throws ApiException {
        return api.create(new TimelineContextCreateRequest()
            .endTime(options.endTime)
            .index(options.index)
            .name(options.name)
            .startTime(options.startTime));
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param timeline The timeline to update.
     *
     * @return The timeline with the difficulty selected
     */
    public moe.tochi.osbtk.model.TimelineContextInput selectDifficulty(String difficulty, TimelineContextInput timeline) throws ApiException {
        return selectDifficulty(TimelineContextSelectDifficultyOptions.builder().difficulty(difficulty).timeline(timeline).build());
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param timeline The timeline to update.
     * @param mapset The mapset name (defaults to the active mapset).
     *
     * @return The timeline with the difficulty selected
     */
    public moe.tochi.osbtk.model.TimelineContextInput selectDifficulty(String difficulty, TimelineContextInput timeline, String mapset) throws ApiException {
        return selectDifficulty(TimelineContextSelectDifficultyOptions.builder().difficulty(difficulty).timeline(timeline).mapset(mapset).build());
    }

    /**
     * Switch a timeline's active .osu difficulty by name.
     *
     * @param options Wire request for `TimelineContext.selectDifficulty` with its payload fields.
     *
     * @return The timeline with the difficulty selected
     */
    public moe.tochi.osbtk.model.TimelineContextInput selectDifficulty(TimelineContextSelectDifficultyOptions options) throws ApiException {
        return api.selectDifficulty(new TimelineContextSelectDifficultyRequest()
            .difficulty(options.difficulty)
            .mapset(options.mapset)
            .timeline(options.timeline));
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param name The mapset name to activate.
     * @param timeline The timeline to update.
     *
     * @return The timeline with the mapset selected
     */
    public moe.tochi.osbtk.model.TimelineContextInput selectMapset(String name, TimelineContextInput timeline) throws ApiException {
        return selectMapset(TimelineContextSelectMapsetOptions.builder().name(name).timeline(timeline).build());
    }

    /**
     * Switch a timeline's active mapset by name.
     *
     * @param options Wire request for `TimelineContext.selectMapset` with its payload fields.
     *
     * @return The timeline with the mapset selected
     */
    public moe.tochi.osbtk.model.TimelineContextInput selectMapset(TimelineContextSelectMapsetOptions options) throws ApiException {
        return api.selectMapset(new TimelineContextSelectMapsetRequest()
            .name(options.name)
            .timeline(options.timeline));
    }
}
