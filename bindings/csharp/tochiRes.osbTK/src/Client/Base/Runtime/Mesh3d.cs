#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Mesh3d` base client.
/// </summary>
public abstract class Mesh3d : IDisposable
{
    private readonly Mesh3dAPI api;

    /// <summary>
    /// Creates a new abstract `Mesh3d` base client.
    /// </summary>
    protected Mesh3d(Mesh3dAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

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
