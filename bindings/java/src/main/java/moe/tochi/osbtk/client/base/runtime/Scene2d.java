package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.model.ActiveItemResult;
import moe.tochi.osbtk.model.Camera2d;
import moe.tochi.osbtk.model.Line2dCreateRequest;
import moe.tochi.osbtk.model.Mesh2dCreateRequest;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dActiveCameraRequest;
import moe.tochi.osbtk.model.Scene2dAddCameraRequest;
import moe.tochi.osbtk.model.Scene2dAddChildRequest;
import moe.tochi.osbtk.model.Scene2dAddTimelineRequest;
import moe.tochi.osbtk.model.Scene2dCreateNodeRequest;
import moe.tochi.osbtk.model.Scene2dGenerateRequest;
import moe.tochi.osbtk.model.Scene2dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.Sprite2dCreateRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimelineContext;
import moe.tochi.osbtk.model.Triangle2dCreateRequest;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Scene2dActiveCameraOptions;
import moe.tochi.osbtk.client.Scene2dAddCameraOptions;
import moe.tochi.osbtk.client.Scene2dAddChildOptions;
import moe.tochi.osbtk.client.Scene2dAddTimelineOptions;
import moe.tochi.osbtk.client.Scene2dCreateNodeOptions;
import moe.tochi.osbtk.client.Scene2dGenerateOptions;
import moe.tochi.osbtk.client.Scene2dTimeRangeOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Scene2d` base client.
 */
public class Scene2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Scene2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Scene2dAPI api() {
        return new Scene2dAPI(configuration());
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     *
     * @return The active 2D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.Scene2d scene) throws ApiException {
        return activeCamera(Scene2dActiveCameraOptions.builder().scene(scene).build());
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param scene The scene to inspect.
     * @param time The query time in milliseconds (any time when omitted).
     *
     * @return The active 2D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(moe.tochi.osbtk.model.Scene2d scene, Double time) throws ApiException {
        return activeCamera(Scene2dActiveCameraOptions.builder().scene(scene).time(time).build());
    }

    /**
     * Select a 2D scene's active camera: the active-command camera with the largest index.
     *
     * @param options Wire request for `Scene2d.activeCamera` with its payload fields.
     *
     * @return The active 2D scene camera selection
     */
    public static moe.tochi.osbtk.model.ActiveItemResult activeCamera(Scene2dActiveCameraOptions options) throws ApiException {
        return api().activeCamera(new Scene2dActiveCameraRequest()
            .scene(options.scene)
            .time(options.time));
    }

    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param camera The camera to add.
     * @param scene The scene to update.
     *
     * @return The scene with the camera added
     */
    public static moe.tochi.osbtk.model.Scene2d addCamera(Camera2d camera, moe.tochi.osbtk.model.Scene2d scene) throws ApiException {
        return addCamera(Scene2dAddCameraOptions.builder().camera(camera).scene(scene).build());
    }

    /**
     * Add a 2D camera node to a scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addCamera` with its payload fields.
     *
     * @return The scene with the camera added
     */
    public static moe.tochi.osbtk.model.Scene2d addCamera(Scene2dAddCameraOptions options) throws ApiException {
        return api().addCamera(new Scene2dAddCameraRequest()
            .camera(options.camera)
            .scene(options.scene));
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public static moe.tochi.osbtk.model.Scene2d addChild(Node2d child, moe.tochi.osbtk.model.Scene2d scene) throws ApiException {
        return addChild(Scene2dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @return The updated scene
     */
    public static moe.tochi.osbtk.model.Scene2d addChild(Scene2dAddChildOptions options) throws ApiException {
        return api().addChild(new Scene2dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param scene The scene to update.
     * @param timeline The timeline to add.
     *
     * @return The scene with the timeline added
     */
    public static moe.tochi.osbtk.model.Scene2d addTimeline(moe.tochi.osbtk.model.Scene2d scene, TimelineContext timeline) throws ApiException {
        return addTimeline(Scene2dAddTimelineOptions.builder().scene(scene).timeline(timeline).build());
    }

    /**
     * Add a timeline context to a 2D scene and return the updated scene.
     *
     * @param options Wire request for `Scene2d.addTimeline` with its payload fields.
     *
     * @return The scene with the timeline added
     */
    public static moe.tochi.osbtk.model.Scene2d addTimeline(Scene2dAddTimelineOptions options) throws ApiException {
        return api().addTimeline(new Scene2dAddTimelineRequest()
            .scene(options.scene)
            .timeline(options.timeline));
    }

    /**
     * Create an empty 2D camera value for a 2D scene.
     *
     * @return A new 2D camera value
     */
    public static moe.tochi.osbtk.model.Camera2d createCamera() throws ApiException {
        return api().createCamera();
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d createLine(String texturePath) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin.
     * @param name An optional line node name for generator lookups.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d createLine(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createLine(Line2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D line node value referencing a line texture.
     *
     * @param options Create a 2D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return A new 2D line node
     */
    public static moe.tochi.osbtk.model.Node2d createLine(Line2dCreateOptions options) throws ApiException {
        return api().createLine(new Line2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh() throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().build());
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh(List<Double> bitmapSize) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh(List<Double> bitmapSize, String name) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).build());
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh(List<Double> bitmapSize, String name, OsbOrigin origin) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).build());
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param bitmapSize The texture size used for scale conversion.
     * @param name A label for debugging.
     * @param origin The texture anchor origin.
     * @param texturePath The default texture path.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh(List<Double> bitmapSize, String name, OsbOrigin origin, String texturePath) throws ApiException {
        return createMesh(Mesh2dCreateOptions.builder().bitmapSize(bitmapSize).name(name).origin(origin).texturePath(texturePath).build());
    }

    /**
     * Create a 2D mesh node value with an optional texture, origin and bitmap size.
     *
     * @param options Create a 2D mesh node with optional texture, origin and bitmap size.
     *
     * @return A new 2D mesh node
     */
    public static moe.tochi.osbtk.model.Node2d createMesh(Mesh2dCreateOptions options) throws ApiException {
        return api().createMesh(new Mesh2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @return A new group node
     */
    public static moe.tochi.osbtk.model.Node2d createNode() throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return A new group node
     */
    public static moe.tochi.osbtk.model.Node2d createNode(OsbLayer layer) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return A new group node
     */
    public static moe.tochi.osbtk.model.Node2d createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @return A new group node
     */
    public static moe.tochi.osbtk.model.Node2d createNode(Scene2dCreateNodeOptions options) throws ApiException {
        return api().createNode(new Scene2dCreateNodeRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name));
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     *
     * @return A new 2D sprite node
     */
    public static moe.tochi.osbtk.model.Node2d createSprite(String texturePath) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 2D sprite node
     */
    public static moe.tochi.osbtk.model.Node2d createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     *
     * @return A new 2D sprite node
     */
    public static moe.tochi.osbtk.model.Node2d createSprite(String texturePath, Boolean additive, String name) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).name(name).build());
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param name An optional sprite node name for generator lookups.
     * @param origin The 2D anchor origin.
     *
     * @return A new 2D sprite node
     */
    public static moe.tochi.osbtk.model.Node2d createSprite(String texturePath, Boolean additive, String name, OsbOrigin origin) throws ApiException {
        return createSprite(Sprite2dCreateOptions.builder().texturePath(texturePath).additive(additive).name(name).origin(origin).build());
    }

    /**
     * Create a 2D sprite node value with a texture path, origin and optional name.
     *
     * @param options Create a 2D sprite node value.
     *
     * @return A new 2D sprite node
     */
    public static moe.tochi.osbtk.model.Node2d createSprite(Sprite2dCreateOptions options) throws ApiException {
        return api().createSprite(new Sprite2dCreateRequest()
            .additive(options.additive)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d createTriangle(String texturePath) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin.
     * @param name An optional triangle node name for generator lookups.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d createTriangle(String texturePath, List<Double> bitmapSize, OsbOrigin origin, String name) throws ApiException {
        return createTriangle(Triangle2dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).name(name).build());
    }

    /**
     * Create a 2D triangle node value referencing a triangle texture.
     *
     * @param options Create a 2D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 2D triangle node
     */
    public static moe.tochi.osbtk.model.Node2d createTriangle(Triangle2dCreateOptions options) throws ApiException {
        return api().createTriangle(new Triangle2dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .name(options.name)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param input The 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard generate(moe.tochi.osbtk.model.Scene2d input) throws ApiException {
        return generate(Scene2dGenerateOptions.builder().input(input).build());
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public static moe.tochi.osbtk.model.Storyboard generate(Scene2dGenerateOptions options) throws ApiException {
        return api().generate(new Scene2dGenerateRequest()
            .input(options.input));
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public static moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(moe.tochi.osbtk.model.Scene2d scene) throws ApiException {
        return timeRange(Scene2dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public static moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(Scene2dTimeRangeOptions options) throws ApiException {
        return api().timeRange(new Scene2dTimeRangeRequest()
            .scene(options.scene));
    }
}
