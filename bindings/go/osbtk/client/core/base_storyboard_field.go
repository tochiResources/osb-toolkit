package core

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	"net/http"
)

// storyboardFieldBase is the stateless generated base client for StoryboardField.
type storyboardFieldBase struct{}

// api returns the generated StoryboardField service bound to the shared stateless native bridge.
func (c storyboardFieldBase) api() *osbtk.StoryboardFieldService {
	return osbtk.StatelessAPI().StoryboardFieldAPI
}

// BoundsCompact: The compact storyboard bounds (0, 0) to (640, 480).
func (c storyboardFieldBase) BoundsCompact() *osbtk.Box2 {
	value := osbtk.Box2{Max: osbtk.Vector2{X: 640, Y: 480}, Min: osbtk.Vector2{X: 0, Y: 0}}
	return &value
}

// BoundsWidescreen: The widescreen storyboard bounds (-107, 0) to (747, 480).
func (c storyboardFieldBase) BoundsWidescreen() *osbtk.Box2 {
	value := osbtk.Box2{Max: osbtk.Vector2{X: 747, Y: 480}, Min: osbtk.Vector2{X: -107, Y: 0}}
	return &value
}

// Centre: The storyboard canvas centre (320, 240).
func (c storyboardFieldBase) Centre() *osbtk.Vector2 {
	value := osbtk.Vector2{X: 320, Y: 240}
	return &value
}

// Height: The storyboard height in pixels (480) for both aspect ratios.
func (c storyboardFieldBase) Height() float64 {
	return 480
}

// OffsetWidescreen: The horizontal widescreen margin on each side of the compact canvas (107).
func (c storyboardFieldBase) OffsetWidescreen() float64 {
	return 107
}

// SizeCompact: The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
func (c storyboardFieldBase) SizeCompact() *osbtk.Vector2 {
	value := osbtk.Vector2{X: 640, Y: 480}
	return &value
}

// SizeWidescreen: The widescreen 16:9 storyboard canvas size (854x480).
func (c storyboardFieldBase) SizeWidescreen() *osbtk.Vector2 {
	value := osbtk.Vector2{X: 854, Y: 480}
	return &value
}

// WidthCompact: The compact 4:3 storyboard width in pixels (640).
func (c storyboardFieldBase) WidthCompact() float64 {
	return 640
}

// WidthWidescreen: The widescreen 16:9 storyboard width in pixels (854).
func (c storyboardFieldBase) WidthWidescreen() float64 {
	return 854
}

// GetBoundsCompact: Return the compact storyboard bounds (0, 0) to (640, 480).
//
// ctx: The request context.
//
// returns: The compact storyboard bounds
func (c storyboardFieldBase) GetBoundsCompact(ctx context.Context) (*osbtk.Box2, *http.Response, error) {
	return c.api().GetBoundsCompact(ctx).Execute()
}

// GetBoundsWidescreen: Return the widescreen storyboard bounds (-107, 0) to (747, 480).
//
// ctx: The request context.
//
// returns: The widescreen storyboard bounds
func (c storyboardFieldBase) GetBoundsWidescreen(ctx context.Context) (*osbtk.Box2, *http.Response, error) {
	return c.api().GetBoundsWidescreen(ctx).Execute()
}

// GetSizeCompact: Return the compact 4:3 storyboard canvas size (640x480).
//
// ctx: The request context.
//
// returns: The compact storyboard size (640x480)
func (c storyboardFieldBase) GetSizeCompact(ctx context.Context) (*osbtk.Vector2, *http.Response, error) {
	return c.api().GetSizeCompact(ctx).Execute()
}

// GetSizeWidescreen: Return the widescreen 16:9 storyboard canvas size (854x480).
//
// ctx: The request context.
//
// returns: The widescreen storyboard size (854x480)
func (c storyboardFieldBase) GetSizeWidescreen(ctx context.Context) (*osbtk.Vector2, *http.Response, error) {
	return c.api().GetSizeWidescreen(ctx).Execute()
}
