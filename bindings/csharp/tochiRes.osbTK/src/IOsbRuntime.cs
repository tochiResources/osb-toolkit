using tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

/// <summary>
/// The public surface of a live storyboard runtime: the effect context, the
/// storyboard being built and the bound generated clients.
/// </summary>
public interface IOsbRuntime : IDisposable
{
    /// <summary>The OsbClient audio client bound to this runtime.</summary>
    Client.Runtime.Audio Audio { get; }

    /// <summary>The OsbClient generator/client context bound to this runtime.</summary>
    Client.Runtime.OsbGenerator Generator { get; }

    /// <summary>The number of sprites on the storyboard.</summary>
    int SpriteCount { get; }

    /// <summary>The built storyboard model.</summary>
    Storyboard Storyboard { get; }

    /// <summary>The loaded audio duration in milliseconds.</summary>
    double AudioDuration { get; }

    /// <summary>The loaded beatmap, or <c>null</c>.</summary>
    Beatmap? Beatmap { get; }

    /// <summary>Whether <see cref="IDisposable.Dispose"/> has released this runtime.</summary>
    bool IsDisposed { get; }

    /// <summary>Imports a `.osb` storyboard.</summary>
    void ImportOsb(string textOrPath);

    /// <summary>Loads a `.osu` beatmap into the runtime.</summary>
    void LoadBeatmap(string osuText);

    /// <summary>The active red timing point at a time.</summary>
    ControlPoint TimingPointAt(double time);

    /// <summary>The active control point at a time, or <c>null</c>.</summary>
    ControlPoint? ControlPointAt(double time);

    /// <summary>A deterministic random value in <c>[min, max)</c>.</summary>
    double Random(double min, double max);

    /// <summary>Returns (creating on first use) the generated OsbClient layer by name.</summary>
    Client.Runtime.Layer Layer(string name, OsbLayer? osbLayer = null);

    /// <summary>Returns a standard osu! layer.</summary>
    Client.Runtime.Layer Layer(OsbLayer layer);

    /// <summary>Creates a new layer assigned to the given osu! layer, failing on duplicate names.</summary>
    Client.Runtime.Layer CreateLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>Returns (creating on first use) the generated OsbClient layer by name.</summary>
    Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>Returns a standard osu! layer.</summary>
    Client.Runtime.Layer GetLayer(OsbLayer layer);

    /// <summary>Reads FFT magnitudes from the runtime's loaded audio.</summary>
    FftResult GetFft(
        double time,
        int magnitudes = 64,
        Easing easing = Easing.None,
        double cutoff = 0
    );

    /// <summary>Starts a transaction: changes can be rolled back or committed.</summary>
    void BeginTransaction();

    /// <summary>Accepts the most recent transaction.</summary>
    bool CommitTransaction();

    /// <summary>Restores the storyboard to the most recent transaction's start.</summary>
    bool RollbackTransaction();
}
