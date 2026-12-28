package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// engineBase is the stateless generated base client for Engine.
type engineBase struct{}

// api returns the generated Engine service bound to the shared stateless native bridge.
func (c engineBase) api() *osb.EngineService {
	return osb.StatelessAPI().EngineAPI
}

// ConfigureMemory: Change the process-wide memory limits: the cache cap (applied at once) and when an idle runtime releases retained memory. Native SDKs drop their caches; the WASM SDK starts a fresh instance when no handle is open. Absent fields keep their value.
//
// ctx: The request context.
// options: `Engine.configureMemory`: the limits to change; absent fields keep their value.
//
// returns: The effective limits
func (c engineBase) ConfigureMemory(ctx context.Context, options osbClient.EngineConfigureMemoryOptions) (*osb.MemoryLimits, *http.Response, error) {
	body := osb.NewEngineConfigureMemoryRequest()
	if options.CacheBytes != nil {
		body.SetCacheBytes(*options.CacheBytes)
	}
	if options.RecycleBytes != nil {
		body.SetRecycleBytes(*options.RecycleBytes)
	}
	if options.RecycleIdleMs != nil {
		body.SetRecycleIdleMs(*options.RecycleIdleMs)
	}
	return c.api().ConfigureMemory(ctx).EngineConfigureMemoryRequest(*body).Execute()
}

// MemoryUsage: Report what the toolkit holds in memory: cached bytes and entries, the reserved WASM linear memory (WASM only), open stateful handles and the current memory limits.
//
// ctx: The request context.
//
// returns: The memory usage
func (c engineBase) MemoryUsage(ctx context.Context) (*osb.MemoryUsage, *http.Response, error) {
	return c.api().MemoryUsage(ctx).Execute()
}

// ReleaseMemory: Drop the toolkit's in-memory caches now (disk caches are kept).
//
// ctx: The request context.
//
// returns: The released bytes
func (c engineBase) ReleaseMemory(ctx context.Context) (*osb.MemoryRelease, *http.Response, error) {
	return c.api().ReleaseMemory(ctx).Execute()
}

// Version: Return the native osbTK engine version string.
//
// ctx: The request context.
//
// returns: The runtime version
func (c engineBase) Version(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api().Version(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Version, resp, nil
}
