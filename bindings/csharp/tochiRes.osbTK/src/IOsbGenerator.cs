using tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

/// <summary>
/// The public surface of an effect-script storyboard generator.
/// </summary>
public interface IOsbGenerator : IDisposable
{
    /// <summary>The live storyboard runtime.</summary>
    osb.Storyboarding.OsbRuntime Sb { get; }

    /// <summary>The loaded beatmap.</summary>
    Beatmap? Beatmap { get; }

    /// <summary>The number of sprites on the storyboard.</summary>
    int SpriteCount { get; }

    /// <summary>The built storyboard model.</summary>
    Storyboard Storyboard { get; }

    /// <summary>Returns the generated OsbClient layer by name.</summary>
    Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>Returns a standard layer.</summary>
    Client.Runtime.Layer GetLayer(OsbLayer layer);

    /// <summary>Creates a new layer assigned to the given osu! layer.</summary>
    Client.Runtime.Layer CreateLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>The FFT magnitudes of the loaded audio.</summary>
    FftResult GetFft(double time, int magnitudes);

    /// <summary>The active timing point at a time.</summary>
    ControlPoint TimingPointAt(double time);

    /// <summary>Builds the storyboard (the effect entry point).</summary>
    void Generate();
}
