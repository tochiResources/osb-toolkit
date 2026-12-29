#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Vector2` base client.
/// </summary>
public abstract class Vector2
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Vector2` API client bound to the stateless native bridge.</summary>
    protected static Vector2API Api =>
        new Vector2API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Add two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Add two 2D vectors.</returns>
    public static Model.Vector2 Add(Model.Vector2 a, Model.Vector2 b) =>
        Add(new Vector2AddOptions { A = a, B = b });

    /// <summary>
    /// Add two 2D vectors.
    /// </summary>
    /// <param name="options">Add two 2D vectors.</param>
    /// <returns>Add two 2D vectors.</returns>
    public static Model.Vector2 Add(Vector2AddOptions options) => Api.Add(new Model.Vector2AddRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the distance between two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Return the distance between two 2D vectors.</returns>
    public static Model.Vector2 Distance(Model.Vector2 a, Model.Vector2 b) =>
        Distance(new Vector2DistanceOptions { A = a, B = b });

    /// <summary>
    /// Return the distance between two 2D vectors.
    /// </summary>
    /// <param name="options">Return the distance between two 2D vectors.</param>
    /// <returns>Return the distance between two 2D vectors.</returns>
    public static Model.Vector2 Distance(Vector2DistanceOptions options) => Api.Distance(new Model.Vector2DistanceRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Compute the dot product of two 2D vectors.</returns>
    public static Model.Vector2 Dot(Model.Vector2 a, Model.Vector2 b) =>
        Dot(new Vector2DotOptions { A = a, B = b });

    /// <summary>
    /// Compute the dot product of two 2D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 2D vectors.</param>
    /// <returns>Compute the dot product of two 2D vectors.</returns>
    public static Model.Vector2 Dot(Vector2DotOptions options) => Api.Dot(new Model.Vector2DotRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the length of a 2D vector.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return the length of a 2D vector.</returns>
    public static Model.Vector2 Length(Model.Vector2 value) =>
        Length(new Vector2LengthOptions { Value = value });

    /// <summary>
    /// Return the length of a 2D vector.
    /// </summary>
    /// <param name="options">Return the length of a 2D vector.</param>
    /// <returns>Return the length of a 2D vector.</returns>
    public static Model.Vector2 Length(Vector2LengthOptions options) => Api.Length(new Model.Vector2LengthRequest(value: options.Value)).Value;

    /// <summary>
    /// Return the squared length of a 2D vector.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return the squared length of a 2D vector.</returns>
    public static Model.Vector2 LengthSquared(Model.Vector2 value) =>
        LengthSquared(new Vector2LengthSquaredOptions { Value = value });

    /// <summary>
    /// Return the squared length of a 2D vector.
    /// </summary>
    /// <param name="options">Return the squared length of a 2D vector.</param>
    /// <returns>Return the squared length of a 2D vector.</returns>
    public static Model.Vector2 LengthSquared(Vector2LengthSquaredOptions options) => Api.LengthSquared(new Model.Vector2LengthSquaredRequest(value: options.Value)).Value;

    /// <summary>
    /// Linearly interpolate between two 2D vectors.
    /// </summary>
    /// <param name="a">The vector at `t = 0`.</param>
    /// <param name="b">The vector at `t = 1`.</param>
    /// <param name="t">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two 2D vectors.</returns>
    public static Model.Vector2 Lerp(Model.Vector2 a, Model.Vector2 b, double t) =>
        Lerp(new Vector2LerpOptions { A = a, B = b, T = t });

    /// <summary>
    /// Linearly interpolate between two 2D vectors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two 2D vectors.</param>
    /// <returns>Linearly interpolate between two 2D vectors.</returns>
    public static Model.Vector2 Lerp(Vector2LerpOptions options) => Api.Lerp(new Model.Vector2LerpRequest(a: options.A, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Return the component-wise maximum of two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Return the component-wise maximum of two 2D vectors.</returns>
    public static Model.Vector2 Max(Model.Vector2 a, Model.Vector2 b) =>
        Max(new Vector2MaxOptions { A = a, B = b });

    /// <summary>
    /// Return the component-wise maximum of two 2D vectors.
    /// </summary>
    /// <param name="options">Return the component-wise maximum of two 2D vectors.</param>
    /// <returns>Return the component-wise maximum of two 2D vectors.</returns>
    public static Model.Vector2 Max(Vector2MaxOptions options) => Api.Max(new Model.Vector2MaxRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the component-wise minimum of two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Return the component-wise minimum of two 2D vectors.</returns>
    public static Model.Vector2 Min(Model.Vector2 a, Model.Vector2 b) =>
        Min(new Vector2MinOptions { A = a, B = b });

    /// <summary>
    /// Return the component-wise minimum of two 2D vectors.
    /// </summary>
    /// <param name="options">Return the component-wise minimum of two 2D vectors.</param>
    /// <returns>Return the component-wise minimum of two 2D vectors.</returns>
    public static Model.Vector2 Min(Vector2MinOptions options) => Api.Min(new Model.Vector2MinRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Multiply two 2D vectors component-wise.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Multiply two 2D vectors component-wise.</returns>
    public static Model.Vector2 Multiply(Model.Vector2 a, Model.Vector2 b) =>
        Multiply(new Vector2MultiplyOptions { A = a, B = b });

    /// <summary>
    /// Multiply two 2D vectors component-wise.
    /// </summary>
    /// <param name="options">Multiply two 2D vectors component-wise.</param>
    /// <returns>Multiply two 2D vectors component-wise.</returns>
    public static Model.Vector2 Multiply(Vector2MultiplyOptions options) => Api.Multiply(new Model.Vector2MultiplyRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Negate a 2D vector.
    /// </summary>
    /// <param name="value">The vector to negate.</param>
    /// <returns>Negate a 2D vector.</returns>
    public static Model.Vector2 Negate(Model.Vector2 value) =>
        Negate(new Vector2NegateOptions { Value = value });

    /// <summary>
    /// Negate a 2D vector.
    /// </summary>
    /// <param name="options">Negate a 2D vector.</param>
    /// <returns>Negate a 2D vector.</returns>
    public static Model.Vector2 Negate(Vector2NegateOptions options) => Api.Negate(new Model.Vector2NegateRequest(value: options.Value)).Value;

    /// <summary>
    /// Normalize a 2D vector to unit length.
    /// </summary>
    /// <param name="value">The vector to normalize.</param>
    /// <returns>Normalize a 2D vector to unit length.</returns>
    public static Model.Vector2 Normalize(Model.Vector2 value) =>
        Normalize(new Vector2NormalizeOptions { Value = value });

    /// <summary>
    /// Normalize a 2D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 2D vector to unit length.</param>
    /// <returns>Normalize a 2D vector to unit length.</returns>
    public static Model.Vector2 Normalize(Vector2NormalizeOptions options) => Api.Normalize(new Model.Vector2NormalizeRequest(value: options.Value)).Value;

    /// <summary>
    /// Return a 2D vector rotated 90 degrees counter-clockwise.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return a 2D vector rotated 90 degrees counter-clockwise.</returns>
    public static Model.Vector2 Perpendicular(Model.Vector2 value) =>
        Perpendicular(new Vector2PerpendicularOptions { Value = value });

    /// <summary>
    /// Return a 2D vector rotated 90 degrees counter-clockwise.
    /// </summary>
    /// <param name="options">Return a 2D vector rotated 90 degrees counter-clockwise.</param>
    /// <returns>Return a 2D vector rotated 90 degrees counter-clockwise.</returns>
    public static Model.Vector2 Perpendicular(Vector2PerpendicularOptions options) => Api.Perpendicular(new Model.Vector2PerpendicularRequest(value: options.Value)).Value;

    /// <summary>
    /// Reflect a 2D vector about a normal.
    /// </summary>
    /// <param name="vector">The vector to reflect.</param>
    /// <param name="normal">The reflection normal.</param>
    /// <returns>Reflect a 2D vector about a normal.</returns>
    public static Model.Vector2 Reflect(Model.Vector2 vector, Model.Vector2 normal) =>
        Reflect(new Vector2ReflectOptions { Vector = vector, Normal = normal });

    /// <summary>
    /// Reflect a 2D vector about a normal.
    /// </summary>
    /// <param name="options">Reflect a 2D vector about a normal.</param>
    /// <returns>Reflect a 2D vector about a normal.</returns>
    public static Model.Vector2 Reflect(Vector2ReflectOptions options) => Api.Reflect(new Model.Vector2ReflectRequest(normal: options.Normal, vector: options.Vector)).Value;

    /// <summary>
    /// Scale a 2D vector by a scalar.
    /// </summary>
    /// <param name="value">The vector to scale.</param>
    /// <param name="factor">The scale factor.</param>
    /// <returns>Scale a 2D vector by a scalar.</returns>
    public static Model.Vector2 Scale(Model.Vector2 value, double factor) =>
        Scale(new Vector2ScaleOptions { Value = value, Factor = factor });

    /// <summary>
    /// Scale a 2D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 2D vector by a scalar.</param>
    /// <returns>Scale a 2D vector by a scalar.</returns>
    public static Model.Vector2 Scale(Vector2ScaleOptions options) => Api.Scale(new Model.Vector2ScaleRequest(factor: options.Factor, value: options.Value)).Value;

    /// <summary>
    /// Subtract two 2D vectors.
    /// </summary>
    /// <param name="a">The first 2D vector.</param>
    /// <param name="b">The second 2D vector.</param>
    /// <returns>Subtract two 2D vectors.</returns>
    public static Model.Vector2 Subtract(Model.Vector2 a, Model.Vector2 b) =>
        Subtract(new Vector2SubtractOptions { A = a, B = b });

    /// <summary>
    /// Subtract two 2D vectors.
    /// </summary>
    /// <param name="options">Subtract two 2D vectors.</param>
    /// <returns>Subtract two 2D vectors.</returns>
    public static Model.Vector2 Subtract(Vector2SubtractOptions options) => Api.Subtract(new Model.Vector2SubtractRequest(a: options.A, b: options.B)).Value;
}
