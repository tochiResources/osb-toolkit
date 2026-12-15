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
// options: A timeline helper's typed input.
//
// returns: The Timeline.add helper result
func (c *Timeline) Add(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Add(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// AllClips: Return every clip in a timeline tree in shared time coordinates.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.allClips helper result
func (c *Timeline) AllClips(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.AllClips(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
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
// options: A timeline helper's typed input.
//
// returns: The Timeline.childCount helper result
func (c *Timeline) ChildCount(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.ChildCount(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ClipCount: Return the total number of clips across a timeline tree.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.clipCount helper result
func (c *Timeline) ClipCount(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.ClipCount(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Duration: Return a timeline tree's latest clip end time.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.duration helper result
func (c *Timeline) Duration(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Duration(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Flush: Flatten a timeline tree and resolve every clip to absolute time.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.flush helper result
func (c *Timeline) Flush(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Flush(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Group: Add a child timeline group and return the updated timeline.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.group helper result
func (c *Timeline) Group(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Group(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Merge: Overlay another timeline's clips and children onto a timeline.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.merge helper result
func (c *Timeline) Merge(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Merge(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// New: Create an empty timeline model.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.new helper result
func (c *Timeline) New(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.New(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Repeat: Tile a timeline several times, optionally ping-ponging alternate copies.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.repeat helper result
func (c *Timeline) Repeat(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Repeat(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Reverse: Reverse a timeline in time about a start and end time.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.reverse helper result
func (c *Timeline) Reverse(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Reverse(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Scale: Scale a timeline in time about an anchor by a factor.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.scale helper result
func (c *Timeline) Scale(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Scale(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Shift: Shift a timeline and its children by a delta in milliseconds.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.shift helper result
func (c *Timeline) Shift(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Shift(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Slice: Extract a sub-timeline over a time range and rebase it to zero.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.slice helper result
func (c *Timeline) Slice(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Slice(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Stagger: Offset each clip in a timeline by an index times a step.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.stagger helper result
func (c *Timeline) Stagger(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.Stagger(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// TimeRange: Return a timeline's occupied start and end time, or null when empty.
//
// ctx: The request context.
// options: A timeline helper's typed input.
//
// returns: The Timeline.timeRange helper result
func (c *Timeline) TimeRange(ctx context.Context, options osbClient.TimelineOptions) (any, *http.Response, error) {
	body := osbtk.NewTimelineRequest()
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Child != nil {
		body.SetChild(options.Child)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Timeline != nil {
		body.SetTimeline(options.Timeline)
	}
	value, resp, err := c.api.TimeRange(ctx).TimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
