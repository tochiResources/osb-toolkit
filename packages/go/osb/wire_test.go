package osb

import (
	"encoding/hex"
	"io"
	"net/http"
	"strings"
	"testing"
)

func TestWireConformanceVector(t *testing.T) {
	value := map[string]any{
		"a": []any{int64(1), "x", true, nil},
		"b": int64(-2),
		"c": 1.5,
	}
	encoded, err := EncodeWireValue(value)
	if err != nil {
		t.Fatal(err)
	}
	want := "0903000000010000006108040000000301000000000000000601000000780200010000006203feffffffffffffff010000006305000000000000f83f"
	if hex.EncodeToString(encoded) != want {
		t.Fatalf("wire vector mismatch: %s", hex.EncodeToString(encoded))
	}
	decoded, err := DecodeWireValue(encoded)
	if err != nil {
		t.Fatal(err)
	}
	if _, ok := decoded.(map[string]any); !ok {
		t.Fatalf("unexpected decoded value: %#v", decoded)
	}
}

func TestRawClientAndGenerator(t *testing.T) {
	client := RawClient{}
	frames, err := client.Call(map[string]any{"op": "Engine.version"})
	if err != nil {
		t.Fatal(err)
	}
	var result *RawFrame
	for index := range frames {
		if frames[index].Kind == WireFrameResult {
			result = &frames[index]
			break
		}
	}
	if result == nil {
		t.Fatal("missing result frame")
	}
	values, ok := result.Value.(map[string]any)
	if !ok || values["version"] == nil {
		t.Fatalf("unexpected result: %#v", result.Value)
	}

	generator, err := client.Open(map[string]any{"op": "Engine.version"})
	if err != nil {
		t.Fatal(err)
	}
	defer generator.Close()
	count := 0
	for {
		_, ok, err := generator.Next()
		if err != nil {
			t.Fatal(err)
		}
		if !ok {
			break
		}
		count++
	}
	if count == 0 {
		t.Fatal("generator yielded no frames")
	}
}

func TestBridgeTransportCarriesTypedBodyWithoutJSON(t *testing.T) {
	library, err := loadNative()
	if err != nil {
		t.Fatal(err)
	}
	transport := bridgeTransport{execBinary: library.callExecBinary}
	body := NewTextRequest("osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n")
	buffer, bridgeBody, err := prepareBridgePostBody(transport, body, "application/json")
	if err != nil {
		t.Fatal(err)
	}
	if buffer != nil || bridgeBody == nil {
		t.Fatalf("expected typed binary body, got buffer=%v body=%v", buffer, bridgeBody)
	}
	request, err := http.NewRequest(http.MethodPost, "http://osbtk.invalid/bridge/Parsing.parseOsu", nil)
	if err != nil {
		t.Fatal(err)
	}
	request = attachBridgeBody(request, bridgeBody)
	response, err := transport.RoundTrip(request)
	if err != nil {
		t.Fatal(err)
	}
	defer response.Body.Close()
	raw, err := io.ReadAll(response.Body)
	if err != nil {
		t.Fatal(err)
	}
	if response.StatusCode != http.StatusOK {
		t.Fatalf("status %d: %s", response.StatusCode, raw)
	}
	if !strings.Contains(string(raw), "song.mp3") {
		t.Fatalf("unexpected parse result: %s", raw)
	}
}

func TestBinaryWirePreservesByteFields(t *testing.T) {
	client := RawClient{}
	frames, err := client.Call(map[string]any{
		"op": "Project.pack",
		"entries": []any{
			map[string]any{"path": "a.txt", "bytes": []byte{1, 2, 3}},
		},
	})
	if err != nil {
		t.Fatal(err)
	}
	var packed map[string]any
	for _, frame := range frames {
		if frame.Kind == WireFrameResult {
			packed, _ = frame.Value.(map[string]any)
		}
	}
	bytesValue, ok := packed["bytes"].([]byte)
	if !ok || len(bytesValue) == 0 {
		t.Fatalf("expected raw bytes, got %#v", packed["bytes"])
	}
	listFrames, err := client.Call(map[string]any{"op": "Project.list", "bytes": bytesValue})
	if err != nil {
		t.Fatal(err)
	}
	if len(listFrames) == 0 || listFrames[len(listFrames)-1].Kind != WireFrameResult {
		t.Fatalf("unexpected listing frames: %#v", listFrames)
	}
}
