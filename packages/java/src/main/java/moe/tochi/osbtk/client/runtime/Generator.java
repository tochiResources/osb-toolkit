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
        return value instanceof Generator;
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
