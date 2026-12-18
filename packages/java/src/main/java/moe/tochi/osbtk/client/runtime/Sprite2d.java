package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.Sprite2dAPI;
import java.util.List;

/**
 * The abstract OsbClient `Sprite2d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class Sprite2d extends moe.tochi.osbtk.client.base.runtime.Sprite2d implements AutoCloseable {
    /**
     * Creates a new `Sprite2d` client bound to a live native runtime.
     */
    public Sprite2d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Sprite2d` client bound to a runtime value.
     */
    public Sprite2d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Sprite2d` client using the given options.
     */
    public Sprite2d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `Sprite2d` client bound to a runtime value using the given options.
     */
    public Sprite2d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private Sprite2d(ClientLease lease, Object value) {
        this(lease.apiClient(), new Sprite2dAPI(lease.apiClient()), lease, value);
    }

    Sprite2d(ApiClient configuration, Sprite2dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a Sprite2d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Sprite2d client
     */
    public static Sprite2d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a Sprite2d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the Sprite2d client
     */
    public static Sprite2d createClient(ApiClient apiClient, Object value) {
        return new Sprite2dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `Sprite2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sprite2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Sprite2d;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Node2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node2d.createClient(clientConfiguration, value);
        }
        if ("Object2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Object2d.createClient(clientConfiguration, value);
        }
        if ("Sprite2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Sprite2d.createClient(clientConfiguration, value);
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

class Sprite2dImpl extends Sprite2d {
    Sprite2dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new Sprite2dAPI(lease.apiClient()), lease, value);
    }
}
