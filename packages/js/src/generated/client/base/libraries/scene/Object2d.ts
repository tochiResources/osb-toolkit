import type { Configuration } from '../../../../runtime';
import { Object2dAPI } from '../../../../api/scene/Object2dAPI';
import type { Node2d } from '../../../../models/scene/Node2d';
import type { Node2dChild } from '../../../../models/scene/Node2dChild';
import type { Object2dState } from '../../../../models/scene/Object2dState';
import type { Node2dAddChildOptions, Node2dAddChildrenOptions, Object2dStateOptions } from '../../../options';
import { isNode2dAddChildOptions, isNode2dAddChildrenOptions, isObject2dStateOptions } from '../../../options';

/**
 * The stateless osbClient `Object2d` base client.
 */
export abstract class Object2d {
    /** The stateless native bridge configuration resolved by the `Object2d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Object2d` must be bound to a stateless native bridge.');
    }

    /** The generated `Object2d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Object2d` must be bound to a stateless native bridge.');
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node
     */
    static async addChild(child: Node2dChild, node: Node2d): Promise<Node2d>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param options Append a child node, sprite or sprite group to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    static async addChild(options: Node2dAddChildOptions): Promise<Node2d>;
    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param options Append a child node, sprite or sprite group to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node
     */
    static async addChild(optionsOrChild?: Node2dAddChildOptions | Node2dChild, node?: Node2d): Promise<Node2d> {
        const options: Node2dAddChildOptions = isNode2dAddChildOptions(optionsOrChild)
            ? optionsOrChild
            : ({ child: optionsOrChild, node: node } as Node2dAddChildOptions);
        return new Object2dAPI(this.configuration).addChild(options);
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(children: Node2dChild[], node: Node2d): Promise<Node2d>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(options: Node2dAddChildrenOptions): Promise<Node2d>;
    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
     *
     * @returns The updated 2D node with all children appended
     */
    static async addChildren(optionsOrChildren?: Node2dAddChildrenOptions | Node2dChild[], node?: Node2d): Promise<Node2d> {
        const options: Node2dAddChildrenOptions = isNode2dAddChildrenOptions(optionsOrChildren)
            ? optionsOrChildren
            : ({ children: optionsOrChildren, node: node } as Node2dAddChildrenOptions);
        return new Object2dAPI(this.configuration).addChildren(options);
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    static async stateAt(node: Node2d, time: number): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    static async stateAt(options: Object2dStateOptions): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    static async stateAt(optionsOrNode?: Object2dStateOptions | Node2d, time?: number): Promise<Object2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrNode)
            ? optionsOrNode
            : ({ node: optionsOrNode, time: time } as Object2dStateOptions);
        return new Object2dAPI(this.configuration).stateAt(options);
    }
}
