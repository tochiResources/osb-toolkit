using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using ClientGenerator = tochiRes.osbTK.Client.Runtime.Generator;

namespace tochiRes.osbTK;

/// <summary>
/// A storyboard generator (the <c>StoryboardObjectGenerator</c> equivalent).
/// Subclass it, override <see cref="Generate"/> and drive the storyboard through
/// the effect-script API backed by a live superset <see cref="Client.Runtime.Generator"/>.
/// </summary>
public abstract class Generator : IGenerator
{
    private readonly ClientGenerator _client;

    /// <summary>Creates a generator for a storyboard of the given resolution.</summary>
    protected Generator(double width = 640, double height = 480) =>
        _client = new ClientGenerator(width, height);

    /// <summary>Whether <see cref="Dispose"/> has released this generator.</summary>
    public bool IsDisposed => _client.IsDisposed;

    /// <summary>Resolves or creates a layer by name.</summary>
    public Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null) =>
        _client.GetLayer(name, osbLayer);

    /// <summary>Resolves a layer by index with an optional osu! layer filter.</summary>
    public Client.Runtime.Layer GetLayer(int index, OsbLayer? osbLayer = null) =>
        _client.GetLayer(index, osbLayer);

    /// <summary>Resolves a layer by options.</summary>
    public Client.Runtime.Layer GetLayer(LayerHandleOptions options) => _client.GetLayer(options);

    /// <summary>Returns a standard layer.</summary>
    public Client.Runtime.Layer GetLayer(OsbLayer layer) => _client.GetLayer(layer.ToString());

    /// <summary>Finds a storyboard sprite by global index.</summary>
    public Client.Runtime.Sprite GetSprite(int index) => _client.GetSprite(index);

    /// <summary>Finds a storyboard sprite by name.</summary>
    public Client.Runtime.Sprite GetSprite(string name) => _client.GetSprite(name);

    /// <summary>Finds a storyboard sprite by options.</summary>
    public Client.Runtime.Sprite GetSprite(GeneratorObjectOptions options) => _client.GetSprite(options);

    /// <summary>Finds a generated line node by index.</summary>
    public Node3dInput GetLine(int index) => _client.GetLine(index);

    /// <summary>Finds a generated line node by name.</summary>
    public Node3dInput GetLine(string name) => _client.GetLine(name);

    /// <summary>Finds a generated line node by options.</summary>
    public Node3dInput GetLine(GeneratorObjectOptions options) => _client.GetLine(options);

    /// <summary>Finds a generated triangle node by index.</summary>
    public Node3dInput GetTriangle(int index) => _client.GetTriangle(index);

    /// <summary>Finds a generated triangle node by name.</summary>
    public Node3dInput GetTriangle(string name) => _client.GetTriangle(name);

    /// <summary>Finds a generated triangle node by options.</summary>
    public Node3dInput GetTriangle(GeneratorObjectOptions options) => _client.GetTriangle(options);

    /// <summary>Finds a generated mesh node by index.</summary>
    public Node3dInput GetMesh(int index) => _client.GetMesh(index);

    /// <summary>Finds a generated mesh node by name.</summary>
    public Node3dInput GetMesh(string name) => _client.GetMesh(name);

    /// <summary>Finds a generated mesh node by options.</summary>
    public Node3dInput GetMesh(GeneratorObjectOptions options) => _client.GetMesh(options);

    /// <summary>Finds a generator scene by index.</summary>
    public SceneInput GetScene(int index) => _client.GetScene(index);

    /// <summary>Finds a generator scene by name.</summary>
    public SceneInput GetScene(string name) => _client.GetScene(name);

    /// <summary>Finds a generator scene by options.</summary>
    public SceneInput GetScene(GeneratorObjectOptions options) => _client.GetScene(options);

    /// <summary>Finds a generator or scene camera by index.</summary>
    public SceneCameraValue GetCamera(int index) => _client.GetCamera(index);

    /// <summary>Finds a generator or scene camera by name.</summary>
    public SceneCameraValue GetCamera(string name) => _client.GetCamera(name);

    /// <summary>Finds a generator or scene camera by options.</summary>
    public SceneCameraValue GetCamera(GeneratorObjectOptions options) => _client.GetCamera(options);

    /// <summary>Creates a sprite on a layer.</summary>
    public Client.Runtime.Sprite CreateSprite(string layer, string path, OsbOrigin origin = OsbOrigin.Centre) =>
        GetLayer(layer).CreateSprite(path, origin);

    /// <summary>The loaded audio duration in milliseconds.</summary>
    public double AudioDuration => _client.AudioDuration();

    /// <summary>The loaded beatmap.</summary>
    public Beatmap? Beatmap => _client.Beatmap();

    /// <summary>The FFT magnitudes of the loaded audio.</summary>
    public FftResult GetFft(double time, int magnitudes) => _client.GetFft(time, magnitudes);

    /// <summary>The active timing point at a time.</summary>
    public ControlPoint TimingPointAt(double time) => _client.TimingPointAt(time);

    /// <summary>The number of sprites on the storyboard.</summary>
    public int SpriteCount => _client.SpriteCount();

    /// <summary>The built storyboard model.</summary>
    public Storyboard Storyboard => _client.Storyboard();

    /// <summary>Starts a transaction: changes can be rolled back or committed.</summary>
    public void BeginTransaction() => _client.BeginTransaction();

    /// <summary>Accepts the most recent transaction.</summary>
    public bool CommitTransaction() => _client.CommitTransaction();

    /// <summary>Restores the storyboard to the most recent transaction's start.</summary>
    public bool RollbackTransaction() => _client.RollbackTransaction();

    /// <summary>Releases the underlying runtime.</summary>
    public void Dispose() => _client.Dispose();

    /// <summary>Builds the storyboard (the effect entry point).</summary>
    public abstract void Generate();
}
