package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Sprite2d is the OsbClient high-level client.
type Sprite2d struct {
	api *osbtk.Sprite2dService
}

// NewSprite2d creates a Sprite2d OsbClient.
func NewSprite2d(api *osbtk.Sprite2dService) *Sprite2d {
	return &Sprite2d{api: api}
}

// IsSprite2d reports whether `value` is a `*Sprite2d` client.
func IsSprite2d(value any) bool {
	_, ok := value.(*Sprite2d)
	return ok
}

// Create: Create a 2D sprite node with a texture path, origin and optional position.
//
// ctx: The request context.
// options: A `Scene2d.createSprite` request: a sprite leaf.
//
// returns: A new 2D sprite node
func (c *Sprite2d) Create(ctx context.Context, options osbClient.Scene2dCreateSpriteOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewScene2dCreateSpriteRequest(options.Origin, options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	return c.api.Create(ctx).Scene2dCreateSpriteRequest(*body).Execute()
}
