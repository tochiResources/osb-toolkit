package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// textBase is the stateless generated base client for Text.
type textBase struct{}

// api returns the generated Text service bound to the shared stateless native bridge.
func (c textBase) api() *osb.TextService {
	return osb.StatelessAPI().TextAPI
}

// Layout: Lay out text against a bitmap glyph atlas and return positioned glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: The laid-out glyphs
func (c textBase) Layout(ctx context.Context, options osbClient.TextLayoutOptions) (*osb.TextLayoutResult, *http.Response, error) {
	body := osb.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api().Layout(ctx).TextLayoutRequest(*body).Execute()
}

// Plane: Create a 3D text node ready to add to a scene from laid-out glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: A text node ready for a scene
func (c textBase) Plane(ctx context.Context, options osbClient.TextLayoutOptions) (*osb.Node3d, *http.Response, error) {
	body := osb.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api().Plane(ctx).TextLayoutRequest(*body).Execute()
}
