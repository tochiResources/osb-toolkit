package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.StoryboardObjectGeneratorAPI;
import java.util.List;

/**
 * The abstract OsbClient `StoryboardObjectGenerator` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class StoryboardObjectGenerator extends moe.tochi.osbtk.client.base.runtime.StoryboardObjectGenerator implements AutoCloseable {
    /**
     * Creates a new `StoryboardObjectGenerator` client bound to a live native runtime.
     */
    public StoryboardObjectGenerator() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `StoryboardObjectGenerator` client bound to a runtime value.
     */
    public StoryboardObjectGenerator(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `StoryboardObjectGenerator` client using the given options.
     */
    public StoryboardObjectGenerator(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `StoryboardObjectGenerator` client bound to a runtime value using the given options.
     */
    public StoryboardObjectGenerator(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private StoryboardObjectGenerator(ClientLease lease, Object value) {
        this(lease.apiClient(), new StoryboardObjectGeneratorAPI(lease.apiClient()), lease, value);
    }

    StoryboardObjectGenerator(ApiClient configuration, StoryboardObjectGeneratorAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a StoryboardObjectGenerator client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the StoryboardObjectGenerator client
     */
    public static StoryboardObjectGenerator createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a StoryboardObjectGenerator client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the StoryboardObjectGenerator client
     */
    public static StoryboardObjectGenerator createClient(ApiClient apiClient, Object value) {
        return new StoryboardObjectGeneratorImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `StoryboardObjectGenerator` client.
     *
     * @param value the value to test
     * @return true when the value is a `StoryboardObjectGenerator` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.StoryboardObjectGenerator;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /**
     * Creates the public effect-layer client for a layer handle.
     *
     * @param handle the layer handle
     * @return the public effect-layer client
     */
    @Override
    protected EffectLayer createEffectLayerClient(int handle) {
        return EffectLayer.createClient(clientConfiguration, handle);
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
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
        if ("StoryboardObjectGenerator".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.StoryboardObjectGenerator.createClient(clientConfiguration, value);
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

}

class StoryboardObjectGeneratorImpl extends StoryboardObjectGenerator {
    StoryboardObjectGeneratorImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new StoryboardObjectGeneratorAPI(lease.apiClient()), lease, value);
    }
}
