#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `OsuPlayfield` base client.
/// </summary>
public abstract class OsuPlayfield
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `OsuPlayfield` API client bound to the stateless native bridge.</summary>
    protected static OsuPlayfieldAPI Api =>
        new OsuPlayfieldAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    /// </summary>
    public static readonly Model.Vector2 Bottom = new Model.Vector2(320, 480);

    /// <summary>
    /// The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomCentre = new Model.Vector2(320, 480);

    /// <summary>
    /// The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomCentreWidescreen = new Model.Vector2(320, 480);

    /// <summary>
    /// The compact playfield bottom-left origin in storyboard pixels (0, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomLeft = new Model.Vector2(0, 480);

    /// <summary>
    /// The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomLeftWidescreen = new Model.Vector2(-107, 480);

    /// <summary>
    /// The compact playfield bottom-right origin in storyboard pixels (640, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomRight = new Model.Vector2(640, 480);

    /// <summary>
    /// The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomRightWidescreen = new Model.Vector2(747, 480);

    /// <summary>
    /// The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    /// </summary>
    public static readonly Model.Vector2 BottomWidescreen = new Model.Vector2(320, 480);

    /// <summary>
    /// The storyboard centre origin (320, 240).
    /// </summary>
    public static readonly Model.Vector2 Centre = new Model.Vector2(320, 240);

    /// <summary>
    /// The compact playfield centre-left origin in storyboard pixels (0, 240).
    /// </summary>
    public static readonly Model.Vector2 CentreLeft = new Model.Vector2(0, 240);

    /// <summary>
    /// The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
    /// </summary>
    public static readonly Model.Vector2 CentreLeftWidescreen = new Model.Vector2(-107, 240);

    /// <summary>
    /// The compact playfield centre-right origin in storyboard pixels (640, 240).
    /// </summary>
    public static readonly Model.Vector2 CentreRight = new Model.Vector2(640, 240);

    /// <summary>
    /// The widescreen playfield centre-right origin in storyboard pixels (747, 240).
    /// </summary>
    public static readonly Model.Vector2 CentreRightWidescreen = new Model.Vector2(747, 240);

    /// <summary>
    /// The widescreen storyboard centre origin (320, 240).
    /// </summary>
    public static readonly Model.Vector2 CentreWidescreen = new Model.Vector2(320, 240);

    /// <summary>
    /// The osu! playfield height in osu! pixels (384).
    /// </summary>
    public static readonly double Height = 384;

    /// <summary>
    /// The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
    /// </summary>
    public static readonly double HitobjectStackingOffset = 6.4;

    /// <summary>
    /// The base hit-object radius before circle-size scaling (64).
    /// </summary>
    public static readonly double ObjectRadius = 64;

    /// <summary>
    /// The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
    /// </summary>
    public static readonly Model.Vector2 PlayfieldCentre = new Model.Vector2(256, 192);

    /// <summary>
    /// The osu! playfield (editor grid) size in osu! pixels (512x384).
    /// </summary>
    public static readonly Model.Vector2 Size = new Model.Vector2(512, 384);

    /// <summary>
    /// The compact storyboard bounds (0, 0) to (640, 480).
    /// </summary>
    public static readonly Model.Box2 StoryboardBounds = new Model.Box2(new Model.Vector2(0, 0), new Model.Vector2(640, 480));

    /// <summary>
    /// The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
    /// </summary>
    public static readonly Model.Vector2 StoryboardOffset = new Model.Vector2(64, 56);

    /// <summary>
    /// The compact storyboard canvas size (640x480).
    /// </summary>
    public static readonly Model.Vector2 StoryboardSize = new Model.Vector2(640, 480);

    /// <summary>
    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    /// </summary>
    public static readonly Model.Box2 StoryboardWidescreenBounds = new Model.Box2(new Model.Vector2(-107, 0), new Model.Vector2(747, 480));

    /// <summary>
    /// The widescreen storyboard canvas size (854x480).
    /// </summary>
    public static readonly Model.Vector2 StoryboardWidescreenSize = new Model.Vector2(854, 480);

    /// <summary>
    /// The compact playfield top-centre origin in storyboard pixels (320, 0).
    /// </summary>
    public static readonly Model.Vector2 TopCentre = new Model.Vector2(320, 0);

    /// <summary>
    /// The widescreen playfield top-centre origin in storyboard pixels (320, 0).
    /// </summary>
    public static readonly Model.Vector2 TopCentreWidescreen = new Model.Vector2(320, 0);

    /// <summary>
    /// The compact playfield top-left origin in storyboard pixels (0, 0).
    /// </summary>
    public static readonly Model.Vector2 TopLeft = new Model.Vector2(0, 0);

    /// <summary>
    /// The widescreen playfield top-left origin in storyboard pixels (-107, 0).
    /// </summary>
    public static readonly Model.Vector2 TopLeftWidescreen = new Model.Vector2(-107, 0);

    /// <summary>
    /// The compact playfield top-right origin in storyboard pixels (640, 0).
    /// </summary>
    public static readonly Model.Vector2 TopRight = new Model.Vector2(640, 0);

    /// <summary>
    /// The widescreen playfield top-right origin in storyboard pixels (747, 0).
    /// </summary>
    public static readonly Model.Vector2 TopRightWidescreen = new Model.Vector2(747, 0);

    /// <summary>
    /// The osu! playfield width in osu! pixels (512).
    /// </summary>
    public static readonly double Width = 512;

    /// <summary>
    /// Return the storyboard centre (320, 240).
    /// </summary>
    /// <returns>The storyboard centre (320, 240)</returns>
    public static Model.Vector2 GetCentre() => Api.GetCentre();

    /// <summary>
    /// Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
    /// </summary>
    /// <returns>The base hit-object stacking offset (6.4)</returns>
    public static double GetHitobjectStackingOffset() => Api.GetHitobjectStackingOffset().Value;

    /// <summary>
    /// Return the base osu! hit-object radius before circle-size scaling (64).
    /// </summary>
    /// <returns>The base hit-object radius (64)</returns>
    public static double GetObjectRadius() => Api.GetObjectRadius().Value;

    /// <summary>
    /// Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
    /// </summary>
    /// <returns>The osu! playfield centre in playfield coordinates (256, 192)</returns>
    public static Model.Vector2 GetPlayfieldCentre() => Api.GetPlayfieldCentre();

    /// <summary>
    /// Return the osu! playfield (editor grid) size in osu! pixels (512x384).
    /// </summary>
    /// <returns>The osu! playfield size (512x384)</returns>
    public static Model.Vector2 GetSize() => Api.GetSize();

    /// <summary>
    /// Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
    /// </summary>
    /// <returns>The compact storyboard bounds</returns>
    public static Model.Box2 GetStoryboardBounds() => Api.GetStoryboardBounds();

    /// <summary>
    /// Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
    /// </summary>
    /// <returns>The playfield-to-storyboard offset (64, 56)</returns>
    public static Model.Vector2 GetStoryboardOffset() => Api.GetStoryboardOffset();

    /// <summary>
    /// Return the compact storyboard canvas size used for playfield conversion (640x480).
    /// </summary>
    /// <returns>The compact storyboard size (640x480)</returns>
    public static Model.Vector2 GetStoryboardSize() => Api.GetStoryboardSize();

    /// <summary>
    /// Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
    /// </summary>
    /// <returns>The widescreen storyboard bounds</returns>
    public static Model.Box2 GetStoryboardWidescreenBounds() => Api.GetStoryboardWidescreenBounds();

    /// <summary>
    /// Return the widescreen storyboard canvas size (854x480).
    /// </summary>
    /// <returns>The widescreen storyboard size (854x480)</returns>
    public static Model.Vector2 GetStoryboardWidescreenSize() => Api.GetStoryboardWidescreenSize();

    /// <summary>
    /// Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
    /// </summary>
    /// <param name="hitObject">The hit object to sample (only this object is sent, not its beatmap).</param>
    /// <param name="time">The query time in milliseconds.</param>
    /// <returns>The hit object's position</returns>
    public static Model.Vector2 HitObjectPositionAt(Model.HitObject hitObject, double time) =>
        HitObjectPositionAt(new HitObjectPositionOptions { HitObject = hitObject, Time = time });

    /// <summary>
    /// Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.
    /// </summary>
    /// <param name="options">A position query against one hit object.</param>
    /// <returns>The hit object's position</returns>
    public static Model.Vector2 HitObjectPositionAt(HitObjectPositionOptions options) => Api.HitObjectPositionAt(new Model.HitObjectPositionRequest(hitObject: options.HitObject, time: options.Time));
}
