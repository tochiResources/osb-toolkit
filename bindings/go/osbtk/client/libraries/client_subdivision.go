package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Subdivision is the OsbClient high-level client.
type Subdivision struct {
	api *osbtk.SubdivisionService
}

// NewSubdivision creates a Subdivision OsbClient.
func NewSubdivision(api *osbtk.SubdivisionService) *Subdivision {
	return &Subdivision{api: api}
}

// IsSubdivision reports whether `value` is a `*Subdivision` client.
func IsSubdivision(value any) bool {
	_, ok := value.(*Subdivision)
	return ok
}

// Sprite: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// ctx: The request context.
// options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// returns: The subdivision cells
func (c *Subdivision) Sprite(ctx context.Context, options osbClient.SubdivisionOptions) (*osbtk.SubdivisionResult, *http.Response, error) {
	body := osbtk.NewSubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection)
	return c.api.Sprite(ctx).SubdivisionRequest(*body).Execute()
}
