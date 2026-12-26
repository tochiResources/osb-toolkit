package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// beatmapBase is the abstract generated base client for Beatmap.
type beatmapBase struct {
	api         *osb.BeatmapService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newBeatmapBase(api *osb.BeatmapService, session *osb.ClientSession, owns bool, values ...any) *beatmapBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &beatmapBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *beatmapBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *beatmapBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// BeatDurationAt: Return the beat duration in milliseconds from the timing point active at a time.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The beat duration at the time
func (c *beatmapBase) BeatDurationAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osb.NewBeatmapTimeRequest(runtimeBindingValue[osb.Beatmap](c.value), options.Time)
	value, resp, err := c.api.BeatDurationAt(ctx).BeatmapTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// BpmAt: Return the beats per minute from the timing point active at a time.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The BPM at the time
func (c *beatmapBase) BpmAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osb.NewBeatmapTimeRequest(runtimeBindingValue[osb.Beatmap](c.value), options.Time)
	value, resp, err := c.api.BpmAt(ctx).BeatmapTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ControlPointAt: Return the control point active at a time, or no result when none applies.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The active control point, if any
func (c *beatmapBase) ControlPointAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (*osb.OptionalControlPointResult, *http.Response, error) {
	body := osb.NewBeatmapTimeRequest(runtimeBindingValue[osb.Beatmap](c.value), options.Time)
	return c.api.ControlPointAt(ctx).BeatmapTimeRequest(*body).Execute()
}

// ControlPoints: Return every timing and inherited control point in playback order.
//
// ctx: The request context.
//
// returns: The beatmap's control points
func (c *beatmapBase) ControlPoints(ctx context.Context) (*osb.ControlPointsResult, *http.Response, error) {
	body := osb.NewBeatmapValueRequest(runtimeBindingValue[osb.Beatmap](c.value))
	return c.api.ControlPoints(ctx).BeatmapValueRequest(*body).Execute()
}

// DifficultyRange: Scale a difficulty setting between min, mid and max across difficulty 0..10.
//
// ctx: The request context.
// options: Scale a difficulty setting between min, mid and max across difficulty 0..10.
//
// returns: The scaled difficulty value
func (c *beatmapBase) DifficultyRange(ctx context.Context, options osbClient.DifficultyRangeOptions) (float64, *http.Response, error) {
	body := osb.NewDifficultyRangeRequest(options.Difficulty, options.Max, options.Mid, options.Min)
	value, resp, err := c.api.DifficultyRange(ctx).DifficultyRangeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// HitObjectCount: Return the number of hit objects in the beatmap.
//
// ctx: The request context.
//
// returns: The number of hit objects
func (c *beatmapBase) HitObjectCount(ctx context.Context) (float64, *http.Response, error) {
	body := osb.NewBeatmapValueRequest(runtimeBindingValue[osb.Beatmap](c.value))
	value, resp, err := c.api.HitObjectCount(ctx).BeatmapValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// HitObjects: Return the beatmap's hit objects with their geometry, timing and sample data.
//
// ctx: The request context.
//
// returns: The beatmap's hit objects
func (c *beatmapBase) HitObjects(ctx context.Context) (*osb.HitObjectsResult, *http.Response, error) {
	body := osb.NewBeatmapValueRequest(runtimeBindingValue[osb.Beatmap](c.value))
	return c.api.HitObjects(ctx).BeatmapValueRequest(*body).Execute()
}

// Hitsounds: Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.
//
// ctx: The request context.
// options: A request to resolve a beatmap's hitsound timeline.
//
// returns: The resolved hitsound timeline
func (c *beatmapBase) Hitsounds(ctx context.Context, options osbClient.BeatmapHitsoundOptions) (*osb.HitsoundsResult, *http.Response, error) {
	body := osb.NewBeatmapHitsoundRequest(runtimeBindingValue[osb.Beatmap](c.value))
	if options.AudioOffset != nil {
		body.SetAudioOffset(*options.AudioOffset)
	}
	if options.MapsetPath != nil {
		body.SetMapsetPath(*options.MapsetPath)
	}
	if options.SkinHitsounds != nil {
		body.SetSkinHitsounds(*options.SkinHitsounds)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	return c.api.Hitsounds(ctx).BeatmapHitsoundRequest(*body).Execute()
}

// Info: Return the beatmap's metadata, timing points and hit objects.
//
// ctx: The request context.
//
// returns: The beatmap model
func (c *beatmapBase) Info(ctx context.Context) (*Beatmap, *http.Response, error) {
	body := osb.NewBeatmapValueRequest(runtimeBindingValue[osb.Beatmap](c.value))
	value, resp, err := c.api.Info(ctx).BeatmapValueRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Beatmap", value).(*Beatmap), resp, nil
}

// TimingPointAt: Return the red (uninherited) timing point active at a time.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The active red timing point
func (c *beatmapBase) TimingPointAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (*ControlPoint, *http.Response, error) {
	body := osb.NewBeatmapTimeRequest(runtimeBindingValue[osb.Beatmap](c.value), options.Time)
	value, resp, err := c.api.TimingPointAt(ctx).BeatmapTimeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "ControlPoint", value).(*ControlPoint), resp, nil
}

// TimingPoints: Return all red timing points in the beatmap.
//
// ctx: The request context.
//
// returns: The beatmap's red timing points
func (c *beatmapBase) TimingPoints(ctx context.Context) (*osb.TimingPointsResult, *http.Response, error) {
	body := osb.NewBeatmapValueRequest(runtimeBindingValue[osb.Beatmap](c.value))
	return c.api.TimingPoints(ctx).BeatmapValueRequest(*body).Execute()
}

// TimingTicks: Generate snap ticks across a time range using the beatmap's timing points.
//
// ctx: The request context.
// options: A stateless `Beatmap.timingTicks` request.
//
// returns: The timing ticks in the requested range
func (c *beatmapBase) TimingTicks(ctx context.Context, options osbClient.TimingTickOptions) (*osb.TimingTicksResult, *http.Response, error) {
	body := osb.NewTimingTickRequest(runtimeBindingValue[osb.Beatmap](c.value), options.EndTime, options.SnapDivisor, options.StartTime)
	return c.api.TimingTicks(ctx).TimingTickRequest(*body).Execute()
}

// Configure: Update the beatmap runtime value's metadata fields and return it.
//
// ctx: The request context.
// options: A beatmap update request.
//
// returns: Update the beatmap runtime value's metadata fields and return it.
func (c *beatmapBase) Configure(ctx context.Context, options osbClient.BeatmapConfigureOptions) (*Beatmap, *http.Response, error) {
	body := osb.NewBeatmapConfigureRequest()
	if options.Artist != nil {
		body.SetArtist(*options.Artist)
	}
	if options.AudioFilename != nil {
		body.SetAudioFilename(*options.AudioFilename)
	}
	if c.value != nil {
		body.SetBeatmap(runtimeBindingValue[osb.Beatmap](c.value))
	}
	if options.Creator != nil {
		body.SetCreator(*options.Creator)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	if options.Version != nil {
		body.SetVersion(*options.Version)
	}
	value, resp, err := c.api.Configure(ctx).BeatmapConfigureRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Beatmap", value).(*Beatmap), resp, nil
}
