#nullable disable
#pragma warning disable CS0108, CS0109, CS0114
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `EffectLayer2d` base client.
/// </summary>
public abstract class EffectLayer2d : Layer2d
{
    private readonly EffectLayer2dAPI api;

    /// <summary>
    /// Creates a new abstract `EffectLayer2d` base client.
    /// </summary>
    protected EffectLayer2d(Configuration configuration, EffectLayer2dAPI api, object value = null) : base(configuration, null, value)
    {
        ClientConfiguration = configuration;
        this.api = api;
        RawValue = value ?? new Model.Layer2d();
    }

    /// <summary>
    /// Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <returns>Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.</returns>
    public Model.Effect AddEffect(Model.Effect effect) =>
        this.AddEffect(new EffectLayer2dAddOptions { Effect = effect });

    /// <summary>
    /// Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
    /// </summary>
    /// <param name="effect">The effect to add.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.</returns>
    public Model.Effect AddEffect(Model.Effect effect, EffectLayer2dAddOptions options)
    {
        options.Effect = effect;
        return this.AddEffect(options);
    }

    /// <summary>
    /// Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.
    /// </summary>
    /// <param name="options">Add one effect to a 2D layer (`EffectLayer2d.addEffect`).</param>
    /// <returns>Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.</returns>
    public Model.Effect AddEffect(EffectLayer2dAddOptions options) => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddEffect(new Model.EffectLayer2dAddRequest(effect: options.Effect, index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue)));

    /// <summary>
    /// Add several effects to a 2D effect layer and return its effects.
    /// </summary>
    /// <param name="effects">The effects to add.</param>
    /// <returns>Add several effects to a 2D effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(List<Model.Effect> effects) =>
        this.AddEffects(new EffectLayer2dAddEffectsOptions { Effects = effects });

    /// <summary>
    /// Add several effects to a 2D effect layer and return its effects.
    /// </summary>
    /// <param name="options">Add several effects to a 2D layer (`EffectLayer2d.addEffects`).</param>
    /// <returns>Add several effects to a 2D effect layer and return its effects.</returns>
    public Model.EffectsResult AddEffects(EffectLayer2dAddEffectsOptions options) => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).AddEffects(new Model.EffectLayer2dAddEffectsRequest(effects: options.Effects, layer: BindModel<Model.Layer2d>(this.RawValue)));

    /// <summary>
    /// Look up one effect on a 2D effect layer by index.
    /// </summary>
    /// <param name="index">The effect index to look up.</param>
    /// <returns>Look up one effect on a 2D effect layer by index.</returns>
    public Model.Effect GetEffect(int index) =>
        this.GetEffect(new EffectLayer2dGetOptions { Index = index });

    /// <summary>
    /// Look up one effect on a 2D effect layer by index.
    /// </summary>
    /// <param name="options">Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).</param>
    /// <returns>Look up one effect on a 2D effect layer by index.</returns>
    public Model.Effect GetEffect(EffectLayer2dGetOptions options) => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetEffect(new Model.EffectLayer2dGetRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue)));

    /// <summary>
    /// Read the effects attached to a 2D effect layer.
    /// </summary>
    /// <returns>Read the effects attached to a 2D effect layer.</returns>
    public Model.EffectsResult GetEffects() => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).GetEffects(new Model.EffectLayer2dGetEffectsRequest(layer: BindModel<Model.Layer2d>(this.RawValue)));

    /// <summary>
    /// Remove one effect from a 2D effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="index">The effect index to remove.</param>
    /// <returns>Remove one effect from a 2D effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(int index) =>
        this.RemoveEffect(new EffectLayer2dRemoveOptions { Index = index });

    /// <summary>
    /// Remove one effect from a 2D effect layer by index and return the removed effect.
    /// </summary>
    /// <param name="options">Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).</param>
    /// <returns>Remove one effect from a 2D effect layer by index and return the removed effect.</returns>
    public Model.Effect RemoveEffect(EffectLayer2dRemoveOptions options) => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveEffect(new Model.EffectLayer2dRemoveRequest(index: options.Index, layer: BindModel<Model.Layer2d>(this.RawValue)));

    /// <summary>
    /// Remove several effects from a 2D effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="indexes">The effect indexes to remove.</param>
    /// <returns>Remove several effects from a 2D effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(List<int> indexes) =>
        this.RemoveEffects(new EffectLayer2dRemoveEffectsOptions { Indexes = indexes });

    /// <summary>
    /// Remove several effects from a 2D effect layer by index and return the removed effects.
    /// </summary>
    /// <param name="options">Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).</param>
    /// <returns>Remove several effects from a 2D effect layer by index and return the removed effects.</returns>
    public Model.EffectsResult RemoveEffects(EffectLayer2dRemoveEffectsOptions options) => (new EffectLayer2dAPI(ClientSessions.Transport(ClientConfiguration), ClientSessions.Transport(ClientConfiguration), ClientConfiguration)).RemoveEffects(new Model.EffectLayer2dRemoveEffectsRequest(indexes: options.Indexes, layer: BindModel<Model.Layer2d>(this.RawValue)));
}
