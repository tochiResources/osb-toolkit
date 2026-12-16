package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Camera3dCreateRequest;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene3dActiveCameraRequest;
import moe.tochi.osbtk.model.Scene3dAddCameraRequest;
import moe.tochi.osbtk.model.Scene3dAddChildRequest;
import moe.tochi.osbtk.model.Scene3dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene3dGenerateRequest;
import moe.tochi.osbtk.model.Scene3dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import moe.tochi.osbtk.model.Sprite3dCreateRequest;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.client.Camera3dCreateOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Scene3dActiveCameraOptions;
import moe.tochi.osbtk.client.Scene3dAddCameraOptions;
import moe.tochi.osbtk.client.Scene3dAddChildOptions;
import moe.tochi.osbtk.client.Scene3dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene3dGenerateOptions;
import moe.tochi.osbtk.client.Scene3dTimeRangeOptions;
import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Scene3d` base client.
 */
public class Scene3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Scene3d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Scene3dAPI api() {
        return new Scene3dAPI(configuration());
    }

    /**
     * Select a 3D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     *
     * @return The active 3D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.Scene3d scene) throws ApiException {
        return activeCamera(Scene3dActiveCameraOptions.builder().scene(scene).build());
    }

    /**
     * Select a 3D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active 3D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.Scene3d scene, Double time) throws ApiException {
        return activeCamera(Scene3dActiveCameraOptions.builder().scene(scene).time(time).build());
    }

    /**
     * Select a 3D scene's active camera: the active-command camera with the largest index.
     *
     * @param options Wire request for `Scene3d.activeCamera` with its payload fields.
     *
     * @return The active 3D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(Scene3dActiveCameraOptions options) throws ApiException {
        return api().activeCamera(new Scene3dActiveCameraRequest()
            .scene(options.scene)
            .time(options.time));
    }

    /**
     * Add a 3D camera node to a scene and return the updated scene.
     *
     * @param camera The camera to add.
     * @param scene The scene to update.
     *
     * @return The scene with the camera added
     */
    public static moe.tochi.osbtk.model.Scene3d addCamera(Camera3d camera, moe.tochi.osbtk.model.Scene3d scene) throws ApiException {
        return addCamera(Scene3dAddCameraOptions.builder().camera(camera).scene(scene).build());
    }

    /**
     * Add a 3D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addCamera` with its payload fields.
     *
     * @return The scene with the camera added
     */
    public static moe.tochi.osbtk.model.Scene3d addCamera(Scene3dAddCameraOptions options) throws ApiException {
        return api().addCamera(new Scene3dAddCameraRequest()
            .camera(options.camera)
            .scene(options.scene));
    }

    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public static moe.tochi.osbtk.model.Scene3d addChild(Node3d child, moe.tochi.osbtk.model.Scene3d scene) throws ApiException {
        return addChild(Scene3dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @return The updated scene
     */
    public static moe.tochi.osbtk.model.Scene3d addChild(Scene3dAddChildOptions options) throws ApiException {
        return api().addChild(new Scene3dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param scene The scene to update.
     * @param timeline The timeline to add.
     *
     * @return The scene with the timeline added
     */
    public static moe.tochi.osbtk.model.Scene3d addTimeline(moe.tochi.osbtk.model.Scene3d scene, TimelineContext timeline) throws ApiException {
        return addTimeline(Scene3dAddTimelineOptions.builder().scene(scene).timeline(timeline).build());
    }

    /**
     * Add a timeline context to a 3D scene and return the updated scene.
     *
     * @param options Wire request for `Scene3d.addTimeline` with its payload fields.
     *
     * @return The scene with the timeline added
     */
    public static moe.tochi.osbtk.model.Scene3d addTimeline(Scene3dAddTimelineOptions options) throws ApiException {
        return api().addTimeline(new Scene3dAddTimelineRequest()
            .scene(options.scene)
            .timeline(options.timeline));
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3d createCamera() throws ApiException {
        return createCamera(Camera3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3d createCamera(Camera3dKind kind) throws ApiException {
        return createCamera(Camera3dCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public static moe.tochi.osbtk.model.Camera3d createCamera(Camera3dCreateOptions options) throws ApiException {
        return api().createCamera(new Camera3dCreateRequest()
            .kind(options.kind));
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public static moe.tochi.osbtk.model.Node3d createLine(String texturePath) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D line node
     */
    public static moe.tochi.osbtk.model.Node3d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @return A new 3D line node
     */
    public static moe.tochi.osbtk.model.Node3d createLine(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return A new 3D line node
     */
    public static moe.tochi.osbtk.model.Node3d createLine(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return A new 3D line node
     */
    public static moe.tochi.osbtk.model.Node3d createLine(Line3dCreateOptions options) throws ApiException {
        return api().createLine(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d createMesh(Mesh3dCreateOptions options) throws ApiException {
        return api().createMesh(new Mesh3dCreateRequest()
            .name(options.name));
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @return A new 3D node
     */
    public static moe.tochi.osbtk.model.Node3d createNode() throws ApiException {
        return createNode(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return A new 3D node
     */
    public static moe.tochi.osbtk.model.Node3d createNode(OsbLayer layer) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return A new 3D node
     */
    public static moe.tochi.osbtk.model.Node3d createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return A new 3D node
     */
    public static moe.tochi.osbtk.model.Node3d createNode(Node3dCreateOptions options) throws ApiException {
        return api().createNode(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name));
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     *
     * @return A new 3D sprite node
     */
    public static moe.tochi.osbtk.model.Node3d createSprite(String texturePath) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 3D sprite node
     */
    public static moe.tochi.osbtk.model.Node3d createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return A new 3D sprite node
     */
    public static moe.tochi.osbtk.model.Node3d createSprite(String texturePath, Boolean additive, String name) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).name(name).build());
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 3D anchor origin id (`0..8`).
     *
     * @return A new 3D sprite node
     */
    public static moe.tochi.osbtk.model.Node3d createSprite(String texturePath, Boolean additive, String name, Integer origin) throws ApiException {
        return createSprite(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).name(name).origin(origin).build());
    }

    /**
     * Create a 3D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 3D sprite node value.
     *
     * @return A new 3D sprite node
     */
    public static moe.tochi.osbtk.model.Node3d createSprite(Sprite3dCreateOptions options) throws ApiException {
        return api().createSprite(new Sprite3dCreateRequest()
            .additive(options.additive)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d createTriangle(String texturePath, List<Double> bitmapSize, String name) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional triangle node name for generator lookups.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d createTriangle(String texturePath, List<Double> bitmapSize, String name, Integer origin) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 3D triangle node
     */
    public static moe.tochi.osbtk.model.Node3d createTriangle(Triangle3dCreateOptions options) throws ApiException {
        return api().createTriangle(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param input The 3D scene.
     *
     * @return Baked command spans
     */
    public static moe.tochi.osbtk.model.BakedStoryboard generate(moe.tochi.osbtk.model.Scene3d input) throws ApiException {
        return generate(Scene3dGenerateOptions.builder().input(input).build());
    }

    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @return Baked command spans
     */
    public static moe.tochi.osbtk.model.BakedStoryboard generate(Scene3dGenerateOptions options) throws ApiException {
        return api().generate(new Scene3dGenerateRequest()
            .input(options.input));
    }

    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public static moe.tochi.osbtk.model.Scene3dTimeRangeResult timeRange(moe.tochi.osbtk.model.Scene3d scene) throws ApiException {
        return timeRange(Scene3dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public static moe.tochi.osbtk.model.Scene3dTimeRangeResult timeRange(Scene3dTimeRangeOptions options) throws ApiException {
        return api().timeRange(new Scene3dTimeRangeRequest()
            .scene(options.scene));
    }
}
