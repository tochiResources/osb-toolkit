package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// worldBase is the abstract generated base client for World.
type worldBase struct {
	api         *osb.WorldService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newWorldBase(api *osb.WorldService, session *osb.ClientSession, owns bool, values ...any) *worldBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &worldBase{api: api, session: session, ownsSession: owns, value: value}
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
func (c *worldBase) ActiveCamera(ctx context.Context, options osbClient.WorldTimeOptions) (*osb.ActiveItemResult, *http.Response, error) {
	body := osb.NewWorldTimeRequest(runtimeBindingValue[osb.World](c.value))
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
func (c *worldBase) ActiveScene(ctx context.Context, options osbClient.WorldTimeOptions) (*osb.ActiveItemResult, *http.Response, error) {
	body := osb.NewWorldTimeRequest(runtimeBindingValue[osb.World](c.value))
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
func (c *worldBase) ActiveTimeline(ctx context.Context, options osbClient.WorldTimeOptions) (*osb.ActiveItemResult, *http.Response, error) {
	body := osb.NewWorldTimeRequest(runtimeBindingValue[osb.World](c.value))
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api.ActiveTimeline(ctx).WorldTimeRequest(*body).Execute()
}

// AddCamera: Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
//
// ctx: The request context.
// options: Wire request for `World.addCamera` with its payload fields.
//
// returns: The world with the camera added
func (c *worldBase) AddCamera(ctx context.Context, options osbClient.WorldAddCameraOptions) (*World, *http.Response, error) {
	body := osb.NewWorldAddCameraRequest(options.Camera, runtimeBindingValue[osb.World](c.value))
	value, resp, err := c.api.AddCamera(ctx).WorldAddCameraRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// AddScene: Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `World.addScene` with its payload fields.
//
// returns: The world with the scene added
func (c *worldBase) AddScene(ctx context.Context, options osbClient.WorldAddSceneOptions) (*World, *http.Response, error) {
	body := osb.NewWorldAddSceneRequest(options.Scene, runtimeBindingValue[osb.World](c.value))
	value, resp, err := c.api.AddScene(ctx).WorldAddSceneRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// AddTimeline: Add a timeline context to a world; timelines may only belong to worlds and scenes.
//
// ctx: The request context.
// options: Wire request for `World.addTimeline` with its payload fields.
//
// returns: The world with the timeline added
func (c *worldBase) AddTimeline(ctx context.Context, options osbClient.WorldAddTimelineOptions) (*World, *http.Response, error) {
	body := osb.NewWorldAddTimelineRequest(options.Timeline, runtimeBindingValue[osb.World](c.value))
	value, resp, err := c.api.AddTimeline(ctx).WorldAddTimelineRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// Create: Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The new world value
func (c *worldBase) Create(ctx context.Context, options osbClient.WorldCreateOptions) (*World, *http.Response, error) {
	body := osb.NewWorldCreateRequest()
	if options.Children != nil {
		body.SetChildren(options.Children)
	}
	if options.Color != nil {
		body.SetColor(options.Color)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Opacity != nil {
		body.SetOpacity(options.Opacity)
	}
	if options.Orientation != nil {
		body.SetOrientation(options.Orientation)
	}
	if options.Pivot != nil {
		body.SetPivot(options.Pivot)
	}
	if options.Position != nil {
		body.SetPosition(options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(options.Rotation)
	}
	if options.RotationX != nil {
		body.SetRotationX(options.RotationX)
	}
	if options.RotationY != nil {
		body.SetRotationY(options.RotationY)
	}
	if options.RotationZ != nil {
		body.SetRotationZ(options.RotationZ)
	}
	if options.Scale != nil {
		body.SetScale(options.Scale)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	if options.ZDepth != nil {
		body.SetZDepth(options.ZDepth)
	}
	value, resp, err := c.api.Create(ctx).WorldCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// DofAt: Sample world-space depth-of-field opacity and blur for a camera distance.
//
// ctx: The request context.
// options: A world distance query (LOD/DOF).
//
// returns: The world-space DOF sample
func (c *worldBase) DofAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osb.WorldDofResult, *http.Response, error) {
	body := osb.NewWorldDistanceRequest(options.Distance, runtimeBindingValue[osb.World](c.value))
	return c.api.DofAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Generate: Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
//
// ctx: The request context.
// options: Wire request for `World.generate` with its payload fields.
//
// returns: The baked storyboard model
func (c *worldBase) Generate(ctx context.Context, options osbClient.WorldGenerateOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewWorldGenerateRequest(runtimeBindingValue[osb.World](c.value))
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
func (c *worldBase) LodAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osb.LodSampleResult, *http.Response, error) {
	body := osb.NewWorldDistanceRequest(options.Distance, runtimeBindingValue[osb.World](c.value))
	return c.api.LodAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Space: Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
//
// ctx: The request context.
//
// returns: The resolved world space
func (c *worldBase) Space(ctx context.Context) (*osb.WorldSpaceResult, *http.Response, error) {
	body := osb.NewWorldRequest(runtimeBindingValue[osb.World](c.value))
	return c.api.Space(ctx).WorldRequest(*body).Execute()
}

// TimeRange: Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
//
// ctx: The request context.
//
// returns: The world's keyframed span
func (c *worldBase) TimeRange(ctx context.Context) (*osb.TimeRangeResult, *http.Response, error) {
	body := osb.NewWorldRequest(runtimeBindingValue[osb.World](c.value))
	return c.api.TimeRange(ctx).WorldRequest(*body).Execute()
}
