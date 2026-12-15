package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// node2dBase is the abstract generated base client for Node2d.
type node2dBase struct {
	api *osbtk.Node2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newNode2dBase(api *osbtk.Node2dService, session *osbtk.ClientSession, owns bool) *node2dBase {
	return &node2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *node2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *node2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddChild: Append a child node to a 2D group node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 2D group node and return the updated node.
//
// returns: The updated 2D node
func (c *node2dBase) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// Create: Create an empty 2D group node with an optional name and layer.
//
// ctx: The request context.
// options: Create an empty 2D group node with an optional name and layer.
//
// returns: An empty 2D group node
func (c *node2dBase) Create(ctx context.Context, options osbClient.Node2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Node2dCreateRequest(*body).Execute()
}

// TimeRange: Return the 2D node subtree's keyframed time span.
//
// ctx: The request context.
// options: Return the 2D node subtree's keyframed time span.
//
// returns: The node's keyframed span
func (c *node2dBase) TimeRange(ctx context.Context, options osbClient.Node2dTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewNode2dTimeRangeRequest(options.Node)
	return c.api.TimeRange(ctx).Node2dTimeRangeRequest(*body).Execute()
}
