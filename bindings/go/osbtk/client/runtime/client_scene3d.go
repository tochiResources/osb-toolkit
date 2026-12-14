package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Scene3d is the clean high-level client.
type Scene3d struct {
	api *osbtk.Scene3dAPIService
}

func NewScene3d(api *osbtk.Scene3dAPIService) *Scene3d {
	return &Scene3d{api: api}
}

func IsScene3d(value any) bool {
	_, ok := value.(*Scene3d)
	return ok
}

// Generate: A `Scene3d.generate` request: a plain 3D scene.
//
// ctx: The request context.
// options: A `Scene3d.generate` request: a plain 3D scene.
//
// returns: Baked command spans
func (c *Scene3d) Generate(ctx context.Context, options clean.Scene3dGenerateOptions) (*osbtk.BakedStoryboard, *http.Response, error) {
	body := osbtk.NewScene3dGenerateRequest(options.Input)
	return c.api.Generate(ctx).Scene3dGenerateRequest(*body).Execute()
}
