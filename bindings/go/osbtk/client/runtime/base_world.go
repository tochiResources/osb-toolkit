package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// worldBase is the abstract generated base client for World.
type worldBase struct {
	api *osbtk.WorldService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newWorldBase(api *osbtk.WorldService, session *osbtk.ClientSession, owns bool) *worldBase {
	return &worldBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *worldBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *worldBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// ActiveCamera: Select the active world camera: the active-command camera with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world camera selection
func (c *worldBase) ActiveCamera(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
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
func (c *worldBase) ActiveScene(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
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
func (c *worldBase) ActiveTimeline(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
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
func (c *worldBase) AddCamera(ctx context.Context, options osbClient.WorldAddCameraOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddCameraRequest(options.Camera, options.World)
	return c.api.AddCamera(ctx).WorldAddCameraRequest(*body).Execute()
}

// AddScene: Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `World.addScene` with its payload fields.
//
// returns: The world with the scene added
func (c *worldBase) AddScene(ctx context.Context, options osbClient.WorldAddSceneOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddSceneRequest(options.Scene, options.World)
	return c.api.AddScene(ctx).WorldAddSceneRequest(*body).Execute()
}

// AddTimeline: Add a timeline context to a world; timelines may only belong to worlds and scenes.
//
// ctx: The request context.
// options: Wire request for `World.addTimeline` with its payload fields.
//
// returns: The world with the timeline added
func (c *worldBase) AddTimeline(ctx context.Context, options osbClient.WorldAddTimelineOptions) (*osbtk.WorldInput, *http.Response, error) {
	body := osbtk.NewWorldAddTimelineRequest(options.Timeline, options.World)
	return c.api.AddTimeline(ctx).WorldAddTimelineRequest(*body).Execute()
}

// Create: Create an empty world value with its default 10x-50x scene-space configuration.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The new world value
func (c *worldBase) Create(ctx context.Context, options osbClient.WorldCreateOptions) (*osbtk.WorldInput, *http.Response, error) {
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
func (c *worldBase) DofAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.WorldDofResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api.DofAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Generate: Bake a world's active scenes and cameras through its world space into a storyboard model.
//
// ctx: The request context.
// options: Wire request for `World.generate` with its payload fields.
//
// returns: The baked storyboard model
func (c *worldBase) Generate(ctx context.Context, options osbClient.WorldGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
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
func (c *worldBase) LodAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.LodSampleResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api.LodAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Space: Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The resolved world space
func (c *worldBase) Space(ctx context.Context, options osbClient.WorldOptions) (*osbtk.WorldSpaceResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api.Space(ctx).WorldRequest(*body).Execute()
}

// TimeRange: Return the keyframed time span across a world's scenes, cameras and timelines.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The world's keyframed span
func (c *worldBase) TimeRange(ctx context.Context, options osbClient.WorldOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api.TimeRange(ctx).WorldRequest(*body).Execute()
}
