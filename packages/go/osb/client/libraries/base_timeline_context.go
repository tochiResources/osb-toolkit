package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// timelineContextBase is the stateless generated base client for TimelineContext.
type timelineContextBase struct{}

// api returns the generated TimelineContext service bound to the shared stateless native bridge.
func (c timelineContextBase) api() *osb.TimelineContextService {
	return osb.StatelessAPI().TimelineContextAPI
}

// ActiveBeatmap: Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
//
// ctx: The request context.
// options: A timeline inspection request.
//
// returns: The active beatmap selected by the timeline context
func (c timelineContextBase) ActiveBeatmap(ctx context.Context, options osbClient.TimelineContextOptions) (*osb.OptionalBeatmapResult, *http.Response, error) {
	body := osb.NewTimelineContextRequest(options.Timeline)
	return c.api().ActiveBeatmap(ctx).TimelineContextRequest(*body).Execute()
}

// AddScene: Add a scene to a timeline context; scenes may belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.addScene` with its payload fields.
//
// returns: The timeline with the scene added
func (c timelineContextBase) AddScene(ctx context.Context, options osbClient.TimelineContextAddSceneOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextAddSceneRequest(options.Scene, options.Timeline)
	return c.api().AddScene(ctx).TimelineContextAddSceneRequest(*body).Execute()
}

// AssignDifficulty: Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.assignDifficulty` with its payload fields.
//
// returns: The timeline with the difficulty assigned
func (c timelineContextBase) AssignDifficulty(ctx context.Context, options osbClient.TimelineContextAssignDifficultyOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextAssignDifficultyRequest(options.Beatmap, options.Timeline)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	return c.api().AssignDifficulty(ctx).TimelineContextAssignDifficultyRequest(*body).Execute()
}

// AssignMapset: Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.assignMapset` with its payload fields.
//
// returns: The timeline with the mapset assigned
func (c timelineContextBase) AssignMapset(ctx context.Context, options osbClient.TimelineContextAssignMapsetOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextAssignMapsetRequest(options.Mapset, options.Timeline)
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	return c.api().AssignMapset(ctx).TimelineContextAssignMapsetRequest(*body).Execute()
}

// ContextInfo: Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
//
// ctx: The request context.
// options: A timeline context info query at a time.
//
// returns: The timeline context information
func (c timelineContextBase) ContextInfo(ctx context.Context, options osbClient.TimelineContextTimeOptions) (*osb.TimelineContextInfo, *http.Response, error) {
	body := osb.NewTimelineContextTimeRequest(options.Timeline)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().ContextInfo(ctx).TimelineContextTimeRequest(*body).Execute()
}

// Create: Create an empty timeline context that can host scenes, mapsets and difficulties.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.create` with its payload fields.
//
// returns: The new timeline context
func (c timelineContextBase) Create(ctx context.Context, options osbClient.TimelineContextCreateOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextCreateRequest()
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	return c.api().Create(ctx).TimelineContextCreateRequest(*body).Execute()
}

// SelectDifficulty: Switch a timeline's active .osu difficulty by name.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.selectDifficulty` with its payload fields.
//
// returns: The timeline with the difficulty selected
func (c timelineContextBase) SelectDifficulty(ctx context.Context, options osbClient.TimelineContextSelectDifficultyOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextSelectDifficultyRequest(options.Difficulty, options.Timeline)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	return c.api().SelectDifficulty(ctx).TimelineContextSelectDifficultyRequest(*body).Execute()
}

// SelectMapset: Switch a timeline's active mapset by name.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.selectMapset` with its payload fields.
//
// returns: The timeline with the mapset selected
func (c timelineContextBase) SelectMapset(ctx context.Context, options osbClient.TimelineContextSelectMapsetOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewTimelineContextSelectMapsetRequest(options.Name, options.Timeline)
	return c.api().SelectMapset(ctx).TimelineContextSelectMapsetRequest(*body).Execute()
}
