package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Origin is the clean high-level client.
type Origin struct {
	api *osbtk.OriginService
}

func NewOrigin(api *osbtk.OriginService) *Origin {
	return &Origin{api: api}
}

func IsOrigin(value any) bool {
	_, ok := value.(*Origin)
	return ok
}

// Call: A motion-graphics helper call: a helper `name` plus its input.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The origin helper result
func (c *Origin) Call(ctx context.Context, options clean.HelperOptions) (any, *http.Response, error) {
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
