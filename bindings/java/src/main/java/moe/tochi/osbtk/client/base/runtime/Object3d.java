package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Object3dAPI;
import moe.tochi.osbtk.model.Node3dAddChildRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.ObjParseOptionsInput;
import moe.tochi.osbtk.model.Object3dRotationFlipRequest;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.Object3dStateRequest;
import moe.tochi.osbtk.model.ParseBytesRequest;
import moe.tochi.osbtk.model.ParseObjRequest;
import moe.tochi.osbtk.client.Node3dAddChildOptions;
import moe.tochi.osbtk.client.Object3dRotationFlipOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.client.ParseBytesOptions;
import moe.tochi.osbtk.client.ParseObjOptions;
import java.util.List;

/**
 * The abstract OsbClient `Object3d` base client.
 */
public abstract class Object3d implements AutoCloseable {
    private final Object3dAPI api;

    /**
     * Creates a Object3d base client.
     *
     * @param api the Object3d API
     */
    protected Object3d(Object3dAPI api) {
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
     * Append a child to a 3D object node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dInput child, Node3dInput node) throws ApiException {
        return addChild(Node3dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child to a 3D object node and return the updated node.
     *
     * @param options Append a child node to a 3D group node and return the updated node.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dAddChildOptions options) throws ApiException {
        return api.addChild(new Node3dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseGltf(List<Integer> bytes) throws ApiException {
        return parseGltf(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseGltf(List<Integer> bytes, ObjParseOptionsInput parseOptions) throws ApiException {
        return parseGltf(ParseBytesOptions.builder().bytes(bytes).parseOptions(parseOptions).build());
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseGltf(ParseBytesOptions options) throws ApiException {
        return api.parseGltf(new ParseBytesRequest()
            .bytes(options.bytes)
            .parseOptions(options.parseOptions));
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseObj(String text) throws ApiException {
        return parseObj(ParseObjOptions.builder().text(text).build());
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param parseOptions Parsing/material options.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseObj(String text, ObjParseOptionsInput parseOptions) throws ApiException {
        return parseObj(ParseObjOptions.builder().text(text).parseOptions(parseOptions).build());
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseObj(ParseObjOptions options) throws ApiException {
        return api.parseObj(new ParseObjRequest()
            .parseOptions(options.parseOptions)
            .text(options.text));
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseStl(List<Integer> bytes) throws ApiException {
        return parseStl(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseStl(List<Integer> bytes, ObjParseOptionsInput parseOptions) throws ApiException {
        return parseStl(ParseBytesOptions.builder().bytes(bytes).parseOptions(parseOptions).build());
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseStl(ParseBytesOptions options) throws ApiException {
        return api.parseStl(new ParseBytesRequest()
            .bytes(options.bytes)
            .parseOptions(options.parseOptions));
    }

    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     *
     * @return The updated 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state) throws ApiException {
        return rotationFlip(Object3dRotationFlipOptions.builder().state(state).build());
    }

    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     * @param flip Whether to negate the rotation.
     *
     * @return The updated 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state, Boolean flip) throws ApiException {
        return rotationFlip(Object3dRotationFlipOptions.builder().state(state).flip(flip).build());
    }

    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param options An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @return The updated 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dRotationFlipOptions options) throws ApiException {
        return api.rotationFlip(new Object3dRotationFlipRequest()
            .flip(options.flip)
            .state(options.state));
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState stateAt(Node3dInput node, Double time) throws ApiException {
        return stateAt(Object3dStateOptions.builder().node(node).time(time).build());
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @return The sampled 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState stateAt(Object3dStateOptions options) throws ApiException {
        return api.stateAt(new Object3dStateRequest()
            .node(options.node)
            .time(options.time));
    }
}
