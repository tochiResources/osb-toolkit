package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.SampleExcludeRequest;
import moe.tochi.osbtk.model.SampleHandleRequest;
import moe.tochi.osbtk.model.SampleInfo;
import moe.tochi.osbtk.model.SampleWriteOsbRequest;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.SampleExcludeOptions;
import moe.tochi.osbtk.client.SampleWriteOsbOptions;
import java.util.List;

/**
 * The clean `Sample` client.
 */
public final class Sample {
    private final SampleAPI api;

    public Sample(SampleAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Sample;
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     */
    public void create(String path, Double time) throws ApiException {
        create(CreateSampleOptions.builder().path(path).time(time).build());
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     */
    public void create(String path, Double time, Double volume) throws ApiException {
        create(CreateSampleOptions.builder().path(path).time(time).volume(volume).build());
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     */
    public void create(String path, Double time, Double volume, String layer) throws ApiException {
        create(CreateSampleOptions.builder().path(path).time(time).volume(volume).layer(layer).build());
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param options Create a sound sample on a layer.
     */
    public void create(CreateSampleOptions options) throws ApiException {
        return api.create(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(null)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
    }

    /**
     * A sound-sample handle pair.
     *
     * @return The sample's state and identity
     */
    public moe.tochi.osbtk.model.SampleInfo info() throws ApiException {
        return api.info(new SampleHandleRequest()
            .layer(this.handle)
            .sample(this.handle));
    }

    /**
     * Set a sample's excluded flag.
     *
     * @param exclude Whether the sample is excluded from output.
     */
    public void setExclude(Boolean exclude) throws ApiException {
        setExclude(SampleExcludeOptions.builder().exclude(exclude).build());
    }

    /**
     * Set a sample's excluded flag.
     *
     * @param options Set a sample's excluded flag.
     */
    public void setExclude(SampleExcludeOptions options) throws ApiException {
        api.setExclude(new SampleExcludeRequest()
            .exclude(options.exclude)
            .layer(this.handle)
            .sample(this.handle));
    }

    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb() throws ApiException {
        return writeOsb(SampleWriteOsbOptions.builder().build());
    }

    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @param export Optional writer/export settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb(ExportSettingsInput export) throws ApiException {
        return writeOsb(SampleWriteOsbOptions.builder().export(export).build());
    }

    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @return The sample's `.osb` line
     */
    public String writeOsb(SampleWriteOsbOptions options) throws ApiException {
        return api.writeOsb(new SampleWriteOsbRequest()
            .export(options.export)
            .layer(this.handle)
            .sample(this.handle)).getValue();
    }
}
