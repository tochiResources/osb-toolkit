#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Runtime;

/// <summary>
/// The clean `ControlPoint` client.
/// </summary>
public sealed class ControlPoint
{
    private readonly ControlPointAPI api;

    public ControlPoint(ControlPointAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is ControlPoint;

    /// <summary>
    /// A `ControlPoint.*` value query.
    /// </summary>
    /// <param name="ControlPoint">The control point value.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(Model.ControlPoint ControlPoint) =>
        this.Bpm(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// A `ControlPoint.*` value query.
    /// </summary>
    /// <param name="options">A `ControlPoint.*` value query.</param>
    /// <returns>The BPM for the control point</returns>
    public double Bpm(ControlPointValueOptions options) => api.Bpm(new Model.ControlPointValueRequest(options.ControlPoint)).Value;

    /// <summary>
    /// A `ControlPoint.*` value query.
    /// </summary>
    /// <param name="ControlPoint">The control point value.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(Model.ControlPoint ControlPoint) =>
        this.IsInherited(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// A `ControlPoint.*` value query.
    /// </summary>
    /// <param name="options">A `ControlPoint.*` value query.</param>
    /// <returns>Whether the control point is inherited</returns>
    public bool IsInherited(ControlPointValueOptions options) => api.IsInherited(new Model.ControlPointValueRequest(options.ControlPoint)).Value;
}
