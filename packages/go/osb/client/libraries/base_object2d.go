package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// object2dBase is the stateless generated base client for Object2d.
type object2dBase struct{}

// api returns the generated Object2d service bound to the shared stateless native bridge.
func (c object2dBase) api() *osb.Object2dService {
	return osb.StatelessAPI().Object2dAPI
}

// AddChild: Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
//
// ctx: The request context.
// options: Append a child node, sprite or sprite group to a 2D group node and return the updated node.
//
// returns: The updated 2D node
func (c object2dBase) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osb.Node2d, *http.Response, error) {
	body := osb.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api().AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// AddChildren: Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
//
// ctx: The request context.
// options: Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
//
// returns: The updated 2D node with all children appended
func (c object2dBase) AddChildren(ctx context.Context, options osbClient.Node2dAddChildrenOptions) (*osb.Node2d, *http.Response, error) {
	body := osb.NewNode2dAddChildrenRequest(options.Children, options.Node)
	return c.api().AddChildren(ctx).Node2dAddChildrenRequest(*body).Execute()
}

// StateAt: Sample a 2D object node's transform, opacity and color state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: The sampled 2D object state
func (c object2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osb.Object2dState, *http.Response, error) {
	body := osb.NewObject2dStateRequest(options.Node, options.Time)
	return c.api().StateAt(ctx).Object2dStateRequest(*body).Execute()
}
