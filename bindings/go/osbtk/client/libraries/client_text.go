package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Text is the OsbClient high-level client.
type Text struct {
	api *osbtk.TextService
}

// NewText creates a Text OsbClient.
func NewText(api *osbtk.TextService) *Text {
	return &Text{api: api}
}

// IsText reports whether `value` is a `*Text` client.
func IsText(value any) bool {
	_, ok := value.(*Text)
	return ok
}

// Layout: Lay out text against a bitmap glyph atlas and return positioned glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: The laid-out glyphs
func (c *Text) Layout(ctx context.Context, options osbClient.TextLayoutOptions) (*osbtk.TextLayoutResult, *http.Response, error) {
	body := osbtk.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api.Layout(ctx).TextLayoutRequest(*body).Execute()
}

// Plane: Create a 3D text node ready to add to a scene from laid-out glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: A text node ready for a scene
func (c *Text) Plane(ctx context.Context, options osbClient.TextLayoutOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api.Plane(ctx).TextLayoutRequest(*body).Execute()
}
