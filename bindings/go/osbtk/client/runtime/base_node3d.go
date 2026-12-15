package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// node3dBase is the abstract generated base client for Node3d.
type node3dBase struct {
	api *osbtk.Node3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newNode3dBase(api *osbtk.Node3dService, session *osbtk.ClientSession, owns bool) *node3dBase {
	return &node3dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *node3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *node3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddChild: Append a child node to a 3D group node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 3D group node and return the updated node.
//
// returns: The updated 3D node
func (c *node3dBase) AddChild(ctx context.Context, options osbClient.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// Create: Create an empty 3D group node with an optional name and layer.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: An empty 3D group node
func (c *node3dBase) Create(ctx context.Context, options osbClient.Node3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Node3dCreateRequest(*body).Execute()
}

// TimeRange: Return the 3D node subtree's keyframed time span.
//
// ctx: The request context.
// options: Return the 3D node subtree's keyframed time span.
//
// returns: The node's keyframed span
func (c *node3dBase) TimeRange(ctx context.Context, options osbClient.Node3dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode3dTimeRangeRequest(options.Node)
	return c.api.TimeRange(ctx).Node3dTimeRangeRequest(*body).Execute()
}
