package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// textBase is the abstract generated base client for Text.
type textBase struct {
	api *osbtk.TextService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newTextBase(api *osbtk.TextService, session *osbtk.ClientSession, owns bool) *textBase {
	return &textBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *textBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *textBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Layout: Lay out text against a bitmap glyph atlas and return positioned glyphs.
//
// ctx: The request context.
// options: A text layout/plane request.
//
// returns: The laid-out glyphs
func (c *textBase) Layout(ctx context.Context, options osbClient.TextLayoutOptions) (*osbtk.TextLayoutResult, *http.Response, error) {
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
func (c *textBase) Plane(ctx context.Context, options osbClient.TextLayoutOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTextLayoutRequest(options.Atlas, options.Text)
	if options.LayoutOptions != nil {
		body.SetLayoutOptions(*options.LayoutOptions)
	}
	return c.api.Plane(ctx).TextLayoutRequest(*body).Execute()
}
