package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.EffectLayer3dAPI;
import java.util.List;

/**
 * The abstract OsbClient `EffectLayer3d` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class EffectLayer3d extends moe.tochi.osbtk.client.base.runtime.EffectLayer3d implements AutoCloseable {
    /**
     * Creates a new `EffectLayer3d` client bound to a live native runtime.
     */
    public EffectLayer3d() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `EffectLayer3d` client bound to a runtime value.
     */
    public EffectLayer3d(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `EffectLayer3d` client using the given options.
     */
    public EffectLayer3d(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `EffectLayer3d` client bound to a runtime value using the given options.
     */
    public EffectLayer3d(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private EffectLayer3d(ClientLease lease, Object value) {
        this(lease.apiClient(), new EffectLayer3dAPI(lease.apiClient()), lease, value);
    }

    EffectLayer3d(ApiClient configuration, EffectLayer3dAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a EffectLayer3d client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the EffectLayer3d client
     */
    public static EffectLayer3d createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a EffectLayer3d client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the EffectLayer3d client
     */
    public static EffectLayer3d createClient(ApiClient apiClient, Object value) {
        return new EffectLayer3dImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `EffectLayer3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `EffectLayer3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.EffectLayer3d;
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
        if ("EffectLayer3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.EffectLayer3d.createClient(clientConfiguration, value);
        }
        if ("Line3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Line3d.createClient(clientConfiguration, value);
        }
        if ("Mesh3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Mesh3d.createClient(clientConfiguration, value);
        }
        if ("Node3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Node3d.createClient(clientConfiguration, value);
        }
        if ("Sprite3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Sprite3d.createClient(clientConfiguration, value);
        }
        if ("Triangle3d".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Triangle3d.createClient(clientConfiguration, value);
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

class EffectLayer3dImpl extends EffectLayer3d {
    EffectLayer3dImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new EffectLayer3dAPI(lease.apiClient()), lease, value);
    }
}
