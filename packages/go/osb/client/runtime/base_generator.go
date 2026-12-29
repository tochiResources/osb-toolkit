package runtime

import (
	"context"
	"fmt"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// generatorBase is the abstract generated base client for Generator.
type generatorBase struct {
	api         *osb.GeneratorService
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newGeneratorBase(api *osb.GeneratorService, session *osb.ClientSession, owns bool) *generatorBase {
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
func (c *generatorBase) ActiveContext(ctx context.Context, options osbClient.GeneratorTimelineInfoOptions) (*osb.TimelineContextInfo, *http.Response, error) {
	body := osb.NewGeneratorTimelineInfoRequest()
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
func (c *generatorBase) ActiveTimeline(ctx context.Context, options osbClient.GeneratorTimelineInfoOptions) (*osb.ActiveItemResult, *http.Response, error) {
	body := osb.NewGeneratorTimelineInfoRequest()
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
	body := osb.NewPathRequest(options.Path)
	_, resp, err := c.api.AddDependency(ctx).PathRequest(*body).Execute()
	return resp, err
}

// ApplyGenerate: Apply the generate post-process to the layer objects themselves instead of to a generated storyboard: keyframed objects (texts, groups, lines, triangles, meshes, 3D objects) get per-kind sampling, in/out clipping, kind filters, baked easing intensities, offsets and unrolled loops on their stored keyframes; plain sprites, animations and samples get them on their storyboard commands. Objects the include/exclude filters drop are removed from their layer. Read the result with `commands`, the object values or `Generator.generate`.
//
// ctx: The request context.
// options: `Generator.generate`: options for the built storyboard.
//
// returns: The post-process was applied
func (c *generatorBase) ApplyGenerate(ctx context.Context, options osbClient.GeneratorGenerateOptions) (*http.Response, error) {
	body := osb.NewGeneratorGenerateRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	_, resp, err := c.api.ApplyGenerate(ctx).GeneratorGenerateRequest(*body).Execute()
	return resp, err
}

// AssignDifficulty: Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.
//
// ctx: The request context.
// options: A generator runtime difficulty assignment request.
//
// returns: The updated timeline context information
func (c *generatorBase) AssignDifficulty(ctx context.Context, options osbClient.GeneratorAssignDifficultyOptions) (*osb.TimelineContextInfo, *http.Response, error) {
	body := osb.NewGeneratorAssignDifficultyRequest(options.Beatmap)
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
func (c *generatorBase) AssignMapset(ctx context.Context, options osbClient.GeneratorAssignMapsetOptions) (*osb.TimelineContextInfo, *http.Response, error) {
	body := osb.NewGeneratorAssignMapsetRequest(options.Mapset)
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
	body := osb.NewTimeRequest(options.Time)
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
func (c *generatorBase) Beatmap(ctx context.Context) (*osb.Beatmap, *http.Response, error) {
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
func (c *generatorBase) Beatmaps(ctx context.Context) (*osb.BeatmapsResult, *http.Response, error) {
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
	body := osb.NewTimeRequest(options.Time)
	value, resp, err := c.api.BpmAt(ctx).TimeRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ClearCache: Clear the shared generator memory and disk cache, including cached `Generator.applyGenerate` results and cached textures.
//
// ctx: The request context.
//
// returns: The cache was cleared
func (c *generatorBase) ClearCache(ctx context.Context) (*http.Response, error) {
	_, resp, err := c.api.ClearCache(ctx).Execute()
	return resp, err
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
func (c *generatorBase) ConfigureContext(ctx context.Context, options osbClient.GeneratorContextOptions) (*osb.GeneratorContextInfo, *http.Response, error) {
	body := osb.NewGeneratorContextRequest()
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

// ConfigureSampling: Layer a command sampling over the generator's: the sampling baked objects (texts, groups, lines, triangles, meshes and 3D objects) use for their keyframes. Returns the configured sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of every generated command kind.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSampling(ctx context.Context, options osbClient.SamplingOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Fade != nil {
		body.SetFade(*options.Fade)
	}
	if options.Move != nil {
		body.SetMove(*options.Move)
	}
	if options.MoveX != nil {
		body.SetMoveX(*options.MoveX)
	}
	if options.MoveY != nil {
		body.SetMoveY(*options.MoveY)
	}
	if options.Rotate != nil {
		body.SetRotate(*options.Rotate)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.ScaleVec != nil {
		body.SetScaleVec(*options.ScaleVec)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	return c.api.ConfigureSampling(ctx).SamplingRequest(*body).Execute()
}

// ConfigureSamplingColor: Set the generator's sampling of generated `color` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `color` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingColor(ctx context.Context, options osbClient.SamplingColorOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingColorRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingColor(ctx).SamplingColorRequest(*body).Execute()
}

// ConfigureSamplingFade: Set the generator's sampling of generated `fade` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `fade` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingFade(ctx context.Context, options osbClient.SamplingFadeOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingFadeRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingFade(ctx).SamplingFadeRequest(*body).Execute()
}

// ConfigureSamplingMove: Set the generator's sampling of generated `move` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `move` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingMove(ctx context.Context, options osbClient.SamplingMoveOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingMoveRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingMove(ctx).SamplingMoveRequest(*body).Execute()
}

// ConfigureSamplingMoveX: Set the generator's sampling of generated `moveX` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `moveX` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingMoveX(ctx context.Context, options osbClient.SamplingMoveXOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingMoveXRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingMoveX(ctx).SamplingMoveXRequest(*body).Execute()
}

// ConfigureSamplingMoveY: Set the generator's sampling of generated `moveY` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `moveY` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingMoveY(ctx context.Context, options osbClient.SamplingMoveYOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingMoveYRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingMoveY(ctx).SamplingMoveYRequest(*body).Execute()
}

// ConfigureSamplingRotate: Set the generator's sampling of generated `rotate` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `rotate` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingRotate(ctx context.Context, options osbClient.SamplingRotateOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingRotateRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingRotate(ctx).SamplingRotateRequest(*body).Execute()
}

// ConfigureSamplingScale: Set the generator's sampling of generated `scale` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `scale` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingScale(ctx context.Context, options osbClient.SamplingScaleOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingScaleRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingScale(ctx).SamplingScaleRequest(*body).Execute()
}

// ConfigureSamplingScaleVec: Set the generator's sampling of generated `scaleVec` commands. Returns the configured command sampling.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `scaleVec` commands.
//
// returns: The configured command sampling
func (c *generatorBase) ConfigureSamplingScaleVec(ctx context.Context, options osbClient.SamplingScaleVecOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingScaleVecRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.ConfigureSamplingScaleVec(ctx).SamplingScaleVecRequest(*body).Execute()
}

// ContextInfo: Return the generator context metadata, log and tracked dependencies.
//
// ctx: The request context.
//
// returns: The generator context metadata
func (c *generatorBase) ContextInfo(ctx context.Context) (*osb.GeneratorContextInfo, *http.Response, error) {
	return c.api.ContextInfo(ctx).Execute()
}

// ControlPointAt: Return the control point active in the loaded beatmap at a time.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active control point, or null
func (c *generatorBase) ControlPointAt(ctx context.Context, options osbClient.TimeOptions) (*osb.ControlPoint, *http.Response, error) {
	body := osb.NewTimeRequest(options.Time)
	return c.api.ControlPointAt(ctx).TimeRequest(*body).Execute()
}

// ControlPoints: Return all control points from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's control points
func (c *generatorBase) ControlPoints(ctx context.Context) (*osb.ControlPointsResult, *http.Response, error) {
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

// CreateBeatmap: Create a beatmap value from typed fields and return the runtime Beatmap client.
//
// ctx: The request context.
// options: A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
//
// returns: Create a beatmap value from typed fields and return the runtime Beatmap client.
func (c *generatorBase) CreateBeatmap(ctx context.Context, options osbClient.BeatmapCreateOptions) (*Beatmap, *http.Response, error) {
	body := osb.NewBeatmapCreateRequest()
	if options.ApproachRate != nil {
		body.SetApproachRate(*options.ApproachRate)
	}
	if options.Artist != nil {
		body.SetArtist(*options.Artist)
	}
	if options.ArtistUnicode != nil {
		body.SetArtistUnicode(*options.ArtistUnicode)
	}
	if options.AudioFilename != nil {
		body.SetAudioFilename(*options.AudioFilename)
	}
	if options.AudioLeadIn != nil {
		body.SetAudioLeadIn(*options.AudioLeadIn)
	}
	if options.BackgroundPath != nil {
		body.SetBackgroundPath(*options.BackgroundPath)
	}
	if options.BeatmapSetId != nil {
		body.SetBeatmapSetId(*options.BeatmapSetId)
	}
	if options.Bookmarks != nil {
		body.SetBookmarks(options.Bookmarks)
	}
	if options.Breaks != nil {
		body.SetBreaks(options.Breaks)
	}
	if options.CircleSize != nil {
		body.SetCircleSize(*options.CircleSize)
	}
	if options.ComboColors != nil {
		body.SetComboColors(options.ComboColors)
	}
	if options.Creator != nil {
		body.SetCreator(*options.Creator)
	}
	if options.FormatVersion != nil {
		body.SetFormatVersion(*options.FormatVersion)
	}
	if options.HitObjects != nil {
		body.SetHitObjects(options.HitObjects)
	}
	if options.HpDrainRate != nil {
		body.SetHpDrainRate(*options.HpDrainRate)
	}
	if options.Id != nil {
		body.SetId(*options.Id)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.OverallDifficulty != nil {
		body.SetOverallDifficulty(*options.OverallDifficulty)
	}
	if options.PreviewTime != nil {
		body.SetPreviewTime(*options.PreviewTime)
	}
	if options.SliderMultiplier != nil {
		body.SetSliderMultiplier(*options.SliderMultiplier)
	}
	if options.SliderTickRate != nil {
		body.SetSliderTickRate(*options.SliderTickRate)
	}
	if options.Source != nil {
		body.SetSource(*options.Source)
	}
	if options.StackLeniency != nil {
		body.SetStackLeniency(*options.StackLeniency)
	}
	if options.Tags != nil {
		body.SetTags(*options.Tags)
	}
	if options.TimingPoints != nil {
		body.SetTimingPoints(options.TimingPoints)
	}
	if options.Title != nil {
		body.SetTitle(*options.Title)
	}
	if options.TitleUnicode != nil {
		body.SetTitleUnicode(*options.TitleUnicode)
	}
	if options.Version != nil {
		body.SetVersion(*options.Version)
	}
	value, resp, err := c.api.CreateBeatmap(ctx).BeatmapCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Beatmap", value).(*Beatmap), resp, nil
}

// CreateCamera2d: Create an empty 2D camera value for use in a world.
//
// ctx: The request context.
// options: Create a 2D camera value for a generator runtime.
//
// returns: A new 2D camera value
func (c *generatorBase) CreateCamera2d(ctx context.Context, options osbClient.GeneratorCamera2dCreateOptions) (*Camera2d, *http.Response, error) {
	body := osb.NewGeneratorCamera2dCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateCamera2d(ctx).GeneratorCamera2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera2d", value).(*Camera2d), resp, nil
}

// CreateCamera3d: Create an empty 3D camera value for use in a world.
//
// ctx: The request context.
// options: Create a 3D camera value for a generator runtime.
//
// returns: A new 3D camera value
func (c *generatorBase) CreateCamera3d(ctx context.Context, options osbClient.GeneratorCamera3dCreateOptions) (*Camera3d, *http.Response, error) {
	body := osb.NewGeneratorCamera3dCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Occlusion != nil {
		body.SetOcclusion(*options.Occlusion)
	}
	value, resp, err := c.api.CreateCamera3d(ctx).GeneratorCamera3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
}

// CreateCommandLoop: Create a loop that wraps generated commands (every top-level command, or the listed kinds) in a loop group, like `startLoopGroup`.
//
// ctx: The request context.
// options: `Generator.createCommandLoop`: build a command loop.
//
// returns: The command loop
func (c *generatorBase) CreateCommandLoop(ctx context.Context, options osbClient.CommandLoopCreateOptions) (*osb.CommandLoop, *http.Response, error) {
	body := osb.NewCommandLoopCreateRequest(options.Count)
	if options.Kinds != nil {
		body.SetKinds(options.Kinds)
	}
	if options.StartTime != nil {
		body.SetStartTime(*options.StartTime)
	}
	return c.api.CreateCommandLoop(ctx).CommandLoopCreateRequest(*body).Execute()
}

// CreateCommandOffset: Create a time offset for generated commands (every command, or the listed kinds).
//
// ctx: The request context.
// options: `Generator.createCommandOffset`: build a command time offset.
//
// returns: The command offset
func (c *generatorBase) CreateCommandOffset(ctx context.Context, options osbClient.CommandOffsetCreateOptions) (*osb.CommandOffset, *http.Response, error) {
	body := osb.NewCommandOffsetCreateRequest(options.Offset)
	if options.Kinds != nil {
		body.SetKinds(options.Kinds)
	}
	return c.api.CreateCommandOffset(ctx).CommandOffsetCreateRequest(*body).Execute()
}

// CreateControlPoint: Create a control-point value from typed fields and return the runtime ControlPoint client.
//
// ctx: The request context.
// options: A `ControlPoint` create request.
//
// returns: Create a control-point value from typed fields and return the runtime ControlPoint client.
func (c *generatorBase) CreateControlPoint(ctx context.Context, options osbClient.ControlPointCreateOptions) (*ControlPoint, *http.Response, error) {
	body := osb.NewControlPointCreateRequest()
	if options.BeatDuration != nil {
		body.SetBeatDuration(*options.BeatDuration)
	}
	if options.BeatPerMeasure != nil {
		body.SetBeatPerMeasure(*options.BeatPerMeasure)
	}
	if options.CustomSampleSet != nil {
		body.SetCustomSampleSet(*options.CustomSampleSet)
	}
	if options.EffectFlags != nil {
		body.SetEffectFlags(*options.EffectFlags)
	}
	if options.IsKiai != nil {
		body.SetIsKiai(*options.IsKiai)
	}
	if options.OmitFirstBarLine != nil {
		body.SetOmitFirstBarLine(*options.OmitFirstBarLine)
	}
	if options.SampleSet != nil {
		body.SetSampleSet(*options.SampleSet)
	}
	if options.SpeedMultiplier != nil {
		body.SetSpeedMultiplier(*options.SpeedMultiplier)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.TimingChange != nil {
		body.SetTimingChange(*options.TimingChange)
	}
	if options.Volume != nil {
		body.SetVolume(*options.Volume)
	}
	value, resp, err := c.api.CreateControlPoint(ctx).ControlPointCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "ControlPoint", value).(*ControlPoint), resp, nil
}

// CreateEasingIntensity: Create an easing intensity for generated commands (every command, or the listed kinds).
//
// ctx: The request context.
// options: `Generator.createEasingIntensity`: build an easing intensity.
//
// returns: The easing intensity
func (c *generatorBase) CreateEasingIntensity(ctx context.Context, options osbClient.EasingIntensityCreateOptions) (*osb.EasingIntensity, *http.Response, error) {
	body := osb.NewEasingIntensityCreateRequest(options.Intensity)
	if options.Kinds != nil {
		body.SetKinds(options.Kinds)
	}
	return c.api.CreateEasingIntensity(ctx).EasingIntensityCreateRequest(*body).Execute()
}

// CreateGenerateFilter: Create an include or exclude filter for `Generator.generate`: layers, sprites and objects by name, id or texture path, and command kinds.
//
// ctx: The request context.
// options: `Generator.createGenerateFilter`: build an include or exclude filter.
//
// returns: The generate filter
func (c *generatorBase) CreateGenerateFilter(ctx context.Context, options osbClient.GenerateFilterCreateOptions) (*osb.GenerateFilter, *http.Response, error) {
	body := osb.NewGenerateFilterCreateRequest()
	if options.Ids != nil {
		body.SetIds(options.Ids)
	}
	if options.Kinds != nil {
		body.SetKinds(options.Kinds)
	}
	if options.Layers != nil {
		body.SetLayers(options.Layers)
	}
	if options.Names != nil {
		body.SetNames(options.Names)
	}
	if options.TexturePaths != nil {
		body.SetTexturePaths(options.TexturePaths)
	}
	return c.api.CreateGenerateFilter(ctx).GenerateFilterCreateRequest(*body).Execute()
}

// CreateGenerateOptions: Create options for `Generator.generate`: time step, sampling, offsets, loops, include/exclude filters and easing intensities.
//
// ctx: The request context.
// options: `Generator.createGenerateOptions`: build generate options.
//
// returns: The generate options
func (c *generatorBase) CreateGenerateOptions(ctx context.Context, options osbClient.GenerateOptionsCreateOptions) (*osb.GenerateOptions, *http.Response, error) {
	body := osb.NewGenerateOptionsCreateRequest()
	if options.AdobeDiskCache != nil {
		body.SetAdobeDiskCache(*options.AdobeDiskCache)
	}
	if options.AdobeDiskCacheDirectories != nil {
		body.SetAdobeDiskCacheDirectories(options.AdobeDiskCacheDirectories)
	}
	if options.AdobeDiskCacheDirectory != nil {
		body.SetAdobeDiskCacheDirectory(*options.AdobeDiskCacheDirectory)
	}
	if options.AnimationScale != nil {
		body.SetAnimationScale(*options.AnimationScale)
	}
	if options.Backend != nil {
		body.SetBackend(*options.Backend)
	}
	if options.Cache != nil {
		body.SetCache(*options.Cache)
	}
	if options.CacheDirectories != nil {
		body.SetCacheDirectories(options.CacheDirectories)
	}
	if options.CpuCores != nil {
		body.SetCpuCores(options.CpuCores)
	}
	if options.DiskCache != nil {
		body.SetDiskCache(*options.DiskCache)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EasingIntensities != nil {
		body.SetEasingIntensities(options.EasingIntensities)
	}
	if options.Exclude != nil {
		body.SetExclude(*options.Exclude)
	}
	if options.GpuAdapter != nil {
		body.SetGpuAdapter(*options.GpuAdapter)
	}
	if options.GpuIndex != nil {
		body.SetGpuIndex(*options.GpuIndex)
	}
	if options.HardwareAcceleration != nil {
		body.SetHardwareAcceleration(*options.HardwareAcceleration)
	}
	if options.Include != nil {
		body.SetInclude(*options.Include)
	}
	if options.Loops != nil {
		body.SetLoops(options.Loops)
	}
	if options.MaxCpuCores != nil {
		body.SetMaxCpuCores(*options.MaxCpuCores)
	}
	if options.MaxGpuFrames != nil {
		body.SetMaxGpuFrames(*options.MaxGpuFrames)
	}
	if options.MaxGpuVramMb != nil {
		body.SetMaxGpuVramMb(*options.MaxGpuVramMb)
	}
	if options.MaxMemoryMb != nil {
		body.SetMaxMemoryMb(*options.MaxMemoryMb)
	}
	if options.Multithreaded != nil {
		body.SetMultithreaded(*options.Multithreaded)
	}
	if options.Occlusion != nil {
		body.SetOcclusion(*options.Occlusion)
	}
	if options.Offsets != nil {
		body.SetOffsets(options.Offsets)
	}
	if options.Projection != nil {
		body.SetProjection(*options.Projection)
	}
	if options.ProjectionDepthFade != nil {
		body.SetProjectionDepthFade(*options.ProjectionDepthFade)
	}
	if options.ProjectionWarp != nil {
		body.SetProjectionWarp(*options.ProjectionWarp)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.SpriteScale != nil {
		body.SetSpriteScale(*options.SpriteScale)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	return c.api.CreateGenerateOptions(ctx).GenerateOptionsCreateRequest(*body).Execute()
}

// CreateGroup: Create an anonymous nested child group beneath a layer selected like getLayer.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: The created group handle
func (c *generatorBase) CreateGroup(ctx context.Context, options osbClient.LayerHandleOptions) (*Group, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	handle, resp, err := c.api.CreateGroup(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// CreateNode2d: Create an empty 2D group node with an optional layer and name.
//
// ctx: The request context.
// options: Create an empty 2D group node with an optional name and layer.
//
// returns: A new 2D group node value
func (c *generatorBase) CreateNode2d(ctx context.Context, options osbClient.Node2dCreateOptions) (*Node2d, *http.Response, error) {
	body := osb.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateNode2d(ctx).Node2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// CreateNode3d: Create an empty 3D group node with an optional layer and name.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: A new 3D group node value
func (c *generatorBase) CreateNode3d(ctx context.Context, options osbClient.Node3dCreateOptions) (*Node3d, *http.Response, error) {
	body := osb.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateNode3d(ctx).Node3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// CreateObject2d: Create an empty 2D object value.
//
// ctx: The request context.
// options: Create an empty 2D group node with an optional name and layer.
//
// returns: Create an empty 2D object value.
func (c *generatorBase) CreateObject2d(ctx context.Context, options osbClient.Node2dCreateOptions) (*Object2d, *http.Response, error) {
	body := osb.NewNode2dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateObject2d(ctx).Node2dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// CreateObject3d: Create an empty 3D object value.
//
// ctx: The request context.
// options: A `Node3d.create` request: an empty group node.
//
// returns: Create an empty 3D object value.
func (c *generatorBase) CreateObject3d(ctx context.Context, options osbClient.Node3dCreateOptions) (*Object3d, *http.Response, error) {
	body := osb.NewNode3dCreateRequest()
	if options.Layer != nil {
		body.SetLayer(*options.Layer)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateObject3d(ctx).Node3dCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// CreateSampling: Create a command sampling for every generated command kind (defaults, per-kind models and start/end thresholds) to pass to `Generator.generate` or `Generator.configureSampling`.
//
// ctx: The request context.
// options: Create or configure the sampling of every generated command kind.
//
// returns: The command sampling
func (c *generatorBase) CreateSampling(ctx context.Context, options osbClient.SamplingOptions) (*osb.CommandSampling, *http.Response, error) {
	body := osb.NewSamplingRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Fade != nil {
		body.SetFade(*options.Fade)
	}
	if options.Move != nil {
		body.SetMove(*options.Move)
	}
	if options.MoveX != nil {
		body.SetMoveX(*options.MoveX)
	}
	if options.MoveY != nil {
		body.SetMoveY(*options.MoveY)
	}
	if options.Rotate != nil {
		body.SetRotate(*options.Rotate)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Scale != nil {
		body.SetScale(*options.Scale)
	}
	if options.ScaleVec != nil {
		body.SetScaleVec(*options.ScaleVec)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	return c.api.CreateSampling(ctx).SamplingRequest(*body).Execute()
}

// CreateSamplingColor: Create the sampling of generated `color` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `color` commands.
//
// returns: The `color` sampling
func (c *generatorBase) CreateSamplingColor(ctx context.Context, options osbClient.SamplingColorOptions) (*osb.ColorSampling, *http.Response, error) {
	body := osb.NewSamplingColorRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingColor(ctx).SamplingColorRequest(*body).Execute()
}

// CreateSamplingFade: Create the sampling of generated `fade` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `fade` commands.
//
// returns: The `fade` sampling
func (c *generatorBase) CreateSamplingFade(ctx context.Context, options osbClient.SamplingFadeOptions) (*osb.FadeSampling, *http.Response, error) {
	body := osb.NewSamplingFadeRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingFade(ctx).SamplingFadeRequest(*body).Execute()
}

// CreateSamplingMove: Create the sampling of generated `move` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `move` commands.
//
// returns: The `move` sampling
func (c *generatorBase) CreateSamplingMove(ctx context.Context, options osbClient.SamplingMoveOptions) (*osb.MoveSampling, *http.Response, error) {
	body := osb.NewSamplingMoveRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingMove(ctx).SamplingMoveRequest(*body).Execute()
}

// CreateSamplingMoveX: Create the sampling of generated `moveX` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `moveX` commands.
//
// returns: The `moveX` sampling
func (c *generatorBase) CreateSamplingMoveX(ctx context.Context, options osbClient.SamplingMoveXOptions) (*osb.MoveXSampling, *http.Response, error) {
	body := osb.NewSamplingMoveXRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingMoveX(ctx).SamplingMoveXRequest(*body).Execute()
}

// CreateSamplingMoveY: Create the sampling of generated `moveY` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `moveY` commands.
//
// returns: The `moveY` sampling
func (c *generatorBase) CreateSamplingMoveY(ctx context.Context, options osbClient.SamplingMoveYOptions) (*osb.MoveYSampling, *http.Response, error) {
	body := osb.NewSamplingMoveYRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingMoveY(ctx).SamplingMoveYRequest(*body).Execute()
}

// CreateSamplingRotate: Create the sampling of generated `rotate` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `rotate` commands.
//
// returns: The `rotate` sampling
func (c *generatorBase) CreateSamplingRotate(ctx context.Context, options osbClient.SamplingRotateOptions) (*osb.RotateSampling, *http.Response, error) {
	body := osb.NewSamplingRotateRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingRotate(ctx).SamplingRotateRequest(*body).Execute()
}

// CreateSamplingScale: Create the sampling of generated `scale` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `scale` commands.
//
// returns: The `scale` sampling
func (c *generatorBase) CreateSamplingScale(ctx context.Context, options osbClient.SamplingScaleOptions) (*osb.ScaleSampling, *http.Response, error) {
	body := osb.NewSamplingScaleRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingScale(ctx).SamplingScaleRequest(*body).Execute()
}

// CreateSamplingScaleVec: Create the sampling of generated `scaleVec` commands: time step, reduction algorithm, tolerance, decimals and start/end thresholds.
//
// ctx: The request context.
// options: Create or configure the sampling of generated `scaleVec` commands.
//
// returns: The `scaleVec` sampling
func (c *generatorBase) CreateSamplingScaleVec(ctx context.Context, options osbClient.SamplingScaleVecOptions) (*osb.ScaleVecSampling, *http.Response, error) {
	body := osb.NewSamplingScaleVecRequest()
	if options.Algorithm != nil {
		body.SetAlgorithm(*options.Algorithm)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.EasingBake != nil {
		body.SetEasingBake(*options.EasingBake)
	}
	if options.EndThreshold != nil {
		body.SetEndThreshold(*options.EndThreshold)
	}
	if options.Sampling != nil {
		body.SetSampling(*options.Sampling)
	}
	if options.Smoothing != nil {
		body.SetSmoothing(*options.Smoothing)
	}
	if options.StartThreshold != nil {
		body.SetStartThreshold(*options.StartThreshold)
	}
	if options.Threshold != nil {
		body.SetThreshold(*options.Threshold)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	return c.api.CreateSamplingScaleVec(ctx).SamplingScaleVecRequest(*body).Execute()
}

// CreateScene2d: Create an empty 2D scene value for building a baked storyboard.
//
// ctx: The request context.
// options: A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
//
// returns: A new empty 2D scene value
func (c *generatorBase) CreateScene2d(ctx context.Context, options osbClient.SceneCreateOptions) (*Scene2d, *http.Response, error) {
	body := osb.NewSceneCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateScene2d(ctx).SceneCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Scene2d", value).(*Scene2d), resp, nil
}

// CreateScene3d: Create an empty 3D scene value for building a baked storyboard.
//
// ctx: The request context.
// options: A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
//
// returns: A new empty 3D scene value
func (c *generatorBase) CreateScene3d(ctx context.Context, options osbClient.SceneCreateOptions) (*Scene3d, *http.Response, error) {
	body := osb.NewSceneCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	value, resp, err := c.api.CreateScene3d(ctx).SceneCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Scene3d", value).(*Scene3d), resp, nil
}

// CreateTimeline: Create a timeline context and append it to the runtime's world when one exists.
//
// ctx: The request context.
// options: Wire request for `Generator.createTimeline` with its payload fields.
//
// returns: The new timeline context
func (c *generatorBase) CreateTimeline(ctx context.Context, options osbClient.GeneratorTimelineCreateOptions) (*osb.TimelineContext, *http.Response, error) {
	body := osb.NewGeneratorTimelineCreateRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.CreateTimeline(ctx).GeneratorTimelineCreateRequest(*body).Execute()
}

// CreateWorld: Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and no initial scene. Use `createWorld2d` or `createWorld3d` for a world with an initial 2D or 3D scene.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: The created world value
func (c *generatorBase) CreateWorld(ctx context.Context, options osbClient.WorldCreateOptions) (*World, *http.Response, error) {
	body := osb.NewWorldCreateRequest()
	if options.Children != nil {
		body.SetChildren(options.Children)
	}
	if options.Color != nil {
		body.SetColor(options.Color)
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
	value, resp, err := c.api.CreateWorld(ctx).WorldCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// CreateWorld2d: Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: Create the runtime's single world (fails when a world already exists) with an initial empty 2D scene.
func (c *generatorBase) CreateWorld2d(ctx context.Context, options osbClient.WorldCreateOptions) (*World2d, *http.Response, error) {
	body := osb.NewWorldCreateRequest()
	if options.Children != nil {
		body.SetChildren(options.Children)
	}
	if options.Color != nil {
		body.SetColor(options.Color)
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
	value, resp, err := c.api.CreateWorld2d(ctx).WorldCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World2d", value).(*World2d), resp, nil
}

// CreateWorld3d: Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
//
// ctx: The request context.
// options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.
//
// returns: Create the runtime's single world (fails when a world already exists) with an initial empty 3D scene.
func (c *generatorBase) CreateWorld3d(ctx context.Context, options osbClient.WorldCreateOptions) (*World3d, *http.Response, error) {
	body := osb.NewWorldCreateRequest()
	if options.Children != nil {
		body.SetChildren(options.Children)
	}
	if options.Color != nil {
		body.SetColor(options.Color)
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
	value, resp, err := c.api.CreateWorld3d(ctx).WorldCreateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World3d", value).(*World3d), resp, nil
}

// Generate: Build and return the storyboard model authored through the generator runtime. Baked objects are sampled with the generator's sampling layered with `sampling`/`options.sampling`, written in layer -> sprite -> start-time order, clipped to their in/out points, and then filtered, re-eased, offset and looped by the options.
//
// ctx: The request context.
// options: `Generator.generate`: options for the built storyboard.
//
// returns: The built storyboard model
func (c *generatorBase) Generate(ctx context.Context, options osbClient.GeneratorGenerateOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewGeneratorGenerateRequest()
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api.Generate(ctx).GeneratorGenerateRequest(*body).Execute()
}

// GenerateScene: Bake a 2D or 3D scene into a storyboard model, with optional time step, command sampling and generate options.
//
// ctx: The request context.
// options: A `Generator.generateScene` request: the scene to bake.
//
// returns: The baked storyboard model
func (c *generatorBase) GenerateScene(ctx context.Context, options osbClient.SceneGenerateOptions) (*osb.Storyboard, *http.Response, error) {
	body := osb.NewSceneGenerateRequest(options.Scene)
	if options.Options != nil {
		body.SetOptions(*options.Options)
	}
	return c.api.GenerateScene(ctx).SceneGenerateRequest(*body).Execute()
}

// GetBeatmap: Return a loaded beatmap by difficulty name, or null when it is missing.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: The named beatmap, or null
func (c *generatorBase) GetBeatmap(ctx context.Context, options osbClient.BeatmapNameOptions) (*Beatmap, *http.Response, error) {
	body := osb.NewBeatmapNameRequest(options.Name)
	value, resp, err := c.api.GetBeatmap(ctx).BeatmapNameRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Beatmap", value).(*Beatmap), resp, nil
}

// GetBitmap: Read image dimensions and metadata from an arbitrary file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image dimensions at an arbitrary path
func (c *generatorBase) GetBitmap(ctx context.Context, options osbClient.PathOptions) (*osb.BitmapInfo, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api.GetBitmap(ctx).PathRequest(*body).Execute()
}

// GetCamera: Find a generator or world camera by index or name.
//
// ctx: The request context.
// lookup: The Camera name to look up (string) or Camera index (int or int32).
//
// returns: The matching camera value
func (c *generatorBase) GetCamera(ctx context.Context, lookup any) (any, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetCamera(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newSceneCameraClient(c.session, value), resp, nil
}

// GetCamera2d: Find a 2D generator or world camera by index or name.
//
// ctx: The request context.
// lookup: The Camera2d name to look up (string) or Camera2d index (int or int32).
//
// returns: The matching 2D camera value
func (c *generatorBase) GetCamera2d(ctx context.Context, lookup any) (*Camera2d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetCamera2d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera2d", value).(*Camera2d), resp, nil
}

// GetCamera3d: Find a 3D generator or world camera by index or name.
//
// ctx: The request context.
// lookup: The Camera3d name to look up (string) or Camera3d index (int or int32).
//
// returns: The matching 3D camera value
func (c *generatorBase) GetCamera3d(ctx context.Context, lookup any) (*Camera3d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetCamera3d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Camera3d", value).(*Camera3d), resp, nil
}

// GetControlPoint: Find a control point in the generator's active beatmap by index or name.
//
// ctx: The request context.
// lookup: The ControlPoint name to look up (string) or ControlPoint index (int or int32).
//
// returns: Find a control point in the generator's active beatmap by index or name.
func (c *generatorBase) GetControlPoint(ctx context.Context, lookup any) (*ControlPoint, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetControlPoint(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "ControlPoint", value).(*ControlPoint), resp, nil
}

// GetFft: Sample FFT magnitudes from the loaded audio with cutoff and advanced options.
//
// ctx: The request context.
// options: An FFT request against the runtime's loaded audio.
//
// returns: The FFT magnitudes
func (c *generatorBase) GetFft(ctx context.Context, options osbClient.GetFftOptions) (*osb.FftResult, *http.Response, error) {
	body := osb.NewGetFftRequest(options.Magnitudes, options.Time)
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
	body := osb.NewFftFrequencyRequest()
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

// GetGroup: Find a storyboard group by index or name.
//
// ctx: The request context.
// lookup: The Group name to look up (string) or Group index (int or int32).
//
// returns: The matching group handle
func (c *generatorBase) GetGroup(ctx context.Context, lookup any) (*Group, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	handle, resp, err := c.api.GetGroup(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newGroupFromSession(c.session, handle.Layer, false), resp, nil
}

// GetLayer: Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: The resolved layer handle
func (c *generatorBase) GetLayer(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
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

// GetLayer2d: Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
func (c *generatorBase) GetLayer2d(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer2d, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	value, resp, err := c.api.GetLayer2d(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Layer2d", value).(*Layer2d), resp, nil
}

// GetLayer3d: Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
func (c *generatorBase) GetLayer3d(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer3d, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	value, resp, err := c.api.GetLayer3d(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Layer3d", value).(*Layer3d), resp, nil
}

// GetMapsetBitmap: Read image dimensions from a path relative to the mapset root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset image dimensions
func (c *generatorBase) GetMapsetBitmap(ctx context.Context, options osbClient.PathOptions) (*osb.BitmapInfo, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api.GetMapsetBitmap(ctx).PathRequest(*body).Execute()
}

// GetNode: Find a generator or scene node by index or name.
//
// ctx: The request context.
// lookup: The Node name to look up (string) or Node index (int or int32).
//
// returns: The matching node value
func (c *generatorBase) GetNode(ctx context.Context, lookup any) (*Node3d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetNode(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// GetNode2d: Find a generator or 2D scene node by index or name.
//
// ctx: The request context.
// lookup: The Node2d name to look up (string) or Node2d index (int or int32).
//
// returns: The matching 2D node value
func (c *generatorBase) GetNode2d(ctx context.Context, lookup any) (*Node2d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetNode2d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node2d", value).(*Node2d), resp, nil
}

// GetNode3d: Find a generator or 3D scene node by index or name.
//
// ctx: The request context.
// lookup: The Node3d name to look up (string) or Node3d index (int or int32).
//
// returns: The matching 3D node value
func (c *generatorBase) GetNode3d(ctx context.Context, lookup any) (*Node3d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetNode3d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Node3d", value).(*Node3d), resp, nil
}

// GetObject2d: Find a object object in the generator's 2d scene by index or name.
//
// ctx: The request context.
// lookup: The Object2d name to look up (string) or Object2d index (int or int32).
//
// returns: Find a object object in the generator's 2d scene by index or name.
func (c *generatorBase) GetObject2d(ctx context.Context, lookup any) (*Object2d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetObject2d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object2d", value).(*Object2d), resp, nil
}

// GetObject3d: Find a object object in the generator's 3d scene by index or name.
//
// ctx: The request context.
// lookup: The Object3d name to look up (string) or Object3d index (int or int32).
//
// returns: Find a object object in the generator's 3d scene by index or name.
func (c *generatorBase) GetObject3d(ctx context.Context, lookup any) (*Object3d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetObject3d(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Object3d", value).(*Object3d), resp, nil
}

// GetProjectBitmap: Read image dimensions from a path relative to the project root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The project image dimensions
func (c *generatorBase) GetProjectBitmap(ctx context.Context, options osbClient.PathOptions) (*osb.BitmapInfo, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api.GetProjectBitmap(ctx).PathRequest(*body).Execute()
}

// GetScene: Find a generator scene by index or name.
//
// ctx: The request context.
// lookup: The Scene name to look up (string) or Scene index (int or int32).
//
// returns: The matching scene value
func (c *generatorBase) GetScene(ctx context.Context, lookup any) (*Scene2d, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetScene(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Scene2d", value).(*Scene2d), resp, nil
}

// GetWorld: Find the generator runtime's world by index or name.
//
// ctx: The request context.
// lookup: The World name to look up (string) or World index (int or int32).
//
// returns: The matching world value
func (c *generatorBase) GetWorld(ctx context.Context, lookup any) (*World, *http.Response, error) {
	body := osb.NewGeneratorObjectRequest()
	switch value := lookup.(type) {
	case int:
		body.SetIndex(int32(value))
	case int32:
		body.SetIndex(value)
	case string:
		body.SetName(value)
	default:
		return nil, nil, fmt.Errorf("osb: object index or name is required")
	}
	value, resp, err := c.api.GetWorld(ctx).GeneratorObjectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "World", value).(*World), resp, nil
}

// HitObjects: Return the hit objects from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's hit objects
func (c *generatorBase) HitObjects(ctx context.Context) (*osb.HitObjectsResult, *http.Response, error) {
	return c.api.HitObjects(ctx).Execute()
}

// ImportOsb: Import a .osb storyboard file (read through `IO.importOsb`) into the active storyboard and return its sprite count.
//
// ctx: The request context.
// options: A request importing an `.osb` file from disk.
//
// returns: The sprite count after import
func (c *generatorBase) ImportOsb(ctx context.Context, options osbClient.ImportOsbOptions) (int32, *http.Response, error) {
	body := osb.NewImportOsbRequest(options.Path)
	if options.DetectLoops != nil {
		body.SetDetectLoops(*options.DetectLoops)
	}
	value, resp, err := c.api.ImportOsb(ctx).ImportOsbRequest(*body).Execute()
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
	body := osb.NewPathRequest(options.Path)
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
	body := osb.NewPathRequest(options.Path)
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
func (c *generatorBase) LoadBeatmap(ctx context.Context, options osbClient.TextRequestOptions) (*osb.LoadBeatmapResult, *http.Response, error) {
	body := osb.NewTextRequest(options.Text)
	return c.api.LoadBeatmap(ctx).TextRequest(*body).Execute()
}

// LoadBeatmapFile: Parse a .osu file and make it the active beatmap.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: A summary of the loaded beatmap
func (c *generatorBase) LoadBeatmapFile(ctx context.Context, options osbClient.PathOptions) (*osb.LoadBeatmapResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api.LoadBeatmapFile(ctx).PathRequest(*body).Execute()
}

// LoadMapset: Load every .osu file from a mapset directory into the context.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The beatmaps loaded from the mapset directory
func (c *generatorBase) LoadMapset(ctx context.Context, options osbClient.PathOptions) (*osb.BeatmapsResult, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api.LoadMapset(ctx).PathRequest(*body).Execute()
}

// Log: Append a line to the generator log.
//
// ctx: The request context.
// options: A request carrying a block of text (an effect script, `.osu` or `.osb`).
//
// returns: The line was appended to the generator log
func (c *generatorBase) Log(ctx context.Context, options osbClient.TextRequestOptions) (*http.Response, error) {
	body := osb.NewTextRequest(options.Text)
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
	body := osb.NewRandomRequest(options.Max, options.Min)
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
func (c *generatorBase) RandomInt(ctx context.Context, options osbClient.RandomIntOptions) (*osb.IntResult, *http.Response, error) {
	body := osb.NewRandomIntRequest(options.Max, options.Min)
	return c.api.RandomInt(ctx).RandomIntRequest(*body).Execute()
}

// RandomSeed: Return the current deterministic RNG seed.
//
// ctx: The request context.
//
// returns: The current RNG seed
func (c *generatorBase) RandomSeed(ctx context.Context) (*osb.SeedResult, *http.Response, error) {
	return c.api.RandomSeed(ctx).Execute()
}

// ReadMapsetFile: Read a text file relative to the mapset root.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The mapset file's text contents
func (c *generatorBase) ReadMapsetFile(ctx context.Context, options osbClient.PathOptions) (string, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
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
	body := osb.NewPathRequest(options.Path)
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

// Sampling: Return the generator's configured command sampling.
//
// ctx: The request context.
//
// returns: The configured command sampling
func (c *generatorBase) Sampling(ctx context.Context) (*osb.CommandSampling, *http.Response, error) {
	return c.api.Sampling(ctx).Execute()
}

// Scenes: Return the scenes created in the runtime and their count.
//
// ctx: The request context.
//
// returns: The runtime's scenes and count
func (c *generatorBase) Scenes(ctx context.Context) (*osb.SceneListResult, *http.Response, error) {
	return c.api.Scenes(ctx).Execute()
}

// Seed: Set the generator's deterministic RNG seed and return it.
//
// ctx: The request context.
// options: Set the deterministic RNG seed.
//
// returns: The applied RNG seed
func (c *generatorBase) Seed(ctx context.Context, options osbClient.RandomSeedOptions) (*osb.SeedResult, *http.Response, error) {
	body := osb.NewRandomSeedRequest(options.Seed)
	return c.api.Seed(ctx).RandomSeedRequest(*body).Execute()
}

// SelectBeatmap: Select a loaded beatmap by difficulty name and report whether it exists.
//
// ctx: The request context.
// options: A request naming a beatmap difficulty.
//
// returns: Whether a beatmap with the name exists and is now active
func (c *generatorBase) SelectBeatmap(ctx context.Context, options osbClient.BeatmapNameOptions) (bool, *http.Response, error) {
	body := osb.NewBeatmapNameRequest(options.Name)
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
	body := osb.NewGeneratorSelectDifficultyRequest(options.Difficulty)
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
	body := osb.NewGeneratorSelectMapsetRequest(options.Name)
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
	body := osb.NewGeneratorTimelineSelectRequest()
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
	body := osb.NewTextRequest(options.Text)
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
func (c *generatorBase) Storyboard(ctx context.Context) (*osb.Storyboard, *http.Response, error) {
	return c.api.Storyboard(ctx).Execute()
}

// TimingPointAt: Return the red timing point active in the loaded beatmap at a time.
//
// ctx: The request context.
// options: A time query.
//
// returns: The active red timing point
func (c *generatorBase) TimingPointAt(ctx context.Context, options osbClient.TimeOptions) (*osb.ControlPoint, *http.Response, error) {
	body := osb.NewTimeRequest(options.Time)
	return c.api.TimingPointAt(ctx).TimeRequest(*body).Execute()
}

// TimingPoints: Return the red timing points from the loaded beatmap.
//
// ctx: The request context.
//
// returns: The active beatmap's red timing points
func (c *generatorBase) TimingPoints(ctx context.Context) (*osb.TimingPointsResult, *http.Response, error) {
	return c.api.TimingPoints(ctx).Execute()
}

// TimingTicks: Generate timing ticks over a span using the loaded beatmap.
//
// ctx: The request context.
// options: A runtime `Generator.timingTicks` request against the active beatmap.
//
// returns: The timing ticks in the requested range
func (c *generatorBase) TimingTicks(ctx context.Context, options osbClient.TimingTickSpanOptions) (*osb.TimingTicksResult, *http.Response, error) {
	body := osb.NewTimingTickSpanRequest(options.EndTime, options.SnapDivisor, options.StartTime)
	return c.api.TimingTicks(ctx).TimingTickSpanRequest(*body).Execute()
}

// World: Return the runtime's single world, or null when no world has been created yet.
//
// ctx: The request context.
//
// returns: The runtime's world, or null
func (c *generatorBase) World(ctx context.Context) (*osb.OptionalWorldResult, *http.Response, error) {
	return c.api.World(ctx).Execute()
}
