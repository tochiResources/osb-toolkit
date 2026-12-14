package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Keyframe is the clean high-level client.
type Keyframe struct {
	api *osbtk.KeyframeService
}

func NewKeyframe(api *osbtk.KeyframeService) *Keyframe {
	return &Keyframe{api: api}
}

func IsKeyframe(value any) bool {
	_, ok := value.(*Keyframe)
	return ok
}

// Call: A motion-graphics helper call: a helper `name` plus its input.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe helper result
func (c *Keyframe) Call(ctx context.Context, options clean.HelperOptions) (any, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
