package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3dCreateRequest;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Camera3dKind;
import moe.tochi.osbtk.model.Line3dCreateRequest;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene3dAddChildRequest;
import moe.tochi.osbtk.model.Scene3dCreateSpriteRequest;
import moe.tochi.osbtk.model.Scene3dGenerateRequest;
import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.model.Scene3dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import moe.tochi.osbtk.model.Triangle3dCreateRequest;
import moe.tochi.osbtk.client.Camera3dCreateOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Scene3dAddChildOptions;
import moe.tochi.osbtk.client.Scene3dCreateSpriteOptions;
import moe.tochi.osbtk.client.Scene3dGenerateOptions;
import moe.tochi.osbtk.client.Scene3dTimeRangeOptions;
import moe.tochi.osbtk.client.Triangle3dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Scene3d` client.
 */
public final class Scene3d {
    private final Scene3dAPI api;

    /**
     * Creates a Scene3d OsbClient.
     *
     * @param api the Scene3d API
     */
    public Scene3d(Scene3dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Scene3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Scene3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Scene3d;
    }

    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene3dInput addChild(Node3dInput child, Scene3dInput scene) throws ApiException {
        return addChild(Scene3dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * Append a child node to a 3D scene and return the updated scene.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene3dInput addChild(Scene3dAddChildOptions options) throws ApiException {
        return api.addChild(new Scene3dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput createCamera() throws ApiException {
        return createCamera(Camera3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param kind The camera projection (default perspective).
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput createCamera(Camera3dKind kind) throws ApiException {
        return createCamera(Camera3dCreateOptions.builder().kind(kind).build());
    }

    /**
     * Create an empty 3D camera value of the requested kind.
     *
     * @param options Create an empty 3D camera value of the requested kind.
     *
     * @return A new 3D camera value
     */
    public moe.tochi.osbtk.model.Camera3dInput createCamera(Camera3dCreateOptions options) throws ApiException {
        return api.createCamera(new Camera3dCreateRequest()
            .kind(options.kind));
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath) throws ApiException {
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
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createLine(Line3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 3D line node for a scene with optional thickness and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @return A new 3D line node
     */
    public moe.tochi.osbtk.model.Node3dInput createLine(Line3dCreateOptions options) throws ApiException {
        return api.createLine(new Line3dCreateRequest()
            .bitmapSize(options.bitmapSize)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh() throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(String name) throws ApiException {
        return createMesh(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node for a scene with optional texture and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput createMesh(Mesh3dCreateOptions options) throws ApiException {
        return api.createMesh(new Mesh3dCreateRequest()
            .name(options.name));
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @return A new 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput createNode() throws ApiException {
        return createNode(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return A new 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput createNode(OsbLayer layer) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @return A new 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node for a scene with optional layer and name.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return A new 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput createNode(Node3dCreateOptions options) throws ApiException {
        return api.createNode(new Node3dCreateRequest()
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput createSprite(String texturePath) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput createSprite(String texturePath, Boolean additive, Integer origin) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).additive(additive).origin(origin).build());
    }

    /**
     * Create a 3D sprite node for a scene with a texture path and optional origin.
     *
     * @param options A `Scene3d.createSprite` request: a sprite node.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput createSprite(Scene3dCreateSpriteOptions options) throws ApiException {
        return api.createSprite(new Scene3dCreateSpriteRequest()
            .additive(options.additive)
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
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath) throws ApiException {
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
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath, List<Double> bitmapSize) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param texturePath The triangle texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param origin The triangle anchor origin id (`0..8`).
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(String texturePath, List<Double> bitmapSize, Integer origin) throws ApiException {
        return createTriangle(Triangle3dCreateOptions.builder().texturePath(texturePath).bitmapSize(bitmapSize).origin(origin).build());
    }

    /**
     * Create a 3D triangle node for a scene with a texture path and optional origin.
     *
     * @param options Create a 3D triangle node with optional texture, origin and bitmap size.
     *
     * @return A new 3D triangle node
     */
    public moe.tochi.osbtk.model.Node3dInput createTriangle(Triangle3dCreateOptions options) throws ApiException {
        return api.createTriangle(new Triangle3dCreateRequest()
            .bitmapSize(options.bitmapSize)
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
    public moe.tochi.osbtk.model.BakedStoryboard generate(Scene3dInput input) throws ApiException {
        return generate(Scene3dGenerateOptions.builder().input(input).build());
    }

    /**
     * Bake a 3D scene into a storyboard model with resolved command spans.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @return Baked command spans
     */
    public moe.tochi.osbtk.model.BakedStoryboard generate(Scene3dGenerateOptions options) throws ApiException {
        return api.generate(new Scene3dGenerateRequest()
            .input(options.input));
    }

    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene3dTimeRangeResult timeRange(Scene3dInput scene) throws ApiException {
        return timeRange(Scene3dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * Return the 3D scene's keyframed time span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene3dTimeRangeResult timeRange(Scene3dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Scene3dTimeRangeRequest()
            .scene(options.scene));
    }
}
