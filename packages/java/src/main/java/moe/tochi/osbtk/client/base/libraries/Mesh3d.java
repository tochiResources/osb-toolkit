package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import java.util.List;

/**
 * The abstract stateless OsbClient `Mesh3d` base client.
 */
public abstract class Mesh3d extends Sprite3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d create() throws ApiException {
        return create(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d create(String name) throws ApiException {
        return create(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3d create(Mesh3dCreateOptions options) throws ApiException {
        return new Mesh3dAPI(configuration()).create(new Mesh3dCreateRequest()
            .name(options.name));
    }
}
