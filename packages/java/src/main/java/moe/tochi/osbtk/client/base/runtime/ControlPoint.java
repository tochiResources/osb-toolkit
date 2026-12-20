package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.model.ControlPointConfigureRequest;
import moe.tochi.osbtk.model.ControlPointValueRequest;
import moe.tochi.osbtk.client.ControlPointConfigureOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `ControlPoint` base client.
 */
public abstract class ControlPoint implements AutoCloseable {
    /** The bound runtime value model. */
    protected Object value;

    private final ControlPointAPI api;

    /**
     * Creates a ControlPoint base client.
     *
     * @param configuration the client configuration
     * @param api the ControlPoint API
     * @param value the bound runtime value model
     */
    protected ControlPoint(ApiClient configuration, ControlPointAPI api, Object value) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.value = value;
    }
    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /** Wraps a runtime value factory result as its public client. */
    protected Object createValueClient(String tag, Object value) {
        return value;
    }

    /** Wraps a scene camera lookup result as its public client. */
    protected Object cameraValueClient(Object value) {
        return value;
    }

    /** Coerces the bound runtime value model to a generated request property model. */
    protected static <T> T bindValue(Class<T> model, Object value) {
        if (value == null) {
            return null;
        }
        if (model.isInstance(value)) {
            return model.cast(value);
        }
        com.google.gson.Gson gson = moe.tochi.osbtk.JSON.getGson();
        com.google.gson.JsonObject source = gson.toJsonTree(value).getAsJsonObject();
        com.google.gson.JsonObject merged;
        try {
            java.lang.reflect.Field field = model.getField("openapiFields");
            @SuppressWarnings("unchecked")
            java.util.Set<String> allowed = (java.util.Set<String>) field.get(null);
            merged = gson.toJsonTree(model.getDeclaredConstructor().newInstance()).getAsJsonObject();
            for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : source.entrySet()) {
                if (allowed.contains(entry.getKey()) && !entry.getValue().isJsonNull()) {
                    merged.add(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception error) {
            throw new IllegalStateException("Cannot bind runtime value to " + model.getName(), error);
        }
        return gson.fromJson(merged, model);
    }

    /**
     * Return the control point's effective beats per minute.
     *
     * @return The BPM for the control point
     */
    public double bpm() throws ApiException {
        return api.bpm(new ControlPointValueRequest()
            .controlPoint(bindValue(moe.tochi.osbtk.model.ControlPoint.class, this.value))).getValue();
    }

    /**
     * Return whether the control point is inherited rather than a red timing point.
     *
     * @return Whether the control point is inherited
     */
    public boolean isInherited() throws ApiException {
        return api.isInherited(new ControlPointValueRequest()
            .controlPoint(bindValue(moe.tochi.osbtk.model.ControlPoint.class, this.value))).getValue();
    }

    /**
     * Update the control point runtime value's fields and return it.
     *
     * @param options A control-point update request.
     *
     * @return Update the control point runtime value's fields and return it.
     */
    public moe.tochi.osbtk.client.runtime.ControlPoint configure(ControlPointConfigureOptions options) throws ApiException {
        return (moe.tochi.osbtk.client.runtime.ControlPoint) createValueClient("ControlPoint", api.configure(new ControlPointConfigureRequest()
            .controlPoint(bindValue(moe.tochi.osbtk.model.ControlPoint.class, this.value))
            .isKiai(options.isKiai)
            .time(options.time)
            .volume(options.volume)));
    }
}
