package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Scene2d is the clean high-level client.
type Scene2d struct {
	api *osbtk.Scene2dAPIService
}

func NewScene2d(api *osbtk.Scene2dAPIService) *Scene2d {
	return &Scene2d{api: api}
}

func IsScene2d(value any) bool {
	_, ok := value.(*Scene2d)
	return ok
}

// Generate: A `Scene2d.generate` request: a plain 2D scene.
//
// ctx: The request context.
// options: A `Scene2d.generate` request: a plain 2D scene.
//
// returns: The baked 2D storyboard
func (c *Scene2d) Generate(ctx context.Context, options clean.Scene2dGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewScene2dGenerateRequest(options.Input)
	return c.api.Generate(ctx).Scene2dGenerateRequest(*body).Execute()
}
