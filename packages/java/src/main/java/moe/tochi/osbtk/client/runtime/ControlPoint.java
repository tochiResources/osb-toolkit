package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.ControlPointAPI;
import java.util.List;

/**
 * The abstract OsbClient `ControlPoint` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class ControlPoint extends moe.tochi.osbtk.client.base.runtime.ControlPoint implements AutoCloseable {
    /**
     * Creates a new `ControlPoint` client bound to a live native runtime.
     */
    public ControlPoint() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `ControlPoint` client bound to a runtime value.
     */
    public ControlPoint(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `ControlPoint` client using the given options.
     */
    public ControlPoint(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `ControlPoint` client bound to a runtime value using the given options.
     */
    public ControlPoint(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private ControlPoint(ClientLease lease, Object value) {
        this(lease.apiClient(), new ControlPointAPI(lease.apiClient()), lease, value);
    }

    ControlPoint(ApiClient configuration, ControlPointAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a ControlPoint client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the ControlPoint client
     */
    public static ControlPoint createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a ControlPoint client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the ControlPoint client
     */
    public static ControlPoint createClient(ApiClient apiClient, Object value) {
        return new ControlPointImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `ControlPoint` client.
     *
     * @param value the value to test
     * @return true when the value is a `ControlPoint` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.ControlPoint;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("ControlPoint".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.ControlPoint.createClient(clientConfiguration, value);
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

class ControlPointImpl extends ControlPoint {
    ControlPointImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new ControlPointAPI(lease.apiClient()), lease, value);
    }
}
