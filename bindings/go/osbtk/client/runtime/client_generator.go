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

// AddDependency: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Acknowledged
func (c *Generator) AddDependency(ctx context.Context, options clean.PathOptions) (*http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	_, resp, err := c.api.AddDependency(ctx).PathRequest(*body).Execute()
	return resp, err
}

// AudioDuration: Calls the Generator.audioDuration bridge operation.
//
// ctx: The request context.
//
// returns: The loaded audio duration in milliseconds
func (c *Generator) AudioDuration(ctx context.Context) (float64, *http.Response, error) {
	value, resp, err := c.api.AudioDuration(ctx).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.AudioDuration, resp, nil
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

// ConfigureContext: Configure generator context paths and metadata.
//
// ctx: The request context.
// options: Configure generator context paths and metadata.
//
// returns: The updated generator context metadata
func (c *Generator) ConfigureContext(ctx context.Context, options clean.GeneratorContextOptions) (*osbtk.GeneratorContextInfo, *http.Response, error) {
	body := osbtk.NewGeneratorContextRequest()
	if options.BaseName != nil {
		body.SetBaseName(*options.BaseName)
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
	return c.api.ConfigureContext(ctx).GeneratorContextRequest(*body).Execute()
}

// ContextInfo: Calls the Generator.contextInfo bridge operation.
//
// ctx: The request context.
//
// returns: The generator context metadata
func (c *Generator) ContextInfo(ctx context.Context) (*osbtk.GeneratorContextInfo, *http.Response, error) {
	return c.api.ContextInfo(ctx).Execute()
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

// GetBitmap: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image dimensions at an arbitrary path
func (c *Generator) GetBitmap(ctx context.Context, options clean.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetBitmap(ctx).PathRequest(*body).Execute()
}

// GetFft: An FFT request against the runtime's loaded audio.
//
// ctx: The request context.
// options: An FFT request against the runtime's loaded audio.
//
// returns: The FFT magnitudes
func (c *Generator) GetFft(ctx context.Context, options clean.GetFftOptions) (*osbtk.FftResult, *http.Response, error) {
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

// GetFftFrequency: Query the FFT frequency for an audio path or custom override.
//
// ctx: The request context.
// options: Query the FFT frequency for an audio path or custom override.
//
// returns: The FFT frequency in hertz
func (c *Generator) GetFftFrequency(ctx context.Context, options clean.FftFrequencyOptions) (float64, *http.Response, error) {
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

// GetMapsetBitmap: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset image dimensions
func (c *Generator) GetMapsetBitmap(ctx context.Context, options clean.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetMapsetBitmap(ctx).PathRequest(*body).Execute()
}

// GetProjectBitmap: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The project image dimensions
func (c *Generator) GetProjectBitmap(ctx context.Context, options clean.PathOptions) (*osbtk.BitmapInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.GetProjectBitmap(ctx).PathRequest(*body).Execute()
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

// IsWatched: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: Whether the path is a registered dependency
func (c *Generator) IsWatched(ctx context.Context, options clean.PathOptions) (bool, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.IsWatched(ctx).PathRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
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

// LoadAudio: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The loaded audio duration in milliseconds
func (c *Generator) LoadAudio(ctx context.Context, options clean.PathOptions) (float64, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.LoadAudio(ctx).PathRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.AudioDuration, resp, nil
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

// Log: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Acknowledged
func (c *Generator) Log(ctx context.Context, options clean.TextOptions) (*http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	_, resp, err := c.api.Log(ctx).TextRequest(*body).Execute()
	return resp, err
}

// LogText: Calls the Generator.logText bridge operation.
//
// ctx: The request context.
//
// returns: The generator log text
func (c *Generator) LogText(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api.LogText(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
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

// RandomInt: An integer random request (`min..max` with an exclusive upper bound).
//
// ctx: The request context.
// options: An integer random request (`min..max` with an exclusive upper bound).
//
// returns: A deterministic random integer in min..max
func (c *Generator) RandomInt(ctx context.Context, options clean.RandomIntOptions) (*osbtk.IntResult, *http.Response, error) {
	body := osbtk.NewRandomIntRequest(options.Max, options.Min)
	return c.api.RandomInt(ctx).RandomIntRequest(*body).Execute()
}

// RandomSeed: Calls the Generator.randomSeed bridge operation.
//
// ctx: The request context.
//
// returns: The current RNG seed
func (c *Generator) RandomSeed(ctx context.Context) (*osbtk.SeedResult, *http.Response, error) {
	return c.api.RandomSeed(ctx).Execute()
}

// ReadMapsetFile: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset file's text contents
func (c *Generator) ReadMapsetFile(ctx context.Context, options clean.PathOptions) (string, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.ReadMapsetFile(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Value, resp, nil
}

// ReadProjectFile: A request carrying a single file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The project file's text contents
func (c *Generator) ReadProjectFile(ctx context.Context, options clean.PathOptions) (string, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	value, resp, err := c.api.ReadProjectFile(ctx).PathRequest(*body).Execute()
	if err != nil {
		return "", resp, err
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

// Seed: Set the deterministic RNG seed.
//
// ctx: The request context.
// options: Set the deterministic RNG seed.
//
// returns: The applied RNG seed
func (c *Generator) Seed(ctx context.Context, options clean.RandomSeedOptions) (*osbtk.SeedResult, *http.Response, error) {
	body := osbtk.NewRandomSeedRequest(options.Seed)
	return c.api.Seed(ctx).RandomSeedRequest(*body).Execute()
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

// SetLog: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: Acknowledged
func (c *Generator) SetLog(ctx context.Context, options clean.TextOptions) (*http.Response, error) {
	body := osbtk.NewTextRequest(options.Text)
	_, resp, err := c.api.SetLog(ctx).TextRequest(*body).Execute()
	return resp, err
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
