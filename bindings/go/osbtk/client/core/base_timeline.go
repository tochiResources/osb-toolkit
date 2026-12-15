package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// timelineBase is the abstract generated base client for Timeline.
type timelineBase struct {
	api *osbtk.TimelineService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newTimelineBase(api *osbtk.TimelineService, session *osbtk.ClientSession, owns bool) *timelineBase {
	return &timelineBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *timelineBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *timelineBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Add: Add a keyframe channel clip to a timeline at a start time.
//
// ctx: The request context.
// options: Add a keyframe channel clip to a timeline at a start time.
//
// returns: The timeline with the clip added
func (c *timelineBase) Add(ctx context.Context, options osbClient.TimelineAddOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Return every clip in a timeline tree in shared time coordinates.
//
// returns: Every timeline clip in shared time coordinates
func (c *timelineBase) AllClips(ctx context.Context, options osbClient.TimelineAllClipsOptions) ([]osbtk.TimelineClipItem, *http.Response, error) {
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
// returns: The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
func (c *timelineBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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
// options: Return the number of direct child timelines.
//
// returns: The number of direct child timelines
func (c *timelineBase) ChildCount(ctx context.Context, options osbClient.TimelineChildCountOptions) (float64, *http.Response, error) {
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
// options: Return the total number of clips across a timeline tree.
//
// returns: The total number of clips in the timeline tree
func (c *timelineBase) ClipCount(ctx context.Context, options osbClient.TimelineClipCountOptions) (float64, *http.Response, error) {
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
// options: Return a timeline tree's latest clip end time.
//
// returns: The latest clip end time in milliseconds
func (c *timelineBase) Duration(ctx context.Context, options osbClient.TimelineDurationOptions) (float64, *http.Response, error) {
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
// options: Flatten a timeline tree and resolve every clip to absolute time.
//
// returns: The flattened timeline tree with absolute clip times
func (c *timelineBase) Flush(ctx context.Context, options osbClient.TimelineFlushOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Add a child timeline group and return the updated timeline.
//
// returns: The timeline with the child group added
func (c *timelineBase) Group(ctx context.Context, options osbClient.TimelineGroupOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Overlay another timeline's clips and children onto a timeline.
//
// returns: The timeline with the other tree overlaid
func (c *timelineBase) Merge(ctx context.Context, options osbClient.TimelineMergeOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// returns: An empty timeline tree
func (c *timelineBase) New(ctx context.Context) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Tile a timeline several times, optionally ping-ponging alternate copies.
//
// returns: The repeated timeline tree
func (c *timelineBase) Repeat(ctx context.Context, options osbClient.TimelineRepeatOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Reverse a timeline in time about a start and end time.
//
// returns: The time-reversed timeline tree
func (c *timelineBase) Reverse(ctx context.Context, options osbClient.TimelineReverseOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Scale a timeline in time about an anchor by a factor.
//
// returns: The time-scaled timeline tree
func (c *timelineBase) Scale(ctx context.Context, options osbClient.TimelineScaleOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Shift a timeline and its children by a delta in milliseconds.
//
// returns: The shifted timeline tree
func (c *timelineBase) Shift(ctx context.Context, options osbClient.TimelineShiftOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Extract a sub-timeline over a time range and rebase it to zero.
//
// returns: The sliced sub-timeline rebased to zero
func (c *timelineBase) Slice(ctx context.Context, options osbClient.TimelineSliceOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Offset each clip in a timeline by an index times a step.
//
// returns: The staggered timeline tree
func (c *timelineBase) Stagger(ctx context.Context, options osbClient.TimelineStaggerOptions) (*osbtk.TimelineTree, *http.Response, error) {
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
// options: Return a timeline's occupied start and end time, or null when empty.
//
// returns: The occupied start and end time, or `null` when empty
func (c *timelineBase) TimeRange(ctx context.Context, options osbClient.TimelineTimeRangeOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewTimelineTimeRangeRequest(options.Timeline)
	value, resp, err := c.api.TimeRange(ctx).TimelineTimeRangeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result, _ := value.GetValueOk()
	return result, resp, nil
}
