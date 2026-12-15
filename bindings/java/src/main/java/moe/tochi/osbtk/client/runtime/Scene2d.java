package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dAddChildRequest;
import moe.tochi.osbtk.model.Scene2dCreateNodeRequest;
import moe.tochi.osbtk.model.Scene2dCreateSpriteRequest;
import moe.tochi.osbtk.model.Scene2dGenerateRequest;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.Scene2dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.Scene2dAddChildOptions;
import moe.tochi.osbtk.client.Scene2dCreateNodeOptions;
import moe.tochi.osbtk.client.Scene2dCreateSpriteOptions;
import moe.tochi.osbtk.client.Scene2dGenerateOptions;
import moe.tochi.osbtk.client.Scene2dTimeRangeOptions;
import java.util.List;

/**
 * The OsbClient `Scene2d` client.
 */
public final class Scene2d {
    private final Scene2dAPI api;

    /**
     * Creates a Scene2d OsbClient.
     *
     * @param api the Scene2d API
     */
    public Scene2d(Scene2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Scene2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Scene2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Scene2d;
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene2dInput addChild(Node2dInput child, Scene2dInput scene) throws ApiException {
        return addChild(Scene2dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * Append a child node to a 2D scene and return the updated scene.
     *
     * @param options A `Scene2d.addChild` request: append a node to a scene's root.
     *
     * @return The updated scene
     */
    public moe.tochi.osbtk.model.Scene2dInput addChild(Scene2dAddChildOptions options) throws ApiException {
        return api.addChild(new Scene2dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Create an empty 2D camera value for a 2D scene.
     *
     * @return A new 2D camera value
     */
    public moe.tochi.osbtk.model.Camera2dInput createCamera() throws ApiException {
        return api.createCamera();
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode() throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(OsbLayer layer) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(OsbLayer layer, String name) throws ApiException {
        return createNode(Scene2dCreateNodeOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create a 2D group node for a scene with an optional layer and name.
     *
     * @param options A `Scene2d.createNode` request: an empty group node.
     *
     * @return A new group node
     */
    public moe.tochi.osbtk.model.Node2dInput createNode(Scene2dCreateNodeOptions options) throws ApiException {
        return api.createNode(new Scene2dCreateNodeRequest()
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * Create a 2D sprite node for a scene with a texture path, origin and optional position.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     *
     * @return A new sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput createSprite(OsbOrigin origin, String texturePath) throws ApiException {
        return createSprite(Scene2dCreateSpriteOptions.builder().origin(origin).texturePath(texturePath).build());
    }

    /**
     * Create a 2D sprite node for a scene with a texture path, origin and optional position.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     * @param additive Whether the sprite composites additively.
     *
     * @return A new sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput createSprite(OsbOrigin origin, String texturePath, Boolean additive) throws ApiException {
        return createSprite(Scene2dCreateSpriteOptions.builder().origin(origin).texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 2D sprite node for a scene with a texture path, origin and optional position.
     *
     * @param options A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @return A new sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput createSprite(Scene2dCreateSpriteOptions options) throws ApiException {
        return api.createSprite(new Scene2dCreateSpriteRequest()
            .additive(options.additive)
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
    public moe.tochi.osbtk.model.Storyboard generate(Scene2dInput input) throws ApiException {
        return generate(Scene2dGenerateOptions.builder().input(input).build());
    }

    /**
     * Bake a 2D scene of animated nodes into a storyboard model.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public moe.tochi.osbtk.model.Storyboard generate(Scene2dGenerateOptions options) throws ApiException {
        return api.generate(new Scene2dGenerateRequest()
            .input(options.input));
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(Scene2dInput scene) throws ApiException {
        return timeRange(Scene2dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * Return the 2D scene's keyframed time span.
     *
     * @param options A `Scene2d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public moe.tochi.osbtk.model.Scene2dTimeRangeResult timeRange(Scene2dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Scene2dTimeRangeRequest()
            .scene(options.scene));
    }
}
