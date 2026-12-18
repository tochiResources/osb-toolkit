#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Matrix4` base client.
/// </summary>
public abstract class Matrix4
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Matrix4` API client bound to the stateless native bridge.</summary>
    protected static Matrix4API Api =>
        new Matrix4API(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Compute the determinant of a 4x4 matrix.
    /// </summary>
    /// <param name="value">The input matrix.</param>
    /// <returns>Compute the determinant of a 4x4 matrix.</returns>
    public static double Determinant(Model.Matrix4 value) =>
        Determinant(new Matrix4DeterminantOptions { Value = value });

    /// <summary>
    /// Compute the determinant of a 4x4 matrix.
    /// </summary>
    /// <param name="options">Compute the determinant of a 4x4 matrix.</param>
    /// <returns>Compute the determinant of a 4x4 matrix.</returns>
    public static double Determinant(Matrix4DeterminantOptions options) => Api.Determinant(new Model.Matrix4DeterminantRequest(value: options.Value)).Value;

    /// <summary>
    /// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="x">The X rotation in radians.</param>
    /// <param name="y">The Y rotation in radians.</param>
    /// <param name="z">The Z rotation in radians.</param>
    /// <returns>Build a rotation matrix from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Matrix4 FromEuler(double x, double y, double z) =>
        FromEuler(new Matrix4FromEulerOptions { X = x, Y = y, Z = z });

    /// <summary>
    /// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix from intrinsic XYZ Euler angles (radians).</param>
    /// <returns>Build a rotation matrix from intrinsic XYZ Euler angles (radians).</returns>
    public static Model.Matrix4 FromEuler(Matrix4FromEulerOptions options) => Api.FromEuler(new Model.Matrix4FromEulerRequest(x: options.X, y: options.Y, z: options.Z)).Value;

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="quaternion">The quaternion to convert.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 FromQuaternion(Model.Quaternion quaternion) =>
        FromQuaternion(new Matrix4FromQuaternionOptions { Quaternion = quaternion });

    /// <summary>
    /// Convert a quaternion to a rotation matrix.
    /// </summary>
    /// <param name="options">Convert a quaternion to a rotation matrix.</param>
    /// <returns>Convert a quaternion to a rotation matrix.</returns>
    public static Model.Matrix4 FromQuaternion(Matrix4FromQuaternionOptions options) => Api.FromQuaternion(new Model.Matrix4FromQuaternionRequest(quaternion: options.Quaternion)).Value;

    /// <summary>
    /// Return the 4x4 identity matrix.
    /// </summary>
    /// <returns>Return the 4x4 identity matrix.</returns>
    public static Model.Matrix4 Identity() => Api.Identity(new { }).Value;

    /// <summary>
    /// Build a right-handed look-at view matrix.
    /// </summary>
    /// <param name="eye">The eye position.</param>
    /// <param name="target">The look-at target.</param>
    /// <param name="up">The up vector.</param>
    /// <returns>Build a right-handed look-at view matrix.</returns>
    public static Model.Matrix4 LookAt(Model.Vector3 eye, Model.Vector3 target, Model.Vector3 up) =>
        LookAt(new Matrix4LookAtOptions { Eye = eye, Target = target, Up = up });

    /// <summary>
    /// Build a right-handed look-at view matrix.
    /// </summary>
    /// <param name="options">Build a right-handed look-at view matrix.</param>
    /// <returns>Build a right-handed look-at view matrix.</returns>
    public static Model.Matrix4 LookAt(Matrix4LookAtOptions options) => Api.LookAt(new Model.Matrix4LookAtRequest(eye: options.Eye, target: options.Target, up: options.Up)).Value;

    /// <summary>
    /// Multiply two 4x4 matrices.
    /// </summary>
    /// <param name="a">The left matrix.</param>
    /// <param name="b">The right matrix.</param>
    /// <returns>Multiply two 4x4 matrices.</returns>
    public static Model.Matrix4 Multiply(Model.Matrix4 a, Model.Matrix4 b) =>
        Multiply(new Matrix4MultiplyOptions { A = a, B = b });

    /// <summary>
    /// Multiply two 4x4 matrices.
    /// </summary>
    /// <param name="options">Multiply two 4x4 matrices.</param>
    /// <returns>Multiply two 4x4 matrices.</returns>
    public static Model.Matrix4 Multiply(Matrix4MultiplyOptions options) => Api.Multiply(new Model.Matrix4MultiplyRequest(a: options.A, b: options.B)).Value;

    /// <summary>
    /// Build a right-handed orthographic projection matrix.
    /// </summary>
    /// <param name="left">The left clip plane.</param>
    /// <param name="right">The right clip plane.</param>
    /// <param name="bottom">The bottom clip plane.</param>
    /// <param name="top">The top clip plane.</param>
    /// <param name="near">The near clip distance.</param>
    /// <param name="far">The far clip distance.</param>
    /// <returns>Build a right-handed orthographic projection matrix.</returns>
    public static Model.Matrix4 Orthographic(double left, double right, double bottom, double top, double near, double far) =>
        Orthographic(new Matrix4OrthographicOptions { Left = left, Right = right, Bottom = bottom, Top = top, Near = near, Far = far });

    /// <summary>
    /// Build a right-handed orthographic projection matrix.
    /// </summary>
    /// <param name="options">Build a right-handed orthographic projection matrix.</param>
    /// <returns>Build a right-handed orthographic projection matrix.</returns>
    public static Model.Matrix4 Orthographic(Matrix4OrthographicOptions options) => Api.Orthographic(new Model.Matrix4OrthographicRequest(bottom: options.Bottom, far: options.Far, left: options.Left, near: options.Near, right: options.Right, top: options.Top)).Value;

    /// <summary>
    /// Build a right-handed perspective projection matrix.
    /// </summary>
    /// <param name="fovY">The vertical field of view in radians.</param>
    /// <param name="aspect">The aspect ratio (width / height).</param>
    /// <param name="near">The near clip distance.</param>
    /// <param name="far">The far clip distance.</param>
    /// <returns>Build a right-handed perspective projection matrix.</returns>
    public static Model.Matrix4 Perspective(double fovY, double aspect, double near, double far) =>
        Perspective(new Matrix4PerspectiveOptions { FovY = fovY, Aspect = aspect, Near = near, Far = far });

    /// <summary>
    /// Build a right-handed perspective projection matrix.
    /// </summary>
    /// <param name="options">Build a right-handed perspective projection matrix.</param>
    /// <returns>Build a right-handed perspective projection matrix.</returns>
    public static Model.Matrix4 Perspective(Matrix4PerspectiveOptions options) => Api.Perspective(new Model.Matrix4PerspectiveRequest(aspect: options.Aspect, far: options.Far, fovY: options.FovY, near: options.Near)).Value;

    /// <summary>
    /// Build a rotation matrix around the X axis (radians).
    /// </summary>
    /// <param name="angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the X axis (radians).</returns>
    public static Model.Matrix4 RotationX(double angle) =>
        RotationX(new Matrix4RotationXOptions { Angle = angle });

    /// <summary>
    /// Build a rotation matrix around the X axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the X axis (radians).</param>
    /// <returns>Build a rotation matrix around the X axis (radians).</returns>
    public static Model.Matrix4 RotationX(Matrix4RotationXOptions options) => Api.RotationX(new Model.Matrix4RotationXRequest(angle: options.Angle)).Value;

    /// <summary>
    /// Build a rotation matrix around the Y axis (radians).
    /// </summary>
    /// <param name="angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the Y axis (radians).</returns>
    public static Model.Matrix4 RotationY(double angle) =>
        RotationY(new Matrix4RotationYOptions { Angle = angle });

    /// <summary>
    /// Build a rotation matrix around the Y axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the Y axis (radians).</param>
    /// <returns>Build a rotation matrix around the Y axis (radians).</returns>
    public static Model.Matrix4 RotationY(Matrix4RotationYOptions options) => Api.RotationY(new Model.Matrix4RotationYRequest(angle: options.Angle)).Value;

    /// <summary>
    /// Build a rotation matrix around the Z axis (radians).
    /// </summary>
    /// <param name="angle">The rotation angle in radians.</param>
    /// <returns>Build a rotation matrix around the Z axis (radians).</returns>
    public static Model.Matrix4 RotationZ(double angle) =>
        RotationZ(new Matrix4RotationZOptions { Angle = angle });

    /// <summary>
    /// Build a rotation matrix around the Z axis (radians).
    /// </summary>
    /// <param name="options">Build a rotation matrix around the Z axis (radians).</param>
    /// <returns>Build a rotation matrix around the Z axis (radians).</returns>
    public static Model.Matrix4 RotationZ(Matrix4RotationZOptions options) => Api.RotationZ(new Model.Matrix4RotationZRequest(angle: options.Angle)).Value;

    /// <summary>
    /// Build a scale matrix.
    /// </summary>
    /// <param name="scale">The per-axis scale.</param>
    /// <returns>Build a scale matrix.</returns>
    public static Model.Matrix4 Scale(Model.Vector3 scale) =>
        Scale(new Matrix4ScaleOptions { Scale = scale });

    /// <summary>
    /// Build a scale matrix.
    /// </summary>
    /// <param name="options">Build a scale matrix.</param>
    /// <returns>Build a scale matrix.</returns>
    public static Model.Matrix4 Scale(Matrix4ScaleOptions options) => Api.Scale(new Model.Matrix4ScaleRequest(scale: options.Scale)).Value;

    /// <summary>
    /// Project a 3D point through a 4x4 matrix.
    /// </summary>
    /// <param name="matrix">The transform matrix.</param>
    /// <param name="point">The point to transform.</param>
    /// <returns>Project a 3D point through a 4x4 matrix.</returns>
    public static Model.Vector3 TransformPoint(Model.Matrix4 matrix, Model.Vector3 point) =>
        TransformPoint(new Matrix4TransformPointOptions { Matrix = matrix, Point = point });

    /// <summary>
    /// Project a 3D point through a 4x4 matrix.
    /// </summary>
    /// <param name="options">Project a 3D point through a 4x4 matrix.</param>
    /// <returns>Project a 3D point through a 4x4 matrix.</returns>
    public static Model.Vector3 TransformPoint(Matrix4TransformPointOptions options) => Api.TransformPoint(new Model.Matrix4TransformPointRequest(matrix: options.Matrix, point: options.Point)).Value;

    /// <summary>
    /// Transform a 4D vector by a 4x4 matrix.
    /// </summary>
    /// <param name="matrix">The transform matrix.</param>
    /// <param name="vector">The vector to transform.</param>
    /// <returns>Transform a 4D vector by a 4x4 matrix.</returns>
    public static Model.Vector4 TransformVector(Model.Matrix4 matrix, Model.Vector4 vector) =>
        TransformVector(new Matrix4TransformVectorOptions { Matrix = matrix, Vector = vector });

    /// <summary>
    /// Transform a 4D vector by a 4x4 matrix.
    /// </summary>
    /// <param name="options">Transform a 4D vector by a 4x4 matrix.</param>
    /// <returns>Transform a 4D vector by a 4x4 matrix.</returns>
    public static Model.Vector4 TransformVector(Matrix4TransformVectorOptions options) => Api.TransformVector(new Model.Matrix4TransformVectorRequest(matrix: options.Matrix, vector: options.Vector)).Value;

    /// <summary>
    /// Build a translation matrix.
    /// </summary>
    /// <param name="translation">The translation vector.</param>
    /// <returns>Build a translation matrix.</returns>
    public static Model.Matrix4 Translation(Model.Vector3 translation) =>
        Translation(new Matrix4TranslationOptions { Translation = translation });

    /// <summary>
    /// Build a translation matrix.
    /// </summary>
    /// <param name="options">Build a translation matrix.</param>
    /// <returns>Build a translation matrix.</returns>
    public static Model.Matrix4 Translation(Matrix4TranslationOptions options) => Api.Translation(new Model.Matrix4TranslationRequest(translation: options.Translation)).Value;

    /// <summary>
    /// Transpose a 4x4 matrix.
    /// </summary>
    /// <param name="value">The matrix to transpose.</param>
    /// <returns>Transpose a 4x4 matrix.</returns>
    public static Model.Matrix4 Transpose(Model.Matrix4 value) =>
        Transpose(new Matrix4TransposeOptions { Value = value });

    /// <summary>
    /// Transpose a 4x4 matrix.
    /// </summary>
    /// <param name="options">Transpose a 4x4 matrix.</param>
    /// <returns>Transpose a 4x4 matrix.</returns>
    public static Model.Matrix4 Transpose(Matrix4TransposeOptions options) => Api.Transpose(new Model.Matrix4TransposeRequest(value: options.Value)).Value;
}
