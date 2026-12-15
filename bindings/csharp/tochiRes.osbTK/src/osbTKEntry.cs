using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;

using NativeFacade = global::tochiRes.osbTK.Native.osb;

namespace tochiRes.osbTK;

/// <summary>
/// The osb SDK entry point. The OsbClient generated clients are the primary surface;
/// the hand-written pieces are only the domain conveniences the contract cannot
/// express: <see cref="Storyboarding"/> (the effect generator, its parsing helpers and the 2D command helpers), <see cref="Storyboarding3d"/>
/// (the 3D keyframe helpers), <see cref="Scene3d"/> (3D scene generation) and
/// <see cref="Helpers"/> (the shared motion-graphics helpers).
/// </summary>
public static partial class osb
{
    internal static readonly osbTKTransport StatelessTransport = new();
    internal static readonly Configuration DefaultConfiguration = new();

    /// <summary>The native runtime version string.</summary>
    public static string Version => NativeFacade.Version();

    /// <summary>
    /// The non-runtime `Core` surface: the native version, easing and the
    /// origin math.
    /// </summary>
    public static Client.Core.Core Core { get; } =
        new(DefaultConfiguration);

    /// <summary>The curve library: length, sampling, tangents and intersections.</summary>
    public static Client.Core.Curve Curve { get; } =
        new(DefaultConfiguration);

    /// <summary>The parsing library: `.osu`/`.osb` parsing and simplification.</summary>
    public static Client.Core.Parsing Parsing { get; } =
        new(DefaultConfiguration);

    /// <summary>The audio library: FFT.</summary>
    public static Client.Runtime.Audio Audio { get; } =
        new(DefaultConfiguration);

    /// <summary>The OsbClient `Helpers` client; the <see cref="Helpers"/> facade stays available.</summary>
    public static Client.Runtime.Helpers HelpersClient { get; } =
        new(DefaultConfiguration);

    /// <summary>The diagnostics library: storyboard and mapset analysis.</summary>
    public static Client.Libraries.Diagnostics Diagnostics { get; } =
        new(DefaultConfiguration);

    /// <summary>The optimization library: storyboard optimization and `.osb` round-trip.</summary>
    public static Client.Libraries.Optimize Optimize { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D sprite orientation resolver.</summary>
    public static Client.Libraries.Orientation Orientation { get; } =
        new(DefaultConfiguration);

    /// <summary>The signal loop detector.</summary>
    public static Client.Libraries.Loop Loop { get; } =
        new(DefaultConfiguration);

    /// <summary>The image library: decode/encode and processing.</summary>
    public static Client.Libraries.Image Image { get; } =
        new(DefaultConfiguration);

    /// <summary>The image-generation library: draw primitive shapes.</summary>
    public static Client.Libraries.ImageGen ImageGen { get; } =
        new(DefaultConfiguration);

    /// <summary>The media library: probing, frame extraction/encoding and audio.</summary>
    public static Client.Libraries.Media Media { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D scene library: generate 2D command spans from a scene.</summary>
    public static Client.Runtime.Scene3d Scene3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D scene library: bake a scene into a storyboard.</summary>
    public static Client.Runtime.Scene2d Scene2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D line value client.</summary>
    public static Client.Runtime.Line2d Line2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D triangle value client.</summary>
    public static Client.Runtime.Triangle2d Triangle2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D mesh value client.</summary>
    public static Client.Runtime.Mesh2d Mesh2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The generated OsbClient Generator client.</summary>
    public static Client.Runtime.Generator GeneratorClient { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D object-value client.</summary>
    public static Client.Runtime.Object2d Object2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D object-value client (including the parser).</summary>
    public static Client.Runtime.Object3d Object3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D node value client.</summary>
    public static Client.Runtime.Node3d Node3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D node value client.</summary>
    public static Client.Runtime.Node2d Node2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D line value client.</summary>
    public static Client.Runtime.Line3d Line3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D triangle value client.</summary>
    public static Client.Runtime.Triangle3d Triangle3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D mesh value client.</summary>
    public static Client.Runtime.Mesh3d Mesh3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 2D camera value client.</summary>
    public static Client.Runtime.Camera2d Camera2d { get; } =
        new(DefaultConfiguration);

    /// <summary>The 3D camera value client.</summary>
    public static Client.Runtime.Camera3d Camera3d { get; } =
        new(DefaultConfiguration);

    /// <summary>The sample value client.</summary>
    public static Client.Runtime.Sample Sample { get; } =
        new(DefaultConfiguration);

    /// <summary>The beatmap value client.</summary>
    public static Client.Runtime.Beatmap BeatmapClient { get; } =
        new(DefaultConfiguration);

    /// <summary>The control-point value client.</summary>
    public static Client.Runtime.ControlPoint ControlPointClient { get; } =
        new(DefaultConfiguration);

    /// <summary>The sprite subdivision service.</summary>
    public static Client.Libraries.Subdivision Subdivision { get; } =
        new(DefaultConfiguration);

    /// <summary>The procedural sprite service.</summary>
    public static Client.Libraries.Procedural Procedural { get; } =
        new(DefaultConfiguration);

    /// <summary>The glyph-atlas text layout service.</summary>
    public static Client.Libraries.Text Text { get; } =
        new(DefaultConfiguration);

    /// <summary>The keyframe helper class.</summary>
    public static Client.Core.Keyframe Keyframe { get; } =
        new(DefaultConfiguration);

    /// <summary>The timeline helper class.</summary>
    public static Client.Core.Timeline Timeline { get; } =
        new(DefaultConfiguration);

    /// <summary>The color helper class.</summary>
    public static Client.Core.Color Color { get; } =
        new(DefaultConfiguration);

    /// <summary>The command helper class.</summary>
    public static Client.Core.Command Command { get; } =
        new(DefaultConfiguration);

    /// <summary>The origin helper class.</summary>
    public static Client.Core.Origin Origin { get; } =
        new(DefaultConfiguration);

    /// <summary>The easing helper class.</summary>
    public static Client.Core.Easing EasingHelpers { get; } =
        new(DefaultConfiguration);
}
