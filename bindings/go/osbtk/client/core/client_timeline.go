package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Timeline is the OsbClient high-level client.
type Timeline struct {
	api *osbtk.TimelineService
}

// NewTimeline creates a Timeline OsbClient.
func NewTimeline(api *osbtk.TimelineService) *Timeline {
	return &Timeline{api: api}
}

// IsTimeline reports whether `value` is a `*Timeline` client.
func IsTimeline(value any) bool {
	_, ok := value.(*Timeline)
	return ok
}

// Add: Add a keyframe channel clip to a timeline at a start time.
//
// ctx: The request context.
// options: A `Timeline.add` request.
//
// returns: The Timeline.add helper result
func (c *Timeline) Add(ctx context.Context, options osbClient.TimelineAddOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineAddRequest(options.Channel, options.Timeline)
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.Add(ctx).TimelineAddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// AllClips: Return every clip in a timeline tree in shared time coordinates.
//
// ctx: The request context.
// options: A `Timeline.allClips` request.
//
// returns: The Timeline.allClips helper result
func (c *Timeline) AllClips(ctx context.Context, options osbClient.TimelineAllClipsOptions) ([]osbtk.TimelineClipItem, *http.Response, error) {
	body := osbtk.NewTimelineAllClipsRequest(options.Timeline)
	value, resp, err := c.api.AllClips(ctx).TimelineAllClipsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// Call: Dispatch a raw timeline helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The timeline helper result
func (c *Timeline) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ChildCount: Return the number of direct child timelines.
//
// ctx: The request context.
// options: A `Timeline.childCount` request.
//
// returns: The Timeline.childCount helper result
func (c *Timeline) ChildCount(ctx context.Context, options osbClient.TimelineChildCountOptions) (float64, *http.Response, error) {
	body := osbtk.NewTimelineChildCountRequest(options.Timeline)
	value, resp, err := c.api.ChildCount(ctx).TimelineChildCountRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ClipCount: Return the total number of clips across a timeline tree.
//
// ctx: The request context.
// options: A `Timeline.clipCount` request.
//
// returns: The Timeline.clipCount helper result
func (c *Timeline) ClipCount(ctx context.Context, options osbClient.TimelineClipCountOptions) (float64, *http.Response, error) {
	body := osbtk.NewTimelineClipCountRequest(options.Timeline)
	value, resp, err := c.api.ClipCount(ctx).TimelineClipCountRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Duration: Return a timeline tree's latest clip end time.
//
// ctx: The request context.
// options: A `Timeline.duration` request.
//
// returns: The Timeline.duration helper result
func (c *Timeline) Duration(ctx context.Context, options osbClient.TimelineDurationOptions) (float64, *http.Response, error) {
	body := osbtk.NewTimelineDurationRequest(options.Timeline)
	value, resp, err := c.api.Duration(ctx).TimelineDurationRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Flush: Flatten a timeline tree and resolve every clip to absolute time.
//
// ctx: The request context.
// options: A `Timeline.flush` request.
//
// returns: The Timeline.flush helper result
func (c *Timeline) Flush(ctx context.Context, options osbClient.TimelineFlushOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineFlushRequest(options.Timeline)
	value, resp, err := c.api.Flush(ctx).TimelineFlushRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Group: Add a child timeline group and return the updated timeline.
//
// ctx: The request context.
// options: A `Timeline.group` request.
//
// returns: The Timeline.group helper result
func (c *Timeline) Group(ctx context.Context, options osbClient.TimelineGroupOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineGroupRequest(options.Timeline)
	if options.Child != nil {
		body.SetChild(*options.Child)
	}
	value, resp, err := c.api.Group(ctx).TimelineGroupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Merge: Overlay another timeline's clips and children onto a timeline.
//
// ctx: The request context.
// options: A `Timeline.merge` request.
//
// returns: The Timeline.merge helper result
func (c *Timeline) Merge(ctx context.Context, options osbClient.TimelineMergeOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineMergeRequest(options.Other, options.Timeline)
	value, resp, err := c.api.Merge(ctx).TimelineMergeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// New: Create an empty timeline model.
//
// ctx: The request context.
//
// returns: The Timeline.new helper result
func (c *Timeline) New(ctx context.Context) (*osbtk.TimelineTree, *http.Response, error) {
	body := map[string]interface{}{}
	value, resp, err := c.api.New(ctx).Body(body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Repeat: Tile a timeline several times, optionally ping-ponging alternate copies.
//
// ctx: The request context.
// options: A `Timeline.repeat` request.
//
// returns: The Timeline.repeat helper result
func (c *Timeline) Repeat(ctx context.Context, options osbClient.TimelineRepeatOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineRepeatRequest(options.Timeline)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	value, resp, err := c.api.Repeat(ctx).TimelineRepeatRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Reverse: Reverse a timeline in time about a start and end time.
//
// ctx: The request context.
// options: A `Timeline.reverse` request.
//
// returns: The Timeline.reverse helper result
func (c *Timeline) Reverse(ctx context.Context, options osbClient.TimelineReverseOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineReverseRequest(options.Timeline)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.Reverse(ctx).TimelineReverseRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Scale a timeline in time about an anchor by a factor.
//
// ctx: The request context.
// options: A `Timeline.scale` request.
//
// returns: The Timeline.scale helper result
func (c *Timeline) Scale(ctx context.Context, options osbClient.TimelineScaleOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineScaleRequest(options.Factor, options.Timeline)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	value, resp, err := c.api.Scale(ctx).TimelineScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Shift: Shift a timeline and its children by a delta in milliseconds.
//
// ctx: The request context.
// options: A `Timeline.shift` request.
//
// returns: The Timeline.shift helper result
func (c *Timeline) Shift(ctx context.Context, options osbClient.TimelineShiftOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineShiftRequest(options.Delta, options.Timeline)
	value, resp, err := c.api.Shift(ctx).TimelineShiftRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Slice: Extract a sub-timeline over a time range and rebase it to zero.
//
// ctx: The request context.
// options: A `Timeline.slice` request.
//
// returns: The Timeline.slice helper result
func (c *Timeline) Slice(ctx context.Context, options osbClient.TimelineSliceOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineSliceRequest(options.Start, options.Timeline)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	value, resp, err := c.api.Slice(ctx).TimelineSliceRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Stagger: Offset each clip in a timeline by an index times a step.
//
// ctx: The request context.
// options: A `Timeline.stagger` request.
//
// returns: The Timeline.stagger helper result
func (c *Timeline) Stagger(ctx context.Context, options osbClient.TimelineStaggerOptions) (*osbtk.TimelineTree, *http.Response, error) {
	body := osbtk.NewTimelineStaggerRequest(options.Step, options.Timeline)
	value, resp, err := c.api.Stagger(ctx).TimelineStaggerRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// TimeRange: Return a timeline's occupied start and end time, or null when empty.
//
// ctx: The request context.
// options: A `Timeline.timeRange` request.
//
// returns: The Timeline.timeRange helper result
func (c *Timeline) TimeRange(ctx context.Context, options osbClient.TimelineTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewTimelineTimeRangeRequest(options.Timeline)
	value, resp, err := c.api.TimeRange(ctx).TimelineTimeRangeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result, _ := value.GetValueOk()
	return result, resp, nil
}
