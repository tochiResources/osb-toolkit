package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// worldBase is the stateless generated base client for World.
type worldBase struct{}

// api returns the generated World service bound to the shared stateless native bridge.
func (c worldBase) api() *osbtk.WorldService {
	return osbtk.StatelessAPI().WorldAPI
}

// ActiveCamera: Select the active world camera: the active-command camera with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world camera selection
func (c worldBase) ActiveCamera(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().ActiveCamera(ctx).WorldTimeRequest(*body).Execute()
}

// ActiveScene: Select the active world scene: the active-command scene with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world scene selection
func (c worldBase) ActiveScene(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().ActiveScene(ctx).WorldTimeRequest(*body).Execute()
}

// ActiveTimeline: Select the active world timeline: the active-command timeline with the largest index.
//
// ctx: The request context.
// options: A world active-selection query at a time.
//
// returns: The active world timeline selection
func (c worldBase) ActiveTimeline(ctx context.Context, options osbClient.WorldTimeOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewWorldTimeRequest(options.World)
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	return c.api().ActiveTimeline(ctx).WorldTimeRequest(*body).Execute()
}

// AddCamera: Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
//
// ctx: The request context.
// options: Wire request for `World.addCamera` with its payload fields.
//
// returns: The world with the camera added
func (c worldBase) AddCamera(ctx context.Context, options osbClient.WorldAddCameraOptions) (*osbtk.World, *http.Response, error) {
	body := osbtk.NewWorldAddCameraRequest(options.Camera, options.World)
	return c.api().AddCamera(ctx).WorldAddCameraRequest(*body).Execute()
}

// AddScene: Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
//
// ctx: The request context.
// options: Wire request for `World.addScene` with its payload fields.
//
// returns: The world with the scene added
func (c worldBase) AddScene(ctx context.Context, options osbClient.WorldAddSceneOptions) (*osbtk.World, *http.Response, error) {
	body := osbtk.NewWorldAddSceneRequest(options.Scene, options.World)
	return c.api().AddScene(ctx).WorldAddSceneRequest(*body).Execute()
}

// AddTimeline: Add a timeline context to a world; timelines may only belong to worlds and scenes.
//
// ctx: The request context.
// options: Wire request for `World.addTimeline` with its payload fields.
//
// returns: The world with the timeline added
func (c worldBase) AddTimeline(ctx context.Context, options osbClient.WorldAddTimelineOptions) (*osbtk.World, *http.Response, error) {
	body := osbtk.NewWorldAddTimelineRequest(options.Timeline, options.World)
	return c.api().AddTimeline(ctx).WorldAddTimelineRequest(*body).Execute()
}

// Create: Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The new world value
func (c worldBase) Create(ctx context.Context, options osbClient.WorldCreateOptions) (*osbtk.World, *http.Response, error) {
	body := osbtk.NewWorldCreateRequest()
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
	if options.Pivot != nil {
		body.SetPivot(options.Pivot)
	}
	if options.Position != nil {
		body.SetPosition(options.Position)
	}
	if options.Rotation != nil {
		body.SetRotation(options.Rotation)
	}
	if options.RotationQuaternion != nil {
		body.SetRotationQuaternion(options.RotationQuaternion)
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
	return c.api().Create(ctx).WorldCreateRequest(*body).Execute()
}

// DofAt: Sample world-space depth-of-field opacity and blur for a camera distance.
//
// ctx: The request context.
// options: A world distance query (LOD/DOF).
//
// returns: The world-space DOF sample
func (c worldBase) DofAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.WorldDofResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api().DofAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Generate: Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
//
// ctx: The request context.
// options: Wire request for `World.generate` with its payload fields.
//
// returns: The baked storyboard model
func (c worldBase) Generate(ctx context.Context, options osbClient.WorldGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewWorldGenerateRequest(options.World)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api().Generate(ctx).WorldGenerateRequest(*body).Execute()
}

// LodAt: Select the world-space LOD level for a distance in world units.
//
// ctx: The request context.
// options: A world distance query (LOD/DOF).
//
// returns: The selected LOD level and detail scale
func (c worldBase) LodAt(ctx context.Context, options osbClient.WorldDistanceOptions) (*osbtk.LodSampleResult, *http.Response, error) {
	body := osbtk.NewWorldDistanceRequest(options.Distance, options.World)
	return c.api().LodAt(ctx).WorldDistanceRequest(*body).Execute()
}

// Space: Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The resolved world space
func (c worldBase) Space(ctx context.Context, options osbClient.WorldOptions) (*osbtk.WorldSpaceResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api().Space(ctx).WorldRequest(*body).Execute()
}

// TimeRange: Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
//
// ctx: The request context.
// options: A world inspection request.
//
// returns: The world's keyframed span
func (c worldBase) TimeRange(ctx context.Context, options osbClient.WorldOptions) (*osbtk.TimeRangeResult, *http.Response, error) {
	body := osbtk.NewWorldRequest(options.World)
	return c.api().TimeRange(ctx).WorldRequest(*body).Execute()
}
