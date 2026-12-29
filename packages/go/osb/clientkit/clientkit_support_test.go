package clientkit_test

import (
	"encoding/json"
	"testing"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func node2dFromValue(t *testing.T, value any) *osb.Node2d {
	t.Helper()
	if node, ok := value.(*osb.Node2d); ok {
		return node
	}
	raw, err := json.Marshal(value)
	if err != nil {
		t.Fatal(err)
	}
	var node osb.Node2d
	if err := json.Unmarshal(raw, &node); err != nil {
		t.Fatal(err)
	}
	return &node
}

func node3dFromValue(t *testing.T, value any) *osb.Node3d {
	t.Helper()
	if node, ok := value.(*osb.Node3d); ok {
		return node
	}
	raw, err := json.Marshal(value)
	if err != nil {
		t.Fatal(err)
	}
	var node osb.Node3d
	if err := json.Unmarshal(raw, &node); err != nil {
		t.Fatal(err)
	}
	return &node
}

func sceneValue(scene2d *osb.Scene2d, scene3d *osb.Scene3d) osb.Scene {
	value := osb.NewScene()
	if scene2d != nil {
		value.SetScene2d(*scene2d)
	}
	if scene3d != nil {
		value.SetScene3d(*scene3d)
	}
	return *value
}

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
