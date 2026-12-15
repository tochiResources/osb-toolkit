package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// object2dBase is the abstract generated base client for Object2d.
type object2dBase struct {
	api *osbtk.Object2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newObject2dBase(api *osbtk.Object2dService, session *osbtk.ClientSession, owns bool) *object2dBase {
	return &object2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *object2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *object2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddChild: Append a child to a 2D object node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 2D group node and return the updated node.
//
// returns: The updated 2D node
func (c *object2dBase) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// StateAt: Sample a 2D object node's transform, opacity and color state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: The sampled 2D object state
func (c *object2dBase) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osbtk.Object2dState, *http.Response, error) {
	body := osbtk.NewObject2dStateRequest(options.Node, options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}
