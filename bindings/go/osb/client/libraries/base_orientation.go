package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/bindings/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	"net/http"
)

// orientationBase is the stateless generated base client for Orientation.
type orientationBase struct{}

// api returns the generated Orientation service bound to the shared stateless native bridge.
func (c orientationBase) api() *osb.OrientationService {
	return osb.StatelessAPI().OrientationAPI
}

// Resolve: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// ctx: The request context.
// options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// returns: The resolved screen rotation and scale
func (c orientationBase) Resolve(ctx context.Context, options osbClient.OrientationResolveOptions) (*osb.ResolvedSpriteOutput, *http.Response, error) {
	body := osb.NewOrientationResolveRequest(options.Context, options.Orientation)
	return c.api().Resolve(ctx).OrientationResolveRequest(*body).Execute()
}
