package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// proceduralBase is the stateless generated base client for Procedural.
type proceduralBase struct{}

// api returns the generated Procedural service bound to the shared stateless native bridge.
func (c proceduralBase) api() *osbtk.ProceduralService {
	return osbtk.StatelessAPI().ProceduralAPI
}

// Generate: Generate procedural sprite resources and return the manifest of written files.
//
// ctx: The request context.
// options: Generate procedural sprite resources and return the manifest of written files.
//
// returns: The generated sprite manifest
func (c proceduralBase) Generate(ctx context.Context, options osbClient.SpriteGenerateOptions) (*osbtk.SpriteManifestResult, *http.Response, error) {
	body := osbtk.NewSpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath)
	return c.api().Generate(ctx).SpriteGenerateRequest(*body).Execute()
}
