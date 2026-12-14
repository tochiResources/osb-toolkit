package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.Scene3dAddChildRequest;
import moe.tochi.osbtk.model.Scene3dCreateSpriteRequest;
import moe.tochi.osbtk.model.Scene3dGenerateRequest;
import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.model.Scene3dTimeRangeRequest;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import moe.tochi.osbtk.client.Scene3dAddChildOptions;
import moe.tochi.osbtk.client.Scene3dCreateSpriteOptions;
import moe.tochi.osbtk.client.Scene3dGenerateOptions;
import moe.tochi.osbtk.client.Scene3dTimeRangeOptions;
import java.util.List;

/**
 * The clean `Scene3d` client.
 */
public final class Scene3d {
    private final Scene3dAPI api;

    public Scene3d(Scene3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Scene3d;
    }

    /**
     * A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @param child The node to append.
     * @param scene The scene to update.
     *
     * @return The updated scene
     */
    public Scene3dInput addChild(Node3dInput child, Scene3dInput scene) throws ApiException {
        return addChild(Scene3dAddChildOptions.builder().child(child).scene(scene).build());
    }

    /**
     * A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @param options A `Scene3d.addChild` request: append a node to a scene's root list.
     *
     * @return The updated scene
     */
    public Scene3dInput addChild(Scene3dAddChildOptions options) throws ApiException {
        return api.addChild(new Scene3dAddChildRequest()
            .child(options.child)
            .scene(options.scene));
    }

    /**
     * Calls the Scene3d.createNode bridge operation.
     *
     * @return A new 3D node
     */
    public Node3dInput createNode() throws ApiException {
        return api.createNode();
    }

    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     *
     * @return A new 3D sprite node
     */
    public Node3dInput createSprite(String texturePath) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).build());
    }

    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 3D sprite node
     */
    public Node3dInput createSprite(String texturePath, Boolean additive) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return A new 3D sprite node
     */
    public Node3dInput createSprite(String texturePath, Boolean additive, Integer origin) throws ApiException {
        return createSprite(Scene3dCreateSpriteOptions.builder().texturePath(texturePath).additive(additive).origin(origin).build());
    }

    /**
     * A `Scene3d.createSprite` request: a sprite node.
     *
     * @param options A `Scene3d.createSprite` request: a sprite node.
     *
     * @return A new 3D sprite node
     */
    public Node3dInput createSprite(Scene3dCreateSpriteOptions options) throws ApiException {
        return api.createSprite(new Scene3dCreateSpriteRequest()
            .additive(options.additive)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param input The 3D scene.
     *
     * @return Baked command spans
     */
    public BakedStoryboard generate(Scene3dInput input) throws ApiException {
        return generate(Scene3dGenerateOptions.builder().input(input).build());
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @return Baked command spans
     */
    public BakedStoryboard generate(Scene3dGenerateOptions options) throws ApiException {
        return api.generate(new Scene3dGenerateRequest()
            .input(options.input));
    }

    /**
     * A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @param scene The scene to inspect.
     *
     * @return The scene's keyframed span
     */
    public Scene3dTimeRangeResult timeRange(Scene3dInput scene) throws ApiException {
        return timeRange(Scene3dTimeRangeOptions.builder().scene(scene).build());
    }

    /**
     * A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @param options A `Scene3d.timeRange` request: read a scene's keyframed span.
     *
     * @return The scene's keyframed span
     */
    public Scene3dTimeRangeResult timeRange(Scene3dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Scene3dTimeRangeRequest()
            .scene(options.scene));
    }
}
