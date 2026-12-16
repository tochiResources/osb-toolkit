import type { Configuration } from '../../../runtime';
import type { Layer } from '../../runtime/Layer';
import type { Node3dAPI } from '../../../api/Node3dAPI';
import type { Node3d as Node3dModel } from '../../../models/Node3d';
import type { Node3dChild } from '../../../models/Node3dChild';
import type { OsbLayer } from '../../../models/OsbLayer';
import type { TimeRangeResult } from '../../../models/TimeRangeResult';
import type { Node3dAddChildOptions, Node3dAddChildrenOptions, Node3dCreateOptions, Node3dTimeRangeOptions } from '../../options';
import { isNode3dAddChildOptions, isNode3dAddChildrenOptions, isNode3dCreateOptions, isNode3dTimeRangeOptions } from '../../options';

/**
 * The stateless osbClient `Node3d` base client.
 */
export class Node3d {
    /** The stateless native bridge configuration resolved by the `Node3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Node3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Node3d` API client bound to the stateless native bridge. */
    protected static get api(): Node3dAPI {
        throw new Error('osbClient `Node3d` must be bound to a stateless native bridge.');
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @returns The updated 3D node
     */
    static async addChild(child: Node3dChild, node: Node3dModel): Promise<Node3dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param options Append a child node, sprite or sprite group to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    static async addChild(options: Node3dAddChildOptions): Promise<Node3dModel>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param options Append a child node, sprite or sprite group to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node
     */
    static async addChild(optionsOrChild?: Node3dAddChildOptions | Node3dChild, node?: Node3dModel): Promise<Node3dModel> {
        const options: Node3dAddChildOptions = isNode3dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node3dAddChildOptions);
        return this.api.addChild(options);
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(children: Node3dChild[], node: Node3dModel): Promise<Node3dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(options: Node3dAddChildrenOptions): Promise<Node3dModel>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
     *
     * @returns The updated 3D node with all children appended
     */
    static async addChildren(optionsOrChildren?: Node3dAddChildrenOptions | Node3dChild[], node?: Node3dModel): Promise<Node3dModel> {
        const options: Node3dAddChildrenOptions = isNode3dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, node: node } as Node3dAddChildrenOptions);
        return this.api.addChildren(options);
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @returns An empty 3D group node
     */
    static async create(): Promise<Node3dModel>;
    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @returns An empty 3D group node
     */
    static async create(layer: Layer | OsbLayer | string | null): Promise<Node3dModel>;
    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @returns An empty 3D group node
     */
    static async create(layer: Layer | OsbLayer | string | null, name: string | null): Promise<Node3dModel>;
    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns An empty 3D group node
     */
    static async create(options: Node3dCreateOptions): Promise<Node3dModel>;
    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @returns An empty 3D group node
     */
    static async create(optionsOrLayer?: Node3dCreateOptions | Layer | OsbLayer | string | null, name?: string | null): Promise<Node3dModel> {
        const options: Node3dCreateOptions = isNode3dCreateOptions(optionsOrLayer)
            ? optionsOrLayer
            : ({ layer: optionsOrLayer, name: name } as Node3dCreateOptions);
        return this.api.create((() => {
            const layerValue = (options as Node3dCreateOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as Node3dCreateOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<Node3dAPI['create']>[0];
            }
            return options as unknown as Parameters<Node3dAPI['create']>[0];
        })());
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(node: Node3dModel): Promise<TimeRangeResult>;
    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param options Return the 3D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(options: Node3dTimeRangeOptions): Promise<TimeRangeResult>;
    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param options Return the 3D node subtree's keyframed time span.
     *
     * @returns The node's keyframed span
     */
    static async timeRange(optionsOrNode?: Node3dTimeRangeOptions | Node3dModel): Promise<TimeRangeResult> {
        const options: Node3dTimeRangeOptions = isNode3dTimeRangeOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode } as Node3dTimeRangeOptions);
        return this.api.timeRange(options);
    }
}
