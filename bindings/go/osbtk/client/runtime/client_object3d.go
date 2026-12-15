package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Object3d is the clean high-level client.
type Object3d struct {
	api *osbtk.Object3dService
}

func NewObject3d(api *osbtk.Object3dService) *Object3d {
	return &Object3d{api: api}
}

func IsObject3d(value any) bool {
	_, ok := value.(*Object3d)
	return ok
}

// AddChild: A `Node3d.addChild` request.
//
// ctx: The request context.
// options: A `Node3d.addChild` request.
//
// returns: The updated 3D node
func (c *Object3d) AddChild(ctx context.Context, options clean.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// ParseGltf: A binary STL/GLB parsing request.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseGltf(ctx context.Context, options clean.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseGltf(ctx).ParseBytesRequest(*body).Execute()
}

// ParseObj: A text-based OBJ parsing request.
//
// ctx: The request context.
// options: A text-based OBJ parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseObj(ctx context.Context, options clean.ParseObjOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseObjRequest(options.Text)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseObj(ctx).ParseObjRequest(*body).Execute()
}

// ParseStl: A binary STL/GLB parsing request.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseStl(ctx context.Context, options clean.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseStl(ctx).ParseBytesRequest(*body).Execute()
}

// RotationFlip: An `Object3d.rotationFlip` request: optionally negates a state's rotation.
//
// ctx: The request context.
// options: An `Object3d.rotationFlip` request: optionally negates a state's rotation.
//
// returns: The updated 3D object state
func (c *Object3d) RotationFlip(ctx context.Context, options clean.Object3dRotationFlipOptions) (*osbtk.Object3dState, *http.Response, error) {
	body := osbtk.NewObject3dRotationFlipRequest(options.State)
	if options.Flip != nil {
		body.SetFlip(*options.Flip)
	}
	return c.api.RotationFlip(ctx).Object3dRotationFlipRequest(*body).Execute()
}

// StateAt: A request to sample a 3D node.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: The sampled 3D object state
func (c *Object3d) StateAt(ctx context.Context, options clean.Object3dStateOptions) (*osbtk.Object3dState, *http.Response, error) {
	body := osbtk.NewObject3dStateRequest(options.Node, options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}
