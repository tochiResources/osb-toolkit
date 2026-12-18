package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// sampleBase is the abstract generated base client for Sample.
type sampleBase struct {
	api         *osb.SampleService
	layer       int32
	sample      int32
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newSampleBase(api *osb.SampleService, session *osb.ClientSession, owns bool, layer, sample int32) *sampleBase {
	return &sampleBase{api: api, session: session, ownsSession: owns, layer: layer, sample: sample}
}

// Close releases this client's native bridge if it owns one.
func (c *sampleBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *sampleBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Layer returns the bound layer handle.
func (c *sampleBase) Layer() int32 {
	return c.layer
}

// Sample returns the bound sample handle.
func (c *sampleBase) Sample() int32 {
	return c.sample
}

// Configure: Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.
//
// ctx: The request context.
// options: Set a sample's static configuration: export flag and in/out points (a sample playing outside them is dropped from output).
//
// returns: The configured sample information
func (c *sampleBase) Configure(ctx context.Context, options osbClient.SampleConfigureOptions) (*osb.SampleInfo, *http.Response, error) {
	body := osb.NewSampleConfigureRequest(c.layer, c.sample)
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.InPoint != nil {
		body.SetInPoint(*options.InPoint)
	}
	if options.OutPoint != nil {
		body.SetOutPoint(*options.OutPoint)
	}
	return c.api.Configure(ctx).SampleConfigureRequest(*body).Execute()
}

// Create: Create a sound sample on a target layer and return its handle.
//
// ctx: The request context.
// options: Create a sound sample on a layer.
//
// returns: The created sample handle
func (c *sampleBase) Create(ctx context.Context, options osbClient.CreateSampleOptions) (*Sample, *http.Response, error) {
	body := osb.NewCreateSampleRequest(options.Path, options.Time)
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
	return newSampleFromSession(c.session, handle.Layer, handle.Sample, false), resp, nil
}

// Info: Return a sample's path, time, volume and exclusion state.
//
// ctx: The request context.
//
// returns: The sample's state and identity
func (c *sampleBase) Info(ctx context.Context) (*osb.SampleInfo, *http.Response, error) {
	body := osb.NewSampleHandleRequest(c.layer, c.sample)
	return c.api.Info(ctx).SampleHandleRequest(*body).Execute()
}

// SetExclude: Set whether a sample is excluded from storyboard output.
//
// ctx: The request context.
// options: Set a sample's excluded flag.
//
// returns: The sample excluded flag was updated
func (c *sampleBase) SetExclude(ctx context.Context, options osbClient.SampleExcludeOptions) (*http.Response, error) {
	body := osb.NewSampleExcludeRequest(options.Exclude, c.layer, c.sample)
	_, resp, err := c.api.SetExclude(ctx).SampleExcludeRequest(*body).Execute()
	return resp, err
}

// WriteOsb: Write a sample as its .osb line with optional export settings.
//
// ctx: The request context.
// options: Write one sample to its `.osb` text line with writer settings.
//
// returns: The sample's `.osb` line
func (c *sampleBase) WriteOsb(ctx context.Context, options osbClient.SampleWriteOsbOptions) (string, *http.Response, error) {
	body := osb.NewSampleWriteOsbRequest(c.layer, c.sample)
	if options.ExportSettings != nil {
		body.SetExportSettings(*options.ExportSettings)
	}
	value, resp, err := c.api.WriteOsb(ctx).SampleWriteOsbRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}
