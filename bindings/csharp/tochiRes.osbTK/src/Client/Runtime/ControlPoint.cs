#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The OsbClient `ControlPoint` client.
/// </summary>
public sealed class ControlPoint
{
    private readonly ControlPointAPI api;

    /// <summary>
    /// Creates a new `ControlPoint` client.
    /// </summary>
    public ControlPoint(ControlPointAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `ControlPoint` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is ControlPoint;

    /// <summary>
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(Model.ControlPoint ControlPoint) =>
        this.Bpm(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(ControlPointValueOptions options) => api.Bpm(new Model.ControlPointValueRequest(options.ControlPoint)).Value;

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(Model.ControlPoint ControlPoint) =>
        this.IsInherited(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(ControlPointValueOptions options) => api.IsInherited(new Model.ControlPointValueRequest(options.ControlPoint)).Value;
}
