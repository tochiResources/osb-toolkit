package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// proceduralBase is the stateless generated base client for Procedural.
type proceduralBase struct{}

// api returns the generated Procedural service bound to the shared stateless native bridge.
func (c proceduralBase) api() *osb.ProceduralService {
	return osb.StatelessAPI().ProceduralAPI
}

// Generate: Generate procedural sprite resources and return the manifest of written files.
//
// ctx: The request context.
// options: Generate procedural sprite resources and return the manifest of written files.
//
// returns: The generated sprite manifest
func (c proceduralBase) Generate(ctx context.Context, options osbClient.SpriteGenerateOptions) (*osb.SpriteManifestResult, *http.Response, error) {
	body := osb.NewSpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath)
	return c.api().Generate(ctx).SpriteGenerateRequest(*body).Execute()
}
