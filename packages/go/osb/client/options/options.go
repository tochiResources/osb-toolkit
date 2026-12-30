package options

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// `Adapter.get` / `Adapter.unregister`.
type AdapterIdOptions struct {
	// The adapter id.
	Id string
}

// NewAdapterIdOptions creates AdapterIdOptions with its required fields populated.
func NewAdapterIdOptions(id string) AdapterIdOptions {
	return AdapterIdOptions{Id: id}
}

// `Adapter.register`.
type AdapterRegisterOptions struct {
	// The adapter to register.
	Adapter osb.AdapterDescriptor
}

// NewAdapterRegisterOptions creates AdapterRegisterOptions with its required fields populated.
func NewAdapterRegisterOptions(adapter osb.AdapterDescriptor) AdapterRegisterOptions {
	return AdapterRegisterOptions{Adapter: adapter}
}

// `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import
// plan and write it to `path` in one call, without returning the document.
type AeBuildAepFileOptions struct {
	// Build options.
	Options *osb.AeBuildOptions
	// The `.aep` file to write. Missing parent folders are created.
	Path string
	// An already planned import (alternative to `storyboard`).
	Plan *osb.ImportPlan
	// The storyboard model to plan and convert (alternative to `plan`).
	Storyboard *osb.Storyboard
}

// NewAeBuildAepFileOptions creates AeBuildAepFileOptions with its required fields populated.
func NewAeBuildAepFileOptions(path string) AeBuildAepFileOptions {
	return AeBuildAepFileOptions{Path: path}
}

// `AfterEffects.buildAep`: build an executable `.aep` document from a
// storyboard or an import plan.
type AeBuildAepOptions struct {
	// Build options.
	Options *osb.AeBuildOptions
	// An already planned import (alternative to `storyboard`).
	Plan *osb.ImportPlan
	// The storyboard model to plan and convert (alternative to `plan`).
	Storyboard *osb.Storyboard
}

// `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
type AeDocumentParseOptions struct {
	// The file bytes.
	Bytes []int32
	// The format; inferred from the path extension or content when absent.
	Format *osb.AeDocumentFormat
	// The file path (used when `bytes` is empty).
	Path *string
}

// `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
type AeParseAepOptions struct {
	// The `.aep` file bytes.
	Bytes []int32
	// How keyframes are parsed (custom easing intensity, ...).
	Options *osb.AeParseOptions
	// The `.aep` file path (used when `bytes` is empty).
	Path *string
}

// `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
type AeParseAepxOptions struct {
	// How keyframes are parsed (custom easing intensity, ...).
	Options *osb.AeParseOptions
	// The `.aepx` file path (used when `text` is absent).
	Path *string
	// The `.aepx` document text.
	Text *string
}

// `AfterEffects.parseLive`: the live-extraction rows of a project database.
type AeParseLiveOptions struct {
	// An optional static `.aep`/`.aepx` project used to fill missing structural
	// metadata and act as a differential oracle; live values and timing win.
	Enrichment *osb.AeLiveEnrichment
	// How keyframes are parsed (custom easing intensity, ...).
	Options *osb.AeParseOptions
	// The rows (from `Project.snapshotAe` or a live extraction).
	Snapshot osb.AeLiveSnapshot
}

// NewAeParseLiveOptions creates AeParseLiveOptions with its required fields populated.
func NewAeParseLiveOptions(snapshot osb.AeLiveSnapshot) AeParseLiveOptions {
	return AeParseLiveOptions{Snapshot: snapshot}
}

// `AfterEffects.toLiveSnapshot`: a project as live-extraction database rows.
type AeToLiveSnapshotOptions struct {
	// The `.aep` file bytes (used when `project` is absent).
	Bytes []int32
	// How the `.aep` is parsed (custom easing intensity, project root, ...).
	Options *osb.AeParseOptions
	// The `.aep` file path (used when `project` is absent and `bytes` is empty).
	Path *string
	// A parsed project (from `parseAep`, `parseAepx` or `parseLive`). Give `path` or `bytes`
	// instead to parse a `.aep` and convert it in one call, without the project leaving the
	// toolkit.
	Project *osb.AeProject
	// Which compositions and layers are written.
	Snapshot *osb.AeLiveSnapshotOptions
}

// `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
type AeWriteDocumentOptions struct {
	// Write even when the target format reports losses (default false).
	AllowLosses *bool
	// The document to serialise.
	Document osb.AeDocument
	// Optional file path to write the bytes to as well.
	Path *string
}

// NewAeWriteDocumentOptions creates AeWriteDocumentOptions with its required fields populated.
func NewAeWriteDocumentOptions(document osb.AeDocument) AeWriteDocumentOptions {
	return AeWriteDocumentOptions{Document: document}
}

// Set a 2D animation's static configuration.
type Animation2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The sprite texture path.
	TexturePath *string
}

// Set a 3D animation's static configuration.
type Animation3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// An easing evaluation request.
type ApplyEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time in `0.0..=1.0`.
	T float64
}

// NewApplyEasingOptions creates ApplyEasingOptions with its required fields populated.
func NewApplyEasingOptions(easing osb.OsbEasing, t float64) ApplyEasingOptions {
	return ApplyEasingOptions{Easing: easing, T: t}
}

// A circular-arc sampling request.
type ArcOptions struct {
	// The arc centre.
	Center osb.Vector2
	// The number of points (default `64`).
	Count *int32
	// The radius.
	Radius float64
	// The start angle in degrees.
	StartAngle float64
	// The sweep angle in degrees.
	SweepAngle float64
}

// NewArcOptions creates ArcOptions with its required fields populated.
func NewArcOptions(center osb.Vector2, radius float64, startAngle float64, sweepAngle float64) ArcOptions {
	return ArcOptions{Center: center, Radius: radius, StartAngle: startAngle, SweepAngle: sweepAngle}
}

// `Assets.copyPlan`.
type AssetCopyPlanOptions struct {
	// The manifest entries.
	Entries []osb.AssetManifestEntry
	// The absolute mapset root.
	MapsetRoot string
	// The absolute project root.
	ProjectRoot string
}

// NewAssetCopyPlanOptions creates AssetCopyPlanOptions with its required fields populated.
func NewAssetCopyPlanOptions(entries []osb.AssetManifestEntry, projectRoot string, mapsetRoot string) AssetCopyPlanOptions {
	return AssetCopyPlanOptions{Entries: entries, ProjectRoot: projectRoot, MapsetRoot: mapsetRoot}
}

// `Assets.copy`.
type AssetCopyOptions struct {
	// The copies to run (from `Assets.copyPlan`).
	Entries []osb.AssetCopyEntry
}

// NewAssetCopyOptions creates AssetCopyOptions with its required fields populated.
func NewAssetCopyOptions(entries []osb.AssetCopyEntry) AssetCopyOptions {
	return AssetCopyOptions{Entries: entries}
}

// `Assets.manifest`.
type AssetManifestOptions struct {
	// The project assets.
	Assets []osb.AssetSource
	// The storyboard folder inside the mapset (`sb/` by default).
	SbPrefix *string
}

// NewAssetManifestOptions creates AssetManifestOptions with its required fields populated.
func NewAssetManifestOptions(assets []osb.AssetSource) AssetManifestOptions {
	return AssetManifestOptions{Assets: assets}
}

// A sprite-atlas packing request.
type AtlasOptions struct {
	// The maximum atlas width in pixels.
	MaxWidth int32
	// The atlas output path.
	Output string
	// The padding between frames in pixels (default `0`).
	Padding *int32
	// The frame image paths.
	Paths []string
}

// NewAtlasOptions creates AtlasOptions with its required fields populated.
func NewAtlasOptions(paths []string, output string, maxWidth int32) AtlasOptions {
	return AtlasOptions{Paths: paths, Output: output, MaxWidth: maxWidth}
}

// A beatmap update request.
type BeatmapConfigureOptions struct {
	// The map artist.
	Artist *string
	// The audio filename.
	AudioFilename *string
	// The map creator.
	Creator *string
	// The map title.
	Title *string
	// The difficulty name.
	Version *string
}

// A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
type BeatmapCreateOptions struct {
	// Approach rate.
	ApproachRate *float64
	// The map artist.
	Artist *string
	// The map artist in its original script.
	ArtistUnicode *string
	// The audio filename.
	AudioFilename *string
	// `[General]` `AudioLeadIn` in milliseconds.
	AudioLeadIn *float64
	// The mapset background filename.
	BackgroundPath *string
	// The beatmap set id.
	BeatmapSetId *int64
	// Editor bookmark timestamps.
	Bookmarks []float64
	// Break intervals.
	Breaks []osb.BeatmapBreak
	// Circle size.
	CircleSize *float64
	// Combo colors.
	ComboColors []osb.Color4
	// The map creator.
	Creator *string
	// The `.osu` format version.
	FormatVersion *int32
	// Hit objects.
	HitObjects []osb.HitObject
	// HP drain rate.
	HpDrainRate *float64
	// The beatmap id.
	Id *int64
	// The ruleset mode.
	Mode *int32
	// Overall difficulty.
	OverallDifficulty *float64
	// `[General]` `PreviewTime` in milliseconds (`-1` when unset).
	PreviewTime *float64
	// Slider velocity multiplier.
	SliderMultiplier *float64
	// Slider tick rate.
	SliderTickRate *float64
	// The map's source.
	Source *string
	// Stack leniency.
	StackLeniency *float64
	// The map's tags.
	Tags *string
	// Timing points.
	TimingPoints []osb.ControlPoint
	// The map title.
	Title *string
	// The map title in its original script.
	TitleUnicode *string
	// The difficulty name.
	Version *string
}

// A request to resolve a beatmap's hitsound timeline.
type BeatmapHitsoundOptions struct {
	// osu!'s audio offset in milliseconds: a positive value moves every
	// event that much earlier relative to the music.
	AudioOffset *float64
	// The mapset folder (or `.osz` archive / `.osu` file) used for beatmap
	// hitsound samples that select a custom sample bank.
	MapsetPath *string
	// Prefer the skin's samples over the mapset's samples.
	SkinHitsounds *bool
	// A skin folder path or `.osk` archive (default: the bundled skin).
	SkinPath *string
}

// A request naming a beatmap difficulty.
type BeatmapNameOptions struct {
	// The beatmap difficulty name (`version`).
	Name string
}

// NewBeatmapNameOptions creates BeatmapNameOptions with its required fields populated.
func NewBeatmapNameOptions(name string) BeatmapNameOptions {
	return BeatmapNameOptions{Name: name}
}

// A timing query against a beatmap model.
type BeatmapTimeOptions struct {
	// The query time in milliseconds.
	Time float64
}

// NewBeatmapTimeOptions creates BeatmapTimeOptions with its required fields populated.
func NewBeatmapTimeOptions(time float64) BeatmapTimeOptions {
	return BeatmapTimeOptions{Time: time}
}

// A polygon boolean request.
type BooleanOptions struct {
	// The clip polygon.
	Clip []osb.Vector2
	// The operation to apply.
	Operation osb.BooleanOperation
	// The subject polygon.
	Subject []osb.Vector2
}

// NewBooleanOptions creates BooleanOptions with its required fields populated.
func NewBooleanOptions(subject []osb.Vector2, clip []osb.Vector2, operation osb.BooleanOperation) BooleanOptions {
	return BooleanOptions{Subject: subject, Clip: clip, Operation: operation}
}

// Return the center point of a 2D bounding box.
type Box2CenterOptions struct {
	// The input box.
	Value osb.Box2
}

// NewBox2CenterOptions creates Box2CenterOptions with its required fields populated.
func NewBox2CenterOptions(value osb.Box2) Box2CenterOptions {
	return Box2CenterOptions{Value: value}
}

// Return whether a point lies inside or on a 2D bounding box.
type Box2ContainsOptions struct {
	// The point to test.
	Point osb.Vector2
	// The input box.
	Value osb.Box2
}

// NewBox2ContainsOptions creates Box2ContainsOptions with its required fields populated.
func NewBox2ContainsOptions(point osb.Vector2, value osb.Box2) Box2ContainsOptions {
	return Box2ContainsOptions{Point: point, Value: value}
}

// Build a 2D bounding box from its center and size.
type Box2FromCenterSizeOptions struct {
	// The box center.
	Center osb.Vector2
	// The box width and height.
	Size osb.Vector2
}

// NewBox2FromCenterSizeOptions creates Box2FromCenterSizeOptions with its required fields populated.
func NewBox2FromCenterSizeOptions(center osb.Vector2, size osb.Vector2) Box2FromCenterSizeOptions {
	return Box2FromCenterSizeOptions{Center: center, Size: size}
}

// Return the width and height of a 2D bounding box as a vector.
type Box2SizeOptions struct {
	// The input box.
	Value osb.Box2
}

// NewBox2SizeOptions creates Box2SizeOptions with its required fields populated.
func NewBox2SizeOptions(value osb.Box2) Box2SizeOptions {
	return Box2SizeOptions{Value: value}
}

// Set a 2D camera's static configuration.
type Camera2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
}

// A 2D camera distance query for DOF/LOD sampling.
type Camera2dDistanceOptions struct {
	// The distance in world units.
	Distance float64
}

// NewCamera2dDistanceOptions creates Camera2dDistanceOptions with its required fields populated.
func NewCamera2dDistanceOptions(distance float64) Camera2dDistanceOptions {
	return Camera2dDistanceOptions{Distance: distance}
}

// A request to sample a 2D camera.
type Camera2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera2dStateOptions creates Camera2dStateOptions with its required fields populated.
func NewCamera2dStateOptions(time float64) Camera2dStateOptions {
	return Camera2dStateOptions{Time: time}
}

// A 2D camera time request.
type Camera2dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera2dTimeOptions creates Camera2dTimeOptions with its required fields populated.
func NewCamera2dTimeOptions(time float64) Camera2dTimeOptions {
	return Camera2dTimeOptions{Time: time}
}

// Set a 3D camera's static configuration.
type Camera3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// Occlusion culling / hidden-surface removal options.
	Occlusion *osb.OcclusionOptions
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create an empty 3D camera value of the requested kind.
type Camera3dCreateOptions struct {
	// The camera projection (default perspective).
	Kind *osb.Camera3dKind
}

// A 3D camera distance query for DOF/LOD sampling.
type Camera3dDistanceOptions struct {
	// The distance in world units.
	Distance float64
}

// NewCamera3dDistanceOptions creates Camera3dDistanceOptions with its required fields populated.
func NewCamera3dDistanceOptions(distance float64) Camera3dDistanceOptions {
	return Camera3dDistanceOptions{Distance: distance}
}

// Linearize a normalized device depth value through the camera's clip planes.
type Camera3dLinearizeZOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The normalized device depth.
	Z float64
}

// NewCamera3dLinearizeZOptions creates Camera3dLinearizeZOptions with its required fields populated.
func NewCamera3dLinearizeZOptions(camera osb.Camera3dState, z float64) Camera3dLinearizeZOptions {
	return Camera3dLinearizeZOptions{Camera: camera, Z: z}
}

// Evaluate the camera's near/far distance fade opacity at a depth.
type Camera3dOpacityAtOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The projected `w` distance.
	Distance float64
}

// NewCamera3dOpacityAtOptions creates Camera3dOpacityAtOptions with its required fields populated.
func NewCamera3dOpacityAtOptions(camera osb.Camera3dState, distance float64) Camera3dOpacityAtOptions {
	return Camera3dOpacityAtOptions{Camera: camera, Distance: distance}
}

// A request to sample a 3D camera.
type Camera3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera3dStateOptions creates Camera3dStateOptions with its required fields populated.
func NewCamera3dStateOptions(time float64) Camera3dStateOptions {
	return Camera3dStateOptions{Time: time}
}

// A 3D camera time request.
type Camera3dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera3dTimeOptions creates Camera3dTimeOptions with its required fields populated.
func NewCamera3dTimeOptions(time float64) Camera3dTimeOptions {
	return Camera3dTimeOptions{Time: time}
}

// Project a 3D point through the camera into screen-space x, y, depth and w.
type Camera3dToScreenSpaceOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The world-space point to project.
	Point osb.Vector3
	// The world-view-projection transform.
	Transform osb.Matrix4
}

// NewCamera3dToScreenSpaceOptions creates Camera3dToScreenSpaceOptions with its required fields populated.
func NewCamera3dToScreenSpaceOptions(camera osb.Camera3dState, transform osb.Matrix4, point osb.Vector3) Camera3dToScreenSpaceOptions {
	return Camera3dToScreenSpaceOptions{Camera: camera, Transform: transform, Point: point}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorAdjustHueOptions struct {
	// The input color.
	Color osb.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorAdjustHueOptions creates ColorAdjustHueOptions with its required fields populated.
func NewColorAdjustHueOptions(color osb.Color4, degrees float64) ColorAdjustHueOptions {
	return ColorAdjustHueOptions{Color: color, Degrees: degrees}
}

// Apply a named color operation to every keyframe in a color channel.
type ColorApplyChannelOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The color keyframe channel.
	Channel osb.Channel2d
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op osb.ColorApplyOp
	// The second color for `mix`.
	Other *osb.Color4
	// The color space.
	Space *osb.ColorSpace
	// The numeric component operand applied to each channel keyframe.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// NewColorApplyChannelOptions creates ColorApplyChannelOptions with its required fields populated.
func NewColorApplyChannelOptions(channel osb.Channel2d, op osb.ColorApplyOp) ColorApplyChannelOptions {
	return ColorApplyChannelOptions{Channel: channel, Op: op}
}

// Apply a named color operation to a single color.
type ColorApplyOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The input color.
	Color osb.Color4
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op osb.ColorApplyOp
	// The second color for `mix`.
	Other *osb.Color4
	// The color space.
	Space *osb.ColorSpace
	// The numeric component operand for the color operation.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// NewColorApplyOptions creates ColorApplyOptions with its required fields populated.
func NewColorApplyOptions(color osb.Color4, op osb.ColorApplyOp) ColorApplyOptions {
	return ColorApplyOptions{Color: color, Op: op}
}

// Return the color with its HSL hue rotated by 180 degrees.
type ColorComplementOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorComplementOptions creates ColorComplementOptions with its required fields populated.
func NewColorComplementOptions(color osb.Color4) ColorComplementOptions {
	return ColorComplementOptions{Color: color}
}

// Reduce a color's HSL lightness by the given amount.
type ColorDarkenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorDarkenOptions creates ColorDarkenOptions with its required fields populated.
func NewColorDarkenOptions(color osb.Color4, amount float64) ColorDarkenOptions {
	return ColorDarkenOptions{Color: color, Amount: amount}
}

// Reduce a color's HSL saturation by the given amount.
type ColorDesaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorDesaturateOptions creates ColorDesaturateOptions with its required fields populated.
func NewColorDesaturateOptions(color osb.Color4, amount float64) ColorDesaturateOptions {
	return ColorDesaturateOptions{Color: color, Amount: amount}
}

// Raise a color's alpha channel by the given amount.
type ColorFadeInOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeInOptions creates ColorFadeInOptions with its required fields populated.
func NewColorFadeInOptions(color osb.Color4, amount float64) ColorFadeInOptions {
	return ColorFadeInOptions{Color: color, Amount: amount}
}

// Lower a color's alpha channel by the given amount.
type ColorFadeOutOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeOutOptions creates ColorFadeOutOptions with its required fields populated.
func NewColorFadeOutOptions(color osb.Color4, amount float64) ColorFadeOutOptions {
	return ColorFadeOutOptions{Color: color, Amount: amount}
}

// Set a color's alpha channel to the given alpha value.
type ColorFadeOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeOptions creates ColorFadeOptions with its required fields populated.
func NewColorFadeOptions(color osb.Color4, alpha float64) ColorFadeOptions {
	return ColorFadeOptions{Color: color, Alpha: alpha}
}

// Build a color from hue/saturation/brightness/alpha components.
type ColorFromHsbOptions struct {
	// The alpha.
	Alpha float64
	// The brightness.
	Brightness float64
	// The hue in turns.
	Hue float64
	// The saturation.
	Saturation float64
}

// NewColorFromHsbOptions creates ColorFromHsbOptions with its required fields populated.
func NewColorFromHsbOptions(hue float64, saturation float64, brightness float64, alpha float64) ColorFromHsbOptions {
	return ColorFromHsbOptions{Hue: hue, Saturation: saturation, Brightness: brightness, Alpha: alpha}
}

// Build a color from an HSL vector `[h, s, l, a]`.
type ColorFromHslOptions struct {
	// The hue/saturation/lightness/alpha vector.
	Hsl osb.Vector4
}

// NewColorFromHslOptions creates ColorFromHslOptions with its required fields populated.
func NewColorFromHslOptions(hsl osb.Vector4) ColorFromHslOptions {
	return ColorFromHslOptions{Hsl: hsl}
}

// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
type ColorFromSpaceOptions struct {
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The color components in the source space.
	Value osb.Vector4
}

// NewColorFromSpaceOptions creates ColorFromSpaceOptions with its required fields populated.
func NewColorFromSpaceOptions(value osb.Vector4) ColorFromSpaceOptions {
	return ColorFromSpaceOptions{Value: value}
}

// Build a color keyframe channel by sampling a gradient across a time range.
type ColorGradientChannelOptions struct {
	// The sample count (default `16`).
	Count *int32
	// The range end.
	End *float64
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The range start.
	Start *float64
	// The gradient stops.
	Stops []osb.ColorStop
}

// NewColorGradientChannelOptions creates ColorGradientChannelOptions with its required fields populated.
func NewColorGradientChannelOptions(stops []osb.ColorStop) ColorGradientChannelOptions {
	return ColorGradientChannelOptions{Stops: stops}
}

// Sample a multi-stop gradient at a normalized time in the chosen color space.
type ColorGradientOptions struct {
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The gradient stops.
	Stops []osb.ColorStop
	// The sample time.
	T float64
}

// NewColorGradientOptions creates ColorGradientOptions with its required fields populated.
func NewColorGradientOptions(stops []osb.ColorStop, t float64) ColorGradientOptions {
	return ColorGradientOptions{Stops: stops, T: t}
}

// Drop HSL saturation to zero while preserving lightness and alpha.
type ColorGrayscaleOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorGrayscaleOptions creates ColorGrayscaleOptions with its required fields populated.
func NewColorGrayscaleOptions(color osb.Color4) ColorGrayscaleOptions {
	return ColorGrayscaleOptions{Color: color}
}

// Invert RGB channels while keeping alpha unchanged.
type ColorInvertOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorInvertOptions creates ColorInvertOptions with its required fields populated.
func NewColorInvertOptions(color osb.Color4) ColorInvertOptions {
	return ColorInvertOptions{Color: color}
}

// Linearly interpolate between two colors.
type ColorLerpOptions struct {
	// The color at `t = 0`.
	A osb.Color4
	// The color at `t = 1`.
	B osb.Color4
	// The interpolation factor.
	T float64
}

// NewColorLerpOptions creates ColorLerpOptions with its required fields populated.
func NewColorLerpOptions(a osb.Color4, b osb.Color4, t float64) ColorLerpOptions {
	return ColorLerpOptions{A: a, B: b, T: t}
}

// Raise a color's HSL lightness by the given amount.
type ColorLightenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorLightenOptions creates ColorLightenOptions with its required fields populated.
func NewColorLightenOptions(color osb.Color4, amount float64) ColorLightenOptions {
	return ColorLightenOptions{Color: color, Amount: amount}
}

// Blend two colors using a weighted mix that accounts for alpha.
type ColorMixOptions struct {
	// The input color.
	Color osb.Color4
	// The second color.
	Other osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The mixing weight (default `0.5`).
	Weight *float64
}

// NewColorMixOptions creates ColorMixOptions with its required fields populated.
func NewColorMixOptions(color osb.Color4, other osb.Color4) ColorMixOptions {
	return ColorMixOptions{Color: color, Other: other}
}

// Multiply a color RGB channels by a factor, preserving alpha.
type ColorMultiplyRgbOptions struct {
	// The input color.
	Color osb.Color4
	// The RGB multiplier.
	Factor float64
}

// NewColorMultiplyRgbOptions creates ColorMultiplyRgbOptions with its required fields populated.
func NewColorMultiplyRgbOptions(color osb.Color4, factor float64) ColorMultiplyRgbOptions {
	return ColorMultiplyRgbOptions{Color: color, Factor: factor}
}

// Return a named color from the OpenTK palette.
type ColorNamedOptions struct {
	// The palette color name.
	Name osb.ColorName
}

// NewColorNamedOptions creates ColorNamedOptions with its required fields populated.
func NewColorNamedOptions(name osb.ColorName) ColorNamedOptions {
	return ColorNamedOptions{Name: name}
}

// Offset every keyframe in a color channel by a per-component delta.
type ColorOffsetChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The per-component delta.
	Delta osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorOffsetChannelOptions creates ColorOffsetChannelOptions with its required fields populated.
func NewColorOffsetChannelOptions(channel osb.Channel2d, delta osb.Vector4) ColorOffsetChannelOptions {
	return ColorOffsetChannelOptions{Channel: channel, Delta: delta}
}

// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
type ColorOffsetOptions struct {
	// The input color.
	Color osb.Color4
	// The per-component delta.
	Delta osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorOffsetOptions creates ColorOffsetOptions with its required fields populated.
func NewColorOffsetOptions(color osb.Color4, delta osb.Vector4) ColorOffsetOptions {
	return ColorOffsetOptions{Color: color, Delta: delta}
}

// Increase a color's alpha channel by the given amount.
type ColorOpacifyOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorOpacifyOptions creates ColorOpacifyOptions with its required fields populated.
func NewColorOpacifyOptions(color osb.Color4, amount float64) ColorOpacifyOptions {
	return ColorOpacifyOptions{Color: color, Amount: amount}
}

// Jitter every keyframe of a color channel within seeded per-component ranges.
type ColorRandomizeChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The maximum component offset.
	Max *osb.Vector4
	// The minimum component offset.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorRandomizeChannelOptions creates ColorRandomizeChannelOptions with its required fields populated.
func NewColorRandomizeChannelOptions(channel osb.Channel2d) ColorRandomizeChannelOptions {
	return ColorRandomizeChannelOptions{Channel: channel}
}

// Jitter a color's components within seeded per-component ranges in the chosen space.
type ColorRandomizeOptions struct {
	// The input color.
	Color osb.Color4
	// The maximum component offset.
	Max *osb.Vector4
	// The minimum component offset.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorRandomizeOptions creates ColorRandomizeOptions with its required fields populated.
func NewColorRandomizeOptions(color osb.Color4) ColorRandomizeOptions {
	return ColorRandomizeOptions{Color: color}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorRotateHueOptions struct {
	// The input color.
	Color osb.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorRotateHueOptions creates ColorRotateHueOptions with its required fields populated.
func NewColorRotateHueOptions(color osb.Color4, degrees float64) ColorRotateHueOptions {
	return ColorRotateHueOptions{Color: color, Degrees: degrees}
}

// Raise a color's HSL saturation by the given amount.
type ColorSaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorSaturateOptions creates ColorSaturateOptions with its required fields populated.
func NewColorSaturateOptions(color osb.Color4, amount float64) ColorSaturateOptions {
	return ColorSaturateOptions{Color: color, Amount: amount}
}

// Multiply every keyframe of a color channel by a per-component factor.
type ColorScaleChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The per-component factor.
	Factor osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorScaleChannelOptions creates ColorScaleChannelOptions with its required fields populated.
func NewColorScaleChannelOptions(channel osb.Channel2d, factor osb.Vector4) ColorScaleChannelOptions {
	return ColorScaleChannelOptions{Channel: channel, Factor: factor}
}

// Multiply a color's components by a per-component factor in the chosen color space.
type ColorScaleOptions struct {
	// The input color.
	Color osb.Color4
	// The per-component factor.
	Factor osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorScaleOptions creates ColorScaleOptions with its required fields populated.
func NewColorScaleOptions(color osb.Color4, factor osb.Vector4) ColorScaleOptions {
	return ColorScaleOptions{Color: color, Factor: factor}
}

// Replace one component of a color in the chosen color space.
type ColorSetComponentOptions struct {
	// The input color.
	Color osb.Color4
	// The component index.
	Component int32
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The new component value.
	Value float64
}

// NewColorSetComponentOptions creates ColorSetComponentOptions with its required fields populated.
func NewColorSetComponentOptions(color osb.Color4, component int32, value float64) ColorSetComponentOptions {
	return ColorSetComponentOptions{Color: color, Component: component, Value: value}
}

// Mix a color toward black by the given weight.
type ColorShadeOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The shade weight (default `0.5`).
	Weight *float64
}

// NewColorShadeOptions creates ColorShadeOptions with its required fields populated.
func NewColorShadeOptions(color osb.Color4) ColorShadeOptions {
	return ColorShadeOptions{Color: color}
}

// Mix a color toward white by the given weight.
type ColorTintOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The tint weight (default `0.5`).
	Weight *float64
}

// NewColorTintOptions creates ColorTintOptions with its required fields populated.
func NewColorTintOptions(color osb.Color4) ColorTintOptions {
	return ColorTintOptions{Color: color}
}

// Convert a color to its HSL vector `[h, s, l, a]`.
type ColorToHslOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorToHslOptions creates ColorToHslOptions with its required fields populated.
func NewColorToHslOptions(color osb.Color4) ColorToHslOptions {
	return ColorToHslOptions{Color: color}
}

// Convert a color to 8-bit RGBA channels.
type ColorToRgba8Options struct {
	// The input color.
	Color osb.Color4
}

// NewColorToRgba8Options creates ColorToRgba8Options with its required fields populated.
func NewColorToRgba8Options(color osb.Color4) ColorToRgba8Options {
	return ColorToRgba8Options{Color: color}
}

// Convert a color to an (x, y, z, w) tuple in the chosen color space.
type ColorToSpaceOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorToSpaceOptions creates ColorToSpaceOptions with its required fields populated.
func NewColorToSpaceOptions(color osb.Color4) ColorToSpaceOptions {
	return ColorToSpaceOptions{Color: color}
}

// Decrease a color's alpha channel by the given amount.
type ColorTransparentizeOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorTransparentizeOptions creates ColorTransparentizeOptions with its required fields populated.
func NewColorTransparentizeOptions(color osb.Color4, amount float64) ColorTransparentizeOptions {
	return ColorTransparentizeOptions{Color: color, Amount: amount}
}

// Return a color with its alpha channel set to the given value.
type ColorWithAlphaOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osb.Color4
}

// NewColorWithAlphaOptions creates ColorWithAlphaOptions with its required fields populated.
func NewColorWithAlphaOptions(color osb.Color4, alpha float64) ColorWithAlphaOptions {
	return ColorWithAlphaOptions{Color: color, Alpha: alpha}
}

// Snap command times to a beat grid and quantize scalar values to a step.
type CommandAlignCommandsOptions struct {
	// The beat duration.
	Beat *float64
	// The input commands.
	Commands []osb.StoryboardCommand
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
	// The value quantization step.
	ValueStep *float64
}

// NewCommandAlignCommandsOptions creates CommandAlignCommandsOptions with its required fields populated.
func NewCommandAlignCommandsOptions(commands []osb.StoryboardCommand) CommandAlignCommandsOptions {
	return CommandAlignCommandsOptions{Commands: commands}
}

// Re-ease command spans using a cubic-bezier control curve.
type CommandApplyBezierOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The command kind.
	Kind osb.StoryboardCommandKind
	// The sample count.
	Samples *int32
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// NewCommandApplyBezierOptions creates CommandApplyBezierOptions with its required fields populated.
func NewCommandApplyBezierOptions(commands []osb.StoryboardCommand, kind osb.StoryboardCommandKind, x1 float64, y1 float64, x2 float64, y2 float64) CommandApplyBezierOptions {
	return CommandApplyBezierOptions{Commands: commands, Kind: kind, X1: x1, Y1: y1, X2: x2, Y2: y2}
}

// Re-ease command spans using the requested easing function.
type CommandApplyEasingOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
	// The command kind.
	Kind osb.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// NewCommandApplyEasingOptions creates CommandApplyEasingOptions with its required fields populated.
func NewCommandApplyEasingOptions(commands []osb.StoryboardCommand, kind osb.StoryboardCommandKind, easing osb.EasingValue) CommandApplyEasingOptions {
	return CommandApplyEasingOptions{Commands: commands, Kind: kind, Easing: easing}
}

// A request to build a color command (color, colorHsb).
type CommandColorCreateOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The end field of CommandColorCreateRequest.
	End *osb.Color4
	// The command end time in milliseconds; defaults to `startTime`.
	EndTime *float64
	// The start field of CommandColorCreateRequest.
	Start osb.Color4
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandColorCreateOptions creates CommandColorCreateOptions with its required fields populated.
func NewCommandColorCreateOptions(startTime float64, start osb.Color4) CommandColorCreateOptions {
	return CommandColorCreateOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// A request to build a command of any kind from typed endpoint values.
type CommandCreateOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The value at the end time; defaults to `start`.
	End *osb.CommandValue
	// The command end time in milliseconds; defaults to `startTime`.
	EndTime *float64
	// The command kind.
	Kind osb.StoryboardCommandKind
	// The value at the start time.
	Start osb.CommandValue
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandCreateOptions creates CommandCreateOptions with its required fields populated.
func NewCommandCreateOptions(kind osb.StoryboardCommandKind, startTime float64, start osb.CommandValue) CommandCreateOptions {
	return CommandCreateOptions{Kind: kind, StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Clone a command set several times, shifting each copy by an offset in milliseconds.
type CommandDuplicateCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The duplication count.
	Count *int32
	// The duplication time offset.
	Offset *float64
}

// NewCommandDuplicateCommandsOptions creates CommandDuplicateCommandsOptions with its required fields populated.
func NewCommandDuplicateCommandsOptions(commands []osb.StoryboardCommand) CommandDuplicateCommandsOptions {
	return CommandDuplicateCommandsOptions{Commands: commands}
}

// Keep only commands matching the kind or time range.
type CommandFilterCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandFilterCommandsOptions creates CommandFilterCommandsOptions with its required fields populated.
func NewCommandFilterCommandsOptions(commands []osb.StoryboardCommand) CommandFilterCommandsOptions {
	return CommandFilterCommandsOptions{Commands: commands}
}

// Collapse commands to a single constant span using the chosen flatten mode.
type CommandFlattenCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The flatten mode.
	Mode *osb.FlattenMode
	// The constant value when `mode` is `value`.
	Value *float64
}

// NewCommandFlattenCommandsOptions creates CommandFlattenCommandsOptions with its required fields populated.
func NewCommandFlattenCommandsOptions(commands []osb.StoryboardCommand) CommandFlattenCommandsOptions {
	return CommandFlattenCommandsOptions{Commands: commands}
}

// `Generator.createCommandLoop`: build a command loop.
type CommandLoopCreateOptions struct {
	// How many times the loop repeats.
	Count int32
	// The command kinds to wrap (default: every top-level command).
	Kinds []osb.StoryboardCommandKind
	// The loop start time in milliseconds (default: the first wrapped command).
	StartTime *float64
}

// NewCommandLoopCreateOptions creates CommandLoopCreateOptions with its required fields populated.
func NewCommandLoopCreateOptions(count int32) CommandLoopCreateOptions {
	return CommandLoopCreateOptions{Count: count}
}

// Map scalar command values through a scale and offset transform.
type CommandMapCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The value offset.
	ValueOffset *float64
	// The value scale.
	ValueScale *float64
}

// NewCommandMapCommandsOptions creates CommandMapCommandsOptions with its required fields populated.
func NewCommandMapCommandsOptions(commands []osb.StoryboardCommand) CommandMapCommandsOptions {
	return CommandMapCommandsOptions{Commands: commands}
}

// Merge adjacent continuous commands of the same kind within a tolerance.
type CommandMergeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The merge tolerance.
	Tolerance *float64
}

// NewCommandMergeCommandsOptions creates CommandMergeCommandsOptions with its required fields populated.
func NewCommandMergeCommandsOptions(commands []osb.StoryboardCommand) CommandMergeCommandsOptions {
	return CommandMergeCommandsOptions{Commands: commands}
}

// `Generator.createCommandOffset`: build a command time offset.
type CommandOffsetCreateOptions struct {
	// The command kinds to shift (default: every command).
	Kinds []osb.StoryboardCommandKind
	// The offset in milliseconds.
	Offset float64
}

// NewCommandOffsetCreateOptions creates CommandOffsetCreateOptions with its required fields populated.
func NewCommandOffsetCreateOptions(offset float64) CommandOffsetCreateOptions {
	return CommandOffsetCreateOptions{Offset: offset}
}

// A request to build a parameter command (additive, flipH, flipV).
type CommandParameterCreateOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The command end time in milliseconds; defaults to `startTime`.
	EndTime *float64
	// The parameter to apply.
	Parameter osb.ParameterType
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandParameterCreateOptions creates CommandParameterCreateOptions with its required fields populated.
func NewCommandParameterCreateOptions(startTime float64, parameter osb.ParameterType) CommandParameterCreateOptions {
	return CommandParameterCreateOptions{StartTime: startTime, Parameter: parameter, EndTime: &startTime}
}

// Round command times and scalar values to the requested steps.
type CommandQuantizeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The time quantization step.
	TimeStep *float64
	// The value quantization step.
	ValueStep *float64
}

// NewCommandQuantizeCommandsOptions creates CommandQuantizeCommandsOptions with its required fields populated.
func NewCommandQuantizeCommandsOptions(commands []osb.StoryboardCommand) CommandQuantizeCommandsOptions {
	return CommandQuantizeCommandsOptions{Commands: commands}
}

// Add seeded jitter to command endpoint values within a range.
type CommandRandomizeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The randomization maximum.
	Max *float64
	// The randomization minimum.
	Min *float64
	// The deterministic randomization seed.
	Seed *int64
}

// NewCommandRandomizeCommandsOptions creates CommandRandomizeCommandsOptions with its required fields populated.
func NewCommandRandomizeCommandsOptions(commands []osb.StoryboardCommand) CommandRandomizeCommandsOptions {
	return CommandRandomizeCommandsOptions{Commands: commands}
}

// Remove commands matching the kind or time range.
type CommandRemoveCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandRemoveCommandsOptions creates CommandRemoveCommandsOptions with its required fields populated.
func NewCommandRemoveCommandsOptions(commands []osb.StoryboardCommand) CommandRemoveCommandsOptions {
	return CommandRemoveCommandsOptions{Commands: commands}
}

// A sprite command with typed endpoint values.
type CommandOptions struct {
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
	// The typed end value (scalar, point, color or parameter).
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime float64
	// The command kind.
	Kind osb.CommandRequestKind
	// The parameter kind for a `parameter` command.
	Parameter *osb.ParameterType
	// The typed start value (scalar, point, color or parameter).
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandOptions creates CommandOptions with its required fields populated.
func NewCommandOptions(kind osb.CommandRequestKind, startTime float64, endTime float64) CommandOptions {
	return CommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime}
}

// Reverse command order and values in time about a span.
type CommandReverseCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End float64
	// The range start.
	Start float64
}

// NewCommandReverseCommandsOptions creates CommandReverseCommandsOptions with its required fields populated.
func NewCommandReverseCommandsOptions(commands []osb.StoryboardCommand, start float64, end float64) CommandReverseCommandsOptions {
	return CommandReverseCommandsOptions{Commands: commands, Start: start, End: end}
}

// A request to build a scalar command (moveX, moveY, scale, rotate, fade).
type CommandScalarCreateOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The end field of CommandScalarCreateRequest.
	End *float64
	// The command end time in milliseconds; defaults to `startTime`.
	EndTime *float64
	// The start field of CommandScalarCreateRequest.
	Start float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandScalarCreateOptions creates CommandScalarCreateOptions with its required fields populated.
func NewCommandScalarCreateOptions(startTime float64, start float64) CommandScalarCreateOptions {
	return CommandScalarCreateOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Scale command times about an anchor by a factor.
type CommandScaleCommandsOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The input commands.
	Commands []osb.StoryboardCommand
	// The scaling factor.
	Factor float64
}

// NewCommandScaleCommandsOptions creates CommandScaleCommandsOptions with its required fields populated.
func NewCommandScaleCommandsOptions(commands []osb.StoryboardCommand, factor float64) CommandScaleCommandsOptions {
	return CommandScaleCommandsOptions{Commands: commands, Factor: factor}
}

// Select commands matching a kind and/or time range without mutating the input.
type CommandSelectCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandSelectCommandsOptions creates CommandSelectCommandsOptions with its required fields populated.
func NewCommandSelectCommandsOptions(commands []osb.StoryboardCommand) CommandSelectCommandsOptions {
	return CommandSelectCommandsOptions{Commands: commands}
}

// Set the easing function on every command in the set.
type CommandSetEasingOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
}

// NewCommandSetEasingOptions creates CommandSetEasingOptions with its required fields populated.
func NewCommandSetEasingOptions(commands []osb.StoryboardCommand, easing osb.EasingValue) CommandSetEasingOptions {
	return CommandSetEasingOptions{Commands: commands, Easing: easing}
}

// Shift every command's start and end time by a delta in milliseconds.
type CommandShiftCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The shift delta.
	Delta float64
}

// NewCommandShiftCommandsOptions creates CommandShiftCommandsOptions with its required fields populated.
func NewCommandShiftCommandsOptions(commands []osb.StoryboardCommand, delta float64) CommandShiftCommandsOptions {
	return CommandShiftCommandsOptions{Commands: commands, Delta: delta}
}

// Split commands spanning a time into two linear pieces.
type CommandSplitCommandsOptions struct {
	// The split time.
	At float64
	// The input commands.
	Commands []osb.StoryboardCommand
}

// NewCommandSplitCommandsOptions creates CommandSplitCommandsOptions with its required fields populated.
func NewCommandSplitCommandsOptions(commands []osb.StoryboardCommand, at float64) CommandSplitCommandsOptions {
	return CommandSplitCommandsOptions{Commands: commands, At: at}
}

// A request to build a vector command (move, scaleVec, anchor).
type CommandVectorCreateOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The end field of CommandVectorCreateRequest.
	End *osb.Vector2
	// The command end time in milliseconds; defaults to `startTime`.
	EndTime *float64
	// The start field of CommandVectorCreateRequest.
	Start osb.Vector2
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandVectorCreateOptions creates CommandVectorCreateOptions with its required fields populated.
func NewCommandVectorCreateOptions(startTime float64, start osb.Vector2) CommandVectorCreateOptions {
	return CommandVectorCreateOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// A control-point update request.
type ControlPointConfigureOptions struct {
	// Whether kiai time is active.
	IsKiai *bool
	// The point's start time in milliseconds.
	Time *float64
	// The default sample volume.
	Volume *float64
}

// A `ControlPoint` create request.
type ControlPointCreateOptions struct {
	// Beat duration in milliseconds.
	BeatDuration *float64
	// Beats per measure.
	BeatPerMeasure *int32
	// The custom sample-set index.
	CustomSampleSet *int32
	// The osu! effect flags bitfield.
	EffectFlags *int32
	// Whether kiai time is active.
	IsKiai *bool
	// Whether the first bar line is omitted.
	OmitFirstBarLine *bool
	// The sample set.
	SampleSet *osb.SampleSet
	// Slider velocity multiplier.
	SpeedMultiplier *float64
	// The point's start time in milliseconds.
	Time *float64
	// Whether this is a red line.
	TimingChange *bool
	// The default sample volume.
	Volume *float64
}

// Request to create the `3D Camera Tracker` Perspective effect.
type Create3DCameraTrackerOptions struct {
	// Auto-delete Points Across Time.
	AdvancedAutoDeletePoints *bool
	// Detailed Analysis.
	AdvancedDetailedAnalysis *bool
	// Hide Warning Banner.
	AdvancedHideWarningBanner *bool
	// Solve Lens Distortion.
	AdvancedLensDistortion *bool
	// Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan).
	AdvancedSolveMethod *int64
	// Undistort Footage.
	AdvancedUndistort *bool
	// Horizontal Angle of View [range 1..170].
	HorizontalAngleOfView *float64
	// Render Track Points.
	RenderTrackPoints *bool
	// Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View).
	ShotType *int64
	// Show Track Points (0: 2D Source, 1: 3D Solved).
	ShowTrackPoints *int64
	// Target Size [range 1..1000].
	TargetSize *float64
	// Track Point Size [range 0..1000].
	TrackPointSize *float64
}

// Request to create the `3D Channel Extract` 3D Channel effect.
type Create3DChannelExtractOptions struct {
	// Anti-alias.
	Antialias *bool
	// Black Point [range -1000000..1000000].
	BlackPoint *float64
	// 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID).
	Channel *int64
	// Clamp Output.
	ClampOutput *bool
	// Invert Depth Map.
	InvertDepthMap *bool
	// White Point [range -1000000..1000000].
	WhitePoint *float64
}

// Request to create the `3D Glasses` Perspective effect.
type Create3DGlassesOptions struct {
	// Balance [range 0..20].
	Balance *float64
	// Swap Left-Right.
	LeftRightSwap *bool
	// Left View.
	LeftView *int32
	// Right View.
	RightView *int32
	// Scene Convergence [range -1000..1000].
	SceneConvergence *float64
	// Units (0: Pixels, 1: % of Source).
	Units *int64
	// Vertical Alignment [range -1000..1000].
	VerticalAlignment *float64
	// 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference).
	View3d *int64
}

// Request to create the `3D Layer Instance` 3D Channel effect.
type Create3DLayerInstanceOptions struct {
	// Layer.
	Layer *int32
}

// Request to create the `3D Point Control` Expression Controls effect.
type Create3DPointControlOptions struct {
	// 3D Point.
	Point *osb.Vector3
}

// Request to create the `4-Color Gradient` Generate effect.
type Create4ColorGradientOptions struct {
	// Blend [range 1..10000].
	Blend *float64
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
	BlendingMode *int64
	// Jitter [range 0..500].
	Jitter *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Color 1.
	PositionsColorsColor1 *osb.Color4
	// Color 2.
	PositionsColorsColor2 *osb.Color4
	// Color 3.
	PositionsColorsColor3 *osb.Color4
	// Color 4.
	PositionsColorsColor4 *osb.Color4
	// Point 1.
	PositionsColorsPoint1 *osb.Vector2
	// Point 2.
	PositionsColorsPoint2 *osb.Vector2
	// Point 3.
	PositionsColorsPoint3 *osb.Vector2
	// Point 4.
	PositionsColorsPoint4 *osb.Vector2
}

// Request to create the `Add Grain` Noise & Grain effect.
type CreateAddGrainOptions struct {
	// Animate Smoothly.
	AnimationAnimateSmoothly *bool
	// Animation Speed [range 0..100].
	AnimationAnimationSpeed *float64
	// Random Seed [range 0..100000].
	AnimationRandomSeed *float64
	// Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
	ApplicationBlendingMode *int64
	// Blue Highlights [range 0..10].
	ApplicationChannelBalanceBlueHighlights *float64
	// Blue Midtones [range 0..10].
	ApplicationChannelBalanceBlueMidtones *float64
	// Blue Shadows [range 0..10].
	ApplicationChannelBalanceBlueShadows *float64
	// Green Highlights [range 0..10].
	ApplicationChannelBalanceGreenHighlights *float64
	// Green Midtones [range 0..10].
	ApplicationChannelBalanceGreenMidtones *float64
	// Green Shadows [range 0..10].
	ApplicationChannelBalanceGreenShadows *float64
	// Red Highlights [range 0..10].
	ApplicationChannelBalanceRedHighlights *float64
	// Red Midtones [range 0..10].
	ApplicationChannelBalanceRedMidtones *float64
	// Red Shadows [range 0..10].
	ApplicationChannelBalanceRedShadows *float64
	// Highlights [range 0..10].
	ApplicationHighlights *float64
	// Midpoint [range 0..1].
	ApplicationMidpoint *float64
	// Midtones [range 0..10].
	ApplicationMidtones *float64
	// Shadows [range 0..10].
	ApplicationShadows *float64
	// Amount [range 0..100].
	BlendWithOriginalAmount *float64
	// Blur Matte [range 0..1000].
	BlendWithOriginalBlurMatte *float64
	// Invert Match.
	BlendWithOriginalColorMatchingInvertMatch *bool
	// Match Color Using (0: RGB, 1: Hue, 2: Chroma).
	BlendWithOriginalColorMatchingMatchColorUsing *int64
	// Matching Color.
	BlendWithOriginalColorMatchingMatchingColor *osb.Color4
	// Matching Softness [range 0..100].
	BlendWithOriginalColorMatchingMatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	BlendWithOriginalColorMatchingMatchingTolerance *float64
	// Combine Match and Mask Using (0: Add, 1: Multiply).
	BlendWithOriginalCombineMatchAndMaskUsing *int64
	// If Mask Size Differs (0: Center, 1: Stretch to Fit).
	BlendWithOriginalMaskingLayerIfMaskSizeDiffers *int64
	// Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
	BlendWithOriginalMaskingLayerMaskingMode *int64
	// Mask Layer.
	BlendWithOriginalMaskingLayerMaskLayer *int32
	// Blue Balance [range 0..10].
	ColorBlueBalance *float64
	// Green Balance [range 0..10].
	ColorGreenBalance *float64
	// Monochromatic.
	ColorMonochromatic *bool
	// Red Balance [range 0..10].
	ColorRedBalance *float64
	// Saturation [range 0..10].
	ColorSaturation *float64
	// Tint Amount [range 0..1].
	ColorTintAmount *float64
	// Tint Color.
	ColorTintColor *osb.Color4
	// Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
	Preset *int64
	// Box Color.
	PreviewRegionBoxColor *osb.Color4
	// Center.
	PreviewRegionCenter *osb.Vector2
	// Height [range 1..10000].
	PreviewRegionHeight *float64
	// Show Box.
	PreviewRegionShowBox *bool
	// Width [range 1..10000].
	PreviewRegionWidth *float64
	// Aspect Ratio [range 0.05..20].
	TweakingAspectRatio *float64
	// Blue Intensity [range 0..10].
	TweakingChannelIntensitiesBlueIntensity *float64
	// Green Intensity [range 0..10].
	TweakingChannelIntensitiesGreenIntensity *float64
	// Red Intensity [range 0..10].
	TweakingChannelIntensitiesRedIntensity *float64
	// Blue Size [range 0..10].
	TweakingChannelSizeBlueSize *float64
	// Green Size [range 0..10].
	TweakingChannelSizeGreenSize *float64
	// Red Size [range 0..10].
	TweakingChannelSizeRedSize *float64
	// Intensity [range 0..100].
	TweakingIntensity *float64
	// Size [range 0.05..100].
	TweakingSize *float64
	// Softness [range 0..100].
	TweakingSoftness *float64
	// Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
	ViewingMode *int64
}

// Request to create the `Advanced Lightning` Generate effect.
type CreateAdvancedLightningOptions struct {
	// Alpha Obstacle [range -10..10].
	AlphaObstacle *float64
	// Composite On Original.
	CompositeOnOriginal *bool
	// Conductivity State [range 0..100000].
	ConductivityState *float64
	// Core Color.
	CoreSettingsCoreColor *osb.Color4
	// Core Opacity [range 0..100].
	CoreSettingsCoreOpacity *float64
	// Core Radius [range 0..100].
	CoreSettingsCoreRadius *float64
	// Decay [range 0..1].
	Decay *float64
	// Decay Main Core.
	DecayMainCore *bool
	// Direction.
	Direction *osb.Vector2
	// Complexity [range 1..12].
	ExpertSettingsComplexity *float64
	// Core Drain [range 0..100].
	ExpertSettingsCoreDrain *float64
	// Fork Strength [range 0..100].
	ExpertSettingsForkStrength *float64
	// Fork Variation [range 0..100].
	ExpertSettingsForkVariation *float64
	// Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
	ExpertSettingsFractalType *int64
	// Main Core Collision Only.
	ExpertSettingsMainCoreCollisionOnly *bool
	// Min Fork Distance [range 0..1000].
	ExpertSettingsMinForkDistance *float64
	// Termination Threshold [range 0..100].
	ExpertSettingsTerminationThreshold *float64
	// Forking [range 0..100].
	Forking *float64
	// Glow Color.
	GlowSettingsGlowColor *osb.Color4
	// Glow Opacity [range 0..100].
	GlowSettingsGlowOpacity *float64
	// Glow Radius [range 0..1000].
	GlowSettingsGlowRadius *float64
	// Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
	LightningType *int64
	// Origin.
	Origin *osb.Vector2
	// Turbulence [range 0..10].
	Turbulence *float64
}

// Request to create the `Advanced Spill Suppressor` Keying effect.
type CreateAdvancedSpillSuppressorOptions struct {
	// Method (0: Standard, 1: Ultra).
	Method *int64
	// Suppression [range 0..200].
	Suppression *float64
	// Desaturate [range 0..100].
	UltraSettingsDesaturate *float64
	// Key Color.
	UltraSettingsKeyColor *osb.Color4
	// Luma Correction [range 0..100].
	UltraSettingsLumaCorrection *float64
	// Spill Color Correction [range 0..100].
	UltraSettingsSpillColorCorrection *float64
	// Spill Range [range 0..100].
	UltraSettingsSpillRange *float64
	// Tolerance [range 0..100].
	UltraSettingsTolerance *float64
}

// Request to create the `Angle Control` Expression Controls effect.
type CreateAngleControlOptions struct {
	// Angle.
	Angle *float64
}

// Create an animation sprite.
type CreateAnimationOptions struct {
	// Delay between frames, in milliseconds.
	FrameDelay float64
	// The number of frames.
	Frames int32
	// The target layer name.
	Layer *string
	// How the animation loops.
	LoopType osb.OsbLoopType
	// The sprite anchor origin.
	Origin osb.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position.
	Position osb.Vector2
}

// NewCreateAnimationOptions creates CreateAnimationOptions with its required fields populated.
func NewCreateAnimationOptions(path string, frames int32, frameDelay float64, loopType osb.OsbLoopType, origin osb.OsbOrigin, position osb.Vector2) CreateAnimationOptions {
	return CreateAnimationOptions{Path: path, Frames: frames, FrameDelay: frameDelay, LoopType: loopType, Origin: origin, Position: position}
}

// Request to create the `Apply Color LUT` Utility effect.
type CreateApplyColorLUTOptions struct {
	// LUT.
	Lut *string
}

// Request to create the `Arithmetic` Channel effect.
type CreateArithmeticOptions struct {
	// Blue Value [range 0..255].
	BlueValue *float64
	// Clip Result Values.
	Clip *bool
	// Green Value [range 0..255].
	GreenValue *float64
	// Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen).
	Operator *int64
	// Red Value [range 0..255].
	RedValue *float64
}

// Request to create the `Audio Spectrum` Generate effect.
type CreateAudioSpectrumOptions struct {
	// Audio Duration (milliseconds) [range 1..30000].
	AudioDuration *float64
	// Audio Layer.
	AudioLayer *int32
	// Audio Offset (milliseconds) [range -30000..30000].
	AudioOffset *float64
	// Blend Overlapping Colors.
	BlendOverlappingColors *bool
	// Color Symmetry.
	ColorSymmetry *bool
	// Composite On Original.
	CompositeOnOriginal *bool
	// Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
	DisplayOptions *int64
	// Duration Averaging.
	DurationAveraging *bool
	// Dynamic Hue Phase.
	DynamicHuePhase *bool
	// End Frequency [range 1..20000].
	EndFrequency *float64
	// End Point.
	EndPoint *osb.Vector2
	// Frequency bands [range 1..4096].
	FrequencyBands *float64
	// Hue Interpolation.
	HueInterpolation *float64
	// Inside Color.
	InsideColor *osb.Color4
	// Maximum Height [range 0..10000].
	MaximumHeight *float64
	// Outside Color.
	OutsideColor *osb.Color4
	// Path.
	Path *float64
	// Side Options (0: Side A, 1: Side B, 2: Side A & B).
	SideOptions *int64
	// Softness [range 0..100].
	Softness *float64
	// Start Frequency [range 1..20000].
	StartFrequency *float64
	// Start Point.
	StartPoint *osb.Vector2
	// Thickness [range 0..1000].
	Thickness *float64
	// Use Polar Path.
	UsePolarPath *bool
}

// Request to create the `Audio Waveform` Generate effect.
type CreateAudioWaveformOptions struct {
	// Audio Duration (milliseconds) [range 1..30000].
	AudioDuration *float64
	// Audio Layer.
	AudioLayer *int32
	// Audio Offset (milliseconds) [range -30000..30000].
	AudioOffset *float64
	// Composite On Original.
	CompositeOnOriginal *bool
	// Displayed Samples [range 2..4096].
	DisplayedSamples *float64
	// Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
	DisplayOptions *int64
	// End Point.
	EndPoint *osb.Vector2
	// Inside Color.
	InsideColor *osb.Color4
	// Maximum Height [range 0..10000].
	MaximumHeight *float64
	// Outside Color.
	OutsideColor *osb.Color4
	// Path.
	Path *float64
	// Random Seed (Analog) [range 1..10000].
	RandomSeed *float64
	// Softness [range 0..100].
	Softness *float64
	// Start Point.
	StartPoint *osb.Vector2
	// Thickness [range 0..1000].
	Thickness *float64
	// Use Polar Path.
	UsePolarPath *bool
	// Waveform Options (0: Mono, 1: Left, 2: Right).
	WaveformOptions *int64
}

// Request to create the `Auto Color` Color Correction effect.
type CreateAutoColorOptions struct {
	// Black Clip [range 0..49].
	BlackClip *float64
	// Blend With Original [range 0..100].
	Blend *float64
	// Scene Detect.
	SceneDetect *bool
	// Snap Neutral Midtones.
	SnapNeutralMidtones *bool
	// Temporal Smoothing (seconds) [range 0..4].
	TemporalSmoothing *float64
	// White Clip [range 0..49].
	WhiteClip *float64
}

// Request to create the `Auto Contrast` Color Correction effect.
type CreateAutoContrastOptions struct {
	// Black Clip [range 0..49].
	BlackClip *float64
	// Blend With Original [range 0..100].
	Blend *float64
	// Scene Detect.
	SceneDetect *bool
	// Temporal Smoothing (seconds) [range 0..4].
	TemporalSmoothing *float64
	// White Clip [range 0..49].
	WhiteClip *float64
}

// Request to create the `Auto Levels` Color Correction effect.
type CreateAutoLevelsOptions struct {
	// Black Clip [range 0..49].
	BlackClip *float64
	// Blend With Original [range 0..100].
	Blend *float64
	// Scene Detect.
	SceneDetect *bool
	// Temporal Smoothing (seconds) [range 0..4].
	TemporalSmoothing *float64
	// White Clip [range 0..49].
	WhiteClip *float64
}

// Request to create the `Backwards` Audio effect.
type CreateBackwardsOptions struct {
	// Swap Channels.
	SwapChannels *bool
}

// Request to create the `Ball Grid` Simulation effect.
type CreateBallGridOptions struct {
	// Ball Size [range 0..400].
	BallSize *float64
	// Coloring (0: Crisp, 1: Medium, 2: Smooth).
	Coloring *int64
	// Displace [range -1000..1000].
	Displace *float64
	// Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize).
	DisplaceProperty *int64
	// Grid Spacing [range 1..200].
	GridSpacing *float64
	// Rotation.
	Rotation *float64
	// Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).
	RotationAxis *int64
	// Scatter [range 0..2000].
	Scatter *float64
	// Scatter Motion.
	ScatterMotion *float64
	// Shading [range -100..100].
	Shading *float64
	// Twist Angle.
	TwistAngle *float64
	// Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).
	TwistProperty *int64
}

// Request to create the `Basic 3D` Obsolete effect.
type CreateBasic3DOptions struct {
	// Distance to Image [range -1000..30000].
	DistanceToImage *float64
	// Draw Preview Wireframe.
	PreviewDrawPreviewWireframe *bool
	// Specular Highlight.
	SpecularHighlight *bool
	// Swivel.
	Swivel *float64
	// Tilt.
	Tilt *float64
}

// Request to create the `Basic Text` Obsolete effect.
type CreateBasicTextOptions struct {
	// Alignment (0: Left, 1: Center, 2: Right).
	Alignment *int64
	// Composite On Original.
	CompositeOnOriginal *bool
	// Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
	FillAndStrokeDisplayOptions *int64
	// Fill Color.
	FillAndStrokeFillColor *osb.Color4
	// Stroke Color.
	FillAndStrokeStrokeColor *osb.Color4
	// Stroke Width [range 0..50].
	FillAndStrokeStrokeWidth *float64
	// Line Spacing [range 0..1000].
	LineSpacing *float64
	// Position.
	Position *osb.Vector2
	// Size [range 0..512].
	Size *float64
	// Text.
	Text *string
	// Tracking [range -100..100].
	Tracking *float64
}

// Request to create the `Bass & Treble` Audio effect.
type CreateBassTrebleOptions struct {
	// Bass [range -100..100].
	Bass *float64
	// Treble [range -100..100].
	Treble *float64
}

// Request to create the `Beam` Generate effect.
type CreateBeamOptions struct {
	// Composite On Original.
	CompositeOnOriginal *bool
	// Ending Point.
	EndPoint *osb.Vector2
	// Ending Thickness [range 0..4000].
	EndThickness *float64
	// Inside Color.
	InsideColor *osb.Color4
	// Length [range 0..100].
	Length *float64
	// Outside Color.
	OutsideColor *osb.Color4
	// 3D Perspective.
	Perspective3d *bool
	// Softness [range 0..100].
	Softness *float64
	// Starting Point.
	StartPoint *osb.Vector2
	// Starting Thickness [range 0..4000].
	StartThickness *float64
	// Time [range 0..100].
	Time *float64
}

// Request to create the `Bevel Alpha` Perspective effect.
type CreateBevelAlphaOptions struct {
	// Edge Thickness [range 0..200].
	EdgeThickness *float64
	// Light Angle.
	LightAngle *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Intensity [range 0..1].
	LightIntensity *float64
}

// Request to create the `Bevel Edges` Perspective effect.
type CreateBevelEdgesOptions struct {
	// Edge Thickness [range 0..0.5].
	EdgeThickness *float64
	// Light Angle.
	LightAngle *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Intensity [range 0..1].
	LightIntensity *float64
}

// Request to create the `Bezier Warp` Distort effect.
type CreateBezierWarpOptions struct {
	// Bottom Left Tangent.
	BottomLeftTangent *osb.Vector2
	// Bottom Right Tangent.
	BottomRightTangent *osb.Vector2
	// Bottom Right Vertex.
	BottomRightVertex *osb.Vector2
	// Left Bottom Tangent.
	LeftBottomTangent *osb.Vector2
	// Left Bottom Vertex.
	LeftBottomVertex *osb.Vector2
	// Left Top Tangent.
	LeftTopTangent *osb.Vector2
	// Quality [range 1..10].
	Quality *float64
	// Right Bottom Tangent.
	RightBottomTangent *osb.Vector2
	// Right Top Tangent.
	RightTopTangent *osb.Vector2
	// Right Top Vertex.
	RightTopVertex *osb.Vector2
	// Top Left Tangent.
	TopLeftTangent *osb.Vector2
	// Top Left Vertex.
	TopLeftVertex *osb.Vector2
	// Top Right Tangent.
	TopRightTangent *osb.Vector2
}

// Request to create the `Bilateral Blur` Blur & Sharpen effect.
type CreateBilateralBlurOptions struct {
	// Colorize.
	Colorize *bool
	// Radius [range 0..200].
	Radius *float64
	// Threshold [range 0..100].
	Threshold *float64
}

// Request to create the `Black & White` Color Correction effect.
type CreateBlackWhiteOptions struct {
	// Blues [range -200..300].
	Blues *float64
	// Cyans [range -200..300].
	Cyans *float64
	// Greens [range -200..300].
	Greens *float64
	// Magentas [range -200..300].
	Magentas *float64
	// Reds [range -200..300].
	Reds *float64
	// Tint.
	Tint *bool
	// Tint Color.
	TintColor *osb.Color4
	// Yellows [range -200..300].
	Yellows *float64
}

// Request to create the `Blend` Channel effect.
type CreateBlendOptions struct {
	// Blend With Layer.
	BlendWithLayer *int32
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
	IfLayerSizesDiffer *int64
	// Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only).
	Mode *int64
}

// Request to create the `Block Dissolve` Transition effect.
type CreateBlockDissolveOptions struct {
	// Block Height [range 1..4000].
	BlockHeight *float64
	// Block Width [range 1..4000].
	BlockWidth *float64
	// Transition Completion [range 0..100].
	Completion *float64
	// Feather [range 0..400].
	Feather *float64
	// Soft Edges (Best Quality).
	SoftEdges *bool
}

// Request to create the `Block Reveal` Stylize effect.
type CreateBlockRevealOptions struct {
	// Bilinear.
	Bilinear *bool
	// Completion [range 0..100].
	Completion *float64
	// Scanlines.
	Scanlines *bool
	// Scans [range 1..32].
	Scans *float64
	// Smoothing.
	Smoothing *bool
	// Start Cleared.
	StartCleared *bool
}

// Request to create the `Brightness & Contrast` Color Correction effect.
type CreateBrightnessContrastOptions struct {
	// Brightness [range -150..150].
	Brightness *float64
	// Contrast [range -100..100].
	Contrast *float64
	// Use Legacy.
	UseLegacy *bool
}

// Request to create the `Broadcast Colors` Color Correction effect.
type CreateBroadcastColorsOptions struct {
	// How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
	HowToMakeSafe *int64
	// Broadcast Locale (0: NTSC, 1: PAL).
	Locale *int64
	// Maximum Signal Amplitude (IRE) [range 90..120].
	MaxSignal *float64
}

// Request to create the `Brush Strokes` Stylize effect.
type CreateBrushStrokesOptions struct {
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// Brush Size [range 0..5].
	BrushSize *float64
	// Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black).
	PaintSurface *int64
	// Stroke Angle.
	StrokeAngle *float64
	// Stroke Density [range 0..2].
	StrokeDensity *float64
	// Stroke Length [range 0..40].
	StrokeLength *float64
	// Stroke Randomness [range 0..2].
	StrokeRandomness *float64
}

// Request to create the `Bubbles` Simulation effect.
type CreateBubblesOptions struct {
	// Bubble Amount [range 0..10000].
	BubbleAmount *float64
	// Bubble Size [range 0..20].
	BubbleSize *float64
	// Bubble Speed [range -10..10].
	BubbleSpeed *float64
	// Reflection Type (0: Liquid, 1: Metal).
	ReflectionType *int64
	// Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).
	ShadingType *int64
	// Wobble Amplitude [range 0..500].
	WobbleAmplitude *float64
	// Wobble Frequency [range 0..50].
	WobbleFrequency *float64
}

// Request to create the `Bulge` Distort effect.
type CreateBulgeOptions struct {
	// Antialiasing (Best Qual Only) (0: Low, 1: High).
	Antialiasing *int64
	// Bulge Center.
	Center *osb.Vector2
	// Bulge Height [range -4..4].
	Height *float64
	// Horizontal Radius [range 0..4000].
	Hradius *float64
	// Pin All Edges.
	PinAllEdges *bool
	// Taper Radius [range 0..100].
	TaperRadius *float64
	// Vertical Radius [range 0..4000].
	Vradius *float64
}

// Request to create the `Calculations` Channel effect.
type CreateCalculationsOptions struct {
	// Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity).
	BlendingMode *int64
	// Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
	InputChannel *int64
	// Invert Input.
	InvertInput *bool
	// Invert Second Layer.
	InvertSecondLayer *bool
	// Preserve Transparency.
	PreserveTransparency *bool
	// Second Layer.
	SecondLayer *int32
	// Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).
	SecondLayerChannel *int64
	// Second Layer Opacity [range 0..100].
	SecondLayerOpacity *float64
	// Stretch Second Layer to Fit.
	StretchSecondLayerToFit *bool
}

// Request to create the `Camera Lens Blur` Blur & Sharpen effect.
type CreateCameraLensBlurOptions struct {
	// Blur Focal Distance [range 0..255].
	BlurMapBlurFocalDistance *float64
	// Layer.
	BlurMapBlurMapLayer *int32
	// Channel (0: Luminance, 1: Alpha, 2: Color).
	BlurMapChannel *int64
	// Invert Blur Map.
	BlurMapInvertBlurMap *bool
	// Placement (0: Center, 1: Stretch).
	BlurMapPlacement *int64
	// Blur Radius [range 0..500].
	BlurRadius *float64
	// Saturation [range 0..100].
	HighlightHighlightSaturation *float64
	// Gain [range 0..100].
	HighlightSpecularBrightness *float64
	// Threshold [range 0..255].
	HighlightSpecularThreshold *float64
	// Diffraction Fringe [range 0..500].
	IrisPropertiesDiffractionFringe *float64
	// Aspect Ratio [range 0.01..100].
	IrisPropertiesIrisAspectRatio *float64
	// Rotation.
	IrisPropertiesIrisRotation *float64
	// Roundness [range 0..100].
	IrisPropertiesIrisRoundness *float64
	// Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle).
	IrisPropertiesIrisShape *int64
	// Repeat Edge Pixels.
	RepeatEdge *bool
	// Use Linear Working Space.
	UseLinear *bool
}

// Request to create the `Camera-Shake Deblur` Blur & Sharpen effect.
type CreateCameraShakeDeblurOptions struct {
	// Blur Duration [range 1..10].
	BlurDuration *float64
	// Deblur Method (0: High Quality (slower), 1: Standard).
	DeblurMethod *int64
	// Patch Size [range 8..256].
	PatchSize *float64
	// Search Range [range 0..64].
	SearchRange *float64
	// Shake Sensitivity [range 0..100].
	ShakeSensitivity *float64
	// Show Blurry Frames.
	ShowBlurryFrames *bool
	// Strength [range 100..200].
	Strength *float64
	// Threshold [range 0..500].
	Threshold *float64
}

// Request to create the `Card Dance` Simulation effect.
type CreateCardDanceOptions struct {
	// Back Layer.
	BackLayer *int32
	// Z Position [range 0.05..10].
	CameraPositionCameraZ *float64
	// Focal Length [range 1..500].
	CameraPositionFocalLength *float64
	// Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
	CameraPositionTransformOrder *int64
	// X Rotation.
	CameraPositionXRotation *float64
	// X, Y Position.
	CameraPositionXyPosition *osb.Vector2
	// Y Rotation.
	CameraPositionYRotation *float64
	// Z Rotation.
	CameraPositionZRotation *float64
	// Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
	CameraSystem *int64
	// Columns [range 1..1000].
	Columns *float64
	// Auto Focal Length.
	CornerPinsAutoFocalLength *bool
	// Focal Length [range 1..500].
	CornerPinsFocalLength *float64
	// Lower Left Corner.
	CornerPinsLowerLeftCorner *osb.Vector2
	// Lower Right Corner.
	CornerPinsLowerRightCorner *osb.Vector2
	// Upper Left Corner.
	CornerPinsUpperLeftCorner *osb.Vector2
	// Upper Right Corner.
	CornerPinsUpperRightCorner *osb.Vector2
	// Gradient Layer 1.
	GradientLayer1 *int32
	// Gradient Layer 2.
	GradientLayer2 *int32
	// Ambient Light [range 0..2].
	LightingAmbientLight *float64
	// Light Color.
	LightingLightColor *osb.Color4
	// Light Depth [range -10..10].
	LightingLightDepth *float64
	// Light Intensity [range 0..4].
	LightingLightIntensity *float64
	// Light Position.
	LightingLightPosition *osb.Vector2
	// Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
	LightingLightType *int64
	// Diffuse Reflection [range 0..2].
	MaterialDiffuse *float64
	// Highlight Sharpness [range 1..100].
	MaterialHighlightSharpness *float64
	// Specular Reflection [range 0..2].
	MaterialSpecular *float64
	// Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).
	RotationOrder *int64
	// Rows [range 1..1000].
	Rows *float64
	// Rows & Columns (0: Independent, 1: Columns Follows Rows).
	RowsColumns *int64
	// Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).
	TransformationOrder *int64
	// Multiplier [range -100..100].
	XPositionXPosMultiplier *float64
	// Offset [range -100..100].
	XPositionXPosOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	XPositionXPosSource *int64
	// Multiplier [range -3600..3600].
	XRotationXRotMultiplier *float64
	// Offset [range -3600..3600].
	XRotationXRotOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	XRotationXRotSource *int64
	// Multiplier [range -100..100].
	XScaleXScaleMultiplier *float64
	// Offset [range -100..100].
	XScaleXScaleOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	XScaleXScaleSource *int64
	// Multiplier [range -100..100].
	YPositionYPosMultiplier *float64
	// Offset [range -100..100].
	YPositionYPosOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	YPositionYPosSource *int64
	// Multiplier [range -3600..3600].
	YRotationYRotMultiplier *float64
	// Offset [range -3600..3600].
	YRotationYRotOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	YRotationYRotSource *int64
	// Multiplier [range -100..100].
	YScaleYScaleMultiplier *float64
	// Offset [range -100..100].
	YScaleYScaleOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	YScaleYScaleSource *int64
	// Multiplier [range -100..100].
	ZPositionZPosMultiplier *float64
	// Offset [range -100..100].
	ZPositionZPosOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	ZPositionZPosSource *int64
	// Multiplier [range -3600..3600].
	ZRotationZRotMultiplier *float64
	// Offset [range -3600..3600].
	ZRotationZRotOffset *float64
	// Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).
	ZRotationZRotSource *int64
}

// Request to create the `Card Wipe` Transition effect.
type CreateCardWipeOptions struct {
	// Back Layer.
	BackLayer *int32
	// Z Position [range 0.05..10].
	CameraPositionCameraZ *float64
	// Focal Length [range 1..500].
	CameraPositionFocalLength *float64
	// Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
	CameraPositionTransformOrder *int64
	// X Rotation.
	CameraPositionXRotation *float64
	// X, Y Position.
	CameraPositionXyPosition *osb.Vector2
	// Y Rotation.
	CameraPositionYRotation *float64
	// Z Rotation.
	CameraPositionZRotation *float64
	// Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
	CameraSystem *int64
	// Card Scale [range 0.01..10].
	CardScale *float64
	// Columns [range 1..1000].
	Columns *float64
	// Transition Completion [range 0..100].
	Completion *float64
	// Auto Focal Length.
	CornerPinsAutoFocalLength *bool
	// Focal Length [range 1..500].
	CornerPinsFocalLength *float64
	// Lower Left Corner.
	CornerPinsLowerLeftCorner *osb.Vector2
	// Lower Right Corner.
	CornerPinsLowerRightCorner *osb.Vector2
	// Upper Left Corner.
	CornerPinsUpperLeftCorner *osb.Vector2
	// Upper Right Corner.
	CornerPinsUpperRightCorner *osb.Vector2
	// Flip Axis (0: X, 1: Y, 2: Random).
	FlipAxis *int64
	// Flip Direction (0: Positive, 1: Negative, 2: Random).
	FlipDirection *int64
	// Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).
	FlipOrder *int64
	// Gradient Layer.
	GradientLayer *int32
	// Ambient Light [range 0..2].
	LightingAmbientLight *float64
	// Light Color.
	LightingLightColor *osb.Color4
	// Light Depth [range -10..10].
	LightingLightDepth *float64
	// Light Intensity [range 0..4].
	LightingLightIntensity *float64
	// Light Position.
	LightingLightPosition *osb.Vector2
	// Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
	LightingLightType *int64
	// Diffuse Reflection [range 0..2].
	MaterialDiffuse *float64
	// Highlight Sharpness [range 1..100].
	MaterialHighlightSharpness *float64
	// Specular Reflection [range 0..2].
	MaterialSpecular *float64
	// Jitter Speed [range 0..100].
	PositionJitterJitterSpeed *float64
	// X Jitter Amount [range 0..100].
	PositionJitterXJitterAmount *float64
	// Y Jitter Amount [range 0..100].
	PositionJitterYJitterAmount *float64
	// Y Jitter Speed [range 0..100].
	PositionJitterYJitterSpeed *float64
	// Z Jitter Amount [range 0..100].
	PositionJitterZJitterAmount *float64
	// Z Jitter Speed [range 0..100].
	PositionJitterZJitterSpeed *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Rot Jitter Speed [range 0..100].
	RotationJitterRotJitterSpeed *float64
	// X Rot Jitter Amount [range 0..360].
	RotationJitterXRotJitterAmount *float64
	// Y Rot Jitter Amount [range 0..360].
	RotationJitterYRotJitterAmount *float64
	// Y Rot Jitter Speed [range 0..100].
	RotationJitterYRotJitterSpeed *float64
	// Z Rot Jitter Amount [range 0..360].
	RotationJitterZRotJitterAmount *float64
	// Z Rot Jitter Speed [range 0..100].
	RotationJitterZRotJitterSpeed *float64
	// Rows [range 1..1000].
	Rows *float64
	// Rows & Columns (0: Independent, 1: Columns Follows Rows).
	RowsAndColumns *int64
	// Timing Randomness [range 0..1].
	TimingRandomness *float64
	// Transition Width [range 1..100].
	TransitionWidth *float64
}

// Request to create the `Cartoon` Stylize effect.
type CreateCartoonOptions struct {
	// Edge Black Level [range 0..100].
	AdvancedEdgeBlackLevel *float64
	// Edge Contrast [range 0..1].
	AdvancedEdgeContrast *float64
	// Edge Enhancement [range -100..100].
	AdvancedEdgeEnhancement *float64
	// Detail Radius [range 0..50].
	DetailRadius *float64
	// Detail Threshold [range 0..100].
	DetailThreshold *float64
	// Opacity [range 0..100].
	EdgeEdgeOpacity *float64
	// Softness [range 0..100].
	EdgeEdgeSoftness *float64
	// Threshold [range 0..5].
	EdgeEdgeThreshold *float64
	// Width [range 0..10].
	EdgeEdgeWidth *float64
	// Shading Smoothness [range 0..100].
	FillShadingSmoothness *float64
	// Shading Steps [range 1..64].
	FillShadingSteps *float64
	// Render (0: Fill, 1: Edges, 2: Fill & Edges).
	Render *int64
}

// Request to create the `Caustics` Simulation effect.
type CreateCausticsOptions struct {
	// Blur [range 0..100].
	BottomBlur *float64
	// Bottom.
	BottomBottom *int32
	// If Layer Size Differs (0: Center, 1: Stretch to Fit).
	BottomBottomSizeDiffers *int64
	// Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
	BottomRepeatMode *int64
	// Scaling [range 0.01..10].
	BottomScaling *float64
	// Ambient Light [range 0..2].
	LightingAmbientLight *float64
	// Light Color.
	LightingLightColor *osb.Color4
	// Light Height [range 0..10].
	LightingLightHeight *float64
	// Light Intensity [range 0..4].
	LightingLightIntensity *float64
	// Light Position.
	LightingLightPosition *osb.Vector2
	// Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
	LightingLightType *int64
	// Diffuse Reflection [range 0..2].
	MaterialDiffuse *float64
	// Highlight Sharpness [range 1..100].
	MaterialHighlightSharpness *float64
	// Specular Reflection [range 0..2].
	MaterialSpecular *float64
	// Convergence [range 0..1].
	SkyConvergence *float64
	// Intensity [range 0..1].
	SkyIntensity *float64
	// Repeat Mode (0: Once, 1: Tiled, 2: Reflected).
	SkyRepeatMode *int64
	// Scaling [range 0.01..10].
	SkyScaling *float64
	// Sky.
	SkySky *int32
	// If Layer Size Differs (0: Center, 1: Stretch to Fit).
	SkySkySizeDiffers *int64
	// Caustics Strength [range 0..1].
	WaterCausticsStrength *float64
	// Refractive Index [range 1..3].
	WaterRefractiveIndex *float64
	// Smoothing [range 0..100].
	WaterSmoothing *float64
	// Surface Color.
	WaterSurfaceColor *osb.Color4
	// Surface Opacity [range 0..1].
	WaterSurfaceOpacity *float64
	// Water Depth [range 0..1].
	WaterWaterDepth *float64
	// Water Surface.
	WaterWaterSurface *int32
	// Wave Height [range -1..1].
	WaterWaveHeight *float64
}

// Request to create the `Cell Pattern` Generate effect.
type CreateCellPatternOptions struct {
	// Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
	CellPattern *int64
	// Contrast [range 0..10000].
	Contrast *float64
	// Disperse [range 0..1.5].
	Disperse *float64
	// Evolution.
	Evolution *float64
	// Cycle (in Revolutions) [range 1..1000].
	EvolutionOptionsCycle *float64
	// Cycle Evolution.
	EvolutionOptionsCycleEvolution *bool
	// Random Seed [range 0..100000].
	EvolutionOptionsRandomSeed *float64
	// Invert.
	Invert *bool
	// Offset.
	Offset *osb.Vector2
	// Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
	Overflow *int64
	// Size [range 2..4000].
	Size *float64
	// Cells Horizontal [range 1..1000].
	TilingOptionsCellsHorizontal *float64
	// Cells Vertical [range 1..1000].
	TilingOptionsCellsVertical *float64
	// Enable Tiling.
	TilingOptionsEnableTiling *bool
}

// Request to create the `Change Color` Color Correction effect.
type CreateChangeColorOptions struct {
	// Color To Change.
	ColorToChange *osb.Color4
	// Hue Transform [range -1800..1800].
	HueTransform *float64
	// Invert Color Correction Mask.
	InvertColorCorrectionMask *bool
	// Lightness Transform [range -100..100].
	LightnessTransform *float64
	// Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
	MatchColors *int64
	// Matching Softness [range 0..100].
	MatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	MatchingTolerance *float64
	// Saturation Transform [range -100..100].
	SaturationTransform *float64
	// View (0: Corrected Layer, 1: Color Correction Mask).
	View *int64
}

// Request to create the `Change to Color` Color Correction effect.
type CreateChangeToColorOptions struct {
	// Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
	Change *int64
	// Change By (0: Setting To Color, 1: Transforming To Color).
	ChangeBy *int64
	// From.
	From *osb.Color4
	// Softness [range 0..100].
	Softness *float64
	// To.
	To *osb.Color4
	// Hue [range 0..100].
	ToleranceGroupHue *float64
	// Lightness [range 0..100].
	ToleranceGroupLightness *float64
	// Saturation [range 0..100].
	ToleranceGroupSaturation *float64
	// View Correction Matte.
	ViewCorrectionMatte *bool
}

// Request to create the `Channel Blur` Blur & Sharpen effect.
type CreateChannelBlurOptions struct {
	// Alpha Blurriness [range 0..3000].
	AlphaBlurriness *float64
	// Blue Blurriness [range 0..3000].
	BlueBlurriness *float64
	// Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
	Dimensions *int64
	// Green Blurriness [range 0..3000].
	GreenBlurriness *float64
	// Red Blurriness [range 0..3000].
	RedBlurriness *float64
	// Repeat Edge Pixels.
	RepeatEdge *bool
}

// Request to create the `Channel Combiner` Channel effect.
type CreateChannelCombinerOptions struct {
	// From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB).
	From *int64
	// Invert.
	Invert *bool
	// Solid Alpha.
	SolidAlpha *bool
	// Source Layer.
	SourceLayer *int32
	// To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).
	To *int64
	// Use 2nd Layer.
	UseSecondLayer *bool
}

// Request to create the `Channel Mixer` Color Correction effect.
type CreateChannelMixerOptions struct {
	// Blue-Blue [range -200..200].
	Bb *float64
	// Blue-Const [range -200..200].
	Bc *float64
	// Blue-Green [range -200..200].
	Bg *float64
	// Blue-Red [range -200..200].
	Br *float64
	// Green-Blue [range -200..200].
	Gb *float64
	// Green-Const [range -200..200].
	Gc *float64
	// Green-Green [range -200..200].
	Gg *float64
	// Green-Red [range -200..200].
	Gr *float64
	// Monochrome.
	Monochrome *bool
	// Red-Blue [range -200..200].
	Rb *float64
	// Red-Const [range -200..200].
	Rc *float64
	// Red-Green [range -200..200].
	Rg *float64
	// Red-Red [range -200..200].
	Rr *float64
}

// Request to create the `Channel Offset` Color Correction effect.
type CreateChannelOffsetOptions struct {
	// Blue Phase.
	BluePhase *float64
	// Green Phase.
	GreenPhase *float64
	// Overflow (0: Wrap, 1: Solarize, 2: Polarize).
	Overflow *int64
	// Red Phase.
	RedPhase *float64
}

// Request to create the `Channel Threshold` Stylize effect.
type CreateChannelThresholdOptions struct {
	// Blend w. Original [range 0..100].
	Blend *float64
	// Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha).
	Channel *int64
	// Invert.
	Invert *bool
	// Threshold [range 0..255].
	Threshold *float64
}

// Request to create the `Checkbox Control` Expression Controls effect.
type CreateCheckboxControlOptions struct {
	// Checkbox.
	Checkbox *bool
}

// Request to create the `Checkerboard` Generate effect.
type CreateCheckerboardOptions struct {
	// Anchor.
	Anchor *osb.Vector2
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
	BlendingMode *int64
	// Color.
	Color *osb.Color4
	// Corner.
	Corner *osb.Vector2
	// Height [range 0..1000].
	FeatherFeatherHeight *float64
	// Width [range 0..1000].
	FeatherFeatherWidth *float64
	// Height [range 1..4000].
	Height *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
	SizeFrom *int64
	// Width [range 1..4000].
	Width *float64
}

// Request to create the `Cineon Converter` Utility effect.
type CreateCineonConverterOptions struct {
	// Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
	ConversionType *int64
	// Gamma [range 0.05..5].
	Gamma *float64
	// Highlight Rolloff [range 0..100].
	HighlightRolloff *float64
	// Internal Black Point [range -1..2].
	InternalBlackPoint *float64
	// Internal White Point [range -1..2].
	InternalWhitePoint *float64
	// 10 Bit Black Point [range 0..1023].
	TenBitBlackPoint *float64
	// 10 Bit White Point [range 0..1023].
	TenBitWhitePoint *float64
}

// Request to create the `Circle` Generate effect.
type CreateCircleOptions struct {
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
	BlendingMode *int64
	// Center.
	Center *osb.Vector2
	// Color.
	Color *osb.Color4
	// Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
	Edge *int64
	// Edge Radius [range 0..4000].
	EdgeRadius *float64
	// Feather Outer Edge [range 0..1000].
	FeatherFeather *float64
	// Feather Inner Edge [range 0..1000].
	FeatherFeatherInner *float64
	// Invert Circle.
	Invert *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Radius [range 0..4000].
	Radius *float64
	// Thickness [range 0..4000].
	Thickness *float64
}

// Request to create the `Color Balance (HLS)` Color Correction effect.
type CreateColorBalanceHLSOptions struct {
	// Hue.
	Hue *float64
	// Lightness [range -100..100].
	Lightness *float64
	// Saturation [range -100..100].
	Saturation *float64
}

// Request to create the `Color Balance` Color Correction effect.
type CreateColorBalanceOptions struct {
	// Highlight Blue Balance [range -100..100].
	HiBlue *float64
	// Highlight Green Balance [range -100..100].
	HiGreen *float64
	// Highlight Red Balance [range -100..100].
	HiRed *float64
	// Midtone Blue Balance [range -100..100].
	MidBlue *float64
	// Midtone Green Balance [range -100..100].
	MidGreen *float64
	// Midtone Red Balance [range -100..100].
	MidRed *float64
	// Preserve Luminosity.
	PreserveLuminosity *bool
	// Shadow Blue Balance [range -100..100].
	ShadowBlue *float64
	// Shadow Green Balance [range -100..100].
	ShadowGreen *float64
	// Shadow Red Balance [range -100..100].
	ShadowRed *float64
}

// Request to create the `Color Control` Expression Controls effect.
type CreateColorControlOptions struct {
	// Color.
	Color *osb.Color4
}

// Request to create the `Color Difference Key` Keying effect.
type CreateColorDifferenceKeyOptions struct {
	// Matte In Black [range 0..255].
	BlackLevel *float64
	// Color Matching Accuracy (0: Faster, 1: More Accurate).
	ColorMatchingAccuracy *int64
	// Matte Gamma [range 0.01..10].
	Gamma *float64
	// Key Color.
	KeyColor *osb.Color4
	// Partial A Gamma [range 0.01..10].
	PartialAGamma *float64
	// Partial A In Black [range 0..255].
	PartialAInBlack *float64
	// Partial A In White [range 0..255].
	PartialAInWhite *float64
	// Partial A Out Black [range 0..255].
	PartialAOutBlack *float64
	// Partial A Out White [range 0..255].
	PartialAOutWhite *float64
	// Partial B Gamma [range 0.01..10].
	PartialBGamma *float64
	// Partial B In Black [range 0..255].
	PartialBInBlack *float64
	// Partial B In White [range 0..255].
	PartialBInWhite *float64
	// Partial B Out Black [range 0..255].
	PartialBOutBlack *float64
	// Partial B Out White [range 0..255].
	PartialBOutWhite *float64
	// View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
	View *int64
	// Matte In White [range 0..255].
	WhiteLevel *float64
}

// Request to create the `Color Emboss` Stylize effect.
type CreateColorEmbossOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Contrast [range 0..500].
	Contrast *float64
	// Direction.
	Direction *float64
	// Relief [range 0..10].
	Relief *float64
}

// Request to create the `Color Grading` Color Correction effect.
type CreateColorGradingOptions struct {
	// Input LUT (0: None, 1: Custom).
	BasicCorrectionInputLut *int64
	// Input LUT File.
	BasicCorrectionInputLutFile *string
	// Saturation [range 0..300].
	BasicCorrectionSaturation *float64
	// Blacks [range -150..150].
	BasicCorrectionToneBlacks *float64
	// Contrast [range -150..150].
	BasicCorrectionToneContrast *float64
	// Exposure [range -7..7].
	BasicCorrectionToneExposure *float64
	// HDR Specular [range -150..150].
	BasicCorrectionToneHdrSpecular *float64
	// HDR White [range 100..10000].
	BasicCorrectionToneHdrWhite *float64
	// Highlights [range -150..150].
	BasicCorrectionToneHighlights *float64
	// Shadows [range -150..150].
	BasicCorrectionToneShadows *float64
	// Whites [range -150..150].
	BasicCorrectionToneWhites *float64
	// Temperature [range -300..300].
	BasicCorrectionWhiteBalanceTemperature *float64
	// Tint [range -300..300].
	BasicCorrectionWhiteBalanceTint *float64
	// Highlights.
	ColorWheelsHighlightsWheel *osb.Color4
	// Midtones.
	ColorWheelsMidtonesWheel *osb.Color4
	// Shadows.
	ColorWheelsShadowsWheel *osb.Color4
	// Saturation [range 0..300].
	CreativeAdjustmentsCreativeSaturation *float64
	// Faded Film [range 0..150].
	CreativeAdjustmentsFadedFilm *float64
	// Highlight Tint.
	CreativeAdjustmentsHighlightTint *osb.Color4
	// Shadow Tint.
	CreativeAdjustmentsShadowTint *osb.Color4
	// Sharpen [range -100..100].
	CreativeAdjustmentsSharpen *float64
	// Tint Balance [range -150..150].
	CreativeAdjustmentsTintBalance *float64
	// Vibrance [range -100..100].
	CreativeAdjustmentsVibrance *float64
	// Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
	CreativeLook *int64
	// Look File.
	CreativeLookFile *string
	// Intensity [range 0..200].
	CreativeLookIntensity *float64
	// Blue Curve Highlights [range -100..100].
	CurvesCurveBlueHighlights *float64
	// Blue Curve Midtones [range -100..100].
	CurvesCurveBlueMidtones *float64
	// Blue Curve Shadows [range -100..100].
	CurvesCurveBlueShadows *float64
	// Green Curve Highlights [range -100..100].
	CurvesCurveGreenHighlights *float64
	// Green Curve Midtones [range -100..100].
	CurvesCurveGreenMidtones *float64
	// Green Curve Shadows [range -100..100].
	CurvesCurveGreenShadows *float64
	// RGB Curve Highlights [range -100..100].
	CurvesCurveMasterHighlights *float64
	// RGB Curve Midtones [range -100..100].
	CurvesCurveMasterMidtones *float64
	// RGB Curve Shadows [range -100..100].
	CurvesCurveMasterShadows *float64
	// Red Curve Highlights [range -100..100].
	CurvesCurveRedHighlights *float64
	// Red Curve Midtones [range -100..100].
	CurvesCurveRedMidtones *float64
	// Red Curve Shadows [range -100..100].
	CurvesCurveRedShadows *float64
	// High Dynamic Range.
	HighDynamicRange *bool
	// Contrast [range -150..150].
	HslSecondaryCorrectionContrast *float64
	// Correction.
	HslSecondaryCorrectionCorrectionWheel *osb.Color4
	// Saturation [range 0..300].
	HslSecondaryCorrectionSaturation *float64
	// Sharpen [range -100..100].
	HslSecondaryCorrectionSharpen *float64
	// Temperature [range -300..300].
	HslSecondaryCorrectionTemperature *float64
	// Tint [range -300..300].
	HslSecondaryCorrectionTint *float64
	// Hue Center.
	HslSecondaryKeyHueCenter *float64
	// H.
	HslSecondaryKeyHueEnabled *bool
	// Hue Range [range 0..180].
	HslSecondaryKeyHueRange *float64
	// Hue Softness [range 0..180].
	HslSecondaryKeyHueSoftness *float64
	// Invert Mask.
	HslSecondaryKeyInvertMask *bool
	// L.
	HslSecondaryKeyLightnessEnabled *bool
	// Lightness High [range 0..100].
	HslSecondaryKeyLightnessHigh *float64
	// Lightness Low [range 0..100].
	HslSecondaryKeyLightnessLow *float64
	// Lightness Softness [range 0..100].
	HslSecondaryKeyLightnessSoftness *float64
	// Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
	HslSecondaryKeyMaskStyle *int64
	// S.
	HslSecondaryKeySaturationEnabled *bool
	// Saturation High [range 0..100].
	HslSecondaryKeySaturationHigh *float64
	// Saturation Low [range 0..100].
	HslSecondaryKeySaturationLow *float64
	// Saturation Softness [range 0..100].
	HslSecondaryKeySaturationSoftness *float64
	// Show Mask.
	HslSecondaryKeyShowMask *bool
	// Blur [range 0..1000].
	HslSecondaryRefineBlur *float64
	// Denoise [range 0..100].
	HslSecondaryRefineDenoise *float64
	// Amount [range -5..5].
	VignetteVignetteAmount *float64
	// Feather [range 0..100].
	VignetteVignetteFeather *float64
	// Midpoint [range 0..100].
	VignetteVignetteMidpoint *float64
	// Roundness [range -100..100].
	VignetteVignetteRoundness *float64
}

// Request to create the `Color Key` Obsolete effect.
type CreateColorKeyOptions struct {
	// Color Tolerance [range 0..255].
	ColorTolerance *float64
	// Edge Feather [range 0..100].
	EdgeFeather *float64
	// Edge Thin [range -5..5].
	EdgeThin *float64
	// Key Color.
	KeyColor *osb.Color4
}

// Request to create the `Color Link` Color Correction effect.
type CreateColorLinkOptions struct {
	// Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).
	BlendingMode *int64
	// Clip [range 0..100].
	Clip *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
	SampleSource *int64
	// Source Layer.
	SourceLayer *int32
	// Stencil Original Alpha.
	StencilOriginalAlpha *bool
}

// Request to create the `Color Neutralizer` Color Correction effect.
type CreateColorNeutralizerOptions struct {
	// Blend w. Original [range 0..100].
	BlendWOriginal *float64
	// Brights [range -100..100].
	Brights *float64
	// Contrast [range -100..100].
	Contrast *float64
	// Darks [range -100..100].
	Darks *float64
	// Highlights Balance.
	HighlightsBalance *osb.Color4
	// Highlights Unbalance.
	HighlightsUnbalance *osb.Color4
	// Midtones Balance.
	MidtonesBalance *osb.Color4
	// Midtones Unbalance.
	MidtonesUnbalance *osb.Color4
	// Pinning [range 0..100].
	Pinning *float64
	// Shadows Balance.
	ShadowsBalance *osb.Color4
	// Shadows Unbalance.
	ShadowsUnbalance *osb.Color4
	// View (0: Final Output, 1: Correction).
	View *int64
}

// Request to create the `Color Profile Converter` Utility effect.
type CreateColorProfileConverterOptions struct {
	// Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
	InputProfile *int64
	// Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
	Intent *int64
	// Linearize Input Profile.
	LinearizeInputProfile *bool
	// Linearize Output Profile.
	LinearizeOutputProfile *bool
	// Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
	OutputProfile *int64
	// Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).
	SceneRefCompensation *int64
	// Use Black Point Compensation.
	UseBlackPointCompensation *bool
}

// Request to create the `Color Range` Keying effect.
type CreateColorRangeOptions struct {
	// Color Space (0: Lab, 1: YUV, 2: RGB).
	ColorSpace *int64
	// Fuzziness [range 0..255].
	Fuzziness *float64
	// Max (a, U, G) [range 0..255].
	MaxA *float64
	// Max (b, V, B) [range 0..255].
	MaxB *float64
	// Max (L, Y, R) [range 0..255].
	MaxL *float64
	// Min (a, U, G) [range 0..255].
	MinA *float64
	// Min (b, V, B) [range 0..255].
	MinB *float64
	// Min (L, Y, R) [range 0..255].
	MinL *float64
}

// Request to create the `Color Stabilizer` Color Correction effect.
type CreateColorStabilizerOptions struct {
	// Black Point.
	BlackPoint *osb.Vector2
	// Mid Point.
	MidPoint *osb.Vector2
	// Reference Frame (s) [range -100000..100000].
	ReferenceFrame *float64
	// Sample Size [range 1..100].
	SampleSize *float64
	// Stabilize (0: Brightness, 1: Levels, 2: Curves).
	Stabilize *int64
	// White Point.
	WhitePoint *osb.Vector2
}

// Request to create the `Colorama` Color Correction effect.
type CreateColoramaOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
	InputPhaseAddMode *int64
	// Add Phase.
	InputPhaseAddPhase *int32
	// Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
	InputPhaseAddPhaseFrom *int64
	// Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
	InputPhaseMode *int64
	// Phase Shift.
	InputPhasePhaseShift *float64
	// Composite Over Layer.
	MaskingCompositeOverLayer *bool
	// Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
	MaskingMaskingMode *int64
	// Mask Layer.
	MaskingMaskLayer *int32
	// Change Empty Pixels.
	ModifyChangeEmptyPixels *bool
	// Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
	ModifyModify *int64
	// Modify Alpha.
	ModifyModifyAlpha *bool
	// Cycle Repetitions [range 0..100].
	OutputCycleCycles *float64
	// Interpolate Palette.
	OutputCycleInterpolatePalette *bool
	// Output Cycle.
	OutputCyclePalette *string
	// Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
	OutputCycleUsePresetPalette *int64
	// Matching Color.
	PixelSelectionMatchingColor *osb.Color4
	// Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
	PixelSelectionMatchingMode *int64
	// Matching Softness [range 0..100].
	PixelSelectionMatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	PixelSelectionMatchingTolerance *float64
}

// Request to create the `Compound Arithmetic` Channel effect.
type CreateCompoundArithmeticOptions struct {
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).
	OperateOnChannels *int64
	// Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light).
	Operator *int64
	// Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).
	OverflowBehavior *int64
	// Second Source Layer.
	SecondSource *int32
	// Stretch Second Source to Fit.
	StretchSecondSourceToFit *bool
}

// Request to create the `Compound Blur` Blur & Sharpen effect.
type CreateCompoundBlurOptions struct {
	// Blur Layer.
	BlurLayer *int32
	// Invert Blur.
	InvertBlur *bool
	// Maximum Blur [range 0..1000].
	MaximumBlur *float64
	// Stretch Map to Fit.
	StretchMapToFit *bool
}

// Request to create the `Compressor` Audio effect.
type CreateCompressorOptions struct {
	// Attack (ms) [range 0..400].
	Attack *float64
	// Auto Release.
	AutoRelease *bool
	// Knee (dB) [range 0..30].
	Knee *float64
	// Makeup Gain (dB) [range -30..30].
	MakeupGain *float64
	// Output Limit (dB) [range -30..0].
	OutputLimit *float64
	// Ratio (x:1) [range 0.4..30].
	Ratio *float64
	// Release (ms) [range 1..4000].
	Release *float64
	// Threshold (dB) [range -60..0].
	Threshold *float64
}

// Request to create the `Convolution Kernel` Color Correction effect.
type CreateConvolutionKernelOptions struct {
	// Absolute Value.
	Absolute *bool
	// Blend w. Original [range 0..100].
	BlendWithOriginal *float64
	// Top Left [range -100..100].
	K1 *float64
	// Top [range -100..100].
	K2 *float64
	// Top Right [range -100..100].
	K3 *float64
	// Left [range -100..100].
	K4 *float64
	// Center [range -100..100].
	K5 *float64
	// Right [range -100..100].
	K6 *float64
	// Bottom Left [range -100..100].
	K7 *float64
	// Bottom [range -100..100].
	K8 *float64
	// Bottom Right [range -100..100].
	K9 *float64
	// Offset [range -1..1].
	Offset *float64
	// Scale [range -100..100].
	Scale *float64
}

// Request to create the `Corner Pin` Distort effect.
type CreateCornerPinOptions struct {
	// Lower Left.
	Ll *osb.Vector2
	// Lower Right.
	Lr *osb.Vector2
	// Upper Left.
	Ul *osb.Vector2
	// Upper Right.
	Ur *osb.Vector2
}

// Request to create the `Cross Blur` Blur & Sharpen effect.
type CreateCrossBlurOptions struct {
	// Radius X [range 0..500].
	RadiusX *float64
	// Radius Y [range 0..500].
	RadiusY *float64
	// Repeat Edge Pixels.
	RepeatEdge *bool
	// Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten).
	TransferMode *int64
}

// Request to create the `Cryptomatte` 3D Channel effect.
type CreateCryptomatteOptions struct {
	// Display (0: Colors, 1: Matte, 2: Preview).
	Display *int64
	// Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset).
	Layer *int64
	// Layer Name.
	LayerName *string
	// Matte Only.
	MatteOnly *bool
	// Selection.
	Selection *string
}

// Request to create the `Curl Noise` Noise & Grain effect.
type CreateCurlNoiseOptions struct {
	// Complexity [range 1..20].
	Complexity *float64
	// Displacement Amount [range -1000..1000].
	DisplacementAmount *float64
	// Edge Behavior (0: Clamp, 1: Wrap).
	EdgeBehavior *int64
	// Evolution.
	Evolution *float64
	// Offset Turbulence.
	Offset *osb.Vector2
	// Random Seed [range 0..100000].
	RandomSeed *float64
	// Rotation.
	Rotation *float64
	// Scale [range 1..10000].
	Scale *float64
	// Flow Steps [range 1..16].
	Steps *float64
	// View (0: Final Output, 1: Flow Field).
	View *int64
}

// Request to create the `Cylinder Wrap` Perspective effect.
type CreateCylinderWrapOptions struct {
	// Ambient [range 0..200].
	Ambient *float64
	// Diffuse [range 0..200].
	Diffuse *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Direction.
	LightDirection *float64
	// Light Height [range -90..90].
	LightHeight *float64
	// Light Intensity [range 0..400].
	LightIntensity *float64
	// Metal [range 0..100].
	Metal *float64
	// Position.
	Position *osb.Vector2
	// Position Z [range -10000..10000].
	PositionZ *float64
	// Radius [range 0..30000].
	Radius *float64
	// Render (0: Full, 1: Outside, 2: Inside).
	Render *int64
	// Rotation.
	Rotation *float64
	// Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
	RotationOrder *int64
	// Rotation X.
	RotationX *float64
	// Rotation Y.
	RotationY *float64
	// Rotation Z.
	RotationZ *float64
	// Roughness [range 0.001..0.5].
	Roughness *float64
	// Specular [range 0..200].
	Specular *float64
}

// Request to create the `Delay` Audio effect.
type CreateDelayOptions struct {
	// Delay Amount [range 0..100].
	DelayAmount *float64
	// Delay Time (milliseconds) [range 1..10000].
	DelayTime *float64
	// Dry Out [range 0..100].
	DryOut *float64
	// Feedback [range 0..100].
	Feedback *float64
	// Wet Out [range 0..100].
	WetOut *float64
}

// Request to create the `Depth Matte` 3D Channel effect.
type CreateDepthMatteOptions struct {
	// Depth [range -1000000..1000000].
	Depth *float64
	// Feather [range 0..1000000].
	Feather *float64
	// Invert.
	Invert *bool
}

// Request to create the `Depth of Field` 3D Channel effect.
type CreateDepthOfFieldOptions struct {
	// Focal Bias [range 0..100].
	FocalBias *float64
	// Focal Plane [range -1000000..1000000].
	FocalPlane *float64
	// Focal Plane Thickness [range 0..1000000].
	FocalPlaneThickness *float64
	// Maximum Radius [range 0..500].
	MaximumRadius *float64
}

// Request to create the `Detail-preserving Upscale` Distort effect.
type CreateDetailPreservingUpscaleOptions struct {
	// Alpha (0: Bilinear, 1: Bicubic).
	Alpha *int64
	// Detail [range 0..100].
	Detail *float64
	// Reduce Noise [range 0..100].
	ReduceNoise *float64
	// Scale [range 100..1000].
	Scale *float64
}

// Request to create the `Difference Matte` Keying effect.
type CreateDifferenceMatteOptions struct {
	// Blur Before Difference [range 0..1000].
	BlurBeforeDifference *float64
	// Difference Layer.
	DifferenceLayer *int32
	// If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
	IfLayerSizesDiffer *int64
	// Matching Softness [range 0..100].
	MatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	MatchingTolerance *float64
	// View (0: Final Output, 1: Source Only, 2: Matte Only).
	View *int64
}

// Request to create the `Directional Blur` Blur & Sharpen effect.
type CreateDirectionalBlurOptions struct {
	// Direction.
	Direction *float64
	// Blur Length [range 0..1000].
	Length *float64
}

// Request to create the `Directional Smear` Distort effect.
type CreateDirectionalSmearOptions struct {
	// From.
	From *osb.Vector2
	// Radius [range 0..4000].
	Radius *float64
	// Reach [range -100..100].
	Reach *float64
	// Tip Type (0: Rounded, 1: Flat).
	TipType *int64
	// To.
	To *osb.Vector2
}

// Request to create the `Displacement Map` Distort effect.
type CreateDisplacementMapOptions struct {
	// Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).
	DisplacementMapBehavior *int64
	// Displacement Map Layer.
	DisplacementMapLayer *int32
	// Expand Output.
	ExpandOutput *bool
	// Max Horizontal Displacement [range -32000..32000].
	MaxHorizontal *float64
	// Max Vertical Displacement [range -32000..32000].
	MaxVertical *float64
	// Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	UseForHorizontal *int64
	// Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	UseForVertical *int64
	// Wrap Pixels Around.
	WrapPixelsAround *bool
}

// Request to create the `Distortion` Audio effect.
type CreateDistortionOptions struct {
	// Resolution (bit) [range 1..24].
	BitDepth *float64
	// Type (0: Soft Clip, 1: Hard Clip, 2: Saturation 1, 3: Saturation 2, 4: Tube, 5: Fuzz).
	DistortionType *int64
	// Downsample (x) [range 1..64].
	Downsample *float64
	// Drive [range 0..100].
	Drive *float64
	// Gain [range 0..300].
	Gain *float64
	// Mix [range 0..100].
	Mix *float64
	// Volume [range 0..100].
	Volume *float64
}

// Request to create the `Drop Shadow` Perspective effect.
type CreateDropShadowOptions struct {
	// Shadow Color.
	Color *osb.Color4
	// Direction.
	Direction *float64
	// Distance [range 0..32000].
	Distance *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Shadow Only.
	ShadowOnly *bool
	// Softness [range 0..30000].
	Softness *float64
}

// Request to create the `Dropdown Menu Control` Expression Controls effect.
type CreateDropdownMenuControlOptions struct {
	// Menu (0: Item 1, 1: Item 2, 2: Item 3).
	Menu *int64
}

// Request to create the `Dual Lens Warp` Distort effect.
type CreateDualLensWarpOptions struct {
	// Amount 1 [range -400..100].
	Amount1 *float64
	// Amount 2 [range -400..100].
	Amount2 *float64
	// Antialiasing (0: Low, 1: Medium, 2: High).
	Antialiasing *int64
	// Falloff [range 0.01..10].
	Falloff *float64
	// Finer Controls.
	FinerControls *bool
	// Knot 1.
	Knot1 *osb.Vector2
	// Knot 2.
	Knot2 *osb.Vector2
	// Tile Edges.
	TileEdges *bool
}

// Request to create the `Dual Split Warp` Distort effect.
type CreateDualSplitWarpOptions struct {
	// Point A.
	PointA *osb.Vector2
	// Point B.
	PointB *osb.Vector2
	// Split 1 [range 0..1000].
	Split1 *float64
	// Split 2 [range 0..1000].
	Split2 *float64
}

// Request to create the `Dust & Scratches` Noise & Grain effect.
type CreateDustScratchesOptions struct {
	// Operate On Alpha Channel.
	OperateOnAlpha *bool
	// Radius [range 0..255].
	Radius *float64
	// Threshold [range 0..255].
	Threshold *float64
}

// Request to create the `EXtractoR` 3D Channel effect.
type CreateEXtractoROptions struct {
	// Alpha.
	Alpha *string
	// Black Point [range -1000000..1000000].
	BlackPoint *float64
	// Blue.
	Blue *string
	// Clip.
	Clip *bool
	// Green.
	Green *string
	// Red.
	Red *string
	// UnMult.
	UnMult *bool
	// White Point [range -1000000..1000000].
	WhitePoint *float64
}

// Request to create the `Echo` Time effect.
type CreateEchoOptions struct {
	// Decay [range 0..1].
	Decay *float64
	// Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).
	EchoOperator *int64
	// Echo Time (seconds) [range -30..30].
	EchoTime *float64
	// Number Of Echoes [range 0..255].
	NumberOfEchoes *float64
	// Starting Intensity [range 0..1].
	StartingIntensity *float64
}

// Request to create the `Edge Tile Repeat` Stylize effect.
type CreateEdgeTileRepeatOptions struct {
	// Blend Borders [range 0..100].
	BlendBorders *float64
	// Expand Down [range 0..4000].
	ExpandDown *float64
	// Expand Left [range 0..4000].
	ExpandLeft *float64
	// Expand Right [range 0..4000].
	ExpandRight *float64
	// Expand Up [range 0..4000].
	ExpandUp *float64
	// Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip).
	Tiling *int64
}

// Request to create the `Ellipse` Generate effect.
type CreateEllipseOptions struct {
	// Center.
	Center *osb.Vector2
	// Composite On Original.
	CompositeOnOriginal *bool
	// Height [range 0..30000].
	Height *float64
	// Inside Color.
	InsideColor *osb.Color4
	// Outside Color.
	OutsideColor *osb.Color4
	// Softness [range 0..100].
	Softness *float64
	// Thickness [range 0..3000].
	Thickness *float64
	// Width [range 0..30000].
	Width *float64
}

// Request to create the `Emboss` Stylize effect.
type CreateEmbossOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Contrast [range 0..500].
	Contrast *float64
	// Direction.
	Direction *float64
	// Relief [range 0..10].
	Relief *float64
}

// Request to create the `Environment Map` Perspective effect.
type CreateEnvironmentMapOptions struct {
	// Environment.
	Environment *int32
	// Filter Environment.
	FilterEnvironment *bool
	// Height [range 0..100].
	Height *float64
	// Horizontal Pan.
	HorizontalPan *float64
	// Mapping (0: Spherical, 1: Probe, 2: Vertical Cross).
	Mapping *int64
}

// Request to create the `Equalize` Color Correction effect.
type CreateEqualizeOptions struct {
	// Amount to Equalize [range 0..100].
	Amount *float64
	// Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
	Style *int64
}

// Request to create the `Exposure` Color Correction effect.
type CreateExposureOptions struct {
	// Exposure [range -100..100].
	BlueBlueExposure *float64
	// Gamma Correction [range 0.1..10].
	BlueBlueGamma *float64
	// Offset [range -2..2].
	BlueBlueOffset *float64
	// Bypass Linear Light Conversion.
	BypassLinearLight *bool
	// Channels (0: Master, 1: Individual Channels).
	Channels *int64
	// Exposure [range -100..100].
	GreenGreenExposure *float64
	// Gamma Correction [range 0.1..10].
	GreenGreenGamma *float64
	// Offset [range -2..2].
	GreenGreenOffset *float64
	// Exposure [range -100..100].
	MasterExposure *float64
	// Gamma Correction [range 0.1..10].
	MasterGamma *float64
	// Offset [range -2..2].
	MasterOffset *float64
	// Exposure [range -100..100].
	RedRedExposure *float64
	// Gamma Correction [range 0.1..10].
	RedRedGamma *float64
	// Offset [range -2..2].
	RedRedOffset *float64
}

// Request to create the `Extract` Keying effect.
type CreateExtractOptions struct {
	// Black Point [range 0..255].
	BlackPoint *float64
	// Black Softness [range 0..255].
	BlackSoftness *float64
	// Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
	Channel *int64
	// Invert.
	Invert *bool
	// White Point [range 0..255].
	WhitePoint *float64
	// White Softness [range 0..255].
	WhiteSoftness *float64
}

// Request to create the `Eyedropper Fill` Generate effect.
type CreateEyedropperFillOptions struct {
	// Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
	AveragePixelColors *int64
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// Maintain Original Alpha.
	MaintainOriginalAlpha *bool
	// Sample Point.
	SamplePoint *osb.Vector2
	// Sample Radius [range 0..1000].
	SampleRadius *float64
}

// Request to create the `Face Measurements` Utility effect.
type CreateFaceMeasurementsOptions struct {
	// Head Orientation X [range -180..180].
	HeadOrientationX *float64
	// Head Orientation Y [range -180..180].
	HeadOrientationY *float64
	// Head Orientation Z [range -180..180].
	HeadOrientationZ *float64
	// Head Position X [range -100000..100000].
	HeadPositionX *float64
	// Head Position Y [range -100000..100000].
	HeadPositionY *float64
	// Head Scale [range -100000..100000].
	HeadScale *float64
	// Left Eyebrow Distance from Eye [range -100000..100000].
	LeftEyebrowRaise *float64
	// Left Eye Openness [range -100000..100000].
	LeftEyeOpenness *float64
	// Mouth Offset X [range -100000..100000].
	MouthOffsetX *float64
	// Mouth Offset Y [range -100000..100000].
	MouthOffsetY *float64
	// Mouth Openness [range -100000..100000].
	MouthOpenness *float64
	// Mouth Width [range -100000..100000].
	MouthWidth *float64
	// Right Eyebrow Distance from Eye [range -100000..100000].
	RightEyebrowRaise *float64
	// Right Eye Openness [range -100000..100000].
	RightEyeOpenness *float64
}

// Request to create the `Face Track Points` Utility effect.
type CreateFaceTrackPointsOptions struct {
	// Chin.
	Chin *osb.Vector2
	// Left Eye Bottom.
	LeftEyeBottom *osb.Vector2
	// Left Eyebrow Inner.
	LeftEyebrowInner *osb.Vector2
	// Left Eyebrow Middle.
	LeftEyebrowMiddle *osb.Vector2
	// Left Eyebrow Outer.
	LeftEyebrowOuter *osb.Vector2
	// Left Eye Inner.
	LeftEyeInner *osb.Vector2
	// Left Eye Outer.
	LeftEyeOuter *osb.Vector2
	// Left Eye Top.
	LeftEyeTop *osb.Vector2
	// Left Jaw.
	LeftJaw *osb.Vector2
	// Left Nostril.
	LeftNostril *osb.Vector2
	// Left Pupil.
	LeftPupil *osb.Vector2
	// Mouth Bottom.
	MouthBottom *osb.Vector2
	// Mouth Left.
	MouthLeft *osb.Vector2
	// Mouth Right.
	MouthRight *osb.Vector2
	// Mouth Top.
	MouthTop *osb.Vector2
	// Nose Tip.
	NoseTip *osb.Vector2
	// Right Eye Bottom.
	RightEyeBottom *osb.Vector2
	// Right Eyebrow Inner.
	RightEyebrowInner *osb.Vector2
	// Right Eyebrow Middle.
	RightEyebrowMiddle *osb.Vector2
	// Right Eyebrow Outer.
	RightEyebrowOuter *osb.Vector2
	// Right Eye Inner.
	RightEyeInner *osb.Vector2
	// Right Eye Outer.
	RightEyeOuter *osb.Vector2
	// Right Eye Top.
	RightEyeTop *osb.Vector2
	// Right Jaw.
	RightJaw *osb.Vector2
	// Right Nostril.
	RightNostril *osb.Vector2
	// Right Pupil.
	RightPupil *osb.Vector2
}

// Request to create the `Fast Box Blur` Blur & Sharpen effect.
type CreateFastBoxBlurOptions struct {
	// Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
	Dimensions *int64
	// Iterations [range 1..50].
	Iterations *float64
	// Blur Radius [range 0..3000].
	Radius *float64
	// Repeat Edge Pixels.
	RepeatEdge *bool
}

// Request to create the `Fast Radial Blur` Blur & Sharpen effect.
type CreateFastRadialBlurOptions struct {
	// Amount [range 0..100].
	Amount *float64
	// Center.
	Center *osb.Vector2
	// Zoom (0: Standard, 1: Brightest, 2: Darkest).
	Zoom *int64
}

// Request to create the `Fill` Generate effect.
type CreateFillOptions struct {
	// All Masks.
	AllMasks *bool
	// Color.
	Color *osb.Color4
	// Fill Mask.
	FillMask *float64
	// Horizontal Feather [range 0..5000].
	HorizontalFeather *float64
	// Invert.
	Invert *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Vertical Feather [range 0..5000].
	VerticalFeather *float64
}

// Request to create the `Film Burn` Stylize effect.
type CreateFilmBurnOptions struct {
	// Burn [range 0..100].
	Burn *float64
	// Center.
	Center *osb.Vector2
	// Random Seed [range 0..10000].
	RandomSeed *float64
}

// Request to create the `Find Edges` Stylize effect.
type CreateFindEdgesOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Invert.
	Invert *bool
}

// Request to create the `Flange & Chorus` Audio effect.
type CreateFlangeChorusOptions struct {
	// Dry Out [range 0..100].
	DryOut *float64
	// Invert Phase.
	InvertPhase *bool
	// Modulation Depth [range 0..100].
	ModulationDepth *float64
	// Modulation Rate [range 0..10].
	ModulationRate *float64
	// Stereo Voices.
	StereoVoices *bool
	// Voice Phase Change.
	VoicePhaseChange *float64
	// Voices [range 1..8].
	Voices *float64
	// Voice Separation Time (ms) [range 0..100].
	VoiceSeparationTime *float64
	// Wet Out [range 0..100].
	WetOut *float64
}

// Request to create the `Flexible Bend` Distort effect.
type CreateFlexibleBendOptions struct {
	// Adjust To Distance.
	AdjustToDistance *bool
	// Amount [range -200..200].
	Amount *float64
	// Base.
	Base *osb.Vector2
	// Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer).
	Style *int64
	// Top.
	Top *osb.Vector2
}

// Request to create the `Foam` Simulation effect.
type CreateFoamOptions struct {
	// Bubble Growth Speed [range 0.0001..10].
	BubblesGrowthSpeed *float64
	// Lifespan [range 1..30000].
	BubblesLifespan *float64
	// Size [range 0..10].
	BubblesSize *float64
	// Size Variance [range 0..1].
	BubblesSizeVariance *float64
	// Strength [range 0..100].
	BubblesStrength *float64
	// Flow Map.
	FlowMapFlowMap *int32
	// Flow Map Fits (0: Background, 1: Universe).
	FlowMapFlowMapFits *int64
	// Flow Map Steepness [range -100..100].
	FlowMapFlowMapSteepness *float64
	// Simulation Quality (0: Normal, 1: High, 2: Intense).
	FlowMapSimulationQuality *int64
	// Initial Direction.
	PhysicsInitialDirection *float64
	// Initial Speed [range -100..100].
	PhysicsInitialSpeed *float64
	// Pop Velocity [range -100..100].
	PhysicsPopVelocity *float64
	// Repulsion [range 0..10].
	PhysicsRepulsion *float64
	// Stickiness [range 0..1].
	PhysicsStickiness *float64
	// Turbulence [range 0..10].
	PhysicsTurbulence *float64
	// Viscosity [range 0..1].
	PhysicsViscosity *float64
	// Wind Direction.
	PhysicsWindDirection *float64
	// Wind Speed [range -100..100].
	PhysicsWindSpeed *float64
	// Wobble Amount [range 0..10].
	PhysicsWobbleAmount *float64
	// Producer Orientation.
	ProducerProducerOrientation *float64
	// Producer Point.
	ProducerProducerPoint *osb.Vector2
	// Producer X Size [range 0..2].
	ProducerProducerXSize *float64
	// Producer Y Size [range 0..2].
	ProducerProducerYSize *float64
	// Production Rate [range 0..50].
	ProducerProductionRate *float64
	// Zoom Producer Point.
	ProducerZoomProducerPoint *bool
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).
	RenderingBlendMode *int64
	// Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).
	RenderingBubbleOrientation *int64
	// Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined).
	RenderingBubbleTexture *int64
	// Bubble Texture Layer.
	RenderingBubbleTextureLayer *int32
	// Environment Map.
	RenderingEnvironmentMap *int32
	// Reflection Convergence [range 0..1].
	RenderingReflectionConvergence *float64
	// Reflection Strength [range 0..1].
	RenderingReflectionStrength *float64
	// Universe Size [range 0.01..10].
	UniverseSize *float64
	// View (0: Draft, 1: Draft + Flow Map, 2: Rendered).
	View *int64
	// Zoom [range 0.01..50].
	Zoom *float64
}

// Request to create the `Fog 3D` 3D Channel effect.
type CreateFog3DOptions struct {
	// Fog Color.
	FogColor *osb.Color4
	// Fog End Depth [range -1000000..1000000].
	FogEndDepth *float64
	// Foggy Background.
	FoggyBackground *bool
	// Fog Opacity [range 0..100].
	FogOpacity *float64
	// Fog Start Depth [range -1000000..1000000].
	FogStartDepth *float64
	// Gradient Layer.
	GradientLayer *int32
	// Layer Contribution [range 0..100].
	LayerContribution *float64
	// Scattering Density [range 0..100].
	ScatteringDensity *float64
}

// Request to create the `Fractal Noise` Noise & Grain effect.
type CreateFractalNoiseOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
	BlendingMode *int64
	// Brightness [range -10000..10000].
	Brightness *float64
	// Complexity [range 1..20].
	Complexity *float64
	// Contrast [range 0..10000].
	Contrast *float64
	// Evolution.
	Evolution *float64
	// Cycle (in Revolutions) [range 1..1000].
	EvolutionOptionsCycle *float64
	// Cycle Evolution.
	EvolutionOptionsCycleEvolution *bool
	// Random Seed [range 0..100000].
	EvolutionOptionsSeed *float64
	// Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
	FractalType *int64
	// Invert.
	Invert *bool
	// Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
	NoiseType *int64
	// Opacity [range 0..100].
	Opacity *float64
	// Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
	Overflow *int64
	// Center Subscale.
	SubSettingsCenterSubscale *bool
	// Sub Influence (%) [range 0..100].
	SubSettingsSubInfluence *float64
	// Sub Offset.
	SubSettingsSubOffset *osb.Vector2
	// Sub Rotation.
	SubSettingsSubRotation *float64
	// Sub Scaling [range 10..10000].
	SubSettingsSubScaling *float64
	// Offset Turbulence.
	TransformOffset *osb.Vector2
	// Perspective Offset.
	TransformPerspectiveOffset *bool
	// Rotation.
	TransformRotation *float64
	// Scale [range 1..10000].
	TransformScale *float64
	// Scale Height [range 1..10000].
	TransformScaleHeight *float64
	// Scale Width [range 1..10000].
	TransformScaleWidth *float64
	// Uniform Scaling.
	TransformUniformScaling *bool
}

// Request to create the `Fractal` Generate effect.
type CreateFractalOptions struct {
	// Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
	Equation *int64
	// Cycle Offset.
	FractalColorCycleOffset *float64
	// Cycle Steps [range 1..1000].
	FractalColorCycleSteps *float64
	// Edge Highlight.
	FractalColorEdgeHighlight *bool
	// Hue.
	FractalColorHue *float64
	// Overlay.
	FractalColorOverlay *bool
	// Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
	FractalColorPalette *int64
	// Transparency.
	FractalColorTransparency *bool
	// Oversample Factor [range 1..9].
	HighQualitySettingsSamplingFactor *float64
	// Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
	HighQualitySettingsSamplingMethod *int64
	// Escape Limit [range 1..1000].
	JuliaJuliaEscapeLimit *float64
	// Magnification [range -5..30].
	JuliaJuliaMagnification *float64
	// X (Real) [range -2..2].
	JuliaJuliaX *float64
	// Y (Imaginary) [range -2..2].
	JuliaJuliaY *float64
	// Escape Limit [range 1..1000].
	MandelbrotMandelbrotEscapeLimit *float64
	// Magnification [range -5..30].
	MandelbrotMandelbrotMagnification *float64
	// X (Real) [range -2..2].
	MandelbrotMandelbrotX *float64
	// Y (Imaginary) [range -2..2].
	MandelbrotMandelbrotY *float64
	// X Offset [range -2..2].
	PostInversionOffsetPostInversionX *float64
	// Y Offset [range -2..2].
	PostInversionOffsetPostInversionY *float64
	// Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
	SetChoice *int64
}

// Request to create the `Gamma/Pedestal/Gain` Color Correction effect.
type CreateGammaPedestalGainOptions struct {
	// Black Stretch [range 0..4].
	BlackStretch *float64
	// Blue Gain [range 0..4].
	BlueGain *float64
	// Blue Gamma [range 0.1..10].
	BlueGamma *float64
	// Blue Pedestal [range -2..2].
	BluePedestal *float64
	// Green Gain [range 0..4].
	GreenGain *float64
	// Green Gamma [range 0.1..10].
	GreenGamma *float64
	// Green Pedestal [range -2..2].
	GreenPedestal *float64
	// Red Gain [range 0..4].
	RedGain *float64
	// Red Gamma [range 0.1..10].
	RedGamma *float64
	// Red Pedestal [range -2..2].
	RedPedestal *float64
}

// Request to create the `Gate` Audio effect.
type CreateGateOptions struct {
	// Attack (ms) [range 0..1000].
	Attack *float64
	// Hold (ms) [range 0..2500].
	Hold *float64
	// Release (ms) [range 5..4000].
	Release *float64
	// Threshold (dB) [range -60..0].
	Threshold *float64
}

// Request to create the `Gaussian Blur (Legacy)` Obsolete effect.
type CreateGaussianBlurLegacyOptions struct {
	// Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
	BlurDimensions *int64
	// Blurriness [range 0..1000].
	Blurriness *float64
}

// Request to create the `Gaussian Blur` Blur & Sharpen effect.
type CreateGaussianBlurOptions struct {
	// Blurriness [range 0..30000].
	Blurriness *float64
	// Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
	Dimensions *int64
	// Repeat Edge Pixels.
	RepeatEdge *bool
}

// Request to create the `Glass Relief` Stylize effect.
type CreateGlassReliefOptions struct {
	// Ambient [range 0..200].
	Ambient *float64
	// Bump Map.
	BumpMap *int32
	// Diffuse [range 0..200].
	Diffuse *float64
	// Displacement [range -500..500].
	Displacement *float64
	// Height [range -100..100].
	Height *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Direction.
	LightDirection *float64
	// Light Height [range -100..100].
	LightHeight *float64
	// Light Intensity [range 0..400].
	LightIntensity *float64
	// Light Position.
	LightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightType *int64
	// Metal [range 0..100].
	Metal *float64
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
	Property *int64
	// Roughness [range 0.001..0.5].
	Roughness *float64
	// Softness [range 0..200].
	Softness *float64
	// Specular [range 0..200].
	Specular *float64
	// Using (0: Effect Light, 1: AE Lights).
	Using *int64
}

// Request to create the `Glass Wipe` Transition effect.
type CreateGlassWipeOptions struct {
	// Completion [range 0..100].
	Completion *float64
	// Displacement Amount [range -100..100].
	DisplacementAmount *float64
	// Gradient Layer.
	GradientLayer *int32
	// Layer to Reveal.
	LayerToReveal *int32
	// Softness [range 0..100].
	Softness *float64
}

// Request to create the `Glow` Stylize effect.
type CreateGlowOptions struct {
	// A & B Midpoint [range 0..100].
	AbMidpoint *float64
	// Glow Based On (0: Alpha Channel, 1: Color Channels).
	Based *int64
	// Color A.
	ColorA *osb.Color4
	// Color B.
	ColorB *osb.Color4
	// Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
	ColorLooping *int64
	// Color Loops [range 1..127].
	ColorLoops *float64
	// Color Phase.
	ColorPhase *float64
	// Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
	Colors *int64
	// Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
	GlowDimensions *int64
	// Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
	GlowOperation *int64
	// Glow Intensity [range 0..255].
	Intensity *float64
	// Composite Original (0: On Top, 1: Behind, 2: None).
	Operation *int64
	// Glow Radius [range 0..1000].
	Radius *float64
	// Glow Threshold [range 0..100].
	Threshold *float64
}

// Request to create the `Gradient Ramp` Generate effect.
type CreateGradientRampOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// End of Ramp.
	End *osb.Vector2
	// End Color.
	EndColor *osb.Color4
	// Ramp Scatter [range 0..512].
	Scatter *float64
	// Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
	Shape *int64
	// Start of Ramp.
	Start *osb.Vector2
	// Start Color.
	StartColor *osb.Color4
}

// Request to create the `Gradient Wipe` Transition effect.
type CreateGradientWipeOptions struct {
	// Transition Completion [range 0..100].
	Completion *float64
	// Gradient Layer.
	GradientLayer *int32
	// Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit).
	GradientPlacement *int64
	// Invert Gradient.
	Invert *bool
	// Transition Softness [range 0..100].
	Softness *float64
}

// Request to create the `Grid` Generate effect.
type CreateGridOptions struct {
	// Anchor.
	Anchor *osb.Vector2
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).
	BlendingMode *int64
	// Border [range 0..2000].
	Border *float64
	// Color.
	Color *osb.Color4
	// Corner.
	Corner *osb.Vector2
	// Height [range 0..1000].
	FeatherFeatherHeight *float64
	// Width [range 0..1000].
	FeatherFeatherWidth *float64
	// Height [range 1..4000].
	Height *float64
	// Invert Grid.
	InvertGrid *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
	SizeFrom *int64
	// Width [range 1..4000].
	Width *float64
}

// Request to create the `Grid Wipe` Transition effect.
type CreateGridWipeOptions struct {
	// Border [range 0..100].
	Border *float64
	// Center.
	Center *osb.Vector2
	// Completion [range 0..100].
	Completion *float64
	// Reverse Transition.
	Reverse *bool
	// Rotation.
	Rotation *float64
	// Shape (0: Doors, 1: Radial, 2: Rectangular).
	Shape *int64
	// Tiles [range 1..500].
	Tiles *float64
}

// Request to create the `Grow Bounds` Utility effect.
type CreateGrowBoundsOptions struct {
	// Pixels [range 0..4000].
	Pixels *float64
}

// Request to create the `HDR Compander` Utility effect.
type CreateHDRCompanderOptions struct {
	// Gain [range 1..100].
	Gain *float64
	// Gamma [range 0.1..10].
	Gamma *float64
	// Mode (0: Compress Range, 1: Expand Range).
	Mode *int64
}

// Request to create the `HDR Highlight Compression` Utility effect.
type CreateHDRHighlightCompressionOptions struct {
	// Amount [range 0..100].
	Amount *float64
}

// Request to create the `Hexagonal Tiles` Stylize effect.
type CreateHexagonalTilesOptions struct {
	// Center.
	Center *osb.Vector2
	// Lock Center Tile.
	LockCenterTile *bool
	// Radius [range 1..4000].
	Radius *float64
	// Render (0: Normal, 1: Mirrored, 2: Rotated).
	Render *int64
	// Rotate.
	Rotate *float64
	// Smearing [range 0..100].
	Smearing *float64
}

// Request to create the `High-Low Pass` Audio effect.
type CreateHighLowPassOptions struct {
	// Cutoff Frequency [range 20..20000].
	CutoffFrequency *float64
	// Dry Out [range 0..100].
	DryOut *float64
	// Filter Options (0: High Pass, 1: Low Pass).
	FilterOptions *int64
	// Wet Out [range 0..100].
	WetOut *float64
}

// Request to create the `Hue/Saturation` Color Correction effect.
type CreateHueSaturationOptions struct {
	// Blue End Falloff [range 0..180].
	BluesEndFalloff *float64
	// Blue Hue.
	BluesHue *float64
	// Blue Lightness [range -100..100].
	BluesLightness *float64
	// Blue Range End [range -360..720].
	BluesRangeEnd *float64
	// Blue Range Start [range -360..720].
	BluesRangeStart *float64
	// Blue Saturation [range -100..100].
	BluesSaturation *float64
	// Blue Start Falloff [range 0..180].
	BluesStartFalloff *float64
	// Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
	ChannelControl *int64
	// Colorize.
	Colorize *bool
	// Colorize Hue.
	ColorizeHue *float64
	// Colorize Lightness [range -100..100].
	ColorizeLightness *float64
	// Colorize Saturation [range 0..100].
	ColorizeSaturation *float64
	// Cyan End Falloff [range 0..180].
	CyansEndFalloff *float64
	// Cyan Hue.
	CyansHue *float64
	// Cyan Lightness [range -100..100].
	CyansLightness *float64
	// Cyan Range End [range -360..720].
	CyansRangeEnd *float64
	// Cyan Range Start [range -360..720].
	CyansRangeStart *float64
	// Cyan Saturation [range -100..100].
	CyansSaturation *float64
	// Cyan Start Falloff [range 0..180].
	CyansStartFalloff *float64
	// Green End Falloff [range 0..180].
	GreensEndFalloff *float64
	// Green Hue.
	GreensHue *float64
	// Green Lightness [range -100..100].
	GreensLightness *float64
	// Green Range End [range -360..720].
	GreensRangeEnd *float64
	// Green Range Start [range -360..720].
	GreensRangeStart *float64
	// Green Saturation [range -100..100].
	GreensSaturation *float64
	// Green Start Falloff [range 0..180].
	GreensStartFalloff *float64
	// Master Hue.
	Hue *float64
	// Master Lightness [range -100..100].
	Lightness *float64
	// Magenta End Falloff [range 0..180].
	MagentasEndFalloff *float64
	// Magenta Hue.
	MagentasHue *float64
	// Magenta Lightness [range -100..100].
	MagentasLightness *float64
	// Magenta Range End [range -360..720].
	MagentasRangeEnd *float64
	// Magenta Range Start [range -360..720].
	MagentasRangeStart *float64
	// Magenta Saturation [range -100..100].
	MagentasSaturation *float64
	// Magenta Start Falloff [range 0..180].
	MagentasStartFalloff *float64
	// Red End Falloff [range 0..180].
	RedsEndFalloff *float64
	// Red Hue.
	RedsHue *float64
	// Red Lightness [range -100..100].
	RedsLightness *float64
	// Red Range End [range -360..720].
	RedsRangeEnd *float64
	// Red Range Start [range -360..720].
	RedsRangeStart *float64
	// Red Saturation [range -100..100].
	RedsSaturation *float64
	// Red Start Falloff [range 0..180].
	RedsStartFalloff *float64
	// Master Saturation [range -100..100].
	Saturation *float64
	// Yellow End Falloff [range 0..180].
	YellowsEndFalloff *float64
	// Yellow Hue.
	YellowsHue *float64
	// Yellow Lightness [range -100..100].
	YellowsLightness *float64
	// Yellow Range End [range -360..720].
	YellowsRangeEnd *float64
	// Yellow Range Start [range -360..720].
	YellowsRangeStart *float64
	// Yellow Saturation [range -100..100].
	YellowsSaturation *float64
	// Yellow Start Falloff [range 0..180].
	YellowsStartFalloff *float64
}

// Request to create the `ID Matte` 3D Channel effect.
type CreateIDMatteOptions struct {
	// Aux. Channel (0: Object ID, 1: Material ID).
	AuxChannel *int64
	// Feather [range 0..100].
	Feather *float64
	// ID Selection [range 0..65535].
	IdSelection *float64
	// Invert.
	Invert *bool
	// Use Coverage.
	UseCoverage *bool
}

// Request to create the `IDentifier` 3D Channel effect.
type CreateIDentifierOptions struct {
	// Channel Type (0: Object ID, 1: Material ID).
	ChannelType *int64
	// Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw).
	Display *int64
	// ID [range 0..65535].
	Id *float64
}

// Request to create the `Inner/Outer Key` Keying effect.
type CreateInnerOuterKeyOptions struct {
	// Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground1 *int64
	// Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground10 *int64
	// Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground2 *int64
	// Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground3 *int64
	// Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground4 *int64
	// Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground5 *int64
	// Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground6 *int64
	// Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground7 *int64
	// Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground8 *int64
	// Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalBackgroundBackground9 *int64
	// Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground1 *int64
	// Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground10 *int64
	// Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground2 *int64
	// Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground3 *int64
	// Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground4 *int64
	// Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground5 *int64
	// Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground6 *int64
	// Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground7 *int64
	// Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground8 *int64
	// Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	AdditionalForegroundForeground9 *int64
	// Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	Background *int64
	// Blend with Original [range 0..100].
	BlendWithOriginal *float64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground10BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground10BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground10Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground1BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground1BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground1Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground2BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground2BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground2Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground3BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground3BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground3Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground4BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground4BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground4Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground5BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground5BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground5Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground6BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground6BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground6Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground7BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground7BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground7Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground8BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground8BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground8Path *int64
	// Brush Pressure [range 0..100].
	CleanupBackgroundCleanupBackground9BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupBackgroundCleanupBackground9BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupBackgroundCleanupBackground9Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground10BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground10BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground10Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground1BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground1BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground1Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground2BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground2BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground2Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground3BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground3BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground3Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground4BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground4BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground4Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground5BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground5BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground5Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground6BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground6BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground6Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground7BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground7BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground7Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground8BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground8BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground8Path *int64
	// Brush Pressure [range 0..100].
	CleanupForegroundCleanupForeground9BrushPressure *float64
	// Brush Radius [range 0..1000].
	CleanupForegroundCleanupForeground9BrushRadius *float64
	// Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	CleanupForegroundCleanupForeground9Path *int64
	// Edge Feather [range 0..100].
	EdgeFeather *float64
	// Edge Thin [range -10..10].
	EdgeThin *float64
	// Edge Threshold [range 0..100].
	EdgeThreshold *float64
	// Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	Foreground *int64
	// Invert Extraction.
	InvertExtraction *bool
	// Single Mask Highlight Radius [range 0..100].
	SingleMaskHighlightRadius *float64
}

// Request to create the `Invert` Channel effect.
type CreateInvertOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha).
	Channel *int64
}

// Request to create the `Iris Wipe` Transition effect.
type CreateIrisWipeOptions struct {
	// Iris Center.
	Center *osb.Vector2
	// Feather [range 0..1000].
	Feather *float64
	// Inner Radius [range 0..32000].
	InnerRadius *float64
	// Outer Radius [range 0..32000].
	OuterRadius *float64
	// Iris Points [range 6..32].
	Points *float64
	// Rotation.
	Rotation *float64
	// Use Inner Radius.
	UseInnerRadius *bool
}

// Request to create the `Kaleidoscope` Stylize effect.
type CreateKaleidoscopeOptions struct {
	// Center.
	Center *osb.Vector2
	// Floating Center.
	FloatingCenter *bool
	// Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles).
	Mirroring *int64
	// Rotation.
	Rotation *float64
	// Size [range 1..1000].
	Size *float64
}

// Request to create the `Key Cleaner` Keying effect.
type CreateKeyCleanerOptions struct {
	// Additional Edge Radius [range 0..100].
	AdditionalEdgeRadius *float64
	// Alpha Contrast [range 100..500].
	AlphaContrast *float64
	// Reduce Chatter.
	ReduceChatter *bool
	// Strength [range 0..100].
	Strength *float64
}

// Request to create the `Layer Control` Expression Controls effect.
type CreateLayerControlOptions struct {
	// Layer.
	Layer *int32
}

// Request to create the `Leave Color` Color Correction effect.
type CreateLeaveColorOptions struct {
	// Amount to Decolor [range 0..100].
	Amount *float64
	// Color To Leave.
	Color *osb.Color4
	// Edge Softness [range 0..100].
	EdgeSoftness *float64
	// Match Colors (0: Using RGB, 1: Using Hue).
	MatchColors *int64
	// Tolerance [range 0..100].
	Tolerance *float64
}

// Request to create the `Lens Distortion` Distort effect.
type CreateLensDistortionOptions struct {
	// Center.
	Center *osb.Vector2
	// Convergence [range -100..100].
	Convergence *float64
	// Size [range 0..400].
	Size *float64
}

// Request to create the `Lens Flare` Generate effect.
type CreateLensFlareOptions struct {
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// Flare Brightness [range 0..300].
	FlareBrightness *float64
	// Flare Center.
	FlareCenter *osb.Vector2
	// Flare Color.
	FlareColor *osb.Color4
	// Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
	LensType *int64
	// Spike Color.
	SpikeColor *osb.Color4
	// Spike Length [range 0..400].
	SpikeLength *float64
	// Spike Rotation.
	SpikeRotation *float64
}

// Request to create the `Levels (Individual Controls)` Color Correction effect.
type CreateLevelsIndividualControlsOptions struct {
	// Alpha Gamma [range 0..10].
	AlphaAlphaGamma *float64
	// Alpha Input Black [range -10000..10000].
	AlphaAlphaInBlack *float64
	// Alpha Input White [range -10000..10000].
	AlphaAlphaInWhite *float64
	// Alpha Output Black [range -10000..10000].
	AlphaAlphaOutBlack *float64
	// Alpha Output White [range -10000..10000].
	AlphaAlphaOutWhite *float64
	// Blue Gamma [range 0..10].
	BlueBlueGamma *float64
	// Blue Input Black [range -10000..10000].
	BlueBlueInBlack *float64
	// Blue Input White [range -10000..10000].
	BlueBlueInWhite *float64
	// Blue Output Black [range -10000..10000].
	BlueBlueOutBlack *float64
	// Blue Output White [range -10000..10000].
	BlueBlueOutWhite *float64
	// Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	ClipToOutputBlack *int64
	// Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	ClipToOutputWhite *int64
	// Green Gamma [range 0..10].
	GreenGreenGamma *float64
	// Green Input Black [range -10000..10000].
	GreenGreenInBlack *float64
	// Green Input White [range -10000..10000].
	GreenGreenInWhite *float64
	// Green Output Black [range -10000..10000].
	GreenGreenOutBlack *float64
	// Green Output White [range -10000..10000].
	GreenGreenOutWhite *float64
	// Red Gamma [range 0..10].
	RedRedGamma *float64
	// Red Input Black [range -10000..10000].
	RedRedInBlack *float64
	// Red Input White [range -10000..10000].
	RedRedInWhite *float64
	// Red Output Black [range -10000..10000].
	RedRedOutBlack *float64
	// Red Output White [range -10000..10000].
	RedRedOutWhite *float64
	// Gamma [range 0..10].
	RgbRgbGamma *float64
	// Input Black [range -10000..10000].
	RgbRgbInBlack *float64
	// Input White [range -10000..10000].
	RgbRgbInWhite *float64
	// Output Black [range -10000..10000].
	RgbRgbOutBlack *float64
	// Output White [range -10000..10000].
	RgbRgbOutWhite *float64
}

// Request to create the `Levels` Color Correction effect.
type CreateLevelsOptions struct {
	// Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	AlphaClipToOutputBlack *int64
	// Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	AlphaClipToOutputWhite *int64
	// Alpha Gamma [range 0.1..10].
	AlphaGamma *float64
	// Alpha Input Black [range -1..2].
	AlphaInBlack *float64
	// Alpha Input White [range -1..2].
	AlphaInWhite *float64
	// Alpha Output Black [range -1..2].
	AlphaOutBlack *float64
	// Alpha Output White [range -1..2].
	AlphaOutWhite *float64
	// Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	BlueClipToOutputBlack *int64
	// Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	BlueClipToOutputWhite *int64
	// Blue Gamma [range 0.1..10].
	BlueGamma *float64
	// Blue Input Black [range -1..2].
	BlueInBlack *float64
	// Blue Input White [range -1..2].
	BlueInWhite *float64
	// Blue Output Black [range -1..2].
	BlueOutBlack *float64
	// Blue Output White [range -1..2].
	BlueOutWhite *float64
	// Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
	Channel *int64
	// Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	ClipToOutputBlack *int64
	// Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	ClipToOutputWhite *int64
	// Gamma [range 0.1..10].
	Gamma *float64
	// Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	GreenClipToOutputBlack *int64
	// Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	GreenClipToOutputWhite *int64
	// Green Gamma [range 0.1..10].
	GreenGamma *float64
	// Green Input Black [range -1..2].
	GreenInBlack *float64
	// Green Input White [range -1..2].
	GreenInWhite *float64
	// Green Output Black [range -1..2].
	GreenOutBlack *float64
	// Green Output White [range -1..2].
	GreenOutWhite *float64
	// Input Black [range -1..2].
	InBlack *float64
	// Input White [range -1..2].
	InWhite *float64
	// Output Black [range -1..2].
	OutBlack *float64
	// Output White [range -1..2].
	OutWhite *float64
	// Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
	RedClipToOutputBlack *int64
	// Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
	RedClipToOutputWhite *int64
	// Red Gamma [range 0.1..10].
	RedGamma *float64
	// Red Input Black [range -1..2].
	RedInBlack *float64
	// Red Input White [range -1..2].
	RedInWhite *float64
	// Red Output Black [range -1..2].
	RedOutBlack *float64
	// Red Output White [range -1..2].
	RedOutWhite *float64
}

// Request to create the `Light Rays` Generate effect.
type CreateLightRaysOptions struct {
	// Allow Brightening.
	AllowBrightening *bool
	// Center.
	Center *osb.Vector2
	// Color.
	Color *osb.Color4
	// Color from Source.
	ColorFromSource *bool
	// Direction (0: Away From Center, 1: Toward Center).
	Direction *int64
	// Intensity [range 0..600].
	Intensity *float64
	// Radius [range 0..4000].
	Radius *float64
	// Shape (0: Round, 1: Square).
	Shape *int64
	// Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).
	TransferMode *int64
	// Warp Softness [range 0..400].
	WarpSoftness *float64
}

// Request to create the `Light Sweep` Generate effect.
type CreateLightSweepOptions struct {
	// Center.
	Center *osb.Vector2
	// Direction.
	Direction *float64
	// Edge Intensity [range 0..500].
	EdgeIntensity *float64
	// Edge Thickness [range 0..100].
	EdgeThickness *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Reception (0: Add, 1: Composite, 2: Cutout).
	LightReceptionMode *int64
	// Shape (0: Linear, 1: Smooth, 2: Sharp).
	Shape *int64
	// Sweep Intensity [range 0..500].
	SweepIntensity *float64
	// Width [range 0..4000].
	Width *float64
}

// Request to create the `Light Wipe` Transition effect.
type CreateLightWipeOptions struct {
	// Center.
	Center *osb.Vector2
	// Color.
	Color *osb.Color4
	// Color from Source.
	ColorFromSource *bool
	// Completion [range 0..100].
	Completion *float64
	// Direction.
	Direction *float64
	// Intensity [range 0..1000].
	Intensity *float64
	// Reverse Transition.
	Reverse *bool
	// Shape (0: Doors, 1: Round, 2: Square).
	Shape *int64
}

// Request to create the `Lightning` Obsolete effect.
type CreateLightningOptions struct {
	// Amplitude [range 0..1000].
	Amplitude *float64
	// Blending Mode (0: Normal, 1: Add, 2: Screen).
	BlendingMode *int64
	// Branch Angle.
	BranchAngle *float64
	// Branching [range 0..1].
	Branching *float64
	// Branch Seg. Length [range 0..2].
	BranchSegLength *float64
	// Branch Segments [range 1..32].
	BranchSegments *float64
	// Branch Width [range 0..1].
	BranchWidth *float64
	// Core Width [range 0..1].
	CoreWidth *float64
	// Detail Amplitude [range 0..1].
	DetailAmplitude *float64
	// Detail Level [range 0..6].
	DetailLevel *float64
	// End Point.
	EndPoint *osb.Vector2
	// Fixed Endpoint.
	FixedEndpoint *bool
	// Inside Color.
	InsideColor *osb.Color4
	// Outside Color.
	OutsideColor *osb.Color4
	// Pull Direction.
	PullDirection *float64
	// Pull Force [range -100..100].
	PullForce *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Rebranching [range 0..1].
	Rebranching *float64
	// Rerun At Each Frame.
	RerunAtEachFrame *bool
	// Segments [range 1..64].
	Segments *float64
	// Speed [range -100..100].
	Speed *float64
	// Stability [range 0..1].
	Stability *float64
	// Start Point.
	StartPoint *osb.Vector2
	// Width [range 0..100].
	Width *float64
	// Width Variation [range 0..1].
	WidthVariation *float64
}

// Request to create the `Line Removal` Keying effect.
type CreateLineRemovalOptions struct {
	// Frame Offset [range -100..100].
	FrameOffset *float64
	// Mirror Blend [range 0..100].
	MirrorBlend *float64
	// Point A.
	PointA *osb.Vector2
	// Point B.
	PointB *osb.Vector2
	// Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
	RemovalStyle *int64
	// Slope [range 0..100].
	Slope *float64
	// Thickness [range 0..100].
	Thickness *float64
}

// Request to create the `Line Sweep` Transition effect.
type CreateLineSweepOptions struct {
	// Completion [range 0..100].
	Completion *float64
	// Direction.
	Direction *float64
	// Flip Direction.
	FlipDirection *bool
	// Slant [range -500..500].
	Slant *float64
	// Thickness [range 1..500].
	Thickness *float64
}

// Request to create the `Linear Color Key` Keying effect.
type CreateLinearColorKeyOptions struct {
	// Key Color.
	KeyColor *osb.Color4
	// Key Operation (0: Key Colors, 1: Keep Colors).
	KeyOperation *int64
	// Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
	MatchColors *int64
	// Matching Softness [range 0..100].
	Softness *float64
	// Matching Tolerance [range 0..100].
	Tolerance *float64
	// View (0: Final Output, 1: Source Only, 2: Matte Only).
	View *int64
}

// Request to create the `Linear Wipe` Transition effect.
type CreateLinearWipeOptions struct {
	// Wipe Angle.
	Angle *float64
	// Transition Completion [range 0..100].
	Completion *float64
	// Feather [range 0..32000].
	Feather *float64
}

// Request to create the `Liquid Particles` Simulation effect.
type CreateLiquidParticlesOptions struct {
	// Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
	Animation *int64
	// Birth Rate [range 0..20].
	BirthRate *float64
	// Blob Birth Size [range 0..10].
	BlobBirthSize *float64
	// Blob Death Size [range 0..10].
	BlobDeathSize *float64
	// Blob Influence [range 0..400].
	BlobInfluence *float64
	// Direction.
	Direction *float64
	// Extra [range 0..10].
	Extra *float64
	// Gravity [range -20..20].
	Gravity *float64
	// Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).
	InfluenceMap *int64
	// Light Color.
	LightLightColor *osb.Color4
	// Light Direction.
	LightLightDirection *float64
	// Light Height [range -100..100].
	LightLightHeight *float64
	// Light Intensity [range 0..400].
	LightLightIntensity *float64
	// Light Position.
	LightLightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightLightType *int64
	// Using (0: Effect Light, 1: Comp Lights).
	LightUsing *int64
	// Longevity (sec) [range 0..100].
	Longevity *float64
	// Producer.
	Producer *osb.Vector2
	// Radius X [range 0..2000].
	RadiusX *float64
	// Radius Y [range 0..2000].
	RadiusY *float64
	// Resistance [range 0..20].
	Resistance *float64
	// Ambient [range -200..200].
	ShadingAmbient *float64
	// Diffuse [range 0..200].
	ShadingDiffuse *float64
	// Material Opacity [range 0..100].
	ShadingMaterialOpacity *float64
	// Metal [range 0..100].
	ShadingMetal *float64
	// Roughness [range 0.001..1].
	ShadingRoughness *float64
	// Specular [range 0..200].
	ShadingSpecular *float64
	// Velocity [range -20..20].
	Velocity *float64
}

// Request to create the `Liquify` Distort effect.
type CreateLiquifyOptions struct {
	// Brush Pressure [range 1..100].
	BrushPressure *float64
	// Brush Size [range 1..600].
	BrushSize *float64
	// Distortion Display Quality (0: Draft, 1: Smooth).
	DistortionDisplayQuality *int64
	// Distortion Mesh Offset.
	DistortionMeshOffset *osb.Vector2
	// Distortion Percentage [range 0..200].
	DistortionPercentage *float64
	// Freeze Area Mask.
	FreezeAreaMask *float64
	// Mesh Color.
	MeshColor *osb.Color4
	// Mesh Size (0: Small, 1: Medium, 2: Large).
	MeshSize *int64
	// Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).
	ReconstructionMode *int64
	// Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw).
	Tool *int64
	// Turbulent Jitter [range 1..100].
	TurbulentJitter *float64
	// View Freeze Area Mask.
	ViewFreezeAreaMask *bool
	// View Mesh.
	ViewMesh *bool
}

// Request to create the `Luma Key` Obsolete effect.
type CreateLumaKeyOptions struct {
	// Edge Feather [range 0..100].
	EdgeFeather *float64
	// Edge Thin [range -5..5].
	EdgeThin *float64
	// Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar).
	KeyType *int64
	// Threshold [range 0..255].
	Threshold *float64
	// Tolerance [range 0..255].
	Tolerance *float64
}

// Request to create the `Luminance Image Wipe` Transition effect.
type CreateLuminanceImageWipeOptions struct {
	// Auto Softness.
	AutoSoftness *bool
	// Blur [range 0..200].
	Blur *float64
	// Border Softness [range 0..100].
	BorderSoftness *float64
	// Completion [range 0..100].
	Completion *float64
	// Inverse Gradient.
	InverseGradient *bool
	// Layer.
	Layer *int32
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation).
	Property *int64
}

// Request to create the `Magnify` Distort effect.
type CreateMagnifyOptions struct {
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).
	BlendingMode *int64
	// Center.
	Center *osb.Vector2
	// Feather [range 0..4000].
	Feather *float64
	// Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).
	Link *int64
	// Magnification [range 1..10000].
	Magnification *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Resize Layer.
	ResizeLayer *bool
	// Scaling (0: Standard, 1: Soft, 2: Scatter).
	Scaling *int64
	// Shape (0: Circle, 1: Square).
	Shape *int64
	// Size [range 0..4000].
	Size *float64
}

// Request to create the `Match Grain` Noise & Grain effect.
type CreateMatchGrainOptions struct {
	// Animate Smoothly.
	AnimationAnimateSmoothly *bool
	// Animation Speed [range 0..100].
	AnimationAnimationSpeed *float64
	// Random Seed [range 0..100000].
	AnimationRandomSeed *float64
	// Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
	ApplicationBlendingMode *int64
	// Blue Highlights [range 0..10].
	ApplicationChannelBalanceBlueHighlights *float64
	// Blue Midtones [range 0..10].
	ApplicationChannelBalanceBlueMidtones *float64
	// Blue Shadows [range 0..10].
	ApplicationChannelBalanceBlueShadows *float64
	// Green Highlights [range 0..10].
	ApplicationChannelBalanceGreenHighlights *float64
	// Green Midtones [range 0..10].
	ApplicationChannelBalanceGreenMidtones *float64
	// Green Shadows [range 0..10].
	ApplicationChannelBalanceGreenShadows *float64
	// Red Highlights [range 0..10].
	ApplicationChannelBalanceRedHighlights *float64
	// Red Midtones [range 0..10].
	ApplicationChannelBalanceRedMidtones *float64
	// Red Shadows [range 0..10].
	ApplicationChannelBalanceRedShadows *float64
	// Highlights [range 0..10].
	ApplicationHighlights *float64
	// Midpoint [range 0..1].
	ApplicationMidpoint *float64
	// Midtones [range 0..10].
	ApplicationMidtones *float64
	// Shadows [range 0..10].
	ApplicationShadows *float64
	// Amount [range 0..100].
	BlendWithOriginalAmount *float64
	// Blur Matte [range 0..1000].
	BlendWithOriginalBlurMatte *float64
	// Invert Match.
	BlendWithOriginalColorMatchingInvertMatch *bool
	// Match Color Using (0: RGB, 1: Hue, 2: Chroma).
	BlendWithOriginalColorMatchingMatchColorUsing *int64
	// Matching Color.
	BlendWithOriginalColorMatchingMatchingColor *osb.Color4
	// Matching Softness [range 0..100].
	BlendWithOriginalColorMatchingMatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	BlendWithOriginalColorMatchingMatchingTolerance *float64
	// Combine Match and Mask Using (0: Add, 1: Multiply).
	BlendWithOriginalCombineMatchAndMaskUsing *int64
	// If Mask Size Differs (0: Center, 1: Stretch to Fit).
	BlendWithOriginalMaskingLayerIfMaskSizeDiffers *int64
	// Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
	BlendWithOriginalMaskingLayerMaskingMode *int64
	// Mask Layer.
	BlendWithOriginalMaskingLayerMaskLayer *int32
	// Blue Balance [range 0..10].
	ColorBlueBalance *float64
	// Green Balance [range 0..10].
	ColorGreenBalance *float64
	// Monochromatic.
	ColorMonochromatic *bool
	// Red Balance [range 0..10].
	ColorRedBalance *float64
	// Saturation [range 0..10].
	ColorSaturation *float64
	// Tint Amount [range 0..1].
	ColorTintAmount *float64
	// Tint Color.
	ColorTintColor *osb.Color4
	// Compensate for Existing Noise [range 0..100].
	CompensateForExistingNoise *float64
	// Noise Source Layer.
	NoiseSourceLayer *int32
	// Box Color.
	PreviewRegionBoxColor *osb.Color4
	// Center.
	PreviewRegionCenter *osb.Vector2
	// Height [range 1..10000].
	PreviewRegionHeight *float64
	// Show Box.
	PreviewRegionShowBox *bool
	// Width [range 1..10000].
	PreviewRegionWidth *float64
	// 1 [range 0..10].
	SamplingIntensityIntensity1 *float64
	// 10 [range 0..10].
	SamplingIntensityIntensity10 *float64
	// 2 [range 0..10].
	SamplingIntensityIntensity2 *float64
	// 3 [range 0..10].
	SamplingIntensityIntensity3 *float64
	// 4 [range 0..10].
	SamplingIntensityIntensity4 *float64
	// 5 [range 0..10].
	SamplingIntensityIntensity5 *float64
	// 6 [range 0..10].
	SamplingIntensityIntensity6 *float64
	// 7 [range 0..10].
	SamplingIntensityIntensity7 *float64
	// 8 [range 0..10].
	SamplingIntensityIntensity8 *float64
	// 9 [range 0..10].
	SamplingIntensityIntensity9 *float64
	// 1.
	SamplingNoiseSamplePointsPoint1 *osb.Vector2
	// 10.
	SamplingNoiseSamplePointsPoint10 *osb.Vector2
	// 2.
	SamplingNoiseSamplePointsPoint2 *osb.Vector2
	// 3.
	SamplingNoiseSamplePointsPoint3 *osb.Vector2
	// 4.
	SamplingNoiseSamplePointsPoint4 *osb.Vector2
	// 5.
	SamplingNoiseSamplePointsPoint5 *osb.Vector2
	// 6.
	SamplingNoiseSamplePointsPoint6 *osb.Vector2
	// 7.
	SamplingNoiseSamplePointsPoint7 *osb.Vector2
	// 8.
	SamplingNoiseSamplePointsPoint8 *osb.Vector2
	// 9.
	SamplingNoiseSamplePointsPoint9 *osb.Vector2
	// Number of Samples [range 1..500].
	SamplingNumberOfSamples *float64
	// Sample Box Color.
	SamplingSampleBoxColor *osb.Color4
	// Sample Size [range 3..64].
	SamplingSampleSize *float64
	// Sampling Process (0: Automatic, 1: Manual).
	SamplingSamplingProcess *int64
	// Source Frame [range -1..100000].
	SamplingSourceFrame *float64
	// Aspect Ratio [range 0.05..20].
	TweakingAspectRatio *float64
	// Blue Intensity [range 0..10].
	TweakingChannelIntensitiesBlueIntensity *float64
	// Green Intensity [range 0..10].
	TweakingChannelIntensitiesGreenIntensity *float64
	// Red Intensity [range 0..10].
	TweakingChannelIntensitiesRedIntensity *float64
	// Blue Size [range 0..10].
	TweakingChannelSizeBlueSize *float64
	// Green Size [range 0..10].
	TweakingChannelSizeGreenSize *float64
	// Red Size [range 0..10].
	TweakingChannelSizeRedSize *float64
	// Intensity [range 0..100].
	TweakingIntensity *float64
	// Size [range 0.05..100].
	TweakingSize *float64
	// Softness [range 0..100].
	TweakingSoftness *float64
	// Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
	ViewingMode *int64
}

// Request to create the `Matte Choker` Matte effect.
type CreateMatteChokerOptions struct {
	// Choke 1 [range -127..127].
	Choke1 *float64
	// Choke 2 [range -127..127].
	Choke2 *float64
	// Geometric Softness 1 [range 0..1000].
	GeometricSoftness1 *float64
	// Geometric Softness 2 [range 0..1000].
	GeometricSoftness2 *float64
	// Gray Level Softness 1 [range 0..100].
	GrayLevelSoftness1 *float64
	// Gray Level Softness 2 [range 0..100].
	GrayLevelSoftness2 *float64
	// Iterations [range 1..100].
	Iterations *float64
}

// Request to create the `Median (Legacy)` Noise & Grain effect.
type CreateMedianLegacyOptions struct {
	// Operate On Alpha Channel.
	OperateOnAlphaChannel *bool
	// Radius [range 0..255].
	Radius *float64
}

// Request to create the `Median` Noise & Grain effect.
type CreateMedianOptions struct {
	// Operate On Alpha Channel.
	OperateOnAlpha *bool
	// Radius [range 0..255].
	Radius *float64
}

// Request to create the `Mesh Warp` Distort effect.
type CreateMeshWarpOptions struct {
	// Columns [range 1..31].
	Columns *float64
	// Quality [range 1..10].
	Quality *float64
	// Rows [range 1..31].
	Rows *float64
}

// Request to create the `Minimax` Channel effect.
type CreateMinimaxOptions struct {
	// Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).
	Channel *int64
	// Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).
	Direction *int64
	// Don't Shrink Edges.
	DontShrinkEdges *bool
	// Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum).
	Operation *int64
	// Radius [range 0..500].
	Radius *float64
}

// Request to create the `Mirror` Distort effect.
type CreateMirrorOptions struct {
	// Reflection Angle.
	Angle *float64
	// Reflection Center.
	Center *osb.Vector2
}

// Request to create the `Modulator` Audio effect.
type CreateModulatorOptions struct {
	// Amplitude Modulation [range 0..100].
	AmplitudeModulation *float64
	// Modulation Depth [range 0..100].
	ModulationDepth *float64
	// Modulation Rate [range 0..100].
	ModulationRate *float64
	// Modulation Type (0: Sine, 1: Triangle).
	ModulationType *int64
}

// Request to create the `Mosaic` Stylize effect.
type CreateMosaicOptions struct {
	// Horizontal Blocks [range 1..4000].
	Horizontal *float64
	// Sharp Colors.
	SharpColors *bool
	// Vertical Blocks [range 1..4000].
	Vertical *float64
}

// Request to create the `Motion Tile` Stylize effect.
type CreateMotionTileOptions struct {
	// Horizontal Phase Shift.
	HorizontalPhaseShift *bool
	// Mirror Edges.
	MirrorEdges *bool
	// Output Height [range 1..1000].
	OutputHeight *float64
	// Output Width [range 1..1000].
	OutputWidth *float64
	// Phase.
	Phase *float64
	// Tile Center.
	TileCenter *osb.Vector2
	// Tile Height [range 1..1000].
	TileHeight *float64
	// Tile Width [range 1..1000].
	TileWidth *float64
}

// Request to create the `Multi-Tone Tint` Color Correction effect.
type CreateMultiToneTintOptions struct {
	// Blend w. Original [range 0..100].
	Blend *float64
	// Brights.
	Brights *osb.Color4
	// Darktones.
	Darktones *osb.Color4
	// Highlights.
	Highlights *osb.Color4
	// Midtones.
	Midtones *osb.Color4
	// Shadows.
	Shadows *osb.Color4
	// Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
	Tones *int64
}

// Request to create the `Noise Alpha` Noise & Grain effect.
type CreateNoiseAlphaOptions struct {
	// Amount [range 0..100].
	Amount *float64
	// Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
	Noise *int64
	// Cycle [range 1..100].
	NoiseOptionsCycle *float64
	// Cycle Noise.
	NoiseOptionsCycleNoise *bool
	// Noise Phase.
	NoisePhase *float64
	// Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
	OriginalAlpha *int64
	// Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
	Overflow *int64
	// Random Seed [range 0..100000].
	RandomSeed *float64
}

// Request to create the `Noise HLS Auto` Noise & Grain effect.
type CreateNoiseHLSAutoOptions struct {
	// Grain Size [range 0..100].
	GrainSize *float64
	// Hue [range 0..1000].
	Hue *float64
	// Lightness [range 0..1000].
	Lightness *float64
	// Noise (0: Uniform, 1: Squared, 2: Grain).
	Noise *int64
	// Noise Animation Speed [range 0..1000].
	NoiseAnimationSpeed *float64
	// Saturation [range 0..1000].
	Saturation *float64
}

// Request to create the `Noise HLS` Noise & Grain effect.
type CreateNoiseHLSOptions struct {
	// Grain Size [range 0..100].
	GrainSize *float64
	// Hue [range 0..1000].
	Hue *float64
	// Lightness [range 0..1000].
	Lightness *float64
	// Noise (0: Uniform, 1: Squared, 2: Grain).
	Noise *int64
	// Noise Phase.
	NoisePhase *float64
	// Saturation [range 0..1000].
	Saturation *float64
}

// Request to create the `Noise` Noise & Grain effect.
type CreateNoiseOptions struct {
	// Amount of Noise [range 0..100].
	Amount *float64
	// Clip Result Values.
	Clip *bool
	// Use Color Noise.
	Color *bool
}

// Request to create the `Numbers` Text effect.
type CreateNumbersOptions struct {
	// Composite On Original.
	CompositeOnOriginal *bool
	// Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
	FillAndStrokeDisplayOptions *int64
	// Fill Color.
	FillAndStrokeFillColor *osb.Color4
	// Position.
	FillAndStrokePosition *osb.Vector2
	// Stroke Color.
	FillAndStrokeStrokeColor *osb.Color4
	// Stroke Width [range 0..50].
	FillAndStrokeStrokeWidth *float64
	// Current Time/Date.
	FormatCurrentTimeDate *bool
	// Decimal Places [range 0..10].
	FormatDecimalPlaces *float64
	// Random Values.
	FormatRandomValues *bool
	// Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
	FormatType *int64
	// Value/Offset/Random Max [range -30000..30000].
	FormatValue *float64
	// Proportional Spacing.
	ProportionalSpacing *bool
	// Size [range 0..512].
	Size *float64
	// Tracking [range -100..100].
	Tracking *float64
}

// Request to create the `OCIO CDL Transform` Color Correction effect.
type CreateOCIOCDLTransformOptions struct {
	// CCC ID.
	CccId *string
	// Direction (0: Forward, 1: Inverse).
	Direction *int64
	// File.
	File *string
	// Offset Blue [range -100..100].
	OffsetBlue *float64
	// Offset Green [range -100..100].
	OffsetGreen *float64
	// Offset Red [range -100..100].
	OffsetRed *float64
	// Power Blue [range 0..100].
	PowerBlue *float64
	// Power Green [range 0..100].
	PowerGreen *float64
	// Power Red [range 0..100].
	PowerRed *float64
	// Saturation [range 0..100].
	Saturation *float64
	// Slope Blue [range 0..100].
	SlopeBlue *float64
	// Slope Green [range 0..100].
	SlopeGreen *float64
	// Slope Red [range 0..100].
	SlopeRed *float64
	// Style (0: ASC CDL v1.2, 1: No Clamp).
	Style *int64
}

// Request to create the `OCIO Color Space Transform` Color Correction effect.
type CreateOCIOColorSpaceTransformOptions struct {
	// Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
	Config *int64
	// Config File (.ocio).
	ConfigFile *string
	// Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
	Destination *int64
	// Destination (config name).
	DestinationName *string
	// Direction (0: Forward, 1: Inverse).
	Direction *int64
	// Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
	Source *int64
	// Source (config name).
	SourceName *string
}

// Request to create the `OCIO Display Transform` Color Correction effect.
type CreateOCIODisplayTransformOptions struct {
	// Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
	Config *int64
	// Config File (.ocio).
	ConfigFile *string
	// Direction (0: Forward, 1: Inverse).
	Direction *int64
	// Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
	Display *int64
	// Display (config name).
	DisplayName *string
	// Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
	Source *int64
	// Source (config name).
	SourceName *string
	// View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
	View *int64
	// View (config name).
	ViewName *string
}

// Request to create the `OCIO File Transform` Color Correction effect.
type CreateOCIOFileTransformOptions struct {
	// CCC ID.
	CccId *string
	// Direction (0: Forward, 1: Inverse).
	Direction *int64
	// File.
	File *string
	// Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
	Interpolation *int64
}

// Request to create the `OCIO Look Transform` Color Correction effect.
type CreateOCIOLookTransformOptions struct {
	// Configuration (0: Built-in (EffectCraft minimal)).
	Config *int64
	// Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
	Destination *int64
	// Direction (0: Forward, 1: Inverse).
	Direction *int64
	// Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
	Look *int64
	// Looks.
	Looks *string
	// Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
	Source *int64
}

// Request to create the `Object Matte` Matte effect.
type CreateObjectMatteOptions struct {
	// Box Bottom Right.
	BoxBottomRight *osb.Vector2
	// Box Top Left.
	BoxTopLeft *osb.Vector2
	// Invert.
	Invert *bool
	// Contrast [range 0..100].
	ObjectMatteContrast *float64
	// Feather [range 0..100].
	ObjectMatteFeather *float64
	// Shift Edge [range -100..100].
	ObjectMatteShiftEdge *float64
	// Object Point.
	ObjectPoint *osb.Vector2
	// Frames After [range 0..600].
	ObjectTrackingFramesAfter *float64
	// Frames Before [range 0..600].
	ObjectTrackingFramesBefore *float64
	// Reference Frame.
	ObjectTrackingReferenceFrame *float64
	// Track Object.
	ObjectTrackingTrackObject *bool
	// Use Box.
	UseBox *bool
	// View (0: Final Output, 1: Matte).
	View *int64
}

// Request to create the `Offset` Distort effect.
type CreateOffsetOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Shift Center To.
	Shift *osb.Vector2
}

// Request to create the `Optics Compensation` Distort effect.
type CreateOpticsCompensationOptions struct {
	// Field Of View (FOV) [range 0..180].
	FieldOfView *float64
	// FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal).
	FovOrientation *int64
	// Optimal Pixels (Invalidates Resize).
	OptimalPixels *bool
	// Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).
	Resize *int64
	// Reverse Lens Distortion.
	ReverseLensDistortion *bool
	// View Center.
	ViewCenter *osb.Vector2
}

// Request to create the `Organic Displacement` Distort effect.
type CreateOrganicDisplacementOptions struct {
	// Ambient [range 0..200].
	Ambient *float64
	// Blob Layer.
	BlobLayer *int32
	// Cut Away [range 0..100].
	CutAway *float64
	// Diffuse [range 0..200].
	Diffuse *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Direction.
	LightDirection *float64
	// Light Height [range 0..100].
	LightHeight *float64
	// Light Intensity [range 0..1000].
	LightIntensity *float64
	// Light Position.
	LightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightType *int64
	// Metal [range 0..100].
	Metal *float64
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
	Property *int64
	// Roughness [range 0.001..1].
	Roughness *float64
	// Softness [range 0..500].
	Softness *float64
	// Specular [range 0..200].
	Specular *float64
	// Using (0: Effect Light, 1: AE Lights).
	Using *int64
}

// Request to create the `Out-of-Range Display` Utility effect.
type CreateOutOfRangeDisplayOptions struct {
	// Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
	Channel *int64
	// Highlight Color.
	HighlightColor *osb.Color4
}

// Request to create the `PS Arbitrary Map` Color Correction effect.
type CreatePSArbitraryMapOptions struct {
	// Apply Phase Map To Alpha.
	ApplyPhaseMapToAlpha *bool
	// Phase [range -1000..1000].
	Phase *float64
}

// Request to create the `Page Curl` Distort effect.
type CreatePageCurlOptions struct {
	// Back Page.
	BackPage *int32
	// Back Opacity [range 0..100].
	BackPageOpacity *float64
	// Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner).
	Controls *int64
	// Fold Direction.
	FoldDirection *float64
	// Fold Position.
	FoldPosition *osb.Vector2
	// Fold Radius [range 0..1000].
	FoldRadius *float64
	// Light Direction.
	LightDirection *float64
	// Paper Color.
	PaperColor *osb.Color4
	// Render (0: Front & Back Page, 1: Back Page, 2: Front Page).
	Render *int64
}

// Request to create the `Paint Beads` Generate effect.
type CreatePaintBeadsOptions struct {
	// Brush Position.
	BrushPosition *osb.Vector2
	// Density [range 0..32].
	Density *float64
	// Light Color.
	LightLightColor *osb.Color4
	// Light Direction.
	LightLightDirection *float64
	// Light Height [range -100..100].
	LightLightHeight *float64
	// Light Intensity [range 0..1000].
	LightLightIntensity *float64
	// Light Position.
	LightLightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightLightType *int64
	// Using (0: Effect Light, 1: AE Lights).
	LightUsing *int64
	// Reflection.
	Reflection *float64
	// Ambient [range 0..200].
	ShadingAmbient *float64
	// Diffuse [range 0..200].
	ShadingDiffuse *float64
	// Metal [range 0..100].
	ShadingMetal *float64
	// Roughness [range 0.001..1].
	ShadingRoughness *float64
	// Specular [range 0..200].
	ShadingSpecular *float64
	// Strength [range 0..100].
	Strength *float64
	// Stroke Width [range 0..500].
	StrokeWidth *float64
	// Style (0: Over Layer, 1: Glue Only).
	Style *int64
	// Time Span (sec) [range 0..60].
	TimeSpan *float64
	// Wobble Height [range 0..1000].
	WobbleHeight *float64
	// Wobble Speed [range -100..100].
	WobbleSpeed *float64
	// Wobble Width [range 0..1000].
	WobbleWidth *float64
}

// Request to create the `Paint Bucket` Generate effect.
type CreatePaintBucketOptions struct {
	// Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).
	BlendingMode *int64
	// Color.
	Color *osb.Color4
	// Feather Softness [range 0..100].
	FeatherSoftness *float64
	// Fill Point.
	FillPoint *osb.Vector2
	// Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
	FillSelector *int64
	// Invert Fill.
	InvertFill *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Spread Radius [range 0..100].
	SpreadRadius *float64
	// Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
	Stroke *int64
	// Stroke Width [range 0..100].
	StrokeWidth *float64
	// Tolerance [range 0..255].
	Tolerance *float64
	// View Threshold.
	ViewThreshold *bool
}

// Request to create the `Paint` Paint effect.
type CreatePaintOptions struct {
	// Paint on Transparent.
	OnTransparent *bool
}

// Request to create the `Palette Map` Stylize effect.
type CreatePaletteMapOptions struct {
	// Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).
	ColorLoop *int64
	// Flow Layer.
	FlowLayer *int32
	// Phase.
	Phase *float64
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
	Property *int64
	// Sample A.
	SampleA *osb.Vector2
	// Sample B.
	SampleB *osb.Vector2
	// Smoothness [range 0..200].
	Smoothness *float64
}

// Request to create the `Parametric EQ` Audio effect.
type CreateParametricEQOptions struct {
	// Band 1 Bandwidth [range 1..100].
	Band1Bandwidth *float64
	// Band 1 Boost/Cut [range -24..24].
	Band1BoostCut *float64
	// Band 1 Enabled.
	Band1Enable *bool
	// Band 1 Frequency [range 20..20000].
	Band1Frequency *float64
	// Band 2 Bandwidth [range 1..100].
	Band2Bandwidth *float64
	// Band 2 Boost/Cut [range -24..24].
	Band2BoostCut *float64
	// Band 2 Enabled.
	Band2Enable *bool
	// Band 2 Frequency [range 20..20000].
	Band2Frequency *float64
	// Band 3 Bandwidth [range 1..100].
	Band3Bandwidth *float64
	// Band 3 Boost/Cut [range -24..24].
	Band3BoostCut *float64
	// Band 3 Enabled.
	Band3Enable *bool
	// Band 3 Frequency [range 20..20000].
	Band3Frequency *float64
}

// Request to create the `Particle Emitter 2D` Simulation effect.
type CreateParticleEmitter2DOptions struct {
	// Birth Rate [range 0..100].
	BirthRate *float64
	// Longevity (sec) [range 0..100].
	Longevity *float64
	// Birth Color.
	ParticleBirthColor *osb.Color4
	// Birth Size [range 0..20].
	ParticleBirthSize *float64
	// Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).
	ParticleColorMap *int64
	// Death Color.
	ParticleDeathColor *osb.Color4
	// Death Size [range 0..20].
	ParticleDeathSize *float64
	// Max Opacity [range 0..100].
	ParticleMaxOpacity *float64
	// Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
	ParticleOpacityMap *int64
	// Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
	ParticleParticleType *int64
	// Size Variation [range 0..100].
	ParticleSizeVariation *float64
	// Source Alpha Inheritance.
	ParticleSourceAlphaInheritance *bool
	// Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
	ParticleTransferMode *int64
	// Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
	PhysicsAnimation *int64
	// Direction.
	PhysicsDirection *float64
	// Extra [range 0..10].
	PhysicsExtra *float64
	// Gravity [range -20..20].
	PhysicsGravity *float64
	// Inherit Velocity % [range -100..100].
	PhysicsInheritVelocity *float64
	// Resistance [range 0..20].
	PhysicsResistance *float64
	// Velocity [range -20..20].
	PhysicsVelocity *float64
	// Position.
	ProducerPosition *osb.Vector2
	// Radius X [range 0..2000].
	ProducerRadiusX *float64
	// Radius Y [range 0..2000].
	ProducerRadiusY *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
}

// Request to create the `Particle Emitter 3D` Simulation effect.
type CreateParticleEmitter3DOptions struct {
	// Birth Rate [range 0..100].
	BirthRate *float64
	// Composite With Original.
	ExtrasCompositeWithOriginal *bool
	// Distance [range 0.01..100].
	ExtrasDepthCueDistance *float64
	// Fog Color.
	ExtrasDepthCueFogColor *osb.Color4
	// Type (0: None, 1: Fade, 2: Fog).
	ExtrasDepthCueType *int64
	// Distance [range 0..100].
	ExtrasEffectCameraDistance *float64
	// FOV [range 1..179].
	ExtrasEffectCameraFov *float64
	// Rotation X.
	ExtrasEffectCameraRotationX *float64
	// Rotation Y.
	ExtrasEffectCameraRotationY *float64
	// Rotation Z.
	ExtrasEffectCameraRotationZ *float64
	// Hold Particle Release.
	ExtrasHoldParticleRelease *bool
	// Light X [range -1..1].
	ExtrasLightDirectionLightX *float64
	// Light Y [range -1..1].
	ExtrasLightDirectionLightY *float64
	// Light Z [range -1..1].
	ExtrasLightDirectionLightZ *float64
	// Random Seed [range 0..10000].
	ExtrasRandomSeed *float64
	// Longevity (sec) [range 0..100].
	Longevity *float64
	// Birth Color.
	ParticleBirthColor *osb.Color4
	// Birth Size [range 0..10].
	ParticleBirthSize *float64
	// Color Map (0: Birth to Death, 1: Custom).
	ParticleColorMap *int64
	// Color At 25%.
	ParticleCustomColorMapColorAt25 *osb.Color4
	// Color At 50%.
	ParticleCustomColorMapColorAt50 *osb.Color4
	// Color At 75%.
	ParticleCustomColorMapColorAt75 *osb.Color4
	// Color At Birth.
	ParticleCustomColorMapColorAtBirth *osb.Color4
	// Color At Death.
	ParticleCustomColorMapColorAtDeath *osb.Color4
	// Death Color.
	ParticleDeathColor *osb.Color4
	// Death Size [range 0..10].
	ParticleDeathSize *float64
	// Max Opacity [range 0..100].
	ParticleMaxOpacity *float64
	// Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).
	ParticleOpacityMap *int64
	// Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).
	ParticleParticleType *int64
	// Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).
	ParticleRotationAxis *int64
	// Initial Rotation.
	ParticleRotationInitial *float64
	// Random Initial Rotation [range 0..360].
	ParticleRotationInitialVariation *float64
	// Rotation Speed (°/s) [range -3600..3600].
	ParticleRotationSpeed *float64
	// Random Rotation Speed [range 0..100].
	ParticleRotationSpeedVariation *float64
	// Size Variation [range 0..100].
	ParticleSizeVariation *float64
	// Align To Direction.
	ParticleTextureAlignToDirection *bool
	// Scatter [range 0..100].
	ParticleTextureScatter *float64
	// Texture Layer.
	ParticleTextureTextureLayer *int32
	// Texture Time (0: Current, 1: Birth).
	ParticleTextureTextureTime *int64
	// Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).
	ParticleTransferMode *int64
	// Volume Shade (approx.) [range 0..100].
	ParticleVolumeShade *float64
	// Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni).
	PhysicsAnimation *int64
	// Axis X [range -1..1].
	PhysicsDirectionAxisAxisX *float64
	// Axis Y [range -1..1].
	PhysicsDirectionAxisAxisY *float64
	// Axis Z [range -1..1].
	PhysicsDirectionAxisAxisZ *float64
	// Extra [range 0..10].
	PhysicsExtra *float64
	// Extra Angle.
	PhysicsExtraAngle *float64
	// Bounce Spread [range 0..100].
	PhysicsFloorBounceSpread *float64
	// Bounciness [range 0..200].
	PhysicsFloorBounciness *float64
	// Floor Action (0: None, 1: Bounce, 2: Stick).
	PhysicsFloorFloorAction *int64
	// Floor Position [range -10..10].
	PhysicsFloorFloorPosition *float64
	// Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).
	PhysicsFloorParticleVisibility *int64
	// Random Bounciness [range 0..100].
	PhysicsFloorRandomBounciness *float64
	// Render Animation.
	PhysicsFloorRenderAnimation *bool
	// Gravity [range -10..10].
	PhysicsGravity *float64
	// Gravity X [range -1..1].
	PhysicsGravityVectorGravityX *float64
	// Gravity Y [range -1..1].
	PhysicsGravityVectorGravityY *float64
	// Gravity Z [range -1..1].
	PhysicsGravityVectorGravityZ *float64
	// Inherit Velocity % [range -100..100].
	PhysicsInheritVelocity *float64
	// Resistance [range 0..20].
	PhysicsResistance *float64
	// Velocity [range -10..10].
	PhysicsVelocity *float64
	// Position X [range -10..10].
	ProducerProducerX *float64
	// Position Y [range -10..10].
	ProducerProducerY *float64
	// Position Z [range -10..10].
	ProducerProducerZ *float64
	// Radius X [range 0..10].
	ProducerRadiusX *float64
	// Radius Y [range 0..10].
	ProducerRadiusY *float64
	// Radius Z [range 0..10].
	ProducerRadiusZ *float64
}

// Request to create the `Particle Playground` Simulation effect.
type CreateParticlePlaygroundOptions struct {
	// Direction.
	CannonBarrelAngle *float64
	// Barrel Radius [range -1000..1000].
	CannonBarrelRadius *float64
	// Color.
	CannonCannonColor *osb.Color4
	// Particle Radius [range 0..500].
	CannonCannonParticleRadius *float64
	// Position.
	CannonCannonPosition *osb.Vector2
	// Direction Random Spread [range 0..3600].
	CannonDirectionRandomSpread *float64
	// Particles Per Second [range 0..5000].
	CannonParticlesPerSecond *float64
	// Velocity [range 0..10000].
	CannonVelocity *float64
	// Velocity Random Spread [range 0..5000].
	CannonVelocityRandomSpread *float64
	// Age Feather [range 0..1000].
	EphemeralPropertyMapperAffectsAgeFeather *float64
	// Characters.
	EphemeralPropertyMapperAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	EphemeralPropertyMapperAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	EphemeralPropertyMapperAffectsParticlesFrom *int64
	// Selection Map.
	EphemeralPropertyMapperAffectsSelectionMap *int32
	// Max [range -10000..10000].
	EphemeralPropertyMapperBlueMax *float64
	// Min [range -10000..10000].
	EphemeralPropertyMapperBlueMin *float64
	// Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
	EphemeralPropertyMapperBlueOperator *int64
	// Max [range -10000..10000].
	EphemeralPropertyMapperGreenMax *float64
	// Min [range -10000..10000].
	EphemeralPropertyMapperGreenMin *float64
	// Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
	EphemeralPropertyMapperGreenOperator *int64
	// Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	EphemeralPropertyMapperMapBlueTo *int64
	// Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	EphemeralPropertyMapperMapGreenTo *int64
	// Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	EphemeralPropertyMapperMapRedTo *int64
	// Max [range -10000..10000].
	EphemeralPropertyMapperRedMax *float64
	// Min [range -10000..10000].
	EphemeralPropertyMapperRedMin *float64
	// Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).
	EphemeralPropertyMapperRedOperator *int64
	// Use Layer As Map.
	EphemeralPropertyMapperUseLayerAsMap *int32
	// Age Feather [range 0..1000].
	GravityAffectsAgeFeather *float64
	// Characters.
	GravityAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	GravityAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	GravityAffectsParticlesFrom *int64
	// Selection Map.
	GravityAffectsSelectionMap *int32
	// Direction.
	GravityGravityDirection *float64
	// Force [range 0..10000].
	GravityGravityForce *float64
	// Force Random Spread [range 0..1000].
	GravityGravityForceRandomSpread *float64
	// Color.
	GridGridColor *osb.Color4
	// Height [range 0..20000].
	GridGridHeight *float64
	// Particle Radius [range 0..500].
	GridGridParticleRadius *float64
	// Position.
	GridGridPosition *osb.Vector2
	// Width [range 0..20000].
	GridGridWidth *float64
	// Particles Across [range 0..1000].
	GridParticlesAcross *float64
	// Particles Down [range 0..1000].
	GridParticlesDown *float64
	// Explode Layer.
	LayerExploderExplodeLayer *int32
	// Radius of New Particles [range 0..500].
	LayerExploderRadiusOfNewParticles *float64
	// Velocity Dispersion [range 0..5000].
	LayerExploderVelocityDispersion *float64
	// Age Feather [range 0..1000].
	LayerMapAffectsAgeFeather *float64
	// Characters.
	LayerMapAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	LayerMapAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	LayerMapAffectsParticlesFrom *int64
	// Selection Map.
	LayerMapAffectsSelectionMap *int32
	// Use Layer.
	LayerMapLayerMapLayer *int32
	// Time Offset [range -1000..1000].
	LayerMapTimeOffset *float64
	// Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).
	LayerMapTimeOffsetType *int64
	// Auto-Orient Rotation.
	OptionsAutoOrientRotation *bool
	// Cannon Text.
	OptionsCannonText *string
	// Grid Text.
	OptionsGridText *string
	// Age Feather [range 0..1000].
	ParticleExploderAffectsAgeFeather *float64
	// Characters.
	ParticleExploderAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	ParticleExploderAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	ParticleExploderAffectsParticlesFrom *int64
	// Selection Map.
	ParticleExploderAffectsSelectionMap *int32
	// Radius of New Particles [range 0..500].
	ParticleExploderRadiusOfNewParticles *float64
	// Velocity Dispersion [range 0..5000].
	ParticleExploderVelocityDispersion *float64
	// Age Feather [range 0..1000].
	PersistentPropertyMapperAffectsAgeFeather *float64
	// Characters.
	PersistentPropertyMapperAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	PersistentPropertyMapperAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	PersistentPropertyMapperAffectsParticlesFrom *int64
	// Selection Map.
	PersistentPropertyMapperAffectsSelectionMap *int32
	// Max [range -10000..10000].
	PersistentPropertyMapperBlueMax *float64
	// Min [range -10000..10000].
	PersistentPropertyMapperBlueMin *float64
	// Max [range -10000..10000].
	PersistentPropertyMapperGreenMax *float64
	// Min [range -10000..10000].
	PersistentPropertyMapperGreenMin *float64
	// Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	PersistentPropertyMapperMapBlueTo *int64
	// Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	PersistentPropertyMapperMapGreenTo *int64
	// Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).
	PersistentPropertyMapperMapRedTo *int64
	// Max [range -10000..10000].
	PersistentPropertyMapperRedMax *float64
	// Min [range -10000..10000].
	PersistentPropertyMapperRedMin *float64
	// Use Layer As Map.
	PersistentPropertyMapperUseLayerAsMap *int32
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Age Feather [range 0..1000].
	RepelAffectsAgeFeather *float64
	// Characters.
	RepelAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	RepelAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	RepelAffectsParticlesFrom *int64
	// Selection Map.
	RepelAffectsSelectionMap *int32
	// Force [range -100..100].
	RepelRepelForce *float64
	// Force Radius [range 0..1000].
	RepelRepelForceRadius *float64
	// Age Feather [range 0..1000].
	RepelRepellerAgeFeather *float64
	// Characters.
	RepelRepellerCharacters *string
	// Older/Younger than [range -1000..1000].
	RepelRepellerOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	RepelRepellerParticlesFrom *int64
	// Selection Map.
	RepelRepellerSelectionMap *int32
	// Age Feather [range 0..1000].
	WallAffectsAgeFeather *float64
	// Characters.
	WallAffectsCharacters *string
	// Older/Younger than [range -1000..1000].
	WallAffectsOlderYoungerThan *float64
	// Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).
	WallAffectsParticlesFrom *int64
	// Selection Map.
	WallAffectsSelectionMap *int32
	// Boundary.
	WallWallBoundary *float64
}

// Request to create the `Path Text` Obsolete effect.
type CreatePathTextOptions struct {
	// Fade Time [range 0..100].
	AdvancedFadeTime *float64
	// Baseline Jitter Max [range 0..1000].
	AdvancedJitterSettingsBaselineJitterMax *float64
	// Kerning Jitter Max [range 0..1000].
	AdvancedJitterSettingsKerningJitterMax *float64
	// Rotation Jitter Max [range 0..360].
	AdvancedJitterSettingsRotationJitterMax *float64
	// Scale Jitter Max [range 0..1000].
	AdvancedJitterSettingsScaleJitterMax *float64
	// Visible Characters [range 0..1024].
	AdvancedVisibleCharacters *float64
	// Horizontal Scale [range 1..1000].
	CharacterHorizontalScale *float64
	// Horizontal Shear [range -70..70].
	CharacterHorizontalShear *float64
	// Kerning.
	CharacterKerning *string
	// Character Rotation.
	CharacterOrientationCharacterRotation *float64
	// Character Shear [range -70..70].
	CharacterOrientationCharacterShear *float64
	// Size [range 0..512].
	CharacterSize *float64
	// Tracking [range -100..100].
	CharacterTracking *float64
	// Vertical Scale [range 1..1000].
	CharacterVerticalScale *float64
	// Composite On Original.
	CompositeOnOriginal *bool
	// Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
	FillAndStrokeDisplayOptions *int64
	// Fill Color.
	FillAndStrokeFillColor *osb.Color4
	// Stroke Color.
	FillAndStrokeStrokeColor *osb.Color4
	// Stroke Width [range 0..50].
	FillAndStrokeStrokeWidth *float64
	// Alignment (0: Left, 1: Right, 2: Center, 3: Force).
	ParagraphAlignment *int64
	// Baseline Shift [range -1000..1000].
	ParagraphBaselineShift *float64
	// Left Margin [range -10000..10000].
	ParagraphLeftMargin *float64
	// Line Spacing [range -1000..1000].
	ParagraphLineSpacing *float64
	// Right Margin [range -10000..10000].
	ParagraphRightMargin *float64
	// Tangent 1/Circle Point.
	PathOptionsControlPointsTangent1 *osb.Vector2
	// Tangent 2.
	PathOptionsControlPointsTangent2 *osb.Vector2
	// Vertex 1/Circle Center.
	PathOptionsControlPointsVertex1 *osb.Vector2
	// Vertex 2/Line Right.
	PathOptionsControlPointsVertex2 *osb.Vector2
	// Custom Path [range 0..32].
	PathOptionsCustomPath *float64
	// Reverse Path.
	PathOptionsReversePath *bool
	// Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).
	PathOptionsShapeType *int64
	// Text.
	Text *string
}

// Request to create the `Perspective Pin` Distort effect.
type CreatePerspectivePinOptions struct {
	// Bottom Left.
	BottomLeft *osb.Vector2
	// Bottom Right.
	BottomRight *osb.Vector2
	// Bottom [range -200..1000].
	ExpandBottom *float64
	// Left [range -200..1000].
	ExpandLeft *float64
	// Right [range -200..1000].
	ExpandRight *float64
	// Top [range -200..1000].
	ExpandTop *float64
	// Perspective [range 0..100].
	Perspective *float64
	// Top Left.
	TopLeft *osb.Vector2
	// Top Right.
	TopRight *osb.Vector2
	// Unstretch.
	Unstretch *bool
}

// Request to create the `Photo Filter` Color Correction effect.
type CreatePhotoFilterOptions struct {
	// Color.
	Color *osb.Color4
	// Density [range 0..100].
	Density *float64
	// Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
	Filter *int64
	// Preserve Luminosity.
	PreserveLuminosity *bool
}

// Request to create the `Pixel Motion Blur` Time effect.
type CreatePixelMotionBlurOptions struct {
	// Shutter Angle [range 0..720].
	ShutterAngle *float64
	// Shutter Control (0: Automatic, 1: Manual).
	ShutterControl *int64
	// Shutter Samples [range 1..64].
	ShutterSamples *float64
	// Vector Detail [range 0..100].
	VectorDetail *float64
}

// Request to create the `Pixel Scatter` Simulation effect.
type CreatePixelScatterOptions struct {
	// Left Twist.
	LeftTwist *float64
	// Right Twist.
	RightTwist *float64
	// Scatter [range 0..1000].
	Scatter *float64
	// Transfer Mode (0: Composite, 1: Add).
	TransferMode *int64
}

// Request to create the `Pixel Shatter` Simulation effect.
type CreatePixelShatterOptions struct {
	// Direction Randomness [range 0..100].
	DirectionRandomness *float64
	// Enable Depth Sort.
	EnableDepthSort *bool
	// Force [range -1000..1000].
	Force *float64
	// Force Center.
	ForceCenter *osb.Vector2
	// Gravity [range -20..20].
	Gravity *float64
	// Grid Spacing [range 1..500].
	GridSpacing *float64
	// Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square).
	Object *int64
	// Speed Randomness [range 0..100].
	SpeedRandomness *float64
	// Spinning.
	Spinning *float64
	// Start Time (sec) [range -1000..1000].
	StartTime *float64
}

// Request to create the `Plastic Shading` Stylize effect.
type CreatePlasticShadingOptions struct {
	// Ambient [range 0..200].
	Ambient *float64
	// Ambient Light Color.
	AmbientLightColor *osb.Color4
	// Bump Layer.
	BumpLayer *int32
	// Cut Max [range 0..100].
	CutMax *float64
	// Cut Min [range 0..100].
	CutMin *float64
	// Diffuse [range 0..200].
	Diffuse *float64
	// Dust [range 0..100].
	Dust *float64
	// Height [range -100..100].
	Height *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Direction.
	LightDirection *float64
	// Light Height [range -100..100].
	LightHeight *float64
	// Light Intensity [range 0..400].
	LightIntensity *float64
	// Light Position.
	LightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightType *int64
	// Metal [range 0..100].
	Metal *float64
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness).
	Property *int64
	// Roughness [range 0.001..0.5].
	Roughness *float64
	// Softness [range 0..200].
	Softness *float64
	// Specular [range 0..200].
	Specular *float64
	// Using (0: Effect Light, 1: AE Lights).
	Using *int64
}

// Request to create the `Point Control` Expression Controls effect.
type CreatePointControlOptions struct {
	// Point.
	Point *osb.Vector2
}

// Request to create the `Polar Coordinates` Distort effect.
type CreatePolarCoordinatesOptions struct {
	// Type of Conversion (0: Rect to Polar, 1: Polar to Rect).
	Conversion *int64
	// Interpolation [range 0..100].
	Interpolation *float64
}

// Request to create the `Posterize` Stylize effect.
type CreatePosterizeOptions struct {
	// Level [range 2..255].
	Level *float64
}

// Request to create the `Posterize Time` Time effect.
type CreatePosterizeTimeOptions struct {
	// Frame Rate [range 0.1..99].
	FrameRate *float64
}

// Request to create the `Pulsed Ripple` Distort effect.
type CreatePulsedRippleOptions struct {
	// Amplitude [range -1000..1000].
	Amplitude *float64
	// Center.
	Center *osb.Vector2
	// Pulse Level (animate) [range -1000..1000].
	PulseLevel *float64
	// Render Bump As Well.
	RenderBump *bool
	// Time Span (sec) [range 0.01..100].
	TimeSpan *float64
}

// Request to create the `Puppet` Distort effect.
type CreatePuppetOptions struct {
	// Mesh Rotation Refinement [range 0..100].
	Refinement *float64
}

// Request to create the `RGB Threshold` Stylize effect.
type CreateRGBThresholdOptions struct {
	// Blend w. Original [range 0..100].
	Blend *float64
	// Blue Threshold [range 0..255].
	BlueThreshold *float64
	// Green Threshold [range 0..255].
	GreenThreshold *float64
	// Invert Blue Channel.
	InvertBlue *bool
	// Invert Green Channel.
	InvertGreen *bool
	// Invert Red Channel.
	InvertRed *bool
	// Red Threshold [range 0..255].
	RedThreshold *float64
}

// Request to create the `Radial Blur` Blur & Sharpen effect.
type CreateRadialBlurOptions struct {
	// Amount [range 0..1000].
	Amount *float64
	// Antialiasing (Best Quality) (0: Low, 1: High).
	Antialiasing *int64
	// Center.
	Center *osb.Vector2
	// Random Seed [range 0..100000].
	RandomSeed *float64
	// Type (0: Spin, 1: Zoom).
	Type *int64
}

// Request to create the `Radial Light Burst` Generate effect.
type CreateRadialLightBurstOptions struct {
	// Burst (0: Straight, 1: Fade, 2: Center).
	Burst *int64
	// Center.
	Center *osb.Vector2
	// Color.
	Color *osb.Color4
	// Halo Alpha.
	HaloAlpha *bool
	// Intensity [range 0..600].
	Intensity *float64
	// Ray Length [range 0..100].
	RayLength *float64
	// Set Color.
	SetColor *bool
}

// Request to create the `Radial Scale Wipe` Transition effect.
type CreateRadialScaleWipeOptions struct {
	// Center.
	Center *osb.Vector2
	// Completion [range 0..100].
	Completion *float64
	// Reverse Transition.
	Reverse *bool
}

// Request to create the `Radial Shadow` Perspective effect.
type CreateRadialShadowOptions struct {
	// Shadow Color.
	Color *osb.Color4
	// Color Influence [range 0..100].
	ColorInfluence *float64
	// Light Source.
	LightSource *osb.Vector2
	// Opacity [range 0..100].
	Opacity *float64
	// Projection Distance [range 0..1000].
	ProjectionDistance *float64
	// Render (0: Regular, 1: Glass Edge).
	Render *int64
	// Resize Layer.
	ResizeLayer *bool
	// Shadow Only.
	ShadowOnly *bool
	// Softness [range 0..1000].
	Softness *float64
}

// Request to create the `Radial Wipe` Transition effect.
type CreateRadialWipeOptions struct {
	// Wipe Center.
	Center *osb.Vector2
	// Transition Completion [range 0..100].
	Completion *float64
	// Feather [range 0..32000].
	Feather *float64
	// Start Angle.
	StartAngle *float64
	// Wipe (0: Clockwise, 1: Counterclockwise, 2: Both).
	Wipe *int64
}

// Request to create the `Radio Waves` Generate effect.
type CreateRadioWavesOptions struct {
	// Contour [range 0..100].
	ImageContourContour *float64
	// Invert Input.
	ImageContourInvertInput *bool
	// Pre-Blur [range 0..100].
	ImageContourPreBlur *float64
	// Source Center.
	ImageContourSourceCenter *osb.Vector2
	// Source Layer.
	ImageContourSourceLayer *int32
	// Tolerance [range 0..100].
	ImageContourTolerance *float64
	// Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
	ImageContourValueChannel *int64
	// Value Threshold [range 0..255].
	ImageContourValueThreshold *float64
	// Parameters Are Set At (0: Birth, 1: Each Frame).
	ParametersAreSetAt *int64
	// Curve Size [range 0..100].
	PolygonCurveSize *float64
	// Curvyness [range -100..100].
	PolygonCurvyness *float64
	// Sides [range 3..64].
	PolygonSides *float64
	// Star.
	PolygonStar *bool
	// Star Depth [range -1..1].
	PolygonStarDepth *float64
	// Producer Point.
	ProducerPoint *osb.Vector2
	// Render Quality [range 1..10].
	RenderQuality *float64
	// Mask.
	WaveMaskMask *float64
	// Direction.
	WaveMotionDirection *float64
	// Expansion [range 0..10000].
	WaveMotionExpansion *float64
	// Frequency [range 0.01..100].
	WaveMotionFrequency *float64
	// Lifespan (sec) [range 0.01..100].
	WaveMotionLifespan *float64
	// Orientation.
	WaveMotionOrientation *float64
	// Reflection.
	WaveMotionReflection *bool
	// Spin [range -3600..3600].
	WaveMotionSpin *float64
	// Velocity [range 0..10000].
	WaveMotionVelocity *float64
	// Color.
	WaveStrokeColor *osb.Color4
	// End Width [range 0..1000].
	WaveStrokeEndWidth *float64
	// Fade-in Time [range 0..100].
	WaveStrokeFadeInTime *float64
	// Fade-out Time [range 0..100].
	WaveStrokeFadeOutTime *float64
	// Opacity [range 0..100].
	WaveStrokeOpacity *float64
	// Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
	WaveStrokeProfile *int64
	// Start Width [range 0..1000].
	WaveStrokeStartWidth *float64
	// Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
	WaveType *int64
}

// Request to create the `Rainfall` Simulation effect.
type CreateRainfallOptions struct {
	// Influence % [range 0..100].
	BackgroundReflectionInfluence *float64
	// Spread Height [range 0..1000].
	BackgroundReflectionSpreadHeight *float64
	// Spread Width [range 0..1000].
	BackgroundReflectionSpreadWidth *float64
	// Color.
	Color *osb.Color4
	// Composite With Original.
	CompositeWithOriginal *bool
	// Drops [range 0..100000].
	Drops *float64
	// Appearance (0: Refracting, 1: Soft Solid).
	ExtrasAppearance *int64
	// Embed Depth % [range 0..100].
	ExtrasEmbedDepth *float64
	// Ground Level % [range 0..100].
	ExtrasGroundLevel *float64
	// Offset.
	ExtrasOffset *osb.Vector2
	// Random Seed [range 0..10000].
	ExtrasRandomSeed *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Scene Depth [range 0..20000].
	SceneDepth *float64
	// Size [range 0..50].
	Size *float64
	// Speed [range 0..20000].
	Speed *float64
	// Spread [range 0..1000].
	Spread *float64
	// Transfer Mode (0: Composite, 1: Lighten).
	TransferMode *int64
	// Wind [range -10000..10000].
	Wind *float64
	// Variation % (Wind) [range 0..100].
	WindVariation *float64
}

// Request to create the `Reduce Interlace Flicker` Obsolete effect.
type CreateReduceInterlaceFlickerOptions struct {
	// Softness [range 0..100].
	Softness *float64
}

// Request to create the `Refine Hard Matte` Matte effect.
type CreateRefineHardMatteOptions struct {
	// Alpha Contrast [range 100..1000].
	AlphaContrast *float64
	// Choke [range -100..100].
	Choke *float64
	// Decontaminate Edge Colors.
	Decontaminate *bool
	// Decontamination Amount [range 0..100].
	DecontaminationAmount *float64
	// Extend Where Smoothed.
	ExtendWhereSmoothed *bool
	// Feather [range 0..100].
	Feather *float64
	// Increase Decontamination Radius [range 0..100].
	IncreaseDecontaminationRadius *float64
	// Invert.
	Invert *bool
	// Higher Quality.
	MotionBlurHigherQuality *bool
	// Motion Blur Samples [range 1..64].
	MotionBlurMotionBlurSamples *float64
	// Shutter Angle [range 0..720].
	MotionBlurShutterAngle *float64
	// Additional Edge Radius [range 1..200].
	Radius *float64
	// Reduce Chatter [range 0..100].
	ReduceChatter *float64
	// Smooth [range 0..100].
	Smooth *float64
	// Use Motion Blur.
	UseMotionBlur *bool
	// View Decontamination Map.
	ViewDecontaminationMap *bool
}

// Request to create the `Refine Soft Matte` Matte effect.
type CreateRefineSoftMatteOptions struct {
	// Calculate Edge Details.
	CalculateEdgeDetails *bool
	// Chatter Reduction [range 1..4].
	ChatterReduction *float64
	// Contrast [range 0..100].
	Contrast *float64
	// Decontaminate Edge Colors.
	Decontaminate *bool
	// Decontamination Amount [range 0..100].
	DecontaminationDecontaminationAmount *float64
	// Extend Where Smoothed.
	DecontaminationExtendWhereSmoothed *bool
	// Increase Decontamination Radius [range 0..100].
	DecontaminationIncreaseDecontaminationRadius *float64
	// View Decontamination Map.
	DecontaminationViewDecontaminationMap *bool
	// Feather [range 0..100].
	Feather *float64
	// Invert.
	Invert *bool
	// Higher Quality.
	MotionBlurHigherQuality *bool
	// Motion Blur Samples [range 1..64].
	MotionBlurMotionBlurSamples *float64
	// Shutter Angle [range 0..720].
	MotionBlurShutterAngle *float64
	// Additional Edge Radius [range 1..200].
	Radius *float64
	// Reduce Chatter [range 0..100].
	ReduceChatter *float64
	// Shift Edge [range -100..100].
	ShiftEdge *float64
	// Smooth [range 0..100].
	Smooth *float64
	// Use Motion Blur.
	UseMotionBlur *bool
	// View Edge Region.
	ViewEdgeRegion *bool
}

// Request to create the `Remove Color Matting` Channel effect.
type CreateRemoveColorMattingOptions struct {
	// Background Color.
	BackgroundColor *osb.Color4
	// Clip HDR Values.
	ClipHdr *bool
}

// Request to create the `Remove Grain` Noise & Grain effect.
type CreateRemoveGrainOptions struct {
	// Amount [range 0..100].
	BlendWithOriginalAmount *float64
	// Blur Matte [range 0..1000].
	BlendWithOriginalBlurMatte *float64
	// Invert Match.
	BlendWithOriginalColorMatchingInvertMatch *bool
	// Match Color Using (0: RGB, 1: Hue, 2: Chroma).
	BlendWithOriginalColorMatchingMatchColorUsing *int64
	// Matching Color.
	BlendWithOriginalColorMatchingMatchingColor *osb.Color4
	// Matching Softness [range 0..100].
	BlendWithOriginalColorMatchingMatchingSoftness *float64
	// Matching Tolerance [range 0..100].
	BlendWithOriginalColorMatchingMatchingTolerance *float64
	// Combine Match and Mask Using (0: Add, 1: Multiply).
	BlendWithOriginalCombineMatchAndMaskUsing *int64
	// If Mask Size Differs (0: Center, 1: Stretch to Fit).
	BlendWithOriginalMaskingLayerIfMaskSizeDiffers *int64
	// Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
	BlendWithOriginalMaskingLayerMaskingMode *int64
	// Mask Layer.
	BlendWithOriginalMaskingLayerMaskLayer *int32
	// Chroma Suppression [range 0..10].
	FineTuningChromaSuppression *float64
	// Clean Solid Areas [range 0..1].
	FineTuningCleanSolidAreas *float64
	// Noise Size Bias [range -1..1].
	FineTuningNoiseSizeBias *float64
	// Texture [range 0..1].
	FineTuningTexture *float64
	// Blue Noise Reduction [range 0..100].
	NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction *float64
	// Green Noise Reduction [range 0..100].
	NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction *float64
	// Red Noise Reduction [range 0..100].
	NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction *float64
	// Mode (0: Multichannel, 1: Single Channel).
	NoiseReductionSettingsMode *int64
	// Noise Reduction [range 0..100].
	NoiseReductionSettingsNoiseReduction *float64
	// Passes [range 1..8].
	NoiseReductionSettingsPasses *float64
	// Box Color.
	PreviewRegionBoxColor *osb.Color4
	// Center.
	PreviewRegionCenter *osb.Vector2
	// Height [range 1..10000].
	PreviewRegionHeight *float64
	// Show Box.
	PreviewRegionShowBox *bool
	// Width [range 1..10000].
	PreviewRegionWidth *float64
	// 1.
	SamplingNoiseSamplePointsPoint1 *osb.Vector2
	// 10.
	SamplingNoiseSamplePointsPoint10 *osb.Vector2
	// 2.
	SamplingNoiseSamplePointsPoint2 *osb.Vector2
	// 3.
	SamplingNoiseSamplePointsPoint3 *osb.Vector2
	// 4.
	SamplingNoiseSamplePointsPoint4 *osb.Vector2
	// 5.
	SamplingNoiseSamplePointsPoint5 *osb.Vector2
	// 6.
	SamplingNoiseSamplePointsPoint6 *osb.Vector2
	// 7.
	SamplingNoiseSamplePointsPoint7 *osb.Vector2
	// 8.
	SamplingNoiseSamplePointsPoint8 *osb.Vector2
	// 9.
	SamplingNoiseSamplePointsPoint9 *osb.Vector2
	// Number of Samples [range 1..500].
	SamplingNumberOfSamples *float64
	// Sample Box Color.
	SamplingSampleBoxColor *osb.Color4
	// Sample Size [range 3..256].
	SamplingSampleSize *float64
	// Sampling Process (0: Automatic, 1: Manual).
	SamplingSamplingProcess *int64
	// Source Frame [range -1..100000].
	SamplingSourceFrame *float64
	// Amount [range 0..100].
	TemporalFilteringAmount *float64
	// Enabled.
	TemporalFilteringEnabled *bool
	// Motion Sensitivity [range 0..1].
	TemporalFilteringMotionSensitivity *float64
	// Amount [range 0..500].
	UnsharpMaskAmount *float64
	// Radius [range 0.1..100].
	UnsharpMaskRadius *float64
	// Threshold [range 0..255].
	UnsharpMaskThreshold *float64
	// Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
	ViewingMode *int64
}

// Request to create the `Reshape` Distort effect.
type CreateReshapeOptions struct {
	// Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
	BoundaryMask *int64
	// Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
	DestinationMask *int64
	// Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
	Elasticity *int64
	// Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
	Interpolation *int64
	// Percent [range 0..100].
	Percent *float64
	// Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
	SourceMask *int64
}

// Request to create the `Reverb` Audio effect.
type CreateReverbOptions struct {
	// Brightness [range 0..100].
	Brightness *float64
	// Decay [range 0..100].
	Decay *float64
	// Diffusion [range 0..100].
	Diffusion *float64
	// Dry Out [range 0..100].
	DryOut *float64
	// Reverb Time (milliseconds) [range 1..5000].
	ReverbTime *float64
	// Wet Out [range 0..100].
	WetOut *float64
}

// Request to create the `Ripple` Distort effect.
type CreateRippleOptions struct {
	// Center of Ripple.
	Center *osb.Vector2
	// Type of Conversion (0: Asymmetric, 1: Symmetric).
	Conversion *int64
	// Ripple Phase.
	Phase *float64
	// Radius [range 0..100].
	Radius *float64
	// Wave Speed [range -15..15].
	Speed *float64
	// Wave Height [range 0..400].
	WaveHeight *float64
	// Wave Width [range 1..1000].
	WaveWidth *float64
}

// Request to create the `Rolling Shutter Repair` Distort effect.
type CreateRollingShutterRepairOptions struct {
	// Detailed Analysis.
	AdvancedDetailedAnalysis *bool
	// Method (0: Warp, 1: Pixel Motion).
	AdvancedMethod *int64
	// Pixel Motion Detail [range 0..100].
	AdvancedPixelMotionDetail *float64
	// Rolling Shutter Rate [range 0..100].
	RollingShutterRate *float64
	// Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left).
	ScanDirection *int64
}

// Request to create the `Roto Brush & Refine Edge` Matte effect.
type CreateRotoBrushRefineEdgeOptions struct {
	// Quality (0: Standard, 1: Best).
	Quality *int64
	// Contrast [range 0..100].
	RefineEdgeMatteContrast *float64
	// Decontaminate Edge Colors.
	RefineEdgeMatteDecontaminateEdgeColors *bool
	// Decontamination Amount [range 0..100].
	RefineEdgeMatteDecontaminationDecontaminationAmount *float64
	// Extend Where Smoothed.
	RefineEdgeMatteDecontaminationExtendWhereSmoothed *bool
	// Increase Decontamination Radius [range 0..100].
	RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius *float64
	// View Decontamination Map.
	RefineEdgeMatteDecontaminationViewDecontaminationMap *bool
	// Feather [range 0..100].
	RefineEdgeMatteFeather *float64
	// Higher Quality.
	RefineEdgeMatteMotionBlurHigherQuality *bool
	// Samples [range 1..64].
	RefineEdgeMatteMotionBlurMotionBlurSamples *float64
	// Shutter Angle [range 0..720].
	RefineEdgeMatteMotionBlurShutterAngle *float64
	// Reduce Chatter [range 0..100].
	RefineEdgeMatteReduceChatter *float64
	// Shift Edge [range -100..100].
	RefineEdgeMatteShiftEdge *float64
	// Smooth [range 0..100].
	RefineEdgeMatteSmooth *float64
	// Use Motion Blur.
	RefineEdgeMatteUseMotionBlur *bool
	// Contrast [range 0..100].
	RotoBrushMatteContrast *float64
	// Feather [range 0..100].
	RotoBrushMatteFeather *float64
	// Show Object [range 0..32].
	RotoBrushMatteObject *float64
	// Reduce Chatter [range 0..100].
	RotoBrushMatteReduceChatter *float64
	// Shift Edge [range -100..100].
	RotoBrushMatteShiftEdge *float64
	// Motion Damping [range 0..100].
	RotoBrushPropagationMotionDamping *float64
	// Motion Threshold [range 0..100].
	RotoBrushPropagationMotionThreshold *float64
	// Search Radius [range 0..100].
	RotoBrushPropagationSearchRadius *float64
	// View Search Region.
	RotoBrushPropagationViewSearchRegion *bool
	// Version (0: 1.0, 1: 2.0, 2: 3.0).
	Version *int64
}

// Request to create the `Roughen Edges` Stylize effect.
type CreateRoughenEdgesOptions struct {
	// Border [range 0..500].
	Border *float64
	// Complexity [range 1..10].
	Complexity *float64
	// Edge Color.
	EdgeColor *osb.Color4
	// Edge Sharpness [range 0..10].
	EdgeSharpness *float64
	// Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color).
	EdgeType *int64
	// Evolution.
	Evolution *float64
	// Cycle (in Revolutions) [range 1..1000].
	EvolutionOptionsCycle *float64
	// Cycle Evolution.
	EvolutionOptionsCycleEvolution *bool
	// Random Seed [range 0..10000].
	EvolutionOptionsRandomSeed *float64
	// Fractal Influence [range 0..1].
	FractalInfluence *float64
	// Offset (Turbulence).
	Offset *osb.Vector2
	// Scale [range 10..1000].
	Scale *float64
	// Stretch Width or Height [range -10..10].
	Stretch *float64
}

// Create a sound sample on a layer.
type CreateSampleOptions struct {
	// The target layer name.
	Layer *string
	// The sample path (relative to the mapset).
	Path string
	// The sample time in milliseconds.
	Time float64
	// The sample volume (`0..=100`).
	Volume *float64
}

// NewCreateSampleOptions creates CreateSampleOptions with its required fields populated.
func NewCreateSampleOptions(path string, time float64) CreateSampleOptions {
	return CreateSampleOptions{Path: path, Time: time}
}

// Request to create the `Scale Wipe` Transition effect.
type CreateScaleWipeOptions struct {
	// Center.
	Center *osb.Vector2
	// Direction.
	Direction *float64
	// Stretch [range 0..1000].
	Stretch *float64
}

// Request to create the `Scaled Tiles` Distort effect.
type CreateScaledTilesOptions struct {
	// Blend w. Original [range 0..100].
	BlendWithOriginal *float64
	// Center.
	Center *osb.Vector2
	// Scale [range 1..10000].
	Scale *float64
}

// Request to create the `Scatter` Stylize effect.
type CreateScatterOptions struct {
	// Scatter Amount [range 0..1000].
	Amount *float64
	// Grain (0: Both, 1: Horizontal, 2: Vertical).
	Grain *int64
	// Scatter Randomness.
	RandomizeEveryFrame *bool
}

// Request to create the `Screen Color Key` Keying effect.
type CreateScreenColorKeyOptions struct {
	// Alpha Bias.
	AlphaBias *osb.Color4
	// Despill Bias.
	DespillBias *osb.Color4
	// Brightness [range -100..100].
	EdgeColourCorrectionEdgeBrightness *float64
	// Colour Balance Hue.
	EdgeColourCorrectionEdgeColourBalanceHue *float64
	// Colour Balance Saturation [range 0..100].
	EdgeColourCorrectionEdgeColourBalanceSaturation *float64
	// Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
	EdgeColourCorrectionEdgeColourSuppression *int64
	// Contrast [range -100..100].
	EdgeColourCorrectionEdgeContrast *float64
	// Edge Grow [range 0..100].
	EdgeColourCorrectionEdgeGrow *float64
	// Edge Hardness [range 0..100].
	EdgeColourCorrectionEdgeHardness *float64
	// Saturation [range 0..400].
	EdgeColourCorrectionEdgeSaturation *float64
	// Edge Softness [range 0..100].
	EdgeColourCorrectionEdgeSoftness *float64
	// Suppression Amount [range 0..100].
	EdgeColourCorrectionEdgeSuppressionAmount *float64
	// Suppression Balance [range 0..100].
	EdgeColourCorrectionEdgeSuppressionBalance *float64
	// Enable Edge Colour Correction.
	EdgeColourCorrectionEnableEdgeColourCorrection *bool
	// Brightness [range -100..100].
	ForegroundColourCorrectionBrightness *float64
	// Colour Balance Hue.
	ForegroundColourCorrectionColourBalanceHue *float64
	// Colour Balance Saturation [range 0..100].
	ForegroundColourCorrectionColourBalanceSaturation *float64
	// Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
	ForegroundColourCorrectionColourSuppression *int64
	// Contrast [range -100..100].
	ForegroundColourCorrectionContrast *float64
	// Enable Colour Correction.
	ForegroundColourCorrectionEnableColourCorrection *bool
	// Saturation [range 0..400].
	ForegroundColourCorrectionSaturation *float64
	// Suppression Amount [range 0..100].
	ForegroundColourCorrectionSuppressionAmount *float64
	// Suppression Balance [range 0..100].
	ForegroundColourCorrectionSuppressionBalance *float64
	// Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	InsideMaskInsideMask *int64
	// Inside Mask Softness [range 0..100].
	InsideMaskInsideMaskSoftness *float64
	// Replace Colour.
	InsideMaskInsideReplaceColour *osb.Color4
	// Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
	InsideMaskInsideReplaceMethod *int64
	// Invert.
	InsideMaskInvertInsideMask *bool
	// Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
	InsideMaskSourceAlpha *int64
	// Lock Biases Together.
	LockBiasesTogether *bool
	// Invert.
	OutsideMaskInvertOutsideMask *bool
	// Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
	OutsideMaskOutsideMask *int64
	// Outside Mask Softness [range 0..100].
	OutsideMaskOutsideMaskSoftness *float64
	// Screen Balance [range 0..100].
	ScreenBalance *float64
	// Screen Colour.
	ScreenColour *osb.Color4
	// Screen Gain [range 0..200].
	ScreenGain *float64
	// Clip Black [range 0..100].
	ScreenMatteClipBlack *float64
	// Clip Rollback [range 0..100].
	ScreenMatteClipRollback *float64
	// Clip White [range 0..100].
	ScreenMatteClipWhite *float64
	// Replace Colour.
	ScreenMatteReplaceColour *osb.Color4
	// Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
	ScreenMatteReplaceMethod *int64
	// Screen Despot Black [range 0..100].
	ScreenMatteScreenDespotBlack *float64
	// Screen Despot White [range 0..100].
	ScreenMatteScreenDespotWhite *float64
	// Screen Shrink/Grow [range -100..100].
	ScreenMatteScreenShrinkGrow *float64
	// Screen Softness [range 0..100].
	ScreenMatteScreenSoftness *float64
	// Screen Pre-blur [range 0..100].
	ScreenPreblur *float64
	// Bottom [range 0..100].
	SourceCropsCropBottom *float64
	// Left [range 0..100].
	SourceCropsCropLeft *float64
	// Right [range 0..100].
	SourceCropsCropRight *float64
	// Top [range 0..100].
	SourceCropsCropTop *float64
	// Edge Colour.
	SourceCropsEdgeColour *osb.Color4
	// Edge Colour Alpha [range 0..100].
	SourceCropsEdgeColourAlpha *float64
	// X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
	SourceCropsXMethod *int64
	// Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
	SourceCropsYMethod *int64
	// Unpremultiply Result.
	UnpremultiplyResult *bool
	// View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
	View *int64
}

// Request to create the `Screen Key` Keying effect.
type CreateScreenKeyOptions struct {
	// Clip Black [range 0..100].
	ClipBlack *float64
	// Clip White [range 0..100].
	ClipWhite *float64
	// Despill [range 0..100].
	Despill *float64
	// Edge Colour (0: Screen Subtract, 1: Source).
	EdgeColor *int64
	// Screen Balance [range 0..100].
	ScreenBalance *float64
	// Screen Colour.
	ScreenColor *osb.Color4
	// Screen Gain [range 0..200].
	ScreenGain *float64
	// Screen Pre-blur [range 0..100].
	ScreenPreblur *float64
	// Screen Shrink/Grow [range -50..50].
	ScreenShrinkGrow *float64
	// Screen Softness [range 0..100].
	ScreenSoftness *float64
	// View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
	View *int64
}

// Request to create the `Scribble` Generate effect.
type CreateScribbleOptions struct {
	// Angle.
	Angle *float64
	// Color.
	Color *osb.Color4
	// Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
	Composite *int64
	// Edge Width [range 0..1000].
	EdgeOptionsEdgeWidth *float64
	// End Cap (0: Round, 1: Butt, 2: Projecting).
	EdgeOptionsEndCap *int64
	// Join (0: Round, 1: Miter, 2: Bevel).
	EdgeOptionsJoin *int64
	// Miter Limit [range 1..100].
	EdgeOptionsMiterLimit *float64
	// End [range 0..100].
	End *float64
	// Fill Paths Sequentially.
	FillPathsSequentially *bool
	// Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
	FillType *int64
	// Mask.
	Mask *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
	Scribble *int64
	// Start [range 0..100].
	Start *float64
	// Start/End Apply To (0: All Strokes, 1: Each Stroke).
	StartEndApplyTo *int64
	// Curviness [range 0..100].
	StrokeOptionsCurviness *float64
	// Curviness Variation [range 0..100].
	StrokeOptionsCurvinessVariation *float64
	// Path Overlap [range -100..100].
	StrokeOptionsPathOverlap *float64
	// Path Overlap Variation [range 0..100].
	StrokeOptionsPathOverlapVariation *float64
	// Spacing [range 0.1..100].
	StrokeOptionsSpacing *float64
	// Spacing Variation [range 0..100].
	StrokeOptionsSpacingVariation *float64
	// Stroke Width [range 0.1..50].
	StrokeWidth *float64
	// Wiggles/Second [range 0..100].
	WigglesPerSecond *float64
	// Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
	WiggleType *int64
}

// Request to create the `Selective Color` Color Correction effect.
type CreateSelectiveColorOptions struct {
	// Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
	Colors *int64
	// Blacks Black [range -100..100].
	DetailsBlacksBlacksBlack *float64
	// Blacks Cyan [range -100..100].
	DetailsBlacksBlacksCyan *float64
	// Blacks Magenta [range -100..100].
	DetailsBlacksBlacksMagenta *float64
	// Blacks Yellow [range -100..100].
	DetailsBlacksBlacksYellow *float64
	// Blues Black [range -100..100].
	DetailsBluesBluesBlack *float64
	// Blues Cyan [range -100..100].
	DetailsBluesBluesCyan *float64
	// Blues Magenta [range -100..100].
	DetailsBluesBluesMagenta *float64
	// Blues Yellow [range -100..100].
	DetailsBluesBluesYellow *float64
	// Cyans Black [range -100..100].
	DetailsCyansCyansBlack *float64
	// Cyans Cyan [range -100..100].
	DetailsCyansCyansCyan *float64
	// Cyans Magenta [range -100..100].
	DetailsCyansCyansMagenta *float64
	// Cyans Yellow [range -100..100].
	DetailsCyansCyansYellow *float64
	// Greens Black [range -100..100].
	DetailsGreensGreensBlack *float64
	// Greens Cyan [range -100..100].
	DetailsGreensGreensCyan *float64
	// Greens Magenta [range -100..100].
	DetailsGreensGreensMagenta *float64
	// Greens Yellow [range -100..100].
	DetailsGreensGreensYellow *float64
	// Magentas Black [range -100..100].
	DetailsMagentasMagentasBlack *float64
	// Magentas Cyan [range -100..100].
	DetailsMagentasMagentasCyan *float64
	// Magentas Magenta [range -100..100].
	DetailsMagentasMagentasMagenta *float64
	// Magentas Yellow [range -100..100].
	DetailsMagentasMagentasYellow *float64
	// Neutrals Black [range -100..100].
	DetailsNeutralsNeutralsBlack *float64
	// Neutrals Cyan [range -100..100].
	DetailsNeutralsNeutralsCyan *float64
	// Neutrals Magenta [range -100..100].
	DetailsNeutralsNeutralsMagenta *float64
	// Neutrals Yellow [range -100..100].
	DetailsNeutralsNeutralsYellow *float64
	// Reds Black [range -100..100].
	DetailsRedsRedsBlack *float64
	// Reds Cyan [range -100..100].
	DetailsRedsRedsCyan *float64
	// Reds Magenta [range -100..100].
	DetailsRedsRedsMagenta *float64
	// Reds Yellow [range -100..100].
	DetailsRedsRedsYellow *float64
	// Whites Black [range -100..100].
	DetailsWhitesWhitesBlack *float64
	// Whites Cyan [range -100..100].
	DetailsWhitesWhitesCyan *float64
	// Whites Magenta [range -100..100].
	DetailsWhitesWhitesMagenta *float64
	// Whites Yellow [range -100..100].
	DetailsWhitesWhitesYellow *float64
	// Yellows Black [range -100..100].
	DetailsYellowsYellowsBlack *float64
	// Yellows Cyan [range -100..100].
	DetailsYellowsYellowsCyan *float64
	// Yellows Magenta [range -100..100].
	DetailsYellowsYellowsMagenta *float64
	// Yellows Yellow [range -100..100].
	DetailsYellowsYellowsYellow *float64
	// Method (0: Relative, 1: Absolute).
	Method *int64
}

// Request to create the `Serrated Wipe` Transition effect.
type CreateSerratedWipeOptions struct {
	// Center.
	Center *osb.Vector2
	// Completion [range 0..100].
	Completion *float64
	// Direction.
	Direction *float64
	// Height [range 0..100].
	Height *float64
	// Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).
	Shape *int64
	// Width [range 1..1000].
	Width *float64
}

// Request to create the `Set Channels` Channel effect.
type CreateSetChannelsOptions struct {
	// Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	SetAlphaTo *int64
	// Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	SetBlueTo *int64
	// Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	SetGreenTo *int64
	// Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).
	SetRedTo *int64
	// Source Layer 1.
	SourceLayer1 *int32
	// Source Layer 2.
	SourceLayer2 *int32
	// Source Layer 3.
	SourceLayer3 *int32
	// Source Layer 4.
	SourceLayer4 *int32
	// Stretch Layers to Fit.
	StretchLayersToFit *bool
}

// Request to create the `Set Matte` Channel effect.
type CreateSetMatteOptions struct {
	// Composite Matte with Original.
	CompositeMatteWithOriginal *bool
	// Invert Matte.
	InvertMatte *bool
	// Premultiply Matte Layer.
	PremultiplyMatteLayer *bool
	// Stretch Matte to Fit.
	StretchMatteToFit *bool
	// Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off).
	TakeMatteFrom *int64
	// Take Matte From Layer.
	TakeMatteFromLayer *int32
}

// Request to create the `Shadow/Highlight` Color Correction effect.
type CreateShadowHighlightOptions struct {
	// Auto Amounts.
	AutoAmounts *bool
	// Blend With Original [range 0..100].
	Blend *float64
	// Highlight Amount [range 0..100].
	HighlightAmount *float64
	// Black Clip [range 0..49].
	MoreOptionsBlackClip *float64
	// Color Correction [range -100..100].
	MoreOptionsColorCorrection *float64
	// Highlight Radius [range 0..2500].
	MoreOptionsHighlightRadius *float64
	// Highlight Tonal Width [range 0..100].
	MoreOptionsHighlightTonalWidth *float64
	// Midtone Contrast [range -100..100].
	MoreOptionsMidtoneContrast *float64
	// Shadow Radius [range 0..2500].
	MoreOptionsShadowRadius *float64
	// Shadow Tonal Width [range 0..100].
	MoreOptionsShadowTonalWidth *float64
	// White Clip [range 0..49].
	MoreOptionsWhiteClip *float64
	// Scene Detect.
	SceneDetect *bool
	// Shadow Amount [range 0..100].
	ShadowAmount *float64
	// Temporal Smoothing (seconds) [range 0..4].
	TemporalSmoothing *float64
}

// Request to create the `Sharpen` Blur & Sharpen effect.
type CreateSharpenOptions struct {
	// Sharpen Amount [range 0..4000].
	Amount *float64
}

// Request to create the `Shatter` Simulation effect.
type CreateShatterOptions struct {
	// Z Position [range 0.05..10].
	CameraPositionCameraZ *float64
	// Focal Length [range 1..500].
	CameraPositionFocalLength *float64
	// Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX).
	CameraPositionTransformOrder *int64
	// X Rotation.
	CameraPositionXRotation *float64
	// X, Y Position.
	CameraPositionXyPosition *osb.Vector2
	// Y Rotation.
	CameraPositionYRotation *float64
	// Z Rotation.
	CameraPositionZRotation *float64
	// Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).
	CameraSystem *int64
	// Auto Focal Length.
	CornerPinsAutoFocalLength *bool
	// Focal Length [range 1..500].
	CornerPinsFocalLength *float64
	// Lower Left Corner.
	CornerPinsLowerLeftCorner *osb.Vector2
	// Lower Right Corner.
	CornerPinsLowerRightCorner *osb.Vector2
	// Upper Left Corner.
	CornerPinsUpperLeftCorner *osb.Vector2
	// Upper Right Corner.
	CornerPinsUpperRightCorner *osb.Vector2
	// Depth [range -1..1].
	Force1Force1Depth *float64
	// Position.
	Force1Force1Position *osb.Vector2
	// Radius [range 0..4].
	Force1Force1Radius *float64
	// Strength [range -20..20].
	Force1Force1Strength *float64
	// Depth [range -1..1].
	Force2Force2Depth *float64
	// Position.
	Force2Force2Position *osb.Vector2
	// Radius [range 0..4].
	Force2Force2Radius *float64
	// Strength [range -20..20].
	Force2Force2Strength *float64
	// Gradient Layer.
	GradientGradientLayer *int32
	// Invert Gradient.
	GradientInvertGradient *bool
	// Shatter Threshold [range 0..100].
	GradientShatterThreshold *float64
	// Ambient Light [range 0..2].
	LightingAmbientLight *float64
	// Light Color.
	LightingLightColor *osb.Color4
	// Light Depth [range -10..10].
	LightingLightDepth *float64
	// Light Intensity [range 0..4].
	LightingLightIntensity *float64
	// Light Position.
	LightingLightPosition *osb.Vector2
	// Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).
	LightingLightType *int64
	// Diffuse Reflection [range 0..2].
	MaterialDiffuse *float64
	// Highlight Sharpness [range 1..100].
	MaterialHighlightSharpness *float64
	// Specular Reflection [range 0..2].
	MaterialSpecular *float64
	// Gravity [range 0..100].
	PhysicsGravity *float64
	// Gravity Direction.
	PhysicsGravityDirection *float64
	// Gravity Inclination [range -90..90].
	PhysicsGravityInclination *float64
	// Mass Variance [range 0..100].
	PhysicsMassVariance *float64
	// Randomness [range 0..1].
	PhysicsRandomness *float64
	// Rotation Speed [range 0..5].
	PhysicsRotationSpeed *float64
	// Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).
	PhysicsTumbleAxis *int64
	// Viscosity [range 0..1].
	PhysicsViscosity *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Render (0: All, 1: Layer, 2: Pieces).
	Render *int64
	// Custom Shatter Map.
	ShapeCustomShatterMap *int32
	// Direction.
	ShapeDirection *float64
	// Extrusion Depth [range 0..1].
	ShapeExtrusionDepth *float64
	// Origin.
	ShapeOrigin *osb.Vector2
	// Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).
	ShapePattern *int64
	// Repetitions [range 1..500].
	ShapeRepetitions *float64
	// White Tiles Fixed.
	ShapeWhiteTilesFixed *bool
	// Back Layer.
	TexturesBackLayer *int32
	// Back Mode (0: Color, 1: Layer, 2: Tinted Layer).
	TexturesBackMode *int64
	// Color.
	TexturesColor *osb.Color4
	// Front Layer.
	TexturesFrontLayer *int32
	// Front Mode (0: Color, 1: Layer, 2: Tinted Layer).
	TexturesFrontMode *int64
	// Opacity [range 0..1].
	TexturesOpacity *float64
	// Side Layer.
	TexturesSideLayer *int32
	// Side Mode (0: Color, 1: Layer, 2: Tinted Layer).
	TexturesSideMode *int64
	// View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).
	View *int64
}

// Request to create the `Shift Channels` Channel effect.
type CreateShiftChannelsOptions struct {
	// Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
	TakeAlphaFrom *int64
	// Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
	TakeBlueFrom *int64
	// Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
	TakeGreenFrom *int64
	// Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).
	TakeRedFrom *int64
}

// Request to create the `Simple Choker` Matte effect.
type CreateSimpleChokerOptions struct {
	// Choke Matte [range -100..100].
	ChokeMatte *float64
	// View (0: Final Output, 1: Matte).
	View *int64
}

// Request to create the `Slant` Distort effect.
type CreateSlantOptions struct {
	// Color.
	Color *osb.Color4
	// Floor.
	Floor *osb.Vector2
	// Height [range -1000..1000].
	Height *float64
	// Set Color.
	SetColor *bool
	// Slant [range -1000..1000].
	Slant *float64
	// Stretching.
	Stretching *bool
}

// Request to create the `Slider Control` Expression Controls effect.
type CreateSliderControlOptions struct {
	// Slider [range -1000000..1000000].
	Slider *float64
}

// Request to create the `Smart Blur` Blur & Sharpen effect.
type CreateSmartBlurOptions struct {
	// Mode (0: Normal, 1: Edge Only, 2: Overlay Edge).
	Mode *int64
	// Radius [range 0..100].
	Radius *float64
	// Threshold [range 0..100].
	Threshold *float64
}

// Request to create the `Smear` Distort effect.
type CreateSmearOptions struct {
	// Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
	BoundaryMask *int64
	// Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid).
	Elasticity *int64
	// Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).
	Interpolation *int64
	// Mask Offset.
	MaskOffset *osb.Vector2
	// Mask Rotation.
	MaskRotation *float64
	// Mask Scale [range 1..1000].
	MaskScale *float64
	// Percent [range 0..100].
	Percent *float64
	// Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).
	SourceMask *int64
}

// Request to create the `Snowfall` Simulation effect.
type CreateSnowfallOptions struct {
	// Influence % [range 0..100].
	BackgroundIlluminationInfluence *float64
	// Spread Height [range 0..1000].
	BackgroundIlluminationSpreadHeight *float64
	// Spread Width [range 0..1000].
	BackgroundIlluminationSpreadWidth *float64
	// Color.
	Color *osb.Color4
	// Composite With Original.
	CompositeWithOriginal *bool
	// Embed Depth % [range 0..100].
	ExtrasEmbedDepth *float64
	// Ground Level % [range 0..100].
	ExtrasGroundLevel *float64
	// Offset.
	ExtrasOffset *osb.Vector2
	// Random Seed [range 0..10000].
	ExtrasRandomSeed *float64
	// Flakes [range 0..200000].
	Flakes *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Scene Depth [range 0..20000].
	SceneDepth *float64
	// Size [range 0..50].
	Size *float64
	// Variation % (Size) [range 0..100].
	SizeVariation *float64
	// Speed [range 0..5000].
	Speed *float64
	// Variation % (Speed) [range 0..100].
	SpeedVariation *float64
	// Spread [range 0..1000].
	Spread *float64
	// Transfer Mode (0: Composite, 1: Lighten).
	TransferMode *int64
	// Flake Flatness % [range 0..100].
	WiggleFlakeFlatness *float64
	// Stochastic Wiggle.
	WiggleStochasticWiggle *bool
	// Amount [range 0..100].
	WiggleWiggleAmount *float64
	// Variation % (Amount) [range 0..100].
	WiggleWiggleAmountVariation *float64
	// Frequency [range 0..20].
	WiggleWiggleFrequency *float64
	// Variation % (Frequency) [range 0..100].
	WiggleWiggleFrequencyVariation *float64
	// Wind [range -5000..5000].
	Wind *float64
	// Variation % (Wind) [range 0..100].
	WindVariation *float64
}

// Request to create the `Solid Composite` Channel effect.
type CreateSolidCompositeOptions struct {
	// Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity).
	BlendingMode *int64
	// Color.
	Color *osb.Color4
	// Opacity [range 0..100].
	Opacity *float64
	// Source Opacity [range 0..100].
	SourceOpacity *float64
}

// Request to create the `Source Composite` Channel effect.
type CreateSourceCompositeOptions struct {
	// Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha).
	CompositeOriginal *int64
	// Opacity [range 0..100].
	Opacity *float64
	// RGB Only.
	RgbOnly *bool
	// Top Layer.
	TopLayer *int32
}

// Request to create the `Sphere Wrap` Perspective effect.
type CreateSphereWrapOptions struct {
	// Ambient [range 0..200].
	Ambient *float64
	// Diffuse [range 0..200].
	Diffuse *float64
	// Internal Shadows [range 0..100].
	InternalShadows *float64
	// Light Color.
	LightColor *osb.Color4
	// Light Direction.
	LightDirection *float64
	// Light Height [range -90..90].
	LightHeight *float64
	// Light Intensity [range 0..400].
	LightIntensity *float64
	// Metal [range 0..100].
	Metal *float64
	// Offset.
	Offset *osb.Vector2
	// Radius [range 0..4000].
	Radius *float64
	// Reflection Map.
	ReflectionMap *int32
	// Reflective [range 0..100].
	Reflective *float64
	// Render (0: Full, 1: Outside, 2: Inside).
	Render *int64
	// Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X).
	RotationOrder *int64
	// Rotation X.
	RotationX *float64
	// Rotation Y.
	RotationY *float64
	// Rotation Z.
	RotationZ *float64
	// Roughness [range 0.001..0.5].
	Roughness *float64
	// Specular [range 0..200].
	Specular *float64
	// Transparency Falloff [range 0..100].
	TransparencyFalloff *float64
}

// Request to create the `Spherize` Distort effect.
type CreateSpherizeOptions struct {
	// Center of Sphere.
	Center *osb.Vector2
	// Radius [range 0..2500].
	Radius *float64
}

// Request to create the `Spill Suppressor` Obsolete effect.
type CreateSpillSuppressorOptions struct {
	// Color Accuracy (0: Faster, 1: Better).
	ColorAccuracy *int64
	// Color To Suppress.
	ColorToSuppress *osb.Color4
	// Suppression [range 0..200].
	Suppression *float64
}

// Request to create the `Split Warp` Distort effect.
type CreateSplitWarpOptions struct {
	// Point A.
	PointA *osb.Vector2
	// Point B.
	PointB *osb.Vector2
	// Split [range 0..1000].
	Split *float64
}

// Create a sprite.
type CreateSpriteOptions struct {
	// The target layer name.
	Layer *string
	// The sprite anchor origin.
	Origin osb.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position; omitted means the sprite's default.
	Position *osb.Vector2
}

// NewCreateSpriteOptions creates CreateSpriteOptions with its required fields populated.
func NewCreateSpriteOptions(path string, origin osb.OsbOrigin) CreateSpriteOptions {
	return CreateSpriteOptions{Path: path, Origin: origin}
}

// Request to create the `Starfield` Simulation effect.
type CreateStarfieldOptions struct {
	// Blend w. Original [range 0..100].
	BlendWithOriginal *float64
	// Grid Spacing [range 1..100].
	GridSpacing *float64
	// Phase.
	Phase *float64
	// Scatter [range 0..1000].
	Scatter *float64
	// Shading [range -100..100].
	Shading *float64
	// Size [range 0..1000].
	Size *float64
	// Speed [range -10..10].
	Speed *float64
}

// Request to create the `Stereo 3D Controls` Expression Controls effect.
type CreateStereo3DControlsOptions struct {
	// Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left).
	Configuration *int64
	// Enable Convergence.
	Convergence *bool
	// Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).
	ConvergenceOf *int64
	// Stereo Scene Depth [range 0..100].
	SceneDepth *float64
	// Convergence Z Offset [range -100000..100000].
	ZOffset *float64
}

// Request to create the `Stereo Mixer` Audio effect.
type CreateStereoMixerOptions struct {
	// Invert Phase.
	InvertPhase *bool
	// Left Level [range 0..400].
	LeftLevel *float64
	// Left Pan [range -100..100].
	LeftPan *float64
	// Right Level [range 0..400].
	RightLevel *float64
	// Right Pan [range -100..100].
	RightPan *float64
}

// Request to create the `Strobe Light` Stylize effect.
type CreateStrobeLightOptions struct {
	// Blend With Original [range 0..100].
	BlendWithOriginal *float64
	// Random Seed [range 0..100000].
	RandomSeed *float64
	// Random Strobe Probability [range 0..100].
	RandomStrobeProbability *float64
	// Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).
	Strobe *int64
	// Strobe Color.
	StrobeColor *osb.Color4
	// Strobe Duration (secs) [range 0..30].
	StrobeDuration *float64
	// Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken).
	StrobeOperator *int64
	// Strobe Period (secs) [range 0..30].
	StrobePeriod *float64
}

// Request to create the `Stroke` Generate effect.
type CreateStrokeOptions struct {
	// All Masks.
	AllMasks *bool
	// Brush Hardness [range 0..100].
	BrushHardness *float64
	// Brush Size [range 0..200].
	BrushSize *float64
	// Color.
	Color *osb.Color4
	// End [range 0..100].
	End *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
	PaintStyle *int64
	// Path.
	Path *float64
	// Spacing [range 0..100].
	Spacing *float64
	// Start [range 0..100].
	Start *float64
	// Stroke Sequentially.
	StrokeSequentially *bool
}

// Request to create the `Surface Fibers` Simulation effect.
type CreateSurfaceFibersOptions struct {
	// Constant Mass.
	ConstantMass *bool
	// Density [range 0..10000].
	Density *float64
	// Brightness [range 0..4000].
	HairColorBrightness *float64
	// Color Inheritance [range 0..100].
	HairColorColorInheritance *float64
	// Color.
	HairColorHairColor *osb.Color4
	// Opacity [range 0..100].
	HairColorOpacity *float64
	// Add Noise [range 0..100].
	HairfallMapAddNoise *float64
	// Map Layer.
	HairfallMapMapLayer *int32
	// Map Property (0: Length, 1: Thickness, 2: Density).
	HairfallMapMapProperty *int64
	// Map Softness [range 0..1000].
	HairfallMapMapSoftness *float64
	// Map Strength [range 0..100].
	HairfallMapMapStrength *float64
	// Length [range 0..2000].
	Length *float64
	// Light Direction.
	LightLightDirection *float64
	// Light Intensity [range 0..4000].
	LightLightIntensity *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Ambient [range 0..100].
	ShadingAmbient *float64
	// Diffuse [range 0..100].
	ShadingDiffuse *float64
	// Roughness [range 0..100].
	ShadingRoughness *float64
	// Specular [range 0..100].
	ShadingSpecular *float64
	// Thickness [range 0.05..20].
	Thickness *float64
	// Weight [range -10..10].
	Weight *float64
}

// Request to create the `Surface Spotlight` Perspective effect.
type CreateSurfaceSpotlightOptions struct {
	// Color.
	Color *osb.Color4
	// Cone Angle [range 0.1..89.9].
	ConeAngle *float64
	// Edge Softness [range 0..100].
	EdgeSoftness *float64
	// From.
	From *osb.Vector2
	// Gel Layer.
	GelLayer *int32
	// Height [range 0..1000].
	Height *float64
	// Intensity [range 0..400].
	Intensity *float64
	// Render (0: Light, 1: Light Only).
	Render *int64
	// To.
	To *osb.Vector2
}

// Request to create the `Temporal Blend` Time effect.
type CreateTemporalBlendOptions struct {
	// Backward Steps [range 0..45].
	BackwardSteps *float64
	// Forward Steps [range 0..45].
	ForwardSteps *float64
	// Native Motion Blur (0: Off, 1: On).
	NativeMotionBlur *int64
}

// Request to create the `Temporal Motion Blur` Time effect.
type CreateTemporalMotionBlurOptions struct {
	// Motion Blur Levels [range 2..64].
	MotionBlurLevels *float64
	// Native Motion Blur (0: Off, 1: On).
	NativeMotionBlur *int64
	// Override Shutter Angle.
	OverrideShutterAngle *bool
	// Shutter Angle [range 0..3600].
	ShutterAngle *float64
	// Shutter Phase [range -3600..3600].
	ShutterPhase *float64
}

// Request to create the `Texturize` Stylize effect.
type CreateTexturizeOptions struct {
	// Light Direction.
	LightDirection *float64
	// Texture Contrast [range 0..2].
	TextureContrast *float64
	// Texture Layer.
	TextureLayer *int32
	// Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit).
	TexturePlacement *int64
}

// Request to create the `Threshold` Stylize effect.
type CreateThresholdOptions struct {
	// Level [range 0..255].
	Level *float64
}

// Request to create the `Tile Grid` Distort effect.
type CreateTileGridOptions struct {
	// Cut Tiles.
	CutTiles *bool
	// Horizontal Scale [range 1..1000].
	HorizontalScale *float64
	// Rotation.
	Rotation *float64
	// Tile Size [range 0.5..100].
	TileSize *float64
	// Vertical Scale [range 1..1000].
	VerticalScale *float64
}

// Request to create the `Time Difference` Time effect.
type CreateTimeDifferenceOptions struct {
	// Absolute Difference.
	AbsoluteDifference *bool
	// Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).
	AlphaChannel *int64
	// Contrast [range 0..100].
	Contrast *float64
	// Target.
	TargetLayer *int32
	// Time Offset (sec) [range -30..30].
	TimeOffset *float64
}

// Request to create the `Time Displacement` Time effect.
type CreateTimeDisplacementOptions struct {
	// Time Displacement Layer.
	DisplacementMapLayer *int32
	// Max Displacement Time (sec) [range -30..30].
	MaxDisplacementTime *float64
	// Stretch Map To Fit.
	StretchMap *bool
	// Time Resolution (fps) [range 1..999].
	TimeResolution *float64
}

// Request to create the `Timecode` Text effect.
type CreateTimecodeOptions struct {
	// Box Color.
	BoxColor *osb.Color4
	// Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
	DisplayFormat *int64
	// Drop Frame.
	DropFrame *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Composite on Original.
	RenderOnOriginal *bool
	// Show Box.
	ShowBox *bool
	// Starting Frame [range -1000000..1000000].
	StartingFrame *float64
	// Text Color.
	TextColor *osb.Color4
	// Text Position.
	TextPosition *osb.Vector2
	// Text Size [range 0..512].
	TextSize *float64
	// Time Source (0: Layer Source, 1: Composition, 2: Custom).
	TimeSource *int64
	// Time Units [range 1..120].
	TimeUnits *float64
}

// Request to create the `Timewarp` Time effect.
type CreateTimewarpOptions struct {
	// Adjust Time By (0: Speed, 1: Source Frame).
	AdjustTimeBy *int64
	// Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
	MatteChannel *int64
	// Matte Layer.
	MatteLayer *int32
	// Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
	Method *int64
	// Enable Motion Blur.
	MotionBlurEnableMotionBlur *bool
	// Shutter Angle [range 0..720].
	MotionBlurShutterAngle *float64
	// Shutter Control (0: Automatic, 1: Manual).
	MotionBlurShutterControl *int64
	// Shutter Samples [range 1..64].
	MotionBlurShutterSamples *float64
	// Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
	Show *int64
	// Bottom Crop [range 0..4000].
	SourceCropsBottomCrop *float64
	// Left Crop [range 0..4000].
	SourceCropsLeftCrop *float64
	// Right Crop [range 0..4000].
	SourceCropsRightCrop *float64
	// Top Crop [range 0..4000].
	SourceCropsTopCrop *float64
	// Source Frame [range -100000..100000].
	SourceFrame *float64
	// Speed [range -10000..10000].
	Speed *float64
	// Block Size [range 4..64].
	TuningBlockSize *float64
	// Build From One Image.
	TuningBuildFromOneImage *bool
	// Correct Luminance Changes.
	TuningCorrectLuminanceChanges *bool
	// Error Threshold [range 0..100].
	TuningErrorThreshold *float64
	// Filtering (0: Normal, 1: Extreme).
	TuningFiltering *int64
	// Global Smoothness [range 0..1].
	TuningSmoothingGlobalSmoothness *float64
	// Local Smoothness [range 0..1].
	TuningSmoothingLocalSmoothness *float64
	// Smoothing Iterations [range 0..200].
	TuningSmoothingSmoothingIterations *float64
	// Vector Detail [range 0..100].
	TuningVectorDetail *float64
	// Blue Weighting [range 0..1].
	TuningWeightingBlueWeighting *float64
	// Green Weighting [range 0..1].
	TuningWeightingGreenWeighting *float64
	// Red Weighting [range 0..1].
	TuningWeightingRedWeighting *float64
	// Warp Layer.
	WarpLayer *int32
}

// Request to create the `Tint` Color Correction effect.
type CreateTintOptions struct {
	// Amount to Tint [range 0..100].
	Amount *float64
	// Map Black To.
	Black *osb.Color4
	// Map White To.
	White *osb.Color4
}

// Request to create the `Tone` Audio effect.
type CreateToneOptions struct {
	// Frequency 1 [range 0..22000].
	Frequency1 *float64
	// Frequency 2 [range 0..22000].
	Frequency2 *float64
	// Frequency 3 [range 0..22000].
	Frequency3 *float64
	// Frequency 4 [range 0..22000].
	Frequency4 *float64
	// Frequency 5 [range 0..22000].
	Frequency5 *float64
	// Level [range 0..100].
	Level *float64
	// Waveform Options (0: Sine, 1: Triangle, 2: Saw, 3: Square, 4: White Noise).
	WaveformOptions *int64
}

// Request to create the `Tracked Shape Matte` Matte effect.
type CreateTrackedShapeMatteOptions struct {
	// Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).
	BlendMode *int64
	// Invert.
	Invert *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Render edge width.
	RenderEdgeWidth *bool
	// Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout).
	RenderType *int64
	// Shape colour.
	ShapeColour *osb.Color4
}

// Request to create the `Transform` Distort effect.
type CreateTransformOptions struct {
	// Anchor Point.
	Anchor *osb.Vector2
	// Opacity [range 0..100].
	Opacity *float64
	// Position.
	Position *osb.Vector2
	// Rotation.
	Rotation *float64
	// Sampling (0: Bilinear, 1: Bicubic).
	Sampling *int64
	// Scale Height [range -30000..30000].
	ScaleHeight *float64
	// Scale Width [range -30000..30000].
	ScaleWidth *float64
	// Shutter Angle [range 0..720].
	ShutterAngle *float64
	// Skew [range -70..70].
	Skew *float64
	// Skew Axis.
	SkewAxis *float64
	// Uniform Scale.
	Uniform *bool
	// Use Composition's Shutter Angle.
	UseCompositionShutterAngle *bool
}

// Request to create the `Tritone` Color Correction effect.
type CreateTritoneOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Highlights.
	Highlights *osb.Color4
	// Midtones.
	Midtones *osb.Color4
	// Shadows.
	Shadows *osb.Color4
}

// Request to create the `Turbulent Displace` Distort effect.
type CreateTurbulentDisplaceOptions struct {
	// Amount [range -10000..10000].
	Amount *float64
	// Antialiasing for Best Quality (0: Low, 1: High).
	Antialiasing *int64
	// Complexity [range 1..10].
	Complexity *float64
	// Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).
	Displacement *int64
	// Evolution.
	Evolution *float64
	// Cycle (in Revolutions) [range 1..1000].
	EvolutionOptionsCycle *float64
	// Cycle Evolution.
	EvolutionOptionsCycleEvolution *bool
	// Random Seed [range 0..100000].
	EvolutionOptionsRandomSeed *float64
	// Offset (Turbulence).
	Offset *osb.Vector2
	// Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked).
	Pinning *int64
	// Resize Layer.
	ResizeLayer *bool
	// Size [range 2..4000].
	Size *float64
}

// Request to create the `Turbulent Noise` Noise & Grain effect.
type CreateTurbulentNoiseOptions struct {
	// Blend With Original [range 0..100].
	Blend *float64
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
	BlendingMode *int64
	// Brightness [range -10000..10000].
	Brightness *float64
	// Complexity [range 1..20].
	Complexity *float64
	// Contrast [range 0..10000].
	Contrast *float64
	// Evolution.
	Evolution *float64
	// Random Seed [range 0..100000].
	EvolutionOptionsRandomSeed *float64
	// Turbulence Factor [range 0..10].
	EvolutionOptionsTurbulenceFactor *float64
	// Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
	FractalType *int64
	// Invert.
	Invert *bool
	// Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
	NoiseType *int64
	// Opacity [range 0..100].
	Opacity *float64
	// Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
	Overflow *int64
	// Sub Influence (%) [range 0..100].
	SubSettingsSubInfluence *float64
	// Sub Scaling [range 10..10000].
	SubSettingsSubScaling *float64
	// Offset Turbulence.
	TransformOffset *osb.Vector2
	// Perspective Offset.
	TransformPerspectiveOffset *bool
	// Rotation.
	TransformRotation *float64
	// Scale [range 1..10000].
	TransformScale *float64
	// Scale Height [range 1..10000].
	TransformScaleHeight *float64
	// Scale Width [range 1..10000].
	TransformScaleWidth *float64
	// Uniform Scaling.
	TransformUniformScaling *bool
}

// Request to create the `Twirl (Legacy)` Distort effect.
type CreateTwirlLegacyOptions struct {
	// Angle.
	Angle *float64
	// Twirl Center.
	Center *osb.Vector2
	// Twirl Radius [range 0..100].
	Radius *float64
}

// Request to create the `Twirl` Distort effect.
type CreateTwirlOptions struct {
	// Angle.
	Angle *float64
	// Twirl Center.
	Center *osb.Vector2
	// Twirl Radius [range 0..100].
	Radius *float64
}

// Request to create the `Twist Wipe` Transition effect.
type CreateTwistWipeOptions struct {
	// Axis.
	Axis *float64
	// Backside.
	Backside *int32
	// Center.
	Center *osb.Vector2
	// Completion [range 0..100].
	Completion *float64
	// Shading.
	Shading *bool
}

// Request to create the `Two-Point Bend` Distort effect.
type CreateTwoPointBendOptions struct {
	// Bend.
	Bend *float64
	// Distort (0: Normal, 1: Preserve Length).
	Distort *int64
	// End.
	End *osb.Vector2
	// Render Prestart (0: None, 1: Static).
	RenderPrestart *int64
	// Start.
	Start *osb.Vector2
}

// Request to create the `Unmult` Keying effect.
type CreateUnmultOptions struct {
	// Background Color (0: Black, 1: White).
	BackgroundColor *int64
	// Black Level [range 0..100].
	BlackLevel *float64
	// Clip HDR Results.
	ClipHdrResults *bool
	// Remove Color Matting.
	RemoveColorMatting *bool
	// Softness [range 0..100].
	Softness *float64
	// White Level [range 0..100].
	WhiteLevel *float64
}

// Request to create the `Unsharp Mask` Blur & Sharpen effect.
type CreateUnsharpMaskOptions struct {
	// Amount [range 0..500].
	Amount *float64
	// Radius [range 0.1..500].
	Radius *float64
	// Threshold [range 0..255].
	Threshold *float64
}

// Request to create the `VR Blur` Immersive Video effect.
type CreateVRBlurOptions struct {
	// Blurriness [range 0..1000].
	Blurriness *float64
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Chromatic Aberrations` Immersive Video effect.
type CreateVRChromaticAberrationsOptions struct {
	// Aberration (Blue) [range -100..100].
	AberrationBlue *float64
	// Aberration (Green) [range -100..100].
	AberrationGreen *float64
	// Aberration (Red) [range -100..100].
	AberrationRed *float64
	// Center Pan.
	CenterPan *float64
	// Center Tilt.
	CenterTilt *float64
	// Falloff Distance [range 0..100].
	Falloff *float64
	// Falloff Invert.
	FalloffInvert *bool
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Color Gradients` Immersive Video effect.
type CreateVRColorGradientsOptions struct {
	// Gradient Power [range 0.1..10].
	Blend *float64
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
	BlendingMode *int64
	// Color 1.
	Color1 *osb.Color4
	// Color 2.
	Color2 *osb.Color4
	// Color 3.
	Color3 *osb.Color4
	// Color 4.
	Color4 *osb.Color4
	// Color 5.
	Color5 *osb.Color4
	// Color 6.
	Color6 *osb.Color4
	// Color 7.
	Color7 *osb.Color4
	// Color 8.
	Color8 *osb.Color4
	// Enable Point 1.
	EnablePoint1 *bool
	// Enable Point 2.
	EnablePoint2 *bool
	// Enable Point 3.
	EnablePoint3 *bool
	// Enable Point 4.
	EnablePoint4 *bool
	// Enable Point 5.
	EnablePoint5 *bool
	// Enable Point 6.
	EnablePoint6 *bool
	// Enable Point 7.
	EnablePoint7 *bool
	// Enable Point 8.
	EnablePoint8 *bool
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Gradient Blend [range 0..100].
	GradientBlend *float64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Opacity [range 0..100].
	Opacity *float64
	// Point 1.
	Point1 *osb.Vector2
	// Point 2.
	Point2 *osb.Vector2
	// Point 3.
	Point3 *osb.Vector2
	// Point 4.
	Point4 *osb.Vector2
	// Point 5.
	Point5 *osb.Vector2
	// Point 6.
	Point6 *osb.Vector2
	// Point 7.
	Point7 *osb.Vector2
	// Point 8.
	Point8 *osb.Vector2
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Converter` Immersive Video effect.
type CreateVRConverterOptions struct {
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Invert Rotation.
	InvertRotation *bool
	// Output Frame Width [range 0..16384].
	OutputFrameWidth *float64
	// Pan (Y Axis).
	Pan *float64
	// Roll (Z Axis).
	Roll *float64
	// Source FullDome FOV [range 1..360].
	SourceFullDomeFov *float64
	// Source Horizontal FOV [range 1..360].
	SourceHorizontalFov *float64
	// Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
	SourceProjection *int64
	// Target FullDome FOV [range 1..360].
	TargetFullDomeFov *float64
	// Target Horizontal FOV [range 1..360].
	TargetHorizontalFov *float64
	// Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
	TargetProjection *int64
	// Tilt (X Axis).
	Tilt *float64
}

// Request to create the `VR De-Noise` Immersive Video effect.
type CreateVRDeNoiseOptions struct {
	// Detail [range 0..100].
	Detail *float64
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Noise Level [range 0..100].
	NoiseLevel *float64
	// Noise Type (0: Random Valued, 1: Salt-and-Pepper).
	NoiseType *int64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Digital Glitch` Immersive Video effect.
type CreateVRDigitalGlitchOptions struct {
	// Blue Offset [range -10..10].
	ColorBlueOffset *float64
	// Color Distortion [range 0..100].
	ColorDistortion *float64
	// Color Evolution.
	ColorEvolution *float64
	// Green Offset [range -10..10].
	ColorGreenOffset *float64
	// Red Offset [range -10..10].
	ColorRedOffset *float64
	// Distortion Complexity [range 1..100].
	DistortionComplexity *float64
	// Distortion Evolution.
	DistortionEvolution *float64
	// Distortion Rate [range 0..60].
	DistortionRate *float64
	// Cycle (in Revolutions) [range 1..1000].
	EvolutionOptionsCycle *float64
	// Cycle Evolution.
	EvolutionOptionsCycleEvolution *bool
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Geometric Distortion [range 0..100].
	GeometricDistortion *float64
	// Horizontal Displacement [range 0..400].
	GeometricHorizontalDisplacement *float64
	// Vertical Displacement [range 0..400].
	GeometricVerticalDisplacement *float64
	// Geometry Distortion X [range 0..400].
	GeometryDistortionX *float64
	// Geometry Distortion Y [range 0..400].
	GeometryDistortionY *float64
	// Geometry Distortion Z [range 0..400].
	GeometryDistortionZ *float64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Master Amplitude [range 0..500].
	MasterAmplitude *float64
	// Color Noise [range 0..100].
	NoiseColorNoise *float64
	// Noise Evolution.
	NoiseEvolution *float64
	// Noise Quantity [range 0..100].
	NoiseQuantity *float64
	// Noise Scale [range 1..100].
	NoiseScale *float64
	// Noise Strength [range 0..100].
	NoiseStrength *float64
	// POI Aspect [range 0.01..100].
	PoiAspect *float64
	// POI Scale [range 0..1000].
	PoiScale *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Scanlines [range 0..100].
	Scanlines *float64
	// Scanline Spacing [range 2..100].
	ScanlineSpacing *float64
	// Sub Influence [range 0..100].
	SubSettingsSubInfluence *float64
	// Sub Scaling [range 10..100].
	SubSettingsSubScaling *float64
	// Target Feather [range 0..180].
	TargetFeather *float64
	// Target Pan.
	TargetPan *float64
	// Target Radius [range 0..180].
	TargetRadius *float64
	// Target Tilt.
	TargetTilt *float64
	// Scale X [range 1..10000].
	TransformScaleX *float64
	// Scale Y [range 1..10000].
	TransformScaleY *float64
	// Scale Z [range 1..10000].
	TransformScaleZ *float64
	// Translate X [range -10000..10000].
	TransformTranslateX *float64
	// Translate Y [range -10000..10000].
	TransformTranslateY *float64
	// Translate Z [range -10000..10000].
	TransformTranslateZ *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Fractal Noise` Immersive Video effect.
type CreateVRFractalNoiseOptions struct {
	// Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay).
	BlendingMode *int64
	// Brightness [range -10000..10000].
	Brightness *float64
	// Complexity [range 1..20].
	Complexity *float64
	// Contrast [range 0..10000].
	Contrast *float64
	// Evolution.
	Evolution *float64
	// Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).
	FractalType *int64
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Invert.
	Invert *bool
	// Opacity [range 0..100].
	Opacity *float64
	// Random Seed [range 0..10000].
	RandomSeed *float64
	// Sub Influence [range 0..100].
	SubSettingsSubInfluence *float64
	// Sub Pan (Y Axis).
	SubSettingsSubPan *float64
	// Sub Roll (Z Axis).
	SubSettingsSubRoll *float64
	// Sub Scaling [range 10..100].
	SubSettingsSubScaling *float64
	// Sub Tilt (X Axis).
	SubSettingsSubTilt *float64
	// Pan (Y Axis).
	TransformPan *float64
	// Roll (Z Axis).
	TransformRoll *float64
	// Scale [range 1..10000].
	TransformScale *float64
	// Tilt (X Axis).
	TransformTilt *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Glow` Immersive Video effect.
type CreateVRGlowOptions struct {
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Glow Brightness [range 0..1000].
	GlowBrightness *float64
	// Glow Radius [range 0..1000].
	GlowRadius *float64
	// Glow Saturation [range 0..400].
	GlowSaturation *float64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Luma Threshold [range 0..100].
	LuminanceThreshold *float64
	// Tint Color.
	TintColor *osb.Color4
	// Use Tint Color.
	UseTintColor *bool
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Plane to Sphere` Immersive Video effect.
type CreateVRPlaneToSphereOptions struct {
	// Feather [range 0..100].
	Feather *float64
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Pan (Y Axis).
	Pan *float64
	// Roll (Z Axis).
	Roll *float64
	// Projection Pan (Y Axis).
	RotateProjectionPan *float64
	// Projection Roll (Z Axis).
	RotateProjectionRoll *float64
	// Projection Tilt (X Axis).
	RotateProjectionTilt *float64
	// Scale (Degrees) [range 1..179].
	Scale *float64
	// Stereo Disparity (Degrees) [range -90..90].
	StereoDisparity *float64
	// Tilt (X Axis).
	Tilt *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Rotate Sphere` Immersive Video effect.
type CreateVRRotateSphereOptions struct {
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Invert Rotation.
	InvertRotation *bool
	// Pan (Y Axis).
	Pan *float64
	// Roll (Z Axis).
	Roll *float64
	// Tilt (X Axis).
	Tilt *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Sharpen` Immersive Video effect.
type CreateVRSharpenOptions struct {
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal Field of View [range 1..360].
	HorizontalFieldOfView *float64
	// Sharpen Amount [range 0..100].
	SharpenAmount *float64
	// Vertical Field of View [range 1..180].
	VerticalFieldOfView *float64
}

// Request to create the `VR Sphere to Plane` Immersive Video effect.
type CreateVRSphereToPlaneOptions struct {
	// Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).
	FrameLayout *int64
	// Horizontal FOV [range 1..179].
	HorizontalFov *float64
	// Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)).
	InputFormat *int64
	// Invert Rotation.
	InvertRotation *bool
	// Output Frame Ratio [range 0..20].
	OutputFrameRatio *float64
	// Output Frame Width [range 0..16384].
	OutputFrameWidth *float64
	// Pan (Y Axis).
	Pan *float64
	// Roll (Z Axis).
	Roll *float64
	// Tilt (X Axis).
	Tilt *float64
}

// Request to create the `Variable Radial Blur` Blur & Sharpen effect.
type CreateVariableRadialBlurOptions struct {
	// Amount [range -100..100].
	Amount *float64
	// Center.
	Center *osb.Vector2
	// Quality [range 1..100].
	Quality *float64
	// Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading).
	Type *int64
}

// Request to create the `Vector Blur` Blur & Sharpen effect.
type CreateVectorBlurOptions struct {
	// Amount [range 0..500].
	Amount *float64
	// Angle Offset.
	AngleOffset *float64
	// Map Softness [range 0..100].
	MapSoftness *float64
	// Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
	Property *int64
	// Ridge Smoothness [range 0..100].
	RidgeSmoothness *float64
	// Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
	Type *int64
	// Vector Map.
	VectorMap *int32
}

// Request to create the `Vegas` Generate effect.
type CreateVegasOptions struct {
	// Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
	BlendMode *int64
	// Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
	Channel *int64
	// Rendering: Color.
	Color *osb.Color4
	// Rendering: End Opacity [range 0..1].
	EndOpacity *float64
	// Rendering: Hardness [range 0..1].
	Hardness *float64
	// Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
	IfLayerSizesDiffer *int64
	// Image Contours: Input Layer.
	InputLayer *int32
	// Image Contours: Invert Input.
	InvertInput *bool
	// Segments: Length [range 0..1].
	Length *float64
	// Rendering: Mid-point Opacity [range 0..1].
	MidpointOpacity *float64
	// Rendering: Mid-point Position [range 0..1].
	MidpointPosition *float64
	// Mask/Path: Path.
	Path *float64
	// Image Contours: Pre-Blur [range 0..100].
	PreBlur *float64
	// Segments: Random Phase.
	RandomPhase *bool
	// Segments: Random Seed [range 1..10000].
	RandomSeed *float64
	// Image Contours: Render (0: All Contours, 1: Selected Contour).
	RenderMode *int64
	// Segments: Rotation.
	Rotation *float64
	// Segments: Segment Distribution (0: Bunched, 1: Even).
	SegmentDistribution *int64
	// Segments: Segments [range 1..1000].
	Segments *float64
	// Image Contours: Selected Contour [range 1..1000].
	SelectedContour *float64
	// Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
	ShorterContoursHave *int64
	// Rendering: Start Opacity [range 0..1].
	StartOpacity *float64
	// Stroke (0: Image Contours, 1: Mask/Path).
	Stroke *int64
	// Image Contours: Threshold [range 0..100].
	Threshold *float64
	// Image Contours: Tolerance [range 0..1].
	Tolerance *float64
	// Rendering: Width [range 0..100].
	Width *float64
}

// Request to create the `Venetian Blinds` Transition effect.
type CreateVenetianBlindsOptions struct {
	// Transition Completion [range 0..100].
	Completion *float64
	// Direction.
	Direction *float64
	// Feather [range 0..32000].
	Feather *float64
	// Width [range 1..32000].
	Width *float64
}

// Request to create the `Vibrance` Color Correction effect.
type CreateVibranceOptions struct {
	// Saturation [range -100..100].
	Saturation *float64
	// Vibrance [range -100..100].
	Vibrance *float64
}

// Request to create the `Video Limiter` Color Correction effect.
type CreateVideoLimiterOptions struct {
	// Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
	ClipLevel *int64
	// Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
	ClipMethod *int64
	// Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
	CompressionBeforeClipping *int64
	// Gamut Warning.
	GamutWarning *bool
	// Gamut Warning Color.
	GamutWarningColor *osb.Color4
}

// Request to create the `Vignette` Stylize effect.
type CreateVignetteOptions struct {
	// Amount [range -100..100].
	Amount *float64
	// Angle of View [range 0..179].
	AngleOfView *float64
	// Center.
	Center *osb.Vector2
	// Pin Highlights [range 0..100].
	PinHighlights *float64
}

// Request to create the `Warp Dissolve` Transition effect.
type CreateWarpDissolveOptions struct {
	// Blend Span [range 0..100].
	BlendSpan *float64
	// Completion [range 0..100].
	Completion *float64
	// Layer to Reveal.
	LayerToReveal *int32
	// Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences).
	Reactor *int64
	// Reactor Layer.
	ReactorLayer *int32
	// Smoothness [range 0..200].
	Smoothness *float64
	// Warp Amount [range -1000..1000].
	WarpAmount *float64
	// Warp Direction (0: Joint, 1: Opposing, 2: Twisting).
	WarpDirection *int64
}

// Request to create the `Warp` Distort effect.
type CreateWarpOptions struct {
	// Bend [range -100..100].
	Bend *float64
	// Horizontal Distortion [range -100..100].
	HorizontalDistortion *float64
	// Vertical Distortion [range -100..100].
	VerticalDistortion *float64
	// Warp Axis (0: Horizontal, 1: Vertical).
	WarpAxis *int64
	// Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist).
	WarpStyle *int64
}

// Request to create the `Warp Stabilizer` Distort effect.
type CreateWarpStabilizerOptions struct {
	// Auto-delete Points Across Time.
	AdvancedAutoDeletePoints *bool
	// Crop Less <-> Smooth More [range 0..100].
	AdvancedCropLessSmoothMore *float64
	// Detailed Analysis.
	AdvancedDetailedAnalysis *bool
	// Bottom [range 0..1000].
	AdvancedEdgeCroppingBottom *float64
	// Left [range 0..1000].
	AdvancedEdgeCroppingLeft *float64
	// Right [range 0..1000].
	AdvancedEdgeCroppingRight *float64
	// Top [range 0..1000].
	AdvancedEdgeCroppingTop *float64
	// Fast Analysis.
	AdvancedFastAnalysis *bool
	// Hide Warning Banner.
	AdvancedHideWarningBanner *bool
	// Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).
	AdvancedObjective *int64
	// Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).
	AdvancedRollingShutterRipple *int64
	// Show Track Points.
	AdvancedShowTrackPoints *bool
	// Synthesis Edge Feather [range 0..100].
	AdvancedSynthesizeEdgeFeather *float64
	// Synthesis Input Range (seconds) [range 0..10].
	AdvancedSynthesizeInputRange *float64
	// Target Layer.
	AdvancedTargetLayer *int32
	// Track Point Size [range 0..1000].
	AdvancedTrackPointSize *float64
	// Additional Scale [range 1..1000].
	BordersAdditionalScale *float64
	// Action-safe Margin [range 0..45].
	BordersAutoScaleActionSafeMargin *float64
	// Maximum Scale [range 100..1000].
	BordersAutoScaleMaximumScale *float64
	// Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges).
	BordersFraming *int64
	// Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).
	StabilizationMethod *int64
	// Preserve Scale.
	StabilizationPreserveScale *bool
	// Result (0: Smooth Motion, 1: No Motion).
	StabilizationResult *int64
	// Smoothness [range 0..1000].
	StabilizationSmoothness *float64
}

// Request to create the `Water Ripples` Simulation effect.
type CreateWaterRipplesOptions struct {
	// Displacement [range 0..100].
	Displacement *float64
	// Drip Rate [range 0..200].
	DripRate *float64
	// Light Color.
	LightLightColor *osb.Color4
	// Light Direction.
	LightLightDirection *float64
	// Light Height [range -100..100].
	LightLightHeight *float64
	// Light Intensity [range 0..400].
	LightLightIntensity *float64
	// Light Position.
	LightLightPosition *osb.Vector2
	// Light Type (0: Distant Light, 1: Point Light).
	LightLightType *int64
	// Using (0: Effect Light, 1: Comp Lights).
	LightUsing *int64
	// Longevity (sec) [range 0..30].
	Longevity *float64
	// Ripple Height [range 0..200].
	RippleHeight *float64
	// Rippling.
	Rippling *float64
	// Ambient [range -200..200].
	ShadingAmbient *float64
	// Diffuse [range 0..200].
	ShadingDiffuse *float64
	// Metal [range 0..100].
	ShadingMetal *float64
	// Roughness [range 0.001..1].
	ShadingRoughness *float64
	// Specular [range 0..200].
	ShadingSpecular *float64
	// Spreading [range 0..1000].
	Spreading *float64
}

// Request to create the `Wave Warp` Distort effect.
type CreateWaveWarpOptions struct {
	// Antialiasing (Best Quality) (0: Low, 1: High).
	Antialiasing *int64
	// Direction.
	Direction *float64
	// Wave Height [range -1000..1000].
	Height *float64
	// Phase.
	Phase *float64
	// Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges).
	Pinning *int64
	// Wave Speed [range -100..100].
	Speed *float64
	// Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).
	WaveType *int64
	// Wave Width [range 1..10000].
	Width *float64
}

// Request to create the `Wave World` Simulation effect.
type CreateWaveWorldOptions struct {
	// Ground.
	GroundGround *int32
	// Height [range 0..2].
	GroundHeight *float64
	// Steepness [range 0..2].
	GroundSteepness *float64
	// Wave Strength [range 0..1].
	GroundWaveStrength *float64
	// Brightness [range -1..2].
	HeightMapControlsBrightness *float64
	// Contrast [range 0..4].
	HeightMapControlsContrast *float64
	// Gamma Adjustment [range 0.01..10].
	HeightMapControlsGamma *float64
	// Render Dry Areas As (0: Solid, 1: Transparent).
	HeightMapControlsRenderDryAreasAs *int64
	// Transparency [range 0..1].
	HeightMapControlsTransparency *float64
	// Amplitude [range -5..5].
	Producer1Producer1Amplitude *float64
	// Angle.
	Producer1Producer1Angle *float64
	// Frequency [range 0..30].
	Producer1Producer1Frequency *float64
	// Height/Length [range 0..2].
	Producer1Producer1Length *float64
	// Phase.
	Producer1Producer1Phase *float64
	// Position.
	Producer1Producer1Position *osb.Vector2
	// Type (0: Ring, 1: Line).
	Producer1Producer1Type *int64
	// Width [range 0..2].
	Producer1Producer1Width *float64
	// Amplitude [range -5..5].
	Producer2Producer2Amplitude *float64
	// Angle.
	Producer2Producer2Angle *float64
	// Frequency [range 0..30].
	Producer2Producer2Frequency *float64
	// Height/Length [range 0..2].
	Producer2Producer2Length *float64
	// Phase.
	Producer2Producer2Phase *float64
	// Position.
	Producer2Producer2Position *osb.Vector2
	// Type (0: Ring, 1: Line).
	Producer2Producer2Type *int64
	// Width [range 0..2].
	Producer2Producer2Width *float64
	// Damping [range 0..5].
	SimulationDamping *float64
	// Grid Res Downsamples.
	SimulationGridResDownsamples *bool
	// Grid Resolution [range 1..400].
	SimulationGridResolution *float64
	// Pre-roll (seconds) [range 0..30].
	SimulationPreRoll *float64
	// Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All).
	SimulationReflectEdges *int64
	// Wave Speed [range 0..5].
	SimulationWaveSpeed *float64
	// View (0: Wireframe Preview, 1: Height Map).
	View *int64
	// Horizontal Rotation.
	WireframeControlsHorizontalRotation *float64
	// Vertical Rotation [range 0..90].
	WireframeControlsVerticalRotation *float64
	// Vertical Scale [range 0..10].
	WireframeControlsVerticalScale *float64
}

// Request to create the `Woven Threads` Generate effect.
type CreateWovenThreadsOptions struct {
	// Center.
	Center *osb.Vector2
	// Coverage [range 0..100].
	Coverage *float64
	// Direction.
	Direction *float64
	// Height [range 1..1000].
	Height *float64
	// Overlaps [range 1..20].
	Overlaps *float64
	// Shadowing [range 0..100].
	Shadowing *float64
	// Texture [range 0..100].
	Texture *float64
	// Width [range 1..1000].
	Width *float64
}

// Request to create the `Write-on` Generate effect.
type CreateWriteOnOptions struct {
	// Brush Hardness [range 0..100].
	BrushHardness *float64
	// Brush Opacity [range 0..100].
	BrushOpacity *float64
	// Brush Position.
	BrushPosition *osb.Vector2
	// Brush Size [range 0..200].
	BrushSize *float64
	// Brush Spacing (secs) [range 0.001..5].
	BrushSpacing *float64
	// Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
	BrushTimeProperties *int64
	// Color.
	Color *osb.Color4
	// Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).
	PaintStyle *int64
	// Paint Time Properties (0: None, 1: Opacity, 2: Color).
	PaintTimeProperties *int64
	// Stroke Length (secs) [range 0..30].
	StrokeLength *float64
}

// A curve hit-test request.
type CurveDistanceOptions struct {
	// The curve.
	Curve osb.CurveSpec
	// The query point.
	Point osb.Vector2
}

// NewCurveDistanceOptions creates CurveDistanceOptions with its required fields populated.
func NewCurveDistanceOptions(curve osb.CurveSpec, point osb.Vector2) CurveDistanceOptions {
	return CurveDistanceOptions{Curve: curve, Point: point}
}

// A curve offset request.
type CurveOffsetOptions struct {
	// The curve.
	Curve osb.CurveSpec
	// The signed offset along the curve's local normal.
	Distance float64
}

// NewCurveOffsetOptions creates CurveOffsetOptions with its required fields populated.
func NewCurveOffsetOptions(curve osb.CurveSpec, distance float64) CurveOffsetOptions {
	return CurveOffsetOptions{Curve: curve, Distance: distance}
}

// A curve query at a parametric or arc-length position.
type CurvePointOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The curve.
	Curve osb.CurveSpec
	// The position in `0.0..=1.0`.
	T float64
}

// NewCurvePointOptions creates CurvePointOptions with its required fields populated.
func NewCurvePointOptions(curve osb.CurveSpec, t float64) CurvePointOptions {
	return CurvePointOptions{Curve: curve, T: t}
}

// A curve query.
type CurveOptions struct {
	// The curve.
	Curve osb.CurveSpec
}

// NewCurveOptions creates CurveOptions with its required fields populated.
func NewCurveOptions(curve osb.CurveSpec) CurveOptions {
	return CurveOptions{Curve: curve}
}

// A curve sampling request.
type CurveSampleOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The number of points to sample.
	Count int32
	// The curve.
	Curve osb.CurveSpec
}

// NewCurveSampleOptions creates CurveSampleOptions with its required fields populated.
func NewCurveSampleOptions(curve osb.CurveSpec, count int32) CurveSampleOptions {
	return CurveSampleOptions{Curve: curve, Count: count}
}

// A diagnostics request for the beatmap model.
type DiagnoseBeatmapOptions struct {
	// The beatmap model.
	Beatmap osb.Beatmap
}

// NewDiagnoseBeatmapOptions creates DiagnoseBeatmapOptions with its required fields populated.
func NewDiagnoseBeatmapOptions(beatmap osb.Beatmap) DiagnoseBeatmapOptions {
	return DiagnoseBeatmapOptions{Beatmap: beatmap}
}

// A diagnostics request for the storyboard model.
type DiagnoseStoryboardOptions struct {
	// The storyboard model.
	Storyboard osb.Storyboard
}

// NewDiagnoseStoryboardOptions creates DiagnoseStoryboardOptions with its required fields populated.
func NewDiagnoseStoryboardOptions(storyboard osb.Storyboard) DiagnoseStoryboardOptions {
	return DiagnoseStoryboardOptions{Storyboard: storyboard}
}

// Scale a difficulty setting between min, mid and max across difficulty 0..10.
type DifficultyRangeOptions struct {
	// The difficulty setting value in `0..=10`.
	Difficulty float64
	// The output value at difficulty `10`.
	Max float64
	// The output value at difficulty `5`.
	Mid float64
	// The output value at difficulty `0`.
	Min float64
}

// NewDifficultyRangeOptions creates DifficultyRangeOptions with its required fields populated.
func NewDifficultyRangeOptions(difficulty float64, min float64, mid float64, max float64) DifficultyRangeOptions {
	return DifficultyRangeOptions{Difficulty: difficulty, Min: min, Mid: mid, Max: max}
}

// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
type EasingAmplifyBezierOptions struct {
	// The amplification amount (default `2`).
	Amount *float64
	// The normalized time.
	T float64
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// NewEasingAmplifyBezierOptions creates EasingAmplifyBezierOptions with its required fields populated.
func NewEasingAmplifyBezierOptions(x1 float64, y1 float64, x2 float64, y2 float64, t float64) EasingAmplifyBezierOptions {
	return EasingAmplifyBezierOptions{X1: x1, Y1: y1, X2: x2, Y2: y2, T: t}
}

// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
type EasingAmplifyEasingOptions struct {
	// The amplification amount.
	Amount float64
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingAmplifyEasingOptions creates EasingAmplifyEasingOptions with its required fields populated.
func NewEasingAmplifyEasingOptions(easing osb.OsbEasing, t float64, amount float64) EasingAmplifyEasingOptions {
	return EasingAmplifyEasingOptions{Easing: easing, T: t, Amount: amount}
}

// Evaluate a cubic-bezier easing curve at normalized time t.
type EasingBezierValueOptions struct {
	// The normalized time.
	T float64
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// NewEasingBezierValueOptions creates EasingBezierValueOptions with its required fields populated.
func NewEasingBezierValueOptions(x1 float64, y1 float64, x2 float64, y2 float64, t float64) EasingBezierValueOptions {
	return EasingBezierValueOptions{X1: x1, Y1: y1, X2: x2, Y2: y2, T: t}
}

// Blend the outputs of two easing functions by an amount in 0..1.
type EasingBlendEasingOptions struct {
	// The first easing.
	A osb.OsbEasing
	// The blend amount (default `0.5`).
	Amount *float64
	// The second easing.
	B osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingBlendEasingOptions creates EasingBlendEasingOptions with its required fields populated.
func NewEasingBlendEasingOptions(a osb.OsbEasing, b osb.OsbEasing, t float64) EasingBlendEasingOptions {
	return EasingBlendEasingOptions{A: a, B: b, T: t}
}

// Compose two easing functions as outer(inner(t)).
type EasingComposeEasingOptions struct {
	// The inner easing.
	Inner osb.OsbEasing
	// The outer easing.
	Outer osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingComposeEasingOptions creates EasingComposeEasingOptions with its required fields populated.
func NewEasingComposeEasingOptions(outer osb.OsbEasing, inner osb.OsbEasing, t float64) EasingComposeEasingOptions {
	return EasingComposeEasingOptions{Outer: outer, Inner: inner, T: t}
}

// `Generator.createEasingIntensity`: build an easing intensity.
type EasingIntensityCreateOptions struct {
	// The easing intensity.
	Intensity float64
	// The command kinds to re-ease (default: every command).
	Kinds []osb.StoryboardCommandKind
}

// NewEasingIntensityCreateOptions creates EasingIntensityCreateOptions with its required fields populated.
func NewEasingIntensityCreateOptions(intensity float64) EasingIntensityCreateOptions {
	return EasingIntensityCreateOptions{Intensity: intensity}
}

// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
type EasingMirrorEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingMirrorEasingOptions creates EasingMirrorEasingOptions with its required fields populated.
func NewEasingMirrorEasingOptions(easing osb.OsbEasing, t float64) EasingMirrorEasingOptions {
	return EasingMirrorEasingOptions{Easing: easing, T: t}
}

// Run an easing forward over the first half and backward over the second.
type EasingPingPongEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingPingPongEasingOptions creates EasingPingPongEasingOptions with its required fields populated.
func NewEasingPingPongEasingOptions(easing osb.OsbEasing, t float64) EasingPingPongEasingOptions {
	return EasingPingPongEasingOptions{Easing: easing, T: t}
}

// Evaluate a piecewise easing remap defined by segments.
type EasingRemapEasingOptions struct {
	// The piecewise remap segments.
	Segments []osb.EasingSegment
	// The normalized time.
	T float64
}

// NewEasingRemapEasingOptions creates EasingRemapEasingOptions with its required fields populated.
func NewEasingRemapEasingOptions(segments []osb.EasingSegment, t float64) EasingRemapEasingOptions {
	return EasingRemapEasingOptions{Segments: segments, T: t}
}

// Tile an easing function a number of times across normalized time.
type EasingRepeatEasingOptions struct {
	// The repeat count (default `2`).
	Count *int32
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingRepeatEasingOptions creates EasingRepeatEasingOptions with its required fields populated.
func NewEasingRepeatEasingOptions(easing osb.OsbEasing, t float64) EasingRepeatEasingOptions {
	return EasingRepeatEasingOptions{Easing: easing, T: t}
}

// Time-reverse an easing function while keeping the endpoints fixed.
type EasingReverseEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingReverseEasingOptions creates EasingReverseEasingOptions with its required fields populated.
func NewEasingReverseEasingOptions(easing osb.OsbEasing, t float64) EasingReverseEasingOptions {
	return EasingReverseEasingOptions{Easing: easing, T: t}
}

// Sample a cubic-bezier easing curve into a list of values.
type EasingSampleBezierOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// NewEasingSampleBezierOptions creates EasingSampleBezierOptions with its required fields populated.
func NewEasingSampleBezierOptions(x1 float64, y1 float64, x2 float64, y2 float64) EasingSampleBezierOptions {
	return EasingSampleBezierOptions{X1: x1, Y1: y1, X2: x2, Y2: y2}
}

// Sample a named easing function into a list of evenly spaced values.
type EasingSampleEasingOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The easing function.
	Easing osb.OsbEasing
}

// NewEasingSampleEasingOptions creates EasingSampleEasingOptions with its required fields populated.
func NewEasingSampleEasingOptions(easing osb.OsbEasing) EasingSampleEasingOptions {
	return EasingSampleEasingOptions{Easing: easing}
}

// Return the stagger offset for an element index and step.
type EasingStaggerEasingOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// NewEasingStaggerEasingOptions creates EasingStaggerEasingOptions with its required fields populated.
func NewEasingStaggerEasingOptions(index int32, step float64) EasingStaggerEasingOptions {
	return EasingStaggerEasingOptions{Index: index, Step: step}
}

// Evaluate an easing over a subrange by remapping normalized time before applying it.
type EasingStretchEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The remap range start.
	From float64
	// The normalized time.
	T float64
	// The remap range end.
	To float64
}

// NewEasingStretchEasingOptions creates EasingStretchEasingOptions with its required fields populated.
func NewEasingStretchEasingOptions(easing osb.OsbEasing, t float64, from float64, to float64) EasingStretchEasingOptions {
	return EasingStretchEasingOptions{Easing: easing, T: t, From: from, To: to}
}

// A named-or-custom easing evaluation request.
type EasingValueOptions struct {
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
	// The normalized time in `0.0..=1.0`.
	T float64
}

// NewEasingValueOptions creates EasingValueOptions with its required fields populated.
func NewEasingValueOptions(t float64) EasingValueOptions {
	return EasingValueOptions{T: t}
}

// Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
type EffectLayer2dAddEffectsOptions struct {
	// The effects to add.
	Effects []osb.Effect
}

// NewEffectLayer2dAddEffectsOptions creates EffectLayer2dAddEffectsOptions with its required fields populated.
func NewEffectLayer2dAddEffectsOptions(effects []osb.Effect) EffectLayer2dAddEffectsOptions {
	return EffectLayer2dAddEffectsOptions{Effects: effects}
}

// Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
type EffectLayer2dAddOptions struct {
	// The effect to add.
	Effect osb.Effect
	// An optional insertion index (appends when omitted).
	Index *int32
}

// NewEffectLayer2dAddOptions creates EffectLayer2dAddOptions with its required fields populated.
func NewEffectLayer2dAddOptions(effect osb.Effect) EffectLayer2dAddOptions {
	return EffectLayer2dAddOptions{Effect: effect}
}

// Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
type EffectLayer2dGetOptions struct {
	// The effect index to look up.
	Index int32
}

// NewEffectLayer2dGetOptions creates EffectLayer2dGetOptions with its required fields populated.
func NewEffectLayer2dGetOptions(index int32) EffectLayer2dGetOptions {
	return EffectLayer2dGetOptions{Index: index}
}

// Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
type EffectLayer2dRemoveEffectsOptions struct {
	// The effect indexes to remove.
	Indexes []int32
}

// NewEffectLayer2dRemoveEffectsOptions creates EffectLayer2dRemoveEffectsOptions with its required fields populated.
func NewEffectLayer2dRemoveEffectsOptions(indexes []int32) EffectLayer2dRemoveEffectsOptions {
	return EffectLayer2dRemoveEffectsOptions{Indexes: indexes}
}

// Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
type EffectLayer2dRemoveOptions struct {
	// The effect index to remove.
	Index int32
}

// NewEffectLayer2dRemoveOptions creates EffectLayer2dRemoveOptions with its required fields populated.
func NewEffectLayer2dRemoveOptions(index int32) EffectLayer2dRemoveOptions {
	return EffectLayer2dRemoveOptions{Index: index}
}

// Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
type EffectLayer3dAddEffectsOptions struct {
	// The effects to add.
	Effects []osb.Effect
}

// NewEffectLayer3dAddEffectsOptions creates EffectLayer3dAddEffectsOptions with its required fields populated.
func NewEffectLayer3dAddEffectsOptions(effects []osb.Effect) EffectLayer3dAddEffectsOptions {
	return EffectLayer3dAddEffectsOptions{Effects: effects}
}

// Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
type EffectLayer3dAddOptions struct {
	// The effect to add.
	Effect osb.Effect
	// An optional insertion index (appends when omitted).
	Index *int32
}

// NewEffectLayer3dAddOptions creates EffectLayer3dAddOptions with its required fields populated.
func NewEffectLayer3dAddOptions(effect osb.Effect) EffectLayer3dAddOptions {
	return EffectLayer3dAddOptions{Effect: effect}
}

// Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
type EffectLayer3dGetOptions struct {
	// The effect index to look up.
	Index int32
}

// NewEffectLayer3dGetOptions creates EffectLayer3dGetOptions with its required fields populated.
func NewEffectLayer3dGetOptions(index int32) EffectLayer3dGetOptions {
	return EffectLayer3dGetOptions{Index: index}
}

// Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
type EffectLayer3dRemoveEffectsOptions struct {
	// The effect indexes to remove.
	Indexes []int32
}

// NewEffectLayer3dRemoveEffectsOptions creates EffectLayer3dRemoveEffectsOptions with its required fields populated.
func NewEffectLayer3dRemoveEffectsOptions(indexes []int32) EffectLayer3dRemoveEffectsOptions {
	return EffectLayer3dRemoveEffectsOptions{Indexes: indexes}
}

// Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
type EffectLayer3dRemoveOptions struct {
	// The effect index to remove.
	Index int32
}

// NewEffectLayer3dRemoveOptions creates EffectLayer3dRemoveOptions with its required fields populated.
func NewEffectLayer3dRemoveOptions(index int32) EffectLayer3dRemoveOptions {
	return EffectLayer3dRemoveOptions{Index: index}
}

// Add several effects to a layer handle (`EffectLayer.addEffects`).
type EffectLayerAddEffectsOptions struct {
	// The effects to add.
	Effects []osb.Effect
}

// NewEffectLayerAddEffectsOptions creates EffectLayerAddEffectsOptions with its required fields populated.
func NewEffectLayerAddEffectsOptions(effects []osb.Effect) EffectLayerAddEffectsOptions {
	return EffectLayerAddEffectsOptions{Effects: effects}
}

// Add one effect to a layer handle (`EffectLayer.addEffect`).
type EffectLayerAddOptions struct {
	// The effect to add.
	Effect osb.Effect
	// An optional insertion index (appends when omitted).
	Index *int32
}

// NewEffectLayerAddOptions creates EffectLayerAddOptions with its required fields populated.
func NewEffectLayerAddOptions(effect osb.Effect) EffectLayerAddOptions {
	return EffectLayerAddOptions{Effect: effect}
}

// Create an effect layer (or resolve an existing layer bound to the
// effect-layer model).
type EffectLayerCreateOptions struct {
	// The layer index to look up.
	Index *int32
	// The layer name. When supplied without an index, the layer is created on
	// first use.
	Name *string
	// The standard osu! layer to assign when creating a custom layer.
	OsbLayer *osb.OsbLayer
}

// Look up one effect on a layer handle (`EffectLayer.getEffect`).
type EffectLayerGetOptions struct {
	// The effect index to look up.
	Index int32
}

// NewEffectLayerGetOptions creates EffectLayerGetOptions with its required fields populated.
func NewEffectLayerGetOptions(index int32) EffectLayerGetOptions {
	return EffectLayerGetOptions{Index: index}
}

// Remove several effects from a layer handle (`EffectLayer.removeEffects`).
type EffectLayerRemoveEffectsOptions struct {
	// The effect indexes to remove.
	Indexes []int32
}

// NewEffectLayerRemoveEffectsOptions creates EffectLayerRemoveEffectsOptions with its required fields populated.
func NewEffectLayerRemoveEffectsOptions(indexes []int32) EffectLayerRemoveEffectsOptions {
	return EffectLayerRemoveEffectsOptions{Indexes: indexes}
}

// Remove one effect from a layer handle (`EffectLayer.removeEffect`).
type EffectLayerRemoveOptions struct {
	// The effect index to remove.
	Index int32
}

// NewEffectLayerRemoveOptions creates EffectLayerRemoveOptions with its required fields populated.
func NewEffectLayerRemoveOptions(index int32) EffectLayerRemoveOptions {
	return EffectLayerRemoveOptions{Index: index}
}

// An ellipse sampling request.
type EllipseOptions struct {
	// The ellipse centre.
	Center osb.Vector2
	// The number of points (default `64`).
	Count *int32
	// The horizontal radius.
	RadiusX float64
	// The vertical radius.
	RadiusY float64
}

// NewEllipseOptions creates EllipseOptions with its required fields populated.
func NewEllipseOptions(center osb.Vector2, radiusX float64, radiusY float64) EllipseOptions {
	return EllipseOptions{Center: center, RadiusX: radiusX, RadiusY: radiusY}
}

// An image-sequence encoding request (frames -> video).
type EncodeVideoOptions struct {
	// The video codec (default `libx264`).
	Codec *osb.VideoCodec
	// The constant-rate-factor quality (`0`-`51`; lower is better).
	Crf *int32
	// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
	FfmpegPath *string
	// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
	// `ffmpeg`, then `PATH`).
	FfprobePath *string
	// The frame rate.
	Fps float64
	// The input filename pattern (e.g. `frames/frame_%04d.png`).
	InputPattern string
	// The output video path.
	Output string
	// The output pixel format (default `yuv420p`).
	PixelFormat *osb.PixelFormat
}

// NewEncodeVideoOptions creates EncodeVideoOptions with its required fields populated.
func NewEncodeVideoOptions(inputPattern string, output string, fps float64) EncodeVideoOptions {
	return EncodeVideoOptions{InputPattern: inputPattern, Output: output, Fps: fps}
}

// `Engine.configureMemory`: the limits to change; absent fields keep their value.
type EngineConfigureMemoryOptions struct {
	// The most bytes the in-memory caches keep (`0` disables them).
	CacheBytes *int64
	// Release memory once an idle runtime retains at least this many bytes
	// (`0` = never).
	RecycleBytes *int64
	// How long the runtime must be idle before that release, in milliseconds
	// (`0` = never).
	RecycleIdleMs *int64
}

// A direct `.osb` export request from raw text.
type ExportOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
	// The `.osb` storyboard text to re-export.
	Text string
}

// NewExportOsbOptions creates ExportOsbOptions with its required fields populated.
func NewExportOsbOptions(text string) ExportOsbOptions {
	return ExportOsbOptions{Text: text}
}

// A request to export a beatmap as `.osu` text.
type ExportOsuOptions struct {
	// The beatmap to serialize.
	Beatmap osb.Beatmap
}

// NewExportOsuOptions creates ExportOsuOptions with its required fields populated.
func NewExportOsuOptions(beatmap osb.Beatmap) ExportOsuOptions {
	return ExportOsuOptions{Beatmap: beatmap}
}

// A direct `.osb` export request from a storyboard model.
type ExportStoryboardOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
	// The storyboard model to export.
	Storyboard osb.Storyboard
}

// NewExportStoryboardOptions creates ExportStoryboardOptions with its required fields populated.
func NewExportStoryboardOptions(storyboard osb.Storyboard) ExportStoryboardOptions {
	return ExportStoryboardOptions{Storyboard: storyboard}
}

// An audio-extraction request (media -> audio file).
type ExtractAudioOptions struct {
	// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
	FfmpegPath *string
	// The input media path.
	Input string
	// The output audio path (its extension selects the format).
	Output string
}

// NewExtractAudioOptions creates ExtractAudioOptions with its required fields populated.
func NewExtractAudioOptions(input string, output string) ExtractAudioOptions {
	return ExtractAudioOptions{Input: input, Output: output}
}

// A frame-extraction request (video -> image sequence).
type ExtractFramesOptions struct {
	// The maximum number of frames to extract.
	Count *int32
	// The end time in seconds (exclusive).
	End *float64
	// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
	FfmpegPath *string
	// The sampling rate (frames per second); defaults to the source rate.
	Fps *float64
	// Scale frames to this height.
	Height *int32
	// The input media path.
	Input string
	// The directory to write frames into.
	OutputDir string
	// The output pixel format (default `png` for frames).
	PixelFormat *osb.PixelFormat
	// The start time in seconds.
	Start *float64
	// Scale frames to this width.
	Width *int32
}

// NewExtractFramesOptions creates ExtractFramesOptions with its required fields populated.
func NewExtractFramesOptions(input string, outputDir string) ExtractFramesOptions {
	return ExtractFramesOptions{Input: input, OutputDir: outputDir}
}

// Query the FFT frequency for an audio path or custom override.
type FftFrequencyOptions struct {
	// A positive custom frequency override in hertz.
	CustomFrequency *float64
	// Optional audio path (relative to the mapset root) to inspect.
	Path *string
}

// An FFT request against a `.wav` file.
type FftOptions struct {
	// A normalization cut-off fraction in `0..=1`.
	Cutoff *float64
	// The easing applied across the bins.
	Easing *osb.OsbEasing
	// Number of raw FFT floating-point values (default 1024).
	FloatingPointValues *int32
	// A frequency cut-off in hertz.
	FrequencyCutoff *float64
	// Output length multiplier (source default 10 for advanced sampling).
	LengthMultiplier *int32
	// Number of frequency bins.
	Magnitudes *int32
	// Path to the audio file.
	Path string
	// Whether to duplicate each bin into separate channel values.
	SplitChannels *bool
	// Spectrum stretch factor (1.0 by default).
	Stretch *float64
	// Sample time in milliseconds.
	Time *float64
}

// NewFftOptions creates FftOptions with its required fields populated.
func NewFftOptions(path string) FftOptions {
	return FftOptions{Path: path}
}

// A curve-fitting request: approximate a polyline with cubic Béziers.
type FitOptions struct {
	// The points to fit.
	Points []osb.Vector2
	// The maximum allowed deviation.
	Tolerance float64
}

// NewFitOptions creates FitOptions with its required fields populated.
func NewFitOptions(points []osb.Vector2, tolerance float64) FitOptions {
	return FitOptions{Points: points, Tolerance: tolerance}
}

// A frame-load analysis request for the storyboard model.
type FrameStatsRequestOptions struct {
	// How the frames are sampled (every 100ms over the storyboard by default).
	Options *osb.FrameStatsOptions
	// The storyboard model.
	Storyboard osb.Storyboard
}

// NewFrameStatsRequestOptions creates FrameStatsRequestOptions with its required fields populated.
func NewFrameStatsRequestOptions(storyboard osb.Storyboard) FrameStatsRequestOptions {
	return FrameStatsRequestOptions{Storyboard: storyboard}
}

// `Generator.createGenerateFilter`: build an include or exclude filter.
type GenerateFilterCreateOptions struct {
	// Stored object ids.
	Ids []int64
	// Command kinds.
	Kinds []osb.StoryboardCommandKind
	// Storyboard layer identifiers.
	Layers []string
	// Sprite or object names.
	Names []string
	// Sprite texture paths.
	TexturePaths []string
}

// `Generator.createGenerateOptions`: build generate options.
type GenerateOptionsCreateOptions struct {
	// Use Adobe After Effects disk-cache composition frames (default true).
	AdobeDiskCache *bool
	// Additional Adobe After Effects disk-cache folders to search.
	AdobeDiskCacheDirectories []string
	// Adobe After Effects disk-cache folder (created when missing).
	AdobeDiskCacheDirectory *string
	// Render resolution multiplier for generated animation frames.
	AnimationScale *float64
	// Processing backend preference (`auto`/`cpu`/`gpu`).
	Backend *osb.ProcessingBackend
	// Cache generated results in the shared memory/disk cache (true by
	// default; false disables cache reads and writes).
	Cache *bool
	// Cache folder paths.
	CacheDirectories []string
	// Explicit logical CPU core indices.
	CpuCores []int32
	// Store generated artifacts in a disk cache.
	DiskCache *bool
	// Converts selected easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Easing intensities, from `Generator.createEasingIntensity`.
	EasingIntensities []osb.EasingIntensity
	// What to drop, from `Generator.createGenerateFilter`.
	Exclude *osb.GenerateFilter
	// Preferred GPU adapter name substring.
	GpuAdapter *string
	// Explicit GPU adapter index.
	GpuIndex *int32
	// Enable GPU hardware acceleration where available (default true; false
	// forces CPU processing and reports GPU-only effects as skipped).
	HardwareAcceleration *bool
	// What to keep, from `Generator.createGenerateFilter`.
	Include *osb.GenerateFilter
	// Loop groups, from `Generator.createCommandLoop`.
	Loops []osb.CommandLoop
	// Maximum CPU worker threads.
	MaxCpuCores *int32
	// Maximum GPU frames allowed in flight.
	MaxGpuFrames *int32
	// Maximum GPU VRAM budget in MiB.
	MaxGpuVramMb *int32
	// Maximum CPU memory budget in MiB.
	MaxMemoryMb *int32
	// Generate concurrently with multiple threads (default `true`).
	Multithreaded *bool
	// Occlusion culling / hidden-surface removal / visible-surface
	// determination options applied to the bake.
	Occlusion *osb.OcclusionOptions
	// Time offsets, from `Generator.createCommandOffset`.
	Offsets []osb.CommandOffset
	// How 3D layers and cameras are projected (`auto`/`flat2d`/
	// `orthographic`/`perspective`).
	Projection *osb.AeProjectionMode
	// Fade/clip layers near or behind the camera (default true).
	ProjectionDepthFade *bool
	// Perspective-correctly warp baked 3D textures into screen space (default
	// true).
	ProjectionWarp *bool
	// The command sampling, from `Generator.createSampling`.
	Sampling *osb.CommandSampling
	// Render resolution multiplier for generated sprites.
	SpriteScale *float64
	// The sample step in milliseconds for baked objects.
	TimeStep *float64
}

// A generator runtime difficulty assignment request.
type GeneratorAssignDifficultyOptions struct {
	// The `.osu` beatmap difficulty to assign.
	Beatmap osb.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to activate the difficulty (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorAssignDifficultyOptions creates GeneratorAssignDifficultyOptions with its required fields populated.
func NewGeneratorAssignDifficultyOptions(beatmap osb.Beatmap) GeneratorAssignDifficultyOptions {
	return GeneratorAssignDifficultyOptions{Beatmap: beatmap}
}

// A generator runtime mapset assignment request.
type GeneratorAssignMapsetOptions struct {
	// The mapset to assign.
	Mapset osb.Mapset
	// Whether to activate the mapset (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorAssignMapsetOptions creates GeneratorAssignMapsetOptions with its required fields populated.
func NewGeneratorAssignMapsetOptions(mapset osb.Mapset) GeneratorAssignMapsetOptions {
	return GeneratorAssignMapsetOptions{Mapset: mapset}
}

// Create a 2D camera value for a generator runtime.
type GeneratorCamera2dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// An optional camera name for generator lookups.
	Name *string
}

// Create a 3D camera value for a generator runtime.
type GeneratorCamera3dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// The 3D projection kind (default perspective).
	Kind *osb.Camera3dKind
	// An optional camera name for generator lookups.
	Name *string
	// Occlusion culling / hidden-surface removal options.
	Occlusion *osb.OcclusionOptions
}

// Configure generator context paths and metadata.
type GeneratorContextOptions struct {
	// The script base identifier.
	BaseName *string
	// The filesystem context (`native` or `memory`; default `native`).
	Filesystem *osb.FilesystemContext
	// The storyboard height in pixels (default `480`).
	Height *float64
	// The mapset root directory.
	MapsetPath *string
	// Whether the effect is marked multithreaded (default `true`).
	Multithreaded *bool
	// The script name.
	Name *string
	// The project root directory.
	ProjectPath *string
	// Optionally reseed the deterministic RNG.
	RandomSeed *int64
	// The storyboard folder name.
	StoryboardFolder *string
	// The storyboard width in pixels (default `640`).
	Width *float64
}

// `Generator.generate`: options for the built storyboard.
type GeneratorGenerateOptions struct {
	// The generate options (time step, sampling, filters, easing intensities,
	// offsets and loops), from `Generator.createGenerateOptions`.
	Options *osb.GenerateOptions
}

// A generator runtime difficulty selection request.
type GeneratorSelectDifficultyOptions struct {
	// The difficulty name (`.osu` `version`) to activate.
	Difficulty string
	// The mapset name (defaults to the active mapset).
	Mapset *string
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorSelectDifficultyOptions creates GeneratorSelectDifficultyOptions with its required fields populated.
func NewGeneratorSelectDifficultyOptions(difficulty string) GeneratorSelectDifficultyOptions {
	return GeneratorSelectDifficultyOptions{Difficulty: difficulty}
}

// A generator runtime mapset selection request.
type GeneratorSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorSelectMapsetOptions creates GeneratorSelectMapsetOptions with its required fields populated.
func NewGeneratorSelectMapsetOptions(name string) GeneratorSelectMapsetOptions {
	return GeneratorSelectMapsetOptions{Name: name}
}

// Wire request for `Generator.createTimeline` with its payload fields.
type GeneratorTimelineCreateOptions struct {
	// The timeline's selection index.
	Index *int64
	// An optional label for the timeline.
	Name *string
}

// A generator runtime timeline context info query.
type GeneratorTimelineInfoOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// A generator runtime timeline reference/selection request.
type GeneratorTimelineSelectOptions struct {
	// The timeline index to select (by list position when `name` is absent).
	Index *int32
	// The timeline name to select.
	Name *string
}

// An FFT request against the runtime's loaded audio.
type GetFftOptions struct {
	// A normalization cut-off fraction in `0..=1`.
	Cutoff *float64
	// The easing applied across the bins.
	Easing *osb.OsbEasing
	// Number of raw FFT floating-point values (default 1024).
	FloatingPointValues *int32
	// A frequency cut-off in hertz (enables advanced spectrum sampling).
	FrequencyCutoff *float64
	// Output length multiplier (source default 10 for advanced sampling).
	LengthMultiplier *int32
	// Number of frequency bins.
	Magnitudes int32
	// Optional audio path (relative to the mapset root) to sample instead of
	// the loaded audio.
	Path *string
	// Whether to duplicate each bin into separate channel values.
	SplitChannels *bool
	// Spectrum stretch factor (1.0 by default).
	Stretch *float64
	// Sample time in milliseconds.
	Time float64
}

// NewGetFftOptions creates GetFftOptions with its required fields populated.
func NewGetFftOptions(time float64, magnitudes int32) GetFftOptions {
	return GetFftOptions{Time: time, Magnitudes: magnitudes}
}

// The anchor offset for an origin.
type GetOriginVectorOptions struct {
	// The sprite height.
	Height float64
	// The sprite anchor origin.
	Origin osb.OsbOrigin
	// The sprite width.
	Width float64
}

// NewGetOriginVectorOptions creates GetOriginVectorOptions with its required fields populated.
func NewGetOriginVectorOptions(origin osb.OsbOrigin, width float64, height float64) GetOriginVectorOptions {
	return GetOriginVectorOptions{Origin: origin, Width: width, Height: height}
}

// Record a depth index on a group.
type GroupAddIndexOptions struct {
	// The index to record.
	Index float64
}

// NewGroupAddIndexOptions creates GroupAddIndexOptions with its required fields populated.
func NewGroupAddIndexOptions(index float64) GroupAddIndexOptions {
	return GroupAddIndexOptions{Index: index}
}

// Check whether a group's sampled bounds intersect the screen.
type GroupBoundsOptions struct {
	// A custom storyboard bounds rectangle (defaults to the widescreen area).
	Bounds *osb.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osb.Vector2
	// The group bitmap size in pixels.
	Size osb.Vector2
	// The sample time in milliseconds.
	Time float64
}

// NewGroupBoundsOptions creates GroupBoundsOptions with its required fields populated.
func NewGroupBoundsOptions(time float64, size osb.Vector2) GroupBoundsOptions {
	return GroupBoundsOptions{Time: time, Size: size}
}

// Move a group to another osu! layer (`ChangePosition`).
type GroupChangePositionOptions struct {
	// The destination osu! layer.
	OsbLayer osb.OsbLayer
}

// NewGroupChangePositionOptions creates GroupChangePositionOptions with its required fields populated.
func NewGroupChangePositionOptions(osbLayer osb.OsbLayer) GroupChangePositionOptions {
	return GroupChangePositionOptions{OsbLayer: osbLayer}
}

// Clear commands of one kind on a group, optionally within a time range.
type GroupClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osb.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// NewGroupClearCommandsOptions creates GroupClearCommandsOptions with its required fields populated.
func NewGroupClearCommandsOptions(kind osb.StoryboardCommandKind) GroupClearCommandsOptions {
	return GroupClearCommandsOptions{Kind: kind}
}

// Clear all commands on a group, optionally within a time range.
type GroupClearOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Append a transform command to a group.
type GroupCommandOptions struct {
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
	// The typed end value (scalar, point, color or parameter).
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime float64
	// The command kind.
	Kind osb.CommandRequestKind
	// The parameter kind for a `parameter` command.
	Parameter *osb.ParameterType
	// The typed start value (scalar, point, color or parameter).
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime float64
}

// NewGroupCommandOptions creates GroupCommandOptions with its required fields populated.
func NewGroupCommandOptions(kind osb.CommandRequestKind, startTime float64, endTime float64) GroupCommandOptions {
	return GroupCommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime}
}

// Update a group's initial transform state.
type GroupInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial origin anchor offset.
	Anchor *osb.Vector2
	// The new initial color tint.
	Color *osb.Color4
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The new initial position.
	Position *osb.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osb.Vector2
}

// Set a group's reverse-depth flag.
type GroupReverseDepthOptions struct {
	// Whether children are emitted in reverse order.
	Value bool
}

// NewGroupReverseDepthOptions creates GroupReverseDepthOptions with its required fields populated.
func NewGroupReverseDepthOptions(value bool) GroupReverseDepthOptions {
	return GroupReverseDepthOptions{Value: value}
}

// Sample a group's transform at a time.
type GroupTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewGroupTimeOptions creates GroupTimeOptions with its required fields populated.
func NewGroupTimeOptions(time float64) GroupTimeOptions {
	return GroupTimeOptions{Time: time}
}

// A motion-graphics helper call: a helper `name` plus its input.
type HelperOptions struct {
	// The helper's input (a keyframe channel, a command list, or its parameters).
	Input interface{}
	// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
	Name string
}

// NewHelperOptions creates HelperOptions with its required fields populated.
func NewHelperOptions(name string) HelperOptions {
	return HelperOptions{Name: name}
}

// A position query against one hit object.
type HitObjectPositionOptions struct {
	// The hit object to sample (only this object is sent, not its beatmap).
	HitObject osb.HitObject
	// The query time in milliseconds.
	Time float64
}

// NewHitObjectPositionOptions creates HitObjectPositionOptions with its required fields populated.
func NewHitObjectPositionOptions(hitObject osb.HitObject, time float64) HitObjectPositionOptions {
	return HitObjectPositionOptions{HitObject: hitObject, Time: time}
}

// A request to apply one scalar adjustment to an image.
type ImageAdjustOptions struct {
	// The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
	Amount float64
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
}

// NewImageAdjustOptions creates ImageAdjustOptions with its required fields populated.
func NewImageAdjustOptions(path string, output string, amount float64) ImageAdjustOptions {
	return ImageAdjustOptions{Path: path, Output: output, Amount: amount}
}

// A request to create a bevel effect.
type ImageBevelCreateOptions struct {
	// The highlight colour (lit from the top-left).
	Highlight osb.ImageColor
	// The shadow colour (away from the light).
	Shadow osb.ImageColor
	// The bevel strength in `0..=255`.
	Strength int32
}

// NewImageBevelCreateOptions creates ImageBevelCreateOptions with its required fields populated.
func NewImageBevelCreateOptions(strength int32, highlight osb.ImageColor, shadow osb.ImageColor) ImageBevelCreateOptions {
	return ImageBevelCreateOptions{Strength: strength, Highlight: highlight, Shadow: shadow}
}

// A request to bevel an image's alpha edges.
type ImageBevelOptions struct {
	// The highlight colour (lit from the top-left).
	Highlight osb.ImageColor
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The shadow colour (away from the light).
	Shadow osb.ImageColor
	// The bevel strength in `0..=255`.
	Strength int32
}

// NewImageBevelOptions creates ImageBevelOptions with its required fields populated.
func NewImageBevelOptions(path string, output string, strength int32, highlight osb.ImageColor, shadow osb.ImageColor) ImageBevelOptions {
	return ImageBevelOptions{Path: path, Output: output, Strength: strength, Highlight: highlight, Shadow: shadow}
}

// A request to create an 8-bit RGBA image color.
type ImageColorCreateOptions struct {
	// The alpha channel.
	A int32
	// The blue channel.
	B int32
	// The green channel.
	G int32
	// The red channel.
	R int32
}

// NewImageColorCreateOptions creates ImageColorCreateOptions with its required fields populated.
func NewImageColorCreateOptions(r int32, g int32, b int32, a int32) ImageColorCreateOptions {
	return ImageColorCreateOptions{R: r, G: g, B: b, A: a}
}

// A request to create a drop-shadow effect.
type ImageDropShadowCreateOptions struct {
	// The Gaussian blur radius.
	Blur int32
	// The shadow colour.
	Color osb.ImageColor
	// The horizontal offset in pixels.
	OffsetX int32
	// The vertical offset in pixels.
	OffsetY int32
}

// NewImageDropShadowCreateOptions creates ImageDropShadowCreateOptions with its required fields populated.
func NewImageDropShadowCreateOptions(offsetX int32, offsetY int32, blur int32, color osb.ImageColor) ImageDropShadowCreateOptions {
	return ImageDropShadowCreateOptions{OffsetX: offsetX, OffsetY: offsetY, Blur: blur, Color: color}
}

// A request to draw a drop shadow behind an image.
type ImageDropShadowOptions struct {
	// The Gaussian blur radius.
	Blur int32
	// The shadow colour.
	Color osb.ImageColor
	// The horizontal offset in pixels.
	OffsetX int32
	// The vertical offset in pixels.
	OffsetY int32
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
}

// NewImageDropShadowOptions creates ImageDropShadowOptions with its required fields populated.
func NewImageDropShadowOptions(path string, output string, offsetX int32, offsetY int32, blur int32, color osb.ImageColor) ImageDropShadowOptions {
	return ImageDropShadowOptions{Path: path, Output: output, OffsetX: offsetX, OffsetY: offsetY, Blur: blur, Color: color}
}

// A request to apply a parameterless filter to an image.
type ImageFilterOptions struct {
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
}

// NewImageFilterOptions creates ImageFilterOptions with its required fields populated.
func NewImageFilterOptions(path string, output string) ImageFilterOptions {
	return ImageFilterOptions{Path: path, Output: output}
}

// A request to create a glow effect.
type ImageGlowCreateOptions struct {
	// The glow colour.
	Color osb.ImageColor
	// The Gaussian blur radius.
	Radius int32
}

// NewImageGlowCreateOptions creates ImageGlowCreateOptions with its required fields populated.
func NewImageGlowCreateOptions(radius int32, color osb.ImageColor) ImageGlowCreateOptions {
	return ImageGlowCreateOptions{Radius: radius, Color: color}
}

// A request to draw a glow behind an image.
type ImageGlowOptions struct {
	// The glow colour.
	Color osb.ImageColor
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The Gaussian blur radius.
	Radius int32
}

// NewImageGlowOptions creates ImageGlowOptions with its required fields populated.
func NewImageGlowOptions(path string, output string, radius int32, color osb.ImageColor) ImageGlowOptions {
	return ImageGlowOptions{Path: path, Output: output, Radius: radius, Color: color}
}

// A request to create a gradient-map effect.
type ImageGradientMapCreateOptions struct {
	// The colour mapped to black.
	Black osb.ImageColor
	// The colour mapped to white.
	White osb.ImageColor
}

// NewImageGradientMapCreateOptions creates ImageGradientMapCreateOptions with its required fields populated.
func NewImageGradientMapCreateOptions(black osb.ImageColor, white osb.ImageColor) ImageGradientMapCreateOptions {
	return ImageGradientMapCreateOptions{Black: black, White: white}
}

// A request to remap an image's luminance between two colors.
type ImageGradientMapOptions struct {
	// The colour mapped to black.
	Black osb.ImageColor
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The colour mapped to white.
	White osb.ImageColor
}

// NewImageGradientMapOptions creates ImageGradientMapOptions with its required fields populated.
func NewImageGradientMapOptions(path string, output string, black osb.ImageColor, white osb.ImageColor) ImageGradientMapOptions {
	return ImageGradientMapOptions{Path: path, Output: output, Black: black, White: white}
}

// A request to create an outline effect.
type ImageOutlineCreateOptions struct {
	// The outline colour.
	Color osb.ImageColor
	// The outline width in pixels.
	Width int32
}

// NewImageOutlineCreateOptions creates ImageOutlineCreateOptions with its required fields populated.
func NewImageOutlineCreateOptions(width int32, color osb.ImageColor) ImageOutlineCreateOptions {
	return ImageOutlineCreateOptions{Width: width, Color: color}
}

// A request to draw an outline behind an image.
type ImageOutlineOptions struct {
	// The outline colour.
	Color osb.ImageColor
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The outline width in pixels.
	Width int32
}

// NewImageOutlineOptions creates ImageOutlineOptions with its required fields populated.
func NewImageOutlineOptions(path string, output string, width int32, color osb.ImageColor) ImageOutlineOptions {
	return ImageOutlineOptions{Path: path, Output: output, Width: width, Color: color}
}

// A request to create a pattern effect.
type ImagePatternCreateOptions struct {
	// The pattern colour.
	Color osb.ImageColor
	// The pattern kind.
	Kind osb.ImagePatternKind
	// The pattern opacity in `0.0..=1.0`.
	Opacity float64
	// The cell size in pixels.
	Size int32
}

// NewImagePatternCreateOptions creates ImagePatternCreateOptions with its required fields populated.
func NewImagePatternCreateOptions(kind osb.ImagePatternKind, size int32, color osb.ImageColor, opacity float64) ImagePatternCreateOptions {
	return ImagePatternCreateOptions{Kind: kind, Size: size, Color: color, Opacity: opacity}
}

// A request to overlay a repeating pattern on an image.
type ImagePatternOptions struct {
	// The pattern colour.
	Color osb.ImageColor
	// The pattern kind.
	Kind osb.ImagePatternKind
	// The pattern opacity in `0.0..=1.0`.
	Opacity float64
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The cell size in pixels.
	Size int32
}

// NewImagePatternOptions creates ImagePatternOptions with its required fields populated.
func NewImagePatternOptions(path string, output string, kind osb.ImagePatternKind, size int32, color osb.ImageColor, opacity float64) ImagePatternOptions {
	return ImagePatternOptions{Path: path, Output: output, Kind: kind, Size: size, Color: color, Opacity: opacity}
}

// An image processing request: read `path`, apply `options`, write `output`.
type ImageProcessOptions struct {
	// The processing options.
	Options osb.ImageOptions
	// The output file path (its extension selects the format).
	Output string
	// The input file path.
	Path string
}

// NewImageProcessOptions creates ImageProcessOptions with its required fields populated.
func NewImageProcessOptions(path string, output string, options osb.ImageOptions) ImageProcessOptions {
	return ImageProcessOptions{Path: path, Output: output, Options: options}
}

// A request to resize an image (a missing side keeps the aspect ratio).
type ImageResizeOptions struct {
	// The target height in pixels.
	Height *int32
	// The output image path (its extension selects the format).
	Output string
	// The input image path.
	Path string
	// The target width in pixels.
	Width *int32
}

// NewImageResizeOptions creates ImageResizeOptions with its required fields populated.
func NewImageResizeOptions(path string, output string) ImageResizeOptions {
	return ImageResizeOptions{Path: path, Output: output}
}

// A request importing an `.osb` file from disk.
type ImportOsbOptions struct {
	// Detect consistently repeating commands and turn them into loop groups
	// (default `true`; `false` keeps the authored command layout).
	DetectLoops *bool
	// The `.osb` file path.
	Path string
}

// NewImportOsbOptions creates ImportOsbOptions with its required fields populated.
func NewImportOsbOptions(path string) ImportOsbOptions {
	return ImportOsbOptions{Path: path}
}

// `ImportPlan.baseName`.
type ImportPlanBaseNameOptions struct {
	// The beatmap artist.
	Artist *string
	// The mapset folder name (e.g. `37292 Chata - Remind`).
	Mapset string
	// The beatmap title.
	Title *string
}

// NewImportPlanBaseNameOptions creates ImportPlanBaseNameOptions with its required fields populated.
func NewImportPlanBaseNameOptions(mapset string) ImportPlanBaseNameOptions {
	return ImportPlanBaseNameOptions{Mapset: mapset}
}

// `ImportPlan.create`.
type ImportPlanCreateOptions struct {
	// The plan options.
	Options *osb.ImportPlanOptions
	// The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give
	// `text` instead to parse and plan in one call.
	Storyboard *osb.Storyboard
	// The `.osb` or `.osu` text to parse and plan (alternative to
	// `storyboard`), honouring `options.detectLoops`.
	Text *string
}

// `ImportPlan.estimate`.
type ImportPlanEstimateOptions struct {
	// At most this many layers per composition (`0`/absent = no cap).
	MaxLayersPerComp *int32
	// The plan to estimate.
	Plan osb.ImportPlan
}

// NewImportPlanEstimateOptions creates ImportPlanEstimateOptions with its required fields populated.
func NewImportPlanEstimateOptions(plan osb.ImportPlan) ImportPlanEstimateOptions {
	return ImportPlanEstimateOptions{Plan: plan}
}

// `ImportPlan.fromAeProject`.
type ImportPlanFromAeProjectOptions struct {
	// `ImportPlan.bakeAeProject` only: also export the baked storyboard as
	// `.osb` text with these settings and return `osb` instead of `storyboard`.
	ExportSettings *osb.ExportSettings
	// Generate options applied to the layers' keyframes before baking: per-kind
	// sampling, kind filters, easing intensities, offsets and loops.
	Generate *osb.GenerateOptions
	// The baking options.
	Options *osb.AeStoryboardOptions
	// The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
	// Give `snapshot` instead to parse a live snapshot and bake in one call.
	Project *osb.AeProject
	// Live After Effects rows to parse with the default parse options
	// (alternative to `project`, as `AfterEffects.parseLive` would).
	Snapshot *osb.AeLiveSnapshot
}

// Whether a rotated sprite's bounding box intersects the widescreen
// storyboard area.
type InScreenBoundsOptions struct {
	// The anchor offset (from `GetOriginVector`).
	Origin osb.Vector2
	// The sprite centre position.
	Position osb.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osb.Vector2
}

// NewInScreenBoundsOptions creates InScreenBoundsOptions with its required fields populated.
func NewInScreenBoundsOptions(position osb.Vector2, size osb.Vector2, rotation float64, origin osb.Vector2) InScreenBoundsOptions {
	return InScreenBoundsOptions{Position: position, Size: size, Rotation: rotation, Origin: origin}
}

// `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
type InjectOsuEventsOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
	// Only the objects on these osu! layers (difficulty-specific layers); every
	// layer when empty.
	Layers []osb.OsbLayer
	// The `.osu` file text.
	Osu string
	// The storyboard whose events are written.
	Storyboard osb.Storyboard
}

// NewInjectOsuEventsOptions creates InjectOsuEventsOptions with its required fields populated.
func NewInjectOsuEventsOptions(osu string, storyboard osb.Storyboard) InjectOsuEventsOptions {
	return InjectOsuEventsOptions{Osu: osu, Storyboard: storyboard}
}

// A request to create a unique temporary directory.
type IoCreateTempDirOptions struct {
	// The directory-name prefix (default `osbtk`).
	Prefix *string
}

// A request to list a directory's entries with their stats.
type IoListEntriesOptions struct {
	// The directory path.
	Path string
	// Whether to include everything below the directory (default `false`).
	Recursive *bool
}

// NewIoListEntriesOptions creates IoListEntriesOptions with its required fields populated.
func NewIoListEntriesOptions(path string) IoListEntriesOptions {
	return IoListEntriesOptions{Path: path}
}

// A request for a native file, folder or save picker dialog.
type IoPickerOptions struct {
	// File-type filters (ignored by folder pickers); macOS uses its native
	// panel default and does not apply extension filters.
	Filters []osb.IoPickerFilter
	// The directory shown initially when it exists.
	InitialDirectory *string
	// Suggested file name shown by save pickers (ignored by open pickers).
	SuggestedName *string
	// The dialog title (the host default when omitted).
	Title *string
}

// A request to read the next chunk of an open read stream.
type IoReadStreamChunkOptions struct {
	// The stream session id returned by `IO.openReadStream`.
	Id string
	// The maximum number of bytes to return (default 65536).
	MaxBytes *float64
}

// NewIoReadStreamChunkOptions creates IoReadStreamChunkOptions with its required fields populated.
func NewIoReadStreamChunkOptions(id string) IoReadStreamChunkOptions {
	return IoReadStreamChunkOptions{Id: id}
}

// A request to set when a file was last modified.
type IoSetModifiedOptions struct {
	// The modification time in milliseconds since the Unix epoch (default: now).
	ModifiedMs *float64
	// The file path.
	Path string
}

// NewIoSetModifiedOptions creates IoSetModifiedOptions with its required fields populated.
func NewIoSetModifiedOptions(path string) IoSetModifiedOptions {
	return IoSetModifiedOptions{Path: path}
}

// A request naming an open stream session.
type IoStreamIdOptions struct {
	// The stream session id.
	Id string
}

// NewIoStreamIdOptions creates IoStreamIdOptions with its required fields populated.
func NewIoStreamIdOptions(id string) IoStreamIdOptions {
	return IoStreamIdOptions{Id: id}
}

// A request for a unique path inside the temporary directory.
type IoTempPathOptions struct {
	// The file-name prefix (default `osbtk`).
	Prefix *string
}

// A request to copy or rename a path.
type IoTransferOptions struct {
	// The source path.
	From string
	// The destination path.
	To string
}

// NewIoTransferOptions creates IoTransferOptions with its required fields populated.
func NewIoTransferOptions(from string, to string) IoTransferOptions {
	return IoTransferOptions{From: from, To: to}
}

// A request to write or append a blob to a file.
type IoWriteBlobOptions struct {
	// The blob to write.
	Blob osb.IoBlob
	// The destination file path.
	Path string
}

// NewIoWriteBlobOptions creates IoWriteBlobOptions with its required fields populated.
func NewIoWriteBlobOptions(path string, blob osb.IoBlob) IoWriteBlobOptions {
	return IoWriteBlobOptions{Path: path, Blob: blob}
}

// A request to write or append a byte buffer to a file.
type IoWriteBufferOptions struct {
	// The buffer to write.
	Buffer osb.IoBuffer
	// The destination file path.
	Path string
}

// NewIoWriteBufferOptions creates IoWriteBufferOptions with its required fields populated.
func NewIoWriteBufferOptions(path string, buffer osb.IoBuffer) IoWriteBufferOptions {
	return IoWriteBufferOptions{Path: path, Buffer: buffer}
}

// A request to write raw bytes to a file.
type IoWriteOptions struct {
	// The bytes to write.
	Content []int32
	// The destination file path.
	Path string
}

// NewIoWriteOptions creates IoWriteOptions with its required fields populated.
func NewIoWriteOptions(path string, content []int32) IoWriteOptions {
	return IoWriteOptions{Path: path, Content: content}
}

// A request to append a chunk to an open write stream.
type IoWriteStreamChunkOptions struct {
	// The bytes to append to the stream.
	Content []int32
	// The stream session id returned by `IO.openWriteStream`.
	Id string
}

// NewIoWriteStreamChunkOptions creates IoWriteStreamChunkOptions with its required fields populated.
func NewIoWriteStreamChunkOptions(id string, content []int32) IoWriteStreamChunkOptions {
	return IoWriteStreamChunkOptions{Id: id, Content: content}
}

// A request to write UTF-8 text to a file.
type IoWriteTextOptions struct {
	// The UTF-8 text to write.
	Content string
	// The destination file path.
	Path string
}

// NewIoWriteTextOptions creates IoWriteTextOptions with its required fields populated.
func NewIoWriteTextOptions(path string, content string) IoWriteTextOptions {
	return IoWriteTextOptions{Path: path, Content: content}
}

// Snap keyframe times to a beat grid with optional offset and subdivision.
type KeyframeAlignKeyframesOptions struct {
	// The alignment beat duration.
	Beat *float64
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
}

// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
type KeyframeEaseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// NewKeyframeEaseKeyframesOptions creates KeyframeEaseKeyframesOptions with its required fields populated.
func NewKeyframeEaseKeyframesOptions(easing osb.EasingValue) KeyframeEaseKeyframesOptions {
	return KeyframeEaseKeyframesOptions{Easing: easing}
}

// Collapse a keyframe channel to a constant value using the chosen mode.
type KeyframeFlattenOptions struct {
	// The channel axis.
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The flatten mode.
	Mode *osb.FlattenMode
	// The constant value when `mode` is `value`.
	Value *float64
}

// Repeat a keyframe channel several times, optionally ping-ponging copies.
type KeyframeLoopKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// Blend a second keyframe channel into the first by the requested amount.
type KeyframeMergeKeyframesOptions struct {
	// The merge amount.
	Amount *float64
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The second keyframe channel.
	Other osb.Channel2d
}

// NewKeyframeMergeKeyframesOptions creates KeyframeMergeKeyframesOptions with its required fields populated.
func NewKeyframeMergeKeyframesOptions(other osb.Channel2d) KeyframeMergeKeyframesOptions {
	return KeyframeMergeKeyframesOptions{Other: other}
}

// Reflect keyframe values about a pivot value.
type KeyframeMirrorOptions struct {
	// The channel axis.
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The mirror pivot value.
	Pivot *float64
}

// Offset keyframe values by a scalar delta or a delta channel.
type KeyframeOffsetKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The offset delta.
	Delta *float64
	// A delta channel for offsetting.
	DeltaChannel *osb.Channel2d
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
}

// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
type KeyframePulseOptions struct {
	// The pulse amplitude.
	Amplitude *float64
	// The pulse base value.
	Base *float64
	// The pulse duration.
	Duration *float64
	// The pulse frequency.
	Frequency *float64
	// The pulse phase.
	Phase *float64
	// The sample step.
	Step *float64
}

// Add seeded jitter to keyframe values within the requested range and step.
type KeyframeRandomizeOptions struct {
	// The channel axis.
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The randomization maximum.
	Max *float64
	// The randomization minimum.
	Min *float64
	// The deterministic randomization seed.
	Seed *int64
	// The sample step.
	Step *float64
}

// Repeat a keyframe channel several times across a time span.
type KeyframeRepeatKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// Resample a keyframe channel to a fixed time step or sample count.
type KeyframeResampleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The sample count.
	Count *int32
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The sample step.
	Step *float64
}

// Reverse keyframe timing within a time range while preserving values.
type KeyframeReverseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The range start time.
	Start *float64
}

// Multiply keyframe values by a scaling factor.
type KeyframeScaleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The scaling factor.
	Factor float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
}

// NewKeyframeScaleKeyframesOptions creates KeyframeScaleKeyframesOptions with its required fields populated.
func NewKeyframeScaleKeyframesOptions(factor float64) KeyframeScaleKeyframesOptions {
	return KeyframeScaleKeyframesOptions{Factor: factor}
}

// Generate seeded scattered 3D points around a center with a spread.
type KeyframeScatterOptions struct {
	// The point count.
	Count *int32
	// The maximum corner.
	Max *osb.Vector4
	// The minimum corner.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The scatter spread.
	Spread *float64
}

// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
type KeyframeSimplifyKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The decimal precision.
	Decimals *int32
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The simplification tolerance.
	Tolerance *float64
}

// Smooth keyframe values with a moving-average window.
type KeyframeSmoothKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The smoothing window size.
	Window *int32
}

// Return the stagger offset for an element index and step.
type KeyframeStaggerOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// NewKeyframeStaggerOptions creates KeyframeStaggerOptions with its required fields populated.
func NewKeyframeStaggerOptions(index int32, step float64) KeyframeStaggerOptions {
	return KeyframeStaggerOptions{Index: index, Step: step}
}

// Create an autopilot/replay cursor on a 2D layer as one node of sprite children.
type Layer2dAutopilotCursorCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// How the cursor replay is produced when no `replayPath` is given
	// (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
	ReplayMode *osb.ReplayMode
	// An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
	ReplayPath *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create the beatmap's hit objects on a 2D layer as one node of sprite children.
type Layer2dHitobjectsCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create a 2D line on a layer.
type Layer2dLineCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin.
	Origin *osb.OsbOrigin
	// The line texture path.
	TexturePath string
}

// NewLayer2dLineCreateOptions creates Layer2dLineCreateOptions with its required fields populated.
func NewLayer2dLineCreateOptions(texturePath string) Layer2dLineCreateOptions {
	return Layer2dLineCreateOptions{TexturePath: texturePath}
}

// Create a 2D mesh on a layer.
type Layer2dMeshCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// A label for debugging.
	Name *string
	// The texture anchor origin.
	Origin *osb.OsbOrigin
	// The default texture path.
	TexturePath *string
}

// Look up a 2D object created on a layer by index or name.
type Layer2dObjectOptions struct {
	// The object index among the layer's objects of the requested kind.
	Index *int32
	// The object name. Objects without a name never match.
	Name *string
}

// Create the beatmap's spinners on a 2D layer as one node of sprite children.
type Layer2dSpinnerCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create a 2D sprite or animation on a layer.
type Layer2dSpriteCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Whether depth-of-field fallbacks are disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Whether level-of-detail fallbacks are disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
	// An optional sprite node name for generator lookups.
	Name *string
	// The 2D anchor origin.
	Origin *osb.OsbOrigin
	// The sprite texture path.
	TexturePath string
}

// NewLayer2dSpriteCreateOptions creates Layer2dSpriteCreateOptions with its required fields populated.
func NewLayer2dSpriteCreateOptions(texturePath string) Layer2dSpriteCreateOptions {
	return Layer2dSpriteCreateOptions{TexturePath: texturePath}
}

// Create a text on a 2D layer: a parent node at `position` holding one centred
// sprite child per letter, word, sentence, line or paragraph, in reading order.
type Layer2dTextCreateOptions struct {
	// The point of the text placed at `position`.
	Anchor *osb.OsbOrigin
	// The mapset-relative directory the unit images are written to.
	Directory *string
	// An optional node name.
	Name *string
	// Where the text's anchor is placed.
	Position *osb.Vector2
	// The text style.
	Style *osb.TextStyle
	// The text to render.
	Text string
	// Which units become separate sprites.
	Unit *osb.TextUnit
}

// NewLayer2dTextCreateOptions creates Layer2dTextCreateOptions with its required fields populated.
func NewLayer2dTextCreateOptions(text string) Layer2dTextCreateOptions {
	return Layer2dTextCreateOptions{Text: text}
}

// Create a 2D triangle on a layer.
type Layer2dTriangleCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin.
	Origin *osb.OsbOrigin
	// The triangle texture path.
	TexturePath string
}

// NewLayer2dTriangleCreateOptions creates Layer2dTriangleCreateOptions with its required fields populated.
func NewLayer2dTriangleCreateOptions(texturePath string) Layer2dTriangleCreateOptions {
	return Layer2dTriangleCreateOptions{TexturePath: texturePath}
}

// Create an autopilot/replay cursor on a 3D layer as one node of sprite children.
type Layer3dAutopilotCursorCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// How the cursor replay is produced when no `replayPath` is given
	// (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
	ReplayMode *osb.ReplayMode
	// An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
	ReplayPath *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create the beatmap's hit objects on a 3D layer as one node of sprite children.
type Layer3dHitobjectsCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create a 3D line on a layer.
type Layer3dLineCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin id (`0..8`).
	Origin *int32
	// The line texture path.
	TexturePath string
}

// NewLayer3dLineCreateOptions creates Layer3dLineCreateOptions with its required fields populated.
func NewLayer3dLineCreateOptions(texturePath string) Layer3dLineCreateOptions {
	return Layer3dLineCreateOptions{TexturePath: texturePath}
}

// Create an extended 3D line (edge/cap sprites) on a layer.
type Layer3dLineExCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// Cap overlap distance.
	CapOverlap *float64
	// Optional cap texture path.
	CapSprite *string
	// Minimum visible edge height.
	EdgeOverlap *float64
	// Optional edge texture path.
	EdgeSprite *string
	// Whether the end cap is enabled.
	EnableEndCap *bool
	// Whether the start cap is enabled.
	EnableStartCap *bool
	// Initial end thickness multiplier.
	EndThickness *float64
	// Whether caps rotate with the line direction.
	OrientedCaps *bool
	// The line anchor origin id (`0..8`).
	Origin *int32
	// Initial start thickness multiplier.
	StartThickness *float64
	// The body texture path.
	TexturePath string
}

// NewLayer3dLineExCreateOptions creates Layer3dLineExCreateOptions with its required fields populated.
func NewLayer3dLineExCreateOptions(texturePath string) Layer3dLineExCreateOptions {
	return Layer3dLineExCreateOptions{TexturePath: texturePath}
}

// Create a 3D mesh on a layer.
type Layer3dMeshCreateOptions struct {
	// A label for debugging.
	Name *string
}

// Look up a 3D object created on a layer by index or name.
type Layer3dObjectOptions struct {
	// The object index among the layer's objects of the requested kind.
	Index *int32
	// The object name. Objects without a name never match.
	Name *string
}

// Create the beatmap's spinners on a 3D layer as one node of sprite children.
type Layer3dSpinnerCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Create a 3D sprite or animation on a layer.
type Layer3dSpriteCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Whether depth-of-field fallbacks are disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Whether level-of-detail fallbacks are disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
	// An optional sprite node name for generator lookups.
	Name *string
	// The 3D anchor origin id (`0..8`).
	Origin *int32
	// The sprite texture path.
	TexturePath string
}

// NewLayer3dSpriteCreateOptions creates Layer3dSpriteCreateOptions with its required fields populated.
func NewLayer3dSpriteCreateOptions(texturePath string) Layer3dSpriteCreateOptions {
	return Layer3dSpriteCreateOptions{TexturePath: texturePath}
}

// Create a text on a 3D layer: a parent node at `position` holding one centred
// sprite child per letter, word, sentence, line or paragraph, in reading order,
// laid out on the node's XY plane.
type Layer3dTextCreateOptions struct {
	// The point of the text placed at `position`.
	Anchor *osb.OsbOrigin
	// The mapset-relative directory the unit images are written to.
	Directory *string
	// An optional node name.
	Name *string
	// Where the text's anchor is placed.
	Position *osb.Vector3
	// The text style.
	Style *osb.TextStyle
	// The text to render.
	Text string
	// Which units become separate sprites.
	Unit *osb.TextUnit
}

// NewLayer3dTextCreateOptions creates Layer3dTextCreateOptions with its required fields populated.
func NewLayer3dTextCreateOptions(text string) Layer3dTextCreateOptions {
	return Layer3dTextCreateOptions{Text: text}
}

// Create a 3D triangle on a layer.
type Layer3dTriangleCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin id (`0..8`).
	Origin *int32
	// The triangle texture path.
	TexturePath string
}

// NewLayer3dTriangleCreateOptions creates Layer3dTriangleCreateOptions with its required fields populated.
func NewLayer3dTriangleCreateOptions(texturePath string) Layer3dTriangleCreateOptions {
	return Layer3dTriangleCreateOptions{TexturePath: texturePath}
}

// Create an autopilot/replay cursor on a layer.
type LayerAutopilotCursorCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// How the cursor replay is produced when no `replayPath` is given
	// (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor).
	ReplayMode *osb.ReplayMode
	// An `.osr` replay file whose cursor is drawn; wins over `replayMode`.
	ReplayPath *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Set a layer's or group's static configuration: reverse depth and in/out
// points applied to every sprite and sample in it (intersected with their own).
type LayerConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them). Either point of a pair may be left
	// open: it then runs to the first or last command. Pairs are resolved into
	// ordered, merged timespans.
	ActiveSpans []osb.ActiveSpan
	// Whether children are emitted in reverse order.
	ReverseDepth *bool
}

// Resolve or create a layer by name or index.
type LayerHandleOptions struct {
	// The layer index to look up, optionally constrained by `osbLayer`.
	Index *int32
	// The layer name. When supplied without an index, the layer is created on
	// first use.
	Name *string
	// The standard osu! layer to assign when creating a custom layer, or to
	// constrain an index lookup to layers on that osu! layer. When omitted,
	// standard layer names keep their matching layer and custom names default
	// to `Foreground`.
	OsbLayer *osb.OsbLayer
}

// Create the beatmap's hit objects (circles, sliders and spinners) on a layer.
type LayerHitobjectsCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// Look up a sprite, animation or sample on a layer or group by index.
type LayerObjectOptions struct {
	// The index among the layer's sprites, animations or samples.
	Index int32
}

// NewLayerObjectOptions creates LayerObjectOptions with its required fields populated.
func NewLayerObjectOptions(index int32) LayerObjectOptions {
	return LayerObjectOptions{Index: index}
}

// Create the beatmap's spinners on a layer.
type LayerSpinnerCreateOptions struct {
	// The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.
	Beatmap *osb.Beatmap
	// The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).
	Directory *string
	// Gameplay appearance options shared with `Media.exportStoryboardVideo`.
	Gameplay *osb.GameplayOptions
	// Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`).
	// Omitting them uses NoMod for layer operations.
	Mods []string
	// An optional group/node label for `Layer2d`/`Layer3d` operations.
	Name *string
	// A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
}

// A request to create a text as a sprite group on a layer: one sprite per
// unit inside a group positioned at `position`, so group commands move the
// whole text and sprite commands move single units.
type LayerTextCreateOptions struct {
	// Which point of the text block sits at `position`.
	Anchor *osb.OsbOrigin
	// The unit image folder, relative to the mapset.
	Directory *string
	// The group position in storyboard pixels.
	Position *osb.Vector2
	// The style.
	Style *osb.TextStyle
	// The text.
	Text string
	// How the text is split into sprites.
	Unit *osb.TextUnit
}

// NewLayerTextCreateOptions creates LayerTextCreateOptions with its required fields populated.
func NewLayerTextCreateOptions(text string) LayerTextCreateOptions {
	return LayerTextCreateOptions{Text: text}
}

// Set a 2D line's static configuration and geometry.
type Line2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// The line end channel.
	End *osb.Channel2d
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The line start channel.
	Start *osb.Channel2d
	// The sprite texture path.
	TexturePath *string
	// The line thickness channel.
	Thickness *osb.Channel2d
}

// Create a 2D line node referencing a line texture with optional origin and bitmap size.
type Line2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin.
	Origin *osb.OsbOrigin
	// The line texture path.
	TexturePath string
}

// NewLine2dCreateOptions creates Line2dCreateOptions with its required fields populated.
func NewLine2dCreateOptions(texturePath string) Line2dCreateOptions {
	return Line2dCreateOptions{TexturePath: texturePath}
}

// Set a 3D line's static configuration and geometry.
type Line3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The extended-line cap overlap.
	CapOverlap *float64
	// The optional extended-line cap sprite.
	CapSprite *string
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The extended-line edge overlap.
	EdgeOverlap *float64
	// The optional extended-line edge sprite.
	EdgeSprite *string
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the extended-line end cap is enabled.
	EnableEndCap *bool
	// Whether the extended-line start cap is enabled.
	EnableStartCap *bool
	// The line end keyframes.
	End []osb.Keyframe3
	// Extended-line end thickness keyframes.
	EndThickness []osb.Keyframe1
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// Whether extended-line caps rotate with the line direction.
	OrientedCaps *bool
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The line start keyframes.
	Start []osb.Keyframe3
	// Extended-line start thickness keyframes.
	StartThickness []osb.Keyframe1
	// The texture path.
	TexturePath *string
	// The line thickness keyframes.
	Thickness []osb.Keyframe1
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D line node referencing a line texture with optional origin and bitmap size.
type Line3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin id (`0..8`).
	Origin *int32
	// The line texture path.
	TexturePath string
}

// NewLine3dCreateOptions creates Line3dCreateOptions with its required fields populated.
func NewLine3dCreateOptions(texturePath string) Line3dCreateOptions {
	return Line3dCreateOptions{TexturePath: texturePath}
}

// A `Line3d.createEx` request (extended line with separate start/end thickness).
type Line3dExCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// Cap overlap distance.
	CapOverlap *float64
	// Optional cap texture path.
	CapSprite *string
	// Minimum visible edge height.
	EdgeOverlap *float64
	// Optional edge texture path.
	EdgeSprite *string
	// Whether the end cap is enabled.
	EnableEndCap *bool
	// Whether the start cap is enabled.
	EnableStartCap *bool
	// Initial end thickness multiplier.
	EndThickness *float64
	// Whether caps rotate with the line direction.
	OrientedCaps *bool
	// The line anchor origin id (`0..8`).
	Origin *int32
	// Initial start thickness multiplier.
	StartThickness *float64
	// The body texture path.
	TexturePath string
}

// NewLine3dExCreateOptions creates Line3dExCreateOptions with its required fields populated.
func NewLine3dExCreateOptions(texturePath string) Line3dExCreateOptions {
	return Line3dExCreateOptions{TexturePath: texturePath}
}

// A line-segment intersection request.
type LineIntersectOptions struct {
	// The first segment's start.
	A1 osb.Vector2
	// The first segment's end.
	A2 osb.Vector2
	// The second segment's start.
	B1 osb.Vector2
	// The second segment's end.
	B2 osb.Vector2
}

// NewLineIntersectOptions creates LineIntersectOptions with its required fields populated.
func NewLineIntersectOptions(a1 osb.Vector2, a2 osb.Vector2, b1 osb.Vector2, b2 osb.Vector2) LineIntersectOptions {
	return LineIntersectOptions{A1: a1, A2: a2, B1: b1, B2: b2}
}

// Detect a repeating loop period in a channel or sample sequence.
type LoopDetectOptions struct {
	// Maximum candidate period.
	MaxPeriod float64
	// Minimum candidate period.
	MinPeriod float64
	// The sampled signal.
	Samples []osb.LoopSample
	// Maximum allowed mismatch.
	Tolerance float64
}

// NewLoopDetectOptions creates LoopDetectOptions with its required fields populated.
func NewLoopDetectOptions(samples []osb.LoopSample, minPeriod float64, maxPeriod float64, tolerance float64) LoopDetectOptions {
	return LoopDetectOptions{Samples: samples, MinPeriod: minPeriod, MaxPeriod: maxPeriod, Tolerance: tolerance}
}

// `Mask.layer`.
type MaskLayerOptions struct {
	// The identifier of the layer whose sprites are masked.
	Layer string
	// The mask.
	Mask osb.Mask
	// The masking options.
	Options *osb.MaskOptions
	// The storyboard.
	Storyboard osb.Storyboard
}

// NewMaskLayerOptions creates MaskLayerOptions with its required fields populated.
func NewMaskLayerOptions(storyboard osb.Storyboard, layer string, mask osb.Mask) MaskLayerOptions {
	return MaskLayerOptions{Storyboard: storyboard, Layer: layer, Mask: mask}
}

// `Mask.sprite`.
type MaskSpriteOptions struct {
	// The mask.
	Mask osb.Mask
	// The masking options.
	Options *osb.MaskOptions
	// The sprite to mask.
	Sprite osb.StoryboardSprite
}

// NewMaskSpriteOptions creates MaskSpriteOptions with its required fields populated.
func NewMaskSpriteOptions(sprite osb.StoryboardSprite, mask osb.Mask) MaskSpriteOptions {
	return MaskSpriteOptions{Sprite: sprite, Mask: mask}
}

// Return the absolute value.
type MathAbsOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAbsOptions creates MathAbsOptions with its required fields populated.
func NewMathAbsOptions(value float64) MathAbsOptions {
	return MathAbsOptions{Value: value}
}

// Return the arccosine in radians.
type MathAcosOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAcosOptions creates MathAcosOptions with its required fields populated.
func NewMathAcosOptions(value float64) MathAcosOptions {
	return MathAcosOptions{Value: value}
}

// Return the arcsine in radians.
type MathAsinOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAsinOptions creates MathAsinOptions with its required fields populated.
func NewMathAsinOptions(value float64) MathAsinOptions {
	return MathAsinOptions{Value: value}
}

// Return the four-quadrant arctangent of `y / x`.
type MathAtan2Options struct {
	// The denominator (X coordinate).
	X float64
	// The numerator (Y coordinate).
	Y float64
}

// NewMathAtan2Options creates MathAtan2Options with its required fields populated.
func NewMathAtan2Options(y float64, x float64) MathAtan2Options {
	return MathAtan2Options{Y: y, X: x}
}

// Return the arctangent in radians.
type MathAtanOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAtanOptions creates MathAtanOptions with its required fields populated.
func NewMathAtanOptions(value float64) MathAtanOptions {
	return MathAtanOptions{Value: value}
}

// Round up to the nearest integer.
type MathCeilOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathCeilOptions creates MathCeilOptions with its required fields populated.
func NewMathCeilOptions(value float64) MathCeilOptions {
	return MathCeilOptions{Value: value}
}

// Clamp a value to the interval `0.0..=1.0`.
type MathClamp01Options struct {
	// The value to clamp.
	Value float64
}

// NewMathClamp01Options creates MathClamp01Options with its required fields populated.
func NewMathClamp01Options(value float64) MathClamp01Options {
	return MathClamp01Options{Value: value}
}

// Clamp a value to the inclusive range `min..=max`.
type MathClampOptions struct {
	// The upper bound.
	Max float64
	// The lower bound.
	Min float64
	// The value to clamp.
	Value float64
}

// NewMathClampOptions creates MathClampOptions with its required fields populated.
func NewMathClampOptions(value float64, min float64, max float64) MathClampOptions {
	return MathClampOptions{Value: value, Min: min, Max: max}
}

// Return the cosine of an angle in radians.
type MathCosOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathCosOptions creates MathCosOptions with its required fields populated.
func NewMathCosOptions(value float64) MathCosOptions {
	return MathCosOptions{Value: value}
}

// Convert radians to degrees.
type MathDegreesOptions struct {
	// The angle in radians.
	Radians float64
}

// NewMathDegreesOptions creates MathDegreesOptions with its required fields populated.
func NewMathDegreesOptions(radians float64) MathDegreesOptions {
	return MathDegreesOptions{Radians: radians}
}

// Return `e` raised to the value.
type MathExpOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathExpOptions creates MathExpOptions with its required fields populated.
func NewMathExpOptions(value float64) MathExpOptions {
	return MathExpOptions{Value: value}
}

// Round down to the nearest integer.
type MathFloorOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathFloorOptions creates MathFloorOptions with its required fields populated.
func NewMathFloorOptions(value float64) MathFloorOptions {
	return MathFloorOptions{Value: value}
}

// Return the Euclidean distance from the origin to the point `(a, b)`.
type MathHypotOptions struct {
	// The first leg.
	A float64
	// The second leg.
	B float64
}

// NewMathHypotOptions creates MathHypotOptions with its required fields populated.
func NewMathHypotOptions(a float64, b float64) MathHypotOptions {
	return MathHypotOptions{A: a, B: b}
}

// Linearly interpolate between two scalars by `t`.
type MathLerpOptions struct {
	// The value at `t = 0`.
	A float64
	// The value at `t = 1`.
	B float64
	// The interpolation factor.
	T float64
}

// NewMathLerpOptions creates MathLerpOptions with its required fields populated.
func NewMathLerpOptions(a float64, b float64, t float64) MathLerpOptions {
	return MathLerpOptions{A: a, B: b, T: t}
}

// Return the base-10 logarithm.
type MathLog10Options struct {
	// The scalar operand.
	Value float64
}

// NewMathLog10Options creates MathLog10Options with its required fields populated.
func NewMathLog10Options(value float64) MathLog10Options {
	return MathLog10Options{Value: value}
}

// Return the base-2 logarithm.
type MathLog2Options struct {
	// The scalar operand.
	Value float64
}

// NewMathLog2Options creates MathLog2Options with its required fields populated.
func NewMathLog2Options(value float64) MathLog2Options {
	return MathLog2Options{Value: value}
}

// Return the natural logarithm.
type MathLogOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathLogOptions creates MathLogOptions with its required fields populated.
func NewMathLogOptions(value float64) MathLogOptions {
	return MathLogOptions{Value: value}
}

// Remap a value from one range to another.
type MathMapRangeOptions struct {
	// The input range end.
	InMax float64
	// The input range start.
	InMin float64
	// The output value at `inMax`.
	OutMax float64
	// The output value at `inMin`.
	OutMin float64
	// The value to remap.
	Value float64
}

// NewMathMapRangeOptions creates MathMapRangeOptions with its required fields populated.
func NewMathMapRangeOptions(value float64, inMin float64, inMax float64, outMin float64, outMax float64) MathMapRangeOptions {
	return MathMapRangeOptions{Value: value, InMin: inMin, InMax: inMax, OutMin: outMin, OutMax: outMax}
}

// Return the larger of two scalars.
type MathMaxOptions struct {
	// The first scalar operand.
	A float64
	// The second scalar operand.
	B float64
}

// NewMathMaxOptions creates MathMaxOptions with its required fields populated.
func NewMathMaxOptions(a float64, b float64) MathMaxOptions {
	return MathMaxOptions{A: a, B: b}
}

// Return the smaller of two scalars.
type MathMinOptions struct {
	// The first scalar operand.
	A float64
	// The second scalar operand.
	B float64
}

// NewMathMinOptions creates MathMinOptions with its required fields populated.
func NewMathMinOptions(a float64, b float64) MathMinOptions {
	return MathMinOptions{A: a, B: b}
}

// Raise `a` to the power `b`.
type MathPowOptions struct {
	// The base.
	A float64
	// The exponent.
	B float64
}

// NewMathPowOptions creates MathPowOptions with its required fields populated.
func NewMathPowOptions(a float64, b float64) MathPowOptions {
	return MathPowOptions{A: a, B: b}
}

// Convert degrees to radians.
type MathRadiansOptions struct {
	// The angle in degrees.
	Degrees float64
}

// NewMathRadiansOptions creates MathRadiansOptions with its required fields populated.
func NewMathRadiansOptions(degrees float64) MathRadiansOptions {
	return MathRadiansOptions{Degrees: degrees}
}

// Round to the nearest integer.
type MathRoundOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathRoundOptions creates MathRoundOptions with its required fields populated.
func NewMathRoundOptions(value float64) MathRoundOptions {
	return MathRoundOptions{Value: value}
}

// Round a value to the requested number of decimal digits.
type MathRoundToOptions struct {
	// The number of decimal places.
	Digits int32
	// The value to round.
	Value float64
}

// NewMathRoundToOptions creates MathRoundToOptions with its required fields populated.
func NewMathRoundToOptions(value float64, digits int32) MathRoundToOptions {
	return MathRoundToOptions{Value: value, Digits: digits}
}

// Return the sign of a value (`-1`, `0` or `1`).
type MathSignOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSignOptions creates MathSignOptions with its required fields populated.
func NewMathSignOptions(value float64) MathSignOptions {
	return MathSignOptions{Value: value}
}

// Return the sine of an angle in radians.
type MathSinOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSinOptions creates MathSinOptions with its required fields populated.
func NewMathSinOptions(value float64) MathSinOptions {
	return MathSinOptions{Value: value}
}

// Evaluate a smooth Hermite interpolation between two edges.
type MathSmoothstepOptions struct {
	// The lower edge.
	Edge0 float64
	// The upper edge.
	Edge1 float64
	// The sample point.
	X float64
}

// NewMathSmoothstepOptions creates MathSmoothstepOptions with its required fields populated.
func NewMathSmoothstepOptions(edge0 float64, edge1 float64, x float64) MathSmoothstepOptions {
	return MathSmoothstepOptions{Edge0: edge0, Edge1: edge1, X: x}
}

// Return the square root.
type MathSqrtOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSqrtOptions creates MathSqrtOptions with its required fields populated.
func NewMathSqrtOptions(value float64) MathSqrtOptions {
	return MathSqrtOptions{Value: value}
}

// Return the tangent of an angle in radians.
type MathTanOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathTanOptions creates MathTanOptions with its required fields populated.
func NewMathTanOptions(value float64) MathTanOptions {
	return MathTanOptions{Value: value}
}

// Truncate toward zero.
type MathTruncOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathTruncOptions creates MathTruncOptions with its required fields populated.
func NewMathTruncOptions(value float64) MathTruncOptions {
	return MathTruncOptions{Value: value}
}

// Compute the determinant of a 4x4 matrix.
type Matrix4DeterminantOptions struct {
	// The input matrix.
	Value osb.Matrix4
}

// NewMatrix4DeterminantOptions creates Matrix4DeterminantOptions with its required fields populated.
func NewMatrix4DeterminantOptions(value osb.Matrix4) Matrix4DeterminantOptions {
	return Matrix4DeterminantOptions{Value: value}
}

// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
type Matrix4FromEulerOptions struct {
	// The X rotation in radians.
	X float64
	// The Y rotation in radians.
	Y float64
	// The Z rotation in radians.
	Z float64
}

// NewMatrix4FromEulerOptions creates Matrix4FromEulerOptions with its required fields populated.
func NewMatrix4FromEulerOptions(x float64, y float64, z float64) Matrix4FromEulerOptions {
	return Matrix4FromEulerOptions{X: x, Y: y, Z: z}
}

// Convert a quaternion to a rotation matrix.
type Matrix4FromQuaternionOptions struct {
	// The quaternion to convert.
	Quaternion osb.Quaternion
}

// NewMatrix4FromQuaternionOptions creates Matrix4FromQuaternionOptions with its required fields populated.
func NewMatrix4FromQuaternionOptions(quaternion osb.Quaternion) Matrix4FromQuaternionOptions {
	return Matrix4FromQuaternionOptions{Quaternion: quaternion}
}

// Build a right-handed look-at view matrix.
type Matrix4LookAtOptions struct {
	// The eye position.
	Eye osb.Vector3
	// The look-at target.
	Target osb.Vector3
	// The up vector.
	Up osb.Vector3
}

// NewMatrix4LookAtOptions creates Matrix4LookAtOptions with its required fields populated.
func NewMatrix4LookAtOptions(eye osb.Vector3, target osb.Vector3, up osb.Vector3) Matrix4LookAtOptions {
	return Matrix4LookAtOptions{Eye: eye, Target: target, Up: up}
}

// Multiply two 4x4 matrices.
type Matrix4MultiplyOptions struct {
	// The left matrix.
	A osb.Matrix4
	// The right matrix.
	B osb.Matrix4
}

// NewMatrix4MultiplyOptions creates Matrix4MultiplyOptions with its required fields populated.
func NewMatrix4MultiplyOptions(a osb.Matrix4, b osb.Matrix4) Matrix4MultiplyOptions {
	return Matrix4MultiplyOptions{A: a, B: b}
}

// Build a right-handed orthographic projection matrix.
type Matrix4OrthographicOptions struct {
	// The bottom clip plane.
	Bottom float64
	// The far clip distance.
	Far float64
	// The left clip plane.
	Left float64
	// The near clip distance.
	Near float64
	// The right clip plane.
	Right float64
	// The top clip plane.
	Top float64
}

// NewMatrix4OrthographicOptions creates Matrix4OrthographicOptions with its required fields populated.
func NewMatrix4OrthographicOptions(left float64, right float64, bottom float64, top float64, near float64, far float64) Matrix4OrthographicOptions {
	return Matrix4OrthographicOptions{Left: left, Right: right, Bottom: bottom, Top: top, Near: near, Far: far}
}

// Build a right-handed perspective projection matrix.
type Matrix4PerspectiveOptions struct {
	// The aspect ratio (width / height).
	Aspect float64
	// The far clip distance.
	Far float64
	// The vertical field of view in radians.
	FovY float64
	// The near clip distance.
	Near float64
}

// NewMatrix4PerspectiveOptions creates Matrix4PerspectiveOptions with its required fields populated.
func NewMatrix4PerspectiveOptions(fovY float64, aspect float64, near float64, far float64) Matrix4PerspectiveOptions {
	return Matrix4PerspectiveOptions{FovY: fovY, Aspect: aspect, Near: near, Far: far}
}

// Build a rotation matrix around the X axis (radians).
type Matrix4RotationXOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMatrix4RotationXOptions creates Matrix4RotationXOptions with its required fields populated.
func NewMatrix4RotationXOptions(angle float64) Matrix4RotationXOptions {
	return Matrix4RotationXOptions{Angle: angle}
}

// Build a rotation matrix around the Y axis (radians).
type Matrix4RotationYOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMatrix4RotationYOptions creates Matrix4RotationYOptions with its required fields populated.
func NewMatrix4RotationYOptions(angle float64) Matrix4RotationYOptions {
	return Matrix4RotationYOptions{Angle: angle}
}

// Build a rotation matrix around the Z axis (radians).
type Matrix4RotationZOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMatrix4RotationZOptions creates Matrix4RotationZOptions with its required fields populated.
func NewMatrix4RotationZOptions(angle float64) Matrix4RotationZOptions {
	return Matrix4RotationZOptions{Angle: angle}
}

// Build a scale matrix.
type Matrix4ScaleOptions struct {
	// The per-axis scale.
	Scale osb.Vector3
}

// NewMatrix4ScaleOptions creates Matrix4ScaleOptions with its required fields populated.
func NewMatrix4ScaleOptions(scale osb.Vector3) Matrix4ScaleOptions {
	return Matrix4ScaleOptions{Scale: scale}
}

// Project a 3D point through a 4x4 matrix.
type Matrix4TransformPointOptions struct {
	// The transform matrix.
	Matrix osb.Matrix4
	// The point to transform.
	Point osb.Vector3
}

// NewMatrix4TransformPointOptions creates Matrix4TransformPointOptions with its required fields populated.
func NewMatrix4TransformPointOptions(matrix osb.Matrix4, point osb.Vector3) Matrix4TransformPointOptions {
	return Matrix4TransformPointOptions{Matrix: matrix, Point: point}
}

// Transform a 4D vector by a 4x4 matrix.
type Matrix4TransformVectorOptions struct {
	// The transform matrix.
	Matrix osb.Matrix4
	// The vector to transform.
	Vector osb.Vector4
}

// NewMatrix4TransformVectorOptions creates Matrix4TransformVectorOptions with its required fields populated.
func NewMatrix4TransformVectorOptions(matrix osb.Matrix4, vector osb.Vector4) Matrix4TransformVectorOptions {
	return Matrix4TransformVectorOptions{Matrix: matrix, Vector: vector}
}

// Build a translation matrix.
type Matrix4TranslationOptions struct {
	// The translation vector.
	Translation osb.Vector3
}

// NewMatrix4TranslationOptions creates Matrix4TranslationOptions with its required fields populated.
func NewMatrix4TranslationOptions(translation osb.Vector3) Matrix4TranslationOptions {
	return Matrix4TranslationOptions{Translation: translation}
}

// Transpose a 4x4 matrix.
type Matrix4TransposeOptions struct {
	// The matrix to transpose.
	Value osb.Matrix4
}

// NewMatrix4TransposeOptions creates Matrix4TransposeOptions with its required fields populated.
func NewMatrix4TransposeOptions(value osb.Matrix4) Matrix4TransposeOptions {
	return Matrix4TransposeOptions{Value: value}
}

// A media probe request (`Media.info`).
type MediaInfoOptions struct {
	// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
	// `ffmpeg`, then `PATH`).
	FfprobePath *string
	// The media file to read.
	Path string
}

// NewMediaInfoOptions creates MediaInfoOptions with its required fields populated.
func NewMediaInfoOptions(path string) MediaInfoOptions {
	return MediaInfoOptions{Path: path}
}

// A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
// media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
type MediaSetToolsOptions struct {
	// The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
	Ffmpeg *string
	// The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
	Ffprobe *string
}

// Set a 2D mesh's static configuration and geometry.
type Mesh2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The mesh faces.
	Faces []osb.MeshFace
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Material name to sprite path.
	Materials map[string]string
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The mesh point channels.
	Points []osb.Channel2d
	// The sprite texture path.
	TexturePath *string
	// The mesh vertices.
	Vertices []osb.Vector2
}

// Create a 2D mesh node with optional texture, origin and bitmap size.
type Mesh2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// A label for debugging.
	Name *string
	// The texture anchor origin.
	Origin *osb.OsbOrigin
	// The default texture path.
	TexturePath *string
}

// A request to reflect a 2D mesh state across its local axes.
type Mesh2dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object2dState
}

// NewMesh2dRotationFlipOptions creates Mesh2dRotationFlipOptions with its required fields populated.
func NewMesh2dRotationFlipOptions(state osb.Object2dState) Mesh2dRotationFlipOptions {
	return Mesh2dRotationFlipOptions{State: state}
}

// Set a 3D mesh's static configuration and geometry.
type Mesh3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The mesh faces.
	Faces []osb.MeshFace
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Material name to sprite path.
	Materials map[string]string
	// A label for debugging.
	Name *string
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The mesh point channels.
	Points [][]osb.Keyframe3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The mesh vertices.
	Vertices []osb.Vector3
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D mesh node with optional name, texture, origin and bitmap size.
type Mesh3dCreateOptions struct {
	// A label for debugging.
	Name *string
}

// A request to reflect a 3D mesh state across its local axes.
type Mesh3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object3dState
}

// NewMesh3dRotationFlipOptions creates Mesh3dRotationFlipOptions with its required fields populated.
func NewMesh3dRotationFlipOptions(state osb.Object3dState) Mesh3dRotationFlipOptions {
	return Mesh3dRotationFlipOptions{State: state}
}

// Append a child node, sprite or sprite group to a 2D group node and return
// the updated node.
type Node2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
	// The node to update.
	Node osb.Node2d
}

// NewNode2dAddChildOptions creates Node2dAddChildOptions with its required fields populated.
func NewNode2dAddChildOptions(node osb.Node2d, child osb.Node2dChild) Node2dAddChildOptions {
	return Node2dAddChildOptions{Node: node, Child: child}
}

// Append several child nodes, sprites and sprite groups to a 2D group node and
// return the updated node.
type Node2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
	// The node to update.
	Node osb.Node2d
}

// NewNode2dAddChildrenOptions creates Node2dAddChildrenOptions with its required fields populated.
func NewNode2dAddChildrenOptions(node osb.Node2d, children []osb.Node2dChild) Node2dAddChildrenOptions {
	return Node2dAddChildrenOptions{Node: node, Children: children}
}

// A node screen-bounds query.
type Node2dBoundsOptions struct {
	// A custom bounds rectangle.
	Bounds *osb.Box2
	// An additional origin offset.
	OriginOffset *osb.Vector2
	// The sprite size including depth.
	Size osb.Vector3
	// The sample time in milliseconds.
	Time float64
}

// NewNode2dBoundsOptions creates Node2dBoundsOptions with its required fields populated.
func NewNode2dBoundsOptions(time float64, size osb.Vector3) Node2dBoundsOptions {
	return Node2dBoundsOptions{Time: time, Size: size}
}

// A node command-clear request.
type Node2dClearOptions struct {
	// Whether overlapping commands are trimmed.
	CleanCut *bool
	// The range start in milliseconds.
	FromTime *float64
	// The optional command kind to clear.
	Kind *osb.StoryboardCommandKind
	// The range end in milliseconds.
	ToTime *float64
}

// A 2D node command request (also used by scene-embedded nodes).
type Node2dCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The command's end value payload.
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command kind.
	Kind *osb.StoryboardCommandKind
	// The parameter kind for a parameter command.
	Parameter *osb.ParameterType
	// The command's start value payload.
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime *float64
}

// Set a 2D node's static configuration (the shared object configuration plus its origin).
type Node2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
}

// Create an empty 2D group node with an optional name and layer.
type Node2dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A node loop-group start request.
type Node2dLoopOptions struct {
	// The number of iterations.
	Count *float64
	// The loop start time in milliseconds.
	StartTime *float64
}

// A node name update request.
type Node2dNameOptions struct {
	// The new display name.
	Name *string
}

// An orientation command request for a 2D node using quaternion interpolation.
type Node2dOrientationOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending orientation quaternion.
	End *osb.Vector4
	// The command end time in milliseconds.
	EndTime *float64
	// The axes locked during quaternion interpolation.
	LockedAxes []osb.ChannelAxis
	// The starting orientation quaternion.
	Start *osb.Vector4
	// The command start time in milliseconds.
	StartTime *float64
}

// A parameter command request for a 2D node.
type Node2dParameterCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar amount.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The parameter kind.
	Parameter *osb.ParameterType
	// The starting scalar amount.
	Start *float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode2dParameterCommandOptions creates Node2dParameterCommandOptions with its required fields populated.
func NewNode2dParameterCommandOptions(startTime float64) Node2dParameterCommandOptions {
	return Node2dParameterCommandOptions{StartTime: startTime, EndTime: &startTime}
}

// A scalar command request for a 2D node.
type Node2dScalarCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar value.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The starting scalar value.
	Start float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode2dScalarCommandOptions creates Node2dScalarCommandOptions with its required fields populated.
func NewNode2dScalarCommandOptions(startTime float64, start float64) Node2dScalarCommandOptions {
	return Node2dScalarCommandOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Return the 2D node subtree's keyframed time span.
type Node2dTimeRangeOptions struct {
	// The node to inspect.
	Node osb.Node2d
}

// NewNode2dTimeRangeOptions creates Node2dTimeRangeOptions with its required fields populated.
func NewNode2dTimeRangeOptions(node osb.Node2d) Node2dTimeRangeOptions {
	return Node2dTimeRangeOptions{Node: node}
}

// A toggle command request (additive, flipH, flipV) for a 2D node.
type Node2dToggleCommandOptions struct {
	// The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
	EndTime *float64
	// The time the toggle starts in milliseconds.
	StartTime float64
}

// NewNode2dToggleCommandOptions creates Node2dToggleCommandOptions with its required fields populated.
func NewNode2dToggleCommandOptions(startTime float64) Node2dToggleCommandOptions {
	return Node2dToggleCommandOptions{StartTime: startTime, EndTime: &startTime}
}

// A node trigger-group start request.
type Node2dTriggerOptions struct {
	// The trigger end time in milliseconds.
	EndTime *float64
	// The trigger group index.
	Group *int32
	// The trigger name.
	Name *string
	// The trigger start time in milliseconds.
	StartTime *float64
}

// A vector command request for a 2D node.
type Node2dVectorCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending vector value.
	End *osb.Vector2
	// The command end time in milliseconds.
	EndTime *float64
	// The starting vector value.
	Start osb.Vector2
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode2dVectorCommandOptions creates Node2dVectorCommandOptions with its required fields populated.
func NewNode2dVectorCommandOptions(startTime float64, start osb.Vector2) Node2dVectorCommandOptions {
	return Node2dVectorCommandOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Append a child node, sprite or sprite group to a 3D group node and return
// the updated node.
type Node3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
	// The node to update.
	Node osb.Node3d
}

// NewNode3dAddChildOptions creates Node3dAddChildOptions with its required fields populated.
func NewNode3dAddChildOptions(node osb.Node3d, child osb.Node3dChild) Node3dAddChildOptions {
	return Node3dAddChildOptions{Node: node, Child: child}
}

// Append several child nodes, sprites and sprite groups to a 3D group node and
// return the updated node.
type Node3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
	// The node to update.
	Node osb.Node3d
}

// NewNode3dAddChildrenOptions creates Node3dAddChildrenOptions with its required fields populated.
func NewNode3dAddChildrenOptions(node osb.Node3d, children []osb.Node3dChild) Node3dAddChildrenOptions {
	return Node3dAddChildrenOptions{Node: node, Children: children}
}

// A node screen-bounds query in 3D.
type Node3dBoundsOptions struct {
	// A custom bounds rectangle.
	Bounds *osb.Box2
	// An additional origin offset.
	OriginOffset *osb.Vector2
	// The sprite size including depth.
	Size osb.Vector3
	// The sample time in milliseconds.
	Time float64
}

// NewNode3dBoundsOptions creates Node3dBoundsOptions with its required fields populated.
func NewNode3dBoundsOptions(time float64, size osb.Vector3) Node3dBoundsOptions {
	return Node3dBoundsOptions{Time: time, Size: size}
}

// A 3D node command-clear request.
type Node3dClearOptions struct {
	// Whether overlapping commands are trimmed.
	CleanCut *bool
	// The range start in milliseconds.
	FromTime *float64
	// The optional command kind to clear.
	Kind *osb.StoryboardCommandKind
	// The range end in milliseconds.
	ToTime *float64
}

// A 3D node command request.
type Node3dCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The command's end value payload.
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command kind.
	Kind *osb.StoryboardCommandKind
	// The parameter kind for a parameter command.
	Parameter *osb.ParameterType
	// The command's start value payload.
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime *float64
}

// Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).
type Node3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The painter's-algorithm depth.
	ZDepth *float64
}

// A `Node3d.create` request: an empty group node.
type Node3dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A 3D node loop-group start request.
type Node3dLoopOptions struct {
	// The number of iterations.
	Count *float64
	// The loop start time in milliseconds.
	StartTime *float64
}

// A 3D node name update request.
type Node3dNameOptions struct {
	// The new display name.
	Name *string
}

// An orientation command request for a 3D node using quaternion interpolation.
type Node3dOrientationOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending orientation quaternion.
	End *osb.Vector4
	// The command end time in milliseconds.
	EndTime *float64
	// The axes locked during quaternion interpolation.
	LockedAxes []osb.ChannelAxis
	// The starting orientation quaternion.
	Start *osb.Vector4
	// The command start time in milliseconds.
	StartTime *float64
}

// A parameter command request for a 3D node.
type Node3dParameterCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar amount.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The parameter kind.
	Parameter *osb.ParameterType
	// The starting scalar amount.
	Start *float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode3dParameterCommandOptions creates Node3dParameterCommandOptions with its required fields populated.
func NewNode3dParameterCommandOptions(startTime float64) Node3dParameterCommandOptions {
	return Node3dParameterCommandOptions{StartTime: startTime, EndTime: &startTime}
}

// A scalar command request for a 3D node.
type Node3dScalarCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar value.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The starting scalar value.
	Start float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode3dScalarCommandOptions creates Node3dScalarCommandOptions with its required fields populated.
func NewNode3dScalarCommandOptions(startTime float64, start float64) Node3dScalarCommandOptions {
	return Node3dScalarCommandOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Return the 3D node subtree's keyframed time span.
type Node3dTimeRangeOptions struct {
	// The node to inspect.
	Node osb.Node3d
}

// NewNode3dTimeRangeOptions creates Node3dTimeRangeOptions with its required fields populated.
func NewNode3dTimeRangeOptions(node osb.Node3d) Node3dTimeRangeOptions {
	return Node3dTimeRangeOptions{Node: node}
}

// A toggle command request (additive, flipH, flipV) for a 3D node.
type Node3dToggleCommandOptions struct {
	// The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
	EndTime *float64
	// The time the toggle starts in milliseconds.
	StartTime float64
}

// NewNode3dToggleCommandOptions creates Node3dToggleCommandOptions with its required fields populated.
func NewNode3dToggleCommandOptions(startTime float64) Node3dToggleCommandOptions {
	return Node3dToggleCommandOptions{StartTime: startTime, EndTime: &startTime}
}

// A 3D node trigger-group start request.
type Node3dTriggerOptions struct {
	// The trigger end time in milliseconds.
	EndTime *float64
	// The trigger group index.
	Group *int32
	// The trigger name.
	Name *string
	// The trigger start time in milliseconds.
	StartTime *float64
}

// A vector command request for a 3D node.
type Node3dVectorCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending vector value.
	End *osb.Vector3
	// The command end time in milliseconds.
	EndTime *float64
	// The starting vector value.
	Start osb.Vector3
	// The command start time in milliseconds.
	StartTime float64
}

// NewNode3dVectorCommandOptions creates Node3dVectorCommandOptions with its required fields populated.
func NewNode3dVectorCommandOptions(startTime float64, start osb.Vector3) Node3dVectorCommandOptions {
	return Node3dVectorCommandOptions{StartTime: startTime, Start: start, EndTime: &startTime, End: &start}
}

// Append a child to a 2D object.
type Object2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
}

// NewObject2dAddChildOptions creates Object2dAddChildOptions with its required fields populated.
func NewObject2dAddChildOptions(child osb.Node2dChild) Object2dAddChildOptions {
	return Object2dAddChildOptions{Child: child}
}

// Append several children to a 2D object.
type Object2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
}

// NewObject2dAddChildrenOptions creates Object2dAddChildrenOptions with its required fields populated.
func NewObject2dAddChildrenOptions(children []osb.Node2dChild) Object2dAddChildrenOptions {
	return Object2dAddChildrenOptions{Children: children}
}

// An additive-blend mutation request for a 2D sprite.
type Object2dAdditiveOptions struct {
	// Whether additive blending is enabled.
	Additive *bool
	// The easing function.
	Easing *osb.EasingValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A 2D object color mutation request.
type Object2dColorOptions struct {
	// A constant color value.
	Color *osb.Color4
	// The easing function.
	Easing *osb.EasingValue
	// The color at the end.
	End *osb.Color4
	// The command end time in milliseconds.
	EndTime *float64
	// The color at the start.
	Start *osb.Color4
	// The command start time in milliseconds.
	StartTime float64
}

// NewObject2dColorOptions creates Object2dColorOptions with its required fields populated.
func NewObject2dColorOptions(startTime float64) Object2dColorOptions {
	return Object2dColorOptions{StartTime: startTime, EndTime: &startTime}
}

// Set a 2D object's static configuration and return its information.
//
// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
type Object2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
}

// A 2D object exclusion mutation request.
type Object2dExcludeOptions struct {
	// Whether the object is excluded from output.
	Exclude bool
}

// NewObject2dExcludeOptions creates Object2dExcludeOptions with its required fields populated.
func NewObject2dExcludeOptions(exclude bool) Object2dExcludeOptions {
	return Object2dExcludeOptions{Exclude: exclude}
}

// A 2D object fade-opacity mutation request.
type Object2dFadeOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The opacity at the end.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// A constant opacity value.
	Opacity *float64
	// The opacity at the start.
	Start *float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewObject2dFadeOptions creates Object2dFadeOptions with its required fields populated.
func NewObject2dFadeOptions(startTime float64) Object2dFadeOptions {
	return Object2dFadeOptions{StartTime: startTime, EndTime: &startTime}
}

// Look up a child of a 2D object by index.
type Object2dGetChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject2dGetChildOptions creates Object2dGetChildOptions with its required fields populated.
func NewObject2dGetChildOptions(index int32) Object2dGetChildOptions {
	return Object2dGetChildOptions{Index: index}
}

// Remove a child from a 2D object by index.
type Object2dRemoveChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject2dRemoveChildOptions creates Object2dRemoveChildOptions with its required fields populated.
func NewObject2dRemoveChildOptions(index int32) Object2dRemoveChildOptions {
	return Object2dRemoveChildOptions{Index: index}
}

// Remove several children from a 2D object by index.
type Object2dRemoveChildrenOptions struct {
	// The zero-based child indexes.
	Indexes []int32
}

// NewObject2dRemoveChildrenOptions creates Object2dRemoveChildrenOptions with its required fields populated.
func NewObject2dRemoveChildrenOptions(indexes []int32) Object2dRemoveChildrenOptions {
	return Object2dRemoveChildrenOptions{Indexes: indexes}
}

// A request to sample a 2D node.
type Object2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject2dStateOptions creates Object2dStateOptions with its required fields populated.
func NewObject2dStateOptions(time float64) Object2dStateOptions {
	return Object2dStateOptions{Time: time}
}

// An active-state query for a 2D object.
type Object2dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject2dTimeOptions creates Object2dTimeOptions with its required fields populated.
func NewObject2dTimeOptions(time float64) Object2dTimeOptions {
	return Object2dTimeOptions{Time: time}
}

// A `.osb` write request for a 2D object.
type Object2dWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
}

// Append a child to a 3D object.
type Object3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
}

// NewObject3dAddChildOptions creates Object3dAddChildOptions with its required fields populated.
func NewObject3dAddChildOptions(child osb.Node3dChild) Object3dAddChildOptions {
	return Object3dAddChildOptions{Child: child}
}

// Append several children to a 3D object.
type Object3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
}

// NewObject3dAddChildrenOptions creates Object3dAddChildrenOptions with its required fields populated.
func NewObject3dAddChildrenOptions(children []osb.Node3dChild) Object3dAddChildrenOptions {
	return Object3dAddChildrenOptions{Children: children}
}

// An additive-blend mutation request for a 3D sprite.
type Object3dAdditiveOptions struct {
	// Whether additive blending is enabled.
	Additive *bool
	// The easing function.
	Easing *osb.EasingValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A 3D object color mutation request.
type Object3dColorOptions struct {
	// A constant color value.
	Color *osb.Color4
	// The easing function.
	Easing *osb.EasingValue
	// The color at the end.
	End *osb.Color4
	// The command end time in milliseconds.
	EndTime *float64
	// The color at the start.
	Start *osb.Color4
	// The command start time in milliseconds.
	StartTime float64
}

// NewObject3dColorOptions creates Object3dColorOptions with its required fields populated.
func NewObject3dColorOptions(startTime float64) Object3dColorOptions {
	return Object3dColorOptions{StartTime: startTime, EndTime: &startTime}
}

// Set a 3D object's static configuration and return its information.
//
// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
type Object3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
}

// A 3D object exclusion mutation request.
type Object3dExcludeOptions struct {
	// Whether the object is excluded from output.
	Exclude bool
}

// NewObject3dExcludeOptions creates Object3dExcludeOptions with its required fields populated.
func NewObject3dExcludeOptions(exclude bool) Object3dExcludeOptions {
	return Object3dExcludeOptions{Exclude: exclude}
}

// A 3D object fade-opacity mutation request.
type Object3dFadeOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The opacity at the end.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// A constant opacity value.
	Opacity *float64
	// The opacity at the start.
	Start *float64
	// The command start time in milliseconds.
	StartTime float64
}

// NewObject3dFadeOptions creates Object3dFadeOptions with its required fields populated.
func NewObject3dFadeOptions(startTime float64) Object3dFadeOptions {
	return Object3dFadeOptions{StartTime: startTime, EndTime: &startTime}
}

// Look up a child of a 3D object by index.
type Object3dGetChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject3dGetChildOptions creates Object3dGetChildOptions with its required fields populated.
func NewObject3dGetChildOptions(index int32) Object3dGetChildOptions {
	return Object3dGetChildOptions{Index: index}
}

// Remove a child from a 3D object by index.
type Object3dRemoveChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject3dRemoveChildOptions creates Object3dRemoveChildOptions with its required fields populated.
func NewObject3dRemoveChildOptions(index int32) Object3dRemoveChildOptions {
	return Object3dRemoveChildOptions{Index: index}
}

// Remove several children from a 3D object by index.
type Object3dRemoveChildrenOptions struct {
	// The zero-based child indexes.
	Indexes []int32
}

// NewObject3dRemoveChildrenOptions creates Object3dRemoveChildrenOptions with its required fields populated.
func NewObject3dRemoveChildrenOptions(indexes []int32) Object3dRemoveChildrenOptions {
	return Object3dRemoveChildrenOptions{Indexes: indexes}
}

// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
type Object3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object3dState
}

// NewObject3dRotationFlipOptions creates Object3dRotationFlipOptions with its required fields populated.
func NewObject3dRotationFlipOptions(state osb.Object3dState) Object3dRotationFlipOptions {
	return Object3dRotationFlipOptions{State: state}
}

// A request to sample a 3D node.
type Object3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject3dStateOptions creates Object3dStateOptions with its required fields populated.
func NewObject3dStateOptions(time float64) Object3dStateOptions {
	return Object3dStateOptions{Time: time}
}

// An active-state query for a 3D object.
type Object3dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject3dTimeOptions creates Object3dTimeOptions with its required fields populated.
func NewObject3dTimeOptions(time float64) Object3dTimeOptions {
	return Object3dTimeOptions{Time: time}
}

// A `.osb` write request for a 3D object.
type Object3dWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
}

// An `.osu` optimization request.
type OptimizeOsuOptions struct {
	// The `.osu` beatmap text.
	Text string
}

// NewOptimizeOsuOptions creates OptimizeOsuOptions with its required fields populated.
func NewOptimizeOsuOptions(text string) OptimizeOsuOptions {
	return OptimizeOsuOptions{Text: text}
}

// `Optimize.reduceCommands`: resample and simplify an existing storyboard's
// commands with the generate sampling (per kind; loops and triggers kept).
type OptimizeReduceCommandsOptions struct {
	// Detect repeating commands as loops when parsing `text` (default `true`).
	DetectLoops *bool
	// Converts selected easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Export the reduced storyboard as `.osb` text with these settings and
	// return `osb` instead of `storyboard`.
	ExportSettings *osb.ExportSettings
	// The per-kind sampling (the generate defaults when absent).
	Sampling *osb.CommandSampling
	// The storyboard model. Give `text` instead to parse, reduce and (with
	// `exportSettings`) export in one call.
	Storyboard *osb.Storyboard
	// `.osb` or `.osu` text to parse (alternative to `storyboard`).
	Text *string
	// The sample step in milliseconds when the sampling sets none (default `16`).
	TimeStep *float64
}

// `Optimize.reduceKeyframes`: simplify a keyframe list on its own.
type OptimizeReduceKeyframesOptions struct {
	// Converts selected easings into sampled linear keyframes (disabled by default).
	EasingBake *osb.EasingBake
	// The keyframes (any number of value components).
	Keyframes []osb.ChannelKeyframe
	// How they are reduced.
	Sampling *osb.KeyframeSampling
}

// NewOptimizeReduceKeyframesOptions creates OptimizeReduceKeyframesOptions with its required fields populated.
func NewOptimizeReduceKeyframesOptions(keyframes []osb.ChannelKeyframe) OptimizeReduceKeyframesOptions {
	return OptimizeReduceKeyframesOptions{Keyframes: keyframes}
}

// An `.osb` optimization request.
type OptimizeRequestOptions struct {
	// Optional writer/export settings for the optimized `.osb` text.
	ExportSettings *osb.ExportSettings
	// The optimization options.
	Options osb.OptimizeOptions
	// The `.osb` storyboard text.
	Text string
}

// NewOptimizeRequestOptions creates OptimizeRequestOptions with its required fields populated.
func NewOptimizeRequestOptions(text string, options osb.OptimizeOptions) OptimizeRequestOptions {
	return OptimizeRequestOptions{Text: text, Options: options}
}

// `Optimize.smoothKeyframes`: remove jitter from a keyframe list without
// reducing it.
type OptimizeSmoothKeyframesOptions struct {
	// Converts selected easings into sampled linear keyframes (disabled by default).
	EasingBake *osb.EasingBake
	// The keyframes (any number of value components).
	Keyframes []osb.ChannelKeyframe
	// The One Euro filter settings (defaults when absent).
	Smoothing *osb.MotionSmoothing
}

// NewOptimizeSmoothKeyframesOptions creates OptimizeSmoothKeyframesOptions with its required fields populated.
func NewOptimizeSmoothKeyframesOptions(keyframes []osb.ChannelKeyframe) OptimizeSmoothKeyframesOptions {
	return OptimizeSmoothKeyframesOptions{Keyframes: keyframes}
}

// A live-model optimization/export request.
type OptimizeStoryboardOptions struct {
	// Optional writer/export settings for the optimized `.osb` text.
	ExportSettings *osb.ExportSettings
	// The optimization options.
	Options osb.OptimizeOptions
	// The storyboard model (`Generator.storyboard` shape).
	Storyboard osb.Storyboard
}

// NewOptimizeStoryboardOptions creates OptimizeStoryboardOptions with its required fields populated.
func NewOptimizeStoryboardOptions(storyboard osb.Storyboard, options osb.OptimizeOptions) OptimizeStoryboardOptions {
	return OptimizeStoryboardOptions{Storyboard: storyboard, Options: options}
}

// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
type OrientationResolveOptions struct {
	// The projected sprite context.
	Context osb.ProjectionContext
	// The orientation algorithm.
	Orientation osb.SpriteOrientation
}

// NewOrientationResolveOptions creates OrientationResolveOptions with its required fields populated.
func NewOrientationResolveOptions(orientation osb.SpriteOrientation, context osb.ProjectionContext) OrientationResolveOptions {
	return OrientationResolveOptions{Orientation: orientation, Context: context}
}

// Return an anchor origin's offset vector for an image size.
type OriginGetOriginVectorOptions struct {
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginGetOriginVectorOptions creates OriginGetOriginVectorOptions with its required fields populated.
func NewOriginGetOriginVectorOptions(origin osb.OsbOrigin, width float64, height float64) OriginGetOriginVectorOptions {
	return OriginGetOriginVectorOptions{Origin: origin, Width: width, Height: height}
}

// Check whether a rotated sprite's bounds intersect the screen.
type OriginInScreenBoundsOptions struct {
	// The resolved origin offset.
	Origin osb.Vector2
	// The sprite centre.
	Position osb.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osb.Vector2
}

// NewOriginInScreenBoundsOptions creates OriginInScreenBoundsOptions with its required fields populated.
func NewOriginInScreenBoundsOptions(position osb.Vector2, size osb.Vector2, rotation float64, origin osb.Vector2) OriginInScreenBoundsOptions {
	return OriginInScreenBoundsOptions{Position: position, Size: size, Rotation: rotation, Origin: origin}
}

// Resolve a 3D anchor point relative to an image size and origin.
type OriginResolveAnchor3dOptions struct {
	// The anchor offset in texture pixels.
	Anchor osb.Vector3
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginResolveAnchor3dOptions creates OriginResolveAnchor3dOptions with its required fields populated.
func NewOriginResolveAnchor3dOptions(origin osb.OsbOrigin, anchor osb.Vector3, width float64, height float64) OriginResolveAnchor3dOptions {
	return OriginResolveAnchor3dOptions{Origin: origin, Anchor: anchor, Width: width, Height: height}
}

// Resolve a 2D anchor point relative to an image size and origin.
type OriginResolveAnchorOptions struct {
	// The anchor offset in texture pixels.
	Anchor osb.Vector2
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginResolveAnchorOptions creates OriginResolveAnchorOptions with its required fields populated.
func NewOriginResolveAnchorOptions(origin osb.OsbOrigin, anchor osb.Vector2, width float64, height float64) OriginResolveAnchorOptions {
	return OriginResolveAnchorOptions{Origin: origin, Anchor: anchor, Width: width, Height: height}
}

// An `.osz` export request.
type OszExportOptions struct {
	// The files to pack (they are stored under their base names).
	Files []string
	// The output `.osz` path.
	Output string
}

// NewOszExportOptions creates OszExportOptions with its required fields populated.
func NewOszExportOptions(output string, files []string) OszExportOptions {
	return OszExportOptions{Output: output, Files: files}
}

// An `.osz` import request.
type OszImportOptions struct {
	// The directory to extract into.
	OutputDir string
	// The `.osz` path.
	Path string
}

// NewOszImportOptions creates OszImportOptions with its required fields populated.
func NewOszImportOptions(path string, outputDir string) OszImportOptions {
	return OszImportOptions{Path: path, OutputDir: outputDir}
}

// A request for the current object's parent in a tree.
type ParentOptions struct {
	// The root scene, when resolving a scene child parent.
	Scene *osb.Scene2d
	// The root 3D scene, when resolving a scene child parent.
	Scene3d *osb.Scene3d
}

// A binary STL/GLB parsing request.
type ParseBytesOptions struct {
	// The file bytes.
	Bytes []int32
	// Parsing/material options.
	ParseOptions *osb.ObjParseOptions
}

// NewParseBytesOptions creates ParseBytesOptions with its required fields populated.
func NewParseBytesOptions(bytes []int32) ParseBytesOptions {
	return ParseBytesOptions{Bytes: bytes}
}

// A text-based OBJ parsing request.
type ParseObjOptions struct {
	// Parsing/material options.
	ParseOptions *osb.ObjParseOptions
	// The OBJ text.
	Text string
}

// NewParseObjOptions creates ParseObjOptions with its required fields populated.
func NewParseObjOptions(text string) ParseObjOptions {
	return ParseObjOptions{Text: text}
}

// A request parsing storyboard text into the storyboard model.
type ParseStoryboardOptions struct {
	// Detect consistently repeating commands and turn them into loop groups
	// (default `true`; `false` keeps the authored command layout).
	DetectLoops *bool
	// The `.osb` or `.osu [Events]` text payload.
	Text string
}

// NewParseStoryboardOptions creates ParseStoryboardOptions with its required fields populated.
func NewParseStoryboardOptions(text string) ParseStoryboardOptions {
	return ParseStoryboardOptions{Text: text}
}

// A request carrying a single file path.
type PathOptions struct {
	// The input file path.
	Path string
}

// NewPathOptions creates PathOptions with its required fields populated.
func NewPathOptions(path string) PathOptions {
	return PathOptions{Path: path}
}

// An archive's bytes.
type ProjectBytesOptions struct {
	// The archive bytes.
	Bytes []int32
}

// NewProjectBytesOptions creates ProjectBytesOptions with its required fields populated.
func NewProjectBytesOptions(bytes []int32) ProjectBytesOptions {
	return ProjectBytesOptions{Bytes: bytes}
}

// `Project.clearData`: a project folder and the tables whose rows stay.
type ProjectClearDataOptions struct {
	// Tables to leave untouched (ignoring ASCII case), such as a settings table.
	Keep []string
	// The manifest file name (`osbp.yaml` by default).
	ManifestFile *string
	// The project root.
	Root string
}

// NewProjectClearDataOptions creates ProjectClearDataOptions with its required fields populated.
func NewProjectClearDataOptions(root string) ProjectClearDataOptions {
	return ProjectClearDataOptions{Root: root}
}

// A project folder.
type ProjectFolderOptions struct {
	// The manifest file name (`osbp.yaml` by default).
	ManifestFile *string
	// The project root.
	Root string
}

// NewProjectFolderOptions creates ProjectFolderOptions with its required fields populated.
func NewProjectFolderOptions(root string) ProjectFolderOptions {
	return ProjectFolderOptions{Root: root}
}

// A manifest.
type ProjectManifestOptions struct {
	// The manifest.
	Manifest osb.ProjectManifest
}

// NewProjectManifestOptions creates ProjectManifestOptions with its required fields populated.
func NewProjectManifestOptions(manifest osb.ProjectManifest) ProjectManifestOptions {
	return ProjectManifestOptions{Manifest: manifest}
}

// `Project.packFolder`.
type ProjectPackFolderOptions struct {
	// Extra files (e.g. the After Effects project), replacing collected files
	// with the same path.
	ExtraEntries []osb.ArchiveEntry
	// Extra files read from disk (e.g. a large After Effects project), so
	// their bytes are not sent with the request. They replace collected
	// files and `extra_entries` with the same path.
	ExtraFiles []osb.ArchiveFile
	// The gzip level (0-9, default 6).
	Level *int32
	// The manifest file name (`osbp.yaml` by default).
	ManifestFile *string
	// Write the archive to this file instead of returning its bytes.
	Output *string
	// The project root.
	Root string
}

// NewProjectPackFolderOptions creates ProjectPackFolderOptions with its required fields populated.
func NewProjectPackFolderOptions(root string) ProjectPackFolderOptions {
	return ProjectPackFolderOptions{Root: root}
}

// `Project.pack`: archive entries.
type ProjectPackOptions struct {
	// The files to archive.
	Entries []osb.ArchiveEntry
	// The gzip level (0-9, default 6).
	Level *int32
}

// NewProjectPackOptions creates ProjectPackOptions with its required fields populated.
func NewProjectPackOptions(entries []osb.ArchiveEntry) ProjectPackOptions {
	return ProjectPackOptions{Entries: entries}
}

// `Project.setExtension`.
type ProjectSetExtensionOptions struct {
	// The adapter id.
	AdapterId string
	// The manifest.
	Manifest osb.ProjectManifest
	// The adapter's data (`null` removes it).
	Value interface{}
}

// NewProjectSetExtensionOptions creates ProjectSetExtensionOptions with its required fields populated.
func NewProjectSetExtensionOptions(manifest osb.ProjectManifest, adapterId string, value interface{}) ProjectSetExtensionOptions {
	return ProjectSetExtensionOptions{Manifest: manifest, AdapterId: adapterId, Value: value}
}

// `Project.unpackFolder`.
type ProjectUnpackFolderOptions struct {
	// The archive bytes (used when `path` is absent).
	Bytes []int32
	// The manifest file name (`osbp.yaml` by default).
	ManifestFile *string
	// The archive file.
	Path *string
	// The folder to extract into.
	Target string
}

// NewProjectUnpackFolderOptions creates ProjectUnpackFolderOptions with its required fields populated.
func NewProjectUnpackFolderOptions(target string) ProjectUnpackFolderOptions {
	return ProjectUnpackFolderOptions{Target: target}
}

// Return the conjugate of a quaternion.
type QuaternionConjugateOptions struct {
	// The input quaternion.
	Quaternion osb.Quaternion
}

// NewQuaternionConjugateOptions creates QuaternionConjugateOptions with its required fields populated.
func NewQuaternionConjugateOptions(quaternion osb.Quaternion) QuaternionConjugateOptions {
	return QuaternionConjugateOptions{Quaternion: quaternion}
}

// Compute the dot product of two quaternions.
type QuaternionDotOptions struct {
	// The first quaternion.
	A osb.Quaternion
	// The second quaternion.
	B osb.Quaternion
}

// NewQuaternionDotOptions creates QuaternionDotOptions with its required fields populated.
func NewQuaternionDotOptions(a osb.Quaternion, b osb.Quaternion) QuaternionDotOptions {
	return QuaternionDotOptions{A: a, B: b}
}

// Build a quaternion from an axis and an angle (radians).
type QuaternionFromAxisAngleOptions struct {
	// The rotation angle in radians.
	Angle float64
	// The rotation axis.
	Axis osb.Vector3
}

// NewQuaternionFromAxisAngleOptions creates QuaternionFromAxisAngleOptions with its required fields populated.
func NewQuaternionFromAxisAngleOptions(axis osb.Vector3, angle float64) QuaternionFromAxisAngleOptions {
	return QuaternionFromAxisAngleOptions{Axis: axis, Angle: angle}
}

// Build a quaternion from intrinsic XYZ Euler angles (radians).
type QuaternionFromEulerOptions struct {
	// The X rotation in radians.
	X float64
	// The Y rotation in radians.
	Y float64
	// The Z rotation in radians.
	Z float64
}

// NewQuaternionFromEulerOptions creates QuaternionFromEulerOptions with its required fields populated.
func NewQuaternionFromEulerOptions(x float64, y float64, z float64) QuaternionFromEulerOptions {
	return QuaternionFromEulerOptions{X: x, Y: y, Z: z}
}

// Return the length of a quaternion.
type QuaternionLengthOptions struct {
	// The input quaternion.
	Quaternion osb.Quaternion
}

// NewQuaternionLengthOptions creates QuaternionLengthOptions with its required fields populated.
func NewQuaternionLengthOptions(quaternion osb.Quaternion) QuaternionLengthOptions {
	return QuaternionLengthOptions{Quaternion: quaternion}
}

// Multiply two quaternions.
type QuaternionMultiplyOptions struct {
	// The left quaternion.
	A osb.Quaternion
	// The right quaternion.
	B osb.Quaternion
}

// NewQuaternionMultiplyOptions creates QuaternionMultiplyOptions with its required fields populated.
func NewQuaternionMultiplyOptions(a osb.Quaternion, b osb.Quaternion) QuaternionMultiplyOptions {
	return QuaternionMultiplyOptions{A: a, B: b}
}

// Normalize a quaternion to unit length.
type QuaternionNormalizeOptions struct {
	// The quaternion to normalize.
	Quaternion osb.Quaternion
}

// NewQuaternionNormalizeOptions creates QuaternionNormalizeOptions with its required fields populated.
func NewQuaternionNormalizeOptions(quaternion osb.Quaternion) QuaternionNormalizeOptions {
	return QuaternionNormalizeOptions{Quaternion: quaternion}
}

// Rotate a 3D vector by a quaternion.
type QuaternionRotateVectorOptions struct {
	// The rotation quaternion.
	Quaternion osb.Quaternion
	// The vector to rotate.
	Vector osb.Vector3
}

// NewQuaternionRotateVectorOptions creates QuaternionRotateVectorOptions with its required fields populated.
func NewQuaternionRotateVectorOptions(quaternion osb.Quaternion, vector osb.Vector3) QuaternionRotateVectorOptions {
	return QuaternionRotateVectorOptions{Quaternion: quaternion, Vector: vector}
}

// Spherically interpolate between two quaternions.
type QuaternionSlerpOptions struct {
	// The quaternion at `t = 0`.
	A osb.Quaternion
	// The quaternion at `t = 1`.
	B osb.Quaternion
	// The interpolation factor.
	T float64
}

// NewQuaternionSlerpOptions creates QuaternionSlerpOptions with its required fields populated.
func NewQuaternionSlerpOptions(a osb.Quaternion, b osb.Quaternion, t float64) QuaternionSlerpOptions {
	return QuaternionSlerpOptions{A: a, B: b, T: t}
}

// Convert a quaternion to a rotation matrix.
type QuaternionToMatrixOptions struct {
	// The quaternion to convert.
	Quaternion osb.Quaternion
}

// NewQuaternionToMatrixOptions creates QuaternionToMatrixOptions with its required fields populated.
func NewQuaternionToMatrixOptions(quaternion osb.Quaternion) QuaternionToMatrixOptions {
	return QuaternionToMatrixOptions{Quaternion: quaternion}
}

// An integer random request (`min..max` with an exclusive upper bound).
type RandomIntOptions struct {
	// The exclusive upper bound.
	Max int64
	// The inclusive lower bound.
	Min int64
}

// NewRandomIntOptions creates RandomIntOptions with its required fields populated.
func NewRandomIntOptions(min int64, max int64) RandomIntOptions {
	return RandomIntOptions{Min: min, Max: max}
}

// A deterministic random request.
type RandomOptions struct {
	// The exclusive upper bound.
	Max float64
	// The inclusive lower bound.
	Min float64
}

// NewRandomOptions creates RandomOptions with its required fields populated.
func NewRandomOptions(min float64, max float64) RandomOptions {
	return RandomOptions{Min: min, Max: max}
}

// Set the deterministic RNG seed.
type RandomSeedOptions struct {
	// The new RNG seed.
	Seed int64
}

// NewRandomSeedOptions creates RandomSeedOptions with its required fields populated.
func NewRandomSeedOptions(seed int64) RandomSeedOptions {
	return RandomSeedOptions{Seed: seed}
}

// `Render.planBakes`.
type RenderPlanBakesOptions struct {
	// The planning options.
	Options *osb.BakePlanOptions
	// The After Effects project.
	Project osb.AeProject
}

// NewRenderPlanBakesOptions creates RenderPlanBakesOptions with its required fields populated.
func NewRenderPlanBakesOptions(project osb.AeProject) RenderPlanBakesOptions {
	return RenderPlanBakesOptions{Project: project}
}

// A shape-rendering request: a canvas, a background and a shape list.
type RenderShapesOptions struct {
	// The background colour (default transparent).
	Background *osb.RgbaColor
	// The canvas height in pixels.
	Height int32
	// The output file path (its extension selects the format).
	Output string
	// The shapes to draw, in order.
	Shapes []osb.Shape
	// Render at `n`x and downsample for anti-aliasing (default `1`).
	Supersample *int32
	// The canvas width in pixels.
	Width int32
}

// NewRenderShapesOptions creates RenderShapesOptions with its required fields populated.
func NewRenderShapesOptions(width int32, height int32, shapes []osb.Shape, output string) RenderShapesOptions {
	return RenderShapesOptions{Width: width, Height: height, Shapes: shapes, Output: output}
}

// A generic object lookup request against a scene or the generator runtime.
type RuntimeObjectLookupOptions struct {
	// The object index to look up.
	Index *int32
	// The object name to look up.
	Name *string
}

// Set a sample's static configuration: export flag and in/out points (a
// sample playing outside them is dropped from output).
type SampleConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them). Either point of a pair may be left
	// open: it then runs to the first or last command. Pairs are resolved into
	// ordered, merged timespans.
	ActiveSpans []osb.ActiveSpan
	// Whether the sample is excluded from output.
	Exclude *bool
}

// Set a sample's excluded flag.
type SampleExcludeOptions struct {
	// Whether the sample is excluded from output.
	Exclude bool
}

// NewSampleExcludeOptions creates SampleExcludeOptions with its required fields populated.
func NewSampleExcludeOptions(exclude bool) SampleExcludeOptions {
	return SampleExcludeOptions{Exclude: exclude}
}

// Write one sample to its `.osb` text line with writer settings.
type SampleWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
}

// Create or configure the sampling of generated `color` commands.
type SamplingColorOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.ColorSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `fade` commands.
type SamplingFadeOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.FadeSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `move` commands.
type SamplingMoveOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.MoveSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `moveX` commands.
type SamplingMoveXOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.MoveXSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `moveY` commands.
type SamplingMoveYOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.MoveYSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of every generated command kind.
type SamplingOptions struct {
	// The default reduction algorithm for every kind.
	Algorithm *osb.SamplingAlgorithm
	// `color` sampling.
	Color *osb.ColorSampling
	// The default decimal places for every kind.
	Decimals *int32
	// Converts selected easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// The default end threshold (ms before the last keyframe kept as sampled).
	EndThreshold *float64
	// `fade` sampling.
	Fade *osb.FadeSampling
	// `move` sampling.
	Move *osb.MoveSampling
	// `moveX` sampling.
	MoveX *osb.MoveXSampling
	// `moveY` sampling.
	MoveY *osb.MoveYSampling
	// `rotate` sampling.
	Rotate *osb.RotateSampling
	// A sampling value to start from; the other fields override it.
	Sampling *osb.CommandSampling
	// `scale` sampling.
	Scale *osb.ScaleSampling
	// `scaleVec` sampling.
	ScaleVec *osb.ScaleVecSampling
	// The default jitter smoothing for every kind (off by default).
	Smoothing *osb.MotionSmoothing
	// The default start threshold (ms from the first keyframe kept as sampled).
	StartThreshold *float64
	// The default start and end threshold (ms kept as sampled) for every kind.
	Threshold *float64
	// The default sample step in milliseconds for every kind.
	TimeStep *float64
}

// Create or configure the sampling of generated `rotate` commands.
type SamplingRotateOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.RotateSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `scale` commands.
type SamplingScaleOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.ScaleSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// Create or configure the sampling of generated `scaleVec` commands.
type SamplingScaleVecOptions struct {
	// The reduction algorithm.
	Algorithm *osb.SamplingAlgorithm
	// Decimal places each value is rounded to.
	Decimals *int32
	// Converts easings into sampled linear commands (disabled by default).
	EasingBake *osb.EasingBake
	// Milliseconds before the last keyframe kept as sampled (not reduced).
	EndThreshold *float64
	// A sampling value to start from; the other fields override it.
	Sampling *osb.ScaleVecSampling
	// Removes jitter before reducing (inherits the sampling default; off by default).
	Smoothing *osb.MotionSmoothing
	// Milliseconds from the first keyframe kept as sampled (not reduced).
	StartThreshold *float64
	// Milliseconds at the start of the command set kept as sampled (not
	// reduced); sets both thresholds when `startThreshold`/`endThreshold`
	// are unset.
	Threshold *float64
	// The sample step in milliseconds.
	TimeStep *float64
	// The largest error a reduced command may have, in this kind's units.
	Tolerance *float64
}

// A `Scene2d.addChild` request: append a child node, sprite or group to a
// scene's root.
type Scene2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
	// The scene to update.
	Scene osb.Scene2d
}

// NewScene2dAddChildOptions creates Scene2dAddChildOptions with its required fields populated.
func NewScene2dAddChildOptions(scene osb.Scene2d, child osb.Node2dChild) Scene2dAddChildOptions {
	return Scene2dAddChildOptions{Scene: scene, Child: child}
}

// A `Scene2d.addChildren` request: append several children to a scene's root.
type Scene2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
	// The scene to update.
	Scene osb.Scene2d
}

// NewScene2dAddChildrenOptions creates Scene2dAddChildrenOptions with its required fields populated.
func NewScene2dAddChildrenOptions(scene osb.Scene2d, children []osb.Node2dChild) Scene2dAddChildrenOptions {
	return Scene2dAddChildrenOptions{Scene: scene, Children: children}
}

// Wire request for `Scene2d.addTimeline` with its payload fields.
type Scene2dAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewScene2dAddTimelineOptions creates Scene2dAddTimelineOptions with its required fields populated.
func NewScene2dAddTimelineOptions(timeline osb.TimelineContext) Scene2dAddTimelineOptions {
	return Scene2dAddTimelineOptions{Timeline: timeline}
}

// Set a 2D scene's static configuration and return its information.
type Scene2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
}

// A `Scene2d.createNode` request: an empty group node.
type Scene2dCreateNodeOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Scene2d.generate` request: a plain 2D scene.
type Scene2dGenerateOptions struct {
	// The 2D scene.
	Input osb.Scene2d
}

// NewScene2dGenerateOptions creates Scene2dGenerateOptions with its required fields populated.
func NewScene2dGenerateOptions(input osb.Scene2d) Scene2dGenerateOptions {
	return Scene2dGenerateOptions{Input: input}
}

// A 2D scene sampling request.
type Scene2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewScene2dStateOptions creates Scene2dStateOptions with its required fields populated.
func NewScene2dStateOptions(time float64) Scene2dStateOptions {
	return Scene2dStateOptions{Time: time}
}

// A `Scene2d.timeRange` request: read a scene's keyframed span.
type Scene2dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osb.Scene2d
}

// NewScene2dTimeRangeOptions creates Scene2dTimeRangeOptions with its required fields populated.
func NewScene2dTimeRangeOptions(scene osb.Scene2d) Scene2dTimeRangeOptions {
	return Scene2dTimeRangeOptions{Scene: scene}
}

// A `Scene3d.addChild` request: append a child node, sprite or group to a
// scene's root list.
type Scene3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
	// The scene to update.
	Scene osb.Scene3d
}

// NewScene3dAddChildOptions creates Scene3dAddChildOptions with its required fields populated.
func NewScene3dAddChildOptions(scene osb.Scene3d, child osb.Node3dChild) Scene3dAddChildOptions {
	return Scene3dAddChildOptions{Scene: scene, Child: child}
}

// A `Scene3d.addChildren` request: append several children to a scene's root list.
type Scene3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
	// The scene to update.
	Scene osb.Scene3d
}

// NewScene3dAddChildrenOptions creates Scene3dAddChildrenOptions with its required fields populated.
func NewScene3dAddChildrenOptions(scene osb.Scene3d, children []osb.Node3dChild) Scene3dAddChildrenOptions {
	return Scene3dAddChildrenOptions{Scene: scene, Children: children}
}

// Wire request for `Scene3d.addTimeline` with its payload fields.
type Scene3dAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewScene3dAddTimelineOptions creates Scene3dAddTimelineOptions with its required fields populated.
func NewScene3dAddTimelineOptions(timeline osb.TimelineContext) Scene3dAddTimelineOptions {
	return Scene3dAddTimelineOptions{Timeline: timeline}
}

// Set a 3D scene's static configuration and return its information.
type Scene3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
}

// A `Scene3d.generate` request: a plain 3D scene.
type Scene3dGenerateOptions struct {
	// The 3D scene.
	Input osb.Scene3d
}

// NewScene3dGenerateOptions creates Scene3dGenerateOptions with its required fields populated.
func NewScene3dGenerateOptions(input osb.Scene3d) Scene3dGenerateOptions {
	return Scene3dGenerateOptions{Input: input}
}

// A 3D scene sampling request.
type Scene3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewScene3dStateOptions creates Scene3dStateOptions with its required fields populated.
func NewScene3dStateOptions(time float64) Scene3dStateOptions {
	return Scene3dStateOptions{Time: time}
}

// A `Scene3d.timeRange` request: read a scene's keyframed span.
type Scene3dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osb.Scene3d
}

// NewScene3dTimeRangeOptions creates Scene3dTimeRangeOptions with its required fields populated.
func NewScene3dTimeRangeOptions(scene osb.Scene3d) Scene3dTimeRangeOptions {
	return Scene3dTimeRangeOptions{Scene: scene}
}

// A 3D scene camera factory request.
type SceneCamera3dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// The 3D projection kind.
	Kind *osb.Camera3dKind
	// An optional camera name.
	Name *string
	// Occlusion culling / hidden-surface removal options.
	Occlusion *osb.OcclusionOptions
}

// A 2D scene camera factory request.
type SceneCameraCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// An optional camera name.
	Name *string
}

// A scene camera lookup request.
type SceneCameraLookupOptions struct {
	// The camera index to look up.
	Index *int32
	// The camera name to look up.
	Name *string
}

// A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
type SceneCreateOptions struct {
	// An optional scene selection index.
	Index *int64
	// An optional scene name for generator lookups.
	Name *string
}

// A `Generator.generateScene` request: the scene to bake.
type SceneGenerateOptions struct {
	// The generate options (time step, sampling, filters, easing intensities,
	// offsets and loops), from `Generator.createGenerateOptions`.
	Options *osb.GenerateOptions
	// The 2D or 3D scene.
	Scene osb.Scene
}

// NewSceneGenerateOptions creates SceneGenerateOptions with its required fields populated.
func NewSceneGenerateOptions(scene osb.Scene) SceneGenerateOptions {
	return SceneGenerateOptions{Scene: scene}
}

// A scene object factory request with a target scene.
type SceneTargetOptions struct {
	// An optional layer.
	Layer *osb.OsbLayer
	// An optional object name.
	Name *string
	// The target scene.
	Scene *osb.Scene2d
	// The target 3D scene.
	Scene3d *osb.Scene3d
}

// `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
type ScriptgenAeBrewOptions struct {
	// The baking options for `project`.
	Bake *osb.AeStoryboardOptions
	// Generate options applied to `project`'s keyframes before baking.
	Generate *osb.GenerateOptions
	// The script options.
	Options *osb.AeBrewScriptOptions
	// The After Effects project to bake (used when `storyboard` is omitted).
	Project *osb.AeProject
	// The storyboard to mirror.
	Storyboard *osb.Storyboard
}

// `Scriptgen.sdk`.
type ScriptgenSdkOptions struct {
	// The language to emit.
	Language *osb.SdkLanguage
	// The module (class/constant) name (`AeProject` by default).
	Module *string
	// The After Effects project.
	Project osb.AeProject
}

// NewScriptgenSdkOptions creates ScriptgenSdkOptions with its required fields populated.
func NewScriptgenSdkOptions(project osb.AeProject) ScriptgenSdkOptions {
	return ScriptgenSdkOptions{Project: project}
}

// `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard`
// composition) or from baking `project` (one source file per composition).
type ScriptgenStorybrewOptions struct {
	// The baking options for `project`.
	Bake *osb.AeStoryboardOptions
	// Generate options applied to `project`'s keyframes before baking.
	Generate *osb.GenerateOptions
	// The script options.
	Options *osb.StorybrewScriptOptions
	// The After Effects project to bake (used when `storyboard` is omitted).
	Project *osb.AeProject
	// The storyboard to mirror.
	Storyboard *osb.Storyboard
}

// A Douglas-Peucker simplification request.
type SimplifyOptions struct {
	// The polyline to simplify.
	Points []osb.Vector2
	// The maximum deviation to allow.
	Tolerance float64
}

// NewSimplifyOptions creates SimplifyOptions with its required fields populated.
func NewSimplifyOptions(points []osb.Vector2, tolerance float64) SimplifyOptions {
	return SimplifyOptions{Points: points, Tolerance: tolerance}
}

// Set a 2D sprite's static configuration (the node configuration plus its texture).
type Sprite2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The sprite texture path.
	TexturePath *string
}

// Create a 2D sprite node value.
type Sprite2dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Whether depth-of-field fallbacks are disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Whether level-of-detail fallbacks are disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
	// An optional sprite node name for generator lookups.
	Name *string
	// The 2D anchor origin.
	Origin *osb.OsbOrigin
	// The sprite texture path.
	TexturePath string
}

// NewSprite2dCreateOptions creates Sprite2dCreateOptions with its required fields populated.
func NewSprite2dCreateOptions(texturePath string) Sprite2dCreateOptions {
	return Sprite2dCreateOptions{TexturePath: texturePath}
}

// Set a 3D sprite's static configuration (the node configuration plus its texture).
type Sprite3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D sprite node value.
type Sprite3dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Whether depth-of-field fallbacks are disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Whether level-of-detail fallbacks are disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
	// An optional sprite node name for generator lookups.
	Name *string
	// The 3D anchor origin id (`0..8`).
	Origin *int32
	// The sprite texture path.
	TexturePath string
}

// NewSprite3dCreateOptions creates Sprite3dCreateOptions with its required fields populated.
func NewSprite3dCreateOptions(texturePath string) Sprite3dCreateOptions {
	return Sprite3dCreateOptions{TexturePath: texturePath}
}

// An instance screen-bounds query.
type SpriteBoundsOptions struct {
	// A custom storyboard bounds rectangle (defaults to the widescreen area).
	Bounds *osb.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osb.Vector2
	// The sprite's bitmap size in pixels.
	Size osb.Vector2
	// The sample time in milliseconds.
	Time float64
}

// NewSpriteBoundsOptions creates SpriteBoundsOptions with its required fields populated.
func NewSpriteBoundsOptions(time float64, size osb.Vector2) SpriteBoundsOptions {
	return SpriteBoundsOptions{Time: time, Size: size}
}

// Clear commands of one kind on a sprite, optionally within a time range.
type SpriteClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osb.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// NewSpriteClearCommandsOptions creates SpriteClearCommandsOptions with its required fields populated.
func NewSpriteClearCommandsOptions(kind osb.StoryboardCommandKind) SpriteClearCommandsOptions {
	return SpriteClearCommandsOptions{Kind: kind}
}

// Clear all commands on a sprite, optionally within a time range.
type SpriteClearOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Set a sprite's (or animation's) static configuration: name, export flags and
// After Effects-style in/out points. Output clips the commands to the points:
// commands crossing a point are split there and the state at the in point is
// held, like a texture switch, so motion stays continuous.
type SpriteConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them). Either point of a pair may be left
	// open: it then runs to the first or last command. Pairs are resolved into
	// ordered, merged timespans.
	ActiveSpans []osb.ActiveSpan
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether the sprite is excluded from output.
	Exclude *bool
	// The sprite's name.
	Name *string
}

// Set a sprite's excluded flag.
type SpriteExcludeOptions struct {
	// Whether the sprite is excluded from output.
	Exclude bool
}

// NewSpriteExcludeOptions creates SpriteExcludeOptions with its required fields populated.
func NewSpriteExcludeOptions(exclude bool) SpriteExcludeOptions {
	return SpriteExcludeOptions{Exclude: exclude}
}

// Generate procedural sprite resources and return the manifest of written files.
type SpriteGenerateOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osb.Vector2
	// The projected sprite context.
	Context osb.ProjectionContext
	// The output directory.
	OutDir string
	// The subdivision strategy.
	Projection osb.SpriteProjection
	// The source sprite path.
	SourcePath string
}

// NewSpriteGenerateOptions creates SpriteGenerateOptions with its required fields populated.
func NewSpriteGenerateOptions(context osb.ProjectionContext, sourcePath string, outDir string, anchor []float64, projection osb.SpriteProjection, bitmapSize osb.Vector2) SpriteGenerateOptions {
	return SpriteGenerateOptions{Context: context, SourcePath: sourcePath, OutDir: outDir, Anchor: anchor, Projection: projection, BitmapSize: bitmapSize}
}

// Update a sprite's initial state, name or exclusion flag.
type SpriteInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial color.
	Color *osb.Color4
	// The new command split threshold.
	CommandSplitThreshold *float64
	// The new excluded flag.
	Exclude *bool
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new sprite name.
	Name *string
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The new anchor origin.
	Origin *osb.OsbOrigin
	// The new initial position.
	Position *osb.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osb.Vector2
	// The new texture path.
	TexturePath *string
}

// Set a sprite's name.
type SpriteNameOptions struct {
	// The new sprite name.
	Name string
}

// NewSpriteNameOptions creates SpriteNameOptions with its required fields populated.
func NewSpriteNameOptions(name string) SpriteNameOptions {
	return SpriteNameOptions{Name: name}
}

// A request to switch a sprite to another texture at a time with a hard cut.
type SpriteSwitchTextureOptions struct {
	// How long the old sprite keeps drawing after `time`, in milliseconds.
	Overlap *float64
	// The new texture path (relative to the mapset).
	TexturePath string
	// The switch time in milliseconds.
	Time float64
}

// NewSpriteSwitchTextureOptions creates SpriteSwitchTextureOptions with its required fields populated.
func NewSpriteSwitchTextureOptions(time float64, texturePath string) SpriteSwitchTextureOptions {
	return SpriteSwitchTextureOptions{Time: time, TexturePath: texturePath}
}

// A sprite handle pair plus a sample time.
type SpriteTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewSpriteTimeOptions creates SpriteTimeOptions with its required fields populated.
func NewSpriteTimeOptions(time float64) SpriteTimeOptions {
	return SpriteTimeOptions{Time: time}
}

// Write one sprite to its `.osb` text form with writer settings.
type SpriteWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
}

// Several `;`-separated statements without parameters.
type SqliteBatchOptions struct {
	// The database handle from `Sqlite.open`.
	Handle int32
	// The SQL statements.
	Sql string
}

// NewSqliteBatchOptions creates SqliteBatchOptions with its required fields populated.
func NewSqliteBatchOptions(handle int32, sql string) SqliteBatchOptions {
	return SqliteBatchOptions{Handle: handle, Sql: sql}
}

// A request naming an open database.
type SqliteHandleOptions struct {
	// The database handle from `Sqlite.open`.
	Handle int32
}

// NewSqliteHandleOptions creates SqliteHandleOptions with its required fields populated.
func NewSqliteHandleOptions(handle int32) SqliteHandleOptions {
	return SqliteHandleOptions{Handle: handle}
}

// A request to migrate a database's schema.
type SqliteMigrateOptions struct {
	// The database handle from `Sqlite.open`.
	Handle int32
	// The migrations, in any order; those above the database's version and
	// up to the target run in version order.
	Migrations []osb.SqliteMigration
	// The version to end at (default: the highest migration version).
	TargetVersion *int64
}

// NewSqliteMigrateOptions creates SqliteMigrateOptions with its required fields populated.
func NewSqliteMigrateOptions(handle int32, migrations []osb.SqliteMigration) SqliteMigrateOptions {
	return SqliteMigrateOptions{Handle: handle, Migrations: migrations}
}

// A request to mount a database as the `IO` file system.
type SqliteMountOptions struct {
	// The column names (each defaults to the configured default column).
	Columns *osb.SqliteFileColumns
	// The database handle from `Sqlite.open`.
	Handle int32
	// The table that holds the files (default: the configured default table,
	// `osbtk_files` unless changed; created when missing). ASCII letters,
	// digits and `_`, not starting with a digit or `sqlite_`.
	Table *string
}

// NewSqliteMountOptions creates SqliteMountOptions with its required fields populated.
func NewSqliteMountOptions(handle int32) SqliteMountOptions {
	return SqliteMountOptions{Handle: handle}
}

// A request to open a SQLite database.
type SqliteOpenOptions struct {
	// Create the file when it is missing (default `true`; ignored when read-only).
	Create *bool
	// The database file path, or `:memory:` for a database that lives only in
	// memory (default: the configured default path, `osbtk.db` unless changed
	// with `Sqlite.setDefaults`).
	Path *string
	// Open the database read-only (default `false`).
	Readonly *bool
}

// A `Sqlite.setDefaults` request: only the given fields change.
type SqliteSetDefaultsOptions struct {
	// The file table's column names; only the given ones change.
	Columns *osb.SqliteFileColumns
	// The database `Sqlite.open` uses when given no path.
	Path *string
	// The file table `Sqlite.mount` uses.
	Table *string
	// The schema version stamped on databases `Sqlite.open` creates; `0`
	// stamps nothing.
	UserVersion *int64
}

// One SQL statement and its parameters.
type SqliteStatementOptions struct {
	// The database handle from `Sqlite.open`.
	Handle int32
	// The parameters: an array for `?` placeholders, or an object for named
	// ones (`:name`, `@name` or `$name`, with or without the prefix). Values
	// are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as
	// `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text.
	Params interface{}
	// The SQL statement.
	Sql string
}

// NewSqliteStatementOptions creates SqliteStatementOptions with its required fields populated.
func NewSqliteStatementOptions(handle int32, sql string) SqliteStatementOptions {
	return SqliteStatementOptions{Handle: handle, Sql: sql}
}

// A request to set a database's schema version.
type SqliteUserVersionOptions struct {
	// The database handle from `Sqlite.open`.
	Handle int32
	// The schema version (`PRAGMA user_version`).
	Version int64
}

// NewSqliteUserVersionOptions creates SqliteUserVersionOptions with its required fields populated.
func NewSqliteUserVersionOptions(handle int32, version int64) SqliteUserVersionOptions {
	return SqliteUserVersionOptions{Handle: handle, Version: version}
}

// Start a loop group.
type StartLoopGroupOptions struct {
	// The number of iterations.
	Count float64
	// The loop start time in milliseconds.
	StartTime float64
}

// NewStartLoopGroupOptions creates StartLoopGroupOptions with its required fields populated.
func NewStartLoopGroupOptions(startTime float64, count float64) StartLoopGroupOptions {
	return StartLoopGroupOptions{StartTime: startTime, Count: count}
}

// Start a trigger group.
type StartTriggerGroupOptions struct {
	// The trigger end time in milliseconds.
	EndTime float64
	// The trigger group index.
	Group int32
	// The trigger name (matches a hit object).
	Name string
	// The trigger start time in milliseconds.
	StartTime float64
}

// NewStartTriggerGroupOptions creates StartTriggerGroupOptions with its required fields populated.
func NewStartTriggerGroupOptions(name string, startTime float64, endTime float64, group int32) StartTriggerGroupOptions {
	return StartTriggerGroupOptions{Name: name, StartTime: startTime, EndTime: endTime, Group: group}
}

// A storyboard-to-video export request.
type StoryboardVideoOptions struct {
	// The audio bitrate in kbit/s (unset: the encoder's default).
	AudioBitrate *int32
	// The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
	AudioCodec *osb.AudioCodec
	// An optional audio track to mux.
	AudioPath *string
	// Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).
	Backend *osb.ProcessingBackend
	// An optional beatmap model: its audio timeline, metadata, background,
	// hit objects and replay timing are used for the export.
	Beatmap *osb.Beatmap
	// The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
	// The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
	// `.mkv`, ...).
	Codec *osb.VideoCodec
	// Explicit logical CPU core indices to use.
	CpuCores []int32
	// The constant-rate-factor quality (`0`-`51`; lower is better). In the
	// browser it is the encoder's quantizer.
	Crf *int32
	// Embed the beatmap metadata as video metadata (default when a beatmap is
	// given).
	EmbedMetadata *bool
	// Embed a thumbnail in the video (default when a beatmap or thumbnail is
	// available).
	EmbedThumbnail *bool
	// The end time in seconds (default: the last command's end time, even past the soundtrack).
	End *float64
	// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
	FfmpegPath *string
	// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
	// `ffmpeg`, then `PATH`).
	FfprobePath *string
	// The image format for `Media.exportStoryboardFrames` (default PNG).
	Format *osb.FrameImageFormat
	// The frame rate (default `60`).
	Fps *float64
	// Gameplay rendering options and per-element visibility toggles.
	Gameplay *osb.GameplayOptions
	// Opacity of the whole gameplay composite (all hit objects, follow
	// points, overlays and the replay cursor grouped together), from `0`
	// (transparent) to `1` (opaque; default). The composite is flattened
	// before fading, so hit-object pieces never show through each other.
	GameplayOpacity *float64
	// Preferred GPU adapter name substring.
	GpuAdapter *string
	// Explicit GPU adapter index.
	GpuIndex *int32
	// Use GPU hardware acceleration for frame rendering when available (default `true`).
	HardwareAcceleration *bool
	// The output height in pixels.
	Height int32
	// Draw the beatmap's osu! hit objects (default when a beatmap is given).
	Hitobjects *bool
	// Enable gameplay hitsounds mixed into the soundtrack (default: enabled
	// when a beatmap is supplied). Samples come from `mapsetPath` when given,
	// otherwise from the skin.
	Hitsounds *bool
	// The JPEG quality for exported frames (`1`-`100`, default `90`).
	JpegQuality *int32
	// The mapset folder (or `.osz` archive / `.osu` file) used to load
	// beatmap hitsound samples and default audio/background assets.
	MapsetPath *string
	// Maximum CPU worker threads used while rendering frames.
	MaxCpuCores *int32
	// Maximum number of GPU frames in flight.
	MaxGpuFrames *int32
	// Maximum GPU VRAM budget in MiB.
	MaxGpuVramMb *int32
	// Maximum CPU memory budget in MiB.
	MaxMemoryMb *int32
	// Enabled osu!standard mods by acronym or name (for example `["HD",
	// "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
	// gameplay for storyboard showcases) when neither `replayPath` nor
	// `replayMode` is given; an empty list enables NoMod (visible gameplay).
	Mods []string
	// The output path: the video/GIF file, or the output directory for
	// exported frames.
	Output string
	// The output directory for `Media.exportStoryboardFrames` (overrides
	// `output` when set).
	OutputDir *string
	// The output pixel format (default `yuv420p`).
	PixelFormat *osb.PixelFormat
	// The encoder speed/size trade-off (ffmpeg `-preset`; native only).
	Preset *osb.VideoPreset
	// How to produce cursor input when no `replayPath` is given (default:
	// generated by the active automation mod; an explicit `replayPath` wins).
	ReplayMode *osb.ReplayMode
	// An `.osr` replay file whose cursor is rendered over the gameplay.
	ReplayPath *string
	// The storyboard playfield width in pixels (default `854`, the widescreen
	// field centered on `x = 320` with bounds `-107..747`).
	ResolutionX *float64
	// The storyboard playfield height in pixels (default `480`).
	ResolutionY *float64
	// The directory textures are resolved against.
	ResourceDir string
	// Export several time ranges at once: one video/GIF file or frame
	// directory per segment. Each segment's missing `start`/`end` falls back
	// to the request's.
	Segments []osb.ExportSegment
	// Use the skin's hitsound samples instead of samples from `mapsetPath`
	// (default `false`).
	SkinHitsounds *bool
	// A skin folder path or `.osk` archive used to draw hit objects and
	// resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
	SkinPath *string
	// The start time in seconds in the beatmap/audio timeline (default: the
	// beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio
	// timeline or the storyboard's first command without one; negative
	// storyboard pre-roll is preserved by shifting).
	Start *float64
	// How much to darken the storyboard under the gameplay (`0` = none, `1` =
	// fully black); values above `1` are treated as percentages.
	StoryboardDim *float64
	// Opacity of the storyboard composite (all storyboard sprites grouped
	// together, above and below the gameplay layer), from `0` (transparent)
	// to `1` (opaque; default). The composite is flattened before fading.
	StoryboardOpacity *float64
	// The `.osb` storyboard text.
	Text string
	// An explicit thumbnail image path (default: the beatmap background, or a
	// frame at `PreviewTime + 5s` when available).
	ThumbnailPath *string
	// The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
	ThumbnailTime *float64
	// `Media.exportStoryboardFrames` only: export just the frame at this time
	// in seconds (same timeline as `start`).
	Time *float64
	// `Media.exportStoryboardFrames` only: export just the frames at these
	// times in seconds (same timeline as `start`), one file each.
	Times []float64
	// The video bitrate in kbit/s (unset: quality-based, from `crf`).
	VideoBitrate *int32
	// The output width in pixels.
	Width int32
}

// NewStoryboardVideoOptions creates StoryboardVideoOptions with its required fields populated.
func NewStoryboardVideoOptions(text string, resourceDir string, output string, width int32, height int32) StoryboardVideoOptions {
	return StoryboardVideoOptions{Text: text, ResourceDir: resourceDir, Output: output, Width: width, Height: height}
}

// A polyline stroking request.
type StrokeOptions struct {
	// Whether the centreline is closed (default `false`).
	Closed *bool
	// The centreline points.
	Points []osb.Vector2
	// The total stroke width.
	Width float64
}

// NewStrokeOptions creates StrokeOptions with its required fields populated.
func NewStrokeOptions(points []osb.Vector2, width float64) StrokeOptions {
	return StrokeOptions{Points: points, Width: width}
}

// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
type SubdivisionOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osb.Vector2
	// The projected sprite context.
	Context osb.ProjectionContext
	// The subdivision strategy.
	Projection osb.SpriteProjection
}

// NewSubdivisionOptions creates SubdivisionOptions with its required fields populated.
func NewSubdivisionOptions(context osb.ProjectionContext, anchor []float64, projection osb.SpriteProjection, bitmapSize osb.Vector2) SubdivisionOptions {
	return SubdivisionOptions{Context: context, Anchor: anchor, Projection: projection, BitmapSize: bitmapSize}
}

// A text layout/plane request.
type TextLayoutOptions struct {
	// The glyph atlas.
	Atlas osb.GlyphAtlas
	// The layout options.
	LayoutOptions *osb.TextOptions
	// The text.
	Text string
}

// NewTextLayoutOptions creates TextLayoutOptions with its required fields populated.
func NewTextLayoutOptions(text string, atlas osb.GlyphAtlas) TextLayoutOptions {
	return TextLayoutOptions{Text: text, Atlas: atlas}
}

// A request to measure a text without rendering it.
type TextMeasureOptions struct {
	// The style.
	Style *osb.TextStyle
	// The text.
	Text string
}

// NewTextMeasureOptions creates TextMeasureOptions with its required fields populated.
func NewTextMeasureOptions(text string) TextMeasureOptions {
	return TextMeasureOptions{Text: text}
}

// A request to render a whole text into one image.
type TextRenderOptions struct {
	// The output image path (its extension selects the format).
	Output string
	// The style.
	Style *osb.TextStyle
	// The text.
	Text string
}

// NewTextRenderOptions creates TextRenderOptions with its required fields populated.
func NewTextRenderOptions(text string, output string) TextRenderOptions {
	return TextRenderOptions{Text: text, Output: output}
}

// A request carrying a block of text (an effect script, `.osu` or `.osb`).
type TextRequestOptions struct {
	// The text payload.
	Text string
}

// NewTextRequestOptions creates TextRequestOptions with its required fields populated.
func NewTextRequestOptions(text string) TextRequestOptions {
	return TextRequestOptions{Text: text}
}

// A request to create a text style with defaults filled in.
type TextStyleCreateOptions struct {
	// How lines align inside the block.
	Align *osb.TextAlign
	// Paragraph box height; glyphs outside are clipped when rendered.
	BoxHeight *float64
	// Paragraph box width used for wrapping and alignment.
	BoxWidth *float64
	// The fill color.
	Color *osb.Color4
	// The reading direction.
	Direction *osb.TextDirection
	// Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image.
	Effects *osb.ImageOptions
	// The font.
	Font *osb.TextFont
	// Paragraph justification; overrides `align` when set.
	Justify *osb.TextJustify
	// Per-character manual kerning runs.
	Kerning []osb.TextKernRun
	// Extra space between characters in pixels (tracking).
	LetterSpacing *float64
	// The line height as a multiple of the font's natural line height.
	LineHeight *float64
	// Wrap horizontal lines longer than this many pixels at word boundaries.
	MaxWidth *float64
	// Transparent pixels around each rendered image, leaving room for effects.
	Padding *int32
	// Per-character style runs.
	Runs []osb.TextStyleRun
	// The font size in pixels (the em height).
	Size *float64
	// Extra space added to whitespace characters in pixels.
	WordSpacing *float64
}

// A request to render each unit of a text into its own cached image.
type TextUnitsOptions struct {
	// Reuse an existing image with the same content hash instead of re-rendering it.
	Cache *bool
	// Delete images in `directory` with `prefix` that this text no longer uses.
	Cleanup *bool
	// The output folder for the unit images.
	Directory string
	// The file name prefix of the unit images.
	Prefix *string
	// The style.
	Style *osb.TextStyle
	// The text.
	Text string
	// How the text is split.
	Unit *osb.TextUnit
}

// NewTextUnitsOptions creates TextUnitsOptions with its required fields populated.
func NewTextUnitsOptions(text string, directory string) TextUnitsOptions {
	return TextUnitsOptions{Text: text, Directory: directory}
}

// A time query.
type TimeOptions struct {
	// The time in milliseconds.
	Time float64
}

// NewTimeOptions creates TimeOptions with its required fields populated.
func NewTimeOptions(time float64) TimeOptions {
	return TimeOptions{Time: time}
}

// Add a keyframe channel clip to a timeline at a start time.
type TimelineAddOptions struct {
	// The channel to add as a clip.
	Channel osb.Channel2d
	// The clip start time.
	Start *float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineAddOptions creates TimelineAddOptions with its required fields populated.
func NewTimelineAddOptions(timeline osb.TimelineTree, channel osb.Channel2d) TimelineAddOptions {
	return TimelineAddOptions{Timeline: timeline, Channel: channel}
}

// Return every clip in a timeline tree in shared time coordinates.
type TimelineAllClipsOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineAllClipsOptions creates TimelineAllClipsOptions with its required fields populated.
func NewTimelineAllClipsOptions(timeline osb.TimelineTree) TimelineAllClipsOptions {
	return TimelineAllClipsOptions{Timeline: timeline}
}

// Return the number of direct child timelines.
type TimelineChildCountOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineChildCountOptions creates TimelineChildCountOptions with its required fields populated.
func NewTimelineChildCountOptions(timeline osb.TimelineTree) TimelineChildCountOptions {
	return TimelineChildCountOptions{Timeline: timeline}
}

// Return the total number of clips across a timeline tree.
type TimelineClipCountOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineClipCountOptions creates TimelineClipCountOptions with its required fields populated.
func NewTimelineClipCountOptions(timeline osb.TimelineTree) TimelineClipCountOptions {
	return TimelineClipCountOptions{Timeline: timeline}
}

// Wire request for `TimelineContext.addScene` with its payload fields.
type TimelineContextAddSceneOptions struct {
	// The scene to add.
	Scene osb.Scene
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAddSceneOptions creates TimelineContextAddSceneOptions with its required fields populated.
func NewTimelineContextAddSceneOptions(timeline osb.TimelineContext, scene osb.Scene) TimelineContextAddSceneOptions {
	return TimelineContextAddSceneOptions{Timeline: timeline, Scene: scene}
}

// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
type TimelineContextAssignDifficultyOptions struct {
	// The `.osu` beatmap to assign as a difficulty.
	Beatmap osb.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to select the newly assigned difficulty (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAssignDifficultyOptions creates TimelineContextAssignDifficultyOptions with its required fields populated.
func NewTimelineContextAssignDifficultyOptions(timeline osb.TimelineContext, beatmap osb.Beatmap) TimelineContextAssignDifficultyOptions {
	return TimelineContextAssignDifficultyOptions{Timeline: timeline, Beatmap: beatmap}
}

// Wire request for `TimelineContext.assignMapset` with its payload fields.
type TimelineContextAssignMapsetOptions struct {
	// The mapset to assign (replaces a same-named mapset).
	Mapset osb.Mapset
	// Whether to select the newly assigned mapset (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAssignMapsetOptions creates TimelineContextAssignMapsetOptions with its required fields populated.
func NewTimelineContextAssignMapsetOptions(timeline osb.TimelineContext, mapset osb.Mapset) TimelineContextAssignMapsetOptions {
	return TimelineContextAssignMapsetOptions{Timeline: timeline, Mapset: mapset}
}

// Wire request for `TimelineContext.create` with its payload fields.
type TimelineContextCreateOptions struct {
	// The timeline's end time in milliseconds.
	EndTime *float64
	// The timeline's selection index.
	Index *int64
	// An optional label for the timeline.
	Name *string
	// The timeline's start time in milliseconds.
	StartTime *float64
}

// A timeline inspection request.
type TimelineContextOptions struct {
	// The timeline to inspect.
	Timeline osb.TimelineContext
}

// NewTimelineContextOptions creates TimelineContextOptions with its required fields populated.
func NewTimelineContextOptions(timeline osb.TimelineContext) TimelineContextOptions {
	return TimelineContextOptions{Timeline: timeline}
}

// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
type TimelineContextSelectDifficultyOptions struct {
	// The difficulty name (`.osu` `version`) to activate.
	Difficulty string
	// The mapset name (defaults to the active mapset).
	Mapset *string
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextSelectDifficultyOptions creates TimelineContextSelectDifficultyOptions with its required fields populated.
func NewTimelineContextSelectDifficultyOptions(timeline osb.TimelineContext, difficulty string) TimelineContextSelectDifficultyOptions {
	return TimelineContextSelectDifficultyOptions{Timeline: timeline, Difficulty: difficulty}
}

// Wire request for `TimelineContext.selectMapset` with its payload fields.
type TimelineContextSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextSelectMapsetOptions creates TimelineContextSelectMapsetOptions with its required fields populated.
func NewTimelineContextSelectMapsetOptions(timeline osb.TimelineContext, name string) TimelineContextSelectMapsetOptions {
	return TimelineContextSelectMapsetOptions{Timeline: timeline, Name: name}
}

// A timeline context info query at a time.
type TimelineContextTimeOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The timeline to inspect.
	Timeline osb.TimelineContext
}

// NewTimelineContextTimeOptions creates TimelineContextTimeOptions with its required fields populated.
func NewTimelineContextTimeOptions(timeline osb.TimelineContext) TimelineContextTimeOptions {
	return TimelineContextTimeOptions{Timeline: timeline}
}

// Return a timeline tree's latest clip end time.
type TimelineDurationOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineDurationOptions creates TimelineDurationOptions with its required fields populated.
func NewTimelineDurationOptions(timeline osb.TimelineTree) TimelineDurationOptions {
	return TimelineDurationOptions{Timeline: timeline}
}

// Flatten a timeline tree and resolve every clip to absolute time.
type TimelineFlushOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineFlushOptions creates TimelineFlushOptions with its required fields populated.
func NewTimelineFlushOptions(timeline osb.TimelineTree) TimelineFlushOptions {
	return TimelineFlushOptions{Timeline: timeline}
}

// Add a child timeline group and return the updated timeline.
type TimelineGroupOptions struct {
	// The child timeline to group.
	Child *osb.TimelineTree
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineGroupOptions creates TimelineGroupOptions with its required fields populated.
func NewTimelineGroupOptions(timeline osb.TimelineTree) TimelineGroupOptions {
	return TimelineGroupOptions{Timeline: timeline}
}

// Overlay another timeline's clips and children onto a timeline.
type TimelineMergeOptions struct {
	// The other timeline.
	Other osb.TimelineTree
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineMergeOptions creates TimelineMergeOptions with its required fields populated.
func NewTimelineMergeOptions(timeline osb.TimelineTree, other osb.TimelineTree) TimelineMergeOptions {
	return TimelineMergeOptions{Timeline: timeline, Other: other}
}

// Tile a timeline several times, optionally ping-ponging alternate copies.
type TimelineRepeatOptions struct {
	// The repeat count.
	Count *int32
	// Whether alternating copies ping-pong.
	PingPong *bool
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineRepeatOptions creates TimelineRepeatOptions with its required fields populated.
func NewTimelineRepeatOptions(timeline osb.TimelineTree) TimelineRepeatOptions {
	return TimelineRepeatOptions{Timeline: timeline}
}

// Reverse a timeline in time about a start and end time.
type TimelineReverseOptions struct {
	// The range end.
	End *float64
	// The range start.
	Start *float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineReverseOptions creates TimelineReverseOptions with its required fields populated.
func NewTimelineReverseOptions(timeline osb.TimelineTree) TimelineReverseOptions {
	return TimelineReverseOptions{Timeline: timeline}
}

// Scale a timeline in time about an anchor by a factor.
type TimelineScaleOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The scaling factor.
	Factor float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineScaleOptions creates TimelineScaleOptions with its required fields populated.
func NewTimelineScaleOptions(timeline osb.TimelineTree, factor float64) TimelineScaleOptions {
	return TimelineScaleOptions{Timeline: timeline, Factor: factor}
}

// Shift a timeline and its children by a delta in milliseconds.
type TimelineShiftOptions struct {
	// The shift delta.
	Delta float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineShiftOptions creates TimelineShiftOptions with its required fields populated.
func NewTimelineShiftOptions(timeline osb.TimelineTree, delta float64) TimelineShiftOptions {
	return TimelineShiftOptions{Timeline: timeline, Delta: delta}
}

// Extract a sub-timeline over a time range and rebase it to zero.
type TimelineSliceOptions struct {
	// The slice end.
	End *float64
	// The slice start.
	Start float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineSliceOptions creates TimelineSliceOptions with its required fields populated.
func NewTimelineSliceOptions(timeline osb.TimelineTree, start float64) TimelineSliceOptions {
	return TimelineSliceOptions{Timeline: timeline, Start: start}
}

// Offset each clip in a timeline by an index times a step.
type TimelineStaggerOptions struct {
	// The stagger step.
	Step float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineStaggerOptions creates TimelineStaggerOptions with its required fields populated.
func NewTimelineStaggerOptions(timeline osb.TimelineTree, step float64) TimelineStaggerOptions {
	return TimelineStaggerOptions{Timeline: timeline, Step: step}
}

// Return a timeline's occupied start and end time, or null when empty.
type TimelineTimeRangeOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineTimeRangeOptions creates TimelineTimeRangeOptions with its required fields populated.
func NewTimelineTimeRangeOptions(timeline osb.TimelineTree) TimelineTimeRangeOptions {
	return TimelineTimeRangeOptions{Timeline: timeline}
}

// A stateless `Beatmap.timingTicks` request.
type TimingTickOptions struct {
	// The range end time in milliseconds.
	EndTime float64
	// The subdivision count per beat (for example `4` for quarter beats).
	SnapDivisor int32
	// The range start time in milliseconds.
	StartTime float64
}

// NewTimingTickOptions creates TimingTickOptions with its required fields populated.
func NewTimingTickOptions(startTime float64, endTime float64, snapDivisor int32) TimingTickOptions {
	return TimingTickOptions{StartTime: startTime, EndTime: endTime, SnapDivisor: snapDivisor}
}

// A runtime `Generator.timingTicks` request against the active beatmap.
type TimingTickSpanOptions struct {
	// The range end time in milliseconds.
	EndTime float64
	// The subdivision count per beat (for example `4` for quarter beats).
	SnapDivisor int32
	// The range start time in milliseconds.
	StartTime float64
}

// NewTimingTickSpanOptions creates TimingTickSpanOptions with its required fields populated.
func NewTimingTickSpanOptions(startTime float64, endTime float64, snapDivisor int32) TimingTickSpanOptions {
	return TimingTickSpanOptions{StartTime: startTime, EndTime: endTime, SnapDivisor: snapDivisor}
}

// Set a 2D triangle's static configuration and geometry.
type Triangle2dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The triangle point channels.
	Points []osb.Channel2d
	// The sprite texture path.
	TexturePath *string
}

// Create a 2D triangle node with optional texture, origin and bitmap size.
type Triangle2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin.
	Origin *osb.OsbOrigin
	// The triangle texture path.
	TexturePath string
}

// NewTriangle2dCreateOptions creates Triangle2dCreateOptions with its required fields populated.
func NewTriangle2dCreateOptions(texturePath string) Triangle2dCreateOptions {
	return Triangle2dCreateOptions{TexturePath: texturePath}
}

// Set a 3D triangle's static configuration and geometry.
type Triangle3dConfigureOptions struct {
	// The in/out point pairs the object is active in, replacing the current
	// ones (an empty list clears them): its sprites start and end exactly at
	// each resolved span, one sprite per span, like an After Effects layer.
	// Children inherit them.
	ActiveSpans []osb.ActiveSpan
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Depth-of-field fallback textures.
	DofSprites []osb.DOFSpriteInfo
	// The effects applied to this object and its descendants.
	Effects []osb.Effect
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Level-of-detail fallback textures.
	LodSprites []osb.LODSpriteInfo
	// A label for debugging.
	Name *string
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The triangle point channels.
	Points [][]osb.Keyframe3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D triangle node with optional texture, origin and bitmap size.
type Triangle3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin id (`0..8`).
	Origin *int32
	// The triangle texture path.
	TexturePath string
}

// NewTriangle3dCreateOptions creates Triangle3dCreateOptions with its required fields populated.
func NewTriangle3dCreateOptions(texturePath string) Triangle3dCreateOptions {
	return Triangle3dCreateOptions{TexturePath: texturePath}
}

// Add two 2D vectors.
type Vector2AddOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2AddOptions creates Vector2AddOptions with its required fields populated.
func NewVector2AddOptions(a osb.Vector2, b osb.Vector2) Vector2AddOptions {
	return Vector2AddOptions{A: a, B: b}
}

// Return the distance between two 2D vectors.
type Vector2DistanceOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2DistanceOptions creates Vector2DistanceOptions with its required fields populated.
func NewVector2DistanceOptions(a osb.Vector2, b osb.Vector2) Vector2DistanceOptions {
	return Vector2DistanceOptions{A: a, B: b}
}

// Compute the dot product of two 2D vectors.
type Vector2DotOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2DotOptions creates Vector2DotOptions with its required fields populated.
func NewVector2DotOptions(a osb.Vector2, b osb.Vector2) Vector2DotOptions {
	return Vector2DotOptions{A: a, B: b}
}

// Return the length of a 2D vector.
type Vector2LengthOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewVector2LengthOptions creates Vector2LengthOptions with its required fields populated.
func NewVector2LengthOptions(value osb.Vector2) Vector2LengthOptions {
	return Vector2LengthOptions{Value: value}
}

// Return the squared length of a 2D vector.
type Vector2LengthSquaredOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewVector2LengthSquaredOptions creates Vector2LengthSquaredOptions with its required fields populated.
func NewVector2LengthSquaredOptions(value osb.Vector2) Vector2LengthSquaredOptions {
	return Vector2LengthSquaredOptions{Value: value}
}

// Linearly interpolate between two 2D vectors.
type Vector2LerpOptions struct {
	// The vector at `t = 0`.
	A osb.Vector2
	// The vector at `t = 1`.
	B osb.Vector2
	// The interpolation factor.
	T float64
}

// NewVector2LerpOptions creates Vector2LerpOptions with its required fields populated.
func NewVector2LerpOptions(a osb.Vector2, b osb.Vector2, t float64) Vector2LerpOptions {
	return Vector2LerpOptions{A: a, B: b, T: t}
}

// Return the component-wise maximum of two 2D vectors.
type Vector2MaxOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2MaxOptions creates Vector2MaxOptions with its required fields populated.
func NewVector2MaxOptions(a osb.Vector2, b osb.Vector2) Vector2MaxOptions {
	return Vector2MaxOptions{A: a, B: b}
}

// Return the component-wise minimum of two 2D vectors.
type Vector2MinOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2MinOptions creates Vector2MinOptions with its required fields populated.
func NewVector2MinOptions(a osb.Vector2, b osb.Vector2) Vector2MinOptions {
	return Vector2MinOptions{A: a, B: b}
}

// Multiply two 2D vectors component-wise.
type Vector2MultiplyOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2MultiplyOptions creates Vector2MultiplyOptions with its required fields populated.
func NewVector2MultiplyOptions(a osb.Vector2, b osb.Vector2) Vector2MultiplyOptions {
	return Vector2MultiplyOptions{A: a, B: b}
}

// Negate a 2D vector.
type Vector2NegateOptions struct {
	// The vector to negate.
	Value osb.Vector2
}

// NewVector2NegateOptions creates Vector2NegateOptions with its required fields populated.
func NewVector2NegateOptions(value osb.Vector2) Vector2NegateOptions {
	return Vector2NegateOptions{Value: value}
}

// Normalize a 2D vector to unit length.
type Vector2NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector2
}

// NewVector2NormalizeOptions creates Vector2NormalizeOptions with its required fields populated.
func NewVector2NormalizeOptions(value osb.Vector2) Vector2NormalizeOptions {
	return Vector2NormalizeOptions{Value: value}
}

// Return a 2D vector rotated 90 degrees counter-clockwise.
type Vector2PerpendicularOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewVector2PerpendicularOptions creates Vector2PerpendicularOptions with its required fields populated.
func NewVector2PerpendicularOptions(value osb.Vector2) Vector2PerpendicularOptions {
	return Vector2PerpendicularOptions{Value: value}
}

// Reflect a 2D vector about a normal.
type Vector2ReflectOptions struct {
	// The reflection normal.
	Normal osb.Vector2
	// The vector to reflect.
	Vector osb.Vector2
}

// NewVector2ReflectOptions creates Vector2ReflectOptions with its required fields populated.
func NewVector2ReflectOptions(vector osb.Vector2, normal osb.Vector2) Vector2ReflectOptions {
	return Vector2ReflectOptions{Vector: vector, Normal: normal}
}

// Scale a 2D vector by a scalar.
type Vector2ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector2
}

// NewVector2ScaleOptions creates Vector2ScaleOptions with its required fields populated.
func NewVector2ScaleOptions(value osb.Vector2, factor float64) Vector2ScaleOptions {
	return Vector2ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 2D vectors.
type Vector2SubtractOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewVector2SubtractOptions creates Vector2SubtractOptions with its required fields populated.
func NewVector2SubtractOptions(a osb.Vector2, b osb.Vector2) Vector2SubtractOptions {
	return Vector2SubtractOptions{A: a, B: b}
}

// Add two 3D vectors.
type Vector3AddOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewVector3AddOptions creates Vector3AddOptions with its required fields populated.
func NewVector3AddOptions(a osb.Vector3, b osb.Vector3) Vector3AddOptions {
	return Vector3AddOptions{A: a, B: b}
}

// Compute the cross product of two 3D vectors.
type Vector3CrossOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewVector3CrossOptions creates Vector3CrossOptions with its required fields populated.
func NewVector3CrossOptions(a osb.Vector3, b osb.Vector3) Vector3CrossOptions {
	return Vector3CrossOptions{A: a, B: b}
}

// Compute the dot product of two 3D vectors.
type Vector3DotOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewVector3DotOptions creates Vector3DotOptions with its required fields populated.
func NewVector3DotOptions(a osb.Vector3, b osb.Vector3) Vector3DotOptions {
	return Vector3DotOptions{A: a, B: b}
}

// Return the length of a 3D vector.
type Vector3LengthOptions struct {
	// The input vector.
	Value osb.Vector3
}

// NewVector3LengthOptions creates Vector3LengthOptions with its required fields populated.
func NewVector3LengthOptions(value osb.Vector3) Vector3LengthOptions {
	return Vector3LengthOptions{Value: value}
}

// Linearly interpolate between two 3D vectors.
type Vector3LerpOptions struct {
	// The vector at `t = 0`.
	A osb.Vector3
	// The vector at `t = 1`.
	B osb.Vector3
	// The interpolation factor.
	T float64
}

// NewVector3LerpOptions creates Vector3LerpOptions with its required fields populated.
func NewVector3LerpOptions(a osb.Vector3, b osb.Vector3, t float64) Vector3LerpOptions {
	return Vector3LerpOptions{A: a, B: b, T: t}
}

// Multiply two 3D vectors component-wise.
type Vector3MultiplyOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewVector3MultiplyOptions creates Vector3MultiplyOptions with its required fields populated.
func NewVector3MultiplyOptions(a osb.Vector3, b osb.Vector3) Vector3MultiplyOptions {
	return Vector3MultiplyOptions{A: a, B: b}
}

// Negate a 3D vector.
type Vector3NegateOptions struct {
	// The vector to negate.
	Value osb.Vector3
}

// NewVector3NegateOptions creates Vector3NegateOptions with its required fields populated.
func NewVector3NegateOptions(value osb.Vector3) Vector3NegateOptions {
	return Vector3NegateOptions{Value: value}
}

// Normalize a 3D vector to unit length.
type Vector3NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector3
}

// NewVector3NormalizeOptions creates Vector3NormalizeOptions with its required fields populated.
func NewVector3NormalizeOptions(value osb.Vector3) Vector3NormalizeOptions {
	return Vector3NormalizeOptions{Value: value}
}

// Scale a 3D vector by a scalar.
type Vector3ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector3
}

// NewVector3ScaleOptions creates Vector3ScaleOptions with its required fields populated.
func NewVector3ScaleOptions(value osb.Vector3, factor float64) Vector3ScaleOptions {
	return Vector3ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 3D vectors.
type Vector3SubtractOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewVector3SubtractOptions creates Vector3SubtractOptions with its required fields populated.
func NewVector3SubtractOptions(a osb.Vector3, b osb.Vector3) Vector3SubtractOptions {
	return Vector3SubtractOptions{A: a, B: b}
}

// Return the XY components of a 3D vector.
type Vector3XyOptions struct {
	// The input vector.
	Value osb.Vector3
}

// NewVector3XyOptions creates Vector3XyOptions with its required fields populated.
func NewVector3XyOptions(value osb.Vector3) Vector3XyOptions {
	return Vector3XyOptions{Value: value}
}

// Add two 4D vectors.
type Vector4AddOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewVector4AddOptions creates Vector4AddOptions with its required fields populated.
func NewVector4AddOptions(a osb.Vector4, b osb.Vector4) Vector4AddOptions {
	return Vector4AddOptions{A: a, B: b}
}

// Compute the dot product of two 4D vectors.
type Vector4DotOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewVector4DotOptions creates Vector4DotOptions with its required fields populated.
func NewVector4DotOptions(a osb.Vector4, b osb.Vector4) Vector4DotOptions {
	return Vector4DotOptions{A: a, B: b}
}

// Return the length of a 4D vector.
type Vector4LengthOptions struct {
	// The input vector.
	Value osb.Vector4
}

// NewVector4LengthOptions creates Vector4LengthOptions with its required fields populated.
func NewVector4LengthOptions(value osb.Vector4) Vector4LengthOptions {
	return Vector4LengthOptions{Value: value}
}

// Normalize a 4D vector to unit length.
type Vector4NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector4
}

// NewVector4NormalizeOptions creates Vector4NormalizeOptions with its required fields populated.
func NewVector4NormalizeOptions(value osb.Vector4) Vector4NormalizeOptions {
	return Vector4NormalizeOptions{Value: value}
}

// Scale a 4D vector by a scalar.
type Vector4ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector4
}

// NewVector4ScaleOptions creates Vector4ScaleOptions with its required fields populated.
func NewVector4ScaleOptions(value osb.Vector4, factor float64) Vector4ScaleOptions {
	return Vector4ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 4D vectors.
type Vector4SubtractOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewVector4SubtractOptions creates Vector4SubtractOptions with its required fields populated.
func NewVector4SubtractOptions(a osb.Vector4, b osb.Vector4) Vector4SubtractOptions {
	return Vector4SubtractOptions{A: a, B: b}
}

// Wire request for `World.addCamera` with its payload fields.
type WorldAddCameraOptions struct {
	// The camera to add.
	Camera osb.SceneCameraValue
}

// NewWorldAddCameraOptions creates WorldAddCameraOptions with its required fields populated.
func NewWorldAddCameraOptions(camera osb.SceneCameraValue) WorldAddCameraOptions {
	return WorldAddCameraOptions{Camera: camera}
}

// Wire request for `World.addScene` with its payload fields.
type WorldAddSceneOptions struct {
	// The scene to add.
	Scene osb.Scene
}

// NewWorldAddSceneOptions creates WorldAddSceneOptions with its required fields populated.
func NewWorldAddSceneOptions(scene osb.Scene) WorldAddSceneOptions {
	return WorldAddSceneOptions{Scene: scene}
}

// Wire request for `World.addTimeline` with its payload fields.
type WorldAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewWorldAddTimelineOptions creates WorldAddTimelineOptions with its required fields populated.
func NewWorldAddTimelineOptions(timeline osb.TimelineContext) WorldAddTimelineOptions {
	return WorldAddTimelineOptions{Timeline: timeline}
}

// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
type WorldCreateOptions struct {
	// Top-level nodes hosted by the world; they inherit the world node transform.
	Children []osb.Node3d
	// World-root tint keyframes applied to elements in the world.
	Color []osb.Keyframe4
	// An optional label for the world.
	Name *string
	// World-root opacity keyframes applied to elements in the world.
	Opacity []osb.Keyframe1
	// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
	Orientation []osb.Keyframe4
	// World-root pivot keyframes applied to elements in the world.
	Pivot []osb.Keyframe3
	// World-root position keyframes applied to elements in the world.
	Position []osb.Keyframe3
	// World-root Euler rotation keyframes in radians applied to elements in the world.
	Rotation []osb.Keyframe3
	// World-root X-axis rotation keyframes applied to elements in the world.
	RotationX []osb.Keyframe1
	// World-root Y-axis rotation keyframes applied to elements in the world.
	RotationY []osb.Keyframe1
	// World-root Z-axis rotation keyframes applied to elements in the world.
	RotationZ []osb.Keyframe1
	// World-root scale keyframes applied to elements in the world.
	Scale []osb.Keyframe3
	// The world space configuration.
	Space *osb.WorldSpace
	// The world node's per-field transform timeline applied to elements in the world.
	Timeline *osb.TransformTimeline3d
	// World-root depth-offset keyframes applied to elements in the world.
	ZDepth []osb.Keyframe1
}

// Wire request for `World.generate` with its payload fields.
type WorldGenerateOptions struct {
	// The bake options.
	Options *osb.BakeOptions
}

// A world active-selection query at a time.
type WorldTimeOptions struct {
	// The query time in milliseconds (any time when omitted).
	Time *float64
}

// Global options for a Generator runtime.
type GeneratorOptions struct {
	GeneratorContextOptions
	// The client configuration used to execute generated API requests.
	Configuration *osb.Configuration
}

// NewGeneratorOptions returns generator options with the given storyboard resolution.
func NewGeneratorOptions(width, height float64) GeneratorOptions {
	return GeneratorOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// Global options for a scoped storyboard runtime.
type StoryboardOptions struct {
	GeneratorContextOptions
	// Whether to close the runtime after the callback completes (default true).
	Dispose *bool
}

// NewStoryboardOptions returns storyboard options with the given storyboard resolution.
func NewStoryboardOptions(width, height float64) StoryboardOptions {
	return StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// DefaultStoryboardOptions returns storyboard options with the default 640x480 resolution.
func DefaultStoryboardOptions() StoryboardOptions {
	width, height := 640.0, 480.0
	return StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}
