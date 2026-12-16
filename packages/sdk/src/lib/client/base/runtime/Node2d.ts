import type { Configuration } from '../../../runtime';
import type { Layer } from '../../runtime/Layer';
import type { Node2dAPI } from '../../../api/Node2dAPI';
import type { Node2d as Node2dModel } from '../../../models/Node2d';
import type { Node2dChild } from '../../../models/Node2dChild';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { TimeRangeResult } from '../../../models/TimeRangeResult';
import type { Node2dAddChildOptions, Node2dAddChildrenOptions, Node2dCreateOptions, Node2dTimeRangeOptions } from '../../options';
import { isNode2dAddChildOptions, isNode2dAddChildrenOptions, isNode2dCreateOptions, isNode2dTimeRangeOptions } from '../../options';

/**
 * The stateless osbClient `Node2d` base client.
 */
export class Node2d {
    /** The stateless native bridge configuration resolved by the `Node2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Node2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Node2d` API client bound to the stateless native bridge. */
    protected static get api(): Node2dAPI {
        throw new Error('osbClient `Node2d` must be bound to a stateless native bridge.');
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node
     */
    static async addChild(child: Node2dChild, node: Node2dModel): Promise<Node2dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param options Append a child node, sprite or sprite group to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    static async addChild(options: Node2dAddChildOptions): Promise<Node2dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param options Append a child node, sprite or sprite group to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    static async addChild(optionsOrChild?: Node2dAddChildOptions | Node2dChild, node?: Node2dModel): Promise<Node2dModel> {
        const options: Node2dAddChildOptions = isNode2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node2dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(children: Node2dChild[], node: Node2dModel): Promise<Node2dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(options: Node2dAddChildrenOptions): Promise<Node2dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(optionsOrChildren?: Node2dAddChildrenOptions | Node2dChild[], node?: Node2dModel): Promise<Node2dModel> {
        const options: Node2dAddChildrenOptions = isNode2dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, node: node } as Node2dAddChildrenOptions);
        return this.api.addChildren(options);
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    static async create(): Promise<Node2dModel>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns An empty 2D group node
     */
    static async create(layer: Layer | OsbLayer | string | null): Promise<Node2dModel>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns An empty 2D group node
     */
    static async create(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node2dModel>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    static async create(options: Node2dCreateOptions): Promise<Node2dModel>;
    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @returns An empty 2D group node
     */
    static async create(optionsOrLayer?: Node2dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node2dModel> {
        const options: Node2dCreateOptions = isNode2dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node2dCreateOptions);
        return this.api.create((() => {
            const layerValue = (options as Node2dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node2dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Node2dAPI['create']>[0];
            }
            return options as unknown as Parameters<Node2dAPI['create']>[0];
        })());
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(node: Node2dModel): Promise<TimeRangeResult>;
    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(options: Node2dTimeRangeOptions): Promise<TimeRangeResult>;
    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(optionsOrNode?: Node2dTimeRangeOptions | Node2dModel): Promise<TimeRangeResult> {
        const options: Node2dTimeRangeOptions = isNode2dTimeRangeOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode } as Node2dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
