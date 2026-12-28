// Shared fixtures and host helpers for the Go SDK examples.
package helpers

import (
	"encoding/binary"
	"encoding/json"
	"fmt"
	"math"
	"os"
	"path/filepath"
	goruntime "runtime"
	"strings"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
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
var RGB = osb.Color4FromRgb(1, 0.5, 0.25)

// IdentityMatrix is the 4x4 identity matrix.
var IdentityMatrix = osb.Matrix4Identity

// FixtureMapset returns the repository's Angelic Layer fixture mapset directory.
func FixtureMapset() string {
	_, file, _, ok := goruntime.Caller(0)

	if !ok {
		panic("osb examples: cannot resolve the fixture mapset path")
	}

	return filepath.Clean(
		filepath.Join(filepath.Dir(file), "..", "..", "fixtures", "storyboards", "2301567"),
	)
}

// PrepareAngelicAssetRoot creates a clean temporary asset root so
// runtime-generated textures such as lyric glyphs resolve outside the fixture
// mapset tree.
func PrepareAngelicAssetRoot() (string, error) {
	root := filepath.Join(os.TempDir(), "osbtk-go-angelic-layer")

	if err := os.RemoveAll(root); err != nil {
		return "", err
	}

	if err := os.MkdirAll(root, 0o755); err != nil {
		return "", err
	}

	return root, nil
}

// CameraContext returns the shared projected sprite context used by 3D helpers.
func CameraContext() osb.ProjectionContext {
	return osb.ProjectionContext{
		Wvp: IdentityMatrix,
		Camera: osb.Camera3dState{
			ViewProjection:  Ptr(IdentityMatrix),
			AspectRatio:     Ptr(1.0),
			FocusDistance:   Ptr(1.0),
			ResolutionScale: Ptr(1.0),
			NearClip:        Ptr(0.0),
			NearFade:        Ptr(0.0),
			FarFade:         Ptr(100.0),
			FarClip:         Ptr(100.0),
			DofFocus:        Ptr(0.0),
			DofRange:        Ptr(0.0),
			DofMaxBlur:      Ptr(0.0),
		},

		SpriteScale: osb.Vector2One,
		WorldScale:  osb.Vector3One,
		RotationXyz: osb.Vector3Zero,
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

// AsModel converts a runtime client value into the requested generated model.
func AsModel[T any](value any) T {
	if typed, ok := value.(T); ok {
		return typed
	}

	var model T
	raw, err := json.Marshal(value)
	if err != nil {
		panic(err)
	}

	if err := json.Unmarshal(raw, &model); err != nil {
		if strings.Contains(err.Error(), "required property index") {
			var object map[string]any

			if err := json.Unmarshal(raw, &object); err == nil {
				if _, ok := object["index"]; !ok {
					object["index"] = 0

					if fixed, err := json.Marshal(object); err == nil {
						if retry := json.Unmarshal(fixed, &model); retry == nil {
							return model
						}
					}
				}
			}
		}

		panic(err)
	}

	return model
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
func Channel() osb.Channel2d {
	var channel osb.Channel2d

	if err := json.Unmarshal(
		[]byte(`{"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}`),
		&channel,
	); err != nil {
		panic(err)
	}

	return channel
}

// ColorChannel returns the shared color keyframe channel fixture.
func ColorChannel() osb.Channel2d {
	var channel osb.Channel2d

	if err := json.Unmarshal(
		[]byte(`{"keys":[{"time":0,"value":[1,0,0,1]},{"time":100,"value":[0,0,1,1]}]}`),
		&channel,
	); err != nil {
		panic(err)
	}

	return channel
}

// Timeline returns the shared timeline fixture.
func Timeline() osb.TimelineTree {
	var timeline osb.TimelineTree

	if err := json.Unmarshal(
		[]byte(
			`{"clips":[{"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},{"start":200,"channel":{"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}}]}`,
		),

		&timeline,
	); err != nil {
		panic(err)
	}

	return timeline
}

// CreateTempRoot creates a deterministic temporary directory for an example.
func CreateTempRoot(name string) string {
	root := filepath.Join(os.TempDir(), "osb-go-examples", name)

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
