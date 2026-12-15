package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.SampleExcludeRequest;
import moe.tochi.osbtk.model.SampleHandle;
import moe.tochi.osbtk.model.SampleHandleRequest;
import moe.tochi.osbtk.model.SampleInfo;
import moe.tochi.osbtk.model.SampleWriteOsbRequest;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.SampleExcludeOptions;
import moe.tochi.osbtk.client.SampleWriteOsbOptions;
import java.util.List;

/**
 * The OsbClient `Sample` client.
 */
public final class Sample {
    private final SampleAPI api;
    private final int layer;
    private final int sample;

    /**
     * Creates an unbound sample client.
     *
     * @param api the sample API
     */
    public Sample(SampleAPI api) {
        this(api, 0, 0);
    }

    /**
     * Creates a sample client bound to a layer/sample handle pair.
     *
     * @param api the sample API
     * @param layer the layer handle
     * @param sample the sample handle
     */
    public Sample(SampleAPI api, int layer, int sample) {
        this.api = api;
        this.layer = layer;
        this.sample = sample;
    }

    /**
     * Whether `value` is a `Sample` client.
     *
     * @param value the value to test
     * @return true when the value is a `Sample` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Sample;
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @return The created sample handle
     */
    public Sample create(String path, Double time) throws ApiException {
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
    public Sample create(String path, Double time, Double volume) throws ApiException {
        return create(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @return The created sample handle
     */
    public Sample create(String path, Double time, Double volume, String layer) throws ApiException {
        return create(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @return The created sample handle
     */
    public Sample create(CreateSampleOptions options) throws ApiException {
        SampleHandle handle = api.create(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(null)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
        return new Sample(this.api, handle.getLayer(), handle.getSample());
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
    public String writeOsb(ExportSettingsInput exportSettings) throws ApiException {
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
