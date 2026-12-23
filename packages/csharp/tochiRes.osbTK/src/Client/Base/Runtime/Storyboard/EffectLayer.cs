#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;
using AnimationRuntime = global::tochiRes.osbTK.Client.Runtime.Animation;
using EffectLayerRuntime = global::tochiRes.osbTK.Client.Runtime.EffectLayer;
using GroupRuntime = global::tochiRes.osbTK.Client.Runtime.Group;
using SampleRuntime = global::tochiRes.osbTK.Client.Runtime.Sample;
using SpriteRuntime = global::tochiRes.osbTK.Client.Runtime.Sprite;

namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `EffectLayer` base client.
/// </summary>
public abstract class EffectLayer : IDisposable
{
    private readonly EffectLayerAPI api;
    private readonly int handle;

    /// <summary>
    /// Creates a new abstract `EffectLayer` base client.
    /// </summary>
    protected EffectLayer(Configuration configuration, EffectLayerAPI api, int handle)
    {
        ClientConfiguration = configuration;
        this.api = api;
        this.handle = handle;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public virtual void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }
    /// <summary>
    /// The layer handle.
    /// </summary>
    public int Handle => handle;

    /// <summary>Creates the public sprite client for a layer/sprite handle pair.</summary>
    protected abstract SpriteRuntime CreateSpriteClient(int layer, int sprite);

    /// <summary>Creates the public animation client for a layer/sprite handle pair.</summary>
    protected abstract AnimationRuntime CreateAnimationClient(int layer, int sprite);

    /// <summary>Creates the public sample client for a layer/sample handle pair.</summary>
    protected abstract SampleRuntime CreateSampleClient(int layer, int sample);

    /// <summary>Creates the public group client for a child group handle.</summary>
    protected abstract GroupRuntime CreateGroupClient(int handle);

    /// <summary>
    /// Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <returns>Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.</returns>
    public Model.Effect AddEffect(Model.Effect effect) =>
        this.AddEffect(new EffectLayerAddOptions { Effect = effect });

    /// <summary>
    /// Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.</returns>
    public Model.Effect AddEffect(Model.Effect effect, EffectLayerAddOptions options)
    {
        options.Effect = effect;
        return this.AddEffect(options);
    }

    /// <summary>
    /// Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.
    /// </summary>
    /// <param name="options">Add one effect to a layer handle (`EffectLayer.addEffect`).</param>
    /// <returns>Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.</returns>
    public Model.Effect AddEffect(EffectLayerAddOptions options) => api.AddEffect(new Model.EffectLayerAddRequest(effect: options.Effect, index: options.Index, layer: this.handle));

    /// <summary>
    /// Add several effects to an effect layer and return its effects.
    /// </summary>
    /// <param name="effects">The effects to add.</param>
    /// <returns>Add several effects to an effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(List<Model.Effect> effects) =>
        this.AddEffects(new EffectLayerAddEffectsOptions { Effects = effects });

    /// <summary>
    /// Add several effects to an effect layer and return its effects.
    /// </summary>
    /// <param name="options">Add several effects to a layer handle (`EffectLayer.addEffects`).</param>
    /// <returns>Add several effects to an effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(EffectLayerAddEffectsOptions options) => api.AddEffects(new Model.EffectLayerAddEffectsRequest(effects: options.Effects, layer: this.handle));

    /// <summary>
    /// Look up one effect on an effect layer by index.
    /// </summary>
    /// <param name="index">The effect index to look up.</param>
    /// <returns>Look up one effect on an effect layer by index.</returns>
    public Model.Effect GetEffect(int index) =>
        this.GetEffect(new EffectLayerGetOptions { Index = index });

    /// <summary>
    /// Look up one effect on an effect layer by index.
    /// </summary>
    /// <param name="options">Look up one effect on a layer handle (`EffectLayer.getEffect`).</param>
    /// <returns>Look up one effect on an effect layer by index.</returns>
    public Model.Effect GetEffect(EffectLayerGetOptions options) => api.GetEffect(new Model.EffectLayerGetRequest(index: options.Index, layer: this.handle));

    /// <summary>
    /// Read the effects attached to an effect layer.
    /// </summary>
    /// <returns>Read the effects attached to an effect layer.</returns>
    public Model.EffectsResult GetEffects() => api.GetEffects(new Model.EffectLayerGetEffectsRequest(layer: this.handle));

    /// <summary>
    /// Remove one effect from an effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="index">The effect index to remove.</param>
    /// <returns>Remove one effect from an effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(int index) =>
        this.RemoveEffect(new EffectLayerRemoveOptions { Index = index });

    /// <summary>
    /// Remove one effect from an effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="options">Remove one effect from a layer handle (`EffectLayer.removeEffect`).</param>
    /// <returns>Remove one effect from an effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(EffectLayerRemoveOptions options) => api.RemoveEffect(new Model.EffectLayerRemoveRequest(index: options.Index, layer: this.handle));

    /// <summary>
    /// Remove several effects from an effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="indexes">The effect indexes to remove.</param>
    /// <returns>Remove several effects from an effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(List<int> indexes) =>
        this.RemoveEffects(new EffectLayerRemoveEffectsOptions { Indexes = indexes });

    /// <summary>
    /// Remove several effects from an effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="options">Remove several effects from a layer handle (`EffectLayer.removeEffects`).</param>
    /// <returns>Remove several effects from an effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(EffectLayerRemoveEffectsOptions options) => api.RemoveEffects(new Model.EffectLayerRemoveEffectsRequest(indexes: options.Indexes, layer: this.handle));
}
