import type { Configuration } from '../../../../runtime';
import { Object3dAPI } from '../../../../api/scene/Object3dAPI';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Node3dChild } from '../../../../models/scene/Node3dChild';
import type { ObjParseOptions } from '../../../../models/parsing/ObjParseOptions';
import type { Object3dState } from '../../../../models/scene/Object3dState';
import type { Node3dAddChildOptions, Node3dAddChildrenOptions, Object3dRotationFlipOptions, Object3dStateOptions, ParseBytesOptions, ParseObjOptions } from '../../../options';
import { isNode3dAddChildOptions, isNode3dAddChildrenOptions, isObject3dRotationFlipOptions, isObject3dStateOptions, isParseBytesOptions, isParseObjOptions } from '../../../options';

/**
 * The stateless osbClient `Object3d` base client.
 */
export abstract class Object3d {
    /** The stateless native bridge configuration resolved by the `Object3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Object3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Object3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Object3d` must be bound to a stateless native bridge.');
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @returns The updated 3D node
     */
    static async addChild(child: Node3dChild, node: Node3d): Promise<Node3d>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
     *
     * @param options Append a child node, sprite or sprite group to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    static async addChild(options: Node3dAddChildOptions): Promise<Node3d>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
     *
     * @param options Append a child node, sprite or sprite group to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    static async addChild(optionsOrChild?: Node3dAddChildOptions | Node3dChild, node?: Node3d): Promise<Node3d> {
        const options: Node3dAddChildOptions = isNode3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node3dAddChildOptions);
        return new Object3dAPI(this.configuration).addChild(options);
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(children: Node3dChild[], node: Node3d): Promise<Node3d>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(options: Node3dAddChildrenOptions): Promise<Node3d>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(optionsOrChildren?: Node3dAddChildrenOptions | Node3dChild[], node?: Node3d): Promise<Node3d> {
        const options: Node3dAddChildrenOptions = isNode3dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, node: node } as Node3dAddChildrenOptions);
        return new Object3dAPI(this.configuration).addChildren(options);
    }

    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[]): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(bytes: number[], parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse a glTF binary or text mesh into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseGltf(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return new Object3dAPI(this.configuration).parseGltf(options);
    }

    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param text The OBJ text.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(text: string, parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(options: ParseObjOptions): Promise<Node3d>;
    /**
     * Parse Wavefront OBJ text into a 3D mesh node.
     *
     * @param options A text-based OBJ parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseObj(optionsOrText?: ParseObjOptions | string, parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseObjOptions = isParseObjOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText, parseOptions: parseOptions } as ParseObjOptions);
        return new Object3dAPI(this.configuration).parseObj(options);
    }

    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[]): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param bytes The file bytes.
     * @param parseOptions Parsing/material options.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(bytes: number[], parseOptions: ObjParseOptions): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(options: ParseBytesOptions): Promise<Node3d>;
    /**
     * Parse binary or text STL mesh data into a 3D mesh node.
     *
     * @param options A binary STL/GLB parsing request.
     *
     * @returns The parsed mesh node
     */
    static async parseStl(optionsOrBytes?: ParseBytesOptions | number[], parseOptions?: ObjParseOptions): Promise<Node3d> {
        const options: ParseBytesOptions = isParseBytesOptions(optionsOrBytes)
            ? optionsOrBytes
            : ({ bytes: optionsOrBytes, parseOptions: parseOptions } as ParseBytesOptions);
        return new Object3dAPI(this.configuration).parseStl(options);
    }

    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     *
     * @returns The updated 3D object state
     */
    static async rotationFlip(state: Object3dState): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param state The state to update.
     * @param flip Whether to negate the rotation.
     *
     * @returns The updated 3D object state
     */
    static async rotationFlip(state: Object3dState, flip: boolean | null): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param options An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @returns The updated 3D object state
     */
    static async rotationFlip(options: Object3dRotationFlipOptions): Promise<Object3dState>;
    /**
     * Apply a rotation-flip operation to a sampled 3D object state.
     *
     * @param options An `Object3d.rotationFlip` request: optionally negates a state's rotation.
     *
     * @returns The updated 3D object state
     */
    static async rotationFlip(optionsOrState?: Object3dRotationFlipOptions | Object3dState, flip?: boolean | null): Promise<Object3dState> {
        const options: Object3dRotationFlipOptions = isObject3dRotationFlipOptions(optionsOrState)
            ? optionsOrState
            : ({ state: optionsOrState, flip: flip } as Object3dRotationFlipOptions);
        return new Object3dAPI(this.configuration).rotationFlip(options);
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    static async stateAt(node: Node3d, time: number): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    static async stateAt(options: Object3dStateOptions): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    static async stateAt(optionsOrNode?: Object3dStateOptions | Node3d, time?: number): Promise<Object3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode, time: time } as Object3dStateOptions);
        return new Object3dAPI(this.configuration).stateAt(options);
    }
}
