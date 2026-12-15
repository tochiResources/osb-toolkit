package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Procedural is the clean high-level client.
type Procedural struct {
	api *osbtk.ProceduralService
}

// NewProcedural creates a Procedural clean client.
func NewProcedural(api *osbtk.ProceduralService) *Procedural {
	return &Procedural{api: api}
}

// IsProcedural reports whether `value` is a `*Procedural` client.
func IsProcedural(value any) bool {
	_, ok := value.(*Procedural)
	return ok
}

// Generate: The generated sprite manifest
//
// ctx: The request context.
// options: A `Procedural.generate` request.
//
// returns: The generated sprite manifest
func (c *Procedural) Generate(ctx context.Context, options clean.SpriteGenerateOptions) (*osbtk.SpriteManifestResult, *http.Response, error) {
	body := osbtk.NewSpriteGenerateRequest(options.Anchor, options.BitmapSize, options.Context, options.OutDir, options.Projection, options.SourcePath)
	return c.api.Generate(ctx).SpriteGenerateRequest(*body).Execute()
}
