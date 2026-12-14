#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `Mesh3d` client.
/// </summary>
public sealed class Mesh3d
{
    private readonly Mesh3dAPI api;

    public Mesh3d(Mesh3dAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Mesh3d;

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create() =>
        this.Create(new Mesh3dCreateOptions {  });

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <param name="Name">A label for debugging.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create(string Name) =>
        this.Create(new Mesh3dCreateOptions { Name = Name });

    /// <summary>
    /// A `Mesh3d.create` request.
    /// </summary>
    /// <param name="options">A `Mesh3d.create` request.</param>
    /// <returns>A new 3D mesh node</returns>
    public Model.Node3dInput Create(Mesh3dCreateOptions options) => api.Create(new Model.Mesh3dCreateRequest(options.Name));
}
