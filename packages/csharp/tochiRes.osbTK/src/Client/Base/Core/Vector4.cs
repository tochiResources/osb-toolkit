#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Vector4` base client.
/// </summary>
public abstract class Vector4
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Vector4` API client bound to the stateless native bridge.</summary>
    protected static Vector4API Api =>
        new Vector4API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Add two 4D vectors.
    /// </summary>
    /// <param name="a">The first 4D vector.</param>
    /// <param name="b">The second 4D vector.</param>
    /// <returns>Add two 4D vectors.</returns>
    public static Model.Vector4 Add(Model.Vector4 a, Model.Vector4 b) =>
        Add(new Vector4AddOptions { A = a, B = b });

    /// <summary>
    /// Add two 4D vectors.
    /// </summary>
    /// <param name="options">Add two 4D vectors.</param>
    /// <returns>Add two 4D vectors.</returns>
    public static Model.Vector4 Add(Vector4AddOptions options) => Api.Add(new Model.Vector4AddRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Compute the dot product of two 4D vectors.
    /// </summary>
    /// <param name="a">The first 4D vector.</param>
    /// <param name="b">The second 4D vector.</param>
    /// <returns>Compute the dot product of two 4D vectors.</returns>
    public static Model.Vector4 Dot(Model.Vector4 a, Model.Vector4 b) =>
        Dot(new Vector4DotOptions { A = a, B = b });

    /// <summary>
    /// Compute the dot product of two 4D vectors.
    /// </summary>
    /// <param name="options">Compute the dot product of two 4D vectors.</param>
    /// <returns>Compute the dot product of two 4D vectors.</returns>
    public static Model.Vector4 Dot(Vector4DotOptions options) => Api.Dot(new Model.Vector4DotRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Return the length of a 4D vector.
    /// </summary>
    /// <param name="value">The input vector.</param>
    /// <returns>Return the length of a 4D vector.</returns>
    public static Model.Vector4 Length(Model.Vector4 value) =>
        Length(new Vector4LengthOptions { Value = value });

    /// <summary>
    /// Return the length of a 4D vector.
    /// </summary>
    /// <param name="options">Return the length of a 4D vector.</param>
    /// <returns>Return the length of a 4D vector.</returns>
    public static Model.Vector4 Length(Vector4LengthOptions options) => Api.Length(new Model.Vector4LengthRequest(value: options.Value)).Value;

    /// <summary>
    /// Normalize a 4D vector to unit length.
    /// </summary>
    /// <param name="value">The vector to normalize.</param>
    /// <returns>Normalize a 4D vector to unit length.</returns>
    public static Model.Vector4 Normalize(Model.Vector4 value) =>
        Normalize(new Vector4NormalizeOptions { Value = value });

    /// <summary>
    /// Normalize a 4D vector to unit length.
    /// </summary>
    /// <param name="options">Normalize a 4D vector to unit length.</param>
    /// <returns>Normalize a 4D vector to unit length.</returns>
    public static Model.Vector4 Normalize(Vector4NormalizeOptions options) => Api.Normalize(new Model.Vector4NormalizeRequest(value: options.Value)).Value;

    /// <summary>
    /// Scale a 4D vector by a scalar.
    /// </summary>
    /// <param name="value">The vector to scale.</param>
    /// <param name="factor">The scale factor.</param>
    /// <returns>Scale a 4D vector by a scalar.</returns>
    public static Model.Vector4 Scale(Model.Vector4 value, double factor) =>
        Scale(new Vector4ScaleOptions { Value = value, Factor = factor });

    /// <summary>
    /// Scale a 4D vector by a scalar.
    /// </summary>
    /// <param name="options">Scale a 4D vector by a scalar.</param>
    /// <returns>Scale a 4D vector by a scalar.</returns>
    public static Model.Vector4 Scale(Vector4ScaleOptions options) => Api.Scale(new Model.Vector4ScaleRequest(factor: options.Factor, value: options.Value)).Value;

    /// <summary>
    /// Subtract two 4D vectors.
    /// </summary>
    /// <param name="a">The first 4D vector.</param>
    /// <param name="b">The second 4D vector.</param>
    /// <returns>Subtract two 4D vectors.</returns>
    public static Model.Vector4 Subtract(Model.Vector4 a, Model.Vector4 b) =>
        Subtract(new Vector4SubtractOptions { A = a, B = b });

    /// <summary>
    /// Subtract two 4D vectors.
    /// </summary>
    /// <param name="options">Subtract two 4D vectors.</param>
    /// <returns>Subtract two 4D vectors.</returns>
    public static Model.Vector4 Subtract(Vector4SubtractOptions options) => Api.Subtract(new Model.Vector4SubtractRequest(a: options.A, b: options.B)).Value;
}
