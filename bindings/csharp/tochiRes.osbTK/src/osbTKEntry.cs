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

    /// <summary>The generated OsbClient Generator client.</summary>
    public static Client.Runtime.Generator GeneratorClient { get; } =
        new(DefaultConfiguration);

    /// <summary>The audio client bound to the shared stateless generator configuration.</summary>
    public static Client.Runtime.Audio Audio => GeneratorClient.CreateAudio();
}
