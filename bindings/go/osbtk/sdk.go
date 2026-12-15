// Package osbtk is the typed Go SDK over the osbTK native engine. The models and services in this package are generated from the
// OpenAPI contract in `crates/osb-api`; this file wraps the native C ABI with
// `purego` (no cgo) and holds the entry point and shared SDK lifecycle types.
// The per-library facades live in `library_*.go`; the composed OsbClient
// surface is the `clientkit` subpackage.
package osbtk

import (
	"net/http"
)

// Client builds the generated bridge client, wired to the native bridge.
func Client() (*ClientAPI, error) {
	library, err := loadNative()
	if err != nil {
		return nil, err
	}
	configuration := NewConfiguration()
	configuration.HTTPClient = &http.Client{Transport: bridgeTransport{exec: library.callExec}}
	return NewClientAPI(configuration), nil
}

// Disposable is implemented by SDK objects that own native resources and can
// release them with Close.
type Disposable interface {
	Close()
}

// StoryboardOptions holds the global options for the runtime initialized by
// CreateStoryboard. Zero values use the defaults (640x480, Dispose true).
type StoryboardOptions struct {
	Width  float64
	Height float64
	// Dispose controls whether the runtime is closed after the callback
	// completes. Nil uses the default (true); set to false to keep the runtime
	// alive for the caller to close explicitly.
	Dispose *bool
}

// DefaultStoryboardOptions returns the default storyboard options (640x480).
func DefaultStoryboardOptions() StoryboardOptions {
	return StoryboardOptions{Width: 640, Height: 480}
}
