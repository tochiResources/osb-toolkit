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
    /// <param name="orientation">The orientation algorithm.</param>
    /// <param name="context">The projected sprite context.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public static Model.ResolvedSpriteOutput Resolve(Model.SpriteOrientation orientation, Model.ProjectionContext context) =>
        Resolve(new OrientationResolveOptions { Orientation = orientation, Context = context });

    /// <summary>
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    /// </summary>
    /// <param name="options">Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.</param>
    /// <returns>The resolved screen rotation and scale</returns>
    public static Model.ResolvedSpriteOutput Resolve(OrientationResolveOptions options) => Api.Resolve(new Model.OrientationResolveRequest(context: options.Context, orientation: options.Orientation));
}
