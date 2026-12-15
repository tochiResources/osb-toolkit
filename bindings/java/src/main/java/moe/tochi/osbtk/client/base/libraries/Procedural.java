package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.ProceduralAPI;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteGenerateRequest;
import moe.tochi.osbtk.model.SpriteManifestResult;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SpriteGenerateOptions;
import java.util.List;

/**
 * The abstract OsbClient `Procedural` base client.
 */
public abstract class Procedural implements AutoCloseable {
    private final ProceduralAPI api;

    /**
     * Creates a Procedural base client.
     *
     * @param api the Procedural API
     */
    protected Procedural(ProceduralAPI api) {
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
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param anchor The sprite anchor in local `0..1` space.
     * @param bitmapSize The source bitmap size.
     * @param context The projected sprite context.
     * @param outDir The output directory.
     * @param projection The subdivision strategy.
     * @param sourcePath The source sprite path.
     *
     * @return The generated sprite manifest
     */
    public moe.tochi.osbtk.model.SpriteManifestResult generate(List<Double> anchor, Vector2 bitmapSize, ProjectionContextInput context, String outDir, SpriteProjectionInput projection, String sourcePath) throws ApiException {
        return generate(SpriteGenerateOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).outDir(outDir).projection(projection).sourcePath(sourcePath).build());
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @return The generated sprite manifest
     */
    public moe.tochi.osbtk.model.SpriteManifestResult generate(SpriteGenerateOptions options) throws ApiException {
        return api.generate(new SpriteGenerateRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .outDir(options.outDir)
            .projection(options.projection)
            .sourcePath(options.sourcePath));
    }
}
