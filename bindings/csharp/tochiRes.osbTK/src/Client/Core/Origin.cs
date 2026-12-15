#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Origin` client.
/// </summary>
public sealed class Origin
{
    private readonly OriginAPI api;

    /// <summary>
    /// Creates a new `Origin` client.
    /// </summary>
    public Origin(OriginAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Origin` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Origin;

    /// <summary>
    /// The origin helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The origin helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// The origin helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The origin helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The origin helper result
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The origin helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The Origin.getOriginVector helper result
    /// </summary>
    /// <param name="options">An origin helper's typed input.</param>
    /// <returns>The Origin.getOriginVector helper result</returns>
    public object GetOriginVector(OriginHelperOptions options) => api.GetOriginVector(new Model.OriginHelperRequest(options.Anchor, options.Height, options.Origin, options.OriginOffset, options.Position, options.Rotation, options.Size, options.Width)).Value;

    /// <summary>
    /// The Origin.inScreenBounds helper result
    /// </summary>
    /// <param name="options">An origin helper's typed input.</param>
    /// <returns>The Origin.inScreenBounds helper result</returns>
    public object InScreenBounds(OriginHelperOptions options) => api.InScreenBounds(new Model.OriginHelperRequest(options.Anchor, options.Height, options.Origin, options.OriginOffset, options.Position, options.Rotation, options.Size, options.Width)).Value;

    /// <summary>
    /// The Origin.resolveAnchor helper result
    /// </summary>
    /// <param name="options">An origin helper's typed input.</param>
    /// <returns>The Origin.resolveAnchor helper result</returns>
    public object ResolveAnchor(OriginHelperOptions options) => api.ResolveAnchor(new Model.OriginHelperRequest(options.Anchor, options.Height, options.Origin, options.OriginOffset, options.Position, options.Rotation, options.Size, options.Width)).Value;

    /// <summary>
    /// The Origin.resolveAnchor3d helper result
    /// </summary>
    /// <param name="options">An origin helper's typed input.</param>
    /// <returns>The Origin.resolveAnchor3d helper result</returns>
    public object ResolveAnchor3d(OriginHelperOptions options) => api.ResolveAnchor3d(new Model.OriginHelperRequest(options.Anchor, options.Height, options.Origin, options.OriginOffset, options.Position, options.Rotation, options.Size, options.Width)).Value;
}
