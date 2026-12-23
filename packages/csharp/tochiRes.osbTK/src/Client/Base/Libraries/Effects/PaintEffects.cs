#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `PaintEffects` base client.
/// </summary>
public abstract class PaintEffects
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `PaintEffects` API client bound to the stateless native bridge.</summary>
    protected static PaintEffectsAPI Api =>
        new PaintEffectsAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="onTransparent">Paint on Transparent.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaint(bool? onTransparent) =>
        CreatePaint(new CreatePaintOptions { OnTransparent = onTransparent });

    /// <summary>
    /// Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.
    /// </summary>
    /// <param name="options">Request to create the `Paint` Paint effect.</param>
    /// <returns>The configured effect model</returns>
    public static Model.Effect CreatePaint(CreatePaintOptions options) => Api.CreatePaint(new Model.CreatePaintRequest(onTransparent: options.OnTransparent));
}
