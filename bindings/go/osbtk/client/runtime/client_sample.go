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
// returns: The new sample handle
func (c *Sample) Create(ctx context.Context, options clean.CreateSampleOptions) (*osbtk.SampleHandle, *http.Response, error) {
	body := osbtk.NewCreateSampleRequest(options.Path, options.Time)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	value, resp, err := c.api.Create(ctx).CreateSampleRequest(*body).Execute()
	return value, resp, err
}

// Info: A sound-sample handle pair.
//
// ctx: The request context.
//
// returns: The sample's state and identity
func (c *Sample) Info(ctx context.Context) (*osbtk.SampleInfo, *http.Response, error) {
	body := osbtk.NewSampleHandleRequest(c.handle, c.handle)
	return c.api.Info(ctx).SampleHandleRequest(*body).Execute()
}

// SetExclude: Set a sample's excluded flag.
//
// ctx: The request context.
// options: Set a sample's excluded flag.
//
// returns: Acknowledged
func (c *Sample) SetExclude(ctx context.Context, options clean.SampleExcludeOptions) (*http.Response, error) {
	body := osbtk.NewSampleExcludeRequest(options.Exclude, c.handle, c.handle)
	_, resp, err := c.api.SetExclude(ctx).SampleExcludeRequest(*body).Execute()
	return resp, err
}

// WriteOsb: Write one sample to its `.osb` text line with writer settings.
//
// ctx: The request context.
// options: Write one sample to its `.osb` text line with writer settings.
//
// returns: The sample's `.osb` line
func (c *Sample) WriteOsb(ctx context.Context, options clean.SampleWriteOsbOptions) (string, *http.Response, error) {
	body := osbtk.NewSampleWriteOsbRequest(c.handle, c.handle)
	if options.Export != nil {
		body.SetExport(*options.Export)
	}
	value, resp, err := c.api.WriteOsb(ctx).SampleWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
