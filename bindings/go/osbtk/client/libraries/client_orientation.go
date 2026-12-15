package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Orientation is the clean high-level client.
type Orientation struct {
	api *osbtk.OrientationService
}

func NewOrientation(api *osbtk.OrientationService) *Orientation {
	return &Orientation{api: api}
}

func IsOrientation(value any) bool {
	_, ok := value.(*Orientation)
	return ok
}

// Resolve: The resolved screen rotation and scale
//
// ctx: The request context.
// options: An `Orientation.resolve` request.
//
// returns: The resolved screen rotation and scale
func (c *Orientation) Resolve(ctx context.Context, options clean.OrientationResolveOptions) (*osbtk.ResolvedSpriteOutput, *http.Response, error) {
	body := osbtk.NewOrientationResolveRequest(options.Context, options.Orientation)
	return c.api.Resolve(ctx).OrientationResolveRequest(*body).Execute()
}
