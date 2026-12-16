import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { Node2dAPI } from '../../../../api/scene/Node2dAPI';
import { Object2d as Object2dBase } from './Object2d';
import type { Node2d as Node2dModel } from '../../../../models/scene/Node2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Node2dCreateOptions, Node2dTimeRangeOptions } from '../../../options';
import { isNode2dCreateOptions, isNode2dTimeRangeOptions } from '../../../options';

/**
 * The stateless osbClient `Node2d` base client.
 */
export abstract class Node2d extends Object2dBase {
    /** The stateless native bridge configuration resolved by the `Node2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Node2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Node2d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Node2d` must be bound to a stateless native bridge.');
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
        return new Node2dAPI(this.configuration).create((() => {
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
        return new Node2dAPI(this.configuration).timeRange(options);
    }
}
