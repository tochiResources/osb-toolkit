#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `EffectLayer3d` base client.
/// </summary>
public abstract class EffectLayer3d : Layer3d
{
    private readonly EffectLayer3dAPI api;

    /// <summary>
    /// Creates a new abstract `EffectLayer3d` base client.
    /// </summary>
    protected EffectLayer3d(Configuration configuration, EffectLayer3dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Layer3d();
    }

    /// <summary>
    /// Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <returns>Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.</returns>
    public Model.Effect AddEffect(Model.Effect effect) =>
        this.AddEffect(new EffectLayer3dAddOptions { Effect = effect });

    /// <summary>
    /// Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.</returns>
    public Model.Effect AddEffect(Model.Effect effect, EffectLayer3dAddOptions options)
    {
        options.Effect = effect;
        return this.AddEffect(options);
    }

    /// <summary>
    /// Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.
    /// </summary>
    /// <param name="options">Add one effect to a 3D layer (`EffectLayer3d.addEffect`).</param>
    /// <returns>Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.</returns>
    public Model.Effect AddEffect(EffectLayer3dAddOptions options) => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddEffect(new Model.EffectLayer3dAddRequest(effect: options.Effect, index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue)));

    /// <summary>
    /// Add several effects to a 3D effect layer and return its effects.
    /// </summary>
    /// <param name="effects">The effects to add.</param>
    /// <returns>Add several effects to a 3D effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(List<Model.Effect> effects) =>
        this.AddEffects(new EffectLayer3dAddEffectsOptions { Effects = effects });

    /// <summary>
    /// Add several effects to a 3D effect layer and return its effects.
    /// </summary>
    /// <param name="options">Add several effects to a 3D layer (`EffectLayer3d.addEffects`).</param>
    /// <returns>Add several effects to a 3D effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(EffectLayer3dAddEffectsOptions options) => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddEffects(new Model.EffectLayer3dAddEffectsRequest(effects: options.Effects, layer: BindModel<Model.Layer3d>(this.RawValue)));

    /// <summary>
    /// Look up one effect on a 3D effect layer by index.
    /// </summary>
    /// <param name="index">The effect index to look up.</param>
    /// <returns>Look up one effect on a 3D effect layer by index.</returns>
    public Model.Effect GetEffect(int index) =>
        this.GetEffect(new EffectLayer3dGetOptions { Index = index });

    /// <summary>
    /// Look up one effect on a 3D effect layer by index.
    /// </summary>
    /// <param name="options">Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).</param>
    /// <returns>Look up one effect on a 3D effect layer by index.</returns>
    public Model.Effect GetEffect(EffectLayer3dGetOptions options) => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetEffect(new Model.EffectLayer3dGetRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue)));

    /// <summary>
    /// Read the effects attached to a 3D effect layer.
    /// </summary>
    /// <returns>Read the effects attached to a 3D effect layer.</returns>
    public Model.EffectsResult GetEffects() => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetEffects(new Model.EffectLayer3dGetEffectsRequest(layer: BindModel<Model.Layer3d>(this.RawValue)));

    /// <summary>
    /// Remove one effect from a 3D effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="index">The effect index to remove.</param>
    /// <returns>Remove one effect from a 3D effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(int index) =>
        this.RemoveEffect(new EffectLayer3dRemoveOptions { Index = index });

    /// <summary>
    /// Remove one effect from a 3D effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="options">Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).</param>
    /// <returns>Remove one effect from a 3D effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(EffectLayer3dRemoveOptions options) => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveEffect(new Model.EffectLayer3dRemoveRequest(index: options.Index, layer: BindModel<Model.Layer3d>(this.RawValue)));

    /// <summary>
    /// Remove several effects from a 3D effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="indexes">The effect indexes to remove.</param>
    /// <returns>Remove several effects from a 3D effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(List<int> indexes) =>
        this.RemoveEffects(new EffectLayer3dRemoveEffectsOptions { Indexes = indexes });

    /// <summary>
    /// Remove several effects from a 3D effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="options">Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).</param>
    /// <returns>Remove several effects from a 3D effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(EffectLayer3dRemoveEffectsOptions options) => (new EffectLayer3dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveEffects(new Model.EffectLayer3dRemoveEffectsRequest(indexes: options.Indexes, layer: BindModel<Model.Layer3d>(this.RawValue)));
}
