using tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

/// <summary>
/// The public surface of an effect-script storyboard generator.
/// </summary>
public interface IGenerator : IDisposable
{
    /// <summary>The loaded beatmap.</summary>
    Beatmap? Beatmap { get; }

    /// <summary>The number of sprites on the storyboard.</summary>
    int SpriteCount { get; }

    /// <summary>The built storyboard model.</summary>
    Storyboard Storyboard { get; }

    /// <summary>Whether <see cref="IDisposable.Dispose"/> has released this generator.</summary>
    bool IsDisposed { get; }

    /// <summary>Resolves or creates a layer by name.</summary>
    Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>Resolves a layer by index with an optional osu! layer filter.</summary>
    Client.Runtime.Layer GetLayer(int index, OsbLayer? osbLayer = null);

    /// <summary>Resolves a layer by options.</summary>
    Client.Runtime.Layer GetLayer(Client.LayerHandleOptions options);

    /// <summary>Returns a standard layer.</summary>
    Client.Runtime.Layer GetLayer(OsbLayer layer);

    /// <summary>Finds a storyboard sprite by global index.</summary>
    Client.Runtime.Sprite GetSprite(int index);

    /// <summary>Finds a storyboard sprite by name.</summary>
    Client.Runtime.Sprite GetSprite(string name);

    /// <summary>Finds a generated line node by index.</summary>
    Node3dInput GetLine(int index);

    /// <summary>Finds a generated line node by name.</summary>
    Node3dInput GetLine(string name);

    /// <summary>Finds a generated triangle node by index.</summary>
    Node3dInput GetTriangle(int index);

    /// <summary>Finds a generated triangle node by name.</summary>
    Node3dInput GetTriangle(string name);

    /// <summary>Finds a generated mesh node by index.</summary>
    Node3dInput GetMesh(int index);

    /// <summary>Finds a generated mesh node by name.</summary>
    Node3dInput GetMesh(string name);

    /// <summary>Finds a generator scene by index.</summary>
    SceneInput GetScene(int index);

    /// <summary>Finds a generator scene by name.</summary>
    SceneInput GetScene(string name);

    /// <summary>Finds a generator or scene camera by index.</summary>
    SceneCameraValue GetCamera(int index);

    /// <summary>Finds a generator or scene camera by name.</summary>
    SceneCameraValue GetCamera(string name);

    /// <summary>The loaded audio duration in milliseconds.</summary>
    double AudioDuration { get; }

    /// <summary>The FFT magnitudes of the loaded audio.</summary>
    FftResult GetFft(double time, int magnitudes);

    /// <summary>The active timing point at a time.</summary>
    ControlPoint TimingPointAt(double time);

    /// <summary>Starts a transaction: changes can be rolled back or committed.</summary>
    void BeginTransaction();

    /// <summary>Accepts the most recent transaction.</summary>
    bool CommitTransaction();

    /// <summary>Restores the storyboard to the most recent transaction's start.</summary>
    bool RollbackTransaction();

    /// <summary>Builds the storyboard (the effect entry point).</summary>
    void Generate();
}
