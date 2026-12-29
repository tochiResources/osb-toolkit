#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Vector3` base client.
/// </summary>
public abstract class Vector3
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Vector3` API client bound to the stateless native bridge.</summary>
    protected static Vector3API Api =>
        new Vector3API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Add two 3D vectors.
    /// </summary>
    /// <param name="a">The first 3D vector.</param>
    /// <param name="b">The second 3D vector.</param>
    /// <returns>Add two 3D vectors.</returns>
    public static Model.Vector3 Add(Model.Vector3 a, Model.Vector3 b) =>
        Add(new Vector3AddOptions { A = a, B = b });

    /// <summary>
    /// Add two 3D vectors.
    /// </summary>
    /// <param name="options">Add two 3D vectors.</param>
    /// <returns>Add two 3D vectors.</returns>
    public static Model.Vector3 Add(Vector3AddOptions options) => Api.Add(new Model.Vector3AddRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Compute the cross product of two 3D vectors.
    /// </summary>
    /// <param name="a">The first 3D vector.</param>
    /// <param name="b">The second 3D vector.</param>
    /// <returns>Compute the cross product of two 3D vectors.</returns>
    public static Model.Vector3 Cross(Model.Vector3 a, Model.Vector3 b) =>
        Cross(new Vector3CrossOptions { A = a, B = b });

    /// <summary>
    /// Compute the cross product of two 3D vectors.
    /// </summary>
    /// <param name="options">Compute the cross product of two 3D vectors.</param>
    /// <returns>Compute the cross product of two 3D vectors.</returns>
    public static Model.Vector3 Cross(Vector3CrossOptions options) => Api.Cross(new Model.Vector3CrossRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 3D vectors.
    /// </summary>
    /// <param name="a">The first 3D vector.</param>
    /// <param name="b">The second 3D vector.</param>
    /// <returns>Compute the dot product of two 3D vectors.</returns>
    public static Model.Vector3 Dot(Model.Vector3 a, Model.Vector3 b) =>
        Dot(new Vector3DotOptions { A = a, B = b });

    /// <summary>
    /// Compute the dot product of two 3D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 3D vectors.</param>
    /// <returns>Compute the dot product of two 3D vectors.</returns>
    public static Model.Vector3 Dot(Vector3DotOptions options) => Api.Dot(new Model.Vector3DotRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the length of a 3D vector.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return the length of a 3D vector.</returns>
    public static Model.Vector3 Length(Model.Vector3 value) =>
        Length(new Vector3LengthOptions { Value = value });

    /// <summary>
    /// Return the length of a 3D vector.
    /// </summary>
    /// <param name="options">Return the length of a 3D vector.</param>
    /// <returns>Return the length of a 3D vector.</returns>
    public static Model.Vector3 Length(Vector3LengthOptions options) => Api.Length(new Model.Vector3LengthRequest(value: options.Value)).Value;

    /// <summary>
    /// Linearly interpolate between two 3D vectors.
    /// </summary>
    /// <param name="a">The vector at `t = 0`.</param>
    /// <param name="b">The vector at `t = 1`.</param>
    /// <param name="t">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two 3D vectors.</returns>
    public static Model.Vector3 Lerp(Model.Vector3 a, Model.Vector3 b, double t) =>
        Lerp(new Vector3LerpOptions { A = a, B = b, T = t });

    /// <summary>
    /// Linearly interpolate between two 3D vectors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two 3D vectors.</param>
    /// <returns>Linearly interpolate between two 3D vectors.</returns>
    public static Model.Vector3 Lerp(Vector3LerpOptions options) => Api.Lerp(new Model.Vector3LerpRequest(a: options.A, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Multiply two 3D vectors component-wise.
    /// </summary>
    /// <param name="a">The first 3D vector.</param>
    /// <param name="b">The second 3D vector.</param>
    /// <returns>Multiply two 3D vectors component-wise.</returns>
    public static Model.Vector3 Multiply(Model.Vector3 a, Model.Vector3 b) =>
        Multiply(new Vector3MultiplyOptions { A = a, B = b });

    /// <summary>
    /// Multiply two 3D vectors component-wise.
    /// </summary>
    /// <param name="options">Multiply two 3D vectors component-wise.</param>
    /// <returns>Multiply two 3D vectors component-wise.</returns>
    public static Model.Vector3 Multiply(Vector3MultiplyOptions options) => Api.Multiply(new Model.Vector3MultiplyRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Negate a 3D vector.
    /// </summary>
    /// <param name="value">The vector to negate.</param>
    /// <returns>Negate a 3D vector.</returns>
    public static Model.Vector3 Negate(Model.Vector3 value) =>
        Negate(new Vector3NegateOptions { Value = value });

    /// <summary>
    /// Negate a 3D vector.
    /// </summary>
    /// <param name="options">Negate a 3D vector.</param>
    /// <returns>Negate a 3D vector.</returns>
    public static Model.Vector3 Negate(Vector3NegateOptions options) => Api.Negate(new Model.Vector3NegateRequest(value: options.Value)).Value;

    /// <summary>
    /// Normalize a 3D vector to unit length.
    /// </summary>
    /// <param name="value">The vector to normalize.</param>
    /// <returns>Normalize a 3D vector to unit length.</returns>
    public static Model.Vector3 Normalize(Model.Vector3 value) =>
        Normalize(new Vector3NormalizeOptions { Value = value });

    /// <summary>
    /// Normalize a 3D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 3D vector to unit length.</param>
    /// <returns>Normalize a 3D vector to unit length.</returns>
    public static Model.Vector3 Normalize(Vector3NormalizeOptions options) => Api.Normalize(new Model.Vector3NormalizeRequest(value: options.Value)).Value;

    /// <summary>
    /// Scale a 3D vector by a scalar.
    /// </summary>
    /// <param name="value">The vector to scale.</param>
    /// <param name="factor">The scale factor.</param>
    /// <returns>Scale a 3D vector by a scalar.</returns>
    public static Model.Vector3 Scale(Model.Vector3 value, double factor) =>
        Scale(new Vector3ScaleOptions { Value = value, Factor = factor });

    /// <summary>
    /// Scale a 3D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 3D vector by a scalar.</param>
    /// <returns>Scale a 3D vector by a scalar.</returns>
    public static Model.Vector3 Scale(Vector3ScaleOptions options) => Api.Scale(new Model.Vector3ScaleRequest(factor: options.Factor, value: options.Value)).Value;

    /// <summary>
    /// Subtract two 3D vectors.
    /// </summary>
    /// <param name="a">The first 3D vector.</param>
    /// <param name="b">The second 3D vector.</param>
    /// <returns>Subtract two 3D vectors.</returns>
    public static Model.Vector3 Subtract(Model.Vector3 a, Model.Vector3 b) =>
        Subtract(new Vector3SubtractOptions { A = a, B = b });

    /// <summary>
    /// Subtract two 3D vectors.
    /// </summary>
    /// <param name="options">Subtract two 3D vectors.</param>
    /// <returns>Subtract two 3D vectors.</returns>
    public static Model.Vector3 Subtract(Vector3SubtractOptions options) => Api.Subtract(new Model.Vector3SubtractRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the XY components of a 3D vector.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return the XY components of a 3D vector.</returns>
    public static Model.Vector3 Xy(Model.Vector3 value) =>
        Xy(new Vector3XyOptions { Value = value });

    /// <summary>
    /// Return the XY components of a 3D vector.
    /// </summary>
    /// <param name="options">Return the XY components of a 3D vector.</param>
    /// <returns>Return the XY components of a 3D vector.</returns>
    public static Model.Vector3 Xy(Vector3XyOptions options) => Api.Xy(new Model.Vector3XyRequest(value: options.Value)).Value;
}
