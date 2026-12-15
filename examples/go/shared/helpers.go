// Shared fixtures and host helpers for the Go SDK examples.
package shared

import (
	"encoding/binary"
	"encoding/json"
	"fmt"
	"math"
	"os"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

const OSU = `osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Go Examples
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
`

const OSB = `[Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240
`

// RGB is the shared example colour.
var RGB = osbtk.Color4{R: 1, G: 0.5, B: 0.25, A: 1}

// IdentityMatrix is the 4x4 identity matrix.
var IdentityMatrix = osbtk.Matrix4{M: []float64{
	1, 0, 0, 0,
	0, 1, 0, 0,
	0, 0, 1, 0,
	0, 0, 0, 1,
}}

// CameraContext returns the shared projected sprite context used by 3D helpers.
func CameraContext() osbtk.ProjectionContextInput {
	return osbtk.ProjectionContextInput{
		Wvp: IdentityMatrix,
		Camera: osbtk.Camera3dState{
			ViewProjection:  IdentityMatrix,
			AspectRatio:     1,
			FocusDistance:   1,
			ResolutionScale: 1,
			NearClip:        0,
			NearFade:        0,
			FarFade:         100,
			FarClip:         100,
			DofFocus:        0,
			DofRange:        0,
			DofMaxBlur:      0,
		},
		SpriteScale: osbtk.Vector2{X: 1, Y: 1},
		WorldScale:  osbtk.Vector3{X: 1, Y: 1, Z: 1},
		RotationXyz: osbtk.Vector3{X: 0, Y: 0, Z: 0},
		W:           1,
	}
}

// Attempt runs a filesystem- or host-backed operation, capturing failures as an
// `unavailable` entry instead of aborting the example.
func Attempt[T any](label string, run func() (T, error)) any {
	value, err := run()
	if err != nil {
		return map[string]any{"unavailable": fmt.Sprintf("%s: %v", label, err)}
	}
	return value
}

// Ptr returns a pointer to value.
func Ptr[T any](value T) *T {
	return &value
}

// Call runs an options-based client call and captures failures.
func Call[T any](run func(T) (any, error), options T) any {
	value, err := run(options)
	if err != nil {
		return map[string]any{"error": err.Error()}
	}
	return value
}

// Channel returns the shared 2D keyframe channel fixture.
func Channel() osbtk.Channel2d {
	var channel osbtk.Channel2d
	if err := json.Unmarshal([]byte(`{"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}`), &channel); err != nil {
		panic(err)
	}
	return channel
}

// ColorChannel returns the shared color keyframe channel fixture.
func ColorChannel() osbtk.Channel2d {
	var channel osbtk.Channel2d
	if err := json.Unmarshal([]byte(`{"keys":[{"time":0,"value":[1,0,0,1]},{"time":100,"value":[0,0,1,1]}]}`), &channel); err != nil {
		panic(err)
	}
	return channel
}

// Timeline returns the shared timeline fixture.
func Timeline() osbtk.TimelineTree {
	var timeline osbtk.TimelineTree
	if err := json.Unmarshal([]byte(`{"clips":[{"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},{"start":200,"channel":{"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}}]}`), &timeline); err != nil {
		panic(err)
	}
	return timeline
}

// CreateTempRoot creates a deterministic temporary directory for an example.
func CreateTempRoot(name string) string {
	root := filepath.Join(os.TempDir(), "osbtk-go-examples", name)
	if err := os.RemoveAll(root); err != nil {
		panic(err)
	}
	if err := os.MkdirAll(root, 0o755); err != nil {
		panic(err)
	}
	return root
}

// RemoveDirAll removes a temporary example directory.
func RemoveDirAll(path string) {
	_ = os.RemoveAll(path)
}

// WriteText writes text to path.
func WriteText(path string, text string) error {
	return os.WriteFile(path, []byte(text), 0o644)
}

// ReadText reads a text file.
func ReadText(path string) (string, error) {
	data, err := os.ReadFile(path)
	if err != nil {
		return "", err
	}
	return string(data), nil
}

// WriteWav writes a short mono 440 Hz WAV file for audio examples.
func WriteWav(path string) error {
	const sampleRate = 8000
	const samples = 800
	bytes := make([]byte, 44+samples*2)
	copy(bytes[0:4], "RIFF")
	binary.LittleEndian.PutUint32(bytes[4:8], uint32(36+samples*2))
	copy(bytes[8:16], "WAVEfmt ")
	binary.LittleEndian.PutUint32(bytes[16:20], 16)
	binary.LittleEndian.PutUint16(bytes[20:22], 1)
	binary.LittleEndian.PutUint16(bytes[22:24], 1)
	binary.LittleEndian.PutUint32(bytes[24:28], sampleRate)
	binary.LittleEndian.PutUint32(bytes[28:32], sampleRate*2)
	binary.LittleEndian.PutUint16(bytes[32:34], 2)
	binary.LittleEndian.PutUint16(bytes[34:36], 16)
	copy(bytes[36:40], "data")
	binary.LittleEndian.PutUint32(bytes[40:44], samples*2)
	for i := 0; i < samples; i++ {
		value := int16(math.Round(math.Sin((float64(i)/sampleRate)*2*math.Pi*440) * 12000))
		binary.LittleEndian.PutUint16(bytes[44+i*2:46+i*2], uint16(value))
	}
	return os.WriteFile(path, bytes, 0o644)
}

// Print writes a value as deterministic indented JSON.
func Print(value any) {
	data, err := json.MarshalIndent(value, "", "  ")
	if err != nil {
		fmt.Printf("%+v\n", value)
		return
	}
	fmt.Println(string(data))
}

// ScalarCommandValue wraps a scalar command endpoint.
func ScalarCommandValue(value float64) osbtk.CommandValue {
	return osbtk.CommandValue{
		BakedValueOneOf: &osbtk.BakedValueOneOf{Kind: "scalar", Value: value},
	}
}

// VectorCommandValue wraps a 2D command endpoint.
func VectorCommandValue(x, y float64) osbtk.CommandValue {
	return osbtk.CommandValue{
		BakedValueOneOf1: &osbtk.BakedValueOneOf1{
			Kind:  "vector2",
			Value: osbtk.Vector2{X: x, Y: y},
		},
	}
}

// ColorCommandValue wraps a colour command endpoint.
func ColorCommandValue(color osbtk.Color4) osbtk.CommandValue {
	return osbtk.CommandValue{
		CommandValueOneOf: &osbtk.CommandValueOneOf{Kind: "color", Value: color},
	}
}
