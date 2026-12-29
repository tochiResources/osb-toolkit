package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// subdivisionBase is the stateless generated base client for Subdivision.
type subdivisionBase struct{}

// api returns the generated Subdivision service bound to the shared stateless native bridge.
func (c subdivisionBase) api() *osb.SubdivisionService {
	return osb.StatelessAPI().SubdivisionAPI
}

// Sprite: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// ctx: The request context.
// options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// returns: The subdivision cells
func (c subdivisionBase) Sprite(ctx context.Context, options osbClient.SubdivisionOptions) (*osb.SubdivisionResult, *http.Response, error) {
	body := osb.NewSubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection)
	return c.api().Sprite(ctx).SubdivisionRequest(*body).Execute()
}
