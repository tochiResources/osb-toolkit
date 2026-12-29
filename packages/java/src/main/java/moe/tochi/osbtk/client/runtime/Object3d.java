package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.Object3dAPI;
import java.util.List;

/**
 * The abstract OsbClient `Object3d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class Object3d extends moe.tochi.osbtk.client.base.runtime.Object3d implements AutoCloseable {
    /**
     * Creates a new `Object3d` client bound to a live native runtime.
     */
    public Object3d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Object3d` client bound to a runtime value.
     */
    public Object3d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Object3d` client using the given options.
     */
    public Object3d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `Object3d` client bound to a runtime value using the given options.
     */
    public Object3d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private Object3d(ClientLease lease, Object value) {
        this(lease.apiClient(), new Object3dAPI(lease.apiClient()), lease, value);
    }

    Object3d(ApiClient configuration, Object3dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a Object3d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Object3d client
     */
    public static Object3d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a Object3d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the Object3d client
     */
    public static Object3d createClient(ApiClient apiClient, Object value) {
        return new Object3dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `Object3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Object3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Object3d;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Node3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node3d.createClient(clientConfiguration, value);
        }
        if ("Object3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Object3d.createClient(clientConfiguration, value);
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

class Object3dImpl extends Object3d {
    Object3dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new Object3dAPI(lease.apiClient()), lease, value);
    }
}
