package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Generator is the clean high-level client.
type Generator struct {
	api *osbtk.GeneratorService
}

func NewGenerator(api *osbtk.GeneratorService) *Generator {
	return &Generator{api: api}
}

func IsGenerator(value any) bool {
	_, ok := value.(*Generator)
	return ok
}

// Beatmap: Calls the Generator.beatmap bridge operation.
//
// ctx: The request context.
//
// returns: The loaded beatmap, or null
func (c *Generator) Beatmap(ctx context.Context) (*osbtk.Beatmap, *http.Response, error) {
	return c.api.Beatmap(ctx).Execute()
}

// BeatmapCount: Calls the Generator.beatmapCount bridge operation.
//
// ctx: The request context.
//
// returns: The number of loaded beatmaps
func (c *Generator) BeatmapCount(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api.BeatmapCount(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Beatmaps: Calls the Generator.beatmaps bridge operation.
//
// ctx: The request context.
//
// returns: The loaded beatmaps
func (c *Generator) Beatmaps(ctx context.Context) (*osbtk.BeatmapsResult, *http.Response, error) {
	return c.api.Beatmaps(ctx).Execute()
}

// BeginTransaction: Calls the Generator.beginTransaction bridge operation.
//
// ctx: The request context.
//
// returns: Acknowledged
func (c *Generator) BeginTransaction(ctx context.Context) (*http.Response, error) {
	_, resp, err := c.api.BeginTransaction(ctx).Execute()
	return resp, err
}

// CommitTransaction: Calls the Generator.commitTransaction bridge operation.
//
// ctx: The request context.
//
// returns: Whether a transaction was committed
func (c *Generator) CommitTransaction(ctx context.Context) (bool, *http.Response, error) {
	value, resp, err := c.api.CommitTransaction(ctx).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ControlPointAt: A time query.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active control point, or null
func (c *Generator) ControlPointAt(ctx context.Context, options clean.TimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	return c.api.ControlPointAt(ctx).TimeRequest(*body).Execute()
}

// ControlPoints: Calls the Generator.controlPoints bridge operation.
//
// ctx: The request context.
//
// returns: The active beatmap's control points
func (c *Generator) ControlPoints(ctx context.Context) (*osbtk.ControlPointsResult, *http.Response, error) {
	return c.api.ControlPoints(ctx).Execute()
}

// CreateCamera: A `Generator.createCamera` request.
//
// ctx: The request context.
// options: A `Generator.createCamera` request.
//
// returns: A new 2D or 3D camera value
func (c *Generator) CreateCamera(ctx context.Context, options clean.GeneratorCameraCreateOptions) (*osbtk.SceneCameraValue, *http.Response, error) {
	body := osbtk.NewGeneratorCameraCreateRequest(options.Dimension)
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	return c.api.CreateCamera(ctx).GeneratorCameraCreateRequest(*body).Execute()
}

// CreateLayer: Resolve (or create) a layer by name.
//
// ctx: The request context.
// options: Resolve (or create) a layer by name.
//
// returns: The layer handle
func (c *Generator) CreateLayer(ctx context.Context, options clean.LayerHandleOptions) (int32, *http.Response, error) {
	body := osbtk.NewLayerHandleRequest(options.Name)
	value, resp, err := c.api.CreateLayer(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Layer, resp, nil
}

// CreateLine: A `Line3d.create` request.
//
// ctx: The request context.
// options: A `Line3d.create` request.
//
// returns: A new 3D line node
func (c *Generator) CreateLine(ctx context.Context, options clean.Line3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateLine(ctx).Line3dCreateRequest(*body).Execute()
}

// CreateMesh: A `Mesh3d.create` request.
//
// ctx: The request context.
// options: A `Mesh3d.create` request.
//
// returns: A new 3D mesh node
func (c *Generator) CreateMesh(ctx context.Context, options clean.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateMesh(ctx).Mesh3dCreateRequest(*body).Execute()
}

// CreateNode: A `Generator.createNode` request.
//
// ctx: The request context.
// options: A `Generator.createNode` request.
//
// returns: A new 2D or 3D node value
func (c *Generator) CreateNode(ctx context.Context, options clean.GeneratorNodeCreateOptions) (*osbtk.SceneNodeValue, *http.Response, error) {
	body := osbtk.NewGeneratorNodeCreateRequest(options.Dimension)
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateNode(ctx).GeneratorNodeCreateRequest(*body).Execute()
}

// CreateScene: A `Generator.createScene` request: the scene dimension.
//
// ctx: The request context.
// options: A `Generator.createScene` request: the scene dimension.
//
// returns: An empty scene value
func (c *Generator) CreateScene(ctx context.Context, options clean.SceneCreateOptions) (*osbtk.SceneInput, *http.Response, error) {
	body := osbtk.NewSceneCreateRequest(options.Kind)
	return c.api.CreateScene(ctx).SceneCreateRequest(*body).Execute()
}

// CreateSegment: A `Generator.createSegment` request.
//
// ctx: The request context.
// options: A `Generator.createSegment` request.
//
// returns: The new segment handle
func (c *Generator) CreateSegment(ctx context.Context, options clean.GeneratorSegmentOptions) (int32, *http.Response, error) {
	body := osbtk.NewGeneratorSegmentRequest(options.Parent)
	value, resp, err := c.api.CreateSegment(ctx).GeneratorSegmentRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Layer, resp, nil
}

// CreateSprite: A `Generator.createSprite` request.
//
// ctx: The request context.
// options: A `Generator.createSprite` request.
//
// returns: A new 2D or 3D sprite node value
func (c *Generator) CreateSprite(ctx context.Context, options clean.GeneratorSpriteCreateOptions) (*osbtk.SceneNodeValue, *http.Response, error) {
	body := osbtk.NewGeneratorSpriteCreateRequest(options.Dimension, options.TexturePath)
	if options.Additive != nil {
		body.SetAdditive(*options.Additive)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.Origin3d != nil {
		body.SetOrigin3d(*options.Origin3d)
	}
	return c.api.CreateSprite(ctx).GeneratorSpriteCreateRequest(*body).Execute()
}

// CreateTriangle: A `Triangle3d.create` request.
//
// ctx: The request context.
// options: A `Triangle3d.create` request.
//
// returns: A new 3D triangle node
func (c *Generator) CreateTriangle(ctx context.Context, options clean.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.CreateTriangle(ctx).Triangle3dCreateRequest(*body).Execute()
}

// CreateWorld: A `Generator.createScene` request: the scene dimension.
//
// ctx: The request context.
// options: A `Generator.createScene` request: the scene dimension.
//
// returns: An empty world value
func (c *Generator) CreateWorld(ctx context.Context, options clean.SceneCreateOptions) (*osbtk.SceneInput, *http.Response, error) {
	body := osbtk.NewSceneCreateRequest(options.Kind)
	return c.api.CreateWorld(ctx).SceneCreateRequest(*body).Execute()
}

// Generate: Calls the Generator.generate bridge operation.
//
// ctx: The request context.
//
// returns: The built storyboard model
func (c *Generator) Generate(ctx context.Context) (*osbtk.Storyboard, *http.Response, error) {
	return c.api.Generate(ctx).Execute()
}

// GenerateScene: A `Generator.generateScene` request: the scene to bake.
//
// ctx: The request context.
// options: A `Generator.generateScene` request: the scene to bake.
//
// returns: The baked storyboard model
func (c *Generator) GenerateScene(ctx context.Context, options clean.SceneGenerateOptions) (*osbtk.Storyboard, *http.Response, error) {
	body := osbtk.NewSceneGenerateRequest(options.Scene)
	return c.api.GenerateScene(ctx).SceneGenerateRequest(*body).Execute()
}

// GetBeatmap: A request naming a beatmap difficulty.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: The named beatmap, or null
func (c *Generator) GetBeatmap(ctx context.Context, options clean.BeatmapNameOptions) (*osbtk.Beatmap, *http.Response, error) {
	body := osbtk.NewBeatmapNameRequest(options.Name)
	return c.api.GetBeatmap(ctx).BeatmapNameRequest(*body).Execute()
}

// GetLayer: Resolve (or create) a layer by name.
//
// ctx: The request context.
// options: Resolve (or create) a layer by name.
//
// returns: The layer handle
func (c *Generator) GetLayer(ctx context.Context, options clean.LayerHandleOptions) (int32, *http.Response, error) {
	body := osbtk.NewLayerHandleRequest(options.Name)
	value, resp, err := c.api.GetLayer(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Layer, resp, nil
}

// HitObjects: Calls the Generator.hitObjects bridge operation.
//
// ctx: The request context.
//
// returns: The active beatmap's hit objects
func (c *Generator) HitObjects(ctx context.Context) (*osbtk.HitObjectsResult, *http.Response, error) {
	return c.api.HitObjects(ctx).Execute()
}

// ImportOsb: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The sprite count after import
func (c *Generator) ImportOsb(ctx context.Context, options clean.TextOptions) (int32, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	value, resp, err := c.api.ImportOsb(ctx).TextRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.SpriteCount, resp, nil
}

// LayerHandle: Resolve (or create) a layer by name.
//
// ctx: The request context.
// options: Resolve (or create) a layer by name.
//
// returns: The layer handle
func (c *Generator) LayerHandle(ctx context.Context, options clean.LayerHandleOptions) (int32, *http.Response, error) {
	body := osbtk.NewLayerHandleRequest(options.Name)
	value, resp, err := c.api.LayerHandle(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Layer, resp, nil
}

// LoadBeatmap: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: A summary of the loaded beatmap
func (c *Generator) LoadBeatmap(ctx context.Context, options clean.TextOptions) (*osbtk.LoadBeatmapResult, *http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	return c.api.LoadBeatmap(ctx).TextRequest(*body).Execute()
}

// LoadBeatmapFile: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: A summary of the loaded beatmap
func (c *Generator) LoadBeatmapFile(ctx context.Context, options clean.PathOptions) (*osbtk.LoadBeatmapResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.LoadBeatmapFile(ctx).PathRequest(*body).Execute()
}

// LoadMapset: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The beatmaps loaded from the mapset directory
func (c *Generator) LoadMapset(ctx context.Context, options clean.PathOptions) (*osbtk.BeatmapsResult, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.LoadMapset(ctx).PathRequest(*body).Execute()
}

// Random: A deterministic random request.
//
// ctx: The request context.
// options: A deterministic random request.
//
// returns: A deterministic random value
func (c *Generator) Random(ctx context.Context, options clean.RandomOptions) (float64, *http.Response, error) {
	body := osbtk.NewRandomRequest(options.Max, options.Min)
	value, resp, err := c.api.Random(ctx).RandomRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RollbackTransaction: Calls the Generator.rollbackTransaction bridge operation.
//
// ctx: The request context.
//
// returns: Whether a transaction was rolled back
func (c *Generator) RollbackTransaction(ctx context.Context) (bool, *http.Response, error) {
	value, resp, err := c.api.RollbackTransaction(ctx).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SelectBeatmap: A request naming a beatmap difficulty.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: Whether a beatmap with the name exists and is now active
func (c *Generator) SelectBeatmap(ctx context.Context, options clean.BeatmapNameOptions) (bool, *http.Response, error) {
	body := osbtk.NewBeatmapNameRequest(options.Name)
	value, resp, err := c.api.SelectBeatmap(ctx).BeatmapNameRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// SpriteCount: Calls the Generator.spriteCount bridge operation.
//
// ctx: The request context.
//
// returns: The storyboard sprite count
func (c *Generator) SpriteCount(ctx context.Context) (int32, *http.Response, error) {
	value, resp, err := c.api.SpriteCount(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.SpriteCount, resp, nil
}

// Storyboard: Calls the Generator.storyboard bridge operation.
//
// ctx: The request context.
//
// returns: The built storyboard model
func (c *Generator) Storyboard(ctx context.Context) (*osbtk.Storyboard, *http.Response, error) {
	return c.api.Storyboard(ctx).Execute()
}

// TimingPointAt: A time query.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active red timing point
func (c *Generator) TimingPointAt(ctx context.Context, options clean.TimeOptions) (*osbtk.ControlPoint, *http.Response, error) {
	body := osbtk.NewTimeRequest(options.Time)
	return c.api.TimingPointAt(ctx).TimeRequest(*body).Execute()
}

// TimingPoints: Calls the Generator.timingPoints bridge operation.
//
// ctx: The request context.
//
// returns: The active beatmap's red timing points
func (c *Generator) TimingPoints(ctx context.Context) (*osbtk.TimingPointsResult, *http.Response, error) {
	return c.api.TimingPoints(ctx).Execute()
}

// TimingTicks: A runtime `Generator.timingTicks` request against the active beatmap.
//
// ctx: The request context.
// options: A runtime `Generator.timingTicks` request against the active beatmap.
//
// returns: The timing ticks in the requested range
func (c *Generator) TimingTicks(ctx context.Context, options clean.TimingTickSpanOptions) (*osbtk.TimingTicksResult, *http.Response, error) {
	body := osbtk.NewTimingTickSpanRequest(options.EndTime, options.SnapDivisor, options.StartTime)
	return c.api.TimingTicks(ctx).TimingTickSpanRequest(*body).Execute()
}
