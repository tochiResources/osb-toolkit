package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// orientationBase is the stateless generated base client for Orientation.
type orientationBase struct{}

// api returns the generated Orientation service bound to the shared stateless native bridge.
func (c orientationBase) api() *osbtk.OrientationService {
	return osbtk.StatelessAPI().OrientationAPI
}

// Resolve: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// ctx: The request context.
// options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// returns: The resolved screen rotation and scale
func (c orientationBase) Resolve(ctx context.Context, options osbClient.OrientationResolveOptions) (*osbtk.ResolvedSpriteOutput, *http.Response, error) {
	body := osbtk.NewOrientationResolveRequest(options.Context, options.Orientation)
	return c.api().Resolve(ctx).OrientationResolveRequest(*body).Execute()
}
