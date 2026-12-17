using tochiRes.osbTK.Model;

namespace tochiRes.osbTK;

/// <summary>
/// The public surface of an effect-script storyboard generator.
/// </summary>
public interface IGenerator : IDisposable
{
    /// <summary>The loaded beatmap.</summary>
    Beatmap? Beatmap();

    /// <summary>The number of sprites on the storyboard.</summary>
    int SpriteCount();

    /// <summary>The built storyboard model.</summary>
    Storyboard Storyboard();

    /// <summary>Whether <see cref="IDisposable.Dispose"/> has released this generator.</summary>
    bool IsDisposed { get; }

    /// <summary>Resolves or creates a layer by name.</summary>
    Client.Runtime.Layer GetLayer(string name, OsbLayer? osbLayer = null);

    /// <summary>Resolves a layer by index with an optional osu! layer filter.</summary>
    Client.Runtime.Layer GetLayer(int index, OsbLayer? osbLayer = null);

    /// <summary>Resolves a layer by options.</summary>
    Client.Runtime.Layer GetLayer(Client.LayerHandleOptions options);

    /// <summary>Finds the generator runtime's world.</summary>
    Client.Runtime.World GetWorld();

    /// <summary>Finds the generator runtime's world by index.</summary>
    Client.Runtime.World GetWorld(int index);

    /// <summary>Finds the generator runtime's world by name.</summary>
    Client.Runtime.World GetWorld(string name);

    /// <summary>Finds a storyboard group by index.</summary>
    Client.Runtime.Group GetGroup(int index);

    /// <summary>Finds a storyboard group by name.</summary>
    Client.Runtime.Group GetGroup(string name);

    /// <summary>Finds a generator or scene node by index.</summary>
    Client.Runtime.Node3d GetNode(int index);

    /// <summary>Finds a generator or scene node by name.</summary>
    Client.Runtime.Node3d GetNode(string name);

    /// <summary>Finds a 2D generator or scene node by index.</summary>
    Client.Runtime.Node2d GetNode2d(int index);

    /// <summary>Finds a 2D generator or scene node by name.</summary>
    Client.Runtime.Node2d GetNode2d(string name);

    /// <summary>Finds a 3D generator or scene node by index.</summary>
    Client.Runtime.Node3d GetNode3d(int index);

    /// <summary>Finds a 3D generator or scene node by name.</summary>
    Client.Runtime.Node3d GetNode3d(string name);

    /// <summary>Finds a generator scene by index.</summary>
    Client.Runtime.Scene2d GetScene(int index);

    /// <summary>Finds a generator scene by name.</summary>
    Client.Runtime.Scene2d GetScene(string name);

    /// <summary>Finds a generator or scene camera by index.</summary>
    object GetCamera(int index);

    /// <summary>Finds a generator or scene camera by name.</summary>
    object GetCamera(string name);

    /// <summary>Finds a 2D camera by index.</summary>
    Client.Runtime.Camera2d GetCamera2d(int index);

    /// <summary>Finds a 2D camera by name.</summary>
    Client.Runtime.Camera2d GetCamera2d(string name);

    /// <summary>Finds a 3D camera by index.</summary>
    Client.Runtime.Camera3d GetCamera3d(int index);

    /// <summary>Finds a 3D camera by name.</summary>
    Client.Runtime.Camera3d GetCamera3d(string name);

    /// <summary>The loaded audio duration in milliseconds.</summary>
    double AudioDuration();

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
    Storyboard Generate();
}
