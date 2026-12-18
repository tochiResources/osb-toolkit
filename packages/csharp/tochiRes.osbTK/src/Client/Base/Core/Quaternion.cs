#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Quaternion` base client.
/// </summary>
public abstract class Quaternion
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Quaternion` API client bound to the stateless native bridge.</summary>
    protected static QuaternionAPI Api =>
        new QuaternionAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Return the conjugate of a quaternion.
    /// </summary>
    /// <param name="quaternion">The input quaternion.</param>
    /// <returns>Return the conjugate of a quaternion.</returns>
    public static Model.Quaternion Conjugate(Model.Quaternion quaternion) =>
        Conjugate(new QuaternionConjugateOptions { Quaternion = quaternion });

    /// <summary>
    /// Return the conjugate of a quaternion.
    /// </summary>
    /// <param name="options">Return the conjugate of a quaternion.</param>
    /// <returns>Return the conjugate of a quaternion.</returns>
    public static Model.Quaternion Conjugate(QuaternionConjugateOptions options) => Api.Conjugate(new Model.QuaternionConjugateRequest(quaternion: options.Quaternion)).Value;

    /// <summary>
    /// Compute the dot product of two quaternions.
    /// </summary>
    /// <param name="a">The first quaternion.</param>
    /// <param name="b">The second quaternion.</param>
    /// <returns>Compute the dot product of two quaternions.</returns>
    public static double Dot(Model.Quaternion a, Model.Quaternion b) =>
        Dot(new QuaternionDotOptions { A = a, B = b });

    /// <summary>
    /// Compute the dot product of two quaternions.
    /// </summary>
    /// <param name="options">Compute the dot product of two quaternions.</param>
    /// <returns>Compute the dot product of two quaternions.</returns>
    public static double Dot(QuaternionDotOptions options) => Api.Dot(new Model.QuaternionDotRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Build a quaternion from an axis and an angle (radians).
    /// </summary>
    /// <param name="axis">The rotation axis.</param>
    /// <param name="angle">The rotation angle in radians.</param>
    /// <returns>Build a quaternion from an axis and an angle (radians).</returns>
    public static Model.Quaternion FromAxisAngle(Model.Vector3 axis, double angle) =>
        FromAxisAngle(new QuaternionFromAxisAngleOptions { Axis = axis, Angle = angle });

    /// <summary>
    /// Build a quaternion from an axis and an angle (radians).
    /// </summary>
    /// <param name="options">Build a quaternion from an axis and an angle (radians).</param>
    /// <returns>Build a quaternion from an axis and an angle (radians).</returns>
    public static Model.Quaternion FromAxisAngle(QuaternionFromAxisAngleOptions options) => Api.FromAxisAngle(new Model.QuaternionFromAxisAngleRequest(angle: options.Angle, axis: options.Axis)).Value;

    /// <summary>
    /// Build a quaternion from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="x">The X rotation in radians.</param>
    /// <param name="y">The Y rotation in radians.</param>
    /// <param name="z">The Z rotation in radians.</param>
    /// <returns>Build a quaternion from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Quaternion FromEuler(double x, double y, double z) =>
        FromEuler(new QuaternionFromEulerOptions { X = x, Y = y, Z = z });

    /// <summary>
    /// Build a quaternion from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="options">Build a quaternion from intrinsic XYZ Euler angles (radians).</param>
    /// <returns>Build a quaternion from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Quaternion FromEuler(QuaternionFromEulerOptions options) => Api.FromEuler(new Model.QuaternionFromEulerRequest(x: options.X, y: options.Y, z: options.Z)).Value;

    /// <summary>
    /// Return the identity quaternion.
    /// </summary>
    /// <returns>Return the identity quaternion.</returns>
    public static Model.Quaternion Identity() => Api.Identity(new { }).Value;

    /// <summary>
    /// Return the length of a quaternion.
    /// </summary>
    /// <param name="quaternion">The input quaternion.</param>
    /// <returns>Return the length of a quaternion.</returns>
    public static double Length(Model.Quaternion quaternion) =>
        Length(new QuaternionLengthOptions { Quaternion = quaternion });

    /// <summary>
    /// Return the length of a quaternion.
    /// </summary>
    /// <param name="options">Return the length of a quaternion.</param>
    /// <returns>Return the length of a quaternion.</returns>
    public static double Length(QuaternionLengthOptions options) => Api.Length(new Model.QuaternionLengthRequest(quaternion: options.Quaternion)).Value;

    /// <summary>
    /// Multiply two quaternions.
    /// </summary>
    /// <param name="a">The left quaternion.</param>
    /// <param name="b">The right quaternion.</param>
    /// <returns>Multiply two quaternions.</returns>
    public static Model.Quaternion Multiply(Model.Quaternion a, Model.Quaternion b) =>
        Multiply(new QuaternionMultiplyOptions { A = a, B = b });

    /// <summary>
    /// Multiply two quaternions.
    /// </summary>
    /// <param name="options">Multiply two quaternions.</param>
    /// <returns>Multiply two quaternions.</returns>
    public static Model.Quaternion Multiply(QuaternionMultiplyOptions options) => Api.Multiply(new Model.QuaternionMultiplyRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Normalize a quaternion to unit length.
    /// </summary>
    /// <param name="quaternion">The quaternion to normalize.</param>
    /// <returns>Normalize a quaternion to unit length.</returns>
    public static Model.Quaternion Normalize(Model.Quaternion quaternion) =>
        Normalize(new QuaternionNormalizeOptions { Quaternion = quaternion });

    /// <summary>
    /// Normalize a quaternion to unit length.
    /// </summary>
    /// <param name="options">Normalize a quaternion to unit length.</param>
    /// <returns>Normalize a quaternion to unit length.</returns>
    public static Model.Quaternion Normalize(QuaternionNormalizeOptions options) => Api.Normalize(new Model.QuaternionNormalizeRequest(quaternion: options.Quaternion)).Value;

    /// <summary>
    /// Rotate a 3D vector by a quaternion.
    /// </summary>
    /// <param name="quaternion">The rotation quaternion.</param>
    /// <param name="vector">The vector to rotate.</param>
    /// <returns>Rotate a 3D vector by a quaternion.</returns>
    public static Model.Vector3 RotateVector(Model.Quaternion quaternion, Model.Vector3 vector) =>
        RotateVector(new QuaternionRotateVectorOptions { Quaternion = quaternion, Vector = vector });

    /// <summary>
    /// Rotate a 3D vector by a quaternion.
    /// </summary>
    /// <param name="options">Rotate a 3D vector by a quaternion.</param>
    /// <returns>Rotate a 3D vector by a quaternion.</returns>
    public static Model.Vector3 RotateVector(QuaternionRotateVectorOptions options) => Api.RotateVector(new Model.QuaternionRotateVectorRequest(quaternion: options.Quaternion, vector: options.Vector)).Value;

    /// <summary>
    /// Spherically interpolate between two quaternions.
    /// </summary>
    /// <param name="a">The quaternion at `t = 0`.</param>
    /// <param name="b">The quaternion at `t = 1`.</param>
    /// <param name="t">The interpolation factor.</param>
    /// <returns>Spherically interpolate between two quaternions.</returns>
    public static Model.Quaternion Slerp(Model.Quaternion a, Model.Quaternion b, double t) =>
        Slerp(new QuaternionSlerpOptions { A = a, B = b, T = t });

    /// <summary>
    /// Spherically interpolate between two quaternions.
    /// </summary>
    /// <param name="options">Spherically interpolate between two quaternions.</param>
    /// <returns>Spherically interpolate between two quaternions.</returns>
    public static Model.Quaternion Slerp(QuaternionSlerpOptions options) => Api.Slerp(new Model.QuaternionSlerpRequest(a: options.A, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="quaternion">The quaternion to convert.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 ToMatrix(Model.Quaternion quaternion) =>
        ToMatrix(new QuaternionToMatrixOptions { Quaternion = quaternion });

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="options">Convert a quaternion to a rotation matrix.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 ToMatrix(QuaternionToMatrixOptions options) => Api.ToMatrix(new Model.QuaternionToMatrixRequest(quaternion: options.Quaternion)).Value;
}
