#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Runtime;

/// <summary>
/// The abstract OsbClient `Helpers` base client.
/// </summary>
public abstract class Helpers : IDisposable
{
    private readonly HelpersAPI api;

    /// <summary>
    /// Creates a new abstract `Helpers` base client.
    /// </summary>
    protected Helpers(HelpersAPI api)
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
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Commands(string Name) =>
        this.Commands(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Commands(string Name, object Input) =>
        this.Commands(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Commands(HelperOptions options) => api.Commands(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public object Keyframes(string Name) =>
        this.Keyframes(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public object Keyframes(string Name, object Input) =>
        this.Keyframes(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public object Keyframes(HelperOptions options) => api.Keyframes(new Model.HelperRequest(options.Input, options.Name)).Value;
}
