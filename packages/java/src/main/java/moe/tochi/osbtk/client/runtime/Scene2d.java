package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.Scene2dAPI;
import java.util.List;

/**
 * The abstract OsbClient `Scene2d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class Scene2d extends moe.tochi.osbtk.client.base.runtime.Scene2d implements AutoCloseable {
    /**
     * Creates a new `Scene2d` client bound to a live native runtime.
     */
    public Scene2d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Scene2d` client bound to a runtime value.
     */
    public Scene2d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Scene2d` client using the given options.
     */
    public Scene2d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `Scene2d` client bound to a runtime value using the given options.
     */
    public Scene2d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private Scene2d(ClientLease lease, Object value) {
        this(lease.apiClient(), new Scene2dAPI(lease.apiClient()), lease, value);
    }

    Scene2d(ApiClient configuration, Scene2dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a Scene2d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Scene2d client
     */
    public static Scene2d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a Scene2d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the Scene2d client
     */
    public static Scene2d createClient(ApiClient apiClient, Object value) {
        return new Scene2dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `Scene2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Scene2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Scene2d;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Animation2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Animation2d.createClient(clientConfiguration, value);
        }
        if ("Camera2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Camera2d.createClient(clientConfiguration, value);
        }
        if ("Camera3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Camera3d.createClient(clientConfiguration, value);
        }
        if ("Line2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Line2d.createClient(clientConfiguration, value);
        }
        if ("Mesh2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Mesh2d.createClient(clientConfiguration, value);
        }
        if ("Node2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node2d.createClient(clientConfiguration, value);
        }
        if ("Object2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Object2d.createClient(clientConfiguration, value);
        }
        if ("Scene2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Scene2d.createClient(clientConfiguration, value);
        }
        if ("Sprite2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Sprite2d.createClient(clientConfiguration, value);
        }
        if ("Triangle2d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Triangle2d.createClient(clientConfiguration, value);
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

class Scene2dImpl extends Scene2d {
    Scene2dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new Scene2dAPI(lease.apiClient()), lease, value);
    }
}
