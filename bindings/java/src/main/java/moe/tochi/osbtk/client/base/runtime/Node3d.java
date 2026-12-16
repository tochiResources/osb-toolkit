package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node3dAPI;
import moe.tochi.osbtk.model.Node3dAddChildRequest;
import moe.tochi.osbtk.model.Node3dAddChildrenRequest;
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.Node3dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node3dAddChildOptions;
import moe.tochi.osbtk.client.Node3dAddChildrenOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Node3dTimeRangeOptions;
import java.util.List;

/**
 * The stateless OsbClient `Node3d` base client.
 */
public class Node3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Node3d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Node3dAPI api() {
        return new Node3dAPI(configuration());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 3D node
     */
    public static moe.tochi.osbtk.model.Node3d addChild(moe.tochi.osbtk.model.StoryboardSprite child, moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return addChild(Node3dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 3D node
     */
    public static moe.tochi.osbtk.model.Node3d addChild(moe.tochi.osbtk.model.StoryboardLayer child, moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return addChild(Node3dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 3D node
     */
    public static moe.tochi.osbtk.model.Node3d addChild(moe.tochi.osbtk.model.Node3d child, moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return addChild(Node3dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
     *
     * @param options Append a child node, sprite or sprite group to a 3D group node and return the updated node.
     *
     * @return The updated 3D node
     */
    public static moe.tochi.osbtk.model.Node3d addChild(Node3dAddChildOptions options) throws ApiException {
        return api().addChild(new Node3dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @return The updated 3D node with all children appended
     */
    public static moe.tochi.osbtk.model.Node3d addChildren(List<Node3dChild> children, moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return addChildren(Node3dAddChildrenOptions.builder().children(children).node(node).build());
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
     *
     * @return The updated 3D node with all children appended
     */
    public static moe.tochi.osbtk.model.Node3d addChildren(Node3dAddChildrenOptions options) throws ApiException {
        return api().addChildren(new Node3dAddChildrenRequest()
            .children(options.children)
            .node(options.node));
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create() throws ApiException {
        return create(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(OsbLayer layer) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(OsbLayer layer, String name) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(Node3dCreateOptions options) throws ApiException {
        return api().create(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name));
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return timeRange(Node3dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param options Return the 3D node subtree's keyframed time span.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dTimeRangeOptions options) throws ApiException {
        return api().timeRange(new Node3dTimeRangeRequest()
            .node(options.node));
    }
}
