package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Beatmap is the clean high-level client.
type Beatmap struct {
	api *osbtk.BeatmapService
}

func NewBeatmap(api *osbtk.BeatmapService) *Beatmap {
	return &Beatmap{api: api}
}

func IsBeatmap(value any) bool {
	_, ok := value.(*Beatmap)
	return ok
}

// BeatDurationAt: A `Beatmap.*` value query.
//
// ctx: The request context.
// options: A `Beatmap.*` value query.
//
// returns: The beat duration at the time
func (c *Beatmap) BeatDurationAt(ctx context.Context, options clean.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	value, resp, err := c.api.BeatDurationAt(ctx).BeatmapTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// BpmAt: A `Beatmap.*` value query.
//
// ctx: The request context.
// options: A `Beatmap.*` value query.
//
// returns: The BPM at the time
func (c *Beatmap) BpmAt(ctx context.Context, options clean.BeatmapTimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	value, resp, err := c.api.BpmAt(ctx).BeatmapTimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ControlPointAt: A `Beatmap.*` value query.
//
// ctx: The request context.
// options: A `Beatmap.*` value query.
//
// returns: The active control point, if any
func (c *Beatmap) ControlPointAt(ctx context.Context, options clean.BeatmapTimeOptions) (*osbtk.OptionalControlPointResult, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	return c.api.ControlPointAt(ctx).BeatmapTimeRequest(*body).Execute()
}

// HitObjectCount: A value request carrying a beatmap.
//
// ctx: The request context.
// options: A value request carrying a beatmap.
//
// returns: The number of hit objects
func (c *Beatmap) HitObjectCount(ctx context.Context, options clean.BeatmapValueOptions) (float64, *http.Response, error) {
	body := osbtk.NewBeatmapValueRequest(options.Beatmap)
	value, resp, err := c.api.HitObjectCount(ctx).BeatmapValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// TimingPointAt: A `Beatmap.*` value query.
//
// ctx: The request context.
// options: A `Beatmap.*` value query.
//
// returns: The active red timing point
func (c *Beatmap) TimingPointAt(ctx context.Context, options clean.BeatmapTimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewBeatmapTimeRequest(options.Beatmap, options.Time)
	return c.api.TimingPointAt(ctx).BeatmapTimeRequest(*body).Execute()
}
