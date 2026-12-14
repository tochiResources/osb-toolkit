package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.SampleAPI;
import moe.tochi.osbtk.model.CreateSampleRequest;
import moe.tochi.osbtk.client.CreateSampleOptions;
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
        api.create(new CreateSampleRequest()
            .layer(options.layer)
            .layerHandle(this.handle)
            .path(options.path)
            .time(options.time)
            .volume(options.volume));
    }
}
