package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// World is the OsbClient high-level client.
type World struct {
	api *osbtk.WorldService
}

// NewWorld creates a World OsbClient.
func NewWorld(api *osbtk.WorldService) *World {
	return &World{api: api}
}

// IsWorld reports whether `value` is a `*World` client.
func IsWorld(value any) bool {
	_, ok := value.(*World)
	return ok
}

// ActiveCamera: Select the active world camera: the active-command camera with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world camera selection
func (c *World) ActiveCamera(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ActiveCamera(ctx).WorldTimeRequest(*body).Execute()
}

// ActiveScene: Select the active world scene: the active-command scene with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world scene selection
func (c *World) ActiveScene(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ActiveScene(ctx).WorldTimeRequest(*body).Execute()
}

// ActiveTimeline: Select the active world timeline: the active-command timeline with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world timeline selection
func (c *World) ActiveTimeline(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ActiveTimeline(ctx).WorldTimeRequest(*body).Execute()
}

// AddCamera: Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
//
// ctx: The request context.
// options: Wire request for `World.addCamera` with its payload fields.
//
// returns: The world with the camera added
func (c *World) AddCamera(ctx context.Context, options osbClient.WorldAddCameraOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddCameraRequest(options.Camera, options.World)
	return c.api.AddCamera(ctx).WorldAddCameraRequest(*body).Execute()
}

// AddScene: Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `World.addScene` with its payload fields.
//
// returns: The world with the scene added
func (c *World) AddScene(ctx context.Context, options osbClient.WorldAddSceneOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddSceneRequest(options.Scene, options.World)
	return c.api.AddScene(ctx).WorldAddSceneRequest(*body).Execute()
}

// AddTimeline: Add a timeline context to a world; timelines may only belong to worlds and scenes.
//
// ctx: The request context.
// options: Wire request for `World.addTimeline` with its payload fields.
//
// returns: The world with the timeline added
func (c *World) AddTimeline(ctx context.Context, options osbClient.WorldAddTimelineOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddTimelineRequest(options.Timeline, options.World)
	return c.api.AddTimeline(ctx).WorldAddTimelineRequest(*body).Execute()
}

// Create: Create an empty world value with its default 10x-50x scene-space configuration.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The new world value
func (c *World) Create(ctx context.Context, options osbClient.WorldCreateOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldCreateRequest()
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	return c.api.Create(ctx).WorldCreateRequest(*body).Execute()
}

// DofAt: Sample world-space depth-of-field opacity and blur for a camera distance.
//
// ctx: The request context.
// options: A world distance query (LOD/DOF).
//
// returns: The world-space DOF sample
func (c *World) DofAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.WorldDofResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api.DofAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Generate: Bake a world's active scenes and cameras through its world space into a storyboard model.
//
// ctx: The request context.
// options: Wire request for `World.generate` with its payload fields.
//
// returns: The baked storyboard model
func (c *World) Generate(ctx context.Context, options osbClient.WorldGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewWorldGenerateRequest(options.World)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api.Generate(ctx).WorldGenerateRequest(*body).Execute()
}

// LodAt: Select the world-space LOD level for a distance in world units.
//
// ctx: The request context.
// options: A world distance query (LOD/DOF).
//
// returns: The selected LOD level and detail scale
func (c *World) LodAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.LodSampleResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api.LodAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Space: Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The resolved world space
func (c *World) Space(ctx context.Context, options osbClient.WorldOptions) (*osbtk.WorldSpaceResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api.Space(ctx).WorldRequest(*body).Execute()
}

// TimeRange: Return the keyframed time span across a world's scenes, cameras and timelines.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The world's keyframed span
func (c *World) TimeRange(ctx context.Context, options osbClient.WorldOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api.TimeRange(ctx).WorldRequest(*body).Execute()
}
