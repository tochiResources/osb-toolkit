import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Object2dAPI } from '../../../api/Object2dAPI';
import type { Node2dInput } from '../../../models/Node2dInput';
import type { Object2dState } from '../../../models/Object2dState';
import type { Node2dAddChildOptions, Object2dStateOptions } from '../../options';
import { isNode2dAddChildOptions, isObject2dStateOptions } from '../../options';

/**
 * The abstract osbClient `Object2d` base client.
 */
export abstract class Object2d implements Disposable {
    /** Creates a new `Object2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Object2dAPI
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
     * Append a child to a 2D object node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node
     */
    async addChild(child: Node2dInput, node: Node2dInput): Promise<Node2dInput>;
    /**
     * Append a child to a 2D object node and return the updated node.
     *
     * @param options Append a child node to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    async addChild(options: Node2dAddChildOptions): Promise<Node2dInput>;
    /**
     * Append a child to a 2D object node and return the updated node.
     *
     * @param options Append a child node to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    async addChild(optionsOrChild?: Node2dAddChildOptions | Node2dInput, node?: Node2dInput): Promise<Node2dInput> {
        const options: Node2dAddChildOptions = isNode2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node2dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(node: Node2dInput, time: number): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(options: Object2dStateOptions): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(optionsOrNode?: Object2dStateOptions | Node2dInput, time?: number): Promise<Object2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode, time: time } as Object2dStateOptions);
        return this.api.stateAt(options);
    }
}
