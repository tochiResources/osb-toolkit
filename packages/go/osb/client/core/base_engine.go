package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	"net/http"
)

// engineBase is the stateless generated base client for Engine.
type engineBase struct{}

// api returns the generated Engine service bound to the shared stateless native bridge.
func (c engineBase) api() *osb.EngineService {
	return osb.StatelessAPI().EngineAPI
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
