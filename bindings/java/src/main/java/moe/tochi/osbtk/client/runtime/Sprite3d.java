package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Sprite3dAPI;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.Sprite3dCreateRequest;
import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Sprite3d` client.
 */
public final class Sprite3d {
    private final Sprite3dAPI api;

    /**
     * Creates a Sprite3d OsbClient.
     *
     * @param api the Sprite3d API
     */
    public Sprite3d(Sprite3dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Sprite3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sprite3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Sprite3d;
    }

    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath) throws ApiException {
        return create(Sprite3dCreateOptions.builder().texturePath(texturePath).build());
    }

    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath, Boolean additive) throws ApiException {
        return create(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).build());
    }

    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param texturePath The sprite texture path.
     * @param additive Whether the sprite composites additively.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String texturePath, Boolean additive, Integer origin) throws ApiException {
        return create(Sprite3dCreateOptions.builder().texturePath(texturePath).additive(additive).origin(origin).build());
    }

    /**
     * Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @param options Create a 3D sprite node with a texture path, origin and optional additive flag.
     *
     * @return A new 3D sprite node
     */
    public moe.tochi.osbtk.model.Node3dInput create(Sprite3dCreateOptions options) throws ApiException {
        return api.create(new Sprite3dCreateRequest()
            .additive(options.additive)
            .origin(options.origin)
            .texturePath(options.texturePath));
    }
}
