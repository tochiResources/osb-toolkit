#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Mesh3d` client.
/// </summary>
public sealed class Mesh3d
{
    private readonly Mesh3dAPI api;

    /// <summary>
    /// Creates a new `Mesh3d` client.
    /// </summary>
    public Mesh3d(Mesh3dAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Mesh3d` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Mesh3d;

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create() =>
        this.Create(new Mesh3dCreateOptions {  });

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create(string Name) =>
        this.Create(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    /// </summary>
    /// <param name="options">Create a 3D mesh node with optional name, texture, origin and bitmap size.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create(Mesh3dCreateOptions options) => api.Create(new Model.Mesh3dCreateRequest(options.Name));
}
