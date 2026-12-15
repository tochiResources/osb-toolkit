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

// Add: The Timeline.add helper result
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

// AllClips: The Timeline.allClips helper result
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

// Call: The timeline helper result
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

// ChildCount: The Timeline.childCount helper result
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

// ClipCount: The Timeline.clipCount helper result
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

// Duration: The Timeline.duration helper result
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

// Flush: The Timeline.flush helper result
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

// Group: The Timeline.group helper result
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

// Merge: The Timeline.merge helper result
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

// New: The Timeline.new helper result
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

// Repeat: The Timeline.repeat helper result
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

// Reverse: The Timeline.reverse helper result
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

// Scale: The Timeline.scale helper result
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

// Shift: The Timeline.shift helper result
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

// Slice: The Timeline.slice helper result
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

// Stagger: The Timeline.stagger helper result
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

// TimeRange: The Timeline.timeRange helper result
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
