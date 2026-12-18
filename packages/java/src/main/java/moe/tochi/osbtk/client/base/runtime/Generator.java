package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BeatmapBreak;
import moe.tochi.osbtk.model.BeatmapCreateRequest;
import moe.tochi.osbtk.model.BeatmapNameRequest;
import moe.tochi.osbtk.model.BeatmapsResult;
import moe.tochi.osbtk.model.BitmapInfo;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointCreateRequest;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.FftFrequencyRequest;
import moe.tochi.osbtk.model.FftResult;
import moe.tochi.osbtk.model.FilesystemContext;
import moe.tochi.osbtk.model.GeneratorAssignDifficultyRequest;
import moe.tochi.osbtk.model.GeneratorAssignMapsetRequest;
import moe.tochi.osbtk.model.GeneratorCamera2dCreateRequest;
import moe.tochi.osbtk.model.GeneratorCamera3dCreateRequest;
import moe.tochi.osbtk.model.GeneratorContextInfo;
import moe.tochi.osbtk.model.GeneratorContextRequest;
import moe.tochi.osbtk.model.GeneratorObjectRequest;
import moe.tochi.osbtk.model.GeneratorSelectDifficultyRequest;
import moe.tochi.osbtk.model.GeneratorSelectMapsetRequest;
import moe.tochi.osbtk.model.GeneratorTimelineCreateRequest;
import moe.tochi.osbtk.model.GeneratorTimelineInfoRequest;
import moe.tochi.osbtk.model.GeneratorTimelineSelectRequest;
import moe.tochi.osbtk.model.GetFftRequest;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Keyframe4;
import moe.tochi.osbtk.model.LayerHandle;
import moe.tochi.osbtk.model.LayerHandleRequest;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.OptionalWorldResult;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.RandomIntRequest;
import moe.tochi.osbtk.model.RandomRequest;
import moe.tochi.osbtk.model.RandomSeedRequest;
import moe.tochi.osbtk.model.SampleSet;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneCreateRequest;
import moe.tochi.osbtk.model.SceneGenerateRequest;
import moe.tochi.osbtk.model.SceneListResult;
import moe.tochi.osbtk.model.SeedResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.TimeRequest;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickSpanRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.model.TransformTimeline3d;
import moe.tochi.osbtk.model.WorldCreateRequest;
import moe.tochi.osbtk.model.WorldSpace;
import moe.tochi.osbtk.client.BeatmapCreateOptions;
import moe.tochi.osbtk.client.BeatmapNameOptions;
import moe.tochi.osbtk.client.ControlPointCreateOptions;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.GeneratorAssignDifficultyOptions;
import moe.tochi.osbtk.client.GeneratorAssignMapsetOptions;
import moe.tochi.osbtk.client.GeneratorCamera2dCreateOptions;
import moe.tochi.osbtk.client.GeneratorCamera3dCreateOptions;
import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.GeneratorSelectDifficultyOptions;
import moe.tochi.osbtk.client.GeneratorSelectMapsetOptions;
import moe.tochi.osbtk.client.GeneratorTimelineCreateOptions;
import moe.tochi.osbtk.client.GeneratorTimelineInfoOptions;
import moe.tochi.osbtk.client.GeneratorTimelineSelectOptions;
import moe.tochi.osbtk.client.GetFftOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.RandomOptions;
import moe.tochi.osbtk.client.RandomSeedOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.SceneGenerateOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import moe.tochi.osbtk.client.TimeOptions;
import moe.tochi.osbtk.client.TimingTickSpanOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Generator` base client.
 */
public abstract class Generator implements AutoCloseable {
    private final GeneratorAPI api;

    /**
     * Creates a Generator base client.
     *
     * @param configuration the client configuration
     * @param api the Generator API
     */
    protected Generator(ApiClient configuration, GeneratorAPI api) {
        this.clientConfiguration = configuration;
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
     * Creates the public layer client for a layer handle.
     *
     * @param handle the layer handle
     * @return the public layer client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Layer createLayerClient(int handle);

    /**
     * Creates the public group client for a layer handle.
     *
     * @param handle the group handle
     * @return the public group client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Group createGroupClient(int handle);

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sprite createSpriteClient(int layer, int sprite);

    /**
     * Creates the public audio client sharing this generator runtime.
     *
     * @return the public audio client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Audio createAudioClient();

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @return The active timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo activeContext() throws ApiException {
        return activeContext(GeneratorTimelineInfoOptions.builder().build());
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @return The active timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo activeContext(Double time) throws ApiException {
        return activeContext(GeneratorTimelineInfoOptions.builder().time(time).build());
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The active timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo activeContext(Double time, GeneratorTimelineInfoOptions.Builder options) throws ApiException {
        return activeContext(options.time(time).build());
    }

    /**
     * Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @return The active timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo activeContext(GeneratorTimelineInfoOptions options) throws ApiException {
        return api.activeContext(new GeneratorTimelineInfoRequest()
            .time(options.time)
            .timeline(options.timeline));
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @return The active timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline() throws ApiException {
        return activeTimeline(GeneratorTimelineInfoOptions.builder().build());
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     *
     * @return The active timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(Double time) throws ApiException {
        return activeTimeline(GeneratorTimelineInfoOptions.builder().time(time).build());
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param time The time in milliseconds used for the BPM sample (default `0`).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The active timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(Double time, GeneratorTimelineInfoOptions.Builder options) throws ApiException {
        return activeTimeline(options.time(time).build());
    }

    /**
     * Select the active timeline at a time: the active-command timeline with the largest index.
     *
     * @param options A generator runtime timeline context info query.
     *
     * @return The active timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(GeneratorTimelineInfoOptions options) throws ApiException {
        return api.activeTimeline(new GeneratorTimelineInfoRequest()
            .time(options.time)
            .timeline(options.timeline));
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param path The input file path.
     */
    public void addDependency(String path) throws ApiException {
        addDependency(PathOptions.builder().path(path).build());
    }

    /**
     * Register a project-relative path as a generator dependency for host watching.
     *
     * @param options A request carrying a single file path.
     */
    public void addDependency(PathOptions options) throws ApiException {
        api.addDependency(new PathRequest()
            .path(options.path));
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(Beatmap beatmap) throws ApiException {
        return assignDifficulty(GeneratorAssignDifficultyOptions.builder().beatmap(beatmap).build());
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(Beatmap beatmap, GeneratorAssignDifficultyOptions.Builder options) throws ApiException {
        return assignDifficulty(options.beatmap(beatmap).build());
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param options A generator runtime difficulty assignment request.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(GeneratorAssignDifficultyOptions options) throws ApiException {
        return api.assignDifficulty(new GeneratorAssignDifficultyRequest()
            .beatmap(options.beatmap)
            .mapset(options.mapset)
            .select(options.select)
            .timeline(options.timeline));
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignMapset(Mapset mapset) throws ApiException {
        return assignMapset(GeneratorAssignMapsetOptions.builder().mapset(mapset).build());
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignMapset(Mapset mapset, GeneratorAssignMapsetOptions.Builder options) throws ApiException {
        return assignMapset(options.mapset(mapset).build());
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param options A generator runtime mapset assignment request.
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignMapset(GeneratorAssignMapsetOptions options) throws ApiException {
        return api.assignMapset(new GeneratorAssignMapsetRequest()
            .mapset(options.mapset)
            .select(options.select)
            .timeline(options.timeline));
    }

    /**
     * Return the duration of the runtime's loaded audio in milliseconds.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double audioDuration() throws ApiException {
        return api.audioDuration().getAudioDuration();
    }

    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @return The active beatmap beat duration at the queried time
     */
    public double beatDurationAt(Double time) throws ApiException {
        return beatDurationAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @return The active beatmap beat duration at the queried time
     */
    public double beatDurationAt(TimeOptions options) throws ApiException {
        return api.beatDurationAt(new TimeRequest()
            .time(options.time)).getValue();
    }

    /**
     * Return the currently selected beatmap, or null when none is loaded.
     *
     * @return The loaded beatmap, or null
     */
    public moe.tochi.osbtk.model.Beatmap beatmap() throws ApiException {
        return api.beatmap();
    }

    /**
     * Return the number of beatmaps loaded into the generator context.
     *
     * @return The number of loaded beatmaps
     */
    public double beatmapCount() throws ApiException {
        return api.beatmapCount().getValue();
    }

    /**
     * Return every beatmap loaded into the generator context.
     *
     * @return The loaded beatmaps
     */
    public moe.tochi.osbtk.model.BeatmapsResult beatmaps() throws ApiException {
        return api.beatmaps();
    }

    /**
     * Snapshot the current storyboard so later changes can be rolled back.
     */
    public void beginTransaction() throws ApiException {
        api.beginTransaction();
    }

    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param time The time in milliseconds.
     *
     * @return The active beatmap BPM at the queried time
     */
    public double bpmAt(Double time) throws ApiException {
        return bpmAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
     *
     * @param options A time query.
     *
     * @return The active beatmap BPM at the queried time
     */
    public double bpmAt(TimeOptions options) throws ApiException {
        return api.bpmAt(new TimeRequest()
            .time(options.time)).getValue();
    }

    /**
     * Accept the most recent transaction snapshot and keep its changes.
     *
     * @return Whether a transaction was committed
     */
    public boolean commitTransaction() throws ApiException {
        return api.commitTransaction().getValue();
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext() throws ApiException {
        return configureContext(GeneratorContextOptions.builder().build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, GeneratorContextOptions.Builder options) throws ApiException {
        return configureContext(options.baseName(baseName).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param options Configure generator context paths and metadata.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(GeneratorContextOptions options) throws ApiException {
        return api.configureContext(new GeneratorContextRequest()
            .baseName(options.baseName)
            .filesystem(options.filesystem)
            .height(options.height)
            .mapsetPath(options.mapsetPath)
            .multithreaded(options.multithreaded)
            .name(options.name)
            .projectPath(options.projectPath)
            .randomSeed(options.randomSeed)
            .storyboardFolder(options.storyboardFolder)
            .width(options.width));
    }

    /**
     * Return the generator context metadata, log and tracked dependencies.
     *
     * @return The generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo contextInfo() throws ApiException {
        return api.contextInfo();
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(Double time) throws ApiException {
        return controlPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the control point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @return The active control point, or null
     */
    public moe.tochi.osbtk.model.ControlPoint controlPointAt(TimeOptions options) throws ApiException {
        return api.controlPointAt(new TimeRequest()
            .time(options.time));
    }

    /**
     * Return all control points from the loaded beatmap.
     *
     * @return The active beatmap's control points
     */
    public moe.tochi.osbtk.model.ControlPointsResult controlPoints() throws ApiException {
        return api.controlPoints();
    }

    /**
     * Create an audio client bound to this generator's runtime.
     *
     * @return The audio client is ready
     */
    public moe.tochi.osbtk.client.runtime.Audio createAudio() throws ApiException {
        api.createAudio();
        return createAudioClient();
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap() throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, BeatmapCreateOptions.Builder options) throws ApiException {
        return createBeatmap(options.approachRate(approachRate).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param options A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(BeatmapCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Beatmap) createValueClient("Beatmap", api.createBeatmap(new BeatmapCreateRequest()
            .approachRate(options.approachRate)
            .artist(options.artist)
            .audioFilename(options.audioFilename)
            .backgroundPath(options.backgroundPath)
            .bookmarks(options.bookmarks)
            .breaks(options.breaks)
            .circleSize(options.circleSize)
            .comboColors(options.comboColors)
            .creator(options.creator)
            .formatVersion(options.formatVersion)
            .hitObjects(options.hitObjects)
            .hpDrainRate(options.hpDrainRate)
            .id(options.id)
            .mode(options.mode)
            .overallDifficulty(options.overallDifficulty)
            .sliderMultiplier(options.sliderMultiplier)
            .sliderTickRate(options.sliderTickRate)
            .stackLeniency(options.stackLeniency)
            .timingPoints(options.timingPoints)
            .title(options.title)
            .version(options.version)));
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d() throws ApiException {
        return createCamera2d(GeneratorCamera2dCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index) throws ApiException {
        return createCamera2d(GeneratorCamera2dCreateOptions.builder().index(index).build());
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index, GeneratorCamera2dCreateOptions.Builder options) throws ApiException {
        return createCamera2d(options.index(index).build());
    }

    /**
     * Create an empty 2D camera value for use in a world.
     *
     * @param options Create a 2D camera value for a generator runtime.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(GeneratorCamera2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.createCamera2d(new GeneratorCamera2dCreateRequest()
            .index(options.index)
            .name(options.name)));
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d() throws ApiException {
        return createCamera3d(GeneratorCamera3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index) throws ApiException {
        return createCamera3d(GeneratorCamera3dCreateOptions.builder().index(index).build());
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, GeneratorCamera3dCreateOptions.Builder options) throws ApiException {
        return createCamera3d(options.index(index).build());
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param options Create a 3D camera value for a generator runtime.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(GeneratorCamera3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.createCamera3d(new GeneratorCamera3dCreateRequest()
            .index(options.index)
            .kind(options.kind)
            .name(options.name)));
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint() throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, ControlPointCreateOptions.Builder options) throws ApiException {
        return createControlPoint(options.beatDuration(beatDuration).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param options A `ControlPoint` create request.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(ControlPointCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.createControlPoint(new ControlPointCreateRequest()
            .beatDuration(options.beatDuration)
            .beatPerMeasure(options.beatPerMeasure)
            .customSampleSet(options.customSampleSet)
            .effectFlags(options.effectFlags)
            .isKiai(options.isKiai)
            .omitFirstBarLine(options.omitFirstBarLine)
            .sampleSet(options.sampleSet)
            .speedMultiplier(options.speedMultiplier)
            .time(options.time)
            .timingChange(options.timingChange)
            .volume(options.volume)));
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(String name) throws ApiException {
        return createGroup(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(String name, OsbLayer osbLayer) throws ApiException {
        return createGroup(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(int index) throws ApiException {
        return createGroup(LayerHandleOptions.builder().index(index).build());
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(int index, OsbLayer osbLayer) throws ApiException {
        return createGroup(LayerHandleOptions.builder().index(index).osbLayer(osbLayer).build());
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param layer An existing Layer client.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(moe.tochi.osbtk.client.runtime.Layer layer) throws ApiException {
        return createGroupClient(api.createGroup(new LayerHandleRequest().layerHandle(layer.handle())).getLayer());
    }

    /**
     * Create an anonymous nested child group beneath a layer selected like getLayer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return The created group handle
     */
    public moe.tochi.osbtk.client.runtime.Group createGroup(LayerHandleOptions options) throws ApiException {
        LayerHandle resolved = api.getLayer(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer));
        return createGroupClient(api.createGroup(new LayerHandleRequest().layerHandle(resolved.getLayer())).getLayer());
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @return A new 2D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode2d() throws ApiException {
        return createNode2d(Node2dCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return A new 2D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode2d(OsbLayer layer) throws ApiException {
        return createNode2d(Node2dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return A new 2D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode2d(OsbLayer layer, String name) throws ApiException {
        return createNode2d(Node2dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 2D group node with an optional layer and name.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @return A new 2D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d createNode2d(Node2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.createNode2d(new Node2dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @return A new 3D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode3d() throws ApiException {
        return createNode3d(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return A new 3D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode3d(OsbLayer layer) throws ApiException {
        return createNode3d(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return A new 3D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode3d(OsbLayer layer, String name) throws ApiException {
        return createNode3d(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node with an optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return A new 3D group node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d createNode3d(Node3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.createNode3d(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create an empty 2D object value.
     *
     * @return Create an empty 2D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object2d createObject2d() throws ApiException {
        return createObject2d(Node2dCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return Create an empty 2D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object2d createObject2d(OsbLayer layer) throws ApiException {
        return createObject2d(Node2dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 2D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return Create an empty 2D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object2d createObject2d(OsbLayer layer, String name) throws ApiException {
        return createObject2d(Node2dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 2D object value.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @return Create an empty 2D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object2d createObject2d(Node2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.createObject2d(new Node2dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create an empty 3D object value.
     *
     * @return Create an empty 3D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object3d createObject3d() throws ApiException {
        return createObject3d(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return Create an empty 3D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object3d createObject3d(OsbLayer layer) throws ApiException {
        return createObject3d(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D object value.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return Create an empty 3D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object3d createObject3d(OsbLayer layer, String name) throws ApiException {
        return createObject3d(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D object value.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return Create an empty 3D object value.
     */
    public moe.tochi.osbtk.client.runtime.Object3d createObject3d(Node3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.createObject3d(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name)));
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @return A new empty 2D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d createScene2d() throws ApiException {
        return createScene2d(SceneCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @return A new empty 2D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d createScene2d(Long index) throws ApiException {
        return createScene2d(SceneCreateOptions.builder().index(index).build());
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return A new empty 2D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d createScene2d(Long index, SceneCreateOptions.Builder options) throws ApiException {
        return createScene2d(options.index(index).build());
    }

    /**
     * Create an empty 2D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @return A new empty 2D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d createScene2d(SceneCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene2d) createValueClient("Scene2d", api.createScene2d(new SceneCreateRequest()
            .index(options.index)
            .name(options.name)));
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @return A new empty 3D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene3d createScene3d() throws ApiException {
        return createScene3d(SceneCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     *
     * @return A new empty 3D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene3d createScene3d(Long index) throws ApiException {
        return createScene3d(SceneCreateOptions.builder().index(index).build());
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param index An optional scene selection index.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return A new empty 3D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene3d createScene3d(Long index, SceneCreateOptions.Builder options) throws ApiException {
        return createScene3d(options.index(index).build());
    }

    /**
     * Create an empty 3D scene value for building a baked storyboard.
     *
     * @param options A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
     *
     * @return A new empty 3D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene3d createScene3d(SceneCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene3d) createValueClient("Scene3d", api.createScene3d(new SceneCreateRequest()
            .index(options.index)
            .name(options.name)));
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContext createTimeline() throws ApiException {
        return createTimeline(GeneratorTimelineCreateOptions.builder().build());
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContext createTimeline(Long index) throws ApiException {
        return createTimeline(GeneratorTimelineCreateOptions.builder().index(index).build());
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param index The timeline's selection index.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContext createTimeline(Long index, GeneratorTimelineCreateOptions.Builder options) throws ApiException {
        return createTimeline(options.index(index).build());
    }

    /**
     * Create a timeline context and append it to the runtime's world when one exists.
     *
     * @param options Wire request for `Generator.createTimeline` with its payload fields.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContext createTimeline(GeneratorTimelineCreateOptions options) throws ApiException {
        return api.createTimeline(new GeneratorTimelineCreateRequest()
            .index(options.index)
            .name(options.name));
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld() throws ApiException {
        return createWorld(WorldCreateOptions.builder().build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, WorldCreateOptions.Builder options) throws ApiException {
        return createWorld(options.children(children).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(WorldCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.createWorld(new WorldCreateRequest()
            .children(options.children)
            .color(options.color)
            .name(options.name)
            .opacity(options.opacity)
            .orientation(options.orientation)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .space(options.space)
            .timeline(options.timeline)
            .zDepth(options.zDepth)));
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    public moe.tochi.osbtk.client.runtime.World2d createWorld2d() throws ApiException {
        return createWorld2d(WorldCreateOptions.builder().build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    public moe.tochi.osbtk.client.runtime.World2d createWorld2d(List<Node3d> children) throws ApiException {
        return createWorld2d(WorldCreateOptions.builder().children(children).build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    public moe.tochi.osbtk.client.runtime.World2d createWorld2d(List<Node3d> children, WorldCreateOptions.Builder options) throws ApiException {
        return createWorld2d(options.children(children).build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
     */
    public moe.tochi.osbtk.client.runtime.World2d createWorld2d(WorldCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World2d) createValueClient("World2d", api.createWorld2d(new WorldCreateRequest()
            .children(options.children)
            .color(options.color)
            .name(options.name)
            .opacity(options.opacity)
            .orientation(options.orientation)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .space(options.space)
            .timeline(options.timeline)
            .zDepth(options.zDepth)));
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    public moe.tochi.osbtk.client.runtime.World3d createWorld3d() throws ApiException {
        return createWorld3d(WorldCreateOptions.builder().build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    public moe.tochi.osbtk.client.runtime.World3d createWorld3d(List<Node3d> children) throws ApiException {
        return createWorld3d(WorldCreateOptions.builder().children(children).build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    public moe.tochi.osbtk.client.runtime.World3d createWorld3d(List<Node3d> children, WorldCreateOptions.Builder options) throws ApiException {
        return createWorld3d(options.children(children).build());
    }

    /**
     * Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
     */
    public moe.tochi.osbtk.client.runtime.World3d createWorld3d(WorldCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World3d) createValueClient("World3d", api.createWorld3d(new WorldCreateRequest()
            .children(options.children)
            .color(options.color)
            .name(options.name)
            .opacity(options.opacity)
            .orientation(options.orientation)
            .pivot(options.pivot)
            .position(options.position)
            .rotation(options.rotation)
            .rotationX(options.rotationX)
            .rotationY(options.rotationY)
            .rotationZ(options.rotationZ)
            .scale(options.scale)
            .space(options.space)
            .timeline(options.timeline)
            .zDepth(options.zDepth)));
    }

    /**
     * Build and return the storyboard model authored through the generator runtime.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate() throws ApiException {
        return api.generate();
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model.
     *
     * @param scene The 2D or 3D scene.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(Scene scene) throws ApiException {
        return generateScene(SceneGenerateOptions.builder().scene(scene).build());
    }

    /**
     * Bake a 2D or 3D scene into a storyboard model.
     *
     * @param options A `Generator.generateScene` request: the scene to bake.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generateScene(SceneGenerateOptions options) throws ApiException {
        return api.generateScene(new SceneGenerateRequest()
            .scene(options.scene));
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.client.runtime.Beatmap getBeatmap(String name) throws ApiException {
        return getBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * Return a loaded beatmap by difficulty name, or null when it is missing.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @return The named beatmap, or null
     */
    public moe.tochi.osbtk.client.runtime.Beatmap getBeatmap(BeatmapNameOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Beatmap) createValueClient("Beatmap", api.getBeatmap(new BeatmapNameRequest()
            .name(options.name)));
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param path The input file path.
     *
     * @return The image dimensions at an arbitrary path
     */
    public moe.tochi.osbtk.model.BitmapInfo getBitmap(String path) throws ApiException {
        return getBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions and metadata from an arbitrary file path.
     *
     * @param options A request carrying a single file path.
     *
     * @return The image dimensions at an arbitrary path
     */
    public moe.tochi.osbtk.model.BitmapInfo getBitmap(PathOptions options) throws ApiException {
        return api.getBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * Find a generator or world camera by index or name.
     *
     * @param index The Camera index to look up.
     *
     * @return The matching camera value
     */
    public Object getCamera(int index) throws ApiException {
        return cameraValueClient(api.getCamera(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a generator or world camera by index or name.
     *
     * @param name The Camera name to look up.
     *
     * @return The matching camera value
     */
    public Object getCamera(String name) throws ApiException {
        return cameraValueClient(api.getCamera(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param index The Camera2d index to look up.
     *
     * @return The matching 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.getCamera2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a 2D generator or world camera by index or name.
     *
     * @param name The Camera2d name to look up.
     *
     * @return The matching 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d getCamera2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera2d) createValueClient("Camera2d", api.getCamera2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param index The Camera3d index to look up.
     *
     * @return The matching 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.getCamera3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a 3D generator or world camera by index or name.
     *
     * @param name The Camera3d name to look up.
     *
     * @return The matching 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d getCamera3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Camera3d) createValueClient("Camera3d", api.getCamera3d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @return Find a control point in the generator's active beatmap by index or name.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint getControlPoint() throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.getControlPoint(new GeneratorObjectRequest()));
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param index The ControlPoint index to look up.
     *
     * @return Find a control point in the generator's active beatmap by index or name.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint getControlPoint(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.getControlPoint(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a control point in the generator's active beatmap by index or name.
     *
     * @param name The ControlPoint name to look up.
     *
     * @return Find a control point in the generator's active beatmap by index or name.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint getControlPoint(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.getControlPoint(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, GetFftOptions.Builder options) throws ApiException {
        return getFft(options.time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param options An FFT request against the runtime's loaded audio.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(GetFftOptions options) throws ApiException {
        return api.getFft(new GetFftRequest()
            .cutoff(options.cutoff)
            .easing(options.easing)
            .floatingPointValues(options.floatingPointValues)
            .frequencyCutoff(options.frequencyCutoff)
            .lengthMultiplier(options.lengthMultiplier)
            .magnitudes(options.magnitudes)
            .path(options.path)
            .splitChannels(options.splitChannels)
            .stretch(options.stretch)
            .time(options.time));
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency() throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().build());
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).build());
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param customFrequency A positive custom frequency override in hertz.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency, FftFrequencyOptions.Builder options) throws ApiException {
        return getFftFrequency(options.customFrequency(customFrequency).build());
    }

    /**
     * Return the dominant or custom FFT frequency for the loaded audio.
     *
     * @param options Query the FFT frequency for an audio path or custom override.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(FftFrequencyOptions options) throws ApiException {
        return api.getFftFrequency(new FftFrequencyRequest()
            .customFrequency(options.customFrequency)
            .path(options.path)).getValue();
    }

    /**
     * Find a storyboard group by index or name.
     *
     * @param index The Group index to look up.
     *
     * @return The matching group handle
     */
    public moe.tochi.osbtk.client.runtime.Group getGroup(int index) throws ApiException {
        LayerHandle handle = api.getGroup(new GeneratorObjectRequest().index(index));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Find a storyboard group by index or name.
     *
     * @param name The Group name to look up.
     *
     * @return The matching group handle
     */
    public moe.tochi.osbtk.client.runtime.Group getGroup(String name) throws ApiException {
        LayerHandle handle = api.getGroup(new GeneratorObjectRequest().name(name));
        return createGroupClient(handle.getLayer());
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     *
     * @return The resolved layer handle
     */
    public moe.tochi.osbtk.client.runtime.Layer getLayer(String name) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param name The layer name.
     * @param osbLayer The osu! layer assignment applied on first creation, or the osu! layer filter for an index lookup.
     *
     * @return The resolved layer handle
     */
    public moe.tochi.osbtk.client.runtime.Layer getLayer(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     *
     * @return The resolved layer handle
     */
    public moe.tochi.osbtk.client.runtime.Layer getLayer(int index) throws ApiException {
        return getLayer(LayerHandleOptions.builder().index(index).build());
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param index The layer index to look up.
     * @param osbLayer Optional osu! layer filter that constrains the index search.
     *
     * @return The resolved layer handle
     */
    public moe.tochi.osbtk.client.runtime.Layer getLayer(int index, OsbLayer osbLayer) throws ApiException {
        return getLayer(LayerHandleOptions.builder().index(index).osbLayer(osbLayer).build());
    }

    /**
     * Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return The resolved layer handle
     */
    public moe.tochi.osbtk.client.runtime.Layer getLayer(LayerHandleOptions options) throws ApiException {
        return createLayerClient(api.getLayer(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)).getLayer());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d() throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name) throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer2d(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(String name, OsbLayer osbLayer, LayerHandleOptions.Builder options) throws ApiException {
        return getLayer2d(options.name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer2d getLayer2d(LayerHandleOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Layer2d) createValueClient("Layer2d", api.getLayer2d(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d() throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name) throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().name(name).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name, OsbLayer osbLayer) throws ApiException {
        return getLayer3d(LayerHandleOptions.builder().name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param name The layer name. When supplied without an index, the layer is created on first use.
     * @param osbLayer The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(String name, OsbLayer osbLayer, LayerHandleOptions.Builder options) throws ApiException {
        return getLayer3d(options.name(name).osbLayer(osbLayer).build());
    }

    /**
     * Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     *
     * @param options Resolve or create a layer by name or index.
     *
     * @return Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
     */
    public moe.tochi.osbtk.client.runtime.Layer3d getLayer3d(LayerHandleOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Layer3d) createValueClient("Layer3d", api.getLayer3d(new LayerHandleRequest()
            .index(options.index)
            .layerHandle(null)
            .name(options.name)
            .osbLayer(options.osbLayer)));
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @return The mapset image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getMapsetBitmap(String path) throws ApiException {
        return getMapsetBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions from a path relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @return The mapset image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getMapsetBitmap(PathOptions options) throws ApiException {
        return api.getMapsetBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * Find a generator or scene node by index or name.
     *
     * @param index The Node index to look up.
     *
     * @return The matching node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.getNode(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a generator or scene node by index or name.
     *
     * @param name The Node name to look up.
     *
     * @return The matching node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.getNode(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param index The Node2d index to look up.
     *
     * @return The matching 2D node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.getNode2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a generator or 2D scene node by index or name.
     *
     * @param name The Node2d name to look up.
     *
     * @return The matching 2D node value
     */
    public moe.tochi.osbtk.client.runtime.Node2d getNode2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node2d) createValueClient("Node2d", api.getNode2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param index The Node3d index to look up.
     *
     * @return The matching 3D node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.getNode3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a generator or 3D scene node by index or name.
     *
     * @param name The Node3d name to look up.
     *
     * @return The matching 3D node value
     */
    public moe.tochi.osbtk.client.runtime.Node3d getNode3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Node3d) createValueClient("Node3d", api.getNode3d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param index The Object2d index to look up.
     *
     * @return Find a object object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Object2d getObject2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.getObject2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a object object in the generator's 2d scene by index or name.
     *
     * @param name The Object2d name to look up.
     *
     * @return Find a object object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Object2d getObject2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object2d) createValueClient("Object2d", api.getObject2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param index The Object3d index to look up.
     *
     * @return Find a object object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Object3d getObject3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.getObject3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a object object in the generator's 3d scene by index or name.
     *
     * @param name The Object3d name to look up.
     *
     * @return Find a object object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Object3d getObject3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Object3d) createValueClient("Object3d", api.getObject3d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param path The input file path.
     *
     * @return The project image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getProjectBitmap(String path) throws ApiException {
        return getProjectBitmap(PathOptions.builder().path(path).build());
    }

    /**
     * Read image dimensions from a path relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @return The project image dimensions
     */
    public moe.tochi.osbtk.model.BitmapInfo getProjectBitmap(PathOptions options) throws ApiException {
        return api.getProjectBitmap(new PathRequest()
            .path(options.path));
    }

    /**
     * Find a generator scene by index or name.
     *
     * @param index The Scene index to look up.
     *
     * @return The matching scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d getScene(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene2d) createValueClient("Scene2d", api.getScene(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a generator scene by index or name.
     *
     * @param name The Scene name to look up.
     *
     * @return The matching scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d getScene(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Scene2d) createValueClient("Scene2d", api.getScene(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * @return The matching world value
     */
    public moe.tochi.osbtk.client.runtime.World getWorld() throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.getWorld(new GeneratorObjectRequest()));
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * @param index The World index to look up.
     *
     * @return The matching world value
     */
    public moe.tochi.osbtk.client.runtime.World getWorld(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.getWorld(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find the generator runtime's world by index or name.
     *
     * @param name The World name to look up.
     *
     * @return The matching world value
     */
    public moe.tochi.osbtk.client.runtime.World getWorld(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.getWorld(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Return the hit objects from the loaded beatmap.
     *
     * @return The active beatmap's hit objects
     */
    public moe.tochi.osbtk.model.HitObjectsResult hitObjects() throws ApiException {
        return api.hitObjects();
    }

    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param path The input file path.
     *
     * @return The sprite count after import
     */
    public int importOsb(String path) throws ApiException {
        return importOsb(PathOptions.builder().path(path).build());
    }

    /**
     * Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a single file path.
     *
     * @return The sprite count after import
     */
    public int importOsb(PathOptions options) throws ApiException {
        return api.importOsb(new PathRequest()
            .path(options.path)).getSpriteCount();
    }

    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param path The input file path.
     *
     * @return Whether the path is a registered dependency
     */
    public boolean isWatched(String path) throws ApiException {
        return isWatched(PathOptions.builder().path(path).build());
    }

    /**
     * Return whether a path is registered as a generator dependency.
     *
     * @param options A request carrying a single file path.
     *
     * @return Whether the path is a registered dependency
     */
    public boolean isWatched(PathOptions options) throws ApiException {
        return api.isWatched(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param path The input file path.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double loadAudio(String path) throws ApiException {
        return loadAudio(PathOptions.builder().path(path).build());
    }

    /**
     * Load a WAV audio file into the generator context and return its duration.
     *
     * @param options A request carrying a single file path.
     *
     * @return The loaded audio duration in milliseconds
     */
    public double loadAudio(PathOptions options) throws ApiException {
        return api.loadAudio(new PathRequest()
            .path(options.path)).getAudioDuration();
    }

    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param text The text payload.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(String text) throws ApiException {
        return loadBeatmap(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Parse .osu text and make it the active beatmap.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmap(TextRequestOptions options) throws ApiException {
        return api.loadBeatmap(new TextRequest()
            .text(options.text));
    }

    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param path The input file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(String path) throws ApiException {
        return loadBeatmapFile(PathOptions.builder().path(path).build());
    }

    /**
     * Parse a .osu file and make it the active beatmap.
     *
     * @param options A request carrying a single file path.
     *
     * @return A summary of the loaded beatmap
     */
    public moe.tochi.osbtk.model.LoadBeatmapResult loadBeatmapFile(PathOptions options) throws ApiException {
        return api.loadBeatmapFile(new PathRequest()
            .path(options.path));
    }

    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param path The input file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(String path) throws ApiException {
        return loadMapset(PathOptions.builder().path(path).build());
    }

    /**
     * Load every .osu file from a mapset directory into the context.
     *
     * @param options A request carrying a single file path.
     *
     * @return The beatmaps loaded from the mapset directory
     */
    public moe.tochi.osbtk.model.BeatmapsResult loadMapset(PathOptions options) throws ApiException {
        return api.loadMapset(new PathRequest()
            .path(options.path));
    }

    /**
     * Append a line to the generator log.
     *
     * @param text The text payload.
     */
    public void log(String text) throws ApiException {
        log(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Append a line to the generator log.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void log(TextRequestOptions options) throws ApiException {
        api.log(new TextRequest()
            .text(options.text));
    }

    /**
     * Return the accumulated generator log text.
     *
     * @return The generator log text
     */
    public String logText() throws ApiException {
        return api.logText().getValue();
    }

    /**
     * Return a deterministic random number in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @return A deterministic random value
     */
    public double random(Double min, Double max) throws ApiException {
        return random(RandomOptions.builder().min(min).max(max).build());
    }

    /**
     * Return a deterministic random number in the requested range.
     *
     * @param options A deterministic random request.
     *
     * @return A deterministic random value
     */
    public double random(RandomOptions options) throws ApiException {
        return api.random(new RandomRequest()
            .max(options.max)
            .min(options.min)).getValue();
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param min The inclusive lower bound.
     * @param max The exclusive upper bound.
     *
     * @return A deterministic random integer in min..max
     */
    public moe.tochi.osbtk.model.IntResult randomInt(Long min, Long max) throws ApiException {
        return randomInt(RandomIntOptions.builder().min(min).max(max).build());
    }

    /**
     * Return a deterministic random 64-bit integer in the requested range.
     *
     * @param options An integer random request (`min..max` with an exclusive upper bound).
     *
     * @return A deterministic random integer in min..max
     */
    public moe.tochi.osbtk.model.IntResult randomInt(RandomIntOptions options) throws ApiException {
        return api.randomInt(new RandomIntRequest()
            .max(options.max)
            .min(options.min));
    }

    /**
     * Return the current deterministic RNG seed.
     *
     * @return The current RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult randomSeed() throws ApiException {
        return api.randomSeed();
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * @param path The input file path.
     *
     * @return The mapset file's text contents
     */
    public String readMapsetFile(String path) throws ApiException {
        return readMapsetFile(PathOptions.builder().path(path).build());
    }

    /**
     * Read a text file relative to the mapset root.
     *
     * @param options A request carrying a single file path.
     *
     * @return The mapset file's text contents
     */
    public String readMapsetFile(PathOptions options) throws ApiException {
        return api.readMapsetFile(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Read a text file relative to the project root.
     *
     * @param path The input file path.
     *
     * @return The project file's text contents
     */
    public String readProjectFile(String path) throws ApiException {
        return readProjectFile(PathOptions.builder().path(path).build());
    }

    /**
     * Read a text file relative to the project root.
     *
     * @param options A request carrying a single file path.
     *
     * @return The project file's text contents
     */
    public String readProjectFile(PathOptions options) throws ApiException {
        return api.readProjectFile(new PathRequest()
            .path(options.path)).getValue();
    }

    /**
     * Restore the storyboard to the most recent transaction snapshot.
     *
     * @return Whether a transaction was rolled back
     */
    public boolean rollbackTransaction() throws ApiException {
        return api.rollbackTransaction().getValue();
    }

    /**
     * Return the scenes created in the runtime and their count.
     *
     * @return The runtime's scenes and count
     */
    public moe.tochi.osbtk.model.SceneListResult scenes() throws ApiException {
        return api.scenes();
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param seed The new RNG seed.
     *
     * @return The applied RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult seed(Long seed) throws ApiException {
        return seed(RandomSeedOptions.builder().seed(seed).build());
    }

    /**
     * Set the generator's deterministic RNG seed and return it.
     *
     * @param options Set the deterministic RNG seed.
     *
     * @return The applied RNG seed
     */
    public moe.tochi.osbtk.model.SeedResult seed(RandomSeedOptions options) throws ApiException {
        return api.seed(new RandomSeedRequest()
            .seed(options.seed));
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param name The beatmap difficulty name (`version`).
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(String name) throws ApiException {
        return selectBeatmap(BeatmapNameOptions.builder().name(name).build());
    }

    /**
     * Select a loaded beatmap by difficulty name and report whether it exists.
     *
     * @param options A request naming a beatmap difficulty.
     *
     * @return Whether a beatmap with the name exists and is now active
     */
    public boolean selectBeatmap(BeatmapNameOptions options) throws ApiException {
        return api.selectBeatmap(new BeatmapNameRequest()
            .name(options.name)).getValue();
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     *
     * @return Whether the difficulty was selected
     */
    public boolean selectDifficulty(String difficulty) throws ApiException {
        return selectDifficulty(GeneratorSelectDifficultyOptions.builder().difficulty(difficulty).build());
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether the difficulty was selected
     */
    public boolean selectDifficulty(String difficulty, GeneratorSelectDifficultyOptions.Builder options) throws ApiException {
        return selectDifficulty(options.difficulty(difficulty).build());
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param options A generator runtime difficulty selection request.
     *
     * @return Whether the difficulty was selected
     */
    public boolean selectDifficulty(GeneratorSelectDifficultyOptions options) throws ApiException {
        return api.selectDifficulty(new GeneratorSelectDifficultyRequest()
            .difficulty(options.difficulty)
            .mapset(options.mapset)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     *
     * @return Whether the mapset was selected
     */
    public boolean selectMapset(String name) throws ApiException {
        return selectMapset(GeneratorSelectMapsetOptions.builder().name(name).build());
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param name The mapset name to activate.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether the mapset was selected
     */
    public boolean selectMapset(String name, GeneratorSelectMapsetOptions.Builder options) throws ApiException {
        return selectMapset(options.name(name).build());
    }

    /**
     * Switch the active mapset of a runtime timeline context by name.
     *
     * @param options A generator runtime mapset selection request.
     *
     * @return Whether the mapset was selected
     */
    public boolean selectMapset(GeneratorSelectMapsetOptions options) throws ApiException {
        return api.selectMapset(new GeneratorSelectMapsetRequest()
            .name(options.name)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @return Whether a matching timeline was selected
     */
    public boolean selectTimeline() throws ApiException {
        return selectTimeline(GeneratorTimelineSelectOptions.builder().build());
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     *
     * @return Whether a matching timeline was selected
     */
    public boolean selectTimeline(Integer index) throws ApiException {
        return selectTimeline(GeneratorTimelineSelectOptions.builder().index(index).build());
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param index The timeline index to select (by list position when `name` is absent).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return Whether a matching timeline was selected
     */
    public boolean selectTimeline(Integer index, GeneratorTimelineSelectOptions.Builder options) throws ApiException {
        return selectTimeline(options.index(index).build());
    }

    /**
     * Select the active timeline context by index or name for generator context queries.
     *
     * @param options A generator runtime timeline reference/selection request.
     *
     * @return Whether a matching timeline was selected
     */
    public boolean selectTimeline(GeneratorTimelineSelectOptions options) throws ApiException {
        return api.selectTimeline(new GeneratorTimelineSelectRequest()
            .index(options.index)
            .name(options.name)).getValue();
    }

    /**
     * Replace the generator log text.
     *
     * @param text The text payload.
     */
    public void setLog(String text) throws ApiException {
        setLog(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Replace the generator log text.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     */
    public void setLog(TextRequestOptions options) throws ApiException {
        api.setLog(new TextRequest()
            .text(options.text));
    }

    /**
     * Return the number of sprites in the generated storyboard.
     *
     * @return The storyboard sprite count
     */
    public int spriteCount() throws ApiException {
        return api.spriteCount().getSpriteCount();
    }

    /**
     * Return the current storyboard model built by the generator.
     *
     * @return The built storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard storyboard() throws ApiException {
        return api.storyboard();
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param time The time in milliseconds.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(Double time) throws ApiException {
        return timingPointAt(TimeOptions.builder().time(time).build());
    }

    /**
     * Return the red timing point active in the loaded beatmap at a time.
     *
     * @param options A time query.
     *
     * @return The active red timing point
     */
    public moe.tochi.osbtk.model.ControlPoint timingPointAt(TimeOptions options) throws ApiException {
        return api.timingPointAt(new TimeRequest()
            .time(options.time));
    }

    /**
     * Return the red timing points from the loaded beatmap.
     *
     * @return The active beatmap's red timing points
     */
    public moe.tochi.osbtk.model.TimingPointsResult timingPoints() throws ApiException {
        return api.timingPoints();
    }

    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(Double startTime, Double endTime, Integer snapDivisor) throws ApiException {
        return timingTicks(TimingTickSpanOptions.builder().startTime(startTime).endTime(endTime).snapDivisor(snapDivisor).build());
    }

    /**
     * Generate timing ticks over a span using the loaded beatmap.
     *
     * @param options A runtime `Generator.timingTicks` request against the active beatmap.
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(TimingTickSpanOptions options) throws ApiException {
        return api.timingTicks(new TimingTickSpanRequest()
            .endTime(options.endTime)
            .snapDivisor(options.snapDivisor)
            .startTime(options.startTime));
    }

    /**
     * Return the runtime's single world, or null when no world has been created yet.
     *
     * @return The runtime's world, or null
     */
    public moe.tochi.osbtk.model.OptionalWorldResult world() throws ApiException {
        return api.world();
    }
}
