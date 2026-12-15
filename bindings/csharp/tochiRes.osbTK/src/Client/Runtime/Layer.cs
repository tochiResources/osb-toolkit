#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Layer` client.
/// </summary>
public sealed class Layer
{
    private readonly LayerAPI api;
    private readonly SpriteAPI sprites;
    private readonly AnimationAPI animations;
    private readonly SampleAPI samples;
    private readonly int handle;

    /// <summary>
    /// Creates a new `Layer` client.
    /// </summary>
    public Layer(LayerAPI api, SpriteAPI sprites, AnimationAPI animations, SampleAPI samples, int handle)
    {
        this.api = api;
        this.sprites = sprites;
        this.animations = animations;
        this.samples = samples;
        this.handle = handle;
    }

    /// <summary>
    /// Returns whether `value` is a `Layer` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Layer;

    /// <summary>
    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="Index">The index to record.</param>
    public Layer AddIndex(double Index) =>
        this.AddIndex(new GroupAddIndexOptions { Index = Index });

    /// <summary>
    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    /// </summary>
    /// <param name="options">Record a depth index on a group.</param>
    public Layer AddIndex(GroupAddIndexOptions options)
    {
        api.AddIndex(new Model.GroupAddIndexRequest(options.Index, this.handle));
        return this;
    }

    /// <summary>
    /// Move the layer or group to a different standard osu! layer.
    /// </summary>
    /// <param name="OsbLayer">The destination osu! layer.</param>
    public Layer ChangePosition(Model.OsbLayer OsbLayer) =>
        this.ChangePosition(new GroupChangePositionOptions { OsbLayer = OsbLayer });

    /// <summary>
    /// Move the layer or group to a different standard osu! layer.
    /// </summary>
    /// <param name="options">Move a group to another osu! layer (`ChangePosition`).</param>
    public Layer ChangePosition(GroupChangePositionOptions options)
    {
        api.ChangePosition(new Model.GroupChangePositionRequest(this.handle, options.OsbLayer));
        return this;
    }

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public Animation CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position });

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Frames">The number of frames.</param>
    /// <param name="FrameDelay">Delay between frames, in milliseconds.</param>
    /// <param name="LoopType">How the animation loops.</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position.</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public Animation CreateAnimation(string Path, int Frames, double FrameDelay, Model.OsbLoopType LoopType, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateAnimation(new CreateAnimationOptions { Path = Path, Frames = Frames, FrameDelay = FrameDelay, LoopType = LoopType, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create an animation sprite.</param>
    /// <returns>The new animation handle on the layer or group</returns>
    public Animation CreateAnimation(CreateAnimationOptions options)
    {
        var handle = api.CreateAnimation(new Model.CreateAnimationRequest(options.FrameDelay, options.Frames, options.Layer, this.handle, options.LoopType, options.Origin, options.Path, options.Position));
        return new Animation(this.animations, this.sprites, handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Create a nested child group under this layer or group and return its handle.
    /// </summary>
    /// <returns>The created group handle inside the parent group</returns>
    public Group CreateGroup()
    {
        var handle = api.CreateGroup(new Model.GroupRequest(this.handle));
        return new Group(new GroupAPI(this.api.Client, this.api.AsynchronousClient, this.api.Configuration), this.sprites, this.animations, this.samples, handle.Layer);
    }

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public Sample CreateSample(string Path, double Time) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public Sample CreateSample(string Path, double Time, double? Volume) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="Path">The sample path (relative to the mapset).</param>
    /// <param name="Time">The sample time in milliseconds.</param>
    /// <param name="Volume">The sample volume (`0..=100`).</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public Sample CreateSample(string Path, double Time, double? Volume, string Layer) =>
        this.CreateSample(new CreateSampleOptions { Path = Path, Time = Time, Volume = Volume, Layer = Layer });

    /// <summary>
    /// Create a sound sample on a layer or group and return its layer/sample handle.
    /// </summary>
    /// <param name="options">Create a sound sample on a layer.</param>
    /// <returns>The new sample handle on the layer or group</returns>
    public Sample CreateSample(CreateSampleOptions options)
    {
        var handle = api.CreateSample(new Model.CreateSampleRequest(options.Layer, this.handle, options.Path, options.Time, options.Volume));
        return new Sample(this.samples, handle.Layer, handle.Sample);
    }

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="Path">The texture path (relative to the mapset).</param>
    /// <param name="Origin">The sprite anchor origin.</param>
    /// <param name="Position">The initial position; omitted means the sprite's default.</param>
    /// <param name="Layer">The target layer name (omitted when `layerHandle` is set).</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public Sprite CreateSprite(string Path, Model.OsbOrigin Origin, Model.Vector2 Position, string Layer) =>
        this.CreateSprite(new CreateSpriteOptions { Path = Path, Origin = Origin, Position = Position, Layer = Layer });

    /// <summary>
    /// Create a sprite on a layer or group and return its layer/sprite handle.
    /// </summary>
    /// <param name="options">Create a sprite.</param>
    /// <returns>The new sprite handle on the layer or group</returns>
    public Sprite CreateSprite(CreateSpriteOptions options)
    {
        var handle = api.CreateSprite(new Model.CreateSpriteRequest(options.Layer, this.handle, options.Origin, options.Path, options.Position));
        return new Sprite(this.sprites, handle.Layer, handle.Sprite);
    }

    /// <summary>
    /// Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
    /// </summary>
    /// <returns>The remaining top-level layer count</returns>
    public int Discard() => api.Discard(new Model.GroupRequest(this.handle)).LayerCount;

    /// <summary>
    /// Exclude a sprite from storyboard output and report whether it existed.
    /// </summary>
    /// <param name="sprite">The sprite handle.</param>
    /// <returns>Whether the sprite was discarded</returns>
    public bool DiscardSprite(int sprite) => api.DiscardSprite(new Model.HandleRequest(this.handle, sprite)).Value;

    /// <summary>
    /// Flush zero-duration sprites from the layer or group and return the removed count.
    /// </summary>
    /// <returns>The number of sprites removed</returns>
    public int Flush() => api.Flush(new Model.GroupRequest(this.handle)).Removed;

    /// <summary>
    /// Return the layer or group's recorded depth indexes with their lowest and highest bounds.
    /// </summary>
    /// <returns>The layer or group's indexes and bounds</returns>
    public Model.GroupIndexesResult Indexes() => api.Indexes(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Move the layer or group first among its siblings so it draws below them.
    /// </summary>
    public Layer MoveToBottom()
    {
        api.MoveToBottom(new Model.GroupRequest(this.handle));
        return this;
    }

    /// <summary>
    /// Move the layer or group last among its siblings so it draws above them.
    /// </summary>
    public Layer MoveToTop()
    {
        api.MoveToTop(new Model.GroupRequest(this.handle));
        return this;
    }

    /// <summary>
    /// Set whether the layer or group emits its children in reverse depth order.
    /// </summary>
    /// <param name="Value">Whether children are emitted in reverse order.</param>
    public Layer ReverseDepth(bool Value) =>
        this.ReverseDepth(new GroupReverseDepthOptions { Value = Value });

    /// <summary>
    /// Set whether the layer or group emits its children in reverse depth order.
    /// </summary>
    /// <param name="options">Set a group's reverse-depth flag.</param>
    public Layer ReverseDepth(GroupReverseDepthOptions options)
    {
        api.ReverseDepth(new Model.GroupReverseDepthRequest(this.handle, options.Value));
        return this;
    }

    /// <summary>
    /// Return the sound samples attached to the layer or group.
    /// </summary>
    /// <returns>The layer or group's sound samples</returns>
    public Model.SamplesResult Samples() => api.Samples(new Model.GroupRequest(this.handle));

    /// <summary>
    /// Return the sprites attached to the layer or group.
    /// </summary>
    /// <returns>The layer or group's sprites</returns>
    public Model.SpritesResult Sprites() => api.Sprites(new Model.GroupRequest(this.handle));
}
