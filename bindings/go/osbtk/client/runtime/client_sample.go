package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Sample is the handle-bound OsbClient.
type Sample struct {
	api    *osbtk.SampleService
	layer  int32
	sample int32
}

// NewSample creates a sample client, optionally bound to a layer/sample handle pair.
func NewSample(api *osbtk.SampleService, handles ...int32) *Sample {
	value := &Sample{api: api}
	if len(handles) >= 2 {
		value.layer = handles[0]
		value.sample = handles[1]
	}
	return value
}

// IsSample reports whether `value` is a `*Sample` client.
func IsSample(value any) bool {
	_, ok := value.(*Sample)
	return ok
}

// Create: Create a sound sample on a target layer and return its handle.
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: The created sample handle
func (c *Sample) Create(ctx context.Context, options osbClient.CreateSampleOptions) (*Sample, *http.Response, error) {
	body := osbtk.NewCreateSampleRequest(options.Path, options.Time)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	handle, resp, err := c.api.Create(ctx).CreateSampleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return NewSample(c.api, handle.Layer, handle.Sample), resp, nil
}

// Info: Return a sample's path, time, volume and exclusion state.
//
// ctx: The request context.
//
// returns: The sample's state and identity
func (c *Sample) Info(ctx context.Context) (*osbtk.SampleInfo, *http.Response, error) {
	body := osbtk.NewSampleHandleRequest(c.layer, c.sample)
	return c.api.Info(ctx).SampleHandleRequest(*body).Execute()
}

// SetExclude: Set whether a sample is excluded from storyboard output.
//
// ctx: The request context.
// options: Set a sample's excluded flag.
//
// returns: The sample excluded flag was updated
func (c *Sample) SetExclude(ctx context.Context, options osbClient.SampleExcludeOptions) (*http.Response, error) {
	body := osbtk.NewSampleExcludeRequest(options.Exclude, c.layer, c.sample)
	_, resp, err := c.api.SetExclude(ctx).SampleExcludeRequest(*body).Execute()
	return resp, err
}

// WriteOsb: Write a sample as its .osb line with optional export settings.
//
// ctx: The request context.
// options: Write one sample to its `.osb` text line with writer settings.
//
// returns: The sample's `.osb` line
func (c *Sample) WriteOsb(ctx context.Context, options osbClient.SampleWriteOsbOptions) (string, *http.Response, error) {
	body := osbtk.NewSampleWriteOsbRequest(c.layer, c.sample)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api.WriteOsb(ctx).SampleWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
