package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Procedural is the OsbClient high-level client.
type Procedural struct {
	api *osbtk.ProceduralService
}

// NewProcedural creates a Procedural OsbClient.
func NewProcedural(api *osbtk.ProceduralService) *Procedural {
	return &Procedural{api: api}
}

// IsProcedural reports whether `value` is a `*Procedural` client.
func IsProcedural(value any) bool {
	_, ok := value.(*Procedural)
	return ok
}

// Generate: Generate procedural sprite resources and return the manifest of written files.
//
// ctx: The request context.
// options: Generate procedural sprite resources and return the manifest of written files.
//
// returns: The generated sprite manifest
func (c *Procedural) Generate(ctx context.Context, options osbClient.SpriteGenerateOptions) (*osbtk.SpriteManifestResult, *http.Response, error) {
	body := osbtk.NewSpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath)
	return c.api.Generate(ctx).SpriteGenerateRequest(*body).Execute()
}
