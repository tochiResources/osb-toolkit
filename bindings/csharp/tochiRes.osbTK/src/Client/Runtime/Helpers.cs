#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `Helpers` client.
/// </summary>
public sealed class Helpers
{
    private readonly HelpersAPI api;

    /// <summary>
    /// Creates a new `Helpers` client.
    /// </summary>
    public Helpers(HelpersAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Helpers` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Helpers;

    /// <summary>
    /// The shared motion-graphics helper's result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The shared motion-graphics helper's result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// The shared motion-graphics helper's result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The shared motion-graphics helper's result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The shared motion-graphics helper's result
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The shared motion-graphics helper's result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The helper's result (a command list or scalar)
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The helper's result (a command list or scalar)</returns>
    public object Commands(string Name) =>
        this.Commands(new HelperOptions { Name = Name });

    /// <summary>
    /// The helper's result (a command list or scalar)
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The helper's result (a command list or scalar)</returns>
    public object Commands(string Name, object Input) =>
        this.Commands(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The helper's result (a command list or scalar)
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The helper's result (a command list or scalar)</returns>
    public object Commands(HelperOptions options) => api.Commands(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The helper's result (a keyframe channel or vectors)
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The helper's result (a keyframe channel or vectors)</returns>
    public object Keyframes(string Name) =>
        this.Keyframes(new HelperOptions { Name = Name });

    /// <summary>
    /// The helper's result (a keyframe channel or vectors)
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The helper's result (a keyframe channel or vectors)</returns>
    public object Keyframes(string Name, object Input) =>
        this.Keyframes(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The helper's result (a keyframe channel or vectors)
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The helper's result (a keyframe channel or vectors)</returns>
    public object Keyframes(HelperOptions options) => api.Keyframes(new Model.HelperRequest(options.Input, options.Name)).Value;
}
