package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// subdivisionBase is the stateless generated base client for Subdivision.
type subdivisionBase struct{}

// api returns the generated Subdivision service bound to the shared stateless native bridge.
func (c subdivisionBase) api() *osbtk.SubdivisionService {
	return osbtk.StatelessAPI().SubdivisionAPI
}

// Sprite: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// ctx: The request context.
// options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// returns: The subdivision cells
func (c subdivisionBase) Sprite(ctx context.Context, options osbClient.SubdivisionOptions) (*osbtk.SubdivisionResult, *http.Response, error) {
	body := osbtk.NewSubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection)
	return c.api().Sprite(ctx).SubdivisionRequest(*body).Execute()
}
