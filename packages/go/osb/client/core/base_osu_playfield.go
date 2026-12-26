package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// osuPlayfieldBase is the stateless generated base client for OsuPlayfield.
type osuPlayfieldBase struct{}

// api returns the generated OsuPlayfield service bound to the shared stateless native bridge.
func (c osuPlayfieldBase) api() *osb.OsuPlayfieldService {
	return osb.StatelessAPI().OsuPlayfieldAPI
}

// Bottom: The compact playfield bottom-centre origin in storyboard pixels (320, 480).
func (c osuPlayfieldBase) Bottom() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 480}
	return &value
}

// BottomCentre: The compact playfield bottom-centre origin in storyboard pixels (320, 480).
func (c osuPlayfieldBase) BottomCentre() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 480}
	return &value
}

// BottomCentreWidescreen: The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
func (c osuPlayfieldBase) BottomCentreWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 480}
	return &value
}

// BottomLeft: The compact playfield bottom-left origin in storyboard pixels (0, 480).
func (c osuPlayfieldBase) BottomLeft() *osb.Vector2 {
	value := osb.Vector2{X: 0, Y: 480}
	return &value
}

// BottomLeftWidescreen: The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
func (c osuPlayfieldBase) BottomLeftWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: -107, Y: 480}
	return &value
}

// BottomRight: The compact playfield bottom-right origin in storyboard pixels (640, 480).
func (c osuPlayfieldBase) BottomRight() *osb.Vector2 {
	value := osb.Vector2{X: 640, Y: 480}
	return &value
}

// BottomRightWidescreen: The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
func (c osuPlayfieldBase) BottomRightWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 747, Y: 480}
	return &value
}

// BottomWidescreen: The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
func (c osuPlayfieldBase) BottomWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 480}
	return &value
}

// Centre: The storyboard centre origin (320, 240).
func (c osuPlayfieldBase) Centre() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 240}
	return &value
}

// CentreLeft: The compact playfield centre-left origin in storyboard pixels (0, 240).
func (c osuPlayfieldBase) CentreLeft() *osb.Vector2 {
	value := osb.Vector2{X: 0, Y: 240}
	return &value
}

// CentreLeftWidescreen: The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
func (c osuPlayfieldBase) CentreLeftWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: -107, Y: 240}
	return &value
}

// CentreRight: The compact playfield centre-right origin in storyboard pixels (640, 240).
func (c osuPlayfieldBase) CentreRight() *osb.Vector2 {
	value := osb.Vector2{X: 640, Y: 240}
	return &value
}

// CentreRightWidescreen: The widescreen playfield centre-right origin in storyboard pixels (747, 240).
func (c osuPlayfieldBase) CentreRightWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 747, Y: 240}
	return &value
}

// CentreWidescreen: The widescreen storyboard centre origin (320, 240).
func (c osuPlayfieldBase) CentreWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 240}
	return &value
}

// Height: The osu! playfield height in osu! pixels (384).
func (c osuPlayfieldBase) Height() float64 {
	return 384
}

// HitobjectStackingOffset: The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
func (c osuPlayfieldBase) HitobjectStackingOffset() float64 {
	return 6.4
}

// ObjectRadius: The base hit-object radius before circle-size scaling (64).
func (c osuPlayfieldBase) ObjectRadius() float64 {
	return 64
}

// PlayfieldCentre: The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
func (c osuPlayfieldBase) PlayfieldCentre() *osb.Vector2 {
	value := osb.Vector2{X: 256, Y: 192}
	return &value
}

// Size: The osu! playfield (editor grid) size in osu! pixels (512x384).
func (c osuPlayfieldBase) Size() *osb.Vector2 {
	value := osb.Vector2{X: 512, Y: 384}
	return &value
}

// StoryboardBounds: The compact storyboard bounds (0, 0) to (640, 480).
func (c osuPlayfieldBase) StoryboardBounds() *osb.Box2 {
	value := osb.Box2{Max: osb.Vector2{X: 640, Y: 480}, Min: osb.Vector2{X: 0, Y: 0}}
	return &value
}

// StoryboardOffset: The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
func (c osuPlayfieldBase) StoryboardOffset() *osb.Vector2 {
	value := osb.Vector2{X: 64, Y: 56}
	return &value
}

// StoryboardSize: The compact storyboard canvas size (640x480).
func (c osuPlayfieldBase) StoryboardSize() *osb.Vector2 {
	value := osb.Vector2{X: 640, Y: 480}
	return &value
}

// StoryboardWidescreenBounds: The widescreen storyboard bounds (-107, 0) to (747, 480).
func (c osuPlayfieldBase) StoryboardWidescreenBounds() *osb.Box2 {
	value := osb.Box2{Max: osb.Vector2{X: 747, Y: 480}, Min: osb.Vector2{X: -107, Y: 0}}
	return &value
}

// StoryboardWidescreenSize: The widescreen storyboard canvas size (854x480).
func (c osuPlayfieldBase) StoryboardWidescreenSize() *osb.Vector2 {
	value := osb.Vector2{X: 854, Y: 480}
	return &value
}

// TopCentre: The compact playfield top-centre origin in storyboard pixels (320, 0).
func (c osuPlayfieldBase) TopCentre() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 0}
	return &value
}

// TopCentreWidescreen: The widescreen playfield top-centre origin in storyboard pixels (320, 0).
func (c osuPlayfieldBase) TopCentreWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 320, Y: 0}
	return &value
}

// TopLeft: The compact playfield top-left origin in storyboard pixels (0, 0).
func (c osuPlayfieldBase) TopLeft() *osb.Vector2 {
	value := osb.Vector2{X: 0, Y: 0}
	return &value
}

// TopLeftWidescreen: The widescreen playfield top-left origin in storyboard pixels (-107, 0).
func (c osuPlayfieldBase) TopLeftWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: -107, Y: 0}
	return &value
}

// TopRight: The compact playfield top-right origin in storyboard pixels (640, 0).
func (c osuPlayfieldBase) TopRight() *osb.Vector2 {
	value := osb.Vector2{X: 640, Y: 0}
	return &value
}

// TopRightWidescreen: The widescreen playfield top-right origin in storyboard pixels (747, 0).
func (c osuPlayfieldBase) TopRightWidescreen() *osb.Vector2 {
	value := osb.Vector2{X: 747, Y: 0}
	return &value
}

// Width: The osu! playfield width in osu! pixels (512).
func (c osuPlayfieldBase) Width() float64 {
	return 512
}

// GetCentre: Return the storyboard centre (320, 240).
//
// ctx: The request context.
//
// returns: The storyboard centre (320, 240)
func (c osuPlayfieldBase) GetCentre(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetCentre(ctx).Execute()
}

// GetHitobjectStackingOffset: Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
//
// ctx: The request context.
//
// returns: The base hit-object stacking offset (6.4)
func (c osuPlayfieldBase) GetHitobjectStackingOffset(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api().GetHitobjectStackingOffset(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// GetObjectRadius: Return the base osu! hit-object radius before circle-size scaling (64).
//
// ctx: The request context.
//
// returns: The base hit-object radius (64)
func (c osuPlayfieldBase) GetObjectRadius(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api().GetObjectRadius(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// GetPlayfieldCentre: Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
//
// ctx: The request context.
//
// returns: The osu! playfield centre in playfield coordinates (256, 192)
func (c osuPlayfieldBase) GetPlayfieldCentre(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetPlayfieldCentre(ctx).Execute()
}

// GetSize: Return the osu! playfield (editor grid) size in osu! pixels (512x384).
//
// ctx: The request context.
//
// returns: The osu! playfield size (512x384)
func (c osuPlayfieldBase) GetSize(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetSize(ctx).Execute()
}

// GetStoryboardBounds: Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
//
// ctx: The request context.
//
// returns: The compact storyboard bounds
func (c osuPlayfieldBase) GetStoryboardBounds(ctx context.Context) (*osb.Box2, *http.Response, error) {
	return c.api().GetStoryboardBounds(ctx).Execute()
}

// GetStoryboardOffset: Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
//
// ctx: The request context.
//
// returns: The playfield-to-storyboard offset (64, 56)
func (c osuPlayfieldBase) GetStoryboardOffset(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetStoryboardOffset(ctx).Execute()
}

// GetStoryboardSize: Return the compact storyboard canvas size used for playfield conversion (640x480).
//
// ctx: The request context.
//
// returns: The compact storyboard size (640x480)
func (c osuPlayfieldBase) GetStoryboardSize(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetStoryboardSize(ctx).Execute()
}

// GetStoryboardWidescreenBounds: Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
//
// ctx: The request context.
//
// returns: The widescreen storyboard bounds
func (c osuPlayfieldBase) GetStoryboardWidescreenBounds(ctx context.Context) (*osb.Box2, *http.Response, error) {
	return c.api().GetStoryboardWidescreenBounds(ctx).Execute()
}

// GetStoryboardWidescreenSize: Return the widescreen storyboard canvas size (854x480).
//
// ctx: The request context.
//
// returns: The widescreen storyboard size (854x480)
func (c osuPlayfieldBase) GetStoryboardWidescreenSize(ctx context.Context) (*osb.Vector2, *http.Response, error) {
	return c.api().GetStoryboardWidescreenSize(ctx).Execute()
}

// HitObjectPositionAt: Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
//
// ctx: The request context.
// options: A position query against one hit object.
//
// returns: The hit object's position
func (c osuPlayfieldBase) HitObjectPositionAt(ctx context.Context, options osbClient.HitObjectPositionOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewHitObjectPositionRequest(options.HitObject, options.Time)
	return c.api().HitObjectPositionAt(ctx).HitObjectPositionRequest(*body).Execute()
}
