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
import moe.tochi.osbtk.model.DimensionKind;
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
import moe.tochi.osbtk.model.Line2dCreateRequest;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.Line3dExCreateRequest;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.Mapset;
import moe.tochi.osbtk.model.Mesh2dCreateRequest;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.OptionalWorldResult;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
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
import moe.tochi.osbtk.model.Sprite2dCreateRequest;
import moe.tochi.osbtk.model.Sprite3dCreateRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TextRequest;
import moe.tochi.osbtk.model.TimeRequest;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.TimelineContextInfo;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTickSpanRequest;
import moe.tochi.osbtk.model.TimingTicksResult;
import moe.tochi.osbtk.model.TransformTimeline3d;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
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
import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Line3dExCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.RandomOptions;
import moe.tochi.osbtk.client.RandomSeedOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.SceneGenerateOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import moe.tochi.osbtk.client.TextRequestOptions;
import moe.tochi.osbtk.client.TimeOptions;
import moe.tochi.osbtk.client.TimingTickSpanOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return The active timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo activeContext(Double time, Integer timeline) throws ApiException {
        return activeContext(GeneratorTimelineInfoOptions.builder().time(time).timeline(timeline).build());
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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return The active timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(Double time, Integer timeline) throws ApiException {
        return activeTimeline(GeneratorTimelineInfoOptions.builder().time(time).timeline(timeline).build());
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
     * @param mapset The target mapset name (defaults to the active mapset).
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(Beatmap beatmap, String mapset) throws ApiException {
        return assignDifficulty(GeneratorAssignDifficultyOptions.builder().beatmap(beatmap).mapset(mapset).build());
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to activate the difficulty (default `true`).
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(Beatmap beatmap, String mapset, Boolean select) throws ApiException {
        return assignDifficulty(GeneratorAssignDifficultyOptions.builder().beatmap(beatmap).mapset(mapset).select(select).build());
    }

    /**
     * Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
     *
     * @param beatmap The `.osu` beatmap difficulty to assign.
     * @param mapset The target mapset name (defaults to the active mapset).
     * @param select Whether to activate the difficulty (default `true`).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignDifficulty(Beatmap beatmap, String mapset, Boolean select, Integer timeline) throws ApiException {
        return assignDifficulty(GeneratorAssignDifficultyOptions.builder().beatmap(beatmap).mapset(mapset).select(select).timeline(timeline).build());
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
     * @param select Whether to activate the mapset (default `true`).
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignMapset(Mapset mapset, Boolean select) throws ApiException {
        return assignMapset(GeneratorAssignMapsetOptions.builder().mapset(mapset).select(select).build());
    }

    /**
     * Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
     *
     * @param mapset The mapset to assign.
     * @param select Whether to activate the mapset (default `true`).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return The updated timeline context information
     */
    public moe.tochi.osbtk.model.TimelineContextInfo assignMapset(Mapset mapset, Boolean select, Integer timeline) throws ApiException {
        return assignMapset(GeneratorAssignMapsetOptions.builder().mapset(mapset).select(select).timeline(timeline).build());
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
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).randomSeed(randomSeed).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed, String storyboardFolder) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).randomSeed(randomSeed).storyboardFolder(storyboardFolder).build());
    }

    /**
     * Update the generator context paths, name, storyboard folder and RNG seed.
     *
     * @param baseName The script base identifier.
     * @param filesystem The filesystem context (`native` or `memory`; default `native`).
     * @param height The storyboard height in pixels (default `480`).
     * @param mapsetPath The mapset root directory.
     * @param multithreaded Whether the effect is marked multithreaded.
     * @param name The script name.
     * @param projectPath The project root directory.
     * @param randomSeed Optionally reseed the deterministic RNG.
     * @param storyboardFolder The storyboard folder name.
     * @param width The storyboard width in pixels (default `640`).
     *
     * @return The updated generator context metadata
     */
    public moe.tochi.osbtk.model.GeneratorContextInfo configureContext(String baseName, FilesystemContext filesystem, Double height, String mapsetPath, Boolean multithreaded, String name, String projectPath, Long randomSeed, String storyboardFolder, Double width) throws ApiException {
        return configureContext(GeneratorContextOptions.builder().baseName(baseName).filesystem(filesystem).height(height).mapsetPath(mapsetPath).multithreaded(multithreaded).name(name).projectPath(projectPath).randomSeed(randomSeed).storyboardFolder(storyboardFolder).width(width).build());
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
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, OsbOrigin origin) throws ApiException {
        return createAnimation2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a 2D animation object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @return Create a 2D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d createAnimation2d(Sprite2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.createAnimation2d(new Sprite2dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, Integer origin) throws ApiException {
        return createAnimation3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a 3D animation object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @return Create a 3D animation object value.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d createAnimation3d(Sprite3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.createAnimation3d(new Sprite3dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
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
     * @param artist The map artist.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier, Double sliderTickRate) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).sliderTickRate(sliderTickRate).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier, Double sliderTickRate, Double stackLeniency) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).sliderTickRate(sliderTickRate).stackLeniency(stackLeniency).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier, Double sliderTickRate, Double stackLeniency, List<ControlPoint> timingPoints) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).sliderTickRate(sliderTickRate).stackLeniency(stackLeniency).timingPoints(timingPoints).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     * @param title The map title.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier, Double sliderTickRate, Double stackLeniency, List<ControlPoint> timingPoints, String title) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).sliderTickRate(sliderTickRate).stackLeniency(stackLeniency).timingPoints(timingPoints).title(title).build());
    }

    /**
     * Create a beatmap value from typed fields and return the runtime Beatmap client.
     *
     * @param approachRate Approach rate.
     * @param artist The map artist.
     * @param audioFilename The audio filename.
     * @param backgroundPath The mapset background filename.
     * @param bookmarks Editor bookmark timestamps.
     * @param breaks Break intervals.
     * @param circleSize Circle size.
     * @param comboColors Combo colors.
     * @param creator The map creator.
     * @param formatVersion The `.osu` format version.
     * @param hitObjects Hit objects.
     * @param hpDrainRate HP drain rate.
     * @param id The beatmap id.
     * @param mode The ruleset mode.
     * @param overallDifficulty Overall difficulty.
     * @param sliderMultiplier Slider velocity multiplier.
     * @param sliderTickRate Slider tick rate.
     * @param stackLeniency Stack leniency.
     * @param timingPoints Timing points.
     * @param title The map title.
     * @param version The difficulty name.
     *
     * @return Create a beatmap value from typed fields and return the runtime Beatmap client.
     */
    public moe.tochi.osbtk.client.runtime.Beatmap createBeatmap(Double approachRate, String artist, String audioFilename, String backgroundPath, List<Double> bookmarks, List<BeatmapBreak> breaks, Double circleSize, List<Color4> comboColors, String creator, Integer formatVersion, List<HitObject> hitObjects, Double hpDrainRate, Long id, Integer mode, Double overallDifficulty, Double sliderMultiplier, Double sliderTickRate, Double stackLeniency, List<ControlPoint> timingPoints, String title, String version) throws ApiException {
        return createBeatmap(BeatmapCreateOptions.builder().approachRate(approachRate).artist(artist).audioFilename(audioFilename).backgroundPath(backgroundPath).bookmarks(bookmarks).breaks(breaks).circleSize(circleSize).comboColors(comboColors).creator(creator).formatVersion(formatVersion).hitObjects(hitObjects).hpDrainRate(hpDrainRate).id(id).mode(mode).overallDifficulty(overallDifficulty).sliderMultiplier(sliderMultiplier).sliderTickRate(sliderTickRate).stackLeniency(stackLeniency).timingPoints(timingPoints).title(title).version(version).build());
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
     * @param name An optional camera name for generator lookups.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera2d createCamera2d(Long index, String name) throws ApiException {
        return createCamera2d(GeneratorCamera2dCreateOptions.builder().index(index).name(name).build());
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
     * @param kind The 3D projection kind (default perspective).
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind) throws ApiException {
        return createCamera3d(GeneratorCamera3dCreateOptions.builder().index(index).kind(kind).build());
    }

    /**
     * Create an empty 3D camera value for use in a world.
     *
     * @param index An optional camera selection index.
     * @param kind The 3D projection kind (default perspective).
     * @param name An optional camera name for generator lookups.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.client.runtime.Camera3d createCamera3d(Long index, Camera3dKind kind, String name) throws ApiException {
        return createCamera3d(GeneratorCamera3dCreateOptions.builder().index(index).kind(kind).name(name).build());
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
     * @param beatPerMeasure Beats per measure.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).sampleSet(sampleSet).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).sampleSet(sampleSet).speedMultiplier(speedMultiplier).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).sampleSet(sampleSet).speedMultiplier(speedMultiplier).time(time).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     * @param timingChange Whether this is a red line.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time, Boolean timingChange) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).sampleSet(sampleSet).speedMultiplier(speedMultiplier).time(time).timingChange(timingChange).build());
    }

    /**
     * Create a control-point value from typed fields and return the runtime ControlPoint client.
     *
     * @param beatDuration Beat duration in milliseconds.
     * @param beatPerMeasure Beats per measure.
     * @param customSampleSet The custom sample-set index.
     * @param effectFlags The osu! effect flags bitfield.
     * @param isKiai Whether kiai time is active.
     * @param omitFirstBarLine Whether the first bar line is omitted.
     * @param sampleSet The sample set.
     * @param speedMultiplier Slider velocity multiplier.
     * @param time The point's start time in milliseconds.
     * @param timingChange Whether this is a red line.
     * @param volume The default sample volume.
     *
     * @return Create a control-point value from typed fields and return the runtime ControlPoint client.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint createControlPoint(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time, Boolean timingChange, Double volume) throws ApiException {
        return createControlPoint(ControlPointCreateOptions.builder().beatDuration(beatDuration).beatPerMeasure(beatPerMeasure).customSampleSet(customSampleSet).effectFlags(effectFlags).isKiai(isKiai).omitFirstBarLine(omitFirstBarLine).sampleSet(sampleSet).speedMultiplier(speedMultiplier).time(time).timingChange(timingChange).volume(volume).build());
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
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a 2D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine2d(String texturePath) throws ApiException {
        return createLine2d(Line2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 2D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine2d(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine2d(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @return Create a 2D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine2d(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createLine2d(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a 2D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine2d(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createLine2d(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D line object value.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return Create a 2D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line2d createLine2d(Line2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.createLine2d(new Line2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     *
     * @return Create a 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3d(String texturePath) throws ApiException {
        return createLine3d(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3d(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine3d(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @return Create a 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3d(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createLine3d(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 3D line object value.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return Create a 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3d(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createLine3d(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 3D line object value.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return Create a 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3d(Line3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.createLine3d(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps, Integer origin) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).origin(origin).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     * @param startThickness Initial start thickness multiplier.
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(String texturePath, List<Double> bitmapSize, Double capOverlap, String capSprite, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, Double endThickness, Boolean orientedCaps, Integer origin, Double startThickness) throws ApiException {
        return createLine3dEx(Line3dExCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).capOverlap(capOverlap).capSprite(capSprite).edgeOverlap(edgeOverlap).edgeSprite(edgeSprite).enableEndCap(enableEndCap).enableStartCap(enableStartCap).endThickness(endThickness).orientedCaps(orientedCaps).origin(origin).startThickness(startThickness).build());
    }

    /**
     * Create an extended 3D line object value.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @return Create an extended 3D line object value.
     */
    public moe.tochi.osbtk.client.runtime.Line3d createLine3dEx(Line3dExCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.createLine3dEx(new Line3dExCreateRequest()
            .bitmapSize(options.bitmapSize)
            .capOverlap(options.capOverlap)
            .capSprite(options.capSprite)
            .edgeOverlap(options.edgeOverlap)
            .edgeSprite(options.edgeSprite)
            .enableEndCap(options.enableEndCap)
            .enableStartCap(options.enableStartCap)
            .endThickness(options.endThickness)
            .orientedCaps(options.orientedCaps)
            .origin(options.origin)
            .startThickness(options.startThickness)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 2D mesh object value.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d() throws ApiException {
        return createMesh2d(Mesh2dCreateOptions.builder().build());
    }

    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d(List<Double> bitmapSize) throws ApiException {
        return createMesh2d(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d(List<Double> bitmapSize, String name) throws ApiException {
        return createMesh2d(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d(List<Double> bitmapSize, String name, OsbOrigin origin) throws ApiException {
        return createMesh2d(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 2D mesh object value.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d(List<Double> bitmapSize, String name, OsbOrigin origin, String texturePath) throws ApiException {
        return createMesh2d(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).texturePath(texturePath).build());
    }

    /**
     * Create a 2D mesh object value.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @return Create a 2D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d createMesh2d(Mesh2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.createMesh2d(new Mesh2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D mesh object value.
     *
     * @return Create a 3D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh3d() throws ApiException {
        return createMesh3d(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh object value.
     *
     * @param name A label for debugging.
     *
     * @return Create a 3D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh3d(String name) throws ApiException {
        return createMesh3d(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh object value.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return Create a 3D mesh object value.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d createMesh3d(Mesh3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.createMesh3d(new Mesh3dCreateRequest()
            .name(options.name)));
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
     * @param name An optional scene name for generator lookups.
     *
     * @return A new empty 2D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene2d createScene2d(Long index, String name) throws ApiException {
        return createScene2d(SceneCreateOptions.builder().index(index).name(name).build());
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
     * @param name An optional scene name for generator lookups.
     *
     * @return A new empty 3D scene value
     */
    public moe.tochi.osbtk.client.runtime.Scene3d createScene3d(Long index, String name) throws ApiException {
        return createScene3d(SceneCreateOptions.builder().index(index).name(name).build());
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
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, OsbOrigin origin) throws ApiException {
        return createSprite2d(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a 2D sprite object value.
     *
     * @param options Create a 2D sprite node value.
     *
     * @return Create a 2D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d createSprite2d(Sprite2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.createSprite2d(new Sprite2dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive, Double frameDelay) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive, Double frameDelay, Integer frames) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param frameDelay Optional animation frame delay in milliseconds.
     * @param frames Optional animation frame count.
     * @param loopType Optional animation loop mode.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(String texturePath, Boolean additive, Double frameDelay, Integer frames, OsbLoopType loopType, String name, Integer origin) throws ApiException {
        return createSprite3d(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).frameDelay(frameDelay).frames(frames).loopType(loopType).name(name).origin(origin).build());
    }

    /**
     * Create a 3D sprite object value.
     *
     * @param options Create a 3D sprite node value.
     *
     * @return Create a 3D sprite object value.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d createSprite3d(Sprite3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.createSprite3d(new Sprite3dCreateRequest()
            .additive(options.additive)
            .frameDelay(options.frameDelay)
            .frames(options.frames)
            .loopType(options.loopType)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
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
     * @param name An optional label for the timeline.
     *
     * @return The new timeline context
     */
    public moe.tochi.osbtk.model.TimelineContext createTimeline(Long index, String name) throws ApiException {
        return createTimeline(GeneratorTimelineCreateOptions.builder().index(index).name(name).build());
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
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a 2D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle2d(String texturePath) throws ApiException {
        return createTriangle2d(Triangle2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 2D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle2d(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle2d(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @return Create a 2D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle2d(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createTriangle2d(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a 2D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle2d(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createTriangle2d(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D triangle object value.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @return Create a 2D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d createTriangle2d(Triangle2dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.createTriangle2d(new Triangle2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     *
     * @return Create a 3D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle3d(String texturePath) throws ApiException {
        return createTriangle3d(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return Create a 3D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle3d(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle3d(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return Create a 3D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle3d(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createTriangle3d(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return Create a 3D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle3d(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createTriangle3d(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 3D triangle object value.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @return Create a 3D triangle object value.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d createTriangle3d(Triangle3dCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.createTriangle3d(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath)));
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld() throws ApiException {
        return createWorld(WorldCreateOptions.builder().build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).space(space).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space, TransformTimeline3d timeline) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).space(space).timeline(timeline).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param children Top-level nodes hosted by the world; they inherit the world node transform.
     * @param color World-root tint keyframes applied to elements in the world.
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param opacity World-root opacity keyframes applied to elements in the world.
     * @param orientation World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
     * @param pivot World-root pivot keyframes applied to elements in the world.
     * @param position World-root position keyframes applied to elements in the world.
     * @param rotation World-root Euler rotation keyframes in radians applied to elements in the world.
     * @param rotationX World-root X-axis rotation keyframes applied to elements in the world.
     * @param rotationY World-root Y-axis rotation keyframes applied to elements in the world.
     * @param rotationZ World-root Z-axis rotation keyframes applied to elements in the world.
     * @param scale World-root scale keyframes applied to elements in the world.
     * @param space The world space configuration.
     * @param timeline The world node's per-field transform timeline applied to elements in the world.
     * @param zDepth World-root depth-offset keyframes applied to elements in the world.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(List<Node3d> children, List<Keyframe4> color, DimensionKind kind, String name, List<Keyframe1> opacity, List<Keyframe4> orientation, List<Keyframe3> pivot, List<Keyframe3> position, List<Keyframe3> rotation, List<Keyframe1> rotationX, List<Keyframe1> rotationY, List<Keyframe1> rotationZ, List<Keyframe3> scale, WorldSpace space, TransformTimeline3d timeline, List<Keyframe1> zDepth) throws ApiException {
        return createWorld(WorldCreateOptions.builder().children(children).color(color).kind(kind).name(name).opacity(opacity).orientation(orientation).pivot(pivot).position(position).rotation(rotation).rotationX(rotationX).rotationY(rotationY).rotationZ(rotationZ).scale(scale).space(space).timeline(timeline).zDepth(zDepth).build());
    }

    /**
     * Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return The created world value
     */
    public moe.tochi.osbtk.client.runtime.World createWorld(WorldCreateOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.createWorld(new WorldCreateRequest()
            .children(options.children)
            .color(options.color)
            .kind(options.kind)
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
     * Find an animation object in the generator's 2d scene by index or name.
     *
     * @param index The Animation2d index to look up.
     *
     * @return Find an animation object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.getAnimation2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find an animation object in the generator's 2d scene by index or name.
     *
     * @param name The Animation2d name to look up.
     *
     * @return Find an animation object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation2d getAnimation2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation2d) createValueClient("Animation2d", api.getAnimation2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find an animation object in the generator's 3d scene by index or name.
     *
     * @param index The Animation3d index to look up.
     *
     * @return Find an animation object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.getAnimation3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find an animation object in the generator's 3d scene by index or name.
     *
     * @param name The Animation3d name to look up.
     *
     * @return Find an animation object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Animation3d getAnimation3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Animation3d) createValueClient("Animation3d", api.getAnimation3d(new GeneratorObjectRequest().name(name)));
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
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).splitChannels(splitChannels).build());
    }

    /**
     * Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
     *
     * @param time Sample time in milliseconds.
     * @param magnitudes Number of frequency bins.
     * @param cutoff A normalization cut-off fraction in `0..=1`.
     * @param easing The easing applied across the bins.
     * @param floatingPointValues Number of raw FFT floating-point values (default 1024).
     * @param frequencyCutoff A frequency cut-off in hertz (enables advanced spectrum sampling).
     * @param lengthMultiplier Output length multiplier (source default 10 for advanced sampling).
     * @param path Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
     * @param splitChannels Whether to duplicate each bin into separate channel values.
     * @param stretch Spectrum stretch factor (1.0 by default).
     *
     * @return The FFT magnitudes
     */
    public moe.tochi.osbtk.model.FftResult getFft(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels, Double stretch) throws ApiException {
        return getFft(GetFftOptions.builder().time(time).magnitudes(magnitudes).cutoff(cutoff).easing(easing).floatingPointValues(floatingPointValues).frequencyCutoff(frequencyCutoff).lengthMultiplier(lengthMultiplier).path(path).splitChannels(splitChannels).stretch(stretch).build());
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
     * @param path Optional audio path (relative to the mapset root) to inspect.
     *
     * @return The FFT frequency in hertz
     */
    public double getFftFrequency(Double customFrequency, String path) throws ApiException {
        return getFftFrequency(FftFrequencyOptions.builder().customFrequency(customFrequency).path(path).build());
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
     * Find a line object in the generator's 2d scene by index or name.
     *
     * @param index The Line2d index to look up.
     *
     * @return Find a line object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.getLine2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a line object in the generator's 2d scene by index or name.
     *
     * @param name The Line2d name to look up.
     *
     * @return Find a line object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line2d getLine2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line2d) createValueClient("Line2d", api.getLine2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a line object in the generator's 3d scene by index or name.
     *
     * @param index The Line3d index to look up.
     *
     * @return Find a line object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.getLine3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a line object in the generator's 3d scene by index or name.
     *
     * @param name The Line3d name to look up.
     *
     * @return Find a line object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Line3d getLine3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Line3d) createValueClient("Line3d", api.getLine3d(new GeneratorObjectRequest().name(name)));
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
     * Find a mesh object in the generator's 2d scene by index or name.
     *
     * @param index The Mesh2d index to look up.
     *
     * @return Find a mesh object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.getMesh2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a mesh object in the generator's 2d scene by index or name.
     *
     * @param name The Mesh2d name to look up.
     *
     * @return Find a mesh object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh2d getMesh2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh2d) createValueClient("Mesh2d", api.getMesh2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a mesh object in the generator's 3d scene by index or name.
     *
     * @param index The Mesh3d index to look up.
     *
     * @return Find a mesh object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.getMesh3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a mesh object in the generator's 3d scene by index or name.
     *
     * @param name The Mesh3d name to look up.
     *
     * @return Find a mesh object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Mesh3d getMesh3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Mesh3d) createValueClient("Mesh3d", api.getMesh3d(new GeneratorObjectRequest().name(name)));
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
     * Find a sprite object in the generator's 2d scene by index or name.
     *
     * @param index The Sprite2d index to look up.
     *
     * @return Find a sprite object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.getSprite2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a sprite object in the generator's 2d scene by index or name.
     *
     * @param name The Sprite2d name to look up.
     *
     * @return Find a sprite object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite2d getSprite2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite2d) createValueClient("Sprite2d", api.getSprite2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a sprite object in the generator's 3d scene by index or name.
     *
     * @param index The Sprite3d index to look up.
     *
     * @return Find a sprite object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.getSprite3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a sprite object in the generator's 3d scene by index or name.
     *
     * @param name The Sprite3d name to look up.
     *
     * @return Find a sprite object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Sprite3d getSprite3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Sprite3d) createValueClient("Sprite3d", api.getSprite3d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a triangle object in the generator's 2d scene by index or name.
     *
     * @param index The Triangle2d index to look up.
     *
     * @return Find a triangle object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle2d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.getTriangle2d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a triangle object in the generator's 2d scene by index or name.
     *
     * @param name The Triangle2d name to look up.
     *
     * @return Find a triangle object in the generator's 2d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle2d getTriangle2d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle2d) createValueClient("Triangle2d", api.getTriangle2d(new GeneratorObjectRequest().name(name)));
    }

    /**
     * Find a triangle object in the generator's 3d scene by index or name.
     *
     * @param index The Triangle3d index to look up.
     *
     * @return Find a triangle object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle3d(int index) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.getTriangle3d(new GeneratorObjectRequest().index(index)));
    }

    /**
     * Find a triangle object in the generator's 3d scene by index or name.
     *
     * @param name The Triangle3d name to look up.
     *
     * @return Find a triangle object in the generator's 3d scene by index or name.
     */
    public moe.tochi.osbtk.client.runtime.Triangle3d getTriangle3d(String name) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.Triangle3d) createValueClient("Triangle3d", api.getTriangle3d(new GeneratorObjectRequest().name(name)));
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
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param text The text payload.
     *
     * @return The sprite count after import
     */
    public int importOsb(String text) throws ApiException {
        return importOsb(TextRequestOptions.builder().text(text).build());
    }

    /**
     * Import .osb storyboard text into the active storyboard and return its sprite count.
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @return The sprite count after import
     */
    public int importOsb(TextRequestOptions options) throws ApiException {
        return api.importOsb(new TextRequest()
            .text(options.text)).getSpriteCount();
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
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @return A deterministic random value
     */
    public double random(Double max, Double min) throws ApiException {
        return random(RandomOptions.builder().max(max).min(min).build());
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
     * @param max The exclusive upper bound.
     * @param min The inclusive lower bound.
     *
     * @return A deterministic random integer in min..max
     */
    public moe.tochi.osbtk.model.IntResult randomInt(Long max, Long min) throws ApiException {
        return randomInt(RandomIntOptions.builder().max(max).min(min).build());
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
     * @param mapset The mapset name (defaults to the active mapset).
     *
     * @return Whether the difficulty was selected
     */
    public boolean selectDifficulty(String difficulty, String mapset) throws ApiException {
        return selectDifficulty(GeneratorSelectDifficultyOptions.builder().difficulty(difficulty).mapset(mapset).build());
    }

    /**
     * Switch the active .osu difficulty of a runtime timeline context by name.
     *
     * @param difficulty The difficulty name (`.osu` `version`) to activate.
     * @param mapset The mapset name (defaults to the active mapset).
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return Whether the difficulty was selected
     */
    public boolean selectDifficulty(String difficulty, String mapset, Integer timeline) throws ApiException {
        return selectDifficulty(GeneratorSelectDifficultyOptions.builder().difficulty(difficulty).mapset(mapset).timeline(timeline).build());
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
     * @param timeline The target timeline index (defaults to the active timeline).
     *
     * @return Whether the mapset was selected
     */
    public boolean selectMapset(String name, Integer timeline) throws ApiException {
        return selectMapset(GeneratorSelectMapsetOptions.builder().name(name).timeline(timeline).build());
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
     * @param name The timeline name to select.
     *
     * @return Whether a matching timeline was selected
     */
    public boolean selectTimeline(Integer index, String name) throws ApiException {
        return selectTimeline(GeneratorTimelineSelectOptions.builder().index(index).name(name).build());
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
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @return The timing ticks in the requested range
     */
    public moe.tochi.osbtk.model.TimingTicksResult timingTicks(Double endTime, Integer snapDivisor, Double startTime) throws ApiException {
        return timingTicks(TimingTickSpanOptions.builder().endTime(endTime).snapDivisor(snapDivisor).startTime(startTime).build());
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
