package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Orientation is the OsbClient high-level client.
type Orientation struct {
	api *osbtk.OrientationService
}

// NewOrientation creates a Orientation OsbClient.
func NewOrientation(api *osbtk.OrientationService) *Orientation {
	return &Orientation{api: api}
}

// IsOrientation reports whether `value` is a `*Orientation` client.
func IsOrientation(value any) bool {
	_, ok := value.(*Orientation)
	return ok
}

// Resolve: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// ctx: The request context.
// options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// returns: The resolved screen rotation and scale
func (c *Orientation) Resolve(ctx context.Context, options osbClient.OrientationResolveOptions) (*osbtk.ResolvedSpriteOutput, *http.Response, error) {
	body := osbtk.NewOrientationResolveRequest(options.Context, options.Orientation)
	return c.api.Resolve(ctx).OrientationResolveRequest(*body).Execute()
}
