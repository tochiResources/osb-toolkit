package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// object3dBase is the abstract generated base client for Object3d.
type object3dBase struct {
	api *osbtk.Object3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newObject3dBase(api *osbtk.Object3dService, session *osbtk.ClientSession, owns bool) *object3dBase {
	return &object3dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *object3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *object3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AddChild: Append a child to a 3D object node and return the updated node.
//
// ctx: The request context.
// options: Append a child node to a 3D group node and return the updated node.
//
// returns: The updated 3D node
func (c *object3dBase) AddChild(ctx context.Context, options osbClient.Node3dAddChildOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewNode3dAddChildRequest(options.Child, options.Node)
	return c.api.AddChild(ctx).Node3dAddChildRequest(*body).Execute()
}

// ParseGltf: Parse a glTF binary or text mesh into a 3D mesh node.
//
// ctx: The request context.
// options: A binary STL/GLB parsing request.
//
// returns: The parsed mesh node
func (c *object3dBase) ParseGltf(ctx context.Context, options osbClient.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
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
func (c *object3dBase) ParseObj(ctx context.Context, options osbClient.ParseObjOptions) (*osbtk.Node3dInput, *http.Response, error) {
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
func (c *object3dBase) ParseStl(ctx context.Context, options osbClient.ParseBytesOptions) (*osbtk.Node3dInput, *http.Response, error) {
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
func (c *object3dBase) RotationFlip(ctx context.Context, options osbClient.Object3dRotationFlipOptions) (*osbtk.Object3dState, *http.Response, error) {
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
func (c *object3dBase) StateAt(ctx context.Context, options osbClient.Object3dStateOptions) (*osbtk.Object3dState, *http.Response, error) {
	body := osbtk.NewObject3dStateRequest(options.Node, options.Time)
	return c.api.StateAt(ctx).Object3dStateRequest(*body).Execute()
}
