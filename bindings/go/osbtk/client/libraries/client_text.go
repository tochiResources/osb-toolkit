package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Text is the clean high-level client.
type Text struct {
	api *osbtk.TextService
}

// NewText creates a Text clean client.
func NewText(api *osbtk.TextService) *Text {
	return &Text{api: api}
}

// IsText reports whether `value` is a `*Text` client.
func IsText(value any) bool {
	_, ok := value.(*Text)
	return ok
}

// Layout: The laid-out glyphs
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: The laid-out glyphs
func (c *Text) Layout(ctx context.Context, options clean.TextLayoutOptions) (*osbtk.TextLayoutResult, *http.Response, error) {
	body := osbtk.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api.Layout(ctx).TextLayoutRequest(*body).Execute()
}

// Plane: A text node ready for a scene
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: A text node ready for a scene
func (c *Text) Plane(ctx context.Context, options clean.TextLayoutOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api.Plane(ctx).TextLayoutRequest(*body).Execute()
}
