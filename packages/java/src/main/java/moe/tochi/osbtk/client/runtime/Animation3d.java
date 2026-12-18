package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.Animation3dAPI;
import java.util.List;

/**
 * The abstract OsbClient `Animation3d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class Animation3d extends moe.tochi.osbtk.client.base.runtime.Animation3d implements AutoCloseable {
    /**
     * Creates a new `Animation3d` client bound to a live native runtime.
     */
    public Animation3d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Animation3d` client bound to a runtime value.
     */
    public Animation3d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Animation3d` client using the given options.
     */
    public Animation3d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `Animation3d` client bound to a runtime value using the given options.
     */
    public Animation3d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private Animation3d(ClientLease lease, Object value) {
        this(lease.apiClient(), new Animation3dAPI(lease.apiClient()), lease, value);
    }

    Animation3d(ApiClient configuration, Animation3dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a Animation3d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Animation3d client
     */
    public static Animation3d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a Animation3d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the Animation3d client
     */
    public static Animation3d createClient(ApiClient apiClient, Object value) {
        return new Animation3dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `Animation3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Animation3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Animation3d;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Animation3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Animation3d.createClient(clientConfiguration, value);
        }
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

class Animation3dImpl extends Animation3d {
    Animation3dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new Animation3dAPI(lease.apiClient()), lease, value);
    }
}
