using System;

namespace tochiRes.osbTK.Model;

/// <summary>
/// Convenience factories for typed sprite/group command endpoint values.
/// </summary>
public partial class CommandValue
{
    /// <summary>Creates a scalar command value.</summary>
    public static CommandValue FromScalar(double value) =>
        new(new BakedValueOneOf(BakedValueOneOf.KindEnum.Scalar, value));

    /// <summary>Creates a 2D vector command value.</summary>
    public static CommandValue FromVector2(Vector2 value) =>
        new(new BakedValueOneOf1(BakedValueOneOf1.KindEnum.Vector2, value));

    /// <summary>Creates a color command value.</summary>
    public static CommandValue FromColor(Color4 value) =>
        new(new CommandValueOneOf(CommandValueOneOf.KindEnum.Color, value));

    /// <summary>Creates a parameter command value.</summary>
    public static CommandValue FromParameter(ParameterValue value) =>
        new(new CommandValueOneOf1(CommandValueOneOf1.KindEnum.Parameter, value));

    /// <summary>Creates an absent command value.</summary>
    public static CommandValue None() =>
        new(new CommandValueOneOf2(CommandValueOneOf2.KindEnum.None));

    /// <summary>Converts a scalar into a command value.</summary>
    public static implicit operator CommandValue(double value) => FromScalar(value);

    /// <summary>Converts a 2D vector into a command value.</summary>
    public static implicit operator CommandValue(Vector2 value) => FromVector2(value);

    /// <summary>Converts a color into a command value.</summary>
    public static implicit operator CommandValue(Color4 value) => FromColor(value);
}
