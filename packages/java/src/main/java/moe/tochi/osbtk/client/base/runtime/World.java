package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.WorldAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.WorldAddCameraRequest;
import moe.tochi.osbtk.model.WorldAddSceneRequest;
import moe.tochi.osbtk.model.WorldAddTimelineRequest;
import moe.tochi.osbtk.model.WorldDistanceRequest;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.model.WorldGenerateRequest;
import moe.tochi.osbtk.model.WorldRequest;
import moe.tochi.osbtk.model.WorldSpaceResult;
import moe.tochi.osbtk.model.WorldTimeRequest;
import moe.tochi.osbtk.client.WorldAddCameraOptions;
import moe.tochi.osbtk.client.WorldAddSceneOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldDistanceOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
import moe.tochi.osbtk.client.WorldTimeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `World` base client.
 */
public abstract class World extends StoryboardObjectGenerator implements AutoCloseable {
    private final WorldAPI api;

    /**
     * Creates a World base client.
     *
     * @param configuration the client configuration
     * @param api the World API
     * @param value the bound runtime value model
     */
    protected World(ApiClient configuration, WorldAPI api, Object value) {
        super(configuration, new moe.tochi.osbtk.api.StoryboardObjectGeneratorAPI(configuration), value);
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
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @return The active world camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera() throws ApiException {
        return activeCamera(WorldTimeOptions.builder().build());
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(Double time) throws ApiException {
        return activeCamera(WorldTimeOptions.builder().time(time).build());
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(WorldTimeOptions options) throws ApiException {
        return api.activeCamera(new WorldTimeRequest()
            .time(options.time)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @return The active world scene selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeScene() throws ApiException {
        return activeScene(WorldTimeOptions.builder().build());
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world scene selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeScene(Double time) throws ApiException {
        return activeScene(WorldTimeOptions.builder().time(time).build());
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world scene selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeScene(WorldTimeOptions options) throws ApiException {
        return api.activeScene(new WorldTimeRequest()
            .time(options.time)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @return The active world timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline() throws ApiException {
        return activeTimeline(WorldTimeOptions.builder().build());
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(Double time) throws ApiException {
        return activeTimeline(WorldTimeOptions.builder().time(time).build());
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(WorldTimeOptions options) throws ApiException {
        return api.activeTimeline(new WorldTimeRequest()
            .time(options.time)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param camera The camera to add.
     *
     * @return The world with the camera added
     */
    public moe.tochi.osbtk.client.runtime.World addCamera(SceneCameraValue camera) throws ApiException {
        return addCamera(WorldAddCameraOptions.builder().camera(camera).build());
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @return The world with the camera added
     */
    public moe.tochi.osbtk.client.runtime.World addCamera(WorldAddCameraOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.addCamera(new WorldAddCameraRequest()
            .camera(options.camera)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value))));
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     *
     * @return The world with the scene added
     */
    public moe.tochi.osbtk.client.runtime.World addScene(Scene scene) throws ApiException {
        return addScene(WorldAddSceneOptions.builder().scene(scene).build());
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @return The world with the scene added
     */
    public moe.tochi.osbtk.client.runtime.World addScene(WorldAddSceneOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.addScene(new WorldAddSceneRequest()
            .scene(options.scene)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value))));
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     *
     * @return The world with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.World addTimeline(TimelineContext timeline) throws ApiException {
        return addTimeline(WorldAddTimelineOptions.builder().timeline(timeline).build());
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @return The world with the timeline added
     */
    public moe.tochi.osbtk.client.runtime.World addTimeline(WorldAddTimelineOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.World) createValueClient("World", api.addTimeline(new WorldAddTimelineRequest()
            .timeline(options.timeline)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value))));
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param distance The distance in world units.
     *
     * @return The world-space DOF sample
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Double distance) throws ApiException {
        return dofAt(WorldDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @return The world-space DOF sample
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(WorldDistanceOptions options) throws ApiException {
        return api.dofAt(new WorldDistanceRequest()
            .distance(options.distance)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate() throws ApiException {
        return generate(WorldGenerateOptions.builder().build());
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options The bake options.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate(BakeOptions options) throws ApiException {
        return generate(WorldGenerateOptions.builder().options(options).build());
    }

    /**
     * Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate(WorldGenerateOptions options) throws ApiException {
        return api.generate(new WorldGenerateRequest()
            .options(options.options)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param distance The distance in world units.
     *
     * @return The selected LOD level and detail scale
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Double distance) throws ApiException {
        return lodAt(WorldDistanceOptions.builder().distance(distance).build());
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @return The selected LOD level and detail scale
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(WorldDistanceOptions options) throws ApiException {
        return api.lodAt(new WorldDistanceRequest()
            .distance(options.distance)
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
     *
     * @return The resolved world space
     */
    public moe.tochi.osbtk.model.WorldSpaceResult space() throws ApiException {
        return api.space(new WorldRequest()
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
     *
     * @return The world's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange() throws ApiException {
        return api.timeRange(new WorldRequest()
            .world(bindValue(moe.tochi.osbtk.model.World.class, this.value)));
    }
}
