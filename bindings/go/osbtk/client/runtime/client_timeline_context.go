package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// TimelineContext is the OsbClient high-level client.
type TimelineContext struct {
	api *osbtk.TimelineContextService
}

// NewTimelineContext creates a TimelineContext OsbClient.
func NewTimelineContext(api *osbtk.TimelineContextService) *TimelineContext {
	return &TimelineContext{api: api}
}

// IsTimelineContext reports whether `value` is a `*TimelineContext` client.
func IsTimelineContext(value any) bool {
	_, ok := value.(*TimelineContext)
	return ok
}

// ActiveBeatmap: Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
//
// ctx: The request context.
// options: A timeline inspection request.
//
// returns: The active beatmap selected by the timeline context
func (c *TimelineContext) ActiveBeatmap(ctx context.Context, options osbClient.TimelineContextOptions) (*osbtk.OptionalBeatmapResult, *http.Response, error) {
	body := osbtk.NewTimelineContextRequest(options.Timeline)
	return c.api.ActiveBeatmap(ctx).TimelineContextRequest(*body).Execute()
}

// AddCamera: Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.addCamera` with its payload fields.
//
// returns: The timeline with the camera added
func (c *TimelineContext) AddCamera(ctx context.Context, options osbClient.TimelineContextAddCameraOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextAddCameraRequest(options.Camera, options.Timeline)
	return c.api.AddCamera(ctx).TimelineContextAddCameraRequest(*body).Execute()
}

// AddScene: Add a scene to a timeline context; scenes may belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.addScene` with its payload fields.
//
// returns: The timeline with the scene added
func (c *TimelineContext) AddScene(ctx context.Context, options osbClient.TimelineContextAddSceneOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextAddSceneRequest(options.Scene, options.Timeline)
	return c.api.AddScene(ctx).TimelineContextAddSceneRequest(*body).Execute()
}

// AssignDifficulty: Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.assignDifficulty` with its payload fields.
//
// returns: The timeline with the difficulty assigned
func (c *TimelineContext) AssignDifficulty(ctx context.Context, options osbClient.TimelineContextAssignDifficultyOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextAssignDifficultyRequest(options.Beatmap, options.Timeline)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	return c.api.AssignDifficulty(ctx).TimelineContextAssignDifficultyRequest(*body).Execute()
}

// AssignMapset: Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.assignMapset` with its payload fields.
//
// returns: The timeline with the mapset assigned
func (c *TimelineContext) AssignMapset(ctx context.Context, options osbClient.TimelineContextAssignMapsetOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextAssignMapsetRequest(options.Mapset, options.Timeline)
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	return c.api.AssignMapset(ctx).TimelineContextAssignMapsetRequest(*body).Execute()
}

// ContextInfo: Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
//
// ctx: The request context.
// options: A timeline context info query at a time.
//
// returns: The timeline context information
func (c *TimelineContext) ContextInfo(ctx context.Context, options osbClient.TimelineContextTimeOptions) (*osbtk.TimelineContextInfo, *http.Response, error) {
	body := osbtk.NewTimelineContextTimeRequest(options.Timeline)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ContextInfo(ctx).TimelineContextTimeRequest(*body).Execute()
}

// Create: Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.create` with its payload fields.
//
// returns: The new timeline context
func (c *TimelineContext) Create(ctx context.Context, options osbClient.TimelineContextCreateOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextCreateRequest()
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
	return c.api.Create(ctx).TimelineContextCreateRequest(*body).Execute()
}

// SelectDifficulty: Switch a timeline's active .osu difficulty by name.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.selectDifficulty` with its payload fields.
//
// returns: The timeline with the difficulty selected
func (c *TimelineContext) SelectDifficulty(ctx context.Context, options osbClient.TimelineContextSelectDifficultyOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextSelectDifficultyRequest(options.Difficulty, options.Timeline)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	return c.api.SelectDifficulty(ctx).TimelineContextSelectDifficultyRequest(*body).Execute()
}

// SelectMapset: Switch a timeline's active mapset by name.
//
// ctx: The request context.
// options: Wire request for `TimelineContext.selectMapset` with its payload fields.
//
// returns: The timeline with the mapset selected
func (c *TimelineContext) SelectMapset(ctx context.Context, options osbClient.TimelineContextSelectMapsetOptions) (*osbtk.TimelineContextInput, *http.Response, error) {
	body := osbtk.NewTimelineContextSelectMapsetRequest(options.Name, options.Timeline)
	return c.api.SelectMapset(ctx).TimelineContextSelectMapsetRequest(*body).Execute()
}
