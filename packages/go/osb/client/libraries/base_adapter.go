package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// adapterBase is the stateless generated base client for Adapter.
type adapterBase struct{}

// api returns the generated Adapter service bound to the shared stateless native bridge.
func (c adapterBase) api() *osb.AdapterService {
	return osb.StatelessAPI().AdapterAPI
}

// Get: Get an adapter by id.
//
// ctx: The request context.
// options: `Adapter.get` / `Adapter.unregister`.
//
// returns: The adapter
func (c adapterBase) Get(ctx context.Context, options osbClient.AdapterIdOptions) (*osb.AdapterDescriptor, *http.Response, error) {
	body := osb.NewAdapterIdRequest(options.Id)
	return c.api().Get(ctx).AdapterIdRequest(*body).Execute()
}

// List: List the registered adapters: the official `osb`, `ae`, `storybrew` and `aebrew` adapters, then the host-registered ones.
//
// ctx: The request context.
//
// returns: The adapters
func (c adapterBase) List(ctx context.Context) (*osb.AdapterList, *http.Response, error) {
	return c.api().List(ctx).Execute()
}

// Register: Register a host adapter descriptor for this process, replacing one with the same id. Official adapters cannot be replaced.
//
// ctx: The request context.
// options: `Adapter.register`.
//
// returns: The registered adapter
func (c adapterBase) Register(ctx context.Context, options osbClient.AdapterRegisterOptions) (*osb.AdapterDescriptor, *http.Response, error) {
	body := osb.NewAdapterRegisterRequest(options.Adapter)
	return c.api().Register(ctx).AdapterRegisterRequest(*body).Execute()
}

// Unregister: Remove a host adapter. Returns whether one was removed; official adapters cannot be removed.
//
// ctx: The request context.
// options: `Adapter.get` / `Adapter.unregister`.
//
// returns: Whether an adapter was removed
func (c adapterBase) Unregister(ctx context.Context, options osbClient.AdapterIdOptions) (bool, *http.Response, error) {
	body := osb.NewAdapterIdRequest(options.Id)
	value, resp, err := c.api().Unregister(ctx).AdapterIdRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}
