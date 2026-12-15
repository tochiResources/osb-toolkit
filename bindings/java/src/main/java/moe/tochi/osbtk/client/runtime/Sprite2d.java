package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Sprite2dAPI;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dCreateSpriteRequest;
import moe.tochi.osbtk.client.Scene2dCreateSpriteOptions;
import java.util.List;

/**
 * The OsbClient `Sprite2d` client.
 */
public final class Sprite2d {
    private final Sprite2dAPI api;

    /**
     * Creates a Sprite2d OsbClient.
     *
     * @param api the Sprite2d API
     */
    public Sprite2d(Sprite2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Sprite2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sprite2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Sprite2d;
    }

    /**
     * Create a 2D sprite node with a texture path, origin and optional position.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     *
     * @return A new 2D sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput create(OsbOrigin origin, String texturePath) throws ApiException {
        return create(Scene2dCreateSpriteOptions.builder().origin(origin).texturePath(texturePath).build());
    }

    /**
     * Create a 2D sprite node with a texture path, origin and optional position.
     *
     * @param origin The sprite anchor origin.
     * @param texturePath The texture path (relative to the mapset).
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 2D sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput create(OsbOrigin origin, String texturePath, Boolean additive) throws ApiException {
        return create(Scene2dCreateSpriteOptions.builder().origin(origin).texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 2D sprite node with a texture path, origin and optional position.
     *
     * @param options A `Scene2d.createSprite` request: a sprite leaf.
     *
     * @return A new 2D sprite node
     */
    public moe.tochi.osbtk.model.Node2dInput create(Scene2dCreateSpriteOptions options) throws ApiException {
        return api.create(new Scene2dCreateSpriteRequest()
            .additive(options.additive)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
