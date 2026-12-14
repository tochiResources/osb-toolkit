using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;

using NativeFacade = global::tochiRes.osbTK.Native.osb;

namespace tochiRes.osbTK;

/// <summary>
/// The osb SDK entry point. The clean generated clients are the primary surface;
/// the hand-written pieces are only the domain conveniences the contract cannot
/// express: <see cref="Storyboarding"/> (the effect <see cref="Storyboarding.Runtime"/>,
/// its parsing helpers and the 2D command helpers), <see cref="Storyboarding3d"/>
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
        new(new CoreAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The curve library: length, sampling, tangents and intersections.</summary>
    public static Client.Core.Curve Curve { get; } =
        new(new CurveAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The parsing library: `.osu`/`.osb` parsing and simplification.</summary>
    public static Client.Core.Parsing Parsing { get; } =
        new(new ParsingAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The audio library: FFT.</summary>
    public static Client.Runtime.Audio Audio { get; } =
        new(new AudioAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The clean `Helpers` client; the <see cref="Helpers"/> facade stays available.</summary>
    public static Client.Runtime.Helpers HelpersClient { get; } =
        new(new HelpersAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The diagnostics library: storyboard and mapset analysis.</summary>
    public static Client.Libraries.Diagnostics Diagnostics { get; } =
        new(new DiagnosticsAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The optimization library: storyboard optimization and `.osb` round-trip.</summary>
    public static Client.Libraries.Optimize Optimize { get; } =
        new(new OptimizeAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The image library: decode/encode and processing.</summary>
    public static Client.Libraries.Image Image { get; } =
        new(new ImageAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The image-generation library: draw primitive shapes.</summary>
    public static Client.Libraries.ImageGen ImageGen { get; } =
        new(new ImageGenAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The media library: probing, frame extraction/encoding and audio.</summary>
    public static Client.Libraries.Media Media { get; } =
        new(new MediaAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The 3D scene library: generate 2D command spans from a scene.</summary>
    public static Client.Runtime.Scene3d Scene3d { get; } =
        new(new Scene3dAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));

    /// <summary>The 2D scene library: bake a scene into a storyboard.</summary>
    public static Client.Runtime.Scene2d Scene2d { get; } =
        new(new Scene2dAPI(StatelessTransport, StatelessTransport, DefaultConfiguration));
}
