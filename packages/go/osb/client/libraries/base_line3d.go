package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// line3dBase is the stateless generated base client for Line3d.
type line3dBase struct {
	sprite3dBase
}

// api returns the generated Line3d service bound to the shared stateless native bridge.
func (c line3dBase) api() *osb.Line3dService {
	return osb.StatelessAPI().Line3dAPI
}

// Create: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 3D line node
func (c line3dBase) Create(ctx context.Context, options osbClient.Line3dCreateOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().Create(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateEx: Create an extended 3D line node with separate cap, edge and thickness settings.
//
// ctx: The request context.
// options: A `Line3d.createEx` request (extended line with separate start/end thickness).
//
// returns: A new extended 3D line node
func (c line3dBase) CreateEx(ctx context.Context, options osbClient.Line3dExCreateOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewLine3dExCreateRequest(options.TexturePath)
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
	return c.api().CreateEx(ctx).Line3dExCreateRequest(*body).Execute()
}
