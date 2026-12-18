#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `StoryboardField` base client.
/// </summary>
public abstract class StoryboardField
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `StoryboardField` API client bound to the stateless native bridge.</summary>
    protected static StoryboardFieldAPI Api =>
        new StoryboardFieldAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// The compact storyboard bounds (0, 0) to (640, 480).
    /// </summary>
    public static readonly Model.Box2 BoundsCompact = new Model.Box2(new Model.Vector2(0, 0), new Model.Vector2(640, 480));

    /// <summary>
    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    /// </summary>
    public static readonly Model.Box2 BoundsWidescreen = new Model.Box2(new Model.Vector2(-107, 0), new Model.Vector2(747, 480));

    /// <summary>
    /// The storyboard canvas centre (320, 240).
    /// </summary>
    public static readonly Model.Vector2 Centre = new Model.Vector2(320, 240);

    /// <summary>
    /// The storyboard height in pixels (480) for both aspect ratios.
    /// </summary>
    public static readonly double Height = 480;

    /// <summary>
    /// The horizontal widescreen margin on each side of the compact canvas (107).
    /// </summary>
    public static readonly double OffsetWidescreen = 107;

    /// <summary>
    /// The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
    /// </summary>
    public static readonly Model.Vector2 SizeCompact = new Model.Vector2(640, 480);

    /// <summary>
    /// The widescreen 16:9 storyboard canvas size (854x480).
    /// </summary>
    public static readonly Model.Vector2 SizeWidescreen = new Model.Vector2(854, 480);

    /// <summary>
    /// The compact 4:3 storyboard width in pixels (640).
    /// </summary>
    public static readonly double WidthCompact = 640;

    /// <summary>
    /// The widescreen 16:9 storyboard width in pixels (854).
    /// </summary>
    public static readonly double WidthWidescreen = 854;

    /// <summary>
    /// Return the compact storyboard bounds (0, 0) to (640, 480).
    /// </summary>
    /// <returns>The compact storyboard bounds</returns>
    public static Model.Box2 GetBoundsCompact() => Api.GetBoundsCompact();

    /// <summary>
    /// Return the widescreen storyboard bounds (-107, 0) to (747, 480).
    /// </summary>
    /// <returns>The widescreen storyboard bounds</returns>
    public static Model.Box2 GetBoundsWidescreen() => Api.GetBoundsWidescreen();

    /// <summary>
    /// Return the compact 4:3 storyboard canvas size (640x480).
    /// </summary>
    /// <returns>The compact storyboard size (640x480)</returns>
    public static Model.Vector2 GetSizeCompact() => Api.GetSizeCompact();

    /// <summary>
    /// Return the widescreen 16:9 storyboard canvas size (854x480).
    /// </summary>
    /// <returns>The widescreen storyboard size (854x480)</returns>
    public static Model.Vector2 GetSizeWidescreen() => Api.GetSizeWidescreen();
}
