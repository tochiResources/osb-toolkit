import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { Node3dAPI } from '../../../../api/scene/Node3dAPI';
import { Object3d as Object3dBase } from './Object3d';
import type { Node3d as Node3dModel } from '../../../../models/scene/Node3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Node3dCreateOptions, Node3dTimeRangeOptions } from '../../../options';
import { isNode3dCreateOptions, isNode3dTimeRangeOptions } from '../../../options';

/**
 * The stateless osbClient `Node3d` base client.
 */
export abstract class Node3d extends Object3dBase {
    /** The stateless native bridge configuration resolved by the `Node3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Node3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Node3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Node3d` must be bound to a stateless native bridge.');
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
        return new Node3dAPI(this.configuration).create((() => {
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
        return new Node3dAPI(this.configuration).timeRange(options);
    }
}
