import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Node2dAPI } from '../../../api/Node2dAPI';
import type { Node2dInput } from '../../../models/Node2dInput';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { TimeRangeResult } from '../../../models/TimeRangeResult';
import type { Node2dAddChildOptions, Node2dCreateOptions, Node2dTimeRangeOptions } from '../../options';
import { isNode2dAddChildOptions, isNode2dCreateOptions, isNode2dTimeRangeOptions } from '../../options';

/**
 * The abstract osbClient `Node2d` base client.
 */
export abstract class Node2d implements Disposable {
    /** Creates a new `Node2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Node2dAPI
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
     * Append a child node to a 2D group node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node
     */
    async addChild(child: Node2dInput, node: Node2dInput): Promise<Node2dInput>;
    /**
     * Append a child node to a 2D group node and return the updated node.
     *
     * @param options Append a child node to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    async addChild(options: Node2dAddChildOptions): Promise<Node2dInput>;
    /**
     * Append a child node to a 2D group node and return the updated node.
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
     * Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    async create(): Promise<Node2dInput>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @returns An empty 2D group node
     */
    async create(layer: OsbLayer | null): Promise<Node2dInput>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @returns An empty 2D group node
     */
    async create(layer: OsbLayer | null, name: string | null): Promise<Node2dInput>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    async create(options: Node2dCreateOptions): Promise<Node2dInput>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    async create(optionsOrLayer?: Node2dCreateOptions | OsbLayer | null, name?: string | null): Promise<Node2dInput> {
        const options: Node2dCreateOptions = isNode2dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node2dCreateOptions);
        return this.api.create(options);
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @returns The node's keyframed span
     */
    async timeRange(node: Node2dInput): Promise<TimeRangeResult>;
    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    async timeRange(options: Node2dTimeRangeOptions): Promise<TimeRangeResult>;
    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    async timeRange(optionsOrNode?: Node2dTimeRangeOptions | Node2dInput): Promise<TimeRangeResult> {
        const options: Node2dTimeRangeOptions = isNode2dTimeRangeOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode } as Node2dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
