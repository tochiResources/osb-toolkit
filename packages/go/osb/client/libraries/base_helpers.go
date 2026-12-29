package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// helpersBase is the stateless generated base client for Helpers.
type helpersBase struct{}

// api returns the generated Helpers service bound to the shared stateless native bridge.
func (c helpersBase) api() *osb.HelpersService {
	return osb.StatelessAPI().HelpersAPI
}

// Call: Dispatch a shared motion-graphics helper by name with a raw input object.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
func (c helpersBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osb.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api().Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Commands: Dispatch a storyboard command helper such as select, shift or merge by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The transformed command list
func (c helpersBase) Commands(ctx context.Context, options osbClient.HelperOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api().Commands(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// Keyframes: Dispatch a keyframe channel helper such as flatten, scale or align by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
func (c helpersBase) Keyframes(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osb.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api().Keyframes(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
