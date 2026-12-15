package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.model.Mesh3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import java.util.List;

/**
 * The OsbClient `Mesh3d` client.
 */
public final class Mesh3d {
    private final Mesh3dAPI api;

    /**
     * Creates a Mesh3d OsbClient.
     *
     * @param api the Mesh3d API
     */
    public Mesh3d(Mesh3dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Mesh3d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Mesh3d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Mesh3d;
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create() throws ApiException {
        return create(Mesh3dCreateOptions.builder().build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param name A label for debugging.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create(String name) throws ApiException {
        return create(Mesh3dCreateOptions.builder().name(name).build());
    }

    /**
     * Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @param options Create a 3D mesh node with optional name, texture, origin and bitmap size.
     *
     * @return A new 3D mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput create(Mesh3dCreateOptions options) throws ApiException {
        return api.create(new Mesh3dCreateRequest()
            .name(options.name));
    }
}
