package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.ImageAPI;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.ImageProcessRequest;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.client.ImageProcessOptions;
import moe.tochi.osbtk.client.PathOptions;
import java.util.List;

/**
 * The abstract OsbClient `Image` base client.
 */
public abstract class Image implements AutoCloseable {
    private final ImageAPI api;

    /**
     * Creates a Image base client.
     *
     * @param api the Image API
     */
    protected Image(ImageAPI api) {
        this.api = api;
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
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param path The input file path.
     *
     * @return The image's metadata
     */
    public moe.tochi.osbtk.model.ImageInfo info(String path) throws ApiException {
        return info(PathOptions.builder().path(path).build());
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @return The image's metadata
     */
    public moe.tochi.osbtk.model.ImageInfo info(PathOptions options) throws ApiException {
        return api.info(new PathRequest()
            .path(options.path));
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options The processing options.
     * @param output The output file path (its extension selects the format).
     * @param path The input file path.
     *
     * @return The processed image's metadata
     */
    public moe.tochi.osbtk.model.ImageInfo process(ImageOptions options, String output, String path) throws ApiException {
        return process(ImageProcessOptions.builder().options(options).output(output).path(path).build());
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @return The processed image's metadata
     */
    public moe.tochi.osbtk.model.ImageInfo process(ImageProcessOptions options) throws ApiException {
        return api.process(new ImageProcessRequest()
            .options(options.options)
            .output(options.output)
            .path(options.path));
    }
}
