package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Object3d is the OsbClient high-level client.
type Object3d struct {
	api *osbtk.Object3dService
}

// NewObject3d creates a Object3d OsbClient.
func NewObject3d(api *osbtk.Object3dService) *Object3d {
	return &Object3d{api: api}
}

// IsObject3d reports whether `value` is a `*Object3d` client.
func IsObject3d(value any) bool {
	_, ok := value.(*Object3d)
	return ok
}

// AddChild: Append a child to a 3D object node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 3D group node and return the updated node.
//
// returns: The updated 3D node
func (c *Object3d) AddChild(ctx context.Context, options osbClient.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// ParseGltf: Parse a glTF binary or text mesh into a 3D mesh node.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseGltf(ctx context.Context, options osbClient.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseGltf(ctx).ParseBytesRequest(*body).Execute()
}

// ParseObj: Parse Wavefront OBJ text into a 3D mesh node.
//
// ctx: The request context.
// options: A text-based OBJ parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseObj(ctx context.Context, options osbClient.ParseObjOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseObjRequest(options.Text)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseObj(ctx).ParseObjRequest(*body).Execute()
}

// ParseStl: Parse binary or text STL mesh data into a 3D mesh node.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c *Object3d) ParseStl(ctx context.Context, options osbClient.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewParseBytesRequest(options.Bytes)
	if options.ParseOptions != nil {
		body.SetParseOptions(*options.ParseOptions)
	}
	return c.api.ParseStl(ctx).ParseBytesRequest(*body).Execute()
}

// RotationFlip: Apply a rotation-flip operation to a sampled 3D object state.
//
// ctx: The request context.
// options: An `Object3d.rotationFlip` request: optionally negates a state's rotation.
//
// returns: The updated 3D object state
func (c *Object3d) RotationFlip(ctx context.Context, options osbClient.Object3dRotationFlipOptions) (*osbtk.Object3dState, *http.Response, error) {
	body := osbtk.NewObject3dRotationFlipRequest(options.State)
	if options.Flip != nil {
		body.SetFlip(*options.Flip)
	}
	return c.api.RotationFlip(ctx).Object3dRotationFlipRequest(*body).Execute()
}

// StateAt: Sample a 3D object node's world transform, opacity and depth state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D node.
//
// returns: The sampled 3D object state
func (c *Object3d) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osbtk.Object3dState, *http.Response, error) {
	body := osbtk.NewObject3dStateRequest(options.Node, options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}
