package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.SampleConfigureRequest;
import moe.tochi.osbtk.model.SampleExcludeRequest;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SampleHandleRequest;
import moe.tochi.osbtk.model.SampleInfo;
import moe.tochi.osbtk.model.SampleWriteOsbRequest;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.SampleConfigureOptions;
import moe.tochi.osbtk.client.SampleExcludeOptions;
import moe.tochi.osbtk.client.SampleWriteOsbOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract OsbClient `Sample` base client.
 */
public abstract class Sample implements AutoCloseable {
    private final SampleAPI api;
    private final int layer;
    private final int sample;

    /**
     * Creates a sample base client bound to a layer/sample handle pair.
     *
     * @param configuration the client configuration
     * @param api the sample API
     * @param layer the layer handle
     * @param sample the sample handle
     */
    protected Sample(ApiClient configuration, SampleAPI api, int layer, int sample) {
        this.clientConfiguration = configuration;
        this.api = api;
        this.layer = layer;
        this.sample = sample;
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
    /**
     * Returns the layer handle.
     *
     * @return the layer handle
     */
    public int layer() {
        return this.layer;
    }

    /**
     * Returns the sample handle.
     *
     * @return the sample handle
     */
    public int sample() {
        return this.sample;
    }

    /**
     * Creates the public sample client for a layer/sample handle pair.
     *
     * @param layer the layer handle
     * @param sample the sample handle
     * @return the public sample client
     */
    protected abstract moe.tochi.osbtk.client.runtime.Sample createSampleClient(int layer, int sample);

    /**
     * Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.
     *
     * @param options Set a sample's static configuration: export flag and in/out points (a sample playing outside them is dropped from output).
     *
     * @return The configured sample information
     */
    public moe.tochi.osbtk.model.SampleInfo configure(SampleConfigureOptions options) throws ApiException {
        return api.configure(new SampleConfigureRequest()
            .activeSpans(options.activeSpans)
            .exclude(options.exclude)
            .layer(this.layer)
            .sample(this.sample));
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The created sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample create(String path, Double time) throws ApiException {
        return create(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @return The created sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample create(String path, Double time, Double volume) throws ApiException {
        return create(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @return The created sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample create(String path, Double time, Double volume, String layer) throws ApiException {
        return create(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The created sample handle
     */
    public moe.tochi.osbtk.client.runtime.Sample create(CreateSampleOptions options) throws ApiException {
        SampleHandle handle = api.create(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(null)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
        return createSampleClient(handle.getLayer(), handle.getSample());
    }

    /**
     * Return a sample's path, time, volume and exclusion state.
     *
     * @return The sample's state and identity
     */
    public moe.tochi.osbtk.model.SampleInfo info() throws ApiException {
        return api.info(new SampleHandleRequest()
            .layer(this.layer)
            .sample(this.sample));
    }

    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param exclude Whether the sample is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(SampleExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param options Set a sample's excluded flag.
     */
    public void setExclude(SampleExcludeOptions options) throws ApiException {
        api.setExclude(new SampleExcludeRequest()
            .exclude(options.exclude)
            .layer(this.layer)
            .sample(this.sample));
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb() throws ApiException {
        return writeOsb(SampleWriteOsbOptions.builder().build());
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb(ExportSettings exportSettings) throws ApiException {
        return writeOsb(SampleWriteOsbOptions.builder().exportSettings(exportSettings).build());
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb(SampleWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new SampleWriteOsbRequest()
            .exportSettings(options.exportSettings)
            .layer(this.layer)
            .sample(this.sample)).getValue();
    }
}
