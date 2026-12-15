package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// proceduralBase is the abstract generated base client for Procedural.
type proceduralBase struct {
	api *osbtk.ProceduralService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newProceduralBase(api *osbtk.ProceduralService, session *osbtk.ClientSession, owns bool) *proceduralBase {
	return &proceduralBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *proceduralBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *proceduralBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Generate: Generate procedural sprite resources and return the manifest of written files.
//
// ctx: The request context.
// options: Generate procedural sprite resources and return the manifest of written files.
//
// returns: The generated sprite manifest
func (c *proceduralBase) Generate(ctx context.Context, options osbClient.SpriteGenerateOptions) (*osbtk.SpriteManifestResult, *http.Response, error) {
	body := osbtk.NewSpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath)
	return c.api.Generate(ctx).SpriteGenerateRequest(*body).Execute()
}
