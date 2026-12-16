package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// node3dBase is the stateless generated base client for Node3d.
type node3dBase struct {
	object3dBase
}

// api returns the generated Node3d service bound to the shared stateless native bridge.
func (c node3dBase) api() *osb.Node3dService {
	return osb.StatelessAPI().Node3dAPI
}

// Create: Create an empty 3D group node with an optional name and layer.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: An empty 3D group node
func (c node3dBase) Create(ctx context.Context, options osbClient.Node3dCreateOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewNode3dCreateRequest()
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
func (c node3dBase) TimeRange(ctx context.Context, options osbClient.Node3dTimeRangeOptions) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewNode3dTimeRangeRequest(options.Node)
	return c.api().TimeRange(ctx).Node3dTimeRangeRequest(*body).Execute()
}
