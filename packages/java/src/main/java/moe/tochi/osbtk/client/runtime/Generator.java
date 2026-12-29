package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.GeneratorAPI;
import java.util.List;

/**
 * The OsbClient `Generator` client. This is the only runtime client initialized explicitly. Remember to call `close()` after use to release its native runtime.
 */
public class Generator extends moe.tochi.osbtk.client.base.runtime.Generator implements AutoCloseable {
    /**
     * Creates a new `Generator` client bound to a live native runtime. Remember to close or dispose this generator after use when you initialize it explicitly.
     */
    public Generator() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Generator` client with the given storyboard resolution. Remember to close or dispose this generator after use when you initialize it explicitly.
     */
    public Generator(double width, double height) {
        this(GeneratorOptions.builder().width(width).height(height).build());
    }

    /**
     * Creates a new `Generator` client with the given storyboard width and the default height. Remember to close or dispose this generator after use when you initialize it explicitly.
     */
    public Generator(double width) {
        this(width, 480.0);
    }

    /**
     * Creates a new `Generator` client using the given options. Remember to close or dispose this generator after use when you initialize it explicitly.
     */
    public Generator(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem));
    }

    private Generator(ClientLease lease) {
        super(lease.apiClient(), new GeneratorAPI(lease.apiClient()));
        initializeClient(lease);
    }

    /**
     * Whether `value` is a `Generator` client.
     *
     * @param value the value to test
     * @return true when the value is a `Generator` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Generator;
    }

    /**
     * Creates the public layer client for a layer handle.
     *
     * @param handle the layer handle
     * @return the public layer client
     */
    @Override
    protected Layer createLayerClient(int handle) {
        return Layer.createClient(clientConfiguration, handle);
    }

    /**
     * Creates the public group client for a layer handle.
     *
     * @param handle the group handle
     * @return the public group client
     */
    @Override
    protected Group createGroupClient(int handle) {
        return Group.createClient(clientConfiguration, handle);
    }

    /**
     * Creates the public sprite client for a layer/sprite handle pair.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    @Override
    protected Sprite createSpriteClient(int layer, int sprite) {
        return Sprite.createClient(clientConfiguration, layer, sprite);
    }

    /**
     * Creates the public audio client sharing this generator runtime.
     *
     * @return the bound audio client
     */
    @Override
    protected Audio createAudioClient() {
        return Audio.createClient(clientConfiguration);
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Animation2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Animation2d.createClient(clientConfiguration, value);
        }
        if ("Animation3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Animation3d.createClient(clientConfiguration, value);
        }
        if ("Beatmap".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Beatmap.createClient(clientConfiguration, value);
        }
        if ("Camera2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Camera2d.createClient(clientConfiguration, value);
        }
        if ("Camera3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Camera3d.createClient(clientConfiguration, value);
        }
        if ("ControlPoint".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.ControlPoint.createClient(clientConfiguration, value);
        }
        if ("EffectLayer2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.EffectLayer2d.createClient(clientConfiguration, value);
        }
        if ("EffectLayer3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.EffectLayer3d.createClient(clientConfiguration, value);
        }
        if ("Layer2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Layer2d.createClient(clientConfiguration, value);
        }
        if ("Layer3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Layer3d.createClient(clientConfiguration, value);
        }
        if ("Line2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Line2d.createClient(clientConfiguration, value);
        }
        if ("Line3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Line3d.createClient(clientConfiguration, value);
        }
        if ("Mesh2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Mesh2d.createClient(clientConfiguration, value);
        }
        if ("Mesh3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Mesh3d.createClient(clientConfiguration, value);
        }
        if ("Node2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node2d.createClient(clientConfiguration, value);
        }
        if ("Node3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node3d.createClient(clientConfiguration, value);
        }
        if ("Object2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Object2d.createClient(clientConfiguration, value);
        }
        if ("Object3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Object3d.createClient(clientConfiguration, value);
        }
        if ("Scene2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Scene2d.createClient(clientConfiguration, value);
        }
        if ("Scene3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Scene3d.createClient(clientConfiguration, value);
        }
        if ("Sprite2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Sprite2d.createClient(clientConfiguration, value);
        }
        if ("Sprite3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Sprite3d.createClient(clientConfiguration, value);
        }
        if ("StoryboardObjectGenerator".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.StoryboardObjectGenerator.createClient(clientConfiguration, value);
        }
        if ("StoryboardObjectScene2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.StoryboardObjectScene2d.createClient(clientConfiguration, value);
        }
        if ("StoryboardObjectScene3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.StoryboardObjectScene3d.createClient(clientConfiguration, value);
        }
        if ("Triangle2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Triangle2d.createClient(clientConfiguration, value);
        }
        if ("Triangle3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Triangle3d.createClient(clientConfiguration, value);
        }
        if ("World".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.World.createClient(clientConfiguration, value);
        }
        if ("World2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.World2d.createClient(clientConfiguration, value);
        }
        if ("World3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.World3d.createClient(clientConfiguration, value);
        }
        throw new IllegalArgumentException("Unknown runtime value client: " + tag);
    }

    /** Wraps a scene camera lookup result as its public client. */
    @Override
    protected Object cameraValueClient(Object rawValue) {
        if (rawValue == null) {
            return null;
        }
        moe.tochi.osbtk.model.SceneCameraValue value = (moe.tochi.osbtk.model.SceneCameraValue) rawValue;
        if (value.getCamera2d() != null) {
            return Camera2d.createClient(clientConfiguration, value.getCamera2d());
        }
        return Camera3d.createClient(clientConfiguration, value.getCamera3d());
    }

    /**
     * Creates a Sprite client bound to a layer/sprite handle pair on this runtime.
     *
     * @param layer the layer handle
     * @param sprite the sprite handle
     * @return the public sprite client
     */
    public Sprite sprite(int layer, int sprite) {
        return Sprite.createClient(clientConfiguration, layer, sprite);
    }

}
