package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Mesh3d` base client.
 */
public class Mesh3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Mesh3d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Mesh3dAPI api() {
        return new Mesh3dAPI(configuration());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3dInput create() throws ApiException {
        return create(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3dInput create(String name) throws ApiException {
        return create(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public static moe.tochi.osbtk.model.Node3dInput create(Mesh3dCreateOptions options) throws ApiException {
        return api().create(new Mesh3dCreateRequest()
            .name(options.name));
    }
}
