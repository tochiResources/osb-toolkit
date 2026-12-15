using tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

/// <summary>
/// A storyboard generator (the <c>StoryboardObjectGenerator</c> equivalent).
/// Subclass it, override <see cref="Generate"/> and drive the storyboard through
/// the effect-script API exposed by <see cref="osb.Storyboarding.OsbRuntime"/>.
/// </summary>
public abstract class OsbGenerator : IOsbGenerator
{
    /// <summary>The live storyboard runtime.</summary>
    public osb.Storyboarding.OsbRuntime Sb { get; }

    /// <summary>Creates a generator for a storyboard of the given resolution.</summary>
    protected OsbGenerator(double width = 640, double height = 480) =>
        Sb = new osb.Storyboarding.OsbRuntime(width, height);

    /// <summary>Returns the generated OsbClient layer by name.</summary>
    public Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null) =>
        Sb.Layer(name, osbLayer);

    /// <summary>Returns a standard layer.</summary>
    public Client.Runtime.Layer GetLayer(OsbLayer layer) => Sb.GetLayer(layer);

    /// <summary>Creates a new layer assigned to the given osu! layer.</summary>
    public Client.Runtime.Layer CreateLayer(string name, OsbLayer? osbLayer = null) =>
        Sb.CreateLayer(name, osbLayer);

    /// <summary>The loaded beatmap.</summary>
    public Beatmap? Beatmap => Sb.Beatmap;

    /// <summary>The FFT magnitudes of the loaded audio.</summary>
    public FftResult GetFft(double time, int magnitudes) => Sb.GetFft(time, magnitudes);

    /// <summary>The active timing point at a time.</summary>
    public ControlPoint TimingPointAt(double time) => Sb.TimingPointAt(time);

    /// <summary>The number of sprites on the storyboard.</summary>
    public int SpriteCount => Sb.SpriteCount;

    /// <summary>The built storyboard model.</summary>
    public Storyboard Storyboard => Sb.Storyboard;

    /// <summary>Releases the underlying runtime.</summary>
    public void Dispose() => Sb.Dispose();

    /// <summary>Builds the storyboard (the effect entry point).</summary>
    public abstract void Generate();
}
