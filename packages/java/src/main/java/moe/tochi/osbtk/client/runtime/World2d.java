package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.World2dAPI;
import java.util.List;

/**
 * The abstract OsbClient `World2d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class World2d extends moe.tochi.osbtk.client.base.runtime.World2d implements AutoCloseable {
    /**
     * Creates a new `World2d` client bound to a live native runtime.
     */
    public World2d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `World2d` client bound to a runtime value.
     */
    public World2d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `World2d` client using the given options.
     */
    public World2d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `World2d` client bound to a runtime value using the given options.
     */
    public World2d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private World2d(ClientLease lease, Object value) {
        this(lease.apiClient(), new World2dAPI(lease.apiClient()), lease, value);
    }

    World2d(ApiClient configuration, World2dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a World2d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the World2d client
     */
    public static World2d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a World2d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the World2d client
     */
    public static World2d createClient(ApiClient apiClient, Object value) {
        return new World2dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `World2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `World2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.World2d;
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
        if ("World".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.World.createClient(clientConfiguration, value);
        }
        if ("World2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.World2d.createClient(clientConfiguration, value);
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

class World2dImpl extends World2d {
    World2dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new World2dAPI(lease.apiClient()), lease, value);
    }
}
