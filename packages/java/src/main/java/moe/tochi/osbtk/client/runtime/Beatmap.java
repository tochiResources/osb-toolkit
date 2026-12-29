package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.client.GeneratorOptions;
import moe.tochi.osbtk.api.BeatmapAPI;
import java.util.List;

/**
 * The abstract OsbClient `Beatmap` client. Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
public class Beatmap extends moe.tochi.osbtk.client.base.runtime.Beatmap implements AutoCloseable {
    /**
     * Creates a new `Beatmap` client bound to a live native runtime.
     */
    public Beatmap() {
        this(GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Beatmap` client bound to a runtime value.
     */
    public Beatmap(Object value) {
        this(value, GeneratorOptions.builder().build());
    }

    /**
     * Creates a new `Beatmap` client using the given options.
     */
    public Beatmap(GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), (Object) null);
    }

    /**
     * Creates a new `Beatmap` client bound to a runtime value using the given options.
     */
    public Beatmap(Object value, GeneratorOptions options) {
        this(ClientSessions.runtime(
                java.util.Objects.requireNonNull(options, "options").configuration,
                options.width != null ? options.width : 640.0,
                options.height != null ? options.height : 480.0,
                options.filesystem), value);
    }

    private Beatmap(ClientLease lease, Object value) {
        this(lease.apiClient(), new BeatmapAPI(lease.apiClient()), lease, value);
    }

    Beatmap(ApiClient configuration, BeatmapAPI api, ClientLease lease, Object value) {
        super(configuration, api, value);
        initializeClient(lease);
    }

    /**
     * Creates a Beatmap client on a live runtime session.
     *
     * @param apiClient the API client
     * @return the Beatmap client
     */
    public static Beatmap createClient(ApiClient apiClient) {
        return createClient(apiClient, null);
    }

    /**
     * Creates a Beatmap client bound to a runtime value.
     *
     * @param apiClient the API client
     * @param value the bound runtime value
     * @return the Beatmap client
     */
    public static Beatmap createClient(ApiClient apiClient, Object value) {
        return new BeatmapImpl(ClientSessions.runtime(apiClient, 640.0, 480.0), value);
    }

    /**
     * Whether `value` is a `Beatmap` client.
     *
     * @param value the value to test
     * @return true when the value is a `Beatmap` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof moe.tochi.osbtk.client.base.runtime.Beatmap;
    }

    /** Returns the bound runtime value model. */
    public Object value() {
        return value;
    }

    /** Wraps a runtime value factory result as its public client. */
    @Override
    protected Object createValueClient(String tag, Object value) {
        if ("Beatmap".equals(tag)) {
            return moe.tochi.osbtk.client.runtime.Beatmap.createClient(clientConfiguration, value);
        }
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

class BeatmapImpl extends Beatmap {
    BeatmapImpl(ClientLease lease, Object value) {
        super(lease.apiClient(), new BeatmapAPI(lease.apiClient()), lease, value);
    }
}
