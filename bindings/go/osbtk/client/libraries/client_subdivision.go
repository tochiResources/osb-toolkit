package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Subdivision is the clean high-level client.
type Subdivision struct {
	api *osbtk.SubdivisionService
}

func NewSubdivision(api *osbtk.SubdivisionService) *Subdivision {
	return &Subdivision{api: api}
}

func IsSubdivision(value any) bool {
	_, ok := value.(*Subdivision)
	return ok
}

// Sprite: A `Subdivision.sprite` request.
//
// ctx: The request context.
// options: A `Subdivision.sprite` request.
//
// returns: The subdivision cells
func (c *Subdivision) Sprite(ctx context.Context, options clean.SubdivisionOptions) (*osbtk.SubdivisionResult, *http.Response, error) {
	body := osbtk.NewSubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection)
	return c.api.Sprite(ctx).SubdivisionRequest(*body).Execute()
}
