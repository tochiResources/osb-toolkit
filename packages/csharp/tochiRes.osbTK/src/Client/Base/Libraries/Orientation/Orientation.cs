#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Orientation` base client.
/// </summary>
public abstract class Orientation
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Orientation` API client bound to the stateless native bridge.</summary>
    protected static OrientationAPI Api =>
        new OrientationAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    /// </summary>
    /// <param name="Context">The projected sprite context.</param>
    /// <param name="Orientation">The orientation algorithm.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public static Model.ResolvedSpriteOutput Resolve(Model.ProjectionContext Context, Model.SpriteOrientation Orientation) =>
        Resolve(new OrientationResolveOptions { Context = Context, Orientation = Orientation });

    /// <summary>
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    /// </summary>
    /// <param name="options">Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public static Model.ResolvedSpriteOutput Resolve(OrientationResolveOptions options) => Api.Resolve(new Model.OrientationResolveRequest(options.Context, options.Orientation));
}
