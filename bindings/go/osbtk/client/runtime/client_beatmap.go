package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Beatmap is the OsbClient high-level client.
type Beatmap struct {
	api *osbtk.BeatmapService
}

// NewBeatmap creates a Beatmap OsbClient.
func NewBeatmap(api *osbtk.BeatmapService) *Beatmap {
	return &Beatmap{api: api}
}

// IsBeatmap reports whether `value` is a `*Beatmap` client.
func IsBeatmap(value any) bool {
	_, ok := value.(*Beatmap)
	return ok
}

// BeatDurationAt: Return the beat duration in milliseconds from the timing point active at a time.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The beat duration at the time
func (c *Beatmap) BeatDurationAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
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
func (c *Beatmap) BpmAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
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
func (c *Beatmap) ControlPointAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (*osbtk.OptionalControlPointResult, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	return c.api.ControlPointAt(ctx).BeatmapTimeRequest(*body).Execute()
}

// ControlPoints: Return every timing and inherited control point in playback order.
//
// ctx: The request context.
// options: A request that carries a beatmap model for property inspection.
//
// returns: The beatmap's control points
func (c *Beatmap) ControlPoints(ctx context.Context, options osbClient.BeatmapValueOptions) (*osbtk.ControlPointsResult, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	return c.api.ControlPoints(ctx).BeatmapValueRequest(*body).Execute()
}

// DifficultyRange: Scale a difficulty setting between min, mid and max across difficulty 0..10.
//
// ctx: The request context.
// options: Scale a difficulty setting between min, mid and max across difficulty 0..10.
//
// returns: The scaled difficulty value
func (c *Beatmap) DifficultyRange(ctx context.Context, options osbClient.DifficultyRangeOptions) (float64, *http.Response, error) {
	body := osbtk.NewDifficultyRangeRequest(options.Difficulty, options.Max, options.Mid, options.Min)
	value, resp, err := c.api.DifficultyRange(ctx).DifficultyRangeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// HitObjectCount: Return the number of hit objects in the beatmap.
//
// ctx: The request context.
// options: A request that carries a beatmap model for property inspection.
//
// returns: The number of hit objects
func (c *Beatmap) HitObjectCount(ctx context.Context, options osbClient.BeatmapValueOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	value, resp, err := c.api.HitObjectCount(ctx).BeatmapValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// HitObjects: Return the beatmap's hit objects with their geometry, timing and sample data.
//
// ctx: The request context.
// options: A request that carries a beatmap model for property inspection.
//
// returns: The beatmap's hit objects
func (c *Beatmap) HitObjects(ctx context.Context, options osbClient.BeatmapValueOptions) (*osbtk.HitObjectsResult, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	return c.api.HitObjects(ctx).BeatmapValueRequest(*body).Execute()
}

// Info: Return the beatmap's metadata, timing points and hit objects.
//
// ctx: The request context.
// options: A request that carries a beatmap model for property inspection.
//
// returns: The beatmap model
func (c *Beatmap) Info(ctx context.Context, options osbClient.BeatmapValueOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	return c.api.Info(ctx).BeatmapValueRequest(*body).Execute()
}

// TimingPointAt: Return the red (uninherited) timing point active at a time.
//
// ctx: The request context.
// options: A timing query against a beatmap model.
//
// returns: The active red timing point
func (c *Beatmap) TimingPointAt(ctx context.Context, options osbClient.BeatmapTimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	return c.api.TimingPointAt(ctx).BeatmapTimeRequest(*body).Execute()
}

// TimingPoints: Return all red timing points in the beatmap.
//
// ctx: The request context.
// options: A request that carries a beatmap model for property inspection.
//
// returns: The beatmap's red timing points
func (c *Beatmap) TimingPoints(ctx context.Context, options osbClient.BeatmapValueOptions) (*osbtk.TimingPointsResult, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	return c.api.TimingPoints(ctx).BeatmapValueRequest(*body).Execute()
}

// TimingTicks: Generate snap ticks across a time range using the beatmap's timing points.
//
// ctx: The request context.
// options: A stateless `Beatmap.timingTicks` request.
//
// returns: The timing ticks in the requested range
func (c *Beatmap) TimingTicks(ctx context.Context, options osbClient.TimingTickOptions) (*osbtk.TimingTicksResult, *http.Response, error) {
	body := osbtk.NewTimingTickRequest(options.Beatmap, options.EndTime, options.SnapDivisor, options.StartTime)
	return c.api.TimingTicks(ctx).TimingTickRequest(*body).Execute()
}
