import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Object3dAPI } from '../../../api/Object3dAPI';
import type { Node3dInput } from '../../../models/Node3dInput';
import type { ObjParseOptionsInput } from '../../../models/ObjParseOptionsInput';
import type { Object3dState } from '../../../models/Object3dState';
import type { Node3dAddChildOptions, Object3dRotationFlipOptions, Object3dStateOptions, ParseBytesOptions, ParseObjOptions } from '../../options';
import { isNode3dAddChildOptions, isObject3dRotationFlipOptions, isObject3dStateOptions, isParseBytesOptions, isParseObjOptions } from '../../options';

/**
 * The abstract osbClient `Object3d` base client.
 */
export abstract class Object3d implements Disposable {
    /** Creates a new `Object3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Object3dAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Append a child to a 3D object node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @returns The updated 3D node
     */
    async addChild(child: Node3dInput, node: Node3dInput): Promise<Node3dInput>;
    /**
     * Append a child to a 3D object node and return the updated node.
     *
     * @param options Append a child node to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    async addChild(options: Node3dAddChildOptions): Promise<Node3dInput>;
    /**
     * Append a child to a 3D object node and return the updated node.
     *
     * @param options Append a child node to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    async addChild(optionsOrChild?: Node3dAddChildOptions | Node3dInput, node?: Node3dInput): Promise<Node3dInput> {
        const options: Node3dAddChildOptions = isNode3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node3dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    async parseGltf(bytes: number[]): Promise<Node3dInput>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    async parseGltf(bytes: number[], parseOptions: ObjParseOptionsInput): Promise<Node3dInput>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseGltf(options: ParseBytesOptions): Promise<Node3dInput>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseGltf(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptionsInput): Promise<Node3dInput> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return this.api.parseGltf(options);
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    async parseObj(text: string): Promise<Node3dInput>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    async parseObj(text: string, parseOptions: ObjParseOptionsInput): Promise<Node3dInput>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseObj(options: ParseObjOptions): Promise<Node3dInput>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseObj(optionsOrText?: ParseObjOptions | string, parseOptions?: ObjParseOptionsInput): Promise<Node3dInput> {
        const options: ParseObjOptions = isParseObjOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, parseOptions: parseOptions } as ParseObjOptions);
        return this.api.parseObj(options);
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    async parseStl(bytes: number[]): Promise<Node3dInput>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    async parseStl(bytes: number[], parseOptions: ObjParseOptionsInput): Promise<Node3dInput>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseStl(options: ParseBytesOptions): Promise<Node3dInput>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    async parseStl(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptionsInput): Promise<Node3dInput> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return this.api.parseStl(options);
    }

    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     *
     * @returns The updated 3D object state
     */
    async rotationFlip(state: Object3dState): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     * @param flip Whether to negate the rotation.
     *
     * @returns The updated 3D object state
     */
    async rotationFlip(state: Object3dState, flip: boolean | null): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param options An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @returns The updated 3D object state
     */
    async rotationFlip(options: Object3dRotationFlipOptions): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param options An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @returns The updated 3D object state
     */
    async rotationFlip(optionsOrState?: Object3dRotationFlipOptions | Object3dState, flip?: boolean | null): Promise<Object3dState> {
        const options: Object3dRotationFlipOptions = isObject3dRotationFlipOptions(optionsOrState)
            ? optionsOrState
            : ({ state: optionsOrState, flip: flip } as Object3dRotationFlipOptions);
        return this.api.rotationFlip(options);
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(node: Node3dInput, time: number): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(options: Object3dStateOptions): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(optionsOrNode?: Object3dStateOptions | Node3dInput, time?: number): Promise<Object3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode, time: time } as Object3dStateOptions);
        return this.api.stateAt(options);
    }
}
