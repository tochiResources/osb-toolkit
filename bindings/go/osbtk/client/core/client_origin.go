package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Origin is the OsbClient high-level client.
type Origin struct {
	api *osbtk.OriginService
}

// NewOrigin creates a Origin OsbClient.
func NewOrigin(api *osbtk.OriginService) *Origin {
	return &Origin{api: api}
}

// IsOrigin reports whether `value` is a `*Origin` client.
func IsOrigin(value any) bool {
	_, ok := value.(*Origin)
	return ok
}

// Call: The origin helper result
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The origin helper result
func (c *Origin) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// GetOriginVector: The Origin.getOriginVector helper result
//
// ctx: The request context.
// options: An origin helper's typed input.
//
// returns: The Origin.getOriginVector helper result
func (c *Origin) GetOriginVector(ctx context.Context, options osbClient.OriginHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewOriginHelperRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	value, resp, err := c.api.GetOriginVector(ctx).OriginHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// InScreenBounds: The Origin.inScreenBounds helper result
//
// ctx: The request context.
// options: An origin helper's typed input.
//
// returns: The Origin.inScreenBounds helper result
func (c *Origin) InScreenBounds(ctx context.Context, options osbClient.OriginHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewOriginHelperRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	value, resp, err := c.api.InScreenBounds(ctx).OriginHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ResolveAnchor: The Origin.resolveAnchor helper result
//
// ctx: The request context.
// options: An origin helper's typed input.
//
// returns: The Origin.resolveAnchor helper result
func (c *Origin) ResolveAnchor(ctx context.Context, options osbClient.OriginHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewOriginHelperRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	value, resp, err := c.api.ResolveAnchor(ctx).OriginHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ResolveAnchor3d: The Origin.resolveAnchor3d helper result
//
// ctx: The request context.
// options: An origin helper's typed input.
//
// returns: The Origin.resolveAnchor3d helper result
func (c *Origin) ResolveAnchor3d(ctx context.Context, options osbClient.OriginHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewOriginHelperRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.OriginOffset != nil {
		body.SetOriginOffset(*options.OriginOffset)
	}
	if options.Position != nil {
		body.SetPosition(*options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(*options.Rotation)
	}
	if options.Size != nil {
		body.SetSize(*options.Size)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	value, resp, err := c.api.ResolveAnchor3d(ctx).OriginHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
