package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Line3d is the OsbClient high-level client.
type Line3d struct {
	api *osbtk.Line3dService
}

// NewLine3d creates a Line3d OsbClient.
func NewLine3d(api *osbtk.Line3dService) *Line3d {
	return &Line3d{api: api}
}

// IsLine3d reports whether `value` is a `*Line3d` client.
func IsLine3d(value any) bool {
	_, ok := value.(*Line3d)
	return ok
}

// Create: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 3D line node
func (c *Line3d) Create(ctx context.Context, options osbClient.Line3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateEx: Create an extended 3D line node with separate cap, edge and thickness settings.
//
// ctx: The request context.
// options: A `Line3d.createEx` request (extended line with separate start/end thickness).
//
// returns: A new extended 3D line node
func (c *Line3d) CreateEx(ctx context.Context, options osbClient.Line3dExCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dExCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.CapOverlap != nil {
		body.SetCapOverlap(*options.CapOverlap)
	}
	if options.CapSprite != nil {
		body.SetCapSprite(*options.CapSprite)
	}
	if options.EdgeOverlap != nil {
		body.SetEdgeOverlap(*options.EdgeOverlap)
	}
	if options.EdgeSprite != nil {
		body.SetEdgeSprite(*options.EdgeSprite)
	}
	if options.EnableEndCap != nil {
		body.SetEnableEndCap(*options.EnableEndCap)
	}
	if options.EnableStartCap != nil {
		body.SetEnableStartCap(*options.EnableStartCap)
	}
	if options.EndThickness != nil {
		body.SetEndThickness(*options.EndThickness)
	}
	if options.OrientedCaps != nil {
		body.SetOrientedCaps(*options.OrientedCaps)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.StartThickness != nil {
		body.SetStartThickness(*options.StartThickness)
	}
	return c.api.CreateEx(ctx).Line3dExCreateRequest(*body).Execute()
}
