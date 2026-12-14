package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Sample is the clean high-level client.
type Sample struct {
	api *osbtk.SampleService
}

func NewSample(api *osbtk.SampleService) *Sample {
	return &Sample{api: api}
}

func IsSample(value any) bool {
	_, ok := value.(*Sample)
	return ok
}

// Create: Create a sound sample on a layer.
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: Acknowledged
func (c *Sample) Create(ctx context.Context, options clean.CreateSampleOptions) (*http.Response, error) {
	body := osbtk.NewCreateSampleRequest(options.Path, options.Time)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	body.SetLayerHandle(c.handle)
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	_, resp, err := c.api.Create(ctx).CreateSampleRequest(*body).Execute()
	return resp, err
}
