package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Object2d is the OsbClient high-level client.
type Object2d struct {
	api *osbtk.Object2dService
}

// NewObject2d creates a Object2d OsbClient.
func NewObject2d(api *osbtk.Object2dService) *Object2d {
	return &Object2d{api: api}
}

// IsObject2d reports whether `value` is a `*Object2d` client.
func IsObject2d(value any) bool {
	_, ok := value.(*Object2d)
	return ok
}

// AddChild: Append a child to a 2D object node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 2D group node and return the updated node.
//
// returns: The updated 2D node
func (c *Object2d) AddChild(ctx context.Context, options osbClient.Node2dAddChildOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewNode2dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node2dAddChildRequest(*body).Execute()
}

// StateAt: Sample a 2D object node's transform, opacity and color state at a time.
//
// ctx: The request context.
// options: A request to sample a 2D node.
//
// returns: The sampled 2D object state
func (c *Object2d) StateAt(ctx context.Context, options osbClient.Object2dStateOptions) (*osbtk.Object2dState, *http.Response, error) {
	body := osbtk.NewObject2dStateRequest(options.Node, options.Time)
	return c.api.StateAt(ctx).Object2dStateRequest(*body).Execute()
}
