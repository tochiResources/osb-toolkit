package runtime

import (
	"context"
	"fmt"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// generatorBase is the abstract generated base client for Generator.
type generatorBase struct {
	api         *osbtk.GeneratorService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newGeneratorBase(api *osbtk.GeneratorService, session *osbtk.ClientSession, owns bool) *generatorBase {
	return &generatorBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *generatorBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *generatorBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Sprite creates a Sprite client bound to a layer/sprite handle pair on this runtime.
func (c *generatorBase) Sprite(layer, sprite int32) *Sprite {
	return newSpriteFromSession(c.session, layer, sprite, false)
}

// ActiveContext: Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.
//
// ctx: The request context.
// options: A generator runtime timeline context info query.
//
// returns: The active timeline context information
func (c *generatorBase) ActiveContext(ctx context.Context, options osbClient.GeneratorTimelineInfoOptions) (*osbtk.TimelineContextInfo, *http.Response, error) {
	body := osbtk.NewGeneratorTimelineInfoRequest()
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	return c.api.ActiveContext(ctx).GeneratorTimelineInfoRequest(*body).Execute()
}

// ActiveTimeline: Select the active timeline at a time: the active-command timeline with the largest index.
//
// ctx: The request context.
// options: A generator runtime timeline context info query.
//
// returns: The active timeline selection
func (c *generatorBase) ActiveTimeline(ctx context.Context, options osbClient.GeneratorTimelineInfoOptions) (*osbtk.ActiveItemResult, *http.Response, error) {
	body := osbtk.NewGeneratorTimelineInfoRequest()
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	return c.api.ActiveTimeline(ctx).GeneratorTimelineInfoRequest(*body).Execute()
}

// AddDependency: Register a project-relative path as a generator dependency for host watching.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The dependency was registered for host watching
func (c *generatorBase) AddDependency(ctx context.Context, options osbClient.PathOptions) (*http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	_, resp, err := c.api.AddDependency(ctx).PathRequest(*body).Execute()
	return resp, err
}

// AssignDifficulty: Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
//
// ctx: The request context.
// options: A generator runtime difficulty assignment request.
//
// returns: The updated timeline context information
func (c *generatorBase) AssignDifficulty(ctx context.Context, options osbClient.GeneratorAssignDifficultyOptions) (*osbtk.TimelineContextInfo, *http.Response, error) {
	body := osbtk.NewGeneratorAssignDifficultyRequest(options.Beatmap)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	return c.api.AssignDifficulty(ctx).GeneratorAssignDifficultyRequest(*body).Execute()
}

// AssignMapset: Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.
//
// ctx: The request context.
// options: A generator runtime mapset assignment request.
//
// returns: The updated timeline context information
func (c *generatorBase) AssignMapset(ctx context.Context, options osbClient.GeneratorAssignMapsetOptions) (*osbtk.TimelineContextInfo, *http.Response, error) {
	body := osbtk.NewGeneratorAssignMapsetRequest(options.Mapset)
	if options.Select != nil {
		body.SetSelect(*options.Select)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	return c.api.AssignMapset(ctx).GeneratorAssignMapsetRequest(*body).Execute()
}

// AudioDuration: Return the duration of the runtime's loaded audio in milliseconds.
//
// ctx: The request context.
//
// returns: The loaded audio duration in milliseconds
func (c *generatorBase) AudioDuration(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api.AudioDuration(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.AudioDuration, resp, nil
}

// BeatDurationAt: Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active beatmap beat duration at the queried time
func (c *generatorBase) BeatDurationAt(ctx context.Context, options osbClient.TimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	value, resp, err := c.api.BeatDurationAt(ctx).TimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Beatmap: Return the currently selected beatmap, or null when none is loaded.
//
// ctx: The request context.
//
// returns: The loaded beatmap, or null
func (c *generatorBase) Beatmap(ctx context.Context) (*osbtk.Beatmap, *http.Response, error) {
	return c.api.Beatmap(ctx).Execute()
}

// BeatmapCount: Return the number of beatmaps loaded into the generator context.
//
// ctx: The request context.
//
// returns: The number of loaded beatmaps
func (c *generatorBase) BeatmapCount(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api.BeatmapCount(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Beatmaps: Return every beatmap loaded into the generator context.
//
// ctx: The request context.
//
// returns: The loaded beatmaps
func (c *generatorBase) Beatmaps(ctx context.Context) (*osbtk.BeatmapsResult, *http.Response, error) {
	return c.api.Beatmaps(ctx).Execute()
}

// BeginTransaction: Snapshot the current storyboard so later changes can be rolled back.
//
// ctx: The request context.
//
// returns: The storyboard snapshot was recorded for rollback
func (c *generatorBase) BeginTransaction(ctx context.Context) (*http.Response, error) {
	_, resp, err := c.api.BeginTransaction(ctx).Execute()
	return resp, err
}

// BpmAt: Return the active beatmap's BPM at a time, preferring the active timeline difficulty.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active beatmap BPM at the queried time
func (c *generatorBase) BpmAt(ctx context.Context, options osbClient.TimeOptions) (float64, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	value, resp, err := c.api.BpmAt(ctx).TimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// CommitTransaction: Accept the most recent transaction snapshot and keep its changes.
//
// ctx: The request context.
//
// returns: Whether a transaction was committed
func (c *generatorBase) CommitTransaction(ctx context.Context) (bool, *http.Response, error) {
	value, resp, err := c.api.CommitTransaction(ctx).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ConfigureContext: Update the generator context paths, name, storyboard folder and RNG seed.
//
// ctx: The request context.
// options: Configure generator context paths and metadata.
//
// returns: The updated generator context metadata
func (c *generatorBase) ConfigureContext(ctx context.Context, options osbClient.GeneratorContextOptions) (*osbtk.GeneratorContextInfo, *http.Response, error) {
	body := osbtk.NewGeneratorContextRequest()
	if options.BaseName != nil {
		body.SetBaseName(*options.BaseName)
	}
	if options.Filesystem != nil {
		body.SetFilesystem(*options.Filesystem)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.MapsetPath != nil {
		body.SetMapsetPath(*options.MapsetPath)
	}
	if options.Multithreaded != nil {
		body.SetMultithreaded(*options.Multithreaded)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.ProjectPath != nil {
		body.SetProjectPath(*options.ProjectPath)
	}
	if options.RandomSeed != nil {
		body.SetRandomSeed(*options.RandomSeed)
	}
	if options.StoryboardFolder != nil {
		body.SetStoryboardFolder(*options.StoryboardFolder)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api.ConfigureContext(ctx).GeneratorContextRequest(*body).Execute()
}

// ContextInfo: Return the generator context metadata, log and tracked dependencies.
//
// ctx: The request context.
//
// returns: The generator context metadata
func (c *generatorBase) ContextInfo(ctx context.Context) (*osbtk.GeneratorContextInfo, *http.Response, error) {
	return c.api.ContextInfo(ctx).Execute()
}

// ControlPointAt: Return the control point active in the loaded beatmap at a time.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active control point, or null
func (c *generatorBase) ControlPointAt(ctx context.Context, options osbClient.TimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	return c.api.ControlPointAt(ctx).TimeRequest(*body).Execute()
}

// ControlPoints: Return all control points from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's control points
func (c *generatorBase) ControlPoints(ctx context.Context) (*osbtk.ControlPointsResult, *http.Response, error) {
	return c.api.ControlPoints(ctx).Execute()
}

// CreateAudio: Create an audio client bound to this generator's runtime.
//
// ctx: The request context.
//
// returns: The audio client is ready
func (c *generatorBase) CreateAudio(ctx context.Context) (*Audio, *http.Response, error) {
	_, resp, err := c.api.CreateAudio(ctx).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newAudioFromSession(c.session, false), resp, nil
}

// CreateCamera: Create a 2D or 3D camera reference value for use in a scene.
//
// ctx: The request context.
// options: Create a 2D or 3D camera reference value for use in a scene.
//
// returns: A new 2D or 3D camera value
func (c *generatorBase) CreateCamera(ctx context.Context, options osbClient.GeneratorCameraCreateOptions) (*osbtk.SceneCameraValue, *http.Response, error) {
	body := osbtk.NewGeneratorCameraCreateRequest(options.Dimension)
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateCamera(ctx).GeneratorCameraCreateRequest(*body).Execute()
}

// CreateGroup: Create an anonymous nested child group beneath the specified parent layer or group.
//
// ctx: The request context.
// options: Create an anonymous nested child group beneath the specified parent layer or group.
//
// returns: The created group handle
func (c *generatorBase) CreateGroup(ctx context.Context, options osbClient.GeneratorGroupOptions) (*Group, *http.Response, error) {
	body := osbtk.NewGeneratorGroupRequest(options.Parent)
	handle, resp, err := c.api.CreateGroup(ctx).GeneratorGroupRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateLine: Create a 3D line node referencing a line texture and optional thickness metadata.
//
// ctx: The request context.
// options: Create a 3D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 3D line node
func (c *generatorBase) CreateLine(ctx context.Context, options osbClient.Line3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateLine(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateMesh: Create a 3D mesh node referencing a mesh texture and optional bitmap size.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: A new 3D mesh node
func (c *generatorBase) CreateMesh(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateMesh(ctx).Mesh3dCreateRequest(*body).Execute()
}

// CreateNode: Create a 2D or 3D scene node value of the requested dimension.
//
// ctx: The request context.
// options: Create a 2D or 3D scene node value of the requested dimension.
//
// returns: A new 2D or 3D node value
func (c *generatorBase) CreateNode(ctx context.Context, options osbClient.GeneratorNodeCreateOptions) (*osbtk.SceneNodeValue, *http.Response, error) {
	body := osbtk.NewGeneratorNodeCreateRequest(options.Dimension)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateNode(ctx).GeneratorNodeCreateRequest(*body).Execute()
}

// CreateScene: Create an empty 2D or 3D scene value for building a baked storyboard.
//
// ctx: The request context.
// options: A `Generator.createScene` request: the scene dimension and optional metadata.
//
// returns: An empty scene value
func (c *generatorBase) CreateScene(ctx context.Context, options osbClient.SceneCreateOptions) (*osbtk.Scene, *http.Response, error) {
	body := osbtk.NewSceneCreateRequest(options.Kind)
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateScene(ctx).SceneCreateRequest(*body).Execute()
}

// CreateSprite: Create a 2D or 3D sprite node value of the requested dimension.
//
// ctx: The request context.
// options: Create a 2D or 3D sprite node value of the requested dimension.
//
// returns: A new 2D or 3D sprite node value
func (c *generatorBase) CreateSprite(ctx context.Context, options osbClient.GeneratorSpriteCreateOptions) (*osbtk.SceneNodeValue, *http.Response, error) {
	body := osbtk.NewGeneratorSpriteCreateRequest(options.Dimension, options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Origin3d != nil {
		body.SetOrigin3d(*options.Origin3d)
	}
	return c.api.CreateSprite(ctx).GeneratorSpriteCreateRequest(*body).Execute()
}

// CreateTimeline: Create a timeline context and append it to the runtime's world when one exists.
//
// ctx: The request context.
// options: Wire request for `Generator.createTimeline` with its payload fields.
//
// returns: The new timeline context
func (c *generatorBase) CreateTimeline(ctx context.Context, options osbClient.GeneratorTimelineCreateOptions) (*osbtk.TimelineContext, *http.Response, error) {
	body := osbtk.NewGeneratorTimelineCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateTimeline(ctx).GeneratorTimelineCreateRequest(*body).Execute()
}

// CreateTriangle: Create a 3D triangle node referencing a triangle texture.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 3D triangle node
func (c *generatorBase) CreateTriangle(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateTriangle(ctx).Triangle3dCreateRequest(*body).Execute()
}

// CreateWorld: Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The created world value
func (c *generatorBase) CreateWorld(ctx context.Context, options osbClient.WorldCreateOptions) (*osbtk.World, *http.Response, error) {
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
	return c.api.CreateWorld(ctx).WorldCreateRequest(*body).Execute()
}

// Generate: Build and return the storyboard model authored through the generator runtime.
//
// ctx: The request context.
//
// returns: The built storyboard model
func (c *generatorBase) Generate(ctx context.Context) (*osbtk.Storyboard, *http.Response, error) {
	return c.api.Generate(ctx).Execute()
}

// GenerateScene: Bake a 2D or 3D scene into a storyboard model.
//
// ctx: The request context.
// options: A `Generator.generateScene` request: the scene to bake.
//
// returns: The baked storyboard model
func (c *generatorBase) GenerateScene(ctx context.Context, options osbClient.SceneGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewSceneGenerateRequest(options.Scene)
	return c.api.GenerateScene(ctx).SceneGenerateRequest(*body).Execute()
}

// GetBeatmap: Return a loaded beatmap by difficulty name, or null when it is missing.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: The named beatmap, or null
func (c *generatorBase) GetBeatmap(ctx context.Context, options osbClient.BeatmapNameOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewBeatmapNameRequest(options.Name)
	return c.api.GetBeatmap(ctx).BeatmapNameRequest(*body).Execute()
}

// GetBitmap: Read image dimensions and metadata from an arbitrary file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image dimensions at an arbitrary path
func (c *generatorBase) GetBitmap(ctx context.Context, options osbClient.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetBitmap(ctx).PathRequest(*body).Execute()
}

// GetCamera: Find a generator or scene camera by index or name.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching camera value
func (c *generatorBase) GetCamera(ctx context.Context, lookup any) (*osbtk.SceneCameraValue, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return c.api.GetCamera(ctx).GeneratorObjectRequest(*body).Execute()
}

// GetFft: Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
//
// ctx: The request context.
// options: An FFT request against the runtime's loaded audio.
//
// returns: The FFT magnitudes
func (c *generatorBase) GetFft(ctx context.Context, options osbClient.GetFftOptions) (*osbtk.FftResult, *http.Response, error) {
	body := osbtk.NewGetFftRequest(options.Magnitudes, options.Time)
	if options.Cutoff != nil {
		body.SetCutoff(*options.Cutoff)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.FloatingPointValues != nil {
		body.SetFloatingPointValues(*options.FloatingPointValues)
	}
	if options.FrequencyCutoff != nil {
		body.SetFrequencyCutoff(*options.FrequencyCutoff)
	}
	if options.LengthMultiplier != nil {
		body.SetLengthMultiplier(*options.LengthMultiplier)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	if options.SplitChannels != nil {
		body.SetSplitChannels(*options.SplitChannels)
	}
	if options.Stretch != nil {
		body.SetStretch(*options.Stretch)
	}
	return c.api.GetFft(ctx).GetFftRequest(*body).Execute()
}

// GetFftFrequency: Return the dominant or custom FFT frequency for the loaded audio.
//
// ctx: The request context.
// options: Query the FFT frequency for an audio path or custom override.
//
// returns: The FFT frequency in hertz
func (c *generatorBase) GetFftFrequency(ctx context.Context, options osbClient.FftFrequencyOptions) (float64, *http.Response, error) {
	body := osbtk.NewFftFrequencyRequest()
	if options.CustomFrequency != nil {
		body.SetCustomFrequency(*options.CustomFrequency)
	}
	if options.Path != nil {
		body.SetPath(*options.Path)
	}
	value, resp, err := c.api.GetFftFrequency(ctx).FftFrequencyRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// GetLayer: Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: The resolved layer handle
func (c *generatorBase) GetLayer(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer, *http.Response, error) {
	body := osbtk.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	handle, resp, err := c.api.GetLayer(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newLayerFromSession(c.session, handle.Layer, false), resp, nil
}

// GetLine: Find a created or scene-contained line node by index or name.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching line node
func (c *generatorBase) GetLine(ctx context.Context, lookup any) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return c.api.GetLine(ctx).GeneratorObjectRequest(*body).Execute()
}

// GetMapsetBitmap: Read image dimensions from a path relative to the mapset root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset image dimensions
func (c *generatorBase) GetMapsetBitmap(ctx context.Context, options osbClient.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetMapsetBitmap(ctx).PathRequest(*body).Execute()
}

// GetMesh: Find a created or scene-contained mesh node by index or name.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching mesh node
func (c *generatorBase) GetMesh(ctx context.Context, lookup any) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return c.api.GetMesh(ctx).GeneratorObjectRequest(*body).Execute()
}

// GetProjectBitmap: Read image dimensions from a path relative to the project root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The project image dimensions
func (c *generatorBase) GetProjectBitmap(ctx context.Context, options osbClient.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetProjectBitmap(ctx).PathRequest(*body).Execute()
}

// GetScene: Find a generator scene by index or name.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching scene value
func (c *generatorBase) GetScene(ctx context.Context, lookup any) (*osbtk.Scene, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return c.api.GetScene(ctx).GeneratorObjectRequest(*body).Execute()
}

// GetSprite: Find a storyboard sprite by global index or name across all layers.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching sprite handle
func (c *generatorBase) GetSprite(ctx context.Context, lookup any) (*Sprite, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	handle, resp, err := c.api.GetSprite(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSpriteFromSession(c.session, handle.Layer, handle.Sprite, false), resp, nil
}

// GetTriangle: Find a created or scene-contained triangle node by index or name.
//
// ctx: The request context.
// lookup: The object index (int or int32) or object name (string).
//
// returns: The matching triangle node
func (c *generatorBase) GetTriangle(ctx context.Context, lookup any) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osbtk: object index or name is required")
	}
	return c.api.GetTriangle(ctx).GeneratorObjectRequest(*body).Execute()
}

// HitObjects: Return the hit objects from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's hit objects
func (c *generatorBase) HitObjects(ctx context.Context) (*osbtk.HitObjectsResult, *http.Response, error) {
	return c.api.HitObjects(ctx).Execute()
}

// ImportOsb: Import .osb storyboard text into the active storyboard and return its sprite count.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The sprite count after import
func (c *generatorBase) ImportOsb(ctx context.Context, options osbClient.TextRequestOptions) (int32, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	value, resp, err := c.api.ImportOsb(ctx).TextRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.SpriteCount, resp, nil
}

// IsWatched: Return whether a path is registered as a generator dependency.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a registered dependency
func (c *generatorBase) IsWatched(ctx context.Context, options osbClient.PathOptions) (bool, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.IsWatched(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// LoadAudio: Load a WAV audio file into the generator context and return its duration.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The loaded audio duration in milliseconds
func (c *generatorBase) LoadAudio(ctx context.Context, options osbClient.PathOptions) (float64, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.LoadAudio(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.AudioDuration, resp, nil
}

// LoadBeatmap: Parse .osu text and make it the active beatmap.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: A summary of the loaded beatmap
func (c *generatorBase) LoadBeatmap(ctx context.Context, options osbClient.TextRequestOptions) (*osbtk.LoadBeatmapResult, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.LoadBeatmap(ctx).TextRequest(*body).Execute()
}

// LoadBeatmapFile: Parse a .osu file and make it the active beatmap.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: A summary of the loaded beatmap
func (c *generatorBase) LoadBeatmapFile(ctx context.Context, options osbClient.PathOptions) (*osbtk.LoadBeatmapResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.LoadBeatmapFile(ctx).PathRequest(*body).Execute()
}

// LoadMapset: Load every .osu file from a mapset directory into the context.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The beatmaps loaded from the mapset directory
func (c *generatorBase) LoadMapset(ctx context.Context, options osbClient.PathOptions) (*osbtk.BeatmapsResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.LoadMapset(ctx).PathRequest(*body).Execute()
}

// Log: Append a line to the generator log.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The line was appended to the generator log
func (c *generatorBase) Log(ctx context.Context, options osbClient.TextRequestOptions) (*http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	_, resp, err := c.api.Log(ctx).TextRequest(*body).Execute()
	return resp, err
}

// LogText: Return the accumulated generator log text.
//
// ctx: The request context.
//
// returns: The generator log text
func (c *generatorBase) LogText(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api.LogText(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// Random: Return a deterministic random number in the requested range.
//
// ctx: The request context.
// options: A deterministic random request.
//
// returns: A deterministic random value
func (c *generatorBase) Random(ctx context.Context, options osbClient.RandomOptions) (float64, *http.Response, error) {
	body := osbtk.NewRandomRequest(options.Max, options.Min)
	value, resp, err := c.api.Random(ctx).RandomRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RandomInt: Return a deterministic random 64-bit integer in the requested range.
//
// ctx: The request context.
// options: An integer random request (`min..max` with an exclusive upper bound).
//
// returns: A deterministic random integer in min..max
func (c *generatorBase) RandomInt(ctx context.Context, options osbClient.RandomIntOptions) (*osbtk.IntResult, *http.Response, error) {
	body := osbtk.NewRandomIntRequest(options.Max, options.Min)
	return c.api.RandomInt(ctx).RandomIntRequest(*body).Execute()
}

// RandomSeed: Return the current deterministic RNG seed.
//
// ctx: The request context.
//
// returns: The current RNG seed
func (c *generatorBase) RandomSeed(ctx context.Context) (*osbtk.SeedResult, *http.Response, error) {
	return c.api.RandomSeed(ctx).Execute()
}

// ReadMapsetFile: Read a text file relative to the mapset root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset file's text contents
func (c *generatorBase) ReadMapsetFile(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.ReadMapsetFile(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ReadProjectFile: Read a text file relative to the project root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The project file's text contents
func (c *generatorBase) ReadProjectFile(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.ReadProjectFile(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// RollbackTransaction: Restore the storyboard to the most recent transaction snapshot.
//
// ctx: The request context.
//
// returns: Whether a transaction was rolled back
func (c *generatorBase) RollbackTransaction(ctx context.Context) (bool, *http.Response, error) {
	value, resp, err := c.api.RollbackTransaction(ctx).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Scenes: Return the scenes created in the runtime and their count.
//
// ctx: The request context.
//
// returns: The runtime's scenes and count
func (c *generatorBase) Scenes(ctx context.Context) (*osbtk.SceneListResult, *http.Response, error) {
	return c.api.Scenes(ctx).Execute()
}

// Seed: Set the generator's deterministic RNG seed and return it.
//
// ctx: The request context.
// options: Set the deterministic RNG seed.
//
// returns: The applied RNG seed
func (c *generatorBase) Seed(ctx context.Context, options osbClient.RandomSeedOptions) (*osbtk.SeedResult, *http.Response, error) {
	body := osbtk.NewRandomSeedRequest(options.Seed)
	return c.api.Seed(ctx).RandomSeedRequest(*body).Execute()
}

// SelectBeatmap: Select a loaded beatmap by difficulty name and report whether it exists.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: Whether a beatmap with the name exists and is now active
func (c *generatorBase) SelectBeatmap(ctx context.Context, options osbClient.BeatmapNameOptions) (bool, *http.Response, error) {
	body := osbtk.NewBeatmapNameRequest(options.Name)
	value, resp, err := c.api.SelectBeatmap(ctx).BeatmapNameRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SelectDifficulty: Switch the active .osu difficulty of a runtime timeline context by name.
//
// ctx: The request context.
// options: A generator runtime difficulty selection request.
//
// returns: Whether the difficulty was selected
func (c *generatorBase) SelectDifficulty(ctx context.Context, options osbClient.GeneratorSelectDifficultyOptions) (bool, *http.Response, error) {
	body := osbtk.NewGeneratorSelectDifficultyRequest(options.Difficulty)
	if options.Mapset != nil {
		body.SetMapset(*options.Mapset)
	}
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	value, resp, err := c.api.SelectDifficulty(ctx).GeneratorSelectDifficultyRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SelectMapset: Switch the active mapset of a runtime timeline context by name.
//
// ctx: The request context.
// options: A generator runtime mapset selection request.
//
// returns: Whether the mapset was selected
func (c *generatorBase) SelectMapset(ctx context.Context, options osbClient.GeneratorSelectMapsetOptions) (bool, *http.Response, error) {
	body := osbtk.NewGeneratorSelectMapsetRequest(options.Name)
	if options.Timeline != nil {
		body.SetTimeline(*options.Timeline)
	}
	value, resp, err := c.api.SelectMapset(ctx).GeneratorSelectMapsetRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SelectTimeline: Select the active timeline context by index or name for generator context queries.
//
// ctx: The request context.
// options: A generator runtime timeline reference/selection request.
//
// returns: Whether a matching timeline was selected
func (c *generatorBase) SelectTimeline(ctx context.Context, options osbClient.GeneratorTimelineSelectOptions) (bool, *http.Response, error) {
	body := osbtk.NewGeneratorTimelineSelectRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.SelectTimeline(ctx).GeneratorTimelineSelectRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SetLog: Replace the generator log text.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The generator log text was replaced
func (c *generatorBase) SetLog(ctx context.Context, options osbClient.TextRequestOptions) (*http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	_, resp, err := c.api.SetLog(ctx).TextRequest(*body).Execute()
	return resp, err
}

// SpriteCount: Return the number of sprites in the generated storyboard.
//
// ctx: The request context.
//
// returns: The storyboard sprite count
func (c *generatorBase) SpriteCount(ctx context.Context) (int32, *http.Response, error) {
	value, resp, err := c.api.SpriteCount(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.SpriteCount, resp, nil
}

// Storyboard: Return the current storyboard model built by the generator.
//
// ctx: The request context.
//
// returns: The built storyboard model
func (c *generatorBase) Storyboard(ctx context.Context) (*osbtk.Storyboard, *http.Response, error) {
	return c.api.Storyboard(ctx).Execute()
}

// TimingPointAt: Return the red timing point active in the loaded beatmap at a time.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active red timing point
func (c *generatorBase) TimingPointAt(ctx context.Context, options osbClient.TimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	return c.api.TimingPointAt(ctx).TimeRequest(*body).Execute()
}

// TimingPoints: Return the red timing points from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's red timing points
func (c *generatorBase) TimingPoints(ctx context.Context) (*osbtk.TimingPointsResult, *http.Response, error) {
	return c.api.TimingPoints(ctx).Execute()
}

// TimingTicks: Generate timing ticks over a span using the loaded beatmap.
//
// ctx: The request context.
// options: A runtime `Generator.timingTicks` request against the active beatmap.
//
// returns: The timing ticks in the requested range
func (c *generatorBase) TimingTicks(ctx context.Context, options osbClient.TimingTickSpanOptions) (*osbtk.TimingTicksResult, *http.Response, error) {
	body := osbtk.NewTimingTickSpanRequest(options.EndTime, options.SnapDivisor, options.StartTime)
	return c.api.TimingTicks(ctx).TimingTickSpanRequest(*body).Execute()
}

// World: Return the runtime's single world, or null when no world has been created yet.
//
// ctx: The request context.
//
// returns: The runtime's world, or null
func (c *generatorBase) World(ctx context.Context) (*osbtk.OptionalWorldResult, *http.Response, error) {
	return c.api.World(ctx).Execute()
}
