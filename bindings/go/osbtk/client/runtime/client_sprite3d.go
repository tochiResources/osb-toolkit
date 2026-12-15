package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Sprite3d is the OsbClient high-level client.
type Sprite3d struct {
	api *osbtk.Sprite3dService
}

// NewSprite3d creates a Sprite3d OsbClient.
func NewSprite3d(api *osbtk.Sprite3dService) *Sprite3d {
	return &Sprite3d{api: api}
}

// IsSprite3d reports whether `value` is a `*Sprite3d` client.
func IsSprite3d(value any) bool {
	_, ok := value.(*Sprite3d)
	return ok
}

// Create: Create a 3D sprite node with a texture path, origin and optional additive flag.
//
// ctx: The request context.
// options: Create a 3D sprite node with a texture path, origin and optional additive flag.
//
// returns: A new 3D sprite node
func (c *Sprite3d) Create(ctx context.Context, options osbClient.Sprite3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewSprite3dCreateRequest(options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Sprite3dCreateRequest(*body).Execute()
}
