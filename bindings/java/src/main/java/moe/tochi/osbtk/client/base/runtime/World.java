package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.WorldAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.DimensionKind;
import moe.tochi.osbtk.model.LodSampleResult;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.WorldAddCameraRequest;
import moe.tochi.osbtk.model.WorldAddSceneRequest;
import moe.tochi.osbtk.model.WorldAddTimelineRequest;
import moe.tochi.osbtk.model.WorldCreateRequest;
import moe.tochi.osbtk.model.WorldDistanceRequest;
import moe.tochi.osbtk.model.WorldDofResult;
import moe.tochi.osbtk.model.WorldGenerateRequest;
import moe.tochi.osbtk.model.WorldRequest;
import moe.tochi.osbtk.model.WorldSpace;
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
 * The stateless OsbClient `World` base client.
 */
public class World {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `World` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static WorldAPI api() {
        return new WorldAPI(configuration());
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param world The world to inspect.
     *
     * @return The active world camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.World world) throws ApiException {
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
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.World world, Double time) throws ApiException {
        return activeCamera(WorldTimeOptions.builder().world(world).time(time).build());
    }

    /**
     * Select the active world camera: the active-command camera with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(WorldTimeOptions options) throws ApiException {
        return api().activeCamera(new WorldTimeRequest()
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
    public static moe.tochi.osbtk.model.ActiveItemResult activeScene(moe.tochi.osbtk.model.World world) throws ApiException {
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
    public static moe.tochi.osbtk.model.ActiveItemResult activeScene(moe.tochi.osbtk.model.World world, Double time) throws ApiException {
        return activeScene(WorldTimeOptions.builder().world(world).time(time).build());
    }

    /**
     * Select the active world scene: the active-command scene with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world scene selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeScene(WorldTimeOptions options) throws ApiException {
        return api().activeScene(new WorldTimeRequest()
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
    public static moe.tochi.osbtk.model.ActiveItemResult activeTimeline(moe.tochi.osbtk.model.World world) throws ApiException {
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
    public static moe.tochi.osbtk.model.ActiveItemResult activeTimeline(moe.tochi.osbtk.model.World world, Double time) throws ApiException {
        return activeTimeline(WorldTimeOptions.builder().world(world).time(time).build());
    }

    /**
     * Select the active world timeline: the active-command timeline with the largest index.
     *
     * @param options A world active-selection query at a time.
     *
     * @return The active world timeline selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeTimeline(WorldTimeOptions options) throws ApiException {
        return api().activeTimeline(new WorldTimeRequest()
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
    public static moe.tochi.osbtk.model.World addCamera(SceneCameraValue camera, moe.tochi.osbtk.model.World world) throws ApiException {
        return addCamera(WorldAddCameraOptions.builder().camera(camera).world(world).build());
    }

    /**
     * Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
     *
     * @param options Wire request for `World.addCamera` with its payload fields.
     *
     * @return The world with the camera added
     */
    public static moe.tochi.osbtk.model.World addCamera(WorldAddCameraOptions options) throws ApiException {
        return api().addCamera(new WorldAddCameraRequest()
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
    public static moe.tochi.osbtk.model.World addScene(Scene scene, moe.tochi.osbtk.model.World world) throws ApiException {
        return addScene(WorldAddSceneOptions.builder().scene(scene).world(world).build());
    }

    /**
     * Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
     *
     * @param options Wire request for `World.addScene` with its payload fields.
     *
     * @return The world with the scene added
     */
    public static moe.tochi.osbtk.model.World addScene(WorldAddSceneOptions options) throws ApiException {
        return api().addScene(new WorldAddSceneRequest()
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
    public static moe.tochi.osbtk.model.World addTimeline(TimelineContext timeline, moe.tochi.osbtk.model.World world) throws ApiException {
        return addTimeline(WorldAddTimelineOptions.builder().timeline(timeline).world(world).build());
    }

    /**
     * Add a timeline context to a world; timelines may only belong to worlds and scenes.
     *
     * @param options Wire request for `World.addTimeline` with its payload fields.
     *
     * @return The world with the timeline added
     */
    public static moe.tochi.osbtk.model.World addTimeline(WorldAddTimelineOptions options) throws ApiException {
        return api().addTimeline(new WorldAddTimelineRequest()
            .timeline(options.timeline)
            .world(options.world));
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @return The new world value
     */
    public static moe.tochi.osbtk.model.World create() throws ApiException {
        return create(WorldCreateOptions.builder().build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param kind Optionally create an initial empty scene of this dimension in the world.
     *
     * @return The new world value
     */
    public static moe.tochi.osbtk.model.World create(DimensionKind kind) throws ApiException {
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
    public static moe.tochi.osbtk.model.World create(DimensionKind kind, String name) throws ApiException {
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
    public static moe.tochi.osbtk.model.World create(DimensionKind kind, String name, WorldSpace space) throws ApiException {
        return create(WorldCreateOptions.builder().kind(kind).name(name).space(space).build());
    }

    /**
     * Create an empty world value with its default 10x-50x scene-space configuration.
     *
     * @param options Wire request for `World.create` / `Generator.createWorld` with its payload fields.
     *
     * @return The new world value
     */
    public static moe.tochi.osbtk.model.World create(WorldCreateOptions options) throws ApiException {
        return api().create(new WorldCreateRequest()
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
    public static moe.tochi.osbtk.model.WorldDofResult dofAt(Double distance, moe.tochi.osbtk.model.World world) throws ApiException {
        return dofAt(WorldDistanceOptions.builder().distance(distance).world(world).build());
    }

    /**
     * Sample world-space depth-of-field opacity and blur for a camera distance.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @return The world-space DOF sample
     */
    public static moe.tochi.osbtk.model.WorldDofResult dofAt(WorldDistanceOptions options) throws ApiException {
        return api().dofAt(new WorldDistanceRequest()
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
    public static moe.tochi.osbtk.model.Storyboard generate(moe.tochi.osbtk.model.World world) throws ApiException {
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
    public static moe.tochi.osbtk.model.Storyboard generate(moe.tochi.osbtk.model.World world, BakeOptions options) throws ApiException {
        return generate(WorldGenerateOptions.builder().world(world).options(options).build());
    }

    /**
     * Bake a world's active scenes and cameras through its world space into a storyboard model.
     *
     * @param options Wire request for `World.generate` with its payload fields.
     *
     * @return The baked storyboard model
     */
    public static moe.tochi.osbtk.model.Storyboard generate(WorldGenerateOptions options) throws ApiException {
        return api().generate(new WorldGenerateRequest()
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
    public static moe.tochi.osbtk.model.LodSampleResult lodAt(Double distance, moe.tochi.osbtk.model.World world) throws ApiException {
        return lodAt(WorldDistanceOptions.builder().distance(distance).world(world).build());
    }

    /**
     * Select the world-space LOD level for a distance in world units.
     *
     * @param options A world distance query (LOD/DOF).
     *
     * @return The selected LOD level and detail scale
     */
    public static moe.tochi.osbtk.model.LodSampleResult lodAt(WorldDistanceOptions options) throws ApiException {
        return api().lodAt(new WorldDistanceRequest()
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
    public static moe.tochi.osbtk.model.WorldSpaceResult space(moe.tochi.osbtk.model.World world) throws ApiException {
        return space(WorldOptions.builder().world(world).build());
    }

    /**
     * Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
     *
     * @param options A world inspection request.
     *
     * @return The resolved world space
     */
    public static moe.tochi.osbtk.model.WorldSpaceResult space(WorldOptions options) throws ApiException {
        return api().space(new WorldRequest()
            .world(options.world));
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param world The world to inspect.
     *
     * @return The world's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(moe.tochi.osbtk.model.World world) throws ApiException {
        return timeRange(WorldOptions.builder().world(world).build());
    }

    /**
     * Return the keyframed time span across a world's scenes, cameras and timelines.
     *
     * @param options A world inspection request.
     *
     * @return The world's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(WorldOptions options) throws ApiException {
        return api().timeRange(new WorldRequest()
            .world(options.world));
    }
}
