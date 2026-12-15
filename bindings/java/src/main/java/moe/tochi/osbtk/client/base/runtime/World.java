package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.WorldAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakeOptionsInput;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.TimelineContextInput;
import moe.tochi.osbtk.model.WorldAddCameraRequest;
import moe.tochi.osbtk.model.WorldAddSceneRequest;
import moe.tochi.osbtk.model.WorldAddTimelineRequest;
import moe.tochi.osbtk.model.WorldCreateRequest;
import moe.tochi.osbtk.model.WorldDistanceRequest;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.model.WorldGenerateRequest;
import moe.tochi.osbtk.model.WorldInput;
import moe.tochi.osbtk.model.WorldRequest;
import moe.tochi.osbtk.model.WorldSpaceInput;
import moe.tochi.osbtk.model.WorldSpaceResult;
import moe.tochi.osbtk.model.WorldTimeRequest;
import moe.tochi.osbtk.client.WorldAddCameraOptions;
import moe.tochi.osbtk.client.WorldAddSceneOptions;
import moe.tochi.osbtk.client.WorldAddTimelineOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.WorldDistanceOptions;
import moe.tochi.osbtk.client.WorldGenerateOptions;
import moe.tochi.osbtk.client.WorldOptions;
import moe.tochi.osbtk.client.WorldTimeOptions;
import java.util.List;

/**
 * The abstract OsbClient `World` base client.
 */
public abstract class World implements AutoCloseable {
    private final WorldAPI api;

    /**
     * Creates a World base client.
     *
     * @param api the World API
     */
    protected World(WorldAPI api) {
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
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     *
     * @return The active world camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(WorldInput world) throws ApiException {
        return activeCamera(WorldTimeOptions.builder().world(world).build());
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world camera selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeCamera(WorldInput world, Double time) throws ApiException {
        return activeCamera(WorldTimeOptions.builder().world(world).time(time).build());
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
            .world(options.world));
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     *
     * @return The active world scene selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeScene(WorldInput world) throws ApiException {
        return activeScene(WorldTimeOptions.builder().world(world).build());
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world scene selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeScene(WorldInput world, Double time) throws ApiException {
        return activeScene(WorldTimeOptions.builder().world(world).time(time).build());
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
            .world(options.world));
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     *
     * @return The active world timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(WorldInput world) throws ApiException {
        return activeTimeline(WorldTimeOptions.builder().world(world).build());
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param world The world to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active world timeline selection
     */
    public moe.tochi.osbtk.model.ActiveItemResult activeTimeline(WorldInput world, Double time) throws ApiException {
        return activeTimeline(WorldTimeOptions.builder().world(world).time(time).build());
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
            .world(options.world));
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param camera The camera to add.
     * @param world The world to update.
     *
     * @return The world with the camera added
     */
    public moe.tochi.osbtk.model.WorldInput addCamera(SceneCameraValue camera, WorldInput world) throws ApiException {
        return addCamera(WorldAddCameraOptions.builder().camera(camera).world(world).build());
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @return The world with the camera added
     */
    public moe.tochi.osbtk.model.WorldInput addCamera(WorldAddCameraOptions options) throws ApiException {
        return api.addCamera(new WorldAddCameraRequest()
            .camera(options.camera)
            .world(options.world));
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param scene The scene to add.
     * @param world The world to update.
     *
     * @return The world with the scene added
     */
    public moe.tochi.osbtk.model.WorldInput addScene(SceneInput scene, WorldInput world) throws ApiException {
        return addScene(WorldAddSceneOptions.builder().scene(scene).world(world).build());
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @return The world with the scene added
     */
    public moe.tochi.osbtk.model.WorldInput addScene(WorldAddSceneOptions options) throws ApiException {
        return api.addScene(new WorldAddSceneRequest()
            .scene(options.scene)
            .world(options.world));
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param timeline The timeline to add.
     * @param world The world to update.
     *
     * @return The world with the timeline added
     */
    public moe.tochi.osbtk.model.WorldInput addTimeline(TimelineContextInput timeline, WorldInput world) throws ApiException {
        return addTimeline(WorldAddTimelineOptions.builder().timeline(timeline).world(world).build());
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @return The world with the timeline added
     */
    public moe.tochi.osbtk.model.WorldInput addTimeline(WorldAddTimelineOptions options) throws ApiException {
        return api.addTimeline(new WorldAddTimelineRequest()
            .timeline(options.timeline)
            .world(options.world));
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @return The new world value
     */
    public moe.tochi.osbtk.model.WorldInput create() throws ApiException {
        return create(WorldCreateOptions.builder().build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @return The new world value
     */
    public moe.tochi.osbtk.model.WorldInput create(SceneKind kind) throws ApiException {
        return create(WorldCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     *
     * @return The new world value
     */
    public moe.tochi.osbtk.model.WorldInput create(SceneKind kind, String name) throws ApiException {
        return create(WorldCreateOptions.builder().kind(kind).name(name).build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     * @param name An optional label for the world.
     * @param space The world space configuration.
     *
     * @return The new world value
     */
    public moe.tochi.osbtk.model.WorldInput create(SceneKind kind, String name, WorldSpaceInput space) throws ApiException {
        return create(WorldCreateOptions.builder().kind(kind).name(name).space(space).build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return The new world value
     */
    public moe.tochi.osbtk.model.WorldInput create(WorldCreateOptions options) throws ApiException {
        return api.create(new WorldCreateRequest()
            .kind(options.kind)
            .name(options.name)
            .space(options.space));
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @return The world-space DOF sample
     */
    public moe.tochi.osbtk.model.WorldDofResult dofAt(Double distance, WorldInput world) throws ApiException {
        return dofAt(WorldDistanceOptions.builder().distance(distance).world(world).build());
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
            .world(options.world));
    }

    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param world The world to bake.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate(WorldInput world) throws ApiException {
        return generate(WorldGenerateOptions.builder().world(world).build());
    }

    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param world The world to bake.
     * @param options The bake options.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate(WorldInput world, BakeOptionsInput options) throws ApiException {
        return generate(WorldGenerateOptions.builder().world(world).options(options).build());
    }

    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @return The baked storyboard model
     */
    public moe.tochi.osbtk.model.Storyboard generate(WorldGenerateOptions options) throws ApiException {
        return api.generate(new WorldGenerateRequest()
            .options(options.options)
            .world(options.world));
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param distance The distance in world units.
     * @param world The world to inspect.
     *
     * @return The selected LOD level and detail scale
     */
    public moe.tochi.osbtk.model.LodSampleResult lodAt(Double distance, WorldInput world) throws ApiException {
        return lodAt(WorldDistanceOptions.builder().distance(distance).world(world).build());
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
            .world(options.world));
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param world The world to inspect.
     *
     * @return The resolved world space
     */
    public moe.tochi.osbtk.model.WorldSpaceResult space(WorldInput world) throws ApiException {
        return space(WorldOptions.builder().world(world).build());
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param options A world inspection request.
     *
     * @return The resolved world space
     */
    public moe.tochi.osbtk.model.WorldSpaceResult space(WorldOptions options) throws ApiException {
        return api.space(new WorldRequest()
            .world(options.world));
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param world The world to inspect.
     *
     * @return The world's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(WorldInput world) throws ApiException {
        return timeRange(WorldOptions.builder().world(world).build());
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param options A world inspection request.
     *
     * @return The world's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(WorldOptions options) throws ApiException {
        return api.timeRange(new WorldRequest()
            .world(options.world));
    }
}
