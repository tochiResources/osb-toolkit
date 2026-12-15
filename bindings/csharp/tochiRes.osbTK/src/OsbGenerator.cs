using tochiRes.osbTK.Client;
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

    /// <summary>Resolves or creates a layer by name.</summary>
    public Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null) =>
        Sb.GetLayer(name, osbLayer);

    /// <summary>Resolves a layer by index with an optional osu! layer filter.</summary>
    public Client.Runtime.Layer GetLayer(int index, OsbLayer? osbLayer = null) =>
        Sb.GetLayer(index, osbLayer);

    /// <summary>Resolves a layer by options.</summary>
    public Client.Runtime.Layer GetLayer(LayerHandleOptions options) => Sb.GetLayer(options);

    /// <summary>Returns a standard layer.</summary>
    public Client.Runtime.Layer GetLayer(OsbLayer layer) => Sb.GetLayer(layer);

    /// <summary>Finds a storyboard sprite by global index or name.</summary>
    public Client.Runtime.Sprite GetSprite(int index)
    {
        Model.Handle handle = Sb.Generator.GetSprite(index);
        return Sb.Sprite(handle.Layer, handle.Sprite);
    }

    /// <summary>Finds a storyboard sprite by name.</summary>
    public Client.Runtime.Sprite GetSprite(string name)
    {
        Model.Handle handle = Sb.Generator.GetSprite(name);
        return Sb.Sprite(handle.Layer, handle.Sprite);
    }

    /// <summary>Finds a storyboard sprite by options.</summary>
    public Client.Runtime.Sprite GetSprite(GeneratorObjectOptions options)
    {
        Model.Handle handle = Sb.Generator.GetSprite(options);
        return Sb.Sprite(handle.Layer, handle.Sprite);
    }

    /// <summary>Finds a generated line node by index.</summary>
    public Node3dInput GetLine(int index) => Sb.Generator.GetLine(index);

    /// <summary>Finds a generated line node by name.</summary>
    public Node3dInput GetLine(string name) => Sb.Generator.GetLine(name);

    /// <summary>Finds a generated line node by options.</summary>
    public Node3dInput GetLine(GeneratorObjectOptions options) => Sb.Generator.GetLine(options);

    /// <summary>Finds a generated triangle node by index.</summary>
    public Node3dInput GetTriangle(int index) => Sb.Generator.GetTriangle(index);

    /// <summary>Finds a generated triangle node by name.</summary>
    public Node3dInput GetTriangle(string name) => Sb.Generator.GetTriangle(name);

    /// <summary>Finds a generated triangle node by options.</summary>
    public Node3dInput GetTriangle(GeneratorObjectOptions options) => Sb.Generator.GetTriangle(options);

    /// <summary>Finds a generated mesh node by index.</summary>
    public Node3dInput GetMesh(int index) => Sb.Generator.GetMesh(index);

    /// <summary>Finds a generated mesh node by name.</summary>
    public Node3dInput GetMesh(string name) => Sb.Generator.GetMesh(name);

    /// <summary>Finds a generated mesh node by options.</summary>
    public Node3dInput GetMesh(GeneratorObjectOptions options) => Sb.Generator.GetMesh(options);

    /// <summary>Finds a generator scene by index.</summary>
    public SceneInput GetScene(int index) => Sb.Generator.GetScene(index);

    /// <summary>Finds a generator scene by name.</summary>
    public SceneInput GetScene(string name) => Sb.Generator.GetScene(name);

    /// <summary>Finds a generator scene by options.</summary>
    public SceneInput GetScene(GeneratorObjectOptions options) => Sb.Generator.GetScene(options);

    /// <summary>Finds a generator or scene camera by index.</summary>
    public SceneCameraValue GetCamera(int index) => Sb.Generator.GetCamera(index);

    /// <summary>Finds a generator or scene camera by name.</summary>
    public SceneCameraValue GetCamera(string name) => Sb.Generator.GetCamera(name);

    /// <summary>Finds a generator or scene camera by options.</summary>
    public SceneCameraValue GetCamera(GeneratorObjectOptions options) => Sb.Generator.GetCamera(options);

    /// <summary>The loaded audio duration in milliseconds.</summary>
    public double AudioDuration => Sb.Generator.AudioDuration();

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
