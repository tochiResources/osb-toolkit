package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.World3dAPI;
import java.util.List;

/**
 * The abstract OsbClient `World3d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class World3d extends moe.tochi.osbtk.client.base.runtime.World3d implements AutoCloseable {
    /**
     * Creates a new `World3d` client bound to a live native runtime.
     */
    public World3d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `World3d` client bound to a runtime value.
     */
    public World3d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `World3d` client using the given options.
     */
    public World3d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `World3d` client bound to a runtime value using the given options.
     */
    public World3d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private World3d(ClientLease lease, Object value) {
        this(lease.apiClient(), new World3dAPI(lease.apiClient()), lease, value);
    }

    World3d(ApiClient configuration, World3dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a World3d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the World3d client
     */
    public static World3d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a World3d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the World3d client
     */
    public static World3d createClient(ApiClient apiClient, Object value) {
        return new World3dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `World3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `World3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.World3d;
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

}

class World3dImpl extends World3d {
    World3dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new World3dAPI(lease.apiClient()), lease, value);
    }
}
