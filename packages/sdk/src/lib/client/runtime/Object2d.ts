import { Object2dAPI } from '../../api/Object2dAPI';
import type { Node2dInput } from '../../models/Node2dInput';
import type { Object2dState } from '../../models/Object2dState';
import type { Node2dAddChildOptions, Object2dStateOptions } from '../options';
import { isNode2dAddChildOptions, isObject2dStateOptions } from '../options';

/**
 * The osbClient `Object2d` client.
 */
export class Object2d {
    /**
     * Creates a new `Object2d` client.
     */
    constructor(private readonly api: Object2dAPI) {}

    /**
     * Returns whether `value` is a `Object2d` instance.
     */
    static instanceOf(value: unknown): value is Object2d {
        return value instanceof Object2d;
    }

    /**
     * The updated 2D node
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node
     */
    async addChild(child: Node2dInput, node: Node2dInput): Promise<Node2dInput>;
    /**
     * The updated 2D node
     *
     * @param options A `Node2d.addChild` request.
     *
     * @returns The updated 2D node
     */
    async addChild(options: Node2dAddChildOptions): Promise<Node2dInput>;
    /**
     * The updated 2D node
     *
     * @param options A `Node2d.addChild` request.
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
     * The sampled 2D object state
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(node: Node2dInput, time: number): Promise<Object2dState>;
    /**
     * The sampled 2D object state
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(options: Object2dStateOptions): Promise<Object2dState>;
    /**
     * The sampled 2D object state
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
