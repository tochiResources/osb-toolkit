package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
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
 * The clean `Object3d` client.
 */
public final class Object3d {
    private final Object3dAPI api;

    public Object3d(Object3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Object3d;
    }

    /**
     * A `Node3d.addChild` request.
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
     * A `Node3d.addChild` request.
     *
     * @param options A `Node3d.addChild` request.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dAddChildOptions options) throws ApiException {
        return api.addChild(new Node3dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * A binary STL/GLB parsing request.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseGltf(List<Integer> bytes) throws ApiException {
        return parseGltf(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * A binary STL/GLB parsing request.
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
     * A binary STL/GLB parsing request.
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
     * A text-based OBJ parsing request.
     *
     * @param text The OBJ text.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseObj(String text) throws ApiException {
        return parseObj(ParseObjOptions.builder().text(text).build());
    }

    /**
     * A text-based OBJ parsing request.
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
     * A text-based OBJ parsing request.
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
     * A binary STL/GLB parsing request.
     *
     * @param bytes The file bytes.
     *
     * @return The parsed mesh node
     */
    public moe.tochi.osbtk.model.Node3dInput parseStl(List<Integer> bytes) throws ApiException {
        return parseStl(ParseBytesOptions.builder().bytes(bytes).build());
    }

    /**
     * A binary STL/GLB parsing request.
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
     * A binary STL/GLB parsing request.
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
     * An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @param state The state to update.
     *
     * @return The updated 3D object state
     */
    public moe.tochi.osbtk.model.Object3dState rotationFlip(Object3dState state) throws ApiException {
        return rotationFlip(Object3dRotationFlipOptions.builder().state(state).build());
    }

    /**
     * An `Object3d.rotationFlip` request: optionally negates a state's rotation.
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
     * An `Object3d.rotationFlip` request: optionally negates a state's rotation.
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
     * A request to sample a 3D node.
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
     * A request to sample a 3D node.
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
