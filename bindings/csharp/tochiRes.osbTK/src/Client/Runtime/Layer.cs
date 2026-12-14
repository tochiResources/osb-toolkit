#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Layer` client.
/// </summary>
public sealed class Layer
{
    private readonly LayerAPI api;
    private readonly SpriteAPI sprites;
    private readonly AnimationAPI animations;
    private readonly SampleAPI samples;
    private readonly int handle;

    public Layer(LayerAPI api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle)
    {
        this.api = api;
        this.sprites = sprites;
        this.animations = animations;
        this.samples = samples;
        this.handle = handle;
    }

    public static bool InstanceOf(object value) => value is Layer;

    /// <summary>
    /// Record a depth index on a segment.
    /// </summary>
    /// <param name="Index">The index to record.</param>
    public Layer AddIndex(double Index) =>
        this.AddIndex(new SegmentAddIndexOptions { Index = Index });

    /// <summary>
    /// Record a depth index on a segment.
    /// </summary>
    /// <param name="options">Record a depth index on a segment.</param>
    public Layer AddIndex(SegmentAddIndexOptions options)
    {
        api.AddIndex(new Model.SegmentAddIndexRequest(options.Index, this.handle));
        return this;
    }

    /// <summary>
    /// Move a segment to another osu! layer (`ChangePosition`).
    /// </summary>
    /// <param name="OsbLayer">The destination osu! layer.</param>
    public Layer ChangePosition(Model.OsbLayer OsbLayer) =>
        this.ChangePosition(new SegmentChangePositionOptions { OsbLayer = OsbLayer });

    /// <summary>
    /// Move a segment to another osu! layer (`ChangePosition`).
    /// </summary>
    /// <param name="options">Move a segment to another osu! layer (`ChangePosition`).</param>
    public Layer ChangePosition(SegmentChangePositionOptions options)
    {
        api.ChangePosition(new Model.SegmentChangePositionRequest(this.handle, options.OsbLayer));
        return this;
    }

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The number of sprites removed</returns>
    public int Clean() => api.Clean(new Model.SegmentRequest(this.handle)).Removed;

    /// <summary>
    /// Create an animation sprite.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>The new animation handle</returns>
    public Animation CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position });

    /// <summary>
    /// Create an animation sprite.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new animation handle</returns>
    public Animation CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create an animation sprite.
    /// </summary>
    /// <param name="options">Create an animation sprite.</param>
    /// <returns>The new animation handle</returns>
    public Animation CreateAnimation(CreateAnimationOptions options)
    {
        var handle = api.CreateAnimation(new Model.CreateAnimationRequest(options.FrameDelay, options.Frames, options.Layer, this.handle, options.LoopType, options.Origin, options.Path, options.Position));
        return new Animation(this.animations, this.sprites, handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle</returns>
    public Sample CreateSample(string Path, double Time) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle</returns>
    public Sample CreateSample(string Path, double Time, double? Volume) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new sample handle</returns>
    public Sample CreateSample(string Path, double Time, double? Volume, string Layer) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume, Layer = Layer });

    /// <summary>
    /// Create a sound sample on a layer.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle</returns>
    public Sample CreateSample(CreateSampleOptions options)
    {
        var handle = api.CreateSample(new Model.CreateSampleRequest(options.Layer, this.handle, options.Path, options.Time, options.Volume));
        return new Sample(this.samples, handle.Layer, handle.Sample);
    }

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The new segment handle</returns>
    public Layer CreateSegment()
    {
        var handle = api.CreateSegment(new Model.SegmentRequest(this.handle));
        return new Layer(this.api, this.sprites, this.animations, this.samples, handle.Layer);
    }

    /// <summary>
    /// Create a sprite.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>The new sprite handle</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin });

    /// <summary>
    /// Create a sprite.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <returns>The new sprite handle</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position });

    /// <summary>
    /// Create a sprite.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new sprite handle</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create a sprite.
    /// </summary>
    /// <param name="options">Create a sprite.</param>
    /// <returns>The new sprite handle</returns>
    public Sprite CreateSprite(CreateSpriteOptions options)
    {
        var handle = api.CreateSprite(new Model.CreateSpriteRequest(options.Layer, this.handle, options.Origin, options.Path, options.Position));
        return new Sprite(this.sprites, handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The remaining top-level layer count</returns>
    public int Discard() => api.Discard(new Model.SegmentRequest(this.handle)).LayerCount;

    /// <summary>
    /// A sprite handle pair.
    /// </summary>
    /// <param name="sprite">The sprite handle.</param>
    /// <returns>Whether the sprite was discarded</returns>
    public bool DiscardSprite(int sprite) => api.DiscardSprite(new Model.HandleRequest(this.handle, sprite)).Value;

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The segment's indexes and bounds</returns>
    public Model.SegmentIndexesResult Indexes() => api.Indexes(new Model.SegmentRequest(this.handle));

    /// <summary>
    /// A segment handle request.
    /// </summary>
    public Layer MoveToBottom()
    {
        api.MoveToBottom(new Model.SegmentRequest(this.handle));
        return this;
    }

    /// <summary>
    /// A segment handle request.
    /// </summary>
    public Layer MoveToTop()
    {
        api.MoveToTop(new Model.SegmentRequest(this.handle));
        return this;
    }

    /// <summary>
    /// Set a segment's reverse-depth flag.
    /// </summary>
    /// <param name="Value">Whether children are emitted in reverse order.</param>
    public Layer ReverseDepth(bool Value) =>
        this.ReverseDepth(new SegmentReverseDepthOptions { Value = Value });

    /// <summary>
    /// Set a segment's reverse-depth flag.
    /// </summary>
    /// <param name="options">Set a segment's reverse-depth flag.</param>
    public Layer ReverseDepth(SegmentReverseDepthOptions options)
    {
        api.ReverseDepth(new Model.SegmentReverseDepthRequest(this.handle, options.Value));
        return this;
    }

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The layer's sound samples</returns>
    public Model.SamplesResult Samples() => api.Samples(new Model.SegmentRequest(this.handle));

    /// <summary>
    /// A segment handle request.
    /// </summary>
    /// <returns>The layer's sprites</returns>
    public Model.SpritesResult Sprites() => api.Sprites(new Model.SegmentRequest(this.handle));
}
