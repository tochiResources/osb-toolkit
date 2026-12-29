// Package osb is the typed Go SDK over the osbTK native engine. The models and services in this package are generated from the
// OpenAPI contract in `crates/osb-api`; this file wraps the native C ABI with
// `purego` (no cgo) and holds the entry point and shared SDK lifecycle types.
// The per-library facades live in `library_*.go`; the composed OsbClient
// surface is the `clientkit` subpackage.
package osb

import (
	"net/http"
)

// Client builds the generated bridge client, wired to the native bridge.
func Client() (*ClientAPI, error) {
	configuration := NewConfiguration()
	configuration.HTTPClient = &http.Client{Transport: bridgeTransport{
		execBinary: func(request []byte) ([]byte, error) {
			library, err := loadNative()
			if err != nil {
				return nil, err
			}
			return library.callExecBinary(request)
		},
	}}
	return NewClientAPI(configuration), nil
}

// Disposable is implemented by SDK objects that own native resources and can
// release them with Close.
type Disposable interface {
	Close()
}
