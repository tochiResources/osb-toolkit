package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// node3dBase is the stateless generated base client for Node3d.
type node3dBase struct{}

// api returns the generated Node3d service bound to the shared stateless native bridge.
func (c node3dBase) api() *osbtk.Node3dService {
	return osbtk.StatelessAPI().Node3dAPI
}

// AddChild: Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
//
// ctx: The request context.
// options: Append a child node, sprite or sprite group to a 3D group node and return the updated node.
//
// returns: The updated 3D node
func (c node3dBase) AddChild(ctx context.Context, options osbClient.Node3dAddChildOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api().AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// AddChildren: Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
//
// ctx: The request context.
// options: Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
//
// returns: The updated 3D node with all children appended
func (c node3dBase) AddChildren(ctx context.Context, options osbClient.Node3dAddChildrenOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewNode3dAddChildrenRequest(options.Children, options.Node)
	return c.api().AddChildren(ctx).Node3dAddChildrenRequest(*body).Execute()
}

// Create: Create an empty 3D group node with an optional name and layer.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: An empty 3D group node
func (c node3dBase) Create(ctx context.Context, options osbClient.Node3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api().Create(ctx).Node3dCreateRequest(*body).Execute()
}

// TimeRange: Return the 3D node subtree's keyframed time span.
//
// ctx: The request context.
// options: Return the 3D node subtree's keyframed time span.
//
// returns: The node's keyframed span
func (c node3dBase) TimeRange(ctx context.Context, options osbClient.Node3dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode3dTimeRangeRequest(options.Node)
	return c.api().TimeRange(ctx).Node3dTimeRangeRequest(*body).Execute()
}
