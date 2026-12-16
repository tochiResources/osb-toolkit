#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `ControlPoint` base client.
/// </summary>
public abstract class ControlPoint
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `ControlPoint` API client bound to the stateless native bridge.</summary>
    protected static ControlPointAPI Api =>
        new ControlPointAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>The BPM for the control point</returns>
    public static double Bpm(Model.ControlPoint ControlPoint) =>
        Bpm(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return the control point's effective beats per minute.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>The BPM for the control point</returns>
    public static double Bpm(ControlPointValueOptions options) => Api.Bpm(new Model.ControlPointValueRequest(options.ControlPoint)).Value;

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="ControlPoint">The control point whose properties are queried.</param>
    /// <returns>Whether the control point is inherited</returns>
    public static bool IsInherited(Model.ControlPoint ControlPoint) =>
        IsInherited(new ControlPointValueOptions { ControlPoint = ControlPoint });

    /// <summary>
    /// Return whether the control point is inherited rather than a red timing point.
    /// </summary>
    /// <param name="options">A property query against a control point.</param>
    /// <returns>Whether the control point is inherited</returns>
    public static bool IsInherited(ControlPointValueOptions options) => Api.IsInherited(new Model.ControlPointValueRequest(options.ControlPoint)).Value;
}
