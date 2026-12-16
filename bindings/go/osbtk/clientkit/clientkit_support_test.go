package clientkit_test

import (
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"testing"
)

func newClient(t *testing.T) *clientkit.Client {
	t.Helper()
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	return client
}

func stringPtr(value string) *string { return &value }
func int32Ptr(value int32) *int32    { return &value }

func float64Ptr(value float64) *float64 { return &value }
