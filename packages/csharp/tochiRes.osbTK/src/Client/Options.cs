#nullable disable
using System;
using System.Collections.Generic;
using tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client;

/// <summary>
/// Update a 2D animation sprite's state, flags and texture.
/// </summary>
public sealed class Animation2dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions.
    /// </summary>
    public Animation2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Animation2dConfigureOptions with positional values.
    /// </summary>
    public Animation2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
    }
}

/// <summary>
/// Update a 3D animation sprite's state, flags and texture.
/// </summary>
public sealed class Animation3dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions.
    /// </summary>
    public Animation3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color)
    {
        this.Additive = Additive;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Animation3dConfigureOptions with positional values.
    /// </summary>
    public Animation3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, double? ZDepth)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// An easing evaluation request.
/// </summary>
public sealed class ApplyEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of ApplyEasingOptions.
    /// </summary>
    public ApplyEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of ApplyEasingOptions with positional values.
    /// </summary>
    public ApplyEasingOptions(OsbEasing Easing, double T)
    {
        this.Easing = Easing;
        this.T = T;
    }
}

/// <summary>
/// A circular-arc sampling request.
/// </summary>
public sealed class ArcOptions
{
    /// <summary>
    /// The arc centre.
    /// </summary>
    public Vector2 Center { get; set; }

    /// <summary>
    /// The number of points (default `64`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The radius.
    /// </summary>
    public double Radius { get; set; }

    /// <summary>
    /// The start angle in degrees.
    /// </summary>
    public double StartAngle { get; set; }

    /// <summary>
    /// The sweep angle in degrees.
    /// </summary>
    public double SweepAngle { get; set; }

    /// <summary>
    /// Initializes a new instance of ArcOptions.
    /// </summary>
    public ArcOptions() { }

    /// <summary>
    /// Initializes a new instance of ArcOptions with positional values.
    /// </summary>
    public ArcOptions(Vector2 Center, double Radius, double StartAngle, double SweepAngle)
    {
        this.Center = Center;
        this.Radius = Radius;
        this.StartAngle = StartAngle;
        this.SweepAngle = SweepAngle;
    }

    /// <summary>
    /// Initializes a new instance of ArcOptions with positional values.
    /// </summary>
    public ArcOptions(Vector2 Center, double Radius, double StartAngle, double SweepAngle, int? Count)
    {
        this.Center = Center;
        this.Radius = Radius;
        this.StartAngle = StartAngle;
        this.SweepAngle = SweepAngle;
        this.Count = Count;
    }
}

/// <summary>
/// A sprite-atlas packing request.
/// </summary>
public sealed class AtlasOptions
{
    /// <summary>
    /// The maximum atlas width in pixels.
    /// </summary>
    public int MaxWidth { get; set; }

    /// <summary>
    /// The atlas output path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The padding between frames in pixels (default `0`).
    /// </summary>
    public int? Padding { get; set; }

    /// <summary>
    /// The frame image paths.
    /// </summary>
    public List<string> Paths { get; set; }

    /// <summary>
    /// Initializes a new instance of AtlasOptions.
    /// </summary>
    public AtlasOptions() { }

    /// <summary>
    /// Initializes a new instance of AtlasOptions with positional values.
    /// </summary>
    public AtlasOptions(int MaxWidth, string Output, List<string> Paths)
    {
        this.MaxWidth = MaxWidth;
        this.Output = Output;
        this.Paths = Paths;
    }

    /// <summary>
    /// Initializes a new instance of AtlasOptions with positional values.
    /// </summary>
    public AtlasOptions(int MaxWidth, string Output, List<string> Paths, int? Padding)
    {
        this.MaxWidth = MaxWidth;
        this.Output = Output;
        this.Paths = Paths;
        this.Padding = Padding;
    }
}

/// <summary>
/// A beatmap update request.
/// </summary>
public sealed class BeatmapConfigureOptions
{
    /// <summary>
    /// The map artist.
    /// </summary>
    public string Artist { get; set; }

    /// <summary>
    /// The audio filename.
    /// </summary>
    public string AudioFilename { get; set; }

    /// <summary>
    /// The map creator.
    /// </summary>
    public string Creator { get; set; }

    /// <summary>
    /// The map title.
    /// </summary>
    public string Title { get; set; }

    /// <summary>
    /// The difficulty name.
    /// </summary>
    public string Version { get; set; }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions.
    /// </summary>
    public BeatmapConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions with positional values.
    /// </summary>
    public BeatmapConfigureOptions(string Artist)
    {
        this.Artist = Artist;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions with positional values.
    /// </summary>
    public BeatmapConfigureOptions(string Artist, string AudioFilename)
    {
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions with positional values.
    /// </summary>
    public BeatmapConfigureOptions(string Artist, string AudioFilename, string Creator)
    {
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.Creator = Creator;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions with positional values.
    /// </summary>
    public BeatmapConfigureOptions(string Artist, string AudioFilename, string Creator, string Title)
    {
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.Creator = Creator;
        this.Title = Title;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapConfigureOptions with positional values.
    /// </summary>
    public BeatmapConfigureOptions(string Artist, string AudioFilename, string Creator, string Title, string Version)
    {
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.Creator = Creator;
        this.Title = Title;
        this.Version = Version;
    }
}

/// <summary>
/// A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
/// </summary>
public sealed class BeatmapCreateOptions
{
    /// <summary>
    /// Approach rate.
    /// </summary>
    public double ApproachRate { get; set; }

    /// <summary>
    /// The map artist.
    /// </summary>
    public string Artist { get; set; }

    /// <summary>
    /// The audio filename.
    /// </summary>
    public string AudioFilename { get; set; }

    /// <summary>
    /// The mapset background filename.
    /// </summary>
    public string BackgroundPath { get; set; }

    /// <summary>
    /// Editor bookmark timestamps.
    /// </summary>
    public List<double> Bookmarks { get; set; }

    /// <summary>
    /// Break intervals.
    /// </summary>
    public List<BeatmapBreak> Breaks { get; set; }

    /// <summary>
    /// Circle size.
    /// </summary>
    public double CircleSize { get; set; }

    /// <summary>
    /// Combo colors.
    /// </summary>
    public List<Color4> ComboColors { get; set; }

    /// <summary>
    /// The map creator.
    /// </summary>
    public string Creator { get; set; }

    /// <summary>
    /// The `.osu` format version.
    /// </summary>
    public int FormatVersion { get; set; }

    /// <summary>
    /// Hit objects.
    /// </summary>
    public List<HitObject> HitObjects { get; set; }

    /// <summary>
    /// HP drain rate.
    /// </summary>
    public double HpDrainRate { get; set; }

    /// <summary>
    /// The beatmap id.
    /// </summary>
    public int Id { get; set; }

    /// <summary>
    /// The ruleset mode.
    /// </summary>
    public int Mode { get; set; }

    /// <summary>
    /// Overall difficulty.
    /// </summary>
    public double OverallDifficulty { get; set; }

    /// <summary>
    /// Slider velocity multiplier.
    /// </summary>
    public double SliderMultiplier { get; set; }

    /// <summary>
    /// Slider tick rate.
    /// </summary>
    public double SliderTickRate { get; set; }

    /// <summary>
    /// Stack leniency.
    /// </summary>
    public double StackLeniency { get; set; }

    /// <summary>
    /// Timing points.
    /// </summary>
    public List<ControlPoint> TimingPoints { get; set; }

    /// <summary>
    /// The map title.
    /// </summary>
    public string Title { get; set; }

    /// <summary>
    /// The difficulty name.
    /// </summary>
    public string Version { get; set; }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions.
    /// </summary>
    public BeatmapCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate)
    {
        this.ApproachRate = ApproachRate;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier, double SliderTickRate)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
        this.SliderTickRate = SliderTickRate;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier, double SliderTickRate, double StackLeniency)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
        this.SliderTickRate = SliderTickRate;
        this.StackLeniency = StackLeniency;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier, double SliderTickRate, double StackLeniency, List<ControlPoint> TimingPoints)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
        this.SliderTickRate = SliderTickRate;
        this.StackLeniency = StackLeniency;
        this.TimingPoints = TimingPoints;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier, double SliderTickRate, double StackLeniency, List<ControlPoint> TimingPoints, string Title)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
        this.SliderTickRate = SliderTickRate;
        this.StackLeniency = StackLeniency;
        this.TimingPoints = TimingPoints;
        this.Title = Title;
    }

    /// <summary>
    /// Initializes a new instance of BeatmapCreateOptions with positional values.
    /// </summary>
    public BeatmapCreateOptions(double ApproachRate, string Artist, string AudioFilename, string BackgroundPath, List<double> Bookmarks, List<BeatmapBreak> Breaks, double CircleSize, List<Color4> ComboColors, string Creator, int FormatVersion, List<HitObject> HitObjects, double HpDrainRate, int Id, int Mode, double OverallDifficulty, double SliderMultiplier, double SliderTickRate, double StackLeniency, List<ControlPoint> TimingPoints, string Title, string Version)
    {
        this.ApproachRate = ApproachRate;
        this.Artist = Artist;
        this.AudioFilename = AudioFilename;
        this.BackgroundPath = BackgroundPath;
        this.Bookmarks = Bookmarks;
        this.Breaks = Breaks;
        this.CircleSize = CircleSize;
        this.ComboColors = ComboColors;
        this.Creator = Creator;
        this.FormatVersion = FormatVersion;
        this.HitObjects = HitObjects;
        this.HpDrainRate = HpDrainRate;
        this.Id = Id;
        this.Mode = Mode;
        this.OverallDifficulty = OverallDifficulty;
        this.SliderMultiplier = SliderMultiplier;
        this.SliderTickRate = SliderTickRate;
        this.StackLeniency = StackLeniency;
        this.TimingPoints = TimingPoints;
        this.Title = Title;
        this.Version = Version;
    }
}

/// <summary>
/// A request naming a beatmap difficulty.
/// </summary>
public sealed class BeatmapNameOptions
{
    /// <summary>
    /// The beatmap difficulty name (`version`).
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of BeatmapNameOptions.
    /// </summary>
    public BeatmapNameOptions() { }

    /// <summary>
    /// Initializes a new instance of BeatmapNameOptions with positional values.
    /// </summary>
    public BeatmapNameOptions(string Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// A timing query against a beatmap model.
/// </summary>
public sealed class BeatmapTimeOptions
{
    /// <summary>
    /// The query time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of BeatmapTimeOptions.
    /// </summary>
    public BeatmapTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of BeatmapTimeOptions with positional values.
    /// </summary>
    public BeatmapTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A polygon boolean request.
/// </summary>
public sealed class BooleanOptions
{
    /// <summary>
    /// The clip polygon.
    /// </summary>
    public List<Vector2> Clip { get; set; }

    /// <summary>
    /// The operation to apply.
    /// </summary>
    public BooleanOperation Operation { get; set; }

    /// <summary>
    /// The subject polygon.
    /// </summary>
    public List<Vector2> Subject { get; set; }

    /// <summary>
    /// Initializes a new instance of BooleanOptions.
    /// </summary>
    public BooleanOptions() { }

    /// <summary>
    /// Initializes a new instance of BooleanOptions with positional values.
    /// </summary>
    public BooleanOptions(List<Vector2> Clip, BooleanOperation Operation, List<Vector2> Subject)
    {
        this.Clip = Clip;
        this.Operation = Operation;
        this.Subject = Subject;
    }
}

/// <summary>
/// Update a 2D camera node's state and flags.
/// </summary>
public sealed class Camera2dConfigureOptions
{
    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions.
    /// </summary>
    public Camera2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor)
    {
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Camera2dConfigureOptions with positional values.
    /// </summary>
    public Camera2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }
}

/// <summary>
/// A 2D camera distance query for DOF/LOD sampling.
/// </summary>
public sealed class Camera2dDistanceOptions
{
    /// <summary>
    /// The distance in world units.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera2dDistanceOptions.
    /// </summary>
    public Camera2dDistanceOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera2dDistanceOptions with positional values.
    /// </summary>
    public Camera2dDistanceOptions(double Distance)
    {
        this.Distance = Distance;
    }
}

/// <summary>
/// A request to sample a 2D camera.
/// </summary>
public sealed class Camera2dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera2dStateOptions.
    /// </summary>
    public Camera2dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera2dStateOptions with positional values.
    /// </summary>
    public Camera2dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A 2D camera time request.
/// </summary>
public sealed class Camera2dTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera2dTimeOptions.
    /// </summary>
    public Camera2dTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera2dTimeOptions with positional values.
    /// </summary>
    public Camera2dTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// Update a 3D camera node's state and flags.
/// </summary>
public sealed class Camera3dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions.
    /// </summary>
    public Camera3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Camera3dConfigureOptions with positional values.
    /// </summary>
    public Camera3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, double? ZDepth)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// Create an empty 3D camera value of the requested kind.
/// </summary>
public sealed class Camera3dCreateOptions
{
    /// <summary>
    /// The camera projection (default perspective).
    /// </summary>
    public Camera3dKind? Kind { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dCreateOptions.
    /// </summary>
    public Camera3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dCreateOptions with positional values.
    /// </summary>
    public Camera3dCreateOptions(Camera3dKind? Kind)
    {
        this.Kind = Kind;
    }
}

/// <summary>
/// A 3D camera distance query for DOF/LOD sampling.
/// </summary>
public sealed class Camera3dDistanceOptions
{
    /// <summary>
    /// The distance in world units.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dDistanceOptions.
    /// </summary>
    public Camera3dDistanceOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dDistanceOptions with positional values.
    /// </summary>
    public Camera3dDistanceOptions(double Distance)
    {
        this.Distance = Distance;
    }
}

/// <summary>
/// Linearize a normalized device depth value through the camera's clip planes.
/// </summary>
public sealed class Camera3dLinearizeZOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The normalized device depth.
    /// </summary>
    public double Z { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dLinearizeZOptions.
    /// </summary>
    public Camera3dLinearizeZOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dLinearizeZOptions with positional values.
    /// </summary>
    public Camera3dLinearizeZOptions(Camera3dState Camera, double Z)
    {
        this.Camera = Camera;
        this.Z = Z;
    }
}

/// <summary>
/// Evaluate the camera's near/far distance fade opacity at a depth.
/// </summary>
public sealed class Camera3dOpacityAtOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The projected `w` distance.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dOpacityAtOptions.
    /// </summary>
    public Camera3dOpacityAtOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dOpacityAtOptions with positional values.
    /// </summary>
    public Camera3dOpacityAtOptions(Camera3dState Camera, double Distance)
    {
        this.Camera = Camera;
        this.Distance = Distance;
    }
}

/// <summary>
/// A request to sample a 3D camera.
/// </summary>
public sealed class Camera3dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dStateOptions.
    /// </summary>
    public Camera3dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dStateOptions with positional values.
    /// </summary>
    public Camera3dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A 3D camera time request.
/// </summary>
public sealed class Camera3dTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dTimeOptions.
    /// </summary>
    public Camera3dTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dTimeOptions with positional values.
    /// </summary>
    public Camera3dTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// Project a 3D point through the camera into screen-space x, y, depth and w.
/// </summary>
public sealed class Camera3dToScreenSpaceOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The world-space point to project.
    /// </summary>
    public Vector3 Point { get; set; }

    /// <summary>
    /// The world-view-projection transform.
    /// </summary>
    public Matrix4 Transform { get; set; }

    /// <summary>
    /// Initializes a new instance of Camera3dToScreenSpaceOptions.
    /// </summary>
    public Camera3dToScreenSpaceOptions() { }

    /// <summary>
    /// Initializes a new instance of Camera3dToScreenSpaceOptions with positional values.
    /// </summary>
    public Camera3dToScreenSpaceOptions(Camera3dState Camera, Vector3 Point, Matrix4 Transform)
    {
        this.Camera = Camera;
        this.Point = Point;
        this.Transform = Transform;
    }
}

/// <summary>
/// Rotate a color's HSL hue by the given angle in degrees.
/// </summary>
public sealed class ColorAdjustHueOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double Degrees { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorAdjustHueOptions.
    /// </summary>
    public ColorAdjustHueOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorAdjustHueOptions with positional values.
    /// </summary>
    public ColorAdjustHueOptions(Color4 Color, double Degrees)
    {
        this.Color = Color;
        this.Degrees = Degrees;
    }
}

/// <summary>
/// Apply a named color operation to every keyframe in a color channel.
/// </summary>
public sealed class ColorApplyChannelOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double? Alpha { get; set; }

    /// <summary>
    /// The operation amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int? Component { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double? Degrees { get; set; }

    /// <summary>
    /// The named color operation.
    /// </summary>
    public ColorApplyOp Op { get; set; }

    /// <summary>
    /// The second color for `mix`.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space.
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The numeric component operand applied to each channel keyframe.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// The mixing weight.
    /// </summary>
    public double? Weight { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions.
    /// </summary>
    public ColorApplyChannelOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op)
    {
        this.Channel = Channel;
        this.Op = Op;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space, double? Value)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
        this.Value = Value;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyChannelOptions with positional values.
    /// </summary>
    public ColorApplyChannelOptions(Channel2d Channel, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space, double? Value, double? Weight)
    {
        this.Channel = Channel;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
        this.Value = Value;
        this.Weight = Weight;
    }
}

/// <summary>
/// Apply a named color operation to a single color.
/// </summary>
public sealed class ColorApplyOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double? Alpha { get; set; }

    /// <summary>
    /// The operation amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int? Component { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double? Degrees { get; set; }

    /// <summary>
    /// The named color operation.
    /// </summary>
    public ColorApplyOp Op { get; set; }

    /// <summary>
    /// The second color for `mix`.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space.
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The numeric component operand for the color operation.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// The mixing weight.
    /// </summary>
    public double? Weight { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions.
    /// </summary>
    public ColorApplyOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op)
    {
        this.Color = Color;
        this.Op = Op;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space, double? Value)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
        this.Value = Value;
    }

    /// <summary>
    /// Initializes a new instance of ColorApplyOptions with positional values.
    /// </summary>
    public ColorApplyOptions(Color4 Color, ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Color4 Other, ColorSpace? Space, double? Value, double? Weight)
    {
        this.Color = Color;
        this.Op = Op;
        this.Alpha = Alpha;
        this.Amount = Amount;
        this.Component = Component;
        this.Degrees = Degrees;
        this.Other = Other;
        this.Space = Space;
        this.Value = Value;
        this.Weight = Weight;
    }
}

/// <summary>
/// Return the color with its HSL hue rotated by 180 degrees.
/// </summary>
public sealed class ColorComplementOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorComplementOptions.
    /// </summary>
    public ColorComplementOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorComplementOptions with positional values.
    /// </summary>
    public ColorComplementOptions(Color4 Color)
    {
        this.Color = Color;
    }
}

/// <summary>
/// Reduce a color's HSL lightness by the given amount.
/// </summary>
public sealed class ColorDarkenOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorDarkenOptions.
    /// </summary>
    public ColorDarkenOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorDarkenOptions with positional values.
    /// </summary>
    public ColorDarkenOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Reduce a color's HSL saturation by the given amount.
/// </summary>
public sealed class ColorDesaturateOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorDesaturateOptions.
    /// </summary>
    public ColorDesaturateOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorDesaturateOptions with positional values.
    /// </summary>
    public ColorDesaturateOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Raise a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorFadeInOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorFadeInOptions.
    /// </summary>
    public ColorFadeInOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorFadeInOptions with positional values.
    /// </summary>
    public ColorFadeInOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Lower a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorFadeOutOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorFadeOutOptions.
    /// </summary>
    public ColorFadeOutOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorFadeOutOptions with positional values.
    /// </summary>
    public ColorFadeOutOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Set a color's alpha channel to the given alpha value.
/// </summary>
public sealed class ColorFadeOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double Alpha { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorFadeOptions.
    /// </summary>
    public ColorFadeOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorFadeOptions with positional values.
    /// </summary>
    public ColorFadeOptions(double Alpha, Color4 Color)
    {
        this.Alpha = Alpha;
        this.Color = Color;
    }
}

/// <summary>
/// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
/// </summary>
public sealed class ColorFromSpaceOptions
{
    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The color components in the source space.
    /// </summary>
    public Vector4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorFromSpaceOptions.
    /// </summary>
    public ColorFromSpaceOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorFromSpaceOptions with positional values.
    /// </summary>
    public ColorFromSpaceOptions(Vector4 Value)
    {
        this.Value = Value;
    }

    /// <summary>
    /// Initializes a new instance of ColorFromSpaceOptions with positional values.
    /// </summary>
    public ColorFromSpaceOptions(Vector4 Value, ColorSpace? Space)
    {
        this.Value = Value;
        this.Space = Space;
    }
}

/// <summary>
/// Build a color keyframe channel by sampling a gradient across a time range.
/// </summary>
public sealed class ColorGradientChannelOptions
{
    /// <summary>
    /// The sample count (default `16`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// Whether the gradient repeats.
    /// </summary>
    public bool? Repeat { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The gradient stops.
    /// </summary>
    public List<ColorStop> Stops { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions.
    /// </summary>
    public ColorGradientChannelOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops)
    {
        this.Stops = Stops;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops, int? Count)
    {
        this.Stops = Stops;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops, int? Count, double? End)
    {
        this.Stops = Stops;
        this.Count = Count;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops, int? Count, double? End, bool? Repeat)
    {
        this.Stops = Stops;
        this.Count = Count;
        this.End = End;
        this.Repeat = Repeat;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops, int? Count, double? End, bool? Repeat, ColorSpace? Space)
    {
        this.Stops = Stops;
        this.Count = Count;
        this.End = End;
        this.Repeat = Repeat;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientChannelOptions with positional values.
    /// </summary>
    public ColorGradientChannelOptions(List<ColorStop> Stops, int? Count, double? End, bool? Repeat, ColorSpace? Space, double? Start)
    {
        this.Stops = Stops;
        this.Count = Count;
        this.End = End;
        this.Repeat = Repeat;
        this.Space = Space;
        this.Start = Start;
    }
}

/// <summary>
/// Sample a multi-stop gradient at a normalized time in the chosen color space.
/// </summary>
public sealed class ColorGradientOptions
{
    /// <summary>
    /// Whether the gradient repeats.
    /// </summary>
    public bool? Repeat { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The gradient stops.
    /// </summary>
    public List<ColorStop> Stops { get; set; }

    /// <summary>
    /// The sample time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorGradientOptions.
    /// </summary>
    public ColorGradientOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorGradientOptions with positional values.
    /// </summary>
    public ColorGradientOptions(List<ColorStop> Stops, double T)
    {
        this.Stops = Stops;
        this.T = T;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientOptions with positional values.
    /// </summary>
    public ColorGradientOptions(List<ColorStop> Stops, double T, bool? Repeat)
    {
        this.Stops = Stops;
        this.T = T;
        this.Repeat = Repeat;
    }

    /// <summary>
    /// Initializes a new instance of ColorGradientOptions with positional values.
    /// </summary>
    public ColorGradientOptions(List<ColorStop> Stops, double T, bool? Repeat, ColorSpace? Space)
    {
        this.Stops = Stops;
        this.T = T;
        this.Repeat = Repeat;
        this.Space = Space;
    }
}

/// <summary>
/// Drop HSL saturation to zero while preserving lightness and alpha.
/// </summary>
public sealed class ColorGrayscaleOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorGrayscaleOptions.
    /// </summary>
    public ColorGrayscaleOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorGrayscaleOptions with positional values.
    /// </summary>
    public ColorGrayscaleOptions(Color4 Color)
    {
        this.Color = Color;
    }
}

/// <summary>
/// Invert RGB channels while keeping alpha unchanged.
/// </summary>
public sealed class ColorInvertOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorInvertOptions.
    /// </summary>
    public ColorInvertOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorInvertOptions with positional values.
    /// </summary>
    public ColorInvertOptions(Color4 Color)
    {
        this.Color = Color;
    }
}

/// <summary>
/// Raise a color's HSL lightness by the given amount.
/// </summary>
public sealed class ColorLightenOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorLightenOptions.
    /// </summary>
    public ColorLightenOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorLightenOptions with positional values.
    /// </summary>
    public ColorLightenOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Blend two colors using a weighted mix that accounts for alpha.
/// </summary>
public sealed class ColorMixOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The second color.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The mixing weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorMixOptions.
    /// </summary>
    public ColorMixOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorMixOptions with positional values.
    /// </summary>
    public ColorMixOptions(Color4 Color, Color4 Other)
    {
        this.Color = Color;
        this.Other = Other;
    }

    /// <summary>
    /// Initializes a new instance of ColorMixOptions with positional values.
    /// </summary>
    public ColorMixOptions(Color4 Color, Color4 Other, ColorSpace? Space)
    {
        this.Color = Color;
        this.Other = Other;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorMixOptions with positional values.
    /// </summary>
    public ColorMixOptions(Color4 Color, Color4 Other, ColorSpace? Space, double? Weight)
    {
        this.Color = Color;
        this.Other = Other;
        this.Space = Space;
        this.Weight = Weight;
    }
}

/// <summary>
/// Offset every keyframe in a color channel by a per-component delta.
/// </summary>
public sealed class ColorOffsetChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The per-component delta.
    /// </summary>
    public Vector4 Delta { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorOffsetChannelOptions.
    /// </summary>
    public ColorOffsetChannelOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorOffsetChannelOptions with positional values.
    /// </summary>
    public ColorOffsetChannelOptions(Channel2d Channel, Vector4 Delta)
    {
        this.Channel = Channel;
        this.Delta = Delta;
    }

    /// <summary>
    /// Initializes a new instance of ColorOffsetChannelOptions with positional values.
    /// </summary>
    public ColorOffsetChannelOptions(Channel2d Channel, Vector4 Delta, ColorSpace? Space)
    {
        this.Channel = Channel;
        this.Delta = Delta;
        this.Space = Space;
    }
}

/// <summary>
/// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
/// </summary>
public sealed class ColorOffsetOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The per-component delta.
    /// </summary>
    public Vector4 Delta { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorOffsetOptions.
    /// </summary>
    public ColorOffsetOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorOffsetOptions with positional values.
    /// </summary>
    public ColorOffsetOptions(Color4 Color, Vector4 Delta)
    {
        this.Color = Color;
        this.Delta = Delta;
    }

    /// <summary>
    /// Initializes a new instance of ColorOffsetOptions with positional values.
    /// </summary>
    public ColorOffsetOptions(Color4 Color, Vector4 Delta, ColorSpace? Space)
    {
        this.Color = Color;
        this.Delta = Delta;
        this.Space = Space;
    }
}

/// <summary>
/// Increase a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorOpacifyOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorOpacifyOptions.
    /// </summary>
    public ColorOpacifyOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorOpacifyOptions with positional values.
    /// </summary>
    public ColorOpacifyOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Jitter every keyframe of a color channel within seeded per-component ranges.
/// </summary>
public sealed class ColorRandomizeChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The maximum component offset.
    /// </summary>
    public Vector4 Max { get; set; }

    /// <summary>
    /// The minimum component offset.
    /// </summary>
    public Vector4 Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions.
    /// </summary>
    public ColorRandomizeChannelOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions with positional values.
    /// </summary>
    public ColorRandomizeChannelOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions with positional values.
    /// </summary>
    public ColorRandomizeChannelOptions(Channel2d Channel, Vector4 Max)
    {
        this.Channel = Channel;
        this.Max = Max;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions with positional values.
    /// </summary>
    public ColorRandomizeChannelOptions(Channel2d Channel, Vector4 Max, Vector4 Min)
    {
        this.Channel = Channel;
        this.Max = Max;
        this.Min = Min;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions with positional values.
    /// </summary>
    public ColorRandomizeChannelOptions(Channel2d Channel, Vector4 Max, Vector4 Min, int? Seed)
    {
        this.Channel = Channel;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeChannelOptions with positional values.
    /// </summary>
    public ColorRandomizeChannelOptions(Channel2d Channel, Vector4 Max, Vector4 Min, int? Seed, ColorSpace? Space)
    {
        this.Channel = Channel;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
        this.Space = Space;
    }
}

/// <summary>
/// Jitter a color's components within seeded per-component ranges in the chosen space.
/// </summary>
public sealed class ColorRandomizeOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The maximum component offset.
    /// </summary>
    public Vector4 Max { get; set; }

    /// <summary>
    /// The minimum component offset.
    /// </summary>
    public Vector4 Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions.
    /// </summary>
    public ColorRandomizeOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions with positional values.
    /// </summary>
    public ColorRandomizeOptions(Color4 Color)
    {
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions with positional values.
    /// </summary>
    public ColorRandomizeOptions(Color4 Color, Vector4 Max)
    {
        this.Color = Color;
        this.Max = Max;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions with positional values.
    /// </summary>
    public ColorRandomizeOptions(Color4 Color, Vector4 Max, Vector4 Min)
    {
        this.Color = Color;
        this.Max = Max;
        this.Min = Min;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions with positional values.
    /// </summary>
    public ColorRandomizeOptions(Color4 Color, Vector4 Max, Vector4 Min, int? Seed)
    {
        this.Color = Color;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
    }

    /// <summary>
    /// Initializes a new instance of ColorRandomizeOptions with positional values.
    /// </summary>
    public ColorRandomizeOptions(Color4 Color, Vector4 Max, Vector4 Min, int? Seed, ColorSpace? Space)
    {
        this.Color = Color;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
        this.Space = Space;
    }
}

/// <summary>
/// Rotate a color's HSL hue by the given angle in degrees.
/// </summary>
public sealed class ColorRotateHueOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double Degrees { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorRotateHueOptions.
    /// </summary>
    public ColorRotateHueOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorRotateHueOptions with positional values.
    /// </summary>
    public ColorRotateHueOptions(Color4 Color, double Degrees)
    {
        this.Color = Color;
        this.Degrees = Degrees;
    }
}

/// <summary>
/// Raise a color's HSL saturation by the given amount.
/// </summary>
public sealed class ColorSaturateOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorSaturateOptions.
    /// </summary>
    public ColorSaturateOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorSaturateOptions with positional values.
    /// </summary>
    public ColorSaturateOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Multiply every keyframe of a color channel by a per-component factor.
/// </summary>
public sealed class ColorScaleChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The per-component factor.
    /// </summary>
    public Vector4 Factor { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorScaleChannelOptions.
    /// </summary>
    public ColorScaleChannelOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorScaleChannelOptions with positional values.
    /// </summary>
    public ColorScaleChannelOptions(Channel2d Channel, Vector4 Factor)
    {
        this.Channel = Channel;
        this.Factor = Factor;
    }

    /// <summary>
    /// Initializes a new instance of ColorScaleChannelOptions with positional values.
    /// </summary>
    public ColorScaleChannelOptions(Channel2d Channel, Vector4 Factor, ColorSpace? Space)
    {
        this.Channel = Channel;
        this.Factor = Factor;
        this.Space = Space;
    }
}

/// <summary>
/// Multiply a color's components by a per-component factor in the chosen color space.
/// </summary>
public sealed class ColorScaleOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The per-component factor.
    /// </summary>
    public Vector4 Factor { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorScaleOptions.
    /// </summary>
    public ColorScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorScaleOptions with positional values.
    /// </summary>
    public ColorScaleOptions(Color4 Color, Vector4 Factor)
    {
        this.Color = Color;
        this.Factor = Factor;
    }

    /// <summary>
    /// Initializes a new instance of ColorScaleOptions with positional values.
    /// </summary>
    public ColorScaleOptions(Color4 Color, Vector4 Factor, ColorSpace? Space)
    {
        this.Color = Color;
        this.Factor = Factor;
        this.Space = Space;
    }
}

/// <summary>
/// Replace one component of a color in the chosen color space.
/// </summary>
public sealed class ColorSetComponentOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int Component { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The new component value.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorSetComponentOptions.
    /// </summary>
    public ColorSetComponentOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorSetComponentOptions with positional values.
    /// </summary>
    public ColorSetComponentOptions(Color4 Color, int Component, double Value)
    {
        this.Color = Color;
        this.Component = Component;
        this.Value = Value;
    }

    /// <summary>
    /// Initializes a new instance of ColorSetComponentOptions with positional values.
    /// </summary>
    public ColorSetComponentOptions(Color4 Color, int Component, double Value, ColorSpace? Space)
    {
        this.Color = Color;
        this.Component = Component;
        this.Value = Value;
        this.Space = Space;
    }
}

/// <summary>
/// Mix a color toward black by the given weight.
/// </summary>
public sealed class ColorShadeOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The shade weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorShadeOptions.
    /// </summary>
    public ColorShadeOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorShadeOptions with positional values.
    /// </summary>
    public ColorShadeOptions(Color4 Color)
    {
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of ColorShadeOptions with positional values.
    /// </summary>
    public ColorShadeOptions(Color4 Color, ColorSpace? Space)
    {
        this.Color = Color;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorShadeOptions with positional values.
    /// </summary>
    public ColorShadeOptions(Color4 Color, ColorSpace? Space, double? Weight)
    {
        this.Color = Color;
        this.Space = Space;
        this.Weight = Weight;
    }
}

/// <summary>
/// Mix a color toward white by the given weight.
/// </summary>
public sealed class ColorTintOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// The tint weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorTintOptions.
    /// </summary>
    public ColorTintOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorTintOptions with positional values.
    /// </summary>
    public ColorTintOptions(Color4 Color)
    {
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of ColorTintOptions with positional values.
    /// </summary>
    public ColorTintOptions(Color4 Color, ColorSpace? Space)
    {
        this.Color = Color;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of ColorTintOptions with positional values.
    /// </summary>
    public ColorTintOptions(Color4 Color, ColorSpace? Space, double? Weight)
    {
        this.Color = Color;
        this.Space = Space;
        this.Weight = Weight;
    }
}

/// <summary>
/// Convert a color to an (x, y, z, w) tuple in the chosen color space.
/// </summary>
public sealed class ColorToSpaceOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public ColorSpace? Space { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorToSpaceOptions.
    /// </summary>
    public ColorToSpaceOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorToSpaceOptions with positional values.
    /// </summary>
    public ColorToSpaceOptions(Color4 Color)
    {
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of ColorToSpaceOptions with positional values.
    /// </summary>
    public ColorToSpaceOptions(Color4 Color, ColorSpace? Space)
    {
        this.Color = Color;
        this.Space = Space;
    }
}

/// <summary>
/// Decrease a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorTransparentizeOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorTransparentizeOptions.
    /// </summary>
    public ColorTransparentizeOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorTransparentizeOptions with positional values.
    /// </summary>
    public ColorTransparentizeOptions(double Amount, Color4 Color)
    {
        this.Amount = Amount;
        this.Color = Color;
    }
}

/// <summary>
/// Return a color with its alpha channel set to the given value.
/// </summary>
public sealed class ColorWithAlphaOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double Alpha { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of ColorWithAlphaOptions.
    /// </summary>
    public ColorWithAlphaOptions() { }

    /// <summary>
    /// Initializes a new instance of ColorWithAlphaOptions with positional values.
    /// </summary>
    public ColorWithAlphaOptions(double Alpha, Color4 Color)
    {
        this.Alpha = Alpha;
        this.Color = Color;
    }
}

/// <summary>
/// Snap command times to a beat grid and quantize scalar values to a step.
/// </summary>
public sealed class CommandAlignCommandsOptions
{
    /// <summary>
    /// The beat duration.
    /// </summary>
    public double? Beat { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The alignment offset.
    /// </summary>
    public double? Offset { get; set; }

    /// <summary>
    /// The alignment subdivision.
    /// </summary>
    public int? Subdivision { get; set; }

    /// <summary>
    /// The value quantization step.
    /// </summary>
    public double? ValueStep { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions.
    /// </summary>
    public CommandAlignCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions with positional values.
    /// </summary>
    public CommandAlignCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions with positional values.
    /// </summary>
    public CommandAlignCommandsOptions(List<StoryboardCommand> Commands, double? Beat)
    {
        this.Commands = Commands;
        this.Beat = Beat;
    }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions with positional values.
    /// </summary>
    public CommandAlignCommandsOptions(List<StoryboardCommand> Commands, double? Beat, double? Offset)
    {
        this.Commands = Commands;
        this.Beat = Beat;
        this.Offset = Offset;
    }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions with positional values.
    /// </summary>
    public CommandAlignCommandsOptions(List<StoryboardCommand> Commands, double? Beat, double? Offset, int? Subdivision)
    {
        this.Commands = Commands;
        this.Beat = Beat;
        this.Offset = Offset;
        this.Subdivision = Subdivision;
    }

    /// <summary>
    /// Initializes a new instance of CommandAlignCommandsOptions with positional values.
    /// </summary>
    public CommandAlignCommandsOptions(List<StoryboardCommand> Commands, double? Beat, double? Offset, int? Subdivision, double? ValueStep)
    {
        this.Commands = Commands;
        this.Beat = Beat;
        this.Offset = Offset;
        this.Subdivision = Subdivision;
        this.ValueStep = ValueStep;
    }
}

/// <summary>
/// Re-ease command spans using a cubic-bezier control curve.
/// </summary>
public sealed class CommandApplyBezierOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandApplyBezierOptions.
    /// </summary>
    public CommandApplyBezierOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandApplyBezierOptions with positional values.
    /// </summary>
    public CommandApplyBezierOptions(List<StoryboardCommand> Commands, StoryboardCommandKind Kind, double X1, double X2, double Y1, double Y2)
    {
        this.Commands = Commands;
        this.Kind = Kind;
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
    }

    /// <summary>
    /// Initializes a new instance of CommandApplyBezierOptions with positional values.
    /// </summary>
    public CommandApplyBezierOptions(List<StoryboardCommand> Commands, StoryboardCommandKind Kind, double X1, double X2, double Y1, double Y2, int? Samples)
    {
        this.Commands = Commands;
        this.Kind = Kind;
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
        this.Samples = Samples;
    }
}

/// <summary>
/// Re-ease command spans using the requested easing function.
/// </summary>
public sealed class CommandApplyEasingOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandApplyEasingOptions.
    /// </summary>
    public CommandApplyEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandApplyEasingOptions with positional values.
    /// </summary>
    public CommandApplyEasingOptions(List<StoryboardCommand> Commands, EasingValue Easing, StoryboardCommandKind Kind)
    {
        this.Commands = Commands;
        this.Easing = Easing;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of CommandApplyEasingOptions with positional values.
    /// </summary>
    public CommandApplyEasingOptions(List<StoryboardCommand> Commands, EasingValue Easing, StoryboardCommandKind Kind, int? Samples)
    {
        this.Commands = Commands;
        this.Easing = Easing;
        this.Kind = Kind;
        this.Samples = Samples;
    }
}

/// <summary>
/// Clone a command set several times, shifting each copy by an offset in milliseconds.
/// </summary>
public sealed class CommandDuplicateCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The duplication count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The duplication time offset.
    /// </summary>
    public double? Offset { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandDuplicateCommandsOptions.
    /// </summary>
    public CommandDuplicateCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandDuplicateCommandsOptions with positional values.
    /// </summary>
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandDuplicateCommandsOptions with positional values.
    /// </summary>
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> Commands, int? Count)
    {
        this.Commands = Commands;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of CommandDuplicateCommandsOptions with positional values.
    /// </summary>
    public CommandDuplicateCommandsOptions(List<StoryboardCommand> Commands, int? Count, double? Offset)
    {
        this.Commands = Commands;
        this.Count = Count;
        this.Offset = Offset;
    }
}

/// <summary>
/// Keep only commands matching the kind or time range.
/// </summary>
public sealed class CommandFilterCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandFilterCommandsOptions.
    /// </summary>
    public CommandFilterCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandFilterCommandsOptions with positional values.
    /// </summary>
    public CommandFilterCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandFilterCommandsOptions with positional values.
    /// </summary>
    public CommandFilterCommandsOptions(List<StoryboardCommand> Commands, double? End)
    {
        this.Commands = Commands;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of CommandFilterCommandsOptions with positional values.
    /// </summary>
    public CommandFilterCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of CommandFilterCommandsOptions with positional values.
    /// </summary>
    public CommandFilterCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind, double? Start)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
        this.Start = Start;
    }
}

/// <summary>
/// Collapse commands to a single constant span using the chosen flatten mode.
/// </summary>
public sealed class CommandFlattenCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The flatten mode.
    /// </summary>
    public FlattenMode? Mode { get; set; }

    /// <summary>
    /// The constant value when `mode` is `value`.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandFlattenCommandsOptions.
    /// </summary>
    public CommandFlattenCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandFlattenCommandsOptions with positional values.
    /// </summary>
    public CommandFlattenCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandFlattenCommandsOptions with positional values.
    /// </summary>
    public CommandFlattenCommandsOptions(List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of CommandFlattenCommandsOptions with positional values.
    /// </summary>
    public CommandFlattenCommandsOptions(List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, FlattenMode? Mode)
    {
        this.Commands = Commands;
        this.Kind = Kind;
        this.Mode = Mode;
    }

    /// <summary>
    /// Initializes a new instance of CommandFlattenCommandsOptions with positional values.
    /// </summary>
    public CommandFlattenCommandsOptions(List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, FlattenMode? Mode, double? Value)
    {
        this.Commands = Commands;
        this.Kind = Kind;
        this.Mode = Mode;
        this.Value = Value;
    }
}

/// <summary>
/// Map scalar command values through a scale and offset transform.
/// </summary>
public sealed class CommandMapCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The value offset.
    /// </summary>
    public double? ValueOffset { get; set; }

    /// <summary>
    /// The value scale.
    /// </summary>
    public double? ValueScale { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandMapCommandsOptions.
    /// </summary>
    public CommandMapCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandMapCommandsOptions with positional values.
    /// </summary>
    public CommandMapCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandMapCommandsOptions with positional values.
    /// </summary>
    public CommandMapCommandsOptions(List<StoryboardCommand> Commands, double? ValueOffset)
    {
        this.Commands = Commands;
        this.ValueOffset = ValueOffset;
    }

    /// <summary>
    /// Initializes a new instance of CommandMapCommandsOptions with positional values.
    /// </summary>
    public CommandMapCommandsOptions(List<StoryboardCommand> Commands, double? ValueOffset, double? ValueScale)
    {
        this.Commands = Commands;
        this.ValueOffset = ValueOffset;
        this.ValueScale = ValueScale;
    }
}

/// <summary>
/// Merge adjacent continuous commands of the same kind within a tolerance.
/// </summary>
public sealed class CommandMergeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The merge tolerance.
    /// </summary>
    public double? Tolerance { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandMergeCommandsOptions.
    /// </summary>
    public CommandMergeCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandMergeCommandsOptions with positional values.
    /// </summary>
    public CommandMergeCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandMergeCommandsOptions with positional values.
    /// </summary>
    public CommandMergeCommandsOptions(List<StoryboardCommand> Commands, double? Tolerance)
    {
        this.Commands = Commands;
        this.Tolerance = Tolerance;
    }
}

/// <summary>
/// Round command times and scalar values to the requested steps.
/// </summary>
public sealed class CommandQuantizeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The time quantization step.
    /// </summary>
    public double? TimeStep { get; set; }

    /// <summary>
    /// The value quantization step.
    /// </summary>
    public double? ValueStep { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandQuantizeCommandsOptions.
    /// </summary>
    public CommandQuantizeCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandQuantizeCommandsOptions with positional values.
    /// </summary>
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandQuantizeCommandsOptions with positional values.
    /// </summary>
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> Commands, double? TimeStep)
    {
        this.Commands = Commands;
        this.TimeStep = TimeStep;
    }

    /// <summary>
    /// Initializes a new instance of CommandQuantizeCommandsOptions with positional values.
    /// </summary>
    public CommandQuantizeCommandsOptions(List<StoryboardCommand> Commands, double? TimeStep, double? ValueStep)
    {
        this.Commands = Commands;
        this.TimeStep = TimeStep;
        this.ValueStep = ValueStep;
    }
}

/// <summary>
/// Add seeded jitter to command endpoint values within a range.
/// </summary>
public sealed class CommandRandomizeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The randomization maximum.
    /// </summary>
    public double? Max { get; set; }

    /// <summary>
    /// The randomization minimum.
    /// </summary>
    public double? Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandRandomizeCommandsOptions.
    /// </summary>
    public CommandRandomizeCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandRandomizeCommandsOptions with positional values.
    /// </summary>
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandRandomizeCommandsOptions with positional values.
    /// </summary>
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> Commands, double? Max)
    {
        this.Commands = Commands;
        this.Max = Max;
    }

    /// <summary>
    /// Initializes a new instance of CommandRandomizeCommandsOptions with positional values.
    /// </summary>
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> Commands, double? Max, double? Min)
    {
        this.Commands = Commands;
        this.Max = Max;
        this.Min = Min;
    }

    /// <summary>
    /// Initializes a new instance of CommandRandomizeCommandsOptions with positional values.
    /// </summary>
    public CommandRandomizeCommandsOptions(List<StoryboardCommand> Commands, double? Max, double? Min, int? Seed)
    {
        this.Commands = Commands;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
    }
}

/// <summary>
/// Remove commands matching the kind or time range.
/// </summary>
public sealed class CommandRemoveCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandRemoveCommandsOptions.
    /// </summary>
    public CommandRemoveCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandRemoveCommandsOptions with positional values.
    /// </summary>
    public CommandRemoveCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandRemoveCommandsOptions with positional values.
    /// </summary>
    public CommandRemoveCommandsOptions(List<StoryboardCommand> Commands, double? End)
    {
        this.Commands = Commands;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of CommandRemoveCommandsOptions with positional values.
    /// </summary>
    public CommandRemoveCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of CommandRemoveCommandsOptions with positional values.
    /// </summary>
    public CommandRemoveCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind, double? Start)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
        this.Start = Start;
    }
}

/// <summary>
/// A sprite command with typed endpoint values.
/// </summary>
public sealed class CommandOptions
{
    /// <summary>
    /// The easing function or custom cubic-bezier curve.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The typed end value (scalar, point, color or parameter).
    /// </summary>
    public CommandValue End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public CommandRequestKind Kind { get; set; }

    /// <summary>
    /// The parameter kind for a `parameter` command.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The typed start value (scalar, point, color or parameter).
    /// </summary>
    public CommandValue Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandOptions.
    /// </summary>
    public CommandOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandOptions with positional values.
    /// </summary>
    public CommandOptions(CommandRequestKind Kind, double StartTime, double EndTime)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of CommandOptions with positional values.
    /// </summary>
    public CommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of CommandOptions with positional values.
    /// </summary>
    public CommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of CommandOptions with positional values.
    /// </summary>
    public CommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start, CommandValue End)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of CommandOptions with positional values.
    /// </summary>
    public CommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start, CommandValue End, ParameterType? Parameter)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
    }
}

/// <summary>
/// Reverse command order and values in time about a span.
/// </summary>
public sealed class CommandReverseCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandReverseCommandsOptions.
    /// </summary>
    public CommandReverseCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandReverseCommandsOptions with positional values.
    /// </summary>
    public CommandReverseCommandsOptions(List<StoryboardCommand> Commands, double End, double Start)
    {
        this.Commands = Commands;
        this.End = End;
        this.Start = Start;
    }
}

/// <summary>
/// Scale command times about an anchor by a factor.
/// </summary>
public sealed class CommandScaleCommandsOptions
{
    /// <summary>
    /// The scaling anchor time.
    /// </summary>
    public double? Anchor { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandScaleCommandsOptions.
    /// </summary>
    public CommandScaleCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandScaleCommandsOptions with positional values.
    /// </summary>
    public CommandScaleCommandsOptions(List<StoryboardCommand> Commands, double Factor)
    {
        this.Commands = Commands;
        this.Factor = Factor;
    }

    /// <summary>
    /// Initializes a new instance of CommandScaleCommandsOptions with positional values.
    /// </summary>
    public CommandScaleCommandsOptions(List<StoryboardCommand> Commands, double Factor, double? Anchor)
    {
        this.Commands = Commands;
        this.Factor = Factor;
        this.Anchor = Anchor;
    }
}

/// <summary>
/// Select commands matching a kind and/or time range without mutating the input.
/// </summary>
public sealed class CommandSelectCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandSelectCommandsOptions.
    /// </summary>
    public CommandSelectCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandSelectCommandsOptions with positional values.
    /// </summary>
    public CommandSelectCommandsOptions(List<StoryboardCommand> Commands)
    {
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of CommandSelectCommandsOptions with positional values.
    /// </summary>
    public CommandSelectCommandsOptions(List<StoryboardCommand> Commands, double? End)
    {
        this.Commands = Commands;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of CommandSelectCommandsOptions with positional values.
    /// </summary>
    public CommandSelectCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of CommandSelectCommandsOptions with positional values.
    /// </summary>
    public CommandSelectCommandsOptions(List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind, double? Start)
    {
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
        this.Start = Start;
    }
}

/// <summary>
/// Set the easing function on every command in the set.
/// </summary>
public sealed class CommandSetEasingOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandSetEasingOptions.
    /// </summary>
    public CommandSetEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandSetEasingOptions with positional values.
    /// </summary>
    public CommandSetEasingOptions(List<StoryboardCommand> Commands, EasingValue Easing)
    {
        this.Commands = Commands;
        this.Easing = Easing;
    }
}

/// <summary>
/// Shift every command's start and end time by a delta in milliseconds.
/// </summary>
public sealed class CommandShiftCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The shift delta.
    /// </summary>
    public double Delta { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandShiftCommandsOptions.
    /// </summary>
    public CommandShiftCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandShiftCommandsOptions with positional values.
    /// </summary>
    public CommandShiftCommandsOptions(List<StoryboardCommand> Commands, double Delta)
    {
        this.Commands = Commands;
        this.Delta = Delta;
    }
}

/// <summary>
/// Split commands spanning a time into two linear pieces.
/// </summary>
public sealed class CommandSplitCommandsOptions
{
    /// <summary>
    /// The split time.
    /// </summary>
    public double At { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// Initializes a new instance of CommandSplitCommandsOptions.
    /// </summary>
    public CommandSplitCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of CommandSplitCommandsOptions with positional values.
    /// </summary>
    public CommandSplitCommandsOptions(double At, List<StoryboardCommand> Commands)
    {
        this.At = At;
        this.Commands = Commands;
    }
}

/// <summary>
/// A control-point update request.
/// </summary>
public sealed class ControlPointConfigureOptions
{
    /// <summary>
    /// Whether kiai time is active.
    /// </summary>
    public bool? IsKiai { get; set; }

    /// <summary>
    /// The point's start time in milliseconds.
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The default sample volume.
    /// </summary>
    public double? Volume { get; set; }

    /// <summary>
    /// Initializes a new instance of ControlPointConfigureOptions.
    /// </summary>
    public ControlPointConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of ControlPointConfigureOptions with positional values.
    /// </summary>
    public ControlPointConfigureOptions(bool? IsKiai)
    {
        this.IsKiai = IsKiai;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointConfigureOptions with positional values.
    /// </summary>
    public ControlPointConfigureOptions(bool? IsKiai, double? Time)
    {
        this.IsKiai = IsKiai;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointConfigureOptions with positional values.
    /// </summary>
    public ControlPointConfigureOptions(bool? IsKiai, double? Time, double? Volume)
    {
        this.IsKiai = IsKiai;
        this.Time = Time;
        this.Volume = Volume;
    }
}

/// <summary>
/// A `ControlPoint` create request.
/// </summary>
public sealed class ControlPointCreateOptions
{
    /// <summary>
    /// Beat duration in milliseconds.
    /// </summary>
    public double BeatDuration { get; set; }

    /// <summary>
    /// Beats per measure.
    /// </summary>
    public int BeatPerMeasure { get; set; }

    /// <summary>
    /// The custom sample-set index.
    /// </summary>
    public int CustomSampleSet { get; set; }

    /// <summary>
    /// The osu! effect flags bitfield.
    /// </summary>
    public int EffectFlags { get; set; }

    /// <summary>
    /// Whether kiai time is active.
    /// </summary>
    public bool IsKiai { get; set; }

    /// <summary>
    /// Whether the first bar line is omitted.
    /// </summary>
    public bool OmitFirstBarLine { get; set; }

    /// <summary>
    /// The sample set.
    /// </summary>
    public SampleSet SampleSet { get; set; }

    /// <summary>
    /// Slider velocity multiplier.
    /// </summary>
    public double SpeedMultiplier { get; set; }

    /// <summary>
    /// The point's start time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Whether this is a red line.
    /// </summary>
    public bool TimingChange { get; set; }

    /// <summary>
    /// The default sample volume.
    /// </summary>
    public double Volume { get; set; }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions.
    /// </summary>
    public ControlPointCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration)
    {
        this.BeatDuration = BeatDuration;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine, SampleSet SampleSet)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
        this.SampleSet = SampleSet;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine, SampleSet SampleSet, double SpeedMultiplier)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
        this.SampleSet = SampleSet;
        this.SpeedMultiplier = SpeedMultiplier;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine, SampleSet SampleSet, double SpeedMultiplier, double Time)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
        this.SampleSet = SampleSet;
        this.SpeedMultiplier = SpeedMultiplier;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine, SampleSet SampleSet, double SpeedMultiplier, double Time, bool TimingChange)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
        this.SampleSet = SampleSet;
        this.SpeedMultiplier = SpeedMultiplier;
        this.Time = Time;
        this.TimingChange = TimingChange;
    }

    /// <summary>
    /// Initializes a new instance of ControlPointCreateOptions with positional values.
    /// </summary>
    public ControlPointCreateOptions(double BeatDuration, int BeatPerMeasure, int CustomSampleSet, int EffectFlags, bool IsKiai, bool OmitFirstBarLine, SampleSet SampleSet, double SpeedMultiplier, double Time, bool TimingChange, double Volume)
    {
        this.BeatDuration = BeatDuration;
        this.BeatPerMeasure = BeatPerMeasure;
        this.CustomSampleSet = CustomSampleSet;
        this.EffectFlags = EffectFlags;
        this.IsKiai = IsKiai;
        this.OmitFirstBarLine = OmitFirstBarLine;
        this.SampleSet = SampleSet;
        this.SpeedMultiplier = SpeedMultiplier;
        this.Time = Time;
        this.TimingChange = TimingChange;
        this.Volume = Volume;
    }
}

/// <summary>
/// Create an animation sprite.
/// </summary>
public sealed class CreateAnimationOptions
{
    /// <summary>
    /// Delay between frames, in milliseconds.
    /// </summary>
    public double FrameDelay { get; set; }

    /// <summary>
    /// The number of frames.
    /// </summary>
    public int Frames { get; set; }

    /// <summary>
    /// The target layer name.
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// How the animation loops.
    /// </summary>
    public OsbLoopType LoopType { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The texture path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// Initializes a new instance of CreateAnimationOptions.
    /// </summary>
    public CreateAnimationOptions() { }

    /// <summary>
    /// Initializes a new instance of CreateAnimationOptions with positional values.
    /// </summary>
    public CreateAnimationOptions(string Path, int Frames, double FrameDelay, OsbLoopType LoopType, OsbOrigin Origin, Vector2 Position)
    {
        this.Path = Path;
        this.Frames = Frames;
        this.FrameDelay = FrameDelay;
        this.LoopType = LoopType;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of CreateAnimationOptions with positional values.
    /// </summary>
    public CreateAnimationOptions(string Path, int Frames, double FrameDelay, OsbLoopType LoopType, OsbOrigin Origin, Vector2 Position, string Layer)
    {
        this.Path = Path;
        this.Frames = Frames;
        this.FrameDelay = FrameDelay;
        this.LoopType = LoopType;
        this.Origin = Origin;
        this.Position = Position;
        this.Layer = Layer;
    }
}

/// <summary>
/// Create a sound sample on a layer.
/// </summary>
public sealed class CreateSampleOptions
{
    /// <summary>
    /// The target layer name.
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// The sample path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// The sample volume (`0..=100`).
    /// </summary>
    public double? Volume { get; set; }

    /// <summary>
    /// Initializes a new instance of CreateSampleOptions.
    /// </summary>
    public CreateSampleOptions() { }

    /// <summary>
    /// Initializes a new instance of CreateSampleOptions with positional values.
    /// </summary>
    public CreateSampleOptions(string Path, double Time)
    {
        this.Path = Path;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of CreateSampleOptions with positional values.
    /// </summary>
    public CreateSampleOptions(string Path, double Time, double? Volume)
    {
        this.Path = Path;
        this.Time = Time;
        this.Volume = Volume;
    }

    /// <summary>
    /// Initializes a new instance of CreateSampleOptions with positional values.
    /// </summary>
    public CreateSampleOptions(string Path, double Time, double? Volume, string Layer)
    {
        this.Path = Path;
        this.Time = Time;
        this.Volume = Volume;
        this.Layer = Layer;
    }
}

/// <summary>
/// Create a sprite.
/// </summary>
public sealed class CreateSpriteOptions
{
    /// <summary>
    /// The target layer name.
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The texture path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The initial position; omitted means the sprite's default.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// Initializes a new instance of CreateSpriteOptions.
    /// </summary>
    public CreateSpriteOptions() { }

    /// <summary>
    /// Initializes a new instance of CreateSpriteOptions with positional values.
    /// </summary>
    public CreateSpriteOptions(string Path, OsbOrigin Origin)
    {
        this.Path = Path;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of CreateSpriteOptions with positional values.
    /// </summary>
    public CreateSpriteOptions(string Path, OsbOrigin Origin, Vector2 Position)
    {
        this.Path = Path;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of CreateSpriteOptions with positional values.
    /// </summary>
    public CreateSpriteOptions(string Path, OsbOrigin Origin, Vector2 Position, string Layer)
    {
        this.Path = Path;
        this.Origin = Origin;
        this.Position = Position;
        this.Layer = Layer;
    }
}

/// <summary>
/// A curve hit-test request.
/// </summary>
public sealed class CurveDistanceOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The query point.
    /// </summary>
    public Vector2 Point { get; set; }

    /// <summary>
    /// Initializes a new instance of CurveDistanceOptions.
    /// </summary>
    public CurveDistanceOptions() { }

    /// <summary>
    /// Initializes a new instance of CurveDistanceOptions with positional values.
    /// </summary>
    public CurveDistanceOptions(CurveSpec Curve, Vector2 Point)
    {
        this.Curve = Curve;
        this.Point = Point;
    }
}

/// <summary>
/// A curve offset request.
/// </summary>
public sealed class CurveOffsetOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The signed offset along the curve's local normal.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// Initializes a new instance of CurveOffsetOptions.
    /// </summary>
    public CurveOffsetOptions() { }

    /// <summary>
    /// Initializes a new instance of CurveOffsetOptions with positional values.
    /// </summary>
    public CurveOffsetOptions(CurveSpec Curve, double Distance)
    {
        this.Curve = Curve;
        this.Distance = Distance;
    }
}

/// <summary>
/// A curve query at a parametric or arc-length position.
/// </summary>
public sealed class CurvePointOptions
{
    /// <summary>
    /// Sample by arc length instead of the raw parameter (default `false`).
    /// </summary>
    public bool? ByArcLength { get; set; }

    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The position in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of CurvePointOptions.
    /// </summary>
    public CurvePointOptions() { }

    /// <summary>
    /// Initializes a new instance of CurvePointOptions with positional values.
    /// </summary>
    public CurvePointOptions(CurveSpec Curve, double T)
    {
        this.Curve = Curve;
        this.T = T;
    }

    /// <summary>
    /// Initializes a new instance of CurvePointOptions with positional values.
    /// </summary>
    public CurvePointOptions(CurveSpec Curve, double T, bool? ByArcLength)
    {
        this.Curve = Curve;
        this.T = T;
        this.ByArcLength = ByArcLength;
    }
}

/// <summary>
/// A curve query.
/// </summary>
public sealed class CurveOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// Initializes a new instance of CurveOptions.
    /// </summary>
    public CurveOptions() { }

    /// <summary>
    /// Initializes a new instance of CurveOptions with positional values.
    /// </summary>
    public CurveOptions(CurveSpec Curve)
    {
        this.Curve = Curve;
    }
}

/// <summary>
/// A curve sampling request.
/// </summary>
public sealed class CurveSampleOptions
{
    /// <summary>
    /// Sample by arc length instead of the raw parameter (default `false`).
    /// </summary>
    public bool? ByArcLength { get; set; }

    /// <summary>
    /// The number of points to sample.
    /// </summary>
    public int Count { get; set; }

    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// Initializes a new instance of CurveSampleOptions.
    /// </summary>
    public CurveSampleOptions() { }

    /// <summary>
    /// Initializes a new instance of CurveSampleOptions with positional values.
    /// </summary>
    public CurveSampleOptions(int Count, CurveSpec Curve)
    {
        this.Count = Count;
        this.Curve = Curve;
    }

    /// <summary>
    /// Initializes a new instance of CurveSampleOptions with positional values.
    /// </summary>
    public CurveSampleOptions(int Count, CurveSpec Curve, bool? ByArcLength)
    {
        this.Count = Count;
        this.Curve = Curve;
        this.ByArcLength = ByArcLength;
    }
}

/// <summary>
/// A diagnostics request for the beatmap model.
/// </summary>
public sealed class DiagnoseBeatmapOptions
{
    /// <summary>
    /// The beatmap model.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// Initializes a new instance of DiagnoseBeatmapOptions.
    /// </summary>
    public DiagnoseBeatmapOptions() { }

    /// <summary>
    /// Initializes a new instance of DiagnoseBeatmapOptions with positional values.
    /// </summary>
    public DiagnoseBeatmapOptions(Beatmap Beatmap)
    {
        this.Beatmap = Beatmap;
    }
}

/// <summary>
/// A diagnostics request for the storyboard model.
/// </summary>
public sealed class DiagnoseStoryboardOptions
{
    /// <summary>
    /// The storyboard model.
    /// </summary>
    public Storyboard Storyboard { get; set; }

    /// <summary>
    /// Initializes a new instance of DiagnoseStoryboardOptions.
    /// </summary>
    public DiagnoseStoryboardOptions() { }

    /// <summary>
    /// Initializes a new instance of DiagnoseStoryboardOptions with positional values.
    /// </summary>
    public DiagnoseStoryboardOptions(Storyboard Storyboard)
    {
        this.Storyboard = Storyboard;
    }
}

/// <summary>
/// Scale a difficulty setting between min, mid and max across difficulty 0..10.
/// </summary>
public sealed class DifficultyRangeOptions
{
    /// <summary>
    /// The difficulty setting value in `0..=10`.
    /// </summary>
    public double Difficulty { get; set; }

    /// <summary>
    /// The output value at difficulty `10`.
    /// </summary>
    public double Max { get; set; }

    /// <summary>
    /// The output value at difficulty `5`.
    /// </summary>
    public double Mid { get; set; }

    /// <summary>
    /// The output value at difficulty `0`.
    /// </summary>
    public double Min { get; set; }

    /// <summary>
    /// Initializes a new instance of DifficultyRangeOptions.
    /// </summary>
    public DifficultyRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of DifficultyRangeOptions with positional values.
    /// </summary>
    public DifficultyRangeOptions(double Difficulty, double Max, double Mid, double Min)
    {
        this.Difficulty = Difficulty;
        this.Max = Max;
        this.Mid = Mid;
        this.Min = Min;
    }
}

/// <summary>
/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
/// </summary>
public sealed class EasingAmplifyBezierOptions
{
    /// <summary>
    /// The amplification amount (default `2`).
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingAmplifyBezierOptions.
    /// </summary>
    public EasingAmplifyBezierOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingAmplifyBezierOptions with positional values.
    /// </summary>
    public EasingAmplifyBezierOptions(double T, double X1, double X2, double Y1, double Y2)
    {
        this.T = T;
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
    }

    /// <summary>
    /// Initializes a new instance of EasingAmplifyBezierOptions with positional values.
    /// </summary>
    public EasingAmplifyBezierOptions(double T, double X1, double X2, double Y1, double Y2, double? Amount)
    {
        this.T = T;
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
        this.Amount = Amount;
    }
}

/// <summary>
/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
/// </summary>
public sealed class EasingAmplifyEasingOptions
{
    /// <summary>
    /// The amplification amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingAmplifyEasingOptions.
    /// </summary>
    public EasingAmplifyEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingAmplifyEasingOptions with positional values.
    /// </summary>
    public EasingAmplifyEasingOptions(double Amount, OsbEasing Easing, double T)
    {
        this.Amount = Amount;
        this.Easing = Easing;
        this.T = T;
    }
}

/// <summary>
/// Evaluate a cubic-bezier easing curve at normalized time t.
/// </summary>
public sealed class EasingBezierValueOptions
{
    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingBezierValueOptions.
    /// </summary>
    public EasingBezierValueOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingBezierValueOptions with positional values.
    /// </summary>
    public EasingBezierValueOptions(double T, double X1, double X2, double Y1, double Y2)
    {
        this.T = T;
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
    }
}

/// <summary>
/// Blend the outputs of two easing functions by an amount in 0..1.
/// </summary>
public sealed class EasingBlendEasingOptions
{
    /// <summary>
    /// The first easing.
    /// </summary>
    public OsbEasing A { get; set; }

    /// <summary>
    /// The blend amount (default `0.5`).
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The second easing.
    /// </summary>
    public OsbEasing B { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingBlendEasingOptions.
    /// </summary>
    public EasingBlendEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingBlendEasingOptions with positional values.
    /// </summary>
    public EasingBlendEasingOptions(OsbEasing A, OsbEasing B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }

    /// <summary>
    /// Initializes a new instance of EasingBlendEasingOptions with positional values.
    /// </summary>
    public EasingBlendEasingOptions(OsbEasing A, OsbEasing B, double T, double? Amount)
    {
        this.A = A;
        this.B = B;
        this.T = T;
        this.Amount = Amount;
    }
}

/// <summary>
/// Compose two easing functions as outer(inner(t)).
/// </summary>
public sealed class EasingComposeEasingOptions
{
    /// <summary>
    /// The inner easing.
    /// </summary>
    public OsbEasing Inner { get; set; }

    /// <summary>
    /// The outer easing.
    /// </summary>
    public OsbEasing Outer { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingComposeEasingOptions.
    /// </summary>
    public EasingComposeEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingComposeEasingOptions with positional values.
    /// </summary>
    public EasingComposeEasingOptions(OsbEasing Inner, OsbEasing Outer, double T)
    {
        this.Inner = Inner;
        this.Outer = Outer;
        this.T = T;
    }
}

/// <summary>
/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
/// </summary>
public sealed class EasingMirrorEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingMirrorEasingOptions.
    /// </summary>
    public EasingMirrorEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingMirrorEasingOptions with positional values.
    /// </summary>
    public EasingMirrorEasingOptions(OsbEasing Easing, double T)
    {
        this.Easing = Easing;
        this.T = T;
    }
}

/// <summary>
/// Run an easing forward over the first half and backward over the second.
/// </summary>
public sealed class EasingPingPongEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingPingPongEasingOptions.
    /// </summary>
    public EasingPingPongEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingPingPongEasingOptions with positional values.
    /// </summary>
    public EasingPingPongEasingOptions(OsbEasing Easing, double T)
    {
        this.Easing = Easing;
        this.T = T;
    }
}

/// <summary>
/// Evaluate a piecewise easing remap defined by segments.
/// </summary>
public sealed class EasingRemapEasingOptions
{
    /// <summary>
    /// The piecewise remap segments.
    /// </summary>
    public List<EasingSegment> Segments { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingRemapEasingOptions.
    /// </summary>
    public EasingRemapEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingRemapEasingOptions with positional values.
    /// </summary>
    public EasingRemapEasingOptions(List<EasingSegment> Segments, double T)
    {
        this.Segments = Segments;
        this.T = T;
    }
}

/// <summary>
/// Tile an easing function a number of times across normalized time.
/// </summary>
public sealed class EasingRepeatEasingOptions
{
    /// <summary>
    /// The repeat count (default `2`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingRepeatEasingOptions.
    /// </summary>
    public EasingRepeatEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingRepeatEasingOptions with positional values.
    /// </summary>
    public EasingRepeatEasingOptions(OsbEasing Easing, double T)
    {
        this.Easing = Easing;
        this.T = T;
    }

    /// <summary>
    /// Initializes a new instance of EasingRepeatEasingOptions with positional values.
    /// </summary>
    public EasingRepeatEasingOptions(OsbEasing Easing, double T, int? Count)
    {
        this.Easing = Easing;
        this.T = T;
        this.Count = Count;
    }
}

/// <summary>
/// Time-reverse an easing function while keeping the endpoints fixed.
/// </summary>
public sealed class EasingReverseEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingReverseEasingOptions.
    /// </summary>
    public EasingReverseEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingReverseEasingOptions with positional values.
    /// </summary>
    public EasingReverseEasingOptions(OsbEasing Easing, double T)
    {
        this.Easing = Easing;
        this.T = T;
    }
}

/// <summary>
/// Sample a cubic-bezier easing curve into a list of values.
/// </summary>
public sealed class EasingSampleBezierOptions
{
    /// <summary>
    /// The sample count (default `8`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingSampleBezierOptions.
    /// </summary>
    public EasingSampleBezierOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingSampleBezierOptions with positional values.
    /// </summary>
    public EasingSampleBezierOptions(double X1, double X2, double Y1, double Y2)
    {
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
    }

    /// <summary>
    /// Initializes a new instance of EasingSampleBezierOptions with positional values.
    /// </summary>
    public EasingSampleBezierOptions(double X1, double X2, double Y1, double Y2, int? Count)
    {
        this.X1 = X1;
        this.X2 = X2;
        this.Y1 = Y1;
        this.Y2 = Y2;
        this.Count = Count;
    }
}

/// <summary>
/// Sample a named easing function into a list of evenly spaced values.
/// </summary>
public sealed class EasingSampleEasingOptions
{
    /// <summary>
    /// The sample count (default `8`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingSampleEasingOptions.
    /// </summary>
    public EasingSampleEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingSampleEasingOptions with positional values.
    /// </summary>
    public EasingSampleEasingOptions(OsbEasing Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of EasingSampleEasingOptions with positional values.
    /// </summary>
    public EasingSampleEasingOptions(OsbEasing Easing, int? Count)
    {
        this.Easing = Easing;
        this.Count = Count;
    }
}

/// <summary>
/// Return the stagger offset for an element index and step.
/// </summary>
public sealed class EasingStaggerEasingOptions
{
    /// <summary>
    /// The stagger index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingStaggerEasingOptions.
    /// </summary>
    public EasingStaggerEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingStaggerEasingOptions with positional values.
    /// </summary>
    public EasingStaggerEasingOptions(int Index, double Step)
    {
        this.Index = Index;
        this.Step = Step;
    }
}

/// <summary>
/// Evaluate an easing over a subrange by remapping normalized time before applying it.
/// </summary>
public sealed class EasingStretchEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public OsbEasing Easing { get; set; }

    /// <summary>
    /// The remap range start.
    /// </summary>
    public double From { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The remap range end.
    /// </summary>
    public double To { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingStretchEasingOptions.
    /// </summary>
    public EasingStretchEasingOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingStretchEasingOptions with positional values.
    /// </summary>
    public EasingStretchEasingOptions(OsbEasing Easing, double From, double T, double To)
    {
        this.Easing = Easing;
        this.From = From;
        this.T = T;
        this.To = To;
    }
}

/// <summary>
/// A named-or-custom easing evaluation request.
/// </summary>
public sealed class EasingValueOptions
{
    /// <summary>
    /// The easing function or custom cubic-bezier curve.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The normalized time in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of EasingValueOptions.
    /// </summary>
    public EasingValueOptions() { }

    /// <summary>
    /// Initializes a new instance of EasingValueOptions with positional values.
    /// </summary>
    public EasingValueOptions(double T)
    {
        this.T = T;
    }

    /// <summary>
    /// Initializes a new instance of EasingValueOptions with positional values.
    /// </summary>
    public EasingValueOptions(double T, EasingValue Easing)
    {
        this.T = T;
        this.Easing = Easing;
    }
}

/// <summary>
/// An ellipse sampling request.
/// </summary>
public sealed class EllipseOptions
{
    /// <summary>
    /// The ellipse centre.
    /// </summary>
    public Vector2 Center { get; set; }

    /// <summary>
    /// The number of points (default `64`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The horizontal radius.
    /// </summary>
    public double RadiusX { get; set; }

    /// <summary>
    /// The vertical radius.
    /// </summary>
    public double RadiusY { get; set; }

    /// <summary>
    /// Initializes a new instance of EllipseOptions.
    /// </summary>
    public EllipseOptions() { }

    /// <summary>
    /// Initializes a new instance of EllipseOptions with positional values.
    /// </summary>
    public EllipseOptions(Vector2 Center, double RadiusX, double RadiusY)
    {
        this.Center = Center;
        this.RadiusX = RadiusX;
        this.RadiusY = RadiusY;
    }

    /// <summary>
    /// Initializes a new instance of EllipseOptions with positional values.
    /// </summary>
    public EllipseOptions(Vector2 Center, double RadiusX, double RadiusY, int? Count)
    {
        this.Center = Center;
        this.RadiusX = RadiusX;
        this.RadiusY = RadiusY;
        this.Count = Count;
    }
}

/// <summary>
/// An image-sequence encoding request (frames -&gt; video).
/// </summary>
public sealed class EncodeVideoOptions
{
    /// <summary>
    /// The video codec (default `libx264`).
    /// </summary>
    public VideoCodec? Codec { get; set; }

    /// <summary>
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    /// </summary>
    public int? Crf { get; set; }

    /// <summary>
    /// The frame rate.
    /// </summary>
    public double Fps { get; set; }

    /// <summary>
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    /// </summary>
    public string InputPattern { get; set; }

    /// <summary>
    /// The output video path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The output pixel format (default `yuv420p`).
    /// </summary>
    public PixelFormat? PixelFormat { get; set; }

    /// <summary>
    /// Initializes a new instance of EncodeVideoOptions.
    /// </summary>
    public EncodeVideoOptions() { }

    /// <summary>
    /// Initializes a new instance of EncodeVideoOptions with positional values.
    /// </summary>
    public EncodeVideoOptions(string InputPattern, string Output, double Fps)
    {
        this.InputPattern = InputPattern;
        this.Output = Output;
        this.Fps = Fps;
    }

    /// <summary>
    /// Initializes a new instance of EncodeVideoOptions with positional values.
    /// </summary>
    public EncodeVideoOptions(string InputPattern, string Output, double Fps, VideoCodec? Codec)
    {
        this.InputPattern = InputPattern;
        this.Output = Output;
        this.Fps = Fps;
        this.Codec = Codec;
    }

    /// <summary>
    /// Initializes a new instance of EncodeVideoOptions with positional values.
    /// </summary>
    public EncodeVideoOptions(string InputPattern, string Output, double Fps, VideoCodec? Codec, int? Crf)
    {
        this.InputPattern = InputPattern;
        this.Output = Output;
        this.Fps = Fps;
        this.Codec = Codec;
        this.Crf = Crf;
    }

    /// <summary>
    /// Initializes a new instance of EncodeVideoOptions with positional values.
    /// </summary>
    public EncodeVideoOptions(string InputPattern, string Output, double Fps, VideoCodec? Codec, int? Crf, PixelFormat? PixelFormat)
    {
        this.InputPattern = InputPattern;
        this.Output = Output;
        this.Fps = Fps;
        this.Codec = Codec;
        this.Crf = Crf;
        this.PixelFormat = PixelFormat;
    }
}

/// <summary>
/// A direct `.osb` export request from raw text.
/// </summary>
public sealed class ExportOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The `.osb` storyboard text to re-export.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of ExportOsbOptions.
    /// </summary>
    public ExportOsbOptions() { }

    /// <summary>
    /// Initializes a new instance of ExportOsbOptions with positional values.
    /// </summary>
    public ExportOsbOptions(string Text)
    {
        this.Text = Text;
    }

    /// <summary>
    /// Initializes a new instance of ExportOsbOptions with positional values.
    /// </summary>
    public ExportOsbOptions(string Text, ExportSettings ExportSettings)
    {
        this.Text = Text;
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// A request to export a beatmap as `.osu` text.
/// </summary>
public sealed class ExportOsuOptions
{
    /// <summary>
    /// The beatmap to serialize.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// Initializes a new instance of ExportOsuOptions.
    /// </summary>
    public ExportOsuOptions() { }

    /// <summary>
    /// Initializes a new instance of ExportOsuOptions with positional values.
    /// </summary>
    public ExportOsuOptions(Beatmap Beatmap)
    {
        this.Beatmap = Beatmap;
    }
}

/// <summary>
/// A direct `.osb` export request from a storyboard model.
/// </summary>
public sealed class ExportStoryboardOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The storyboard model to export.
    /// </summary>
    public Storyboard Storyboard { get; set; }

    /// <summary>
    /// Initializes a new instance of ExportStoryboardOptions.
    /// </summary>
    public ExportStoryboardOptions() { }

    /// <summary>
    /// Initializes a new instance of ExportStoryboardOptions with positional values.
    /// </summary>
    public ExportStoryboardOptions(Storyboard Storyboard)
    {
        this.Storyboard = Storyboard;
    }

    /// <summary>
    /// Initializes a new instance of ExportStoryboardOptions with positional values.
    /// </summary>
    public ExportStoryboardOptions(Storyboard Storyboard, ExportSettings ExportSettings)
    {
        this.Storyboard = Storyboard;
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// An audio-extraction request (media -&gt; audio file).
/// </summary>
public sealed class ExtractAudioOptions
{
    /// <summary>
    /// The input media path.
    /// </summary>
    public string Input { get; set; }

    /// <summary>
    /// The output audio path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// Initializes a new instance of ExtractAudioOptions.
    /// </summary>
    public ExtractAudioOptions() { }

    /// <summary>
    /// Initializes a new instance of ExtractAudioOptions with positional values.
    /// </summary>
    public ExtractAudioOptions(string Input, string Output)
    {
        this.Input = Input;
        this.Output = Output;
    }
}

/// <summary>
/// A frame-extraction request (video -&gt; image sequence).
/// </summary>
public sealed class ExtractFramesOptions
{
    /// <summary>
    /// The maximum number of frames to extract.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The end time in seconds (exclusive).
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The sampling rate (frames per second); defaults to the source rate.
    /// </summary>
    public double? Fps { get; set; }

    /// <summary>
    /// Scale frames to this height.
    /// </summary>
    public int? Height { get; set; }

    /// <summary>
    /// The input media path.
    /// </summary>
    public string Input { get; set; }

    /// <summary>
    /// The directory to write frames into.
    /// </summary>
    public string OutputDir { get; set; }

    /// <summary>
    /// The output pixel format (default `png` for frames).
    /// </summary>
    public PixelFormat? PixelFormat { get; set; }

    /// <summary>
    /// The start time in seconds.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Scale frames to this width.
    /// </summary>
    public int? Width { get; set; }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions.
    /// </summary>
    public ExtractFramesOptions() { }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End, double? Fps)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
        this.Fps = Fps;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
        this.Fps = Fps;
        this.Height = Height;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, PixelFormat? PixelFormat)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
        this.Fps = Fps;
        this.Height = Height;
        this.PixelFormat = PixelFormat;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, PixelFormat? PixelFormat, double? Start)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
        this.Fps = Fps;
        this.Height = Height;
        this.PixelFormat = PixelFormat;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of ExtractFramesOptions with positional values.
    /// </summary>
    public ExtractFramesOptions(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, PixelFormat? PixelFormat, double? Start, int? Width)
    {
        this.Input = Input;
        this.OutputDir = OutputDir;
        this.Count = Count;
        this.End = End;
        this.Fps = Fps;
        this.Height = Height;
        this.PixelFormat = PixelFormat;
        this.Start = Start;
        this.Width = Width;
    }
}

/// <summary>
/// Query the FFT frequency for an audio path or custom override.
/// </summary>
public sealed class FftFrequencyOptions
{
    /// <summary>
    /// A positive custom frequency override in hertz.
    /// </summary>
    public double? CustomFrequency { get; set; }

    /// <summary>
    /// Optional audio path (relative to the mapset root) to inspect.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of FftFrequencyOptions.
    /// </summary>
    public FftFrequencyOptions() { }

    /// <summary>
    /// Initializes a new instance of FftFrequencyOptions with positional values.
    /// </summary>
    public FftFrequencyOptions(double? CustomFrequency)
    {
        this.CustomFrequency = CustomFrequency;
    }

    /// <summary>
    /// Initializes a new instance of FftFrequencyOptions with positional values.
    /// </summary>
    public FftFrequencyOptions(double? CustomFrequency, string Path)
    {
        this.CustomFrequency = CustomFrequency;
        this.Path = Path;
    }
}

/// <summary>
/// An FFT request against a `.wav` file.
/// </summary>
public sealed class FftOptions
{
    /// <summary>
    /// A normalization cut-off fraction in `0..=1`.
    /// </summary>
    public double? Cutoff { get; set; }

    /// <summary>
    /// The easing applied across the bins.
    /// </summary>
    public OsbEasing? Easing { get; set; }

    /// <summary>
    /// Number of raw FFT floating-point values (default 1024).
    /// </summary>
    public int? FloatingPointValues { get; set; }

    /// <summary>
    /// A frequency cut-off in hertz.
    /// </summary>
    public double? FrequencyCutoff { get; set; }

    /// <summary>
    /// Output length multiplier (source default 10 for advanced sampling).
    /// </summary>
    public int? LengthMultiplier { get; set; }

    /// <summary>
    /// Number of frequency bins.
    /// </summary>
    public int? Magnitudes { get; set; }

    /// <summary>
    /// Path to the audio file.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Whether to duplicate each bin into separate channel values.
    /// </summary>
    public bool? SplitChannels { get; set; }

    /// <summary>
    /// Spectrum stretch factor (1.0 by default).
    /// </summary>
    public double? Stretch { get; set; }

    /// <summary>
    /// Sample time in milliseconds.
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// Initializes a new instance of FftOptions.
    /// </summary>
    public FftOptions() { }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path)
    {
        this.Path = Path;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Magnitudes = Magnitudes;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Magnitudes = Magnitudes;
        this.SplitChannels = SplitChannels;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels, double? Stretch)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Magnitudes = Magnitudes;
        this.SplitChannels = SplitChannels;
        this.Stretch = Stretch;
    }

    /// <summary>
    /// Initializes a new instance of FftOptions with positional values.
    /// </summary>
    public FftOptions(string Path, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, int? Magnitudes, bool? SplitChannels, double? Stretch, double? Time)
    {
        this.Path = Path;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Magnitudes = Magnitudes;
        this.SplitChannels = SplitChannels;
        this.Stretch = Stretch;
        this.Time = Time;
    }
}

/// <summary>
/// A curve-fitting request: approximate a polyline with cubic Béziers.
/// </summary>
public sealed class FitOptions
{
    /// <summary>
    /// The points to fit.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The maximum allowed deviation.
    /// </summary>
    public double Tolerance { get; set; }

    /// <summary>
    /// Initializes a new instance of FitOptions.
    /// </summary>
    public FitOptions() { }

    /// <summary>
    /// Initializes a new instance of FitOptions with positional values.
    /// </summary>
    public FitOptions(List<Vector2> Points, double Tolerance)
    {
        this.Points = Points;
        this.Tolerance = Tolerance;
    }
}

/// <summary>
/// A generator runtime difficulty assignment request.
/// </summary>
public sealed class GeneratorAssignDifficultyOptions
{
    /// <summary>
    /// The `.osu` beatmap difficulty to assign.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The target mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// Whether to activate the difficulty (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignDifficultyOptions.
    /// </summary>
    public GeneratorAssignDifficultyOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignDifficultyOptions with positional values.
    /// </summary>
    public GeneratorAssignDifficultyOptions(Beatmap Beatmap)
    {
        this.Beatmap = Beatmap;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignDifficultyOptions with positional values.
    /// </summary>
    public GeneratorAssignDifficultyOptions(Beatmap Beatmap, string Mapset)
    {
        this.Beatmap = Beatmap;
        this.Mapset = Mapset;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignDifficultyOptions with positional values.
    /// </summary>
    public GeneratorAssignDifficultyOptions(Beatmap Beatmap, string Mapset, bool? Select)
    {
        this.Beatmap = Beatmap;
        this.Mapset = Mapset;
        this.Select = Select;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignDifficultyOptions with positional values.
    /// </summary>
    public GeneratorAssignDifficultyOptions(Beatmap Beatmap, string Mapset, bool? Select, int? Timeline)
    {
        this.Beatmap = Beatmap;
        this.Mapset = Mapset;
        this.Select = Select;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// A generator runtime mapset assignment request.
/// </summary>
public sealed class GeneratorAssignMapsetOptions
{
    /// <summary>
    /// The mapset to assign.
    /// </summary>
    public Mapset Mapset { get; set; }

    /// <summary>
    /// Whether to activate the mapset (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignMapsetOptions.
    /// </summary>
    public GeneratorAssignMapsetOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignMapsetOptions with positional values.
    /// </summary>
    public GeneratorAssignMapsetOptions(Mapset Mapset)
    {
        this.Mapset = Mapset;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignMapsetOptions with positional values.
    /// </summary>
    public GeneratorAssignMapsetOptions(Mapset Mapset, bool? Select)
    {
        this.Mapset = Mapset;
        this.Select = Select;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorAssignMapsetOptions with positional values.
    /// </summary>
    public GeneratorAssignMapsetOptions(Mapset Mapset, bool? Select, int? Timeline)
    {
        this.Mapset = Mapset;
        this.Select = Select;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Create a 2D camera value for a generator runtime.
/// </summary>
public sealed class GeneratorCamera2dCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional camera name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera2dCreateOptions.
    /// </summary>
    public GeneratorCamera2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera2dCreateOptions with positional values.
    /// </summary>
    public GeneratorCamera2dCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera2dCreateOptions with positional values.
    /// </summary>
    public GeneratorCamera2dCreateOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// Create a 3D camera value for a generator runtime.
/// </summary>
public sealed class GeneratorCamera3dCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The 3D projection kind (default perspective).
    /// </summary>
    public Camera3dKind? Kind { get; set; }

    /// <summary>
    /// An optional camera name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera3dCreateOptions.
    /// </summary>
    public GeneratorCamera3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera3dCreateOptions with positional values.
    /// </summary>
    public GeneratorCamera3dCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera3dCreateOptions with positional values.
    /// </summary>
    public GeneratorCamera3dCreateOptions(int? Index, Camera3dKind? Kind)
    {
        this.Index = Index;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorCamera3dCreateOptions with positional values.
    /// </summary>
    public GeneratorCamera3dCreateOptions(int? Index, Camera3dKind? Kind, string Name)
    {
        this.Index = Index;
        this.Kind = Kind;
        this.Name = Name;
    }
}

/// <summary>
/// Configure generator context paths and metadata.
/// </summary>
public class GeneratorContextOptions
{
    /// <summary>
    /// The script base identifier.
    /// </summary>
    public string BaseName { get; set; }

    /// <summary>
    /// The filesystem context (`native` or `memory`; default `native`).
    /// </summary>
    public FilesystemContext? Filesystem { get; set; }

    /// <summary>
    /// The storyboard height in pixels (default `480`).
    /// </summary>
    public double? Height { get; set; }

    /// <summary>
    /// The mapset root directory.
    /// </summary>
    public string MapsetPath { get; set; }

    /// <summary>
    /// Whether the effect is marked multithreaded.
    /// </summary>
    public bool? Multithreaded { get; set; }

    /// <summary>
    /// The script name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The project root directory.
    /// </summary>
    public string ProjectPath { get; set; }

    /// <summary>
    /// Optionally reseed the deterministic RNG.
    /// </summary>
    public int? RandomSeed { get; set; }

    /// <summary>
    /// The storyboard folder name.
    /// </summary>
    public string StoryboardFolder { get; set; }

    /// <summary>
    /// The storyboard width in pixels (default `640`).
    /// </summary>
    public double? Width { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions.
    /// </summary>
    public GeneratorContextOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName)
    {
        this.BaseName = BaseName;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
        this.Name = Name;
        this.ProjectPath = ProjectPath;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
        this.Name = Name;
        this.ProjectPath = ProjectPath;
        this.RandomSeed = RandomSeed;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed, string StoryboardFolder)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
        this.Name = Name;
        this.ProjectPath = ProjectPath;
        this.RandomSeed = RandomSeed;
        this.StoryboardFolder = StoryboardFolder;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorContextOptions with positional values.
    /// </summary>
    public GeneratorContextOptions(string BaseName, FilesystemContext? Filesystem, double? Height, string MapsetPath, bool? Multithreaded, string Name, string ProjectPath, int? RandomSeed, string StoryboardFolder, double? Width)
    {
        this.BaseName = BaseName;
        this.Filesystem = Filesystem;
        this.Height = Height;
        this.MapsetPath = MapsetPath;
        this.Multithreaded = Multithreaded;
        this.Name = Name;
        this.ProjectPath = ProjectPath;
        this.RandomSeed = RandomSeed;
        this.StoryboardFolder = StoryboardFolder;
        this.Width = Width;
    }
}

/// <summary>
/// A generator runtime difficulty selection request.
/// </summary>
public sealed class GeneratorSelectDifficultyOptions
{
    /// <summary>
    /// The difficulty name (`.osu` `version`) to activate.
    /// </summary>
    public string Difficulty { get; set; }

    /// <summary>
    /// The mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectDifficultyOptions.
    /// </summary>
    public GeneratorSelectDifficultyOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectDifficultyOptions with positional values.
    /// </summary>
    public GeneratorSelectDifficultyOptions(string Difficulty)
    {
        this.Difficulty = Difficulty;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectDifficultyOptions with positional values.
    /// </summary>
    public GeneratorSelectDifficultyOptions(string Difficulty, string Mapset)
    {
        this.Difficulty = Difficulty;
        this.Mapset = Mapset;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectDifficultyOptions with positional values.
    /// </summary>
    public GeneratorSelectDifficultyOptions(string Difficulty, string Mapset, int? Timeline)
    {
        this.Difficulty = Difficulty;
        this.Mapset = Mapset;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// A generator runtime mapset selection request.
/// </summary>
public sealed class GeneratorSelectMapsetOptions
{
    /// <summary>
    /// The mapset name to activate.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectMapsetOptions.
    /// </summary>
    public GeneratorSelectMapsetOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectMapsetOptions with positional values.
    /// </summary>
    public GeneratorSelectMapsetOptions(string Name)
    {
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorSelectMapsetOptions with positional values.
    /// </summary>
    public GeneratorSelectMapsetOptions(string Name, int? Timeline)
    {
        this.Name = Name;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Wire request for `Generator.createTimeline` with its payload fields.
/// </summary>
public sealed class GeneratorTimelineCreateOptions
{
    /// <summary>
    /// The timeline's selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional label for the timeline.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineCreateOptions.
    /// </summary>
    public GeneratorTimelineCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineCreateOptions with positional values.
    /// </summary>
    public GeneratorTimelineCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineCreateOptions with positional values.
    /// </summary>
    public GeneratorTimelineCreateOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// A generator runtime timeline context info query.
/// </summary>
public sealed class GeneratorTimelineInfoOptions
{
    /// <summary>
    /// The time in milliseconds used for the BPM sample (default `0`).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineInfoOptions.
    /// </summary>
    public GeneratorTimelineInfoOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineInfoOptions with positional values.
    /// </summary>
    public GeneratorTimelineInfoOptions(double? Time)
    {
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineInfoOptions with positional values.
    /// </summary>
    public GeneratorTimelineInfoOptions(double? Time, int? Timeline)
    {
        this.Time = Time;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// A generator runtime timeline reference/selection request.
/// </summary>
public sealed class GeneratorTimelineSelectOptions
{
    /// <summary>
    /// The timeline index to select (by list position when `name` is absent).
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The timeline name to select.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineSelectOptions.
    /// </summary>
    public GeneratorTimelineSelectOptions() { }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineSelectOptions with positional values.
    /// </summary>
    public GeneratorTimelineSelectOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of GeneratorTimelineSelectOptions with positional values.
    /// </summary>
    public GeneratorTimelineSelectOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// An FFT request against the runtime's loaded audio.
/// </summary>
public sealed class GetFftOptions
{
    /// <summary>
    /// A normalization cut-off fraction in `0..=1`.
    /// </summary>
    public double? Cutoff { get; set; }

    /// <summary>
    /// The easing applied across the bins.
    /// </summary>
    public OsbEasing? Easing { get; set; }

    /// <summary>
    /// Number of raw FFT floating-point values (default 1024).
    /// </summary>
    public int? FloatingPointValues { get; set; }

    /// <summary>
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    /// </summary>
    public double? FrequencyCutoff { get; set; }

    /// <summary>
    /// Output length multiplier (source default 10 for advanced sampling).
    /// </summary>
    public int? LengthMultiplier { get; set; }

    /// <summary>
    /// Number of frequency bins.
    /// </summary>
    public int Magnitudes { get; set; }

    /// <summary>
    /// Optional audio path (relative to the mapset root) to sample instead of
    /// the loaded audio.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Whether to duplicate each bin into separate channel values.
    /// </summary>
    public bool? SplitChannels { get; set; }

    /// <summary>
    /// Spectrum stretch factor (1.0 by default).
    /// </summary>
    public double? Stretch { get; set; }

    /// <summary>
    /// Sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of GetFftOptions.
    /// </summary>
    public GetFftOptions() { }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Path = Path;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Path = Path;
        this.SplitChannels = SplitChannels;
    }

    /// <summary>
    /// Initializes a new instance of GetFftOptions with positional values.
    /// </summary>
    public GetFftOptions(double Time, int Magnitudes, double? Cutoff, OsbEasing? Easing, int? FloatingPointValues, double? FrequencyCutoff, int? LengthMultiplier, string Path, bool? SplitChannels, double? Stretch)
    {
        this.Time = Time;
        this.Magnitudes = Magnitudes;
        this.Cutoff = Cutoff;
        this.Easing = Easing;
        this.FloatingPointValues = FloatingPointValues;
        this.FrequencyCutoff = FrequencyCutoff;
        this.LengthMultiplier = LengthMultiplier;
        this.Path = Path;
        this.SplitChannels = SplitChannels;
        this.Stretch = Stretch;
    }
}

/// <summary>
/// The anchor offset for an origin.
/// </summary>
public sealed class GetOriginVectorOptions
{
    /// <summary>
    /// The sprite height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The sprite width.
    /// </summary>
    public double Width { get; set; }

    /// <summary>
    /// Initializes a new instance of GetOriginVectorOptions.
    /// </summary>
    public GetOriginVectorOptions() { }

    /// <summary>
    /// Initializes a new instance of GetOriginVectorOptions with positional values.
    /// </summary>
    public GetOriginVectorOptions(OsbOrigin Origin, double Width, double Height)
    {
        this.Origin = Origin;
        this.Width = Width;
        this.Height = Height;
    }
}

/// <summary>
/// Record a depth index on a group.
/// </summary>
public sealed class GroupAddIndexOptions
{
    /// <summary>
    /// The index to record.
    /// </summary>
    public double Index { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupAddIndexOptions.
    /// </summary>
    public GroupAddIndexOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupAddIndexOptions with positional values.
    /// </summary>
    public GroupAddIndexOptions(double Index)
    {
        this.Index = Index;
    }
}

/// <summary>
/// Check whether a group's sampled bounds intersect the screen.
/// </summary>
public sealed class GroupBoundsOptions
{
    /// <summary>
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    /// </summary>
    public Box2 Bounds { get; set; }

    /// <summary>
    /// An additional origin offset in texture pixels.
    /// </summary>
    public Vector2 OriginOffset { get; set; }

    /// <summary>
    /// The group bitmap size in pixels.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupBoundsOptions.
    /// </summary>
    public GroupBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupBoundsOptions with positional values.
    /// </summary>
    public GroupBoundsOptions(Vector2 Size, double Time)
    {
        this.Size = Size;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of GroupBoundsOptions with positional values.
    /// </summary>
    public GroupBoundsOptions(Vector2 Size, double Time, Box2 Bounds)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
    }

    /// <summary>
    /// Initializes a new instance of GroupBoundsOptions with positional values.
    /// </summary>
    public GroupBoundsOptions(Vector2 Size, double Time, Box2 Bounds, Vector2 OriginOffset)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
        this.OriginOffset = OriginOffset;
    }
}

/// <summary>
/// Move a group to another osu! layer (`ChangePosition`).
/// </summary>
public sealed class GroupChangePositionOptions
{
    /// <summary>
    /// The destination osu! layer.
    /// </summary>
    public OsbLayer OsbLayer { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupChangePositionOptions.
    /// </summary>
    public GroupChangePositionOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupChangePositionOptions with positional values.
    /// </summary>
    public GroupChangePositionOptions(OsbLayer OsbLayer)
    {
        this.OsbLayer = OsbLayer;
    }
}

/// <summary>
/// Clear commands of one kind on a group, optionally within a time range.
/// </summary>
public sealed class GroupClearCommandsOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The command kind to clear.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupClearCommandsOptions.
    /// </summary>
    public GroupClearCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupClearCommandsOptions with positional values.
    /// </summary>
    public GroupClearCommandsOptions(StoryboardCommandKind Kind)
    {
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of GroupClearCommandsOptions with positional values.
    /// </summary>
    public GroupClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of GroupClearCommandsOptions with positional values.
    /// </summary>
    public GroupClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut, double? FromTime)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of GroupClearCommandsOptions with positional values.
    /// </summary>
    public GroupClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut, double? FromTime, double? ToTime)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// Clear all commands on a group, optionally within a time range.
/// </summary>
public sealed class GroupClearOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupClearOptions.
    /// </summary>
    public GroupClearOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupClearOptions with positional values.
    /// </summary>
    public GroupClearOptions(bool? CleanCut)
    {
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of GroupClearOptions with positional values.
    /// </summary>
    public GroupClearOptions(bool? CleanCut, double? FromTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of GroupClearOptions with positional values.
    /// </summary>
    public GroupClearOptions(bool? CleanCut, double? FromTime, double? ToTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// Append a transform command to a group.
/// </summary>
public sealed class GroupCommandOptions
{
    /// <summary>
    /// The easing function or custom cubic-bezier curve.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The typed end value (scalar, point, color or parameter).
    /// </summary>
    public CommandValue End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public CommandRequestKind Kind { get; set; }

    /// <summary>
    /// The parameter kind for a `parameter` command.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The typed start value (scalar, point, color or parameter).
    /// </summary>
    public CommandValue Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions.
    /// </summary>
    public GroupCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions with positional values.
    /// </summary>
    public GroupCommandOptions(CommandRequestKind Kind, double StartTime, double EndTime)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions with positional values.
    /// </summary>
    public GroupCommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions with positional values.
    /// </summary>
    public GroupCommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions with positional values.
    /// </summary>
    public GroupCommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start, CommandValue End)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of GroupCommandOptions with positional values.
    /// </summary>
    public GroupCommandOptions(CommandRequestKind Kind, double StartTime, double EndTime, EasingValue Easing, CommandValue Start, CommandValue End, ParameterType? Parameter)
    {
        this.Kind = Kind;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Easing = Easing;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
    }
}

/// <summary>
/// Update a group's initial transform state.
/// </summary>
public sealed class GroupInitialStateOptions
{
    /// <summary>
    /// The new initial additive flag.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The new initial origin anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The new initial color tint.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The new initial horizontal-flip flag.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// The new initial vertical-flip flag.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The new initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The new initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The new initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The new initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions.
    /// </summary>
    public GroupInitialStateOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH, bool? FlipV, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Opacity = Opacity;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Opacity = Opacity;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of GroupInitialStateOptions with positional values.
    /// </summary>
    public GroupInitialStateOptions(bool? Additive, Vector2 Anchor, Color4 Color, bool? FlipH, bool? FlipV, double? Opacity, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Opacity = Opacity;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }
}

/// <summary>
/// Set a group's reverse-depth flag.
/// </summary>
public sealed class GroupReverseDepthOptions
{
    /// <summary>
    /// Whether children are emitted in reverse order.
    /// </summary>
    public bool Value { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupReverseDepthOptions.
    /// </summary>
    public GroupReverseDepthOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupReverseDepthOptions with positional values.
    /// </summary>
    public GroupReverseDepthOptions(bool Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Sample a group's transform at a time.
/// </summary>
public sealed class GroupTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of GroupTimeOptions.
    /// </summary>
    public GroupTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of GroupTimeOptions with positional values.
    /// </summary>
    public GroupTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A motion-graphics helper call: a helper `name` plus its input.
/// </summary>
public sealed class HelperOptions
{
    /// <summary>
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    /// </summary>
    public object Input { get; set; }

    /// <summary>
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of HelperOptions.
    /// </summary>
    public HelperOptions() { }

    /// <summary>
    /// Initializes a new instance of HelperOptions with positional values.
    /// </summary>
    public HelperOptions(string Name)
    {
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of HelperOptions with positional values.
    /// </summary>
    public HelperOptions(string Name, object Input)
    {
        this.Name = Name;
        this.Input = Input;
    }
}

/// <summary>
/// An image processing request: read `path`, apply `options`, write `output`.
/// </summary>
public sealed class ImageProcessOptions
{
    /// <summary>
    /// The processing options.
    /// </summary>
    public ImageOptions Options { get; set; }

    /// <summary>
    /// The output file path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The input file path.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of ImageProcessOptions.
    /// </summary>
    public ImageProcessOptions() { }

    /// <summary>
    /// Initializes a new instance of ImageProcessOptions with positional values.
    /// </summary>
    public ImageProcessOptions(ImageOptions Options, string Output, string Path)
    {
        this.Options = Options;
        this.Output = Output;
        this.Path = Path;
    }
}

/// <summary>
/// Whether a rotated sprite's bounding box intersects the widescreen
/// storyboard area.
/// </summary>
public sealed class InScreenBoundsOptions
{
    /// <summary>
    /// The anchor offset (from `GetOriginVector`).
    /// </summary>
    public Vector2 Origin { get; set; }

    /// <summary>
    /// The sprite centre position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The rotation in radians.
    /// </summary>
    public double Rotation { get; set; }

    /// <summary>
    /// The sprite size.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// Initializes a new instance of InScreenBoundsOptions.
    /// </summary>
    public InScreenBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of InScreenBoundsOptions with positional values.
    /// </summary>
    public InScreenBoundsOptions(Vector2 Position, Vector2 Size, double Rotation, Vector2 Origin)
    {
        this.Position = Position;
        this.Size = Size;
        this.Rotation = Rotation;
        this.Origin = Origin;
    }
}

/// <summary>
/// A request to copy or rename a path.
/// </summary>
public sealed class IoTransferOptions
{
    /// <summary>
    /// The source path.
    /// </summary>
    public string From { get; set; }

    /// <summary>
    /// The destination path.
    /// </summary>
    public string To { get; set; }

    /// <summary>
    /// Initializes a new instance of IoTransferOptions.
    /// </summary>
    public IoTransferOptions() { }

    /// <summary>
    /// Initializes a new instance of IoTransferOptions with positional values.
    /// </summary>
    public IoTransferOptions(string From, string To)
    {
        this.From = From;
        this.To = To;
    }
}

/// <summary>
/// A request to write raw bytes to a file.
/// </summary>
public sealed class IoWriteOptions
{
    /// <summary>
    /// The bytes to write.
    /// </summary>
    public List<int> Content { get; set; }

    /// <summary>
    /// The destination file path.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of IoWriteOptions.
    /// </summary>
    public IoWriteOptions() { }

    /// <summary>
    /// Initializes a new instance of IoWriteOptions with positional values.
    /// </summary>
    public IoWriteOptions(List<int> Content, string Path)
    {
        this.Content = Content;
        this.Path = Path;
    }
}

/// <summary>
/// A request to write UTF-8 text to a file.
/// </summary>
public sealed class IoWriteTextOptions
{
    /// <summary>
    /// The UTF-8 text to write.
    /// </summary>
    public string Content { get; set; }

    /// <summary>
    /// The destination file path.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of IoWriteTextOptions.
    /// </summary>
    public IoWriteTextOptions() { }

    /// <summary>
    /// Initializes a new instance of IoWriteTextOptions with positional values.
    /// </summary>
    public IoWriteTextOptions(string Content, string Path)
    {
        this.Content = Content;
        this.Path = Path;
    }
}

/// <summary>
/// Snap keyframe times to a beat grid with optional offset and subdivision.
/// </summary>
public sealed class KeyframeAlignKeyframesOptions
{
    /// <summary>
    /// The alignment beat duration.
    /// </summary>
    public double? Beat { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The alignment offset.
    /// </summary>
    public double? Offset { get; set; }

    /// <summary>
    /// The alignment subdivision.
    /// </summary>
    public int? Subdivision { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions.
    /// </summary>
    public KeyframeAlignKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat)
    {
        this.Beat = Beat;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat, Channel2d Channel)
    {
        this.Beat = Beat;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Beat = Beat;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Beat = Beat;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Offset)
    {
        this.Beat = Beat;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Offset = Offset;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeAlignKeyframesOptions with positional values.
    /// </summary>
    public KeyframeAlignKeyframesOptions(double? Beat, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Offset, int? Subdivision)
    {
        this.Beat = Beat;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Offset = Offset;
        this.Subdivision = Subdivision;
    }
}

/// <summary>
/// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
/// </summary>
public sealed class KeyframeEaseKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions.
    /// </summary>
    public KeyframeEaseKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeEaseKeyframesOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeEaseKeyframesOptions(EasingValue Easing, Channel2d Channel)
    {
        this.Easing = Easing;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeEaseKeyframesOptions(EasingValue Easing, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Easing = Easing;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeEaseKeyframesOptions(EasingValue Easing, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Easing = Easing;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeEaseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeEaseKeyframesOptions(EasingValue Easing, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, int? Samples)
    {
        this.Easing = Easing;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Samples = Samples;
    }
}

/// <summary>
/// Collapse a keyframe channel to a constant value using the chosen mode.
/// </summary>
public sealed class KeyframeFlattenOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public ChannelAxis? Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The flatten mode.
    /// </summary>
    public FlattenMode? Mode { get; set; }

    /// <summary>
    /// The constant value when `mode` is `value`.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions.
    /// </summary>
    public KeyframeFlattenOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis)
    {
        this.Axis = Axis;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis, Channel2d Channel)
    {
        this.Axis = Axis;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, FlattenMode? Mode)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Mode = Mode;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeFlattenOptions with positional values.
    /// </summary>
    public KeyframeFlattenOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, FlattenMode? Mode, double? Value)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Mode = Mode;
        this.Value = Value;
    }
}

/// <summary>
/// Repeat a keyframe channel several times, optionally ping-ponging copies.
/// </summary>
public sealed class KeyframeLoopKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Whether repeats ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions.
    /// </summary>
    public KeyframeLoopKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind, bool? PingPong)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
        this.PingPong = PingPong;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeLoopKeyframesOptions with positional values.
    /// </summary>
    public KeyframeLoopKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind, bool? PingPong, double? Start)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
        this.PingPong = PingPong;
        this.Start = Start;
    }
}

/// <summary>
/// Blend a second keyframe channel into the first by the requested amount.
/// </summary>
public sealed class KeyframeMergeKeyframesOptions
{
    /// <summary>
    /// The merge amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The second keyframe channel.
    /// </summary>
    public Channel2d Other { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions.
    /// </summary>
    public KeyframeMergeKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions with positional values.
    /// </summary>
    public KeyframeMergeKeyframesOptions(Channel2d Other)
    {
        this.Other = Other;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions with positional values.
    /// </summary>
    public KeyframeMergeKeyframesOptions(Channel2d Other, double? Amount)
    {
        this.Other = Other;
        this.Amount = Amount;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions with positional values.
    /// </summary>
    public KeyframeMergeKeyframesOptions(Channel2d Other, double? Amount, Channel2d Channel)
    {
        this.Other = Other;
        this.Amount = Amount;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions with positional values.
    /// </summary>
    public KeyframeMergeKeyframesOptions(Channel2d Other, double? Amount, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Other = Other;
        this.Amount = Amount;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMergeKeyframesOptions with positional values.
    /// </summary>
    public KeyframeMergeKeyframesOptions(Channel2d Other, double? Amount, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Other = Other;
        this.Amount = Amount;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }
}

/// <summary>
/// Reflect keyframe values about a pivot value.
/// </summary>
public sealed class KeyframeMirrorOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public ChannelAxis? Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The mirror pivot value.
    /// </summary>
    public double? Pivot { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions.
    /// </summary>
    public KeyframeMirrorOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions with positional values.
    /// </summary>
    public KeyframeMirrorOptions(ChannelAxis? Axis)
    {
        this.Axis = Axis;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions with positional values.
    /// </summary>
    public KeyframeMirrorOptions(ChannelAxis? Axis, Channel2d Channel)
    {
        this.Axis = Axis;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions with positional values.
    /// </summary>
    public KeyframeMirrorOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions with positional values.
    /// </summary>
    public KeyframeMirrorOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeMirrorOptions with positional values.
    /// </summary>
    public KeyframeMirrorOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Pivot)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Pivot = Pivot;
    }
}

/// <summary>
/// Offset keyframe values by a scalar delta or a delta channel.
/// </summary>
public sealed class KeyframeOffsetKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The offset delta.
    /// </summary>
    public double? Delta { get; set; }

    /// <summary>
    /// A delta channel for offsetting.
    /// </summary>
    public Channel2d DeltaChannel { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions.
    /// </summary>
    public KeyframeOffsetKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions with positional values.
    /// </summary>
    public KeyframeOffsetKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions with positional values.
    /// </summary>
    public KeyframeOffsetKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions with positional values.
    /// </summary>
    public KeyframeOffsetKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? Delta)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Delta = Delta;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions with positional values.
    /// </summary>
    public KeyframeOffsetKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? Delta, Channel2d DeltaChannel)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Delta = Delta;
        this.DeltaChannel = DeltaChannel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeOffsetKeyframesOptions with positional values.
    /// </summary>
    public KeyframeOffsetKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? Delta, Channel2d DeltaChannel, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Delta = Delta;
        this.DeltaChannel = DeltaChannel;
        this.Kind = Kind;
    }
}

/// <summary>
/// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
/// </summary>
public sealed class KeyframePulseOptions
{
    /// <summary>
    /// The pulse amplitude.
    /// </summary>
    public double? Amplitude { get; set; }

    /// <summary>
    /// The pulse base value.
    /// </summary>
    public double? Base { get; set; }

    /// <summary>
    /// The pulse duration.
    /// </summary>
    public double? Duration { get; set; }

    /// <summary>
    /// The pulse frequency.
    /// </summary>
    public double? Frequency { get; set; }

    /// <summary>
    /// The pulse phase.
    /// </summary>
    public double? Phase { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions.
    /// </summary>
    public KeyframePulseOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude)
    {
        this.Amplitude = Amplitude;
    }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude, double? Base)
    {
        this.Amplitude = Amplitude;
        this.Base = Base;
    }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude, double? Base, double? Duration)
    {
        this.Amplitude = Amplitude;
        this.Base = Base;
        this.Duration = Duration;
    }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude, double? Base, double? Duration, double? Frequency)
    {
        this.Amplitude = Amplitude;
        this.Base = Base;
        this.Duration = Duration;
        this.Frequency = Frequency;
    }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude, double? Base, double? Duration, double? Frequency, double? Phase)
    {
        this.Amplitude = Amplitude;
        this.Base = Base;
        this.Duration = Duration;
        this.Frequency = Frequency;
        this.Phase = Phase;
    }

    /// <summary>
    /// Initializes a new instance of KeyframePulseOptions with positional values.
    /// </summary>
    public KeyframePulseOptions(double? Amplitude, double? Base, double? Duration, double? Frequency, double? Phase, double? Step)
    {
        this.Amplitude = Amplitude;
        this.Base = Base;
        this.Duration = Duration;
        this.Frequency = Frequency;
        this.Phase = Phase;
        this.Step = Step;
    }
}

/// <summary>
/// Add seeded jitter to keyframe values within the requested range and step.
/// </summary>
public sealed class KeyframeRandomizeOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public ChannelAxis? Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The randomization maximum.
    /// </summary>
    public double? Max { get; set; }

    /// <summary>
    /// The randomization minimum.
    /// </summary>
    public double? Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions.
    /// </summary>
    public KeyframeRandomizeOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis)
    {
        this.Axis = Axis;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel)
    {
        this.Axis = Axis;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Max)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Max = Max;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Max, double? Min)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Max = Max;
        this.Min = Min;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Max, double? Min, int? Seed)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRandomizeOptions with positional values.
    /// </summary>
    public KeyframeRandomizeOptions(ChannelAxis? Axis, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, double? Max, double? Min, int? Seed, double? Step)
    {
        this.Axis = Axis;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
        this.Step = Step;
    }
}

/// <summary>
/// Repeat a keyframe channel several times across a time span.
/// </summary>
public sealed class KeyframeRepeatKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Whether repeats ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions.
    /// </summary>
    public KeyframeRepeatKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind, bool? PingPong)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
        this.PingPong = PingPong;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeRepeatKeyframesOptions with positional values.
    /// </summary>
    public KeyframeRepeatKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, double? End, StoryboardCommandKind? Kind, bool? PingPong, double? Start)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.End = End;
        this.Kind = Kind;
        this.PingPong = PingPong;
        this.Start = Start;
    }
}

/// <summary>
/// Resample a keyframe channel to a fixed time step or sample count.
/// </summary>
public sealed class KeyframeResampleKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions.
    /// </summary>
    public KeyframeResampleKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeResampleKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeResampleKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeResampleKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeResampleKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeResampleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeResampleKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Count, StoryboardCommandKind? Kind, double? Step)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Count = Count;
        this.Kind = Kind;
        this.Step = Step;
    }
}

/// <summary>
/// Reverse keyframe timing within a time range while preserving values.
/// </summary>
public sealed class KeyframeReverseKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions.
    /// </summary>
    public KeyframeReverseKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeReverseKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeReverseKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeReverseKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? End)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeReverseKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeReverseKeyframesOptions with positional values.
    /// </summary>
    public KeyframeReverseKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, double? End, StoryboardCommandKind? Kind, double? Start)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.End = End;
        this.Kind = Kind;
        this.Start = Start;
    }
}

/// <summary>
/// Multiply keyframe values by a scaling factor.
/// </summary>
public sealed class KeyframeScaleKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeScaleKeyframesOptions.
    /// </summary>
    public KeyframeScaleKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeScaleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeScaleKeyframesOptions(double Factor)
    {
        this.Factor = Factor;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScaleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeScaleKeyframesOptions(double Factor, Channel2d Channel)
    {
        this.Factor = Factor;
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScaleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeScaleKeyframesOptions(double Factor, Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Factor = Factor;
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScaleKeyframesOptions with positional values.
    /// </summary>
    public KeyframeScaleKeyframesOptions(double Factor, Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Factor = Factor;
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }
}

/// <summary>
/// Generate seeded scattered 3D points around a center with a spread.
/// </summary>
public sealed class KeyframeScatterOptions
{
    /// <summary>
    /// The point count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The maximum corner.
    /// </summary>
    public Vector4 Max { get; set; }

    /// <summary>
    /// The minimum corner.
    /// </summary>
    public Vector4 Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The scatter spread.
    /// </summary>
    public double? Spread { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions.
    /// </summary>
    public KeyframeScatterOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions with positional values.
    /// </summary>
    public KeyframeScatterOptions(int? Count)
    {
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions with positional values.
    /// </summary>
    public KeyframeScatterOptions(int? Count, Vector4 Max)
    {
        this.Count = Count;
        this.Max = Max;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions with positional values.
    /// </summary>
    public KeyframeScatterOptions(int? Count, Vector4 Max, Vector4 Min)
    {
        this.Count = Count;
        this.Max = Max;
        this.Min = Min;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions with positional values.
    /// </summary>
    public KeyframeScatterOptions(int? Count, Vector4 Max, Vector4 Min, int? Seed)
    {
        this.Count = Count;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeScatterOptions with positional values.
    /// </summary>
    public KeyframeScatterOptions(int? Count, Vector4 Max, Vector4 Min, int? Seed, double? Spread)
    {
        this.Count = Count;
        this.Max = Max;
        this.Min = Min;
        this.Seed = Seed;
        this.Spread = Spread;
    }
}

/// <summary>
/// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
/// </summary>
public sealed class KeyframeSimplifyKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The decimal precision.
    /// </summary>
    public int? Decimals { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The simplification tolerance.
    /// </summary>
    public double? Tolerance { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Decimals)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Decimals = Decimals;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Decimals, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Decimals = Decimals;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSimplifyKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSimplifyKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, int? Decimals, StoryboardCommandKind? Kind, double? Tolerance)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Decimals = Decimals;
        this.Kind = Kind;
        this.Tolerance = Tolerance;
    }
}

/// <summary>
/// Smooth keyframe values with a moving-average window.
/// </summary>
public sealed class KeyframeSmoothKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The smoothing window size.
    /// </summary>
    public int? Window { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeSmoothKeyframesOptions.
    /// </summary>
    public KeyframeSmoothKeyframesOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeSmoothKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSmoothKeyframesOptions(Channel2d Channel)
    {
        this.Channel = Channel;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSmoothKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSmoothKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands)
    {
        this.Channel = Channel;
        this.Commands = Commands;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSmoothKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSmoothKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of KeyframeSmoothKeyframesOptions with positional values.
    /// </summary>
    public KeyframeSmoothKeyframesOptions(Channel2d Channel, List<StoryboardCommand> Commands, StoryboardCommandKind? Kind, int? Window)
    {
        this.Channel = Channel;
        this.Commands = Commands;
        this.Kind = Kind;
        this.Window = Window;
    }
}

/// <summary>
/// Return the stagger offset for an element index and step.
/// </summary>
public sealed class KeyframeStaggerOptions
{
    /// <summary>
    /// The stagger index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }

    /// <summary>
    /// Initializes a new instance of KeyframeStaggerOptions.
    /// </summary>
    public KeyframeStaggerOptions() { }

    /// <summary>
    /// Initializes a new instance of KeyframeStaggerOptions with positional values.
    /// </summary>
    public KeyframeStaggerOptions(int Index, double Step)
    {
        this.Index = Index;
        this.Step = Step;
    }
}

/// <summary>
/// Resolve or create a layer by name or index.
/// </summary>
public sealed class LayerHandleOptions
{
    /// <summary>
    /// The layer index to look up, optionally constrained by `osbLayer`.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The layer name. When supplied without an index, the layer is created on
    /// first use.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The standard osu! layer to assign when creating a custom layer, or to
    /// constrain an index lookup to layers on that osu! layer. When omitted,
    /// standard layer names keep their matching layer and custom names default
    /// to `Foreground`.
    /// </summary>
    public OsbLayer? OsbLayer { get; set; }

    /// <summary>
    /// Initializes a new instance of LayerHandleOptions.
    /// </summary>
    public LayerHandleOptions() { }

    /// <summary>
    /// Initializes a new instance of LayerHandleOptions with positional values.
    /// </summary>
    public LayerHandleOptions(string Name)
    {
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of LayerHandleOptions with positional values.
    /// </summary>
    public LayerHandleOptions(string Name, OsbLayer? OsbLayer)
    {
        this.Name = Name;
        this.OsbLayer = OsbLayer;
    }

    /// <summary>
    /// Initializes a new instance of LayerHandleOptions with positional values.
    /// </summary>
    public LayerHandleOptions(string Name, OsbLayer? OsbLayer, int? Index)
    {
        this.Name = Name;
        this.OsbLayer = OsbLayer;
        this.Index = Index;
    }
}

/// <summary>
/// Update a 2D line's state, flags and geometry.
/// </summary>
public sealed class Line2dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// The line end channel.
    /// </summary>
    public Channel2d End { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The line start channel.
    /// </summary>
    public Channel2d Start { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The line thickness channel.
    /// </summary>
    public Channel2d Thickness { get; set; }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions.
    /// </summary>
    public Line2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, Channel2d Start)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, Channel2d Start, string TexturePath)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.Start = Start;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Line2dConfigureOptions with positional values.
    /// </summary>
    public Line2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, Channel2d End, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, Channel2d Start, string TexturePath, Channel2d Thickness)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.End = End;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.Start = Start;
        this.TexturePath = TexturePath;
        this.Thickness = Thickness;
    }
}

/// <summary>
/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
/// </summary>
public sealed class Line2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional line node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The line anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The line texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Line2dCreateOptions.
    /// </summary>
    public Line2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Line2dCreateOptions with positional values.
    /// </summary>
    public Line2dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Line2dCreateOptions with positional values.
    /// </summary>
    public Line2dCreateOptions(string TexturePath, List<double> BitmapSize)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Line2dCreateOptions with positional values.
    /// </summary>
    public Line2dCreateOptions(string TexturePath, List<double> BitmapSize, OsbOrigin? Origin)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Line2dCreateOptions with positional values.
    /// </summary>
    public Line2dCreateOptions(string TexturePath, List<double> BitmapSize, OsbOrigin? Origin, string Name)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Origin = Origin;
        this.Name = Name;
    }
}

/// <summary>
/// Update a 3D line's state, flags and geometry.
/// </summary>
public sealed class Line3dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The extended-line cap overlap.
    /// </summary>
    public double? CapOverlap { get; set; }

    /// <summary>
    /// The optional extended-line cap sprite.
    /// </summary>
    public string CapSprite { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// The extended-line edge overlap.
    /// </summary>
    public double? EdgeOverlap { get; set; }

    /// <summary>
    /// The optional extended-line edge sprite.
    /// </summary>
    public string EdgeSprite { get; set; }

    /// <summary>
    /// Whether the extended-line end cap is enabled.
    /// </summary>
    public bool? EnableEndCap { get; set; }

    /// <summary>
    /// Whether the extended-line start cap is enabled.
    /// </summary>
    public bool? EnableStartCap { get; set; }

    /// <summary>
    /// The line end keyframes.
    /// </summary>
    public List<Keyframe3> End { get; set; }

    /// <summary>
    /// Extended-line end thickness keyframes.
    /// </summary>
    public List<Keyframe1> EndThickness { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// Whether extended-line caps rotate with the line direction.
    /// </summary>
    public bool? OrientedCaps { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The line start keyframes.
    /// </summary>
    public List<Keyframe3> Start { get; set; }

    /// <summary>
    /// Extended-line start thickness keyframes.
    /// </summary>
    public List<Keyframe1> StartThickness { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The line thickness keyframes.
    /// </summary>
    public List<Keyframe1> Thickness { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions.
    /// </summary>
    public Line3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, List<Keyframe3> Start)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, List<Keyframe3> Start, List<Keyframe1> StartThickness)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.Start = Start;
        this.StartThickness = StartThickness;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, List<Keyframe3> Start, List<Keyframe1> StartThickness, string TexturePath)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.Start = Start;
        this.StartThickness = StartThickness;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, List<Keyframe3> Start, List<Keyframe1> StartThickness, string TexturePath, List<Keyframe1> Thickness)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.Start = Start;
        this.StartThickness = StartThickness;
        this.TexturePath = TexturePath;
        this.Thickness = Thickness;
    }

    /// <summary>
    /// Initializes a new instance of Line3dConfigureOptions with positional values.
    /// </summary>
    public Line3dConfigureOptions(bool? Additive, List<double> BitmapSize, double? CapOverlap, string CapSprite, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, List<Keyframe3> End, List<Keyframe1> EndThickness, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, bool? OrientedCaps, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, List<Keyframe3> Start, List<Keyframe1> StartThickness, string TexturePath, List<Keyframe1> Thickness, double? ZDepth)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.End = End;
        this.EndThickness = EndThickness;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.Start = Start;
        this.StartThickness = StartThickness;
        this.TexturePath = TexturePath;
        this.Thickness = Thickness;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// Create a 3D line node referencing a line texture with optional origin and bitmap size.
/// </summary>
public sealed class Line3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional line node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The line anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The line texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Line3dCreateOptions.
    /// </summary>
    public Line3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Line3dCreateOptions with positional values.
    /// </summary>
    public Line3dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Line3dCreateOptions with positional values.
    /// </summary>
    public Line3dCreateOptions(string TexturePath, List<double> BitmapSize)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Line3dCreateOptions with positional values.
    /// </summary>
    public Line3dCreateOptions(string TexturePath, List<double> BitmapSize, string Name)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Line3dCreateOptions with positional values.
    /// </summary>
    public Line3dCreateOptions(string TexturePath, List<double> BitmapSize, string Name, int? Origin)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Name = Name;
        this.Origin = Origin;
    }
}

/// <summary>
/// A `Line3d.createEx` request (extended line with separate start/end thickness).
/// </summary>
public sealed class Line3dExCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// Cap overlap distance.
    /// </summary>
    public double? CapOverlap { get; set; }

    /// <summary>
    /// Optional cap texture path.
    /// </summary>
    public string CapSprite { get; set; }

    /// <summary>
    /// Minimum visible edge height.
    /// </summary>
    public double? EdgeOverlap { get; set; }

    /// <summary>
    /// Optional edge texture path.
    /// </summary>
    public string EdgeSprite { get; set; }

    /// <summary>
    /// Whether the end cap is enabled.
    /// </summary>
    public bool? EnableEndCap { get; set; }

    /// <summary>
    /// Whether the start cap is enabled.
    /// </summary>
    public bool? EnableStartCap { get; set; }

    /// <summary>
    /// Initial end thickness multiplier.
    /// </summary>
    public double? EndThickness { get; set; }

    /// <summary>
    /// Whether caps rotate with the line direction.
    /// </summary>
    public bool? OrientedCaps { get; set; }

    /// <summary>
    /// The line anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// Initial start thickness multiplier.
    /// </summary>
    public double? StartThickness { get; set; }

    /// <summary>
    /// The body texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions.
    /// </summary>
    public Line3dExCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.EndThickness = EndThickness;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.EndThickness = EndThickness;
        this.OrientedCaps = OrientedCaps;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps, int? Origin)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.EndThickness = EndThickness;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Line3dExCreateOptions with positional values.
    /// </summary>
    public Line3dExCreateOptions(string TexturePath, List<double> BitmapSize, double? CapOverlap, string CapSprite, double? EdgeOverlap, string EdgeSprite, bool? EnableEndCap, bool? EnableStartCap, double? EndThickness, bool? OrientedCaps, int? Origin, double? StartThickness)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.CapOverlap = CapOverlap;
        this.CapSprite = CapSprite;
        this.EdgeOverlap = EdgeOverlap;
        this.EdgeSprite = EdgeSprite;
        this.EnableEndCap = EnableEndCap;
        this.EnableStartCap = EnableStartCap;
        this.EndThickness = EndThickness;
        this.OrientedCaps = OrientedCaps;
        this.Origin = Origin;
        this.StartThickness = StartThickness;
    }
}

/// <summary>
/// A line-segment intersection request.
/// </summary>
public sealed class LineIntersectOptions
{
    /// <summary>
    /// The first segment's start.
    /// </summary>
    public Vector2 A1 { get; set; }

    /// <summary>
    /// The first segment's end.
    /// </summary>
    public Vector2 A2 { get; set; }

    /// <summary>
    /// The second segment's start.
    /// </summary>
    public Vector2 B1 { get; set; }

    /// <summary>
    /// The second segment's end.
    /// </summary>
    public Vector2 B2 { get; set; }

    /// <summary>
    /// Initializes a new instance of LineIntersectOptions.
    /// </summary>
    public LineIntersectOptions() { }

    /// <summary>
    /// Initializes a new instance of LineIntersectOptions with positional values.
    /// </summary>
    public LineIntersectOptions(Vector2 A1, Vector2 A2, Vector2 B1, Vector2 B2)
    {
        this.A1 = A1;
        this.A2 = A2;
        this.B1 = B1;
        this.B2 = B2;
    }
}

/// <summary>
/// Detect a repeating loop period in a channel or sample sequence.
/// </summary>
public sealed class LoopDetectOptions
{
    /// <summary>
    /// Maximum candidate period.
    /// </summary>
    public double MaxPeriod { get; set; }

    /// <summary>
    /// Minimum candidate period.
    /// </summary>
    public double MinPeriod { get; set; }

    /// <summary>
    /// The sampled signal.
    /// </summary>
    public List<LoopSample> Samples { get; set; }

    /// <summary>
    /// Maximum allowed mismatch.
    /// </summary>
    public double Tolerance { get; set; }

    /// <summary>
    /// Initializes a new instance of LoopDetectOptions.
    /// </summary>
    public LoopDetectOptions() { }

    /// <summary>
    /// Initializes a new instance of LoopDetectOptions with positional values.
    /// </summary>
    public LoopDetectOptions(double MaxPeriod, double MinPeriod, List<LoopSample> Samples, double Tolerance)
    {
        this.MaxPeriod = MaxPeriod;
        this.MinPeriod = MinPeriod;
        this.Samples = Samples;
        this.Tolerance = Tolerance;
    }
}

/// <summary>
/// Return the absolute value.
/// </summary>
public sealed class MathAbsOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathAbsOptions.
    /// </summary>
    public MathAbsOptions() { }

    /// <summary>
    /// Initializes a new instance of MathAbsOptions with positional values.
    /// </summary>
    public MathAbsOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the arccosine in radians.
/// </summary>
public sealed class MathAcosOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathAcosOptions.
    /// </summary>
    public MathAcosOptions() { }

    /// <summary>
    /// Initializes a new instance of MathAcosOptions with positional values.
    /// </summary>
    public MathAcosOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the arcsine in radians.
/// </summary>
public sealed class MathAsinOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathAsinOptions.
    /// </summary>
    public MathAsinOptions() { }

    /// <summary>
    /// Initializes a new instance of MathAsinOptions with positional values.
    /// </summary>
    public MathAsinOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the four-quadrant arctangent of `y / x`.
/// </summary>
public sealed class MathAtan2Options
{
    /// <summary>
    /// The denominator (X coordinate).
    /// </summary>
    public double X { get; set; }

    /// <summary>
    /// The numerator (Y coordinate).
    /// </summary>
    public double Y { get; set; }

    /// <summary>
    /// Initializes a new instance of MathAtan2Options.
    /// </summary>
    public MathAtan2Options() { }

    /// <summary>
    /// Initializes a new instance of MathAtan2Options with positional values.
    /// </summary>
    public MathAtan2Options(double Y, double X)
    {
        this.Y = Y;
        this.X = X;
    }
}

/// <summary>
/// Return the arctangent in radians.
/// </summary>
public sealed class MathAtanOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathAtanOptions.
    /// </summary>
    public MathAtanOptions() { }

    /// <summary>
    /// Initializes a new instance of MathAtanOptions with positional values.
    /// </summary>
    public MathAtanOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the center point of a 2D bounding box.
/// </summary>
public sealed class MathBoxCenterOptions
{
    /// <summary>
    /// The input box.
    /// </summary>
    public Box2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathBoxCenterOptions.
    /// </summary>
    public MathBoxCenterOptions() { }

    /// <summary>
    /// Initializes a new instance of MathBoxCenterOptions with positional values.
    /// </summary>
    public MathBoxCenterOptions(Box2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return whether a point lies inside or on a 2D bounding box.
/// </summary>
public sealed class MathBoxContainsOptions
{
    /// <summary>
    /// The point to test.
    /// </summary>
    public Vector2 Point { get; set; }

    /// <summary>
    /// The input box.
    /// </summary>
    public Box2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathBoxContainsOptions.
    /// </summary>
    public MathBoxContainsOptions() { }

    /// <summary>
    /// Initializes a new instance of MathBoxContainsOptions with positional values.
    /// </summary>
    public MathBoxContainsOptions(Vector2 Point, Box2 Value)
    {
        this.Point = Point;
        this.Value = Value;
    }
}

/// <summary>
/// Build a 2D bounding box from its center and size.
/// </summary>
public sealed class MathBoxFromCenterSizeOptions
{
    /// <summary>
    /// The box center.
    /// </summary>
    public Vector2 Center { get; set; }

    /// <summary>
    /// The box width and height.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// Initializes a new instance of MathBoxFromCenterSizeOptions.
    /// </summary>
    public MathBoxFromCenterSizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathBoxFromCenterSizeOptions with positional values.
    /// </summary>
    public MathBoxFromCenterSizeOptions(Vector2 Center, Vector2 Size)
    {
        this.Center = Center;
        this.Size = Size;
    }
}

/// <summary>
/// Return the width and height of a 2D bounding box as a vector.
/// </summary>
public sealed class MathBoxSizeOptions
{
    /// <summary>
    /// The input box.
    /// </summary>
    public Box2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathBoxSizeOptions.
    /// </summary>
    public MathBoxSizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathBoxSizeOptions with positional values.
    /// </summary>
    public MathBoxSizeOptions(Box2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Round up to the nearest integer.
/// </summary>
public sealed class MathCeilOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathCeilOptions.
    /// </summary>
    public MathCeilOptions() { }

    /// <summary>
    /// Initializes a new instance of MathCeilOptions with positional values.
    /// </summary>
    public MathCeilOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Clamp a value to the interval `0.0..=1.0`.
/// </summary>
public sealed class MathClamp01Options
{
    /// <summary>
    /// The value to clamp.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathClamp01Options.
    /// </summary>
    public MathClamp01Options() { }

    /// <summary>
    /// Initializes a new instance of MathClamp01Options with positional values.
    /// </summary>
    public MathClamp01Options(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Clamp a value to the inclusive range `min..=max`.
/// </summary>
public sealed class MathClampOptions
{
    /// <summary>
    /// The upper bound.
    /// </summary>
    public double Max { get; set; }

    /// <summary>
    /// The lower bound.
    /// </summary>
    public double Min { get; set; }

    /// <summary>
    /// The value to clamp.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathClampOptions.
    /// </summary>
    public MathClampOptions() { }

    /// <summary>
    /// Initializes a new instance of MathClampOptions with positional values.
    /// </summary>
    public MathClampOptions(double Value, double Min, double Max)
    {
        this.Value = Value;
        this.Min = Min;
        this.Max = Max;
    }
}

/// <summary>
/// Build a color from hue/saturation/brightness/alpha components.
/// </summary>
public sealed class MathColorFromHsbOptions
{
    /// <summary>
    /// The alpha.
    /// </summary>
    public double Alpha { get; set; }

    /// <summary>
    /// The brightness.
    /// </summary>
    public double Brightness { get; set; }

    /// <summary>
    /// The hue in turns.
    /// </summary>
    public double Hue { get; set; }

    /// <summary>
    /// The saturation.
    /// </summary>
    public double Saturation { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorFromHsbOptions.
    /// </summary>
    public MathColorFromHsbOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorFromHsbOptions with positional values.
    /// </summary>
    public MathColorFromHsbOptions(double Hue, double Saturation, double Brightness, double Alpha)
    {
        this.Hue = Hue;
        this.Saturation = Saturation;
        this.Brightness = Brightness;
        this.Alpha = Alpha;
    }
}

/// <summary>
/// Build a color from an HSL vector `[h, s, l, a]`.
/// </summary>
public sealed class MathColorFromHslOptions
{
    /// <summary>
    /// The hue/saturation/lightness/alpha vector.
    /// </summary>
    public Vector4 Hsl { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorFromHslOptions.
    /// </summary>
    public MathColorFromHslOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorFromHslOptions with positional values.
    /// </summary>
    public MathColorFromHslOptions(Vector4 Hsl)
    {
        this.Hsl = Hsl;
    }
}

/// <summary>
/// Linearly interpolate between two colors.
/// </summary>
public sealed class MathColorLerpOptions
{
    /// <summary>
    /// The color at `t = 0`.
    /// </summary>
    public Color4 A { get; set; }

    /// <summary>
    /// The color at `t = 1`.
    /// </summary>
    public Color4 B { get; set; }

    /// <summary>
    /// The interpolation factor.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorLerpOptions.
    /// </summary>
    public MathColorLerpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorLerpOptions with positional values.
    /// </summary>
    public MathColorLerpOptions(Color4 A, Color4 B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }
}

/// <summary>
/// Multiply a color RGB channels by a factor, preserving alpha.
/// </summary>
public sealed class MathColorMultiplyRgbOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The RGB multiplier.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorMultiplyRgbOptions.
    /// </summary>
    public MathColorMultiplyRgbOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorMultiplyRgbOptions with positional values.
    /// </summary>
    public MathColorMultiplyRgbOptions(Color4 Color, double Factor)
    {
        this.Color = Color;
        this.Factor = Factor;
    }
}

/// <summary>
/// Return a named color from the OpenTK palette.
/// </summary>
public sealed class MathColorNamedOptions
{
    /// <summary>
    /// The palette color name.
    /// </summary>
    public ColorName Name { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorNamedOptions.
    /// </summary>
    public MathColorNamedOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorNamedOptions with positional values.
    /// </summary>
    public MathColorNamedOptions(ColorName Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// Convert a color to its HSL vector `[h, s, l, a]`.
/// </summary>
public sealed class MathColorToHslOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorToHslOptions.
    /// </summary>
    public MathColorToHslOptions() { }

    /// <summary>
    /// Initializes a new instance of MathColorToHslOptions with positional values.
    /// </summary>
    public MathColorToHslOptions(Color4 Color)
    {
        this.Color = Color;
    }
}

/// <summary>
/// Convert a color to 8-bit RGBA channels.
/// </summary>
public sealed class MathColorToRgba8Options
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// Initializes a new instance of MathColorToRgba8Options.
    /// </summary>
    public MathColorToRgba8Options() { }

    /// <summary>
    /// Initializes a new instance of MathColorToRgba8Options with positional values.
    /// </summary>
    public MathColorToRgba8Options(Color4 Color)
    {
        this.Color = Color;
    }
}

/// <summary>
/// Return the cosine of an angle in radians.
/// </summary>
public sealed class MathCosOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathCosOptions.
    /// </summary>
    public MathCosOptions() { }

    /// <summary>
    /// Initializes a new instance of MathCosOptions with positional values.
    /// </summary>
    public MathCosOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Convert radians to degrees.
/// </summary>
public sealed class MathDegreesOptions
{
    /// <summary>
    /// The angle in radians.
    /// </summary>
    public double Radians { get; set; }

    /// <summary>
    /// Initializes a new instance of MathDegreesOptions.
    /// </summary>
    public MathDegreesOptions() { }

    /// <summary>
    /// Initializes a new instance of MathDegreesOptions with positional values.
    /// </summary>
    public MathDegreesOptions(double Radians)
    {
        this.Radians = Radians;
    }
}

/// <summary>
/// Return `e` raised to the value.
/// </summary>
public sealed class MathExpOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathExpOptions.
    /// </summary>
    public MathExpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathExpOptions with positional values.
    /// </summary>
    public MathExpOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Round down to the nearest integer.
/// </summary>
public sealed class MathFloorOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathFloorOptions.
    /// </summary>
    public MathFloorOptions() { }

    /// <summary>
    /// Initializes a new instance of MathFloorOptions with positional values.
    /// </summary>
    public MathFloorOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the Euclidean distance from the origin to the point `(a, b)`.
/// </summary>
public sealed class MathHypotOptions
{
    /// <summary>
    /// The first leg.
    /// </summary>
    public double A { get; set; }

    /// <summary>
    /// The second leg.
    /// </summary>
    public double B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathHypotOptions.
    /// </summary>
    public MathHypotOptions() { }

    /// <summary>
    /// Initializes a new instance of MathHypotOptions with positional values.
    /// </summary>
    public MathHypotOptions(double A, double B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Linearly interpolate between two scalars by `t`.
/// </summary>
public sealed class MathLerpOptions
{
    /// <summary>
    /// The value at `t = 0`.
    /// </summary>
    public double A { get; set; }

    /// <summary>
    /// The value at `t = 1`.
    /// </summary>
    public double B { get; set; }

    /// <summary>
    /// The interpolation factor.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of MathLerpOptions.
    /// </summary>
    public MathLerpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathLerpOptions with positional values.
    /// </summary>
    public MathLerpOptions(double A, double B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }
}

/// <summary>
/// Return the base-10 logarithm.
/// </summary>
public sealed class MathLog10Options
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathLog10Options.
    /// </summary>
    public MathLog10Options() { }

    /// <summary>
    /// Initializes a new instance of MathLog10Options with positional values.
    /// </summary>
    public MathLog10Options(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the base-2 logarithm.
/// </summary>
public sealed class MathLog2Options
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathLog2Options.
    /// </summary>
    public MathLog2Options() { }

    /// <summary>
    /// Initializes a new instance of MathLog2Options with positional values.
    /// </summary>
    public MathLog2Options(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the natural logarithm.
/// </summary>
public sealed class MathLogOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathLogOptions.
    /// </summary>
    public MathLogOptions() { }

    /// <summary>
    /// Initializes a new instance of MathLogOptions with positional values.
    /// </summary>
    public MathLogOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Remap a value from one range to another.
/// </summary>
public sealed class MathMapRangeOptions
{
    /// <summary>
    /// The input range end.
    /// </summary>
    public double InMax { get; set; }

    /// <summary>
    /// The input range start.
    /// </summary>
    public double InMin { get; set; }

    /// <summary>
    /// The output value at `inMax`.
    /// </summary>
    public double OutMax { get; set; }

    /// <summary>
    /// The output value at `inMin`.
    /// </summary>
    public double OutMin { get; set; }

    /// <summary>
    /// The value to remap.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMapRangeOptions.
    /// </summary>
    public MathMapRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMapRangeOptions with positional values.
    /// </summary>
    public MathMapRangeOptions(double Value, double InMin, double InMax, double OutMin, double OutMax)
    {
        this.Value = Value;
        this.InMin = InMin;
        this.InMax = InMax;
        this.OutMin = OutMin;
        this.OutMax = OutMax;
    }
}

/// <summary>
/// Compute the determinant of a 4x4 matrix.
/// </summary>
public sealed class MathMatrixDeterminantOptions
{
    /// <summary>
    /// The input matrix.
    /// </summary>
    public Matrix4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixDeterminantOptions.
    /// </summary>
    public MathMatrixDeterminantOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixDeterminantOptions with positional values.
    /// </summary>
    public MathMatrixDeterminantOptions(Matrix4 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
/// </summary>
public sealed class MathMatrixFromEulerOptions
{
    /// <summary>
    /// The X rotation in radians.
    /// </summary>
    public double X { get; set; }

    /// <summary>
    /// The Y rotation in radians.
    /// </summary>
    public double Y { get; set; }

    /// <summary>
    /// The Z rotation in radians.
    /// </summary>
    public double Z { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixFromEulerOptions.
    /// </summary>
    public MathMatrixFromEulerOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixFromEulerOptions with positional values.
    /// </summary>
    public MathMatrixFromEulerOptions(double X, double Y, double Z)
    {
        this.X = X;
        this.Y = Y;
        this.Z = Z;
    }
}

/// <summary>
/// Convert a quaternion to a rotation matrix.
/// </summary>
public sealed class MathMatrixFromQuaternionOptions
{
    /// <summary>
    /// The quaternion to convert.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixFromQuaternionOptions.
    /// </summary>
    public MathMatrixFromQuaternionOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixFromQuaternionOptions with positional values.
    /// </summary>
    public MathMatrixFromQuaternionOptions(Quaternion Quaternion)
    {
        this.Quaternion = Quaternion;
    }
}

/// <summary>
/// Build a right-handed look-at view matrix.
/// </summary>
public sealed class MathMatrixLookAtOptions
{
    /// <summary>
    /// The eye position.
    /// </summary>
    public Vector3 Eye { get; set; }

    /// <summary>
    /// The look-at target.
    /// </summary>
    public Vector3 Target { get; set; }

    /// <summary>
    /// The up vector.
    /// </summary>
    public Vector3 Up { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixLookAtOptions.
    /// </summary>
    public MathMatrixLookAtOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixLookAtOptions with positional values.
    /// </summary>
    public MathMatrixLookAtOptions(Vector3 Eye, Vector3 Target, Vector3 Up)
    {
        this.Eye = Eye;
        this.Target = Target;
        this.Up = Up;
    }
}

/// <summary>
/// Multiply two 4x4 matrices.
/// </summary>
public sealed class MathMatrixMultiplyOptions
{
    /// <summary>
    /// The left matrix.
    /// </summary>
    public Matrix4 A { get; set; }

    /// <summary>
    /// The right matrix.
    /// </summary>
    public Matrix4 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixMultiplyOptions.
    /// </summary>
    public MathMatrixMultiplyOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixMultiplyOptions with positional values.
    /// </summary>
    public MathMatrixMultiplyOptions(Matrix4 A, Matrix4 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Build a right-handed orthographic projection matrix.
/// </summary>
public sealed class MathMatrixOrthographicOptions
{
    /// <summary>
    /// The bottom clip plane.
    /// </summary>
    public double Bottom { get; set; }

    /// <summary>
    /// The far clip distance.
    /// </summary>
    public double Far { get; set; }

    /// <summary>
    /// The left clip plane.
    /// </summary>
    public double Left { get; set; }

    /// <summary>
    /// The near clip distance.
    /// </summary>
    public double Near { get; set; }

    /// <summary>
    /// The right clip plane.
    /// </summary>
    public double Right { get; set; }

    /// <summary>
    /// The top clip plane.
    /// </summary>
    public double Top { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixOrthographicOptions.
    /// </summary>
    public MathMatrixOrthographicOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixOrthographicOptions with positional values.
    /// </summary>
    public MathMatrixOrthographicOptions(double Left, double Right, double Bottom, double Top, double Near, double Far)
    {
        this.Left = Left;
        this.Right = Right;
        this.Bottom = Bottom;
        this.Top = Top;
        this.Near = Near;
        this.Far = Far;
    }
}

/// <summary>
/// Build a right-handed perspective projection matrix.
/// </summary>
public sealed class MathMatrixPerspectiveOptions
{
    /// <summary>
    /// The aspect ratio (width / height).
    /// </summary>
    public double Aspect { get; set; }

    /// <summary>
    /// The far clip distance.
    /// </summary>
    public double Far { get; set; }

    /// <summary>
    /// The vertical field of view in radians.
    /// </summary>
    public double FovY { get; set; }

    /// <summary>
    /// The near clip distance.
    /// </summary>
    public double Near { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixPerspectiveOptions.
    /// </summary>
    public MathMatrixPerspectiveOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixPerspectiveOptions with positional values.
    /// </summary>
    public MathMatrixPerspectiveOptions(double FovY, double Aspect, double Near, double Far)
    {
        this.FovY = FovY;
        this.Aspect = Aspect;
        this.Near = Near;
        this.Far = Far;
    }
}

/// <summary>
/// Build a rotation matrix around the X axis (radians).
/// </summary>
public sealed class MathMatrixRotationXOptions
{
    /// <summary>
    /// The rotation angle in radians.
    /// </summary>
    public double Angle { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationXOptions.
    /// </summary>
    public MathMatrixRotationXOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationXOptions with positional values.
    /// </summary>
    public MathMatrixRotationXOptions(double Angle)
    {
        this.Angle = Angle;
    }
}

/// <summary>
/// Build a rotation matrix around the Y axis (radians).
/// </summary>
public sealed class MathMatrixRotationYOptions
{
    /// <summary>
    /// The rotation angle in radians.
    /// </summary>
    public double Angle { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationYOptions.
    /// </summary>
    public MathMatrixRotationYOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationYOptions with positional values.
    /// </summary>
    public MathMatrixRotationYOptions(double Angle)
    {
        this.Angle = Angle;
    }
}

/// <summary>
/// Build a rotation matrix around the Z axis (radians).
/// </summary>
public sealed class MathMatrixRotationZOptions
{
    /// <summary>
    /// The rotation angle in radians.
    /// </summary>
    public double Angle { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationZOptions.
    /// </summary>
    public MathMatrixRotationZOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixRotationZOptions with positional values.
    /// </summary>
    public MathMatrixRotationZOptions(double Angle)
    {
        this.Angle = Angle;
    }
}

/// <summary>
/// Build a scale matrix.
/// </summary>
public sealed class MathMatrixScaleOptions
{
    /// <summary>
    /// The per-axis scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixScaleOptions.
    /// </summary>
    public MathMatrixScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixScaleOptions with positional values.
    /// </summary>
    public MathMatrixScaleOptions(Vector3 Scale)
    {
        this.Scale = Scale;
    }
}

/// <summary>
/// Project a 3D point through a 4x4 matrix.
/// </summary>
public sealed class MathMatrixTransformPointOptions
{
    /// <summary>
    /// The transform matrix.
    /// </summary>
    public Matrix4 Matrix { get; set; }

    /// <summary>
    /// The point to transform.
    /// </summary>
    public Vector3 Point { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransformPointOptions.
    /// </summary>
    public MathMatrixTransformPointOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransformPointOptions with positional values.
    /// </summary>
    public MathMatrixTransformPointOptions(Matrix4 Matrix, Vector3 Point)
    {
        this.Matrix = Matrix;
        this.Point = Point;
    }
}

/// <summary>
/// Transform a 4D vector by a 4x4 matrix.
/// </summary>
public sealed class MathMatrixTransformVectorOptions
{
    /// <summary>
    /// The transform matrix.
    /// </summary>
    public Matrix4 Matrix { get; set; }

    /// <summary>
    /// The vector to transform.
    /// </summary>
    public Vector4 Vector { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransformVectorOptions.
    /// </summary>
    public MathMatrixTransformVectorOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransformVectorOptions with positional values.
    /// </summary>
    public MathMatrixTransformVectorOptions(Matrix4 Matrix, Vector4 Vector)
    {
        this.Matrix = Matrix;
        this.Vector = Vector;
    }
}

/// <summary>
/// Build a translation matrix.
/// </summary>
public sealed class MathMatrixTranslationOptions
{
    /// <summary>
    /// The translation vector.
    /// </summary>
    public Vector3 Translation { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixTranslationOptions.
    /// </summary>
    public MathMatrixTranslationOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixTranslationOptions with positional values.
    /// </summary>
    public MathMatrixTranslationOptions(Vector3 Translation)
    {
        this.Translation = Translation;
    }
}

/// <summary>
/// Transpose a 4x4 matrix.
/// </summary>
public sealed class MathMatrixTransposeOptions
{
    /// <summary>
    /// The matrix to transpose.
    /// </summary>
    public Matrix4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransposeOptions.
    /// </summary>
    public MathMatrixTransposeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMatrixTransposeOptions with positional values.
    /// </summary>
    public MathMatrixTransposeOptions(Matrix4 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the larger of two scalars.
/// </summary>
public sealed class MathMaxOptions
{
    /// <summary>
    /// The first scalar operand.
    /// </summary>
    public double A { get; set; }

    /// <summary>
    /// The second scalar operand.
    /// </summary>
    public double B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMaxOptions.
    /// </summary>
    public MathMaxOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMaxOptions with positional values.
    /// </summary>
    public MathMaxOptions(double A, double B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the smaller of two scalars.
/// </summary>
public sealed class MathMinOptions
{
    /// <summary>
    /// The first scalar operand.
    /// </summary>
    public double A { get; set; }

    /// <summary>
    /// The second scalar operand.
    /// </summary>
    public double B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathMinOptions.
    /// </summary>
    public MathMinOptions() { }

    /// <summary>
    /// Initializes a new instance of MathMinOptions with positional values.
    /// </summary>
    public MathMinOptions(double A, double B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Raise `a` to the power `b`.
/// </summary>
public sealed class MathPowOptions
{
    /// <summary>
    /// The base.
    /// </summary>
    public double A { get; set; }

    /// <summary>
    /// The exponent.
    /// </summary>
    public double B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathPowOptions.
    /// </summary>
    public MathPowOptions() { }

    /// <summary>
    /// Initializes a new instance of MathPowOptions with positional values.
    /// </summary>
    public MathPowOptions(double A, double B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the conjugate of a quaternion.
/// </summary>
public sealed class MathQuaternionConjugateOptions
{
    /// <summary>
    /// The input quaternion.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionConjugateOptions.
    /// </summary>
    public MathQuaternionConjugateOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionConjugateOptions with positional values.
    /// </summary>
    public MathQuaternionConjugateOptions(Quaternion Quaternion)
    {
        this.Quaternion = Quaternion;
    }
}

/// <summary>
/// Compute the dot product of two quaternions.
/// </summary>
public sealed class MathQuaternionDotOptions
{
    /// <summary>
    /// The first quaternion.
    /// </summary>
    public Quaternion A { get; set; }

    /// <summary>
    /// The second quaternion.
    /// </summary>
    public Quaternion B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionDotOptions.
    /// </summary>
    public MathQuaternionDotOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionDotOptions with positional values.
    /// </summary>
    public MathQuaternionDotOptions(Quaternion A, Quaternion B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Build a quaternion from an axis and an angle (radians).
/// </summary>
public sealed class MathQuaternionFromAxisAngleOptions
{
    /// <summary>
    /// The rotation angle in radians.
    /// </summary>
    public double Angle { get; set; }

    /// <summary>
    /// The rotation axis.
    /// </summary>
    public Vector3 Axis { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionFromAxisAngleOptions.
    /// </summary>
    public MathQuaternionFromAxisAngleOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionFromAxisAngleOptions with positional values.
    /// </summary>
    public MathQuaternionFromAxisAngleOptions(Vector3 Axis, double Angle)
    {
        this.Axis = Axis;
        this.Angle = Angle;
    }
}

/// <summary>
/// Build a quaternion from intrinsic XYZ Euler angles (radians).
/// </summary>
public sealed class MathQuaternionFromEulerOptions
{
    /// <summary>
    /// The X rotation in radians.
    /// </summary>
    public double X { get; set; }

    /// <summary>
    /// The Y rotation in radians.
    /// </summary>
    public double Y { get; set; }

    /// <summary>
    /// The Z rotation in radians.
    /// </summary>
    public double Z { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionFromEulerOptions.
    /// </summary>
    public MathQuaternionFromEulerOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionFromEulerOptions with positional values.
    /// </summary>
    public MathQuaternionFromEulerOptions(double X, double Y, double Z)
    {
        this.X = X;
        this.Y = Y;
        this.Z = Z;
    }
}

/// <summary>
/// Return the length of a quaternion.
/// </summary>
public sealed class MathQuaternionLengthOptions
{
    /// <summary>
    /// The input quaternion.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionLengthOptions.
    /// </summary>
    public MathQuaternionLengthOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionLengthOptions with positional values.
    /// </summary>
    public MathQuaternionLengthOptions(Quaternion Quaternion)
    {
        this.Quaternion = Quaternion;
    }
}

/// <summary>
/// Multiply two quaternions.
/// </summary>
public sealed class MathQuaternionMultiplyOptions
{
    /// <summary>
    /// The left quaternion.
    /// </summary>
    public Quaternion A { get; set; }

    /// <summary>
    /// The right quaternion.
    /// </summary>
    public Quaternion B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionMultiplyOptions.
    /// </summary>
    public MathQuaternionMultiplyOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionMultiplyOptions with positional values.
    /// </summary>
    public MathQuaternionMultiplyOptions(Quaternion A, Quaternion B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Normalize a quaternion to unit length.
/// </summary>
public sealed class MathQuaternionNormalizeOptions
{
    /// <summary>
    /// The quaternion to normalize.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionNormalizeOptions.
    /// </summary>
    public MathQuaternionNormalizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionNormalizeOptions with positional values.
    /// </summary>
    public MathQuaternionNormalizeOptions(Quaternion Quaternion)
    {
        this.Quaternion = Quaternion;
    }
}

/// <summary>
/// Rotate a 3D vector by a quaternion.
/// </summary>
public sealed class MathQuaternionRotateVectorOptions
{
    /// <summary>
    /// The rotation quaternion.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// The vector to rotate.
    /// </summary>
    public Vector3 Vector { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionRotateVectorOptions.
    /// </summary>
    public MathQuaternionRotateVectorOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionRotateVectorOptions with positional values.
    /// </summary>
    public MathQuaternionRotateVectorOptions(Quaternion Quaternion, Vector3 Vector)
    {
        this.Quaternion = Quaternion;
        this.Vector = Vector;
    }
}

/// <summary>
/// Spherically interpolate between two quaternions.
/// </summary>
public sealed class MathQuaternionSlerpOptions
{
    /// <summary>
    /// The quaternion at `t = 0`.
    /// </summary>
    public Quaternion A { get; set; }

    /// <summary>
    /// The quaternion at `t = 1`.
    /// </summary>
    public Quaternion B { get; set; }

    /// <summary>
    /// The interpolation factor.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionSlerpOptions.
    /// </summary>
    public MathQuaternionSlerpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionSlerpOptions with positional values.
    /// </summary>
    public MathQuaternionSlerpOptions(Quaternion A, Quaternion B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }
}

/// <summary>
/// Convert a quaternion to a rotation matrix.
/// </summary>
public sealed class MathQuaternionToMatrixOptions
{
    /// <summary>
    /// The quaternion to convert.
    /// </summary>
    public Quaternion Quaternion { get; set; }

    /// <summary>
    /// Initializes a new instance of MathQuaternionToMatrixOptions.
    /// </summary>
    public MathQuaternionToMatrixOptions() { }

    /// <summary>
    /// Initializes a new instance of MathQuaternionToMatrixOptions with positional values.
    /// </summary>
    public MathQuaternionToMatrixOptions(Quaternion Quaternion)
    {
        this.Quaternion = Quaternion;
    }
}

/// <summary>
/// Convert degrees to radians.
/// </summary>
public sealed class MathRadiansOptions
{
    /// <summary>
    /// The angle in degrees.
    /// </summary>
    public double Degrees { get; set; }

    /// <summary>
    /// Initializes a new instance of MathRadiansOptions.
    /// </summary>
    public MathRadiansOptions() { }

    /// <summary>
    /// Initializes a new instance of MathRadiansOptions with positional values.
    /// </summary>
    public MathRadiansOptions(double Degrees)
    {
        this.Degrees = Degrees;
    }
}

/// <summary>
/// Round to the nearest integer.
/// </summary>
public sealed class MathRoundOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathRoundOptions.
    /// </summary>
    public MathRoundOptions() { }

    /// <summary>
    /// Initializes a new instance of MathRoundOptions with positional values.
    /// </summary>
    public MathRoundOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Round a value to the requested number of decimal digits.
/// </summary>
public sealed class MathRoundToOptions
{
    /// <summary>
    /// The number of decimal places.
    /// </summary>
    public int Digits { get; set; }

    /// <summary>
    /// The value to round.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathRoundToOptions.
    /// </summary>
    public MathRoundToOptions() { }

    /// <summary>
    /// Initializes a new instance of MathRoundToOptions with positional values.
    /// </summary>
    public MathRoundToOptions(double Value, int Digits)
    {
        this.Value = Value;
        this.Digits = Digits;
    }
}

/// <summary>
/// Return the sign of a value (`-1`, `0` or `1`).
/// </summary>
public sealed class MathSignOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathSignOptions.
    /// </summary>
    public MathSignOptions() { }

    /// <summary>
    /// Initializes a new instance of MathSignOptions with positional values.
    /// </summary>
    public MathSignOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the sine of an angle in radians.
/// </summary>
public sealed class MathSinOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathSinOptions.
    /// </summary>
    public MathSinOptions() { }

    /// <summary>
    /// Initializes a new instance of MathSinOptions with positional values.
    /// </summary>
    public MathSinOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Evaluate a smooth Hermite interpolation between two edges.
/// </summary>
public sealed class MathSmoothstepOptions
{
    /// <summary>
    /// The lower edge.
    /// </summary>
    public double Edge0 { get; set; }

    /// <summary>
    /// The upper edge.
    /// </summary>
    public double Edge1 { get; set; }

    /// <summary>
    /// The sample point.
    /// </summary>
    public double X { get; set; }

    /// <summary>
    /// Initializes a new instance of MathSmoothstepOptions.
    /// </summary>
    public MathSmoothstepOptions() { }

    /// <summary>
    /// Initializes a new instance of MathSmoothstepOptions with positional values.
    /// </summary>
    public MathSmoothstepOptions(double Edge0, double Edge1, double X)
    {
        this.Edge0 = Edge0;
        this.Edge1 = Edge1;
        this.X = X;
    }
}

/// <summary>
/// Return the square root.
/// </summary>
public sealed class MathSqrtOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathSqrtOptions.
    /// </summary>
    public MathSqrtOptions() { }

    /// <summary>
    /// Initializes a new instance of MathSqrtOptions with positional values.
    /// </summary>
    public MathSqrtOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the tangent of an angle in radians.
/// </summary>
public sealed class MathTanOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathTanOptions.
    /// </summary>
    public MathTanOptions() { }

    /// <summary>
    /// Initializes a new instance of MathTanOptions with positional values.
    /// </summary>
    public MathTanOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Truncate toward zero.
/// </summary>
public sealed class MathTruncOptions
{
    /// <summary>
    /// The scalar operand.
    /// </summary>
    public double Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathTruncOptions.
    /// </summary>
    public MathTruncOptions() { }

    /// <summary>
    /// Initializes a new instance of MathTruncOptions with positional values.
    /// </summary>
    public MathTruncOptions(double Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Add two 2D vectors.
/// </summary>
public sealed class MathVec2AddOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2AddOptions.
    /// </summary>
    public MathVec2AddOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2AddOptions with positional values.
    /// </summary>
    public MathVec2AddOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the distance between two 2D vectors.
/// </summary>
public sealed class MathVec2DistanceOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2DistanceOptions.
    /// </summary>
    public MathVec2DistanceOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2DistanceOptions with positional values.
    /// </summary>
    public MathVec2DistanceOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Compute the dot product of two 2D vectors.
/// </summary>
public sealed class MathVec2DotOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2DotOptions.
    /// </summary>
    public MathVec2DotOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2DotOptions with positional values.
    /// </summary>
    public MathVec2DotOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the length of a 2D vector.
/// </summary>
public sealed class MathVec2LengthOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2LengthOptions.
    /// </summary>
    public MathVec2LengthOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2LengthOptions with positional values.
    /// </summary>
    public MathVec2LengthOptions(Vector2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return the squared length of a 2D vector.
/// </summary>
public sealed class MathVec2LengthSquaredOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2LengthSquaredOptions.
    /// </summary>
    public MathVec2LengthSquaredOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2LengthSquaredOptions with positional values.
    /// </summary>
    public MathVec2LengthSquaredOptions(Vector2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Linearly interpolate between two 2D vectors.
/// </summary>
public sealed class MathVec2LerpOptions
{
    /// <summary>
    /// The vector at `t = 0`.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The vector at `t = 1`.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// The interpolation factor.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2LerpOptions.
    /// </summary>
    public MathVec2LerpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2LerpOptions with positional values.
    /// </summary>
    public MathVec2LerpOptions(Vector2 A, Vector2 B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }
}

/// <summary>
/// Return the component-wise maximum of two 2D vectors.
/// </summary>
public sealed class MathVec2MaxOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2MaxOptions.
    /// </summary>
    public MathVec2MaxOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2MaxOptions with positional values.
    /// </summary>
    public MathVec2MaxOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the component-wise minimum of two 2D vectors.
/// </summary>
public sealed class MathVec2MinOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2MinOptions.
    /// </summary>
    public MathVec2MinOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2MinOptions with positional values.
    /// </summary>
    public MathVec2MinOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Multiply two 2D vectors component-wise.
/// </summary>
public sealed class MathVec2MultiplyOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2MultiplyOptions.
    /// </summary>
    public MathVec2MultiplyOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2MultiplyOptions with positional values.
    /// </summary>
    public MathVec2MultiplyOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Negate a 2D vector.
/// </summary>
public sealed class MathVec2NegateOptions
{
    /// <summary>
    /// The vector to negate.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2NegateOptions.
    /// </summary>
    public MathVec2NegateOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2NegateOptions with positional values.
    /// </summary>
    public MathVec2NegateOptions(Vector2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Normalize a 2D vector to unit length.
/// </summary>
public sealed class MathVec2NormalizeOptions
{
    /// <summary>
    /// The vector to normalize.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2NormalizeOptions.
    /// </summary>
    public MathVec2NormalizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2NormalizeOptions with positional values.
    /// </summary>
    public MathVec2NormalizeOptions(Vector2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Return a 2D vector rotated 90 degrees counter-clockwise.
/// </summary>
public sealed class MathVec2PerpendicularOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2PerpendicularOptions.
    /// </summary>
    public MathVec2PerpendicularOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2PerpendicularOptions with positional values.
    /// </summary>
    public MathVec2PerpendicularOptions(Vector2 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Reflect a 2D vector about a normal.
/// </summary>
public sealed class MathVec2ReflectOptions
{
    /// <summary>
    /// The reflection normal.
    /// </summary>
    public Vector2 Normal { get; set; }

    /// <summary>
    /// The vector to reflect.
    /// </summary>
    public Vector2 Vector { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2ReflectOptions.
    /// </summary>
    public MathVec2ReflectOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2ReflectOptions with positional values.
    /// </summary>
    public MathVec2ReflectOptions(Vector2 Vector, Vector2 Normal)
    {
        this.Vector = Vector;
        this.Normal = Normal;
    }
}

/// <summary>
/// Scale a 2D vector by a scalar.
/// </summary>
public sealed class MathVec2ScaleOptions
{
    /// <summary>
    /// The scale factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The vector to scale.
    /// </summary>
    public Vector2 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2ScaleOptions.
    /// </summary>
    public MathVec2ScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2ScaleOptions with positional values.
    /// </summary>
    public MathVec2ScaleOptions(Vector2 Value, double Factor)
    {
        this.Value = Value;
        this.Factor = Factor;
    }
}

/// <summary>
/// Subtract two 2D vectors.
/// </summary>
public sealed class MathVec2SubtractOptions
{
    /// <summary>
    /// The first 2D vector.
    /// </summary>
    public Vector2 A { get; set; }

    /// <summary>
    /// The second 2D vector.
    /// </summary>
    public Vector2 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec2SubtractOptions.
    /// </summary>
    public MathVec2SubtractOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec2SubtractOptions with positional values.
    /// </summary>
    public MathVec2SubtractOptions(Vector2 A, Vector2 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Add two 3D vectors.
/// </summary>
public sealed class MathVec3AddOptions
{
    /// <summary>
    /// The first 3D vector.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The second 3D vector.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3AddOptions.
    /// </summary>
    public MathVec3AddOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3AddOptions with positional values.
    /// </summary>
    public MathVec3AddOptions(Vector3 A, Vector3 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Compute the cross product of two 3D vectors.
/// </summary>
public sealed class MathVec3CrossOptions
{
    /// <summary>
    /// The first 3D vector.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The second 3D vector.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3CrossOptions.
    /// </summary>
    public MathVec3CrossOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3CrossOptions with positional values.
    /// </summary>
    public MathVec3CrossOptions(Vector3 A, Vector3 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Compute the dot product of two 3D vectors.
/// </summary>
public sealed class MathVec3DotOptions
{
    /// <summary>
    /// The first 3D vector.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The second 3D vector.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3DotOptions.
    /// </summary>
    public MathVec3DotOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3DotOptions with positional values.
    /// </summary>
    public MathVec3DotOptions(Vector3 A, Vector3 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the length of a 3D vector.
/// </summary>
public sealed class MathVec3LengthOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector3 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3LengthOptions.
    /// </summary>
    public MathVec3LengthOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3LengthOptions with positional values.
    /// </summary>
    public MathVec3LengthOptions(Vector3 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Linearly interpolate between two 3D vectors.
/// </summary>
public sealed class MathVec3LerpOptions
{
    /// <summary>
    /// The vector at `t = 0`.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The vector at `t = 1`.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// The interpolation factor.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3LerpOptions.
    /// </summary>
    public MathVec3LerpOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3LerpOptions with positional values.
    /// </summary>
    public MathVec3LerpOptions(Vector3 A, Vector3 B, double T)
    {
        this.A = A;
        this.B = B;
        this.T = T;
    }
}

/// <summary>
/// Multiply two 3D vectors component-wise.
/// </summary>
public sealed class MathVec3MultiplyOptions
{
    /// <summary>
    /// The first 3D vector.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The second 3D vector.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3MultiplyOptions.
    /// </summary>
    public MathVec3MultiplyOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3MultiplyOptions with positional values.
    /// </summary>
    public MathVec3MultiplyOptions(Vector3 A, Vector3 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Negate a 3D vector.
/// </summary>
public sealed class MathVec3NegateOptions
{
    /// <summary>
    /// The vector to negate.
    /// </summary>
    public Vector3 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3NegateOptions.
    /// </summary>
    public MathVec3NegateOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3NegateOptions with positional values.
    /// </summary>
    public MathVec3NegateOptions(Vector3 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Normalize a 3D vector to unit length.
/// </summary>
public sealed class MathVec3NormalizeOptions
{
    /// <summary>
    /// The vector to normalize.
    /// </summary>
    public Vector3 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3NormalizeOptions.
    /// </summary>
    public MathVec3NormalizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3NormalizeOptions with positional values.
    /// </summary>
    public MathVec3NormalizeOptions(Vector3 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Scale a 3D vector by a scalar.
/// </summary>
public sealed class MathVec3ScaleOptions
{
    /// <summary>
    /// The scale factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The vector to scale.
    /// </summary>
    public Vector3 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3ScaleOptions.
    /// </summary>
    public MathVec3ScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3ScaleOptions with positional values.
    /// </summary>
    public MathVec3ScaleOptions(Vector3 Value, double Factor)
    {
        this.Value = Value;
        this.Factor = Factor;
    }
}

/// <summary>
/// Subtract two 3D vectors.
/// </summary>
public sealed class MathVec3SubtractOptions
{
    /// <summary>
    /// The first 3D vector.
    /// </summary>
    public Vector3 A { get; set; }

    /// <summary>
    /// The second 3D vector.
    /// </summary>
    public Vector3 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3SubtractOptions.
    /// </summary>
    public MathVec3SubtractOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3SubtractOptions with positional values.
    /// </summary>
    public MathVec3SubtractOptions(Vector3 A, Vector3 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the XY components of a 3D vector.
/// </summary>
public sealed class MathVec3XyOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector3 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec3XyOptions.
    /// </summary>
    public MathVec3XyOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec3XyOptions with positional values.
    /// </summary>
    public MathVec3XyOptions(Vector3 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Add two 4D vectors.
/// </summary>
public sealed class MathVec4AddOptions
{
    /// <summary>
    /// The first 4D vector.
    /// </summary>
    public Vector4 A { get; set; }

    /// <summary>
    /// The second 4D vector.
    /// </summary>
    public Vector4 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4AddOptions.
    /// </summary>
    public MathVec4AddOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4AddOptions with positional values.
    /// </summary>
    public MathVec4AddOptions(Vector4 A, Vector4 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Compute the dot product of two 4D vectors.
/// </summary>
public sealed class MathVec4DotOptions
{
    /// <summary>
    /// The first 4D vector.
    /// </summary>
    public Vector4 A { get; set; }

    /// <summary>
    /// The second 4D vector.
    /// </summary>
    public Vector4 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4DotOptions.
    /// </summary>
    public MathVec4DotOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4DotOptions with positional values.
    /// </summary>
    public MathVec4DotOptions(Vector4 A, Vector4 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Return the length of a 4D vector.
/// </summary>
public sealed class MathVec4LengthOptions
{
    /// <summary>
    /// The input vector.
    /// </summary>
    public Vector4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4LengthOptions.
    /// </summary>
    public MathVec4LengthOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4LengthOptions with positional values.
    /// </summary>
    public MathVec4LengthOptions(Vector4 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Normalize a 4D vector to unit length.
/// </summary>
public sealed class MathVec4NormalizeOptions
{
    /// <summary>
    /// The vector to normalize.
    /// </summary>
    public Vector4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4NormalizeOptions.
    /// </summary>
    public MathVec4NormalizeOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4NormalizeOptions with positional values.
    /// </summary>
    public MathVec4NormalizeOptions(Vector4 Value)
    {
        this.Value = Value;
    }
}

/// <summary>
/// Scale a 4D vector by a scalar.
/// </summary>
public sealed class MathVec4ScaleOptions
{
    /// <summary>
    /// The scale factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The vector to scale.
    /// </summary>
    public Vector4 Value { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4ScaleOptions.
    /// </summary>
    public MathVec4ScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4ScaleOptions with positional values.
    /// </summary>
    public MathVec4ScaleOptions(Vector4 Value, double Factor)
    {
        this.Value = Value;
        this.Factor = Factor;
    }
}

/// <summary>
/// Subtract two 4D vectors.
/// </summary>
public sealed class MathVec4SubtractOptions
{
    /// <summary>
    /// The first 4D vector.
    /// </summary>
    public Vector4 A { get; set; }

    /// <summary>
    /// The second 4D vector.
    /// </summary>
    public Vector4 B { get; set; }

    /// <summary>
    /// Initializes a new instance of MathVec4SubtractOptions.
    /// </summary>
    public MathVec4SubtractOptions() { }

    /// <summary>
    /// Initializes a new instance of MathVec4SubtractOptions with positional values.
    /// </summary>
    public MathVec4SubtractOptions(Vector4 A, Vector4 B)
    {
        this.A = A;
        this.B = B;
    }
}

/// <summary>
/// Update a 2D mesh's state, flags and geometry.
/// </summary>
public sealed class Mesh2dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The mesh faces.
    /// </summary>
    public List<MeshFace> Faces { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// Material name to sprite path.
    /// </summary>
    public Dictionary<string, string> Materials { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The mesh point channels.
    /// </summary>
    public List<Channel2d> Points { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The mesh vertices.
    /// </summary>
    public List<Vector2> Vertices { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions.
    /// </summary>
    public Mesh2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dConfigureOptions with positional values.
    /// </summary>
    public Mesh2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath, List<Vector2> Vertices)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
        this.Vertices = Vertices;
    }
}

/// <summary>
/// Create a 2D mesh node with optional texture, origin and bitmap size.
/// </summary>
public sealed class Mesh2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The texture anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The default texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh2dCreateOptions.
    /// </summary>
    public Mesh2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh2dCreateOptions with positional values.
    /// </summary>
    public Mesh2dCreateOptions(List<double> BitmapSize)
    {
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dCreateOptions with positional values.
    /// </summary>
    public Mesh2dCreateOptions(List<double> BitmapSize, string Name)
    {
        this.BitmapSize = BitmapSize;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dCreateOptions with positional values.
    /// </summary>
    public Mesh2dCreateOptions(List<double> BitmapSize, string Name, OsbOrigin? Origin)
    {
        this.BitmapSize = BitmapSize;
        this.Name = Name;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dCreateOptions with positional values.
    /// </summary>
    public Mesh2dCreateOptions(List<double> BitmapSize, string Name, OsbOrigin? Origin, string TexturePath)
    {
        this.BitmapSize = BitmapSize;
        this.Name = Name;
        this.Origin = Origin;
        this.TexturePath = TexturePath;
    }
}

/// <summary>
/// A request to reflect a 2D mesh state across its local axes.
/// </summary>
public sealed class Mesh2dRotationFlipOptions
{
    /// <summary>
    /// Whether to negate the rotation.
    /// </summary>
    public bool? Flip { get; set; }

    /// <summary>
    /// The state to update.
    /// </summary>
    public Object2dState State { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh2dRotationFlipOptions.
    /// </summary>
    public Mesh2dRotationFlipOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh2dRotationFlipOptions with positional values.
    /// </summary>
    public Mesh2dRotationFlipOptions(Object2dState State)
    {
        this.State = State;
    }

    /// <summary>
    /// Initializes a new instance of Mesh2dRotationFlipOptions with positional values.
    /// </summary>
    public Mesh2dRotationFlipOptions(Object2dState State, bool? Flip)
    {
        this.State = State;
        this.Flip = Flip;
    }
}

/// <summary>
/// Update a 3D mesh's state, flags and geometry.
/// </summary>
public sealed class Mesh3dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The mesh faces.
    /// </summary>
    public List<MeshFace> Faces { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// Material name to sprite path.
    /// </summary>
    public Dictionary<string, string> Materials { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The mesh point channels.
    /// </summary>
    public List<List<Keyframe3>> Points { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The mesh vertices.
    /// </summary>
    public List<Vector3> Vertices { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions.
    /// </summary>
    public Mesh3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, List<Vector3> Vertices)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.Vertices = Vertices;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dConfigureOptions with positional values.
    /// </summary>
    public Mesh3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, List<MeshFace> Faces, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, Dictionary<string, string> Materials, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, List<Vector3> Vertices, double? ZDepth)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Faces = Faces;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Materials = Materials;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.Vertices = Vertices;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// Create a 3D mesh node with optional name, texture, origin and bitmap size.
/// </summary>
public sealed class Mesh3dCreateOptions
{
    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh3dCreateOptions.
    /// </summary>
    public Mesh3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh3dCreateOptions with positional values.
    /// </summary>
    public Mesh3dCreateOptions(string Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// A request to reflect a 3D mesh state across its local axes.
/// </summary>
public sealed class Mesh3dRotationFlipOptions
{
    /// <summary>
    /// Whether to negate the rotation.
    /// </summary>
    public bool? Flip { get; set; }

    /// <summary>
    /// The state to update.
    /// </summary>
    public Object3dState State { get; set; }

    /// <summary>
    /// Initializes a new instance of Mesh3dRotationFlipOptions.
    /// </summary>
    public Mesh3dRotationFlipOptions() { }

    /// <summary>
    /// Initializes a new instance of Mesh3dRotationFlipOptions with positional values.
    /// </summary>
    public Mesh3dRotationFlipOptions(Object3dState State)
    {
        this.State = State;
    }

    /// <summary>
    /// Initializes a new instance of Mesh3dRotationFlipOptions with positional values.
    /// </summary>
    public Mesh3dRotationFlipOptions(Object3dState State, bool? Flip)
    {
        this.State = State;
        this.Flip = Flip;
    }
}

/// <summary>
/// Append a child node, sprite or sprite group to a 2D group node and return
/// the updated node.
/// </summary>
public sealed class Node2dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node2dChild Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node2d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dAddChildOptions.
    /// </summary>
    public Node2dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dAddChildOptions with positional values.
    /// </summary>
    public Node2dAddChildOptions(Node2dChild Child, Node2d Node)
    {
        this.Child = Child;
        this.Node = Node;
    }
}

/// <summary>
/// Append several child nodes, sprites and sprite groups to a 2D group node and
/// return the updated node.
/// </summary>
public sealed class Node2dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node2dChild> Children { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node2d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dAddChildrenOptions.
    /// </summary>
    public Node2dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dAddChildrenOptions with positional values.
    /// </summary>
    public Node2dAddChildrenOptions(List<Node2dChild> Children, Node2d Node)
    {
        this.Children = Children;
        this.Node = Node;
    }
}

/// <summary>
/// A node screen-bounds query.
/// </summary>
public sealed class Node2dBoundsOptions
{
    /// <summary>
    /// A custom bounds rectangle.
    /// </summary>
    public Box2 Bounds { get; set; }

    /// <summary>
    /// An additional origin offset.
    /// </summary>
    public Vector2 OriginOffset { get; set; }

    /// <summary>
    /// The sprite size including depth.
    /// </summary>
    public Vector3 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dBoundsOptions.
    /// </summary>
    public Node2dBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dBoundsOptions with positional values.
    /// </summary>
    public Node2dBoundsOptions(Vector3 Size, double Time)
    {
        this.Size = Size;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of Node2dBoundsOptions with positional values.
    /// </summary>
    public Node2dBoundsOptions(Vector3 Size, double Time, Box2 Bounds)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
    }

    /// <summary>
    /// Initializes a new instance of Node2dBoundsOptions with positional values.
    /// </summary>
    public Node2dBoundsOptions(Vector3 Size, double Time, Box2 Bounds, Vector2 OriginOffset)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
        this.OriginOffset = OriginOffset;
    }
}

/// <summary>
/// A node command-clear request.
/// </summary>
public sealed class Node2dClearOptions
{
    /// <summary>
    /// Whether overlapping commands are trimmed.
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds.
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The optional command kind to clear.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range end in milliseconds.
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dClearOptions.
    /// </summary>
    public Node2dClearOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dClearOptions with positional values.
    /// </summary>
    public Node2dClearOptions(bool? CleanCut)
    {
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of Node2dClearOptions with positional values.
    /// </summary>
    public Node2dClearOptions(bool? CleanCut, double? FromTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dClearOptions with positional values.
    /// </summary>
    public Node2dClearOptions(bool? CleanCut, double? FromTime, StoryboardCommandKind? Kind)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of Node2dClearOptions with positional values.
    /// </summary>
    public Node2dClearOptions(bool? CleanCut, double? FromTime, StoryboardCommandKind? Kind, double? ToTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.Kind = Kind;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// A 2D node command request (also used by scene-embedded nodes).
/// </summary>
public sealed class Node2dCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command's end value payload.
    /// </summary>
    public CommandValue End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The parameter kind for a parameter command.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The command's start value payload.
    /// </summary>
    public CommandValue Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions.
    /// </summary>
    public Node2dCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End, ParameterType? Parameter)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCommandOptions with positional values.
    /// </summary>
    public Node2dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End, ParameterType? Parameter, StoryboardCommandKind Kind)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
        this.Kind = Kind;
    }
}

/// <summary>
/// Update a 2D node's state and flags.
/// </summary>
public sealed class Node2dConfigureOptions
{
    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions.
    /// </summary>
    public Node2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor)
    {
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Node2dConfigureOptions with positional values.
    /// </summary>
    public Node2dConfigureOptions(Vector2 Anchor, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Anchor = Anchor;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }
}

/// <summary>
/// Create an empty 2D group node with an optional name and layer.
/// </summary>
public sealed class Node2dCreateOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dCreateOptions.
    /// </summary>
    public Node2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dCreateOptions with positional values.
    /// </summary>
    public Node2dCreateOptions(OsbLayer? Layer)
    {
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Node2dCreateOptions with positional values.
    /// </summary>
    public Node2dCreateOptions(OsbLayer? Layer, string Name)
    {
        this.Layer = Layer;
        this.Name = Name;
    }
}

/// <summary>
/// A node loop-group start request.
/// </summary>
public sealed class Node2dLoopOptions
{
    /// <summary>
    /// The number of iterations.
    /// </summary>
    public double Count { get; set; }

    /// <summary>
    /// The loop start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dLoopOptions.
    /// </summary>
    public Node2dLoopOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dLoopOptions with positional values.
    /// </summary>
    public Node2dLoopOptions(double Count)
    {
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of Node2dLoopOptions with positional values.
    /// </summary>
    public Node2dLoopOptions(double Count, double StartTime)
    {
        this.Count = Count;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A node name update request.
/// </summary>
public sealed class Node2dNameOptions
{
    /// <summary>
    /// The new display name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dNameOptions.
    /// </summary>
    public Node2dNameOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dNameOptions with positional values.
    /// </summary>
    public Node2dNameOptions(string Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// An orientation command request for a 2D node using quaternion interpolation.
/// </summary>
public sealed class Node2dOrientationOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending orientation quaternion.
    /// </summary>
    public Vector4 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The axes locked during quaternion interpolation.
    /// </summary>
    public List<ChannelAxis> LockedAxes { get; set; }

    /// <summary>
    /// The starting orientation quaternion.
    /// </summary>
    public Vector4 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions.
    /// </summary>
    public Node2dOrientationOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start, Vector4 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Node2dOrientationOptions with positional values.
    /// </summary>
    public Node2dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start, Vector4 End, List<ChannelAxis> LockedAxes)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.LockedAxes = LockedAxes;
    }
}

/// <summary>
/// A parameter command request for a 2D node.
/// </summary>
public sealed class Node2dParameterCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending scalar amount.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The parameter kind.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The starting scalar amount.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions.
    /// </summary>
    public Node2dParameterCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
    }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter, double Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node2dParameterCommandOptions with positional values.
    /// </summary>
    public Node2dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter, double Start, double End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// A scalar command request for a 2D node.
/// </summary>
public sealed class Node2dScalarCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending scalar value.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The starting scalar value.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions.
    /// </summary>
    public Node2dScalarCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions with positional values.
    /// </summary>
    public Node2dScalarCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions with positional values.
    /// </summary>
    public Node2dScalarCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions with positional values.
    /// </summary>
    public Node2dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions with positional values.
    /// </summary>
    public Node2dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime, double Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node2dScalarCommandOptions with positional values.
    /// </summary>
    public Node2dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime, double Start, double End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// Return the 2D node subtree's keyframed time span.
/// </summary>
public sealed class Node2dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node2d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dTimeRangeOptions.
    /// </summary>
    public Node2dTimeRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dTimeRangeOptions with positional values.
    /// </summary>
    public Node2dTimeRangeOptions(Node2d Node)
    {
        this.Node = Node;
    }
}

/// <summary>
/// A node trigger-group start request.
/// </summary>
public sealed class Node2dTriggerOptions
{
    /// <summary>
    /// The trigger end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The trigger group index.
    /// </summary>
    public int Group { get; set; }

    /// <summary>
    /// The trigger name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The trigger start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dTriggerOptions.
    /// </summary>
    public Node2dTriggerOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dTriggerOptions with positional values.
    /// </summary>
    public Node2dTriggerOptions(double EndTime)
    {
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dTriggerOptions with positional values.
    /// </summary>
    public Node2dTriggerOptions(double EndTime, int Group)
    {
        this.EndTime = EndTime;
        this.Group = Group;
    }

    /// <summary>
    /// Initializes a new instance of Node2dTriggerOptions with positional values.
    /// </summary>
    public Node2dTriggerOptions(double EndTime, int Group, string Name)
    {
        this.EndTime = EndTime;
        this.Group = Group;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Node2dTriggerOptions with positional values.
    /// </summary>
    public Node2dTriggerOptions(double EndTime, int Group, string Name, double StartTime)
    {
        this.EndTime = EndTime;
        this.Group = Group;
        this.Name = Name;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A vector command request for a 2D node.
/// </summary>
public sealed class Node2dVectorCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending vector value.
    /// </summary>
    public Vector2 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The starting vector value.
    /// </summary>
    public Vector2 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions.
    /// </summary>
    public Node2dVectorCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions with positional values.
    /// </summary>
    public Node2dVectorCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions with positional values.
    /// </summary>
    public Node2dVectorCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions with positional values.
    /// </summary>
    public Node2dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions with positional values.
    /// </summary>
    public Node2dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime, Vector2 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node2dVectorCommandOptions with positional values.
    /// </summary>
    public Node2dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime, Vector2 Start, Vector2 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// Append a child node, sprite or sprite group to a 3D group node and return
/// the updated node.
/// </summary>
public sealed class Node3dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node3dChild Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node3d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dAddChildOptions.
    /// </summary>
    public Node3dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dAddChildOptions with positional values.
    /// </summary>
    public Node3dAddChildOptions(Node3dChild Child, Node3d Node)
    {
        this.Child = Child;
        this.Node = Node;
    }
}

/// <summary>
/// Append several child nodes, sprites and sprite groups to a 3D group node and
/// return the updated node.
/// </summary>
public sealed class Node3dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node3dChild> Children { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node3d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dAddChildrenOptions.
    /// </summary>
    public Node3dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dAddChildrenOptions with positional values.
    /// </summary>
    public Node3dAddChildrenOptions(List<Node3dChild> Children, Node3d Node)
    {
        this.Children = Children;
        this.Node = Node;
    }
}

/// <summary>
/// A node screen-bounds query in 3D.
/// </summary>
public sealed class Node3dBoundsOptions
{
    /// <summary>
    /// A custom bounds rectangle.
    /// </summary>
    public Box2 Bounds { get; set; }

    /// <summary>
    /// An additional origin offset.
    /// </summary>
    public Vector2 OriginOffset { get; set; }

    /// <summary>
    /// The sprite size including depth.
    /// </summary>
    public Vector3 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dBoundsOptions.
    /// </summary>
    public Node3dBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dBoundsOptions with positional values.
    /// </summary>
    public Node3dBoundsOptions(Vector3 Size, double Time)
    {
        this.Size = Size;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of Node3dBoundsOptions with positional values.
    /// </summary>
    public Node3dBoundsOptions(Vector3 Size, double Time, Box2 Bounds)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
    }

    /// <summary>
    /// Initializes a new instance of Node3dBoundsOptions with positional values.
    /// </summary>
    public Node3dBoundsOptions(Vector3 Size, double Time, Box2 Bounds, Vector2 OriginOffset)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
        this.OriginOffset = OriginOffset;
    }
}

/// <summary>
/// A 3D node command-clear request.
/// </summary>
public sealed class Node3dClearOptions
{
    /// <summary>
    /// Whether overlapping commands are trimmed.
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds.
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The optional command kind to clear.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range end in milliseconds.
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dClearOptions.
    /// </summary>
    public Node3dClearOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dClearOptions with positional values.
    /// </summary>
    public Node3dClearOptions(bool? CleanCut)
    {
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of Node3dClearOptions with positional values.
    /// </summary>
    public Node3dClearOptions(bool? CleanCut, double? FromTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dClearOptions with positional values.
    /// </summary>
    public Node3dClearOptions(bool? CleanCut, double? FromTime, StoryboardCommandKind? Kind)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of Node3dClearOptions with positional values.
    /// </summary>
    public Node3dClearOptions(bool? CleanCut, double? FromTime, StoryboardCommandKind? Kind, double? ToTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.Kind = Kind;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// A 3D node command request.
/// </summary>
public sealed class Node3dCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command's end value payload.
    /// </summary>
    public CommandValue End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The parameter kind for a parameter command.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The command's start value payload.
    /// </summary>
    public CommandValue Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions.
    /// </summary>
    public Node3dCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End, ParameterType? Parameter)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCommandOptions with positional values.
    /// </summary>
    public Node3dCommandOptions(EasingValue Easing, double StartTime, double EndTime, CommandValue Start, CommandValue End, ParameterType? Parameter, StoryboardCommandKind Kind)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Parameter = Parameter;
        this.Kind = Kind;
    }
}

/// <summary>
/// Update a 3D node's state and flags.
/// </summary>
public sealed class Node3dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions.
    /// </summary>
    public Node3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Node3dConfigureOptions with positional values.
    /// </summary>
    public Node3dConfigureOptions(double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, double? ZDepth)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// A `Node3d.create` request: an empty group node.
/// </summary>
public sealed class Node3dCreateOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dCreateOptions.
    /// </summary>
    public Node3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dCreateOptions with positional values.
    /// </summary>
    public Node3dCreateOptions(OsbLayer? Layer)
    {
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Node3dCreateOptions with positional values.
    /// </summary>
    public Node3dCreateOptions(OsbLayer? Layer, string Name)
    {
        this.Layer = Layer;
        this.Name = Name;
    }
}

/// <summary>
/// A 3D node loop-group start request.
/// </summary>
public sealed class Node3dLoopOptions
{
    /// <summary>
    /// The number of iterations.
    /// </summary>
    public double Count { get; set; }

    /// <summary>
    /// The loop start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dLoopOptions.
    /// </summary>
    public Node3dLoopOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dLoopOptions with positional values.
    /// </summary>
    public Node3dLoopOptions(double Count)
    {
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of Node3dLoopOptions with positional values.
    /// </summary>
    public Node3dLoopOptions(double Count, double StartTime)
    {
        this.Count = Count;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A 3D node name update request.
/// </summary>
public sealed class Node3dNameOptions
{
    /// <summary>
    /// The new display name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dNameOptions.
    /// </summary>
    public Node3dNameOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dNameOptions with positional values.
    /// </summary>
    public Node3dNameOptions(string Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// An orientation command request for a 3D node using quaternion interpolation.
/// </summary>
public sealed class Node3dOrientationOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending orientation quaternion.
    /// </summary>
    public Vector4 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The axes locked during quaternion interpolation.
    /// </summary>
    public List<ChannelAxis> LockedAxes { get; set; }

    /// <summary>
    /// The starting orientation quaternion.
    /// </summary>
    public Vector4 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions.
    /// </summary>
    public Node3dOrientationOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start, Vector4 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Node3dOrientationOptions with positional values.
    /// </summary>
    public Node3dOrientationOptions(EasingValue Easing, double StartTime, double EndTime, Vector4 Start, Vector4 End, List<ChannelAxis> LockedAxes)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.LockedAxes = LockedAxes;
    }
}

/// <summary>
/// A parameter command request for a 3D node.
/// </summary>
public sealed class Node3dParameterCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending scalar amount.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The parameter kind.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The starting scalar amount.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions.
    /// </summary>
    public Node3dParameterCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
    }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter, double Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node3dParameterCommandOptions with positional values.
    /// </summary>
    public Node3dParameterCommandOptions(EasingValue Easing, double StartTime, double EndTime, ParameterType? Parameter, double Start, double End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Parameter = Parameter;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// A scalar command request for a 3D node.
/// </summary>
public sealed class Node3dScalarCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending scalar value.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The starting scalar value.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions.
    /// </summary>
    public Node3dScalarCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions with positional values.
    /// </summary>
    public Node3dScalarCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions with positional values.
    /// </summary>
    public Node3dScalarCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions with positional values.
    /// </summary>
    public Node3dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions with positional values.
    /// </summary>
    public Node3dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime, double Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node3dScalarCommandOptions with positional values.
    /// </summary>
    public Node3dScalarCommandOptions(EasingValue Easing, double StartTime, double EndTime, double Start, double End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// Return the 3D node subtree's keyframed time span.
/// </summary>
public sealed class Node3dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node3d Node { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dTimeRangeOptions.
    /// </summary>
    public Node3dTimeRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dTimeRangeOptions with positional values.
    /// </summary>
    public Node3dTimeRangeOptions(Node3d Node)
    {
        this.Node = Node;
    }
}

/// <summary>
/// A 3D node trigger-group start request.
/// </summary>
public sealed class Node3dTriggerOptions
{
    /// <summary>
    /// The trigger end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The trigger group index.
    /// </summary>
    public int Group { get; set; }

    /// <summary>
    /// The trigger name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The trigger start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dTriggerOptions.
    /// </summary>
    public Node3dTriggerOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dTriggerOptions with positional values.
    /// </summary>
    public Node3dTriggerOptions(double EndTime)
    {
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dTriggerOptions with positional values.
    /// </summary>
    public Node3dTriggerOptions(double EndTime, int Group)
    {
        this.EndTime = EndTime;
        this.Group = Group;
    }

    /// <summary>
    /// Initializes a new instance of Node3dTriggerOptions with positional values.
    /// </summary>
    public Node3dTriggerOptions(double EndTime, int Group, string Name)
    {
        this.EndTime = EndTime;
        this.Group = Group;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Node3dTriggerOptions with positional values.
    /// </summary>
    public Node3dTriggerOptions(double EndTime, int Group, string Name, double StartTime)
    {
        this.EndTime = EndTime;
        this.Group = Group;
        this.Name = Name;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A vector command request for a 3D node.
/// </summary>
public sealed class Node3dVectorCommandOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The ending vector value.
    /// </summary>
    public Vector3 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The starting vector value.
    /// </summary>
    public Vector3 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions.
    /// </summary>
    public Node3dVectorCommandOptions() { }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions with positional values.
    /// </summary>
    public Node3dVectorCommandOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions with positional values.
    /// </summary>
    public Node3dVectorCommandOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions with positional values.
    /// </summary>
    public Node3dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions with positional values.
    /// </summary>
    public Node3dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime, Vector3 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Node3dVectorCommandOptions with positional values.
    /// </summary>
    public Node3dVectorCommandOptions(EasingValue Easing, double StartTime, double EndTime, Vector3 Start, Vector3 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }
}

/// <summary>
/// Append a child to a 2D object.
/// </summary>
public sealed class Object2dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node2dChild Child { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dAddChildOptions.
    /// </summary>
    public Object2dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dAddChildOptions with positional values.
    /// </summary>
    public Object2dAddChildOptions(Node2dChild Child)
    {
        this.Child = Child;
    }
}

/// <summary>
/// Append several children to a 2D object.
/// </summary>
public sealed class Object2dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node2dChild> Children { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dAddChildrenOptions.
    /// </summary>
    public Object2dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dAddChildrenOptions with positional values.
    /// </summary>
    public Object2dAddChildrenOptions(List<Node2dChild> Children)
    {
        this.Children = Children;
    }
}

/// <summary>
/// An additive-blend mutation request for a 2D sprite.
/// </summary>
public sealed class Object2dAdditiveOptions
{
    /// <summary>
    /// Whether additive blending is enabled.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dAdditiveOptions.
    /// </summary>
    public Object2dAdditiveOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dAdditiveOptions with positional values.
    /// </summary>
    public Object2dAdditiveOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object2dAdditiveOptions with positional values.
    /// </summary>
    public Object2dAdditiveOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dAdditiveOptions with positional values.
    /// </summary>
    public Object2dAdditiveOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dAdditiveOptions with positional values.
    /// </summary>
    public Object2dAdditiveOptions(EasingValue Easing, double StartTime, double EndTime, bool? Additive)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Additive = Additive;
    }
}

/// <summary>
/// A 2D object color mutation request.
/// </summary>
public sealed class Object2dColorOptions
{
    /// <summary>
    /// A constant color value.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The color at the end.
    /// </summary>
    public Color4 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The color at the start.
    /// </summary>
    public Color4 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions.
    /// </summary>
    public Object2dColorOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start, Color4 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Object2dColorOptions with positional values.
    /// </summary>
    public Object2dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start, Color4 End, Color4 Color)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Color = Color;
    }
}

/// <summary>
/// Update a 2D object's initial state and flags.
/// </summary>
public sealed class Object2dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions.
    /// </summary>
    public Object2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Object2dConfigureOptions with positional values.
    /// </summary>
    public Object2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }
}

/// <summary>
/// A 2D object exclusion mutation request.
/// </summary>
public sealed class Object2dExcludeOptions
{
    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dExcludeOptions.
    /// </summary>
    public Object2dExcludeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dExcludeOptions with positional values.
    /// </summary>
    public Object2dExcludeOptions(bool Exclude)
    {
        this.Exclude = Exclude;
    }
}

/// <summary>
/// A 2D object fade-opacity mutation request.
/// </summary>
public sealed class Object2dFadeOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The opacity at the end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// A constant opacity value.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The opacity at the start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions.
    /// </summary>
    public Object2dFadeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start, double? End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Object2dFadeOptions with positional values.
    /// </summary>
    public Object2dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start, double? End, double? Opacity)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Opacity = Opacity;
    }
}

/// <summary>
/// Remove a child from a 2D object by index.
/// </summary>
public sealed class Object2dRemoveChildOptions
{
    /// <summary>
    /// The zero-based child index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dRemoveChildOptions.
    /// </summary>
    public Object2dRemoveChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dRemoveChildOptions with positional values.
    /// </summary>
    public Object2dRemoveChildOptions(int Index)
    {
        this.Index = Index;
    }
}

/// <summary>
/// Remove several children from a 2D object by index.
/// </summary>
public sealed class Object2dRemoveChildrenOptions
{
    /// <summary>
    /// The zero-based child indexes.
    /// </summary>
    public List<int> Indexes { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dRemoveChildrenOptions.
    /// </summary>
    public Object2dRemoveChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dRemoveChildrenOptions with positional values.
    /// </summary>
    public Object2dRemoveChildrenOptions(List<int> Indexes)
    {
        this.Indexes = Indexes;
    }
}

/// <summary>
/// A request to sample a 2D node.
/// </summary>
public sealed class Object2dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dStateOptions.
    /// </summary>
    public Object2dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dStateOptions with positional values.
    /// </summary>
    public Object2dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// An active-state query for a 2D object.
/// </summary>
public sealed class Object2dTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dTimeOptions.
    /// </summary>
    public Object2dTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dTimeOptions with positional values.
    /// </summary>
    public Object2dTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A `.osb` write request for a 2D object.
/// </summary>
public sealed class Object2dWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// Initializes a new instance of Object2dWriteOsbOptions.
    /// </summary>
    public Object2dWriteOsbOptions() { }

    /// <summary>
    /// Initializes a new instance of Object2dWriteOsbOptions with positional values.
    /// </summary>
    public Object2dWriteOsbOptions(ExportSettings ExportSettings)
    {
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// Append a child to a 3D object.
/// </summary>
public sealed class Object3dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node3dChild Child { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dAddChildOptions.
    /// </summary>
    public Object3dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dAddChildOptions with positional values.
    /// </summary>
    public Object3dAddChildOptions(Node3dChild Child)
    {
        this.Child = Child;
    }
}

/// <summary>
/// Append several children to a 3D object.
/// </summary>
public sealed class Object3dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node3dChild> Children { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dAddChildrenOptions.
    /// </summary>
    public Object3dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dAddChildrenOptions with positional values.
    /// </summary>
    public Object3dAddChildrenOptions(List<Node3dChild> Children)
    {
        this.Children = Children;
    }
}

/// <summary>
/// An additive-blend mutation request for a 3D sprite.
/// </summary>
public sealed class Object3dAdditiveOptions
{
    /// <summary>
    /// Whether additive blending is enabled.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dAdditiveOptions.
    /// </summary>
    public Object3dAdditiveOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dAdditiveOptions with positional values.
    /// </summary>
    public Object3dAdditiveOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object3dAdditiveOptions with positional values.
    /// </summary>
    public Object3dAdditiveOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dAdditiveOptions with positional values.
    /// </summary>
    public Object3dAdditiveOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dAdditiveOptions with positional values.
    /// </summary>
    public Object3dAdditiveOptions(EasingValue Easing, double StartTime, double EndTime, bool? Additive)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Additive = Additive;
    }
}

/// <summary>
/// A 3D object color mutation request.
/// </summary>
public sealed class Object3dColorOptions
{
    /// <summary>
    /// A constant color value.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The color at the end.
    /// </summary>
    public Color4 End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The color at the start.
    /// </summary>
    public Color4 Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions.
    /// </summary>
    public Object3dColorOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start, Color4 End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Object3dColorOptions with positional values.
    /// </summary>
    public Object3dColorOptions(EasingValue Easing, double StartTime, double EndTime, Color4 Start, Color4 End, Color4 Color)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Color = Color;
    }
}

/// <summary>
/// Update a 3D object's initial state and flags.
/// </summary>
public sealed class Object3dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions.
    /// </summary>
    public Object3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Object3dConfigureOptions with positional values.
    /// </summary>
    public Object3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }
}

/// <summary>
/// A 3D object exclusion mutation request.
/// </summary>
public sealed class Object3dExcludeOptions
{
    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dExcludeOptions.
    /// </summary>
    public Object3dExcludeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dExcludeOptions with positional values.
    /// </summary>
    public Object3dExcludeOptions(bool Exclude)
    {
        this.Exclude = Exclude;
    }
}

/// <summary>
/// A 3D object fade-opacity mutation request.
/// </summary>
public sealed class Object3dFadeOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public EasingValue Easing { get; set; }

    /// <summary>
    /// The opacity at the end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// A constant opacity value.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The opacity at the start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions.
    /// </summary>
    public Object3dFadeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing)
    {
        this.Easing = Easing;
    }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing, double StartTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing, double StartTime, double EndTime)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
    }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start, double? End)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of Object3dFadeOptions with positional values.
    /// </summary>
    public Object3dFadeOptions(EasingValue Easing, double StartTime, double EndTime, double? Start, double? End, double? Opacity)
    {
        this.Easing = Easing;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Start = Start;
        this.End = End;
        this.Opacity = Opacity;
    }
}

/// <summary>
/// Remove a child from a 3D object by index.
/// </summary>
public sealed class Object3dRemoveChildOptions
{
    /// <summary>
    /// The zero-based child index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dRemoveChildOptions.
    /// </summary>
    public Object3dRemoveChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dRemoveChildOptions with positional values.
    /// </summary>
    public Object3dRemoveChildOptions(int Index)
    {
        this.Index = Index;
    }
}

/// <summary>
/// Remove several children from a 3D object by index.
/// </summary>
public sealed class Object3dRemoveChildrenOptions
{
    /// <summary>
    /// The zero-based child indexes.
    /// </summary>
    public List<int> Indexes { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dRemoveChildrenOptions.
    /// </summary>
    public Object3dRemoveChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dRemoveChildrenOptions with positional values.
    /// </summary>
    public Object3dRemoveChildrenOptions(List<int> Indexes)
    {
        this.Indexes = Indexes;
    }
}

/// <summary>
/// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
/// </summary>
public sealed class Object3dRotationFlipOptions
{
    /// <summary>
    /// Whether to negate the rotation.
    /// </summary>
    public bool? Flip { get; set; }

    /// <summary>
    /// The state to update.
    /// </summary>
    public Object3dState State { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dRotationFlipOptions.
    /// </summary>
    public Object3dRotationFlipOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dRotationFlipOptions with positional values.
    /// </summary>
    public Object3dRotationFlipOptions(Object3dState State)
    {
        this.State = State;
    }

    /// <summary>
    /// Initializes a new instance of Object3dRotationFlipOptions with positional values.
    /// </summary>
    public Object3dRotationFlipOptions(Object3dState State, bool? Flip)
    {
        this.State = State;
        this.Flip = Flip;
    }
}

/// <summary>
/// A request to sample a 3D node.
/// </summary>
public sealed class Object3dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dStateOptions.
    /// </summary>
    public Object3dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dStateOptions with positional values.
    /// </summary>
    public Object3dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// An active-state query for a 3D object.
/// </summary>
public sealed class Object3dTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dTimeOptions.
    /// </summary>
    public Object3dTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dTimeOptions with positional values.
    /// </summary>
    public Object3dTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A `.osb` write request for a 3D object.
/// </summary>
public sealed class Object3dWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// Initializes a new instance of Object3dWriteOsbOptions.
    /// </summary>
    public Object3dWriteOsbOptions() { }

    /// <summary>
    /// Initializes a new instance of Object3dWriteOsbOptions with positional values.
    /// </summary>
    public Object3dWriteOsbOptions(ExportSettings ExportSettings)
    {
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// An `.osu` optimization request.
/// </summary>
public sealed class OptimizeOsuOptions
{
    /// <summary>
    /// The `.osu` beatmap text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of OptimizeOsuOptions.
    /// </summary>
    public OptimizeOsuOptions() { }

    /// <summary>
    /// Initializes a new instance of OptimizeOsuOptions with positional values.
    /// </summary>
    public OptimizeOsuOptions(string Text)
    {
        this.Text = Text;
    }
}

/// <summary>
/// An `.osb` optimization request.
/// </summary>
public sealed class OptimizeRequestOptions
{
    /// <summary>
    /// Optional writer/export settings for the optimized `.osb` text.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptions Options { get; set; }

    /// <summary>
    /// The `.osb` storyboard text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of OptimizeRequestOptions.
    /// </summary>
    public OptimizeRequestOptions() { }

    /// <summary>
    /// Initializes a new instance of OptimizeRequestOptions with positional values.
    /// </summary>
    public OptimizeRequestOptions(OptimizeOptions Options, string Text)
    {
        this.Options = Options;
        this.Text = Text;
    }

    /// <summary>
    /// Initializes a new instance of OptimizeRequestOptions with positional values.
    /// </summary>
    public OptimizeRequestOptions(OptimizeOptions Options, string Text, ExportSettings ExportSettings)
    {
        this.Options = Options;
        this.Text = Text;
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// A live-model optimization/export request.
/// </summary>
public sealed class OptimizeStoryboardOptions
{
    /// <summary>
    /// Optional writer/export settings for the optimized `.osb` text.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptions Options { get; set; }

    /// <summary>
    /// The storyboard model (`Generator.storyboard` shape).
    /// </summary>
    public Storyboard Storyboard { get; set; }

    /// <summary>
    /// Initializes a new instance of OptimizeStoryboardOptions.
    /// </summary>
    public OptimizeStoryboardOptions() { }

    /// <summary>
    /// Initializes a new instance of OptimizeStoryboardOptions with positional values.
    /// </summary>
    public OptimizeStoryboardOptions(OptimizeOptions Options, Storyboard Storyboard)
    {
        this.Options = Options;
        this.Storyboard = Storyboard;
    }

    /// <summary>
    /// Initializes a new instance of OptimizeStoryboardOptions with positional values.
    /// </summary>
    public OptimizeStoryboardOptions(OptimizeOptions Options, Storyboard Storyboard, ExportSettings ExportSettings)
    {
        this.Options = Options;
        this.Storyboard = Storyboard;
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
/// </summary>
public sealed class OrientationResolveOptions
{
    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The orientation algorithm.
    /// </summary>
    public SpriteOrientation Orientation { get; set; }

    /// <summary>
    /// Initializes a new instance of OrientationResolveOptions.
    /// </summary>
    public OrientationResolveOptions() { }

    /// <summary>
    /// Initializes a new instance of OrientationResolveOptions with positional values.
    /// </summary>
    public OrientationResolveOptions(ProjectionContext Context, SpriteOrientation Orientation)
    {
        this.Context = Context;
        this.Orientation = Orientation;
    }
}

/// <summary>
/// Return an anchor origin's offset vector for an image size.
/// </summary>
public sealed class OriginGetOriginVectorOptions
{
    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }

    /// <summary>
    /// Initializes a new instance of OriginGetOriginVectorOptions.
    /// </summary>
    public OriginGetOriginVectorOptions() { }

    /// <summary>
    /// Initializes a new instance of OriginGetOriginVectorOptions with positional values.
    /// </summary>
    public OriginGetOriginVectorOptions(double Height, OsbOrigin Origin, double Width)
    {
        this.Height = Height;
        this.Origin = Origin;
        this.Width = Width;
    }
}

/// <summary>
/// Check whether a rotated sprite's bounds intersect the screen.
/// </summary>
public sealed class OriginInScreenBoundsOptions
{
    /// <summary>
    /// The resolved origin offset.
    /// </summary>
    public Vector2 Origin { get; set; }

    /// <summary>
    /// The sprite centre.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The rotation in radians.
    /// </summary>
    public double Rotation { get; set; }

    /// <summary>
    /// The sprite size.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// Initializes a new instance of OriginInScreenBoundsOptions.
    /// </summary>
    public OriginInScreenBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of OriginInScreenBoundsOptions with positional values.
    /// </summary>
    public OriginInScreenBoundsOptions(Vector2 Origin, Vector2 Position, double Rotation, Vector2 Size)
    {
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Size = Size;
    }
}

/// <summary>
/// Resolve a 3D anchor point relative to an image size and origin.
/// </summary>
public sealed class OriginResolveAnchor3dOptions
{
    /// <summary>
    /// The anchor offset in texture pixels.
    /// </summary>
    public Vector3 Anchor { get; set; }

    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }

    /// <summary>
    /// Initializes a new instance of OriginResolveAnchor3dOptions.
    /// </summary>
    public OriginResolveAnchor3dOptions() { }

    /// <summary>
    /// Initializes a new instance of OriginResolveAnchor3dOptions with positional values.
    /// </summary>
    public OriginResolveAnchor3dOptions(Vector3 Anchor, double Height, OsbOrigin Origin, double Width)
    {
        this.Anchor = Anchor;
        this.Height = Height;
        this.Origin = Origin;
        this.Width = Width;
    }
}

/// <summary>
/// Resolve a 2D anchor point relative to an image size and origin.
/// </summary>
public sealed class OriginResolveAnchorOptions
{
    /// <summary>
    /// The anchor offset in texture pixels.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }

    /// <summary>
    /// Initializes a new instance of OriginResolveAnchorOptions.
    /// </summary>
    public OriginResolveAnchorOptions() { }

    /// <summary>
    /// Initializes a new instance of OriginResolveAnchorOptions with positional values.
    /// </summary>
    public OriginResolveAnchorOptions(Vector2 Anchor, double Height, OsbOrigin Origin, double Width)
    {
        this.Anchor = Anchor;
        this.Height = Height;
        this.Origin = Origin;
        this.Width = Width;
    }
}

/// <summary>
/// An `.osz` export request.
/// </summary>
public sealed class OszExportOptions
{
    /// <summary>
    /// The files to pack (they are stored under their base names).
    /// </summary>
    public List<string> Files { get; set; }

    /// <summary>
    /// The output `.osz` path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// Initializes a new instance of OszExportOptions.
    /// </summary>
    public OszExportOptions() { }

    /// <summary>
    /// Initializes a new instance of OszExportOptions with positional values.
    /// </summary>
    public OszExportOptions(List<string> Files, string Output)
    {
        this.Files = Files;
        this.Output = Output;
    }
}

/// <summary>
/// An `.osz` import request.
/// </summary>
public sealed class OszImportOptions
{
    /// <summary>
    /// The directory to extract into.
    /// </summary>
    public string OutputDir { get; set; }

    /// <summary>
    /// The `.osz` path.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of OszImportOptions.
    /// </summary>
    public OszImportOptions() { }

    /// <summary>
    /// Initializes a new instance of OszImportOptions with positional values.
    /// </summary>
    public OszImportOptions(string OutputDir, string Path)
    {
        this.OutputDir = OutputDir;
        this.Path = Path;
    }
}

/// <summary>
/// A request for the current object's parent in a tree.
/// </summary>
public sealed class ParentOptions
{
    /// <summary>
    /// The root scene, when resolving a scene child parent.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// The root 3D scene, when resolving a scene child parent.
    /// </summary>
    public Scene3d Scene3d { get; set; }

    /// <summary>
    /// Initializes a new instance of ParentOptions.
    /// </summary>
    public ParentOptions() { }

    /// <summary>
    /// Initializes a new instance of ParentOptions with positional values.
    /// </summary>
    public ParentOptions(Scene2d Scene)
    {
        this.Scene = Scene;
    }

    /// <summary>
    /// Initializes a new instance of ParentOptions with positional values.
    /// </summary>
    public ParentOptions(Scene2d Scene, Scene3d Scene3d)
    {
        this.Scene = Scene;
        this.Scene3d = Scene3d;
    }
}

/// <summary>
/// A binary STL/GLB parsing request.
/// </summary>
public sealed class ParseBytesOptions
{
    /// <summary>
    /// The file bytes.
    /// </summary>
    public List<int> Bytes { get; set; }

    /// <summary>
    /// Parsing/material options.
    /// </summary>
    public ObjParseOptions ParseOptions { get; set; }

    /// <summary>
    /// Initializes a new instance of ParseBytesOptions.
    /// </summary>
    public ParseBytesOptions() { }

    /// <summary>
    /// Initializes a new instance of ParseBytesOptions with positional values.
    /// </summary>
    public ParseBytesOptions(List<int> Bytes)
    {
        this.Bytes = Bytes;
    }

    /// <summary>
    /// Initializes a new instance of ParseBytesOptions with positional values.
    /// </summary>
    public ParseBytesOptions(List<int> Bytes, ObjParseOptions ParseOptions)
    {
        this.Bytes = Bytes;
        this.ParseOptions = ParseOptions;
    }
}

/// <summary>
/// A text-based OBJ parsing request.
/// </summary>
public sealed class ParseObjOptions
{
    /// <summary>
    /// Parsing/material options.
    /// </summary>
    public ObjParseOptions ParseOptions { get; set; }

    /// <summary>
    /// The OBJ text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of ParseObjOptions.
    /// </summary>
    public ParseObjOptions() { }

    /// <summary>
    /// Initializes a new instance of ParseObjOptions with positional values.
    /// </summary>
    public ParseObjOptions(string Text)
    {
        this.Text = Text;
    }

    /// <summary>
    /// Initializes a new instance of ParseObjOptions with positional values.
    /// </summary>
    public ParseObjOptions(string Text, ObjParseOptions ParseOptions)
    {
        this.Text = Text;
        this.ParseOptions = ParseOptions;
    }
}

/// <summary>
/// A request carrying a single file path.
/// </summary>
public sealed class PathOptions
{
    /// <summary>
    /// The input file path.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Initializes a new instance of PathOptions.
    /// </summary>
    public PathOptions() { }

    /// <summary>
    /// Initializes a new instance of PathOptions with positional values.
    /// </summary>
    public PathOptions(string Path)
    {
        this.Path = Path;
    }
}

/// <summary>
/// An integer random request (`min..max` with an exclusive upper bound).
/// </summary>
public sealed class RandomIntOptions
{
    /// <summary>
    /// The exclusive upper bound.
    /// </summary>
    public int Max { get; set; }

    /// <summary>
    /// The inclusive lower bound.
    /// </summary>
    public int Min { get; set; }

    /// <summary>
    /// Initializes a new instance of RandomIntOptions.
    /// </summary>
    public RandomIntOptions() { }

    /// <summary>
    /// Initializes a new instance of RandomIntOptions with positional values.
    /// </summary>
    public RandomIntOptions(int Max, int Min)
    {
        this.Max = Max;
        this.Min = Min;
    }
}

/// <summary>
/// A deterministic random request.
/// </summary>
public sealed class RandomOptions
{
    /// <summary>
    /// The exclusive upper bound.
    /// </summary>
    public double Max { get; set; }

    /// <summary>
    /// The inclusive lower bound.
    /// </summary>
    public double Min { get; set; }

    /// <summary>
    /// Initializes a new instance of RandomOptions.
    /// </summary>
    public RandomOptions() { }

    /// <summary>
    /// Initializes a new instance of RandomOptions with positional values.
    /// </summary>
    public RandomOptions(double Max, double Min)
    {
        this.Max = Max;
        this.Min = Min;
    }
}

/// <summary>
/// Set the deterministic RNG seed.
/// </summary>
public sealed class RandomSeedOptions
{
    /// <summary>
    /// The new RNG seed.
    /// </summary>
    public int Seed { get; set; }

    /// <summary>
    /// Initializes a new instance of RandomSeedOptions.
    /// </summary>
    public RandomSeedOptions() { }

    /// <summary>
    /// Initializes a new instance of RandomSeedOptions with positional values.
    /// </summary>
    public RandomSeedOptions(int Seed)
    {
        this.Seed = Seed;
    }
}

/// <summary>
/// A shape-rendering request: a canvas, a background and a shape list.
/// </summary>
public sealed class RenderShapesOptions
{
    /// <summary>
    /// The background colour (default transparent).
    /// </summary>
    public RgbaColor Background { get; set; }

    /// <summary>
    /// The canvas height in pixels.
    /// </summary>
    public int Height { get; set; }

    /// <summary>
    /// The output file path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The shapes to draw, in order.
    /// </summary>
    public List<Shape> Shapes { get; set; }

    /// <summary>
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    /// </summary>
    public int? Supersample { get; set; }

    /// <summary>
    /// The canvas width in pixels.
    /// </summary>
    public int Width { get; set; }

    /// <summary>
    /// Initializes a new instance of RenderShapesOptions.
    /// </summary>
    public RenderShapesOptions() { }

    /// <summary>
    /// Initializes a new instance of RenderShapesOptions with positional values.
    /// </summary>
    public RenderShapesOptions(int Width, int Height, List<Shape> Shapes, string Output)
    {
        this.Width = Width;
        this.Height = Height;
        this.Shapes = Shapes;
        this.Output = Output;
    }

    /// <summary>
    /// Initializes a new instance of RenderShapesOptions with positional values.
    /// </summary>
    public RenderShapesOptions(int Width, int Height, List<Shape> Shapes, string Output, RgbaColor Background)
    {
        this.Width = Width;
        this.Height = Height;
        this.Shapes = Shapes;
        this.Output = Output;
        this.Background = Background;
    }

    /// <summary>
    /// Initializes a new instance of RenderShapesOptions with positional values.
    /// </summary>
    public RenderShapesOptions(int Width, int Height, List<Shape> Shapes, string Output, RgbaColor Background, int? Supersample)
    {
        this.Width = Width;
        this.Height = Height;
        this.Shapes = Shapes;
        this.Output = Output;
        this.Background = Background;
        this.Supersample = Supersample;
    }
}

/// <summary>
/// A generic object lookup request against a scene or the generator runtime.
/// </summary>
public sealed class RuntimeObjectLookupOptions
{
    /// <summary>
    /// The object index to look up.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The object name to look up.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of RuntimeObjectLookupOptions.
    /// </summary>
    public RuntimeObjectLookupOptions() { }

    /// <summary>
    /// Initializes a new instance of RuntimeObjectLookupOptions with positional values.
    /// </summary>
    public RuntimeObjectLookupOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of RuntimeObjectLookupOptions with positional values.
    /// </summary>
    public RuntimeObjectLookupOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// Set a sample's excluded flag.
/// </summary>
public sealed class SampleExcludeOptions
{
    /// <summary>
    /// Whether the sample is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }

    /// <summary>
    /// Initializes a new instance of SampleExcludeOptions.
    /// </summary>
    public SampleExcludeOptions() { }

    /// <summary>
    /// Initializes a new instance of SampleExcludeOptions with positional values.
    /// </summary>
    public SampleExcludeOptions(bool Exclude)
    {
        this.Exclude = Exclude;
    }
}

/// <summary>
/// Write one sample to its `.osb` text line with writer settings.
/// </summary>
public sealed class SampleWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// Initializes a new instance of SampleWriteOsbOptions.
    /// </summary>
    public SampleWriteOsbOptions() { }

    /// <summary>
    /// Initializes a new instance of SampleWriteOsbOptions with positional values.
    /// </summary>
    public SampleWriteOsbOptions(ExportSettings ExportSettings)
    {
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// A `Scene2d.addChild` request: append a child node, sprite or group to a
/// scene's root.
/// </summary>
public sealed class Scene2dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node2dChild Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dAddChildOptions.
    /// </summary>
    public Scene2dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dAddChildOptions with positional values.
    /// </summary>
    public Scene2dAddChildOptions(Node2dChild Child, Scene2d Scene)
    {
        this.Child = Child;
        this.Scene = Scene;
    }
}

/// <summary>
/// A `Scene2d.addChildren` request: append several children to a scene's root.
/// </summary>
public sealed class Scene2dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node2dChild> Children { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dAddChildrenOptions.
    /// </summary>
    public Scene2dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dAddChildrenOptions with positional values.
    /// </summary>
    public Scene2dAddChildrenOptions(List<Node2dChild> Children, Scene2d Scene)
    {
        this.Children = Children;
        this.Scene = Scene;
    }
}

/// <summary>
/// Wire request for `Scene2d.addTimeline` with its payload fields.
/// </summary>
public sealed class Scene2dAddTimelineOptions
{
    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dAddTimelineOptions.
    /// </summary>
    public Scene2dAddTimelineOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dAddTimelineOptions with positional values.
    /// </summary>
    public Scene2dAddTimelineOptions(TimelineContext Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Update a 2D scene's state and flags.
/// </summary>
public sealed class Scene2dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions.
    /// </summary>
    public Scene2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dConfigureOptions with positional values.
    /// </summary>
    public Scene2dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }
}

/// <summary>
/// A `Scene2d.createNode` request: an empty group node.
/// </summary>
public sealed class Scene2dCreateNodeOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dCreateNodeOptions.
    /// </summary>
    public Scene2dCreateNodeOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dCreateNodeOptions with positional values.
    /// </summary>
    public Scene2dCreateNodeOptions(OsbLayer? Layer)
    {
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Scene2dCreateNodeOptions with positional values.
    /// </summary>
    public Scene2dCreateNodeOptions(OsbLayer? Layer, string Name)
    {
        this.Layer = Layer;
        this.Name = Name;
    }
}

/// <summary>
/// A `Scene2d.generate` request: a plain 2D scene.
/// </summary>
public sealed class Scene2dGenerateOptions
{
    /// <summary>
    /// The 2D scene.
    /// </summary>
    public Scene2d Input { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dGenerateOptions.
    /// </summary>
    public Scene2dGenerateOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dGenerateOptions with positional values.
    /// </summary>
    public Scene2dGenerateOptions(Scene2d Input)
    {
        this.Input = Input;
    }
}

/// <summary>
/// A 2D scene sampling request.
/// </summary>
public sealed class Scene2dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dStateOptions.
    /// </summary>
    public Scene2dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dStateOptions with positional values.
    /// </summary>
    public Scene2dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A `Scene2d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene2dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene2dTimeRangeOptions.
    /// </summary>
    public Scene2dTimeRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene2dTimeRangeOptions with positional values.
    /// </summary>
    public Scene2dTimeRangeOptions(Scene2d Scene)
    {
        this.Scene = Scene;
    }
}

/// <summary>
/// A `Scene3d.addChild` request: append a child node, sprite or group to a
/// scene's root list.
/// </summary>
public sealed class Scene3dAddChildOptions
{
    /// <summary>
    /// The child node, storyboard sprite or storyboard layer/group to append.
    /// </summary>
    public Node3dChild Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dAddChildOptions.
    /// </summary>
    public Scene3dAddChildOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dAddChildOptions with positional values.
    /// </summary>
    public Scene3dAddChildOptions(Node3dChild Child, Scene3d Scene)
    {
        this.Child = Child;
        this.Scene = Scene;
    }
}

/// <summary>
/// A `Scene3d.addChildren` request: append several children to a scene's root list.
/// </summary>
public sealed class Scene3dAddChildrenOptions
{
    /// <summary>
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    /// </summary>
    public List<Node3dChild> Children { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dAddChildrenOptions.
    /// </summary>
    public Scene3dAddChildrenOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dAddChildrenOptions with positional values.
    /// </summary>
    public Scene3dAddChildrenOptions(List<Node3dChild> Children, Scene3d Scene)
    {
        this.Children = Children;
        this.Scene = Scene;
    }
}

/// <summary>
/// Wire request for `Scene3d.addTimeline` with its payload fields.
/// </summary>
public sealed class Scene3dAddTimelineOptions
{
    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dAddTimelineOptions.
    /// </summary>
    public Scene3dAddTimelineOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dAddTimelineOptions with positional values.
    /// </summary>
    public Scene3dAddTimelineOptions(TimelineContext Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Update a 3D scene's state and flags.
/// </summary>
public sealed class Scene3dConfigureOptions
{
    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions.
    /// </summary>
    public Scene3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Scene3dConfigureOptions with positional values.
    /// </summary>
    public Scene3dConfigureOptions(double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }
}

/// <summary>
/// A `Scene3d.generate` request: a plain 3D scene.
/// </summary>
public sealed class Scene3dGenerateOptions
{
    /// <summary>
    /// The 3D scene.
    /// </summary>
    public Scene3d Input { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dGenerateOptions.
    /// </summary>
    public Scene3dGenerateOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dGenerateOptions with positional values.
    /// </summary>
    public Scene3dGenerateOptions(Scene3d Input)
    {
        this.Input = Input;
    }
}

/// <summary>
/// A 3D scene sampling request.
/// </summary>
public sealed class Scene3dStateOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dStateOptions.
    /// </summary>
    public Scene3dStateOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dStateOptions with positional values.
    /// </summary>
    public Scene3dStateOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// A `Scene3d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene3dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene3d Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of Scene3dTimeRangeOptions.
    /// </summary>
    public Scene3dTimeRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of Scene3dTimeRangeOptions with positional values.
    /// </summary>
    public Scene3dTimeRangeOptions(Scene3d Scene)
    {
        this.Scene = Scene;
    }
}

/// <summary>
/// A 3D scene camera factory request.
/// </summary>
public sealed class SceneCamera3dCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The 3D projection kind.
    /// </summary>
    public Camera3dKind? Kind { get; set; }

    /// <summary>
    /// An optional camera name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneCamera3dCreateOptions.
    /// </summary>
    public SceneCamera3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneCamera3dCreateOptions with positional values.
    /// </summary>
    public SceneCamera3dCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of SceneCamera3dCreateOptions with positional values.
    /// </summary>
    public SceneCamera3dCreateOptions(int? Index, Camera3dKind? Kind)
    {
        this.Index = Index;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of SceneCamera3dCreateOptions with positional values.
    /// </summary>
    public SceneCamera3dCreateOptions(int? Index, Camera3dKind? Kind, string Name)
    {
        this.Index = Index;
        this.Kind = Kind;
        this.Name = Name;
    }
}

/// <summary>
/// A 2D scene camera factory request.
/// </summary>
public sealed class SceneCameraCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional camera name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneCameraCreateOptions.
    /// </summary>
    public SceneCameraCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneCameraCreateOptions with positional values.
    /// </summary>
    public SceneCameraCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of SceneCameraCreateOptions with positional values.
    /// </summary>
    public SceneCameraCreateOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// A scene camera lookup request.
/// </summary>
public sealed class SceneCameraLookupOptions
{
    /// <summary>
    /// The camera index to look up.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The camera name to look up.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneCameraLookupOptions.
    /// </summary>
    public SceneCameraLookupOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneCameraLookupOptions with positional values.
    /// </summary>
    public SceneCameraLookupOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of SceneCameraLookupOptions with positional values.
    /// </summary>
    public SceneCameraLookupOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
/// </summary>
public sealed class SceneCreateOptions
{
    /// <summary>
    /// An optional scene selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional scene name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneCreateOptions.
    /// </summary>
    public SceneCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneCreateOptions with positional values.
    /// </summary>
    public SceneCreateOptions(int? Index)
    {
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of SceneCreateOptions with positional values.
    /// </summary>
    public SceneCreateOptions(int? Index, string Name)
    {
        this.Index = Index;
        this.Name = Name;
    }
}

/// <summary>
/// A `Generator.generateScene` request: the scene to bake.
/// </summary>
public sealed class SceneGenerateOptions
{
    /// <summary>
    /// The 2D or 3D scene.
    /// </summary>
    public Scene Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneGenerateOptions.
    /// </summary>
    public SceneGenerateOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneGenerateOptions with positional values.
    /// </summary>
    public SceneGenerateOptions(Scene Scene)
    {
        this.Scene = Scene;
    }
}

/// <summary>
/// A scene object factory request with a target scene.
/// </summary>
public sealed class SceneTargetOptions
{
    /// <summary>
    /// An optional layer.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// An optional object name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The target scene.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// The target 3D scene.
    /// </summary>
    public Scene3d Scene3d { get; set; }

    /// <summary>
    /// Initializes a new instance of SceneTargetOptions.
    /// </summary>
    public SceneTargetOptions() { }

    /// <summary>
    /// Initializes a new instance of SceneTargetOptions with positional values.
    /// </summary>
    public SceneTargetOptions(OsbLayer? Layer)
    {
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of SceneTargetOptions with positional values.
    /// </summary>
    public SceneTargetOptions(OsbLayer? Layer, string Name)
    {
        this.Layer = Layer;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of SceneTargetOptions with positional values.
    /// </summary>
    public SceneTargetOptions(OsbLayer? Layer, string Name, Scene2d Scene)
    {
        this.Layer = Layer;
        this.Name = Name;
        this.Scene = Scene;
    }

    /// <summary>
    /// Initializes a new instance of SceneTargetOptions with positional values.
    /// </summary>
    public SceneTargetOptions(OsbLayer? Layer, string Name, Scene2d Scene, Scene3d Scene3d)
    {
        this.Layer = Layer;
        this.Name = Name;
        this.Scene = Scene;
        this.Scene3d = Scene3d;
    }
}

/// <summary>
/// A Douglas-Peucker simplification request.
/// </summary>
public sealed class SimplifyOptions
{
    /// <summary>
    /// The polyline to simplify.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The maximum deviation to allow.
    /// </summary>
    public double Tolerance { get; set; }

    /// <summary>
    /// Initializes a new instance of SimplifyOptions.
    /// </summary>
    public SimplifyOptions() { }

    /// <summary>
    /// Initializes a new instance of SimplifyOptions with positional values.
    /// </summary>
    public SimplifyOptions(List<Vector2> Points, double Tolerance)
    {
        this.Points = Points;
        this.Tolerance = Tolerance;
    }
}

/// <summary>
/// Update a 2D sprite's state, flags and texture.
/// </summary>
public sealed class Sprite2dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions.
    /// </summary>
    public Sprite2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dConfigureOptions with positional values.
    /// </summary>
    public Sprite2dConfigureOptions(bool? Additive, Vector2 Anchor, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
    }
}

/// <summary>
/// Create a 2D sprite node value.
/// </summary>
public sealed class Sprite2dCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// Optional animation frame delay in milliseconds.
    /// </summary>
    public double? FrameDelay { get; set; }

    /// <summary>
    /// Optional animation frame count.
    /// </summary>
    public int? Frames { get; set; }

    /// <summary>
    /// Optional animation loop mode.
    /// </summary>
    public OsbLoopType? LoopType { get; set; }

    /// <summary>
    /// An optional sprite node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The 2D anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions.
    /// </summary>
    public Sprite2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType, string Name)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Sprite2dCreateOptions with positional values.
    /// </summary>
    public Sprite2dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType, string Name, OsbOrigin? Origin)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
        this.Name = Name;
        this.Origin = Origin;
    }
}

/// <summary>
/// Update a 3D sprite's state, flags and texture.
/// </summary>
public sealed class Sprite3dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions.
    /// </summary>
    public Sprite3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color)
    {
        this.Additive = Additive;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dConfigureOptions with positional values.
    /// </summary>
    public Sprite3dConfigureOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, double? ZDepth)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// Create a 3D sprite node value.
/// </summary>
public sealed class Sprite3dCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// Optional animation frame delay in milliseconds.
    /// </summary>
    public double? FrameDelay { get; set; }

    /// <summary>
    /// Optional animation frame count.
    /// </summary>
    public int? Frames { get; set; }

    /// <summary>
    /// Optional animation loop mode.
    /// </summary>
    public OsbLoopType? LoopType { get; set; }

    /// <summary>
    /// An optional sprite node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The 3D anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions.
    /// </summary>
    public Sprite3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType, string Name)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Sprite3dCreateOptions with positional values.
    /// </summary>
    public Sprite3dCreateOptions(string TexturePath, bool? Additive, double? FrameDelay, int? Frames, OsbLoopType? LoopType, string Name, int? Origin)
    {
        this.TexturePath = TexturePath;
        this.Additive = Additive;
        this.FrameDelay = FrameDelay;
        this.Frames = Frames;
        this.LoopType = LoopType;
        this.Name = Name;
        this.Origin = Origin;
    }
}

/// <summary>
/// An instance screen-bounds query.
/// </summary>
public sealed class SpriteBoundsOptions
{
    /// <summary>
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    /// </summary>
    public Box2 Bounds { get; set; }

    /// <summary>
    /// An additional origin offset in texture pixels.
    /// </summary>
    public Vector2 OriginOffset { get; set; }

    /// <summary>
    /// The sprite's bitmap size in pixels.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteBoundsOptions.
    /// </summary>
    public SpriteBoundsOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteBoundsOptions with positional values.
    /// </summary>
    public SpriteBoundsOptions(Vector2 Size, double Time)
    {
        this.Size = Size;
        this.Time = Time;
    }

    /// <summary>
    /// Initializes a new instance of SpriteBoundsOptions with positional values.
    /// </summary>
    public SpriteBoundsOptions(Vector2 Size, double Time, Box2 Bounds)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
    }

    /// <summary>
    /// Initializes a new instance of SpriteBoundsOptions with positional values.
    /// </summary>
    public SpriteBoundsOptions(Vector2 Size, double Time, Box2 Bounds, Vector2 OriginOffset)
    {
        this.Size = Size;
        this.Time = Time;
        this.Bounds = Bounds;
        this.OriginOffset = OriginOffset;
    }
}

/// <summary>
/// Clear commands of one kind on a sprite, optionally within a time range.
/// </summary>
public sealed class SpriteClearCommandsOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The command kind to clear.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteClearCommandsOptions.
    /// </summary>
    public SpriteClearCommandsOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteClearCommandsOptions with positional values.
    /// </summary>
    public SpriteClearCommandsOptions(StoryboardCommandKind Kind)
    {
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of SpriteClearCommandsOptions with positional values.
    /// </summary>
    public SpriteClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of SpriteClearCommandsOptions with positional values.
    /// </summary>
    public SpriteClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut, double? FromTime)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of SpriteClearCommandsOptions with positional values.
    /// </summary>
    public SpriteClearCommandsOptions(StoryboardCommandKind Kind, bool? CleanCut, double? FromTime, double? ToTime)
    {
        this.Kind = Kind;
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// Clear all commands on a sprite, optionally within a time range.
/// </summary>
public sealed class SpriteClearOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteClearOptions.
    /// </summary>
    public SpriteClearOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteClearOptions with positional values.
    /// </summary>
    public SpriteClearOptions(bool? CleanCut)
    {
        this.CleanCut = CleanCut;
    }

    /// <summary>
    /// Initializes a new instance of SpriteClearOptions with positional values.
    /// </summary>
    public SpriteClearOptions(bool? CleanCut, double? FromTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
    }

    /// <summary>
    /// Initializes a new instance of SpriteClearOptions with positional values.
    /// </summary>
    public SpriteClearOptions(bool? CleanCut, double? FromTime, double? ToTime)
    {
        this.CleanCut = CleanCut;
        this.FromTime = FromTime;
        this.ToTime = ToTime;
    }
}

/// <summary>
/// Set a sprite's excluded flag.
/// </summary>
public sealed class SpriteExcludeOptions
{
    /// <summary>
    /// Whether the sprite is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteExcludeOptions.
    /// </summary>
    public SpriteExcludeOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteExcludeOptions with positional values.
    /// </summary>
    public SpriteExcludeOptions(bool Exclude)
    {
        this.Exclude = Exclude;
    }
}

/// <summary>
/// Generate procedural sprite resources and return the manifest of written files.
/// </summary>
public sealed class SpriteGenerateOptions
{
    /// <summary>
    /// The sprite anchor in local `0..1` space.
    /// </summary>
    public List<double> Anchor { get; set; }

    /// <summary>
    /// The source bitmap size.
    /// </summary>
    public Vector2 BitmapSize { get; set; }

    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The output directory.
    /// </summary>
    public string OutDir { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjection Projection { get; set; }

    /// <summary>
    /// The source sprite path.
    /// </summary>
    public string SourcePath { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteGenerateOptions.
    /// </summary>
    public SpriteGenerateOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteGenerateOptions with positional values.
    /// </summary>
    public SpriteGenerateOptions(List<double> Anchor, Vector2 BitmapSize, ProjectionContext Context, string OutDir, SpriteProjection Projection, string SourcePath)
    {
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Context = Context;
        this.OutDir = OutDir;
        this.Projection = Projection;
        this.SourcePath = SourcePath;
    }
}

/// <summary>
/// Update a sprite's initial state, name or exclusion flag.
/// </summary>
public sealed class SpriteInitialStateOptions
{
    /// <summary>
    /// The new initial additive flag.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The new initial color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The new command split threshold.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The new excluded flag.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The new initial horizontal-flip flag.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// The new initial vertical-flip flag.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The new sprite name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The new initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The new anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The new initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The new initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The new initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The new texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions.
    /// </summary>
    public SpriteInitialStateOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color)
    {
        this.Additive = Additive;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of SpriteInitialStateOptions with positional values.
    /// </summary>
    public SpriteInitialStateOptions(bool? Additive, Color4 Color, double? CommandSplitThreshold, bool? Exclude, bool? FlipH, bool? FlipV, string Name, double? Opacity, OsbOrigin? Origin, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath)
    {
        this.Additive = Additive;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
    }
}

/// <summary>
/// Set a sprite's name.
/// </summary>
public sealed class SpriteNameOptions
{
    /// <summary>
    /// The new sprite name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteNameOptions.
    /// </summary>
    public SpriteNameOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteNameOptions with positional values.
    /// </summary>
    public SpriteNameOptions(string Name)
    {
        this.Name = Name;
    }
}

/// <summary>
/// A sprite handle pair plus a sample time.
/// </summary>
public sealed class SpriteTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteTimeOptions.
    /// </summary>
    public SpriteTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteTimeOptions with positional values.
    /// </summary>
    public SpriteTimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// Write one sprite to its `.osb` text form with writer settings.
/// </summary>
public sealed class SpriteWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// Initializes a new instance of SpriteWriteOsbOptions.
    /// </summary>
    public SpriteWriteOsbOptions() { }

    /// <summary>
    /// Initializes a new instance of SpriteWriteOsbOptions with positional values.
    /// </summary>
    public SpriteWriteOsbOptions(ExportSettings ExportSettings)
    {
        this.ExportSettings = ExportSettings;
    }
}

/// <summary>
/// Start a loop group.
/// </summary>
public sealed class StartLoopGroupOptions
{
    /// <summary>
    /// The number of iterations.
    /// </summary>
    public double Count { get; set; }

    /// <summary>
    /// The loop start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of StartLoopGroupOptions.
    /// </summary>
    public StartLoopGroupOptions() { }

    /// <summary>
    /// Initializes a new instance of StartLoopGroupOptions with positional values.
    /// </summary>
    public StartLoopGroupOptions(double StartTime, double Count)
    {
        this.StartTime = StartTime;
        this.Count = Count;
    }
}

/// <summary>
/// Start a trigger group.
/// </summary>
public sealed class StartTriggerGroupOptions
{
    /// <summary>
    /// The trigger end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The trigger group index.
    /// </summary>
    public int Group { get; set; }

    /// <summary>
    /// The trigger name (matches a hit object).
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The trigger start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of StartTriggerGroupOptions.
    /// </summary>
    public StartTriggerGroupOptions() { }

    /// <summary>
    /// Initializes a new instance of StartTriggerGroupOptions with positional values.
    /// </summary>
    public StartTriggerGroupOptions(string Name, double StartTime, double EndTime, int Group)
    {
        this.Name = Name;
        this.StartTime = StartTime;
        this.EndTime = EndTime;
        this.Group = Group;
    }
}

/// <summary>
/// A storyboard-to-video export request.
/// </summary>
public sealed class StoryboardVideoOptions
{
    /// <summary>
    /// An optional audio track to mux.
    /// </summary>
    public string AudioPath { get; set; }

    /// <summary>
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    /// </summary>
    public int? Crf { get; set; }

    /// <summary>
    /// The end time in seconds (defaults to the storyboard's duration).
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The frame rate (default `60`).
    /// </summary>
    public double? Fps { get; set; }

    /// <summary>
    /// The output height in pixels.
    /// </summary>
    public int Height { get; set; }

    /// <summary>
    /// The output video path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The output pixel format (default `yuv420p`).
    /// </summary>
    public PixelFormat? PixelFormat { get; set; }

    /// <summary>
    /// The storyboard playfield width (default `640`).
    /// </summary>
    public double? ResolutionX { get; set; }

    /// <summary>
    /// The storyboard playfield height (default `480`).
    /// </summary>
    public double? ResolutionY { get; set; }

    /// <summary>
    /// The directory textures are resolved against.
    /// </summary>
    public string ResourceDir { get; set; }

    /// <summary>
    /// The start time in seconds.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The `.osb` storyboard text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// The output width in pixels.
    /// </summary>
    public int Width { get; set; }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions.
    /// </summary>
    public StoryboardVideoOptions() { }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
        this.Fps = Fps;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, PixelFormat? PixelFormat)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
        this.Fps = Fps;
        this.PixelFormat = PixelFormat;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, PixelFormat? PixelFormat, double? ResolutionX)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
        this.Fps = Fps;
        this.PixelFormat = PixelFormat;
        this.ResolutionX = ResolutionX;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, PixelFormat? PixelFormat, double? ResolutionX, double? ResolutionY)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
        this.Fps = Fps;
        this.PixelFormat = PixelFormat;
        this.ResolutionX = ResolutionX;
        this.ResolutionY = ResolutionY;
    }

    /// <summary>
    /// Initializes a new instance of StoryboardVideoOptions with positional values.
    /// </summary>
    public StoryboardVideoOptions(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, PixelFormat? PixelFormat, double? ResolutionX, double? ResolutionY, double? Start)
    {
        this.Height = Height;
        this.Output = Output;
        this.ResourceDir = ResourceDir;
        this.Text = Text;
        this.Width = Width;
        this.AudioPath = AudioPath;
        this.Crf = Crf;
        this.End = End;
        this.Fps = Fps;
        this.PixelFormat = PixelFormat;
        this.ResolutionX = ResolutionX;
        this.ResolutionY = ResolutionY;
        this.Start = Start;
    }
}

/// <summary>
/// A polyline stroking request.
/// </summary>
public sealed class StrokeOptions
{
    /// <summary>
    /// Whether the centreline is closed (default `false`).
    /// </summary>
    public bool? Closed { get; set; }

    /// <summary>
    /// The centreline points.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The total stroke width.
    /// </summary>
    public double Width { get; set; }

    /// <summary>
    /// Initializes a new instance of StrokeOptions.
    /// </summary>
    public StrokeOptions() { }

    /// <summary>
    /// Initializes a new instance of StrokeOptions with positional values.
    /// </summary>
    public StrokeOptions(List<Vector2> Points, double Width)
    {
        this.Points = Points;
        this.Width = Width;
    }

    /// <summary>
    /// Initializes a new instance of StrokeOptions with positional values.
    /// </summary>
    public StrokeOptions(List<Vector2> Points, double Width, bool? Closed)
    {
        this.Points = Points;
        this.Width = Width;
        this.Closed = Closed;
    }
}

/// <summary>
/// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
/// </summary>
public sealed class SubdivisionOptions
{
    /// <summary>
    /// The sprite anchor in local `0..1` space.
    /// </summary>
    public List<double> Anchor { get; set; }

    /// <summary>
    /// The source bitmap size.
    /// </summary>
    public Vector2 BitmapSize { get; set; }

    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjection Projection { get; set; }

    /// <summary>
    /// Initializes a new instance of SubdivisionOptions.
    /// </summary>
    public SubdivisionOptions() { }

    /// <summary>
    /// Initializes a new instance of SubdivisionOptions with positional values.
    /// </summary>
    public SubdivisionOptions(List<double> Anchor, Vector2 BitmapSize, ProjectionContext Context, SpriteProjection Projection)
    {
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Context = Context;
        this.Projection = Projection;
    }
}

/// <summary>
/// A text layout/plane request.
/// </summary>
public sealed class TextLayoutOptions
{
    /// <summary>
    /// The glyph atlas.
    /// </summary>
    public GlyphAtlas Atlas { get; set; }

    /// <summary>
    /// The layout options.
    /// </summary>
    public TextOptions LayoutOptions { get; set; }

    /// <summary>
    /// The text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of TextLayoutOptions.
    /// </summary>
    public TextLayoutOptions() { }

    /// <summary>
    /// Initializes a new instance of TextLayoutOptions with positional values.
    /// </summary>
    public TextLayoutOptions(GlyphAtlas Atlas, string Text)
    {
        this.Atlas = Atlas;
        this.Text = Text;
    }

    /// <summary>
    /// Initializes a new instance of TextLayoutOptions with positional values.
    /// </summary>
    public TextLayoutOptions(GlyphAtlas Atlas, string Text, TextOptions LayoutOptions)
    {
        this.Atlas = Atlas;
        this.Text = Text;
        this.LayoutOptions = LayoutOptions;
    }
}

/// <summary>
/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
/// </summary>
public sealed class TextRequestOptions
{
    /// <summary>
    /// The text payload.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// Initializes a new instance of TextRequestOptions.
    /// </summary>
    public TextRequestOptions() { }

    /// <summary>
    /// Initializes a new instance of TextRequestOptions with positional values.
    /// </summary>
    public TextRequestOptions(string Text)
    {
        this.Text = Text;
    }
}

/// <summary>
/// A time query.
/// </summary>
public sealed class TimeOptions
{
    /// <summary>
    /// The time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// Initializes a new instance of TimeOptions.
    /// </summary>
    public TimeOptions() { }

    /// <summary>
    /// Initializes a new instance of TimeOptions with positional values.
    /// </summary>
    public TimeOptions(double Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// Add a keyframe channel clip to a timeline at a start time.
/// </summary>
public sealed class TimelineAddOptions
{
    /// <summary>
    /// The channel to add as a clip.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The clip start time.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineAddOptions.
    /// </summary>
    public TimelineAddOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineAddOptions with positional values.
    /// </summary>
    public TimelineAddOptions(Channel2d Channel, TimelineTree Timeline)
    {
        this.Channel = Channel;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineAddOptions with positional values.
    /// </summary>
    public TimelineAddOptions(Channel2d Channel, TimelineTree Timeline, double? Start)
    {
        this.Channel = Channel;
        this.Timeline = Timeline;
        this.Start = Start;
    }
}

/// <summary>
/// Return every clip in a timeline tree in shared time coordinates.
/// </summary>
public sealed class TimelineAllClipsOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineAllClipsOptions.
    /// </summary>
    public TimelineAllClipsOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineAllClipsOptions with positional values.
    /// </summary>
    public TimelineAllClipsOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Return the number of direct child timelines.
/// </summary>
public sealed class TimelineChildCountOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineChildCountOptions.
    /// </summary>
    public TimelineChildCountOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineChildCountOptions with positional values.
    /// </summary>
    public TimelineChildCountOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Return the total number of clips across a timeline tree.
/// </summary>
public sealed class TimelineClipCountOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineClipCountOptions.
    /// </summary>
    public TimelineClipCountOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineClipCountOptions with positional values.
    /// </summary>
    public TimelineClipCountOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Wire request for `TimelineContext.addScene` with its payload fields.
/// </summary>
public sealed class TimelineContextAddSceneOptions
{
    /// <summary>
    /// The scene to add.
    /// </summary>
    public Scene Scene { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextAddSceneOptions.
    /// </summary>
    public TimelineContextAddSceneOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextAddSceneOptions with positional values.
    /// </summary>
    public TimelineContextAddSceneOptions(Scene Scene, TimelineContext Timeline)
    {
        this.Scene = Scene;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
/// </summary>
public sealed class TimelineContextAssignDifficultyOptions
{
    /// <summary>
    /// The `.osu` beatmap to assign as a difficulty.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The target mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// Whether to select the newly assigned difficulty (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignDifficultyOptions.
    /// </summary>
    public TimelineContextAssignDifficultyOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignDifficultyOptions with positional values.
    /// </summary>
    public TimelineContextAssignDifficultyOptions(Beatmap Beatmap, TimelineContext Timeline)
    {
        this.Beatmap = Beatmap;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignDifficultyOptions with positional values.
    /// </summary>
    public TimelineContextAssignDifficultyOptions(Beatmap Beatmap, TimelineContext Timeline, string Mapset)
    {
        this.Beatmap = Beatmap;
        this.Timeline = Timeline;
        this.Mapset = Mapset;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignDifficultyOptions with positional values.
    /// </summary>
    public TimelineContextAssignDifficultyOptions(Beatmap Beatmap, TimelineContext Timeline, string Mapset, bool? Select)
    {
        this.Beatmap = Beatmap;
        this.Timeline = Timeline;
        this.Mapset = Mapset;
        this.Select = Select;
    }
}

/// <summary>
/// Wire request for `TimelineContext.assignMapset` with its payload fields.
/// </summary>
public sealed class TimelineContextAssignMapsetOptions
{
    /// <summary>
    /// The mapset to assign (replaces a same-named mapset).
    /// </summary>
    public Mapset Mapset { get; set; }

    /// <summary>
    /// Whether to select the newly assigned mapset (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignMapsetOptions.
    /// </summary>
    public TimelineContextAssignMapsetOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignMapsetOptions with positional values.
    /// </summary>
    public TimelineContextAssignMapsetOptions(Mapset Mapset, TimelineContext Timeline)
    {
        this.Mapset = Mapset;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextAssignMapsetOptions with positional values.
    /// </summary>
    public TimelineContextAssignMapsetOptions(Mapset Mapset, TimelineContext Timeline, bool? Select)
    {
        this.Mapset = Mapset;
        this.Timeline = Timeline;
        this.Select = Select;
    }
}

/// <summary>
/// Wire request for `TimelineContext.create` with its payload fields.
/// </summary>
public sealed class TimelineContextCreateOptions
{
    /// <summary>
    /// The timeline's end time in milliseconds.
    /// </summary>
    public double? EndTime { get; set; }

    /// <summary>
    /// The timeline's selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional label for the timeline.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The timeline's start time in milliseconds.
    /// </summary>
    public double? StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextCreateOptions.
    /// </summary>
    public TimelineContextCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextCreateOptions with positional values.
    /// </summary>
    public TimelineContextCreateOptions(double? EndTime)
    {
        this.EndTime = EndTime;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextCreateOptions with positional values.
    /// </summary>
    public TimelineContextCreateOptions(double? EndTime, int? Index)
    {
        this.EndTime = EndTime;
        this.Index = Index;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextCreateOptions with positional values.
    /// </summary>
    public TimelineContextCreateOptions(double? EndTime, int? Index, string Name)
    {
        this.EndTime = EndTime;
        this.Index = Index;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextCreateOptions with positional values.
    /// </summary>
    public TimelineContextCreateOptions(double? EndTime, int? Index, string Name, double? StartTime)
    {
        this.EndTime = EndTime;
        this.Index = Index;
        this.Name = Name;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A timeline inspection request.
/// </summary>
public sealed class TimelineContextOptions
{
    /// <summary>
    /// The timeline to inspect.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextOptions.
    /// </summary>
    public TimelineContextOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextOptions with positional values.
    /// </summary>
    public TimelineContextOptions(TimelineContext Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
/// </summary>
public sealed class TimelineContextSelectDifficultyOptions
{
    /// <summary>
    /// The difficulty name (`.osu` `version`) to activate.
    /// </summary>
    public string Difficulty { get; set; }

    /// <summary>
    /// The mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextSelectDifficultyOptions.
    /// </summary>
    public TimelineContextSelectDifficultyOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextSelectDifficultyOptions with positional values.
    /// </summary>
    public TimelineContextSelectDifficultyOptions(string Difficulty, TimelineContext Timeline)
    {
        this.Difficulty = Difficulty;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextSelectDifficultyOptions with positional values.
    /// </summary>
    public TimelineContextSelectDifficultyOptions(string Difficulty, TimelineContext Timeline, string Mapset)
    {
        this.Difficulty = Difficulty;
        this.Timeline = Timeline;
        this.Mapset = Mapset;
    }
}

/// <summary>
/// Wire request for `TimelineContext.selectMapset` with its payload fields.
/// </summary>
public sealed class TimelineContextSelectMapsetOptions
{
    /// <summary>
    /// The mapset name to activate.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextSelectMapsetOptions.
    /// </summary>
    public TimelineContextSelectMapsetOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextSelectMapsetOptions with positional values.
    /// </summary>
    public TimelineContextSelectMapsetOptions(string Name, TimelineContext Timeline)
    {
        this.Name = Name;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// A timeline context info query at a time.
/// </summary>
public sealed class TimelineContextTimeOptions
{
    /// <summary>
    /// The time in milliseconds used for the BPM sample (default `0`).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The timeline to inspect.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineContextTimeOptions.
    /// </summary>
    public TimelineContextTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineContextTimeOptions with positional values.
    /// </summary>
    public TimelineContextTimeOptions(TimelineContext Timeline)
    {
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineContextTimeOptions with positional values.
    /// </summary>
    public TimelineContextTimeOptions(TimelineContext Timeline, double? Time)
    {
        this.Timeline = Timeline;
        this.Time = Time;
    }
}

/// <summary>
/// Return a timeline tree's latest clip end time.
/// </summary>
public sealed class TimelineDurationOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineDurationOptions.
    /// </summary>
    public TimelineDurationOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineDurationOptions with positional values.
    /// </summary>
    public TimelineDurationOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Flatten a timeline tree and resolve every clip to absolute time.
/// </summary>
public sealed class TimelineFlushOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineFlushOptions.
    /// </summary>
    public TimelineFlushOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineFlushOptions with positional values.
    /// </summary>
    public TimelineFlushOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Add a child timeline group and return the updated timeline.
/// </summary>
public sealed class TimelineGroupOptions
{
    /// <summary>
    /// The child timeline to group.
    /// </summary>
    public TimelineTree Child { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineGroupOptions.
    /// </summary>
    public TimelineGroupOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineGroupOptions with positional values.
    /// </summary>
    public TimelineGroupOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineGroupOptions with positional values.
    /// </summary>
    public TimelineGroupOptions(TimelineTree Timeline, TimelineTree Child)
    {
        this.Timeline = Timeline;
        this.Child = Child;
    }
}

/// <summary>
/// Overlay another timeline's clips and children onto a timeline.
/// </summary>
public sealed class TimelineMergeOptions
{
    /// <summary>
    /// The other timeline.
    /// </summary>
    public TimelineTree Other { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineMergeOptions.
    /// </summary>
    public TimelineMergeOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineMergeOptions with positional values.
    /// </summary>
    public TimelineMergeOptions(TimelineTree Other, TimelineTree Timeline)
    {
        this.Other = Other;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Tile a timeline several times, optionally ping-ponging alternate copies.
/// </summary>
public sealed class TimelineRepeatOptions
{
    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// Whether alternating copies ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineRepeatOptions.
    /// </summary>
    public TimelineRepeatOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineRepeatOptions with positional values.
    /// </summary>
    public TimelineRepeatOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineRepeatOptions with positional values.
    /// </summary>
    public TimelineRepeatOptions(TimelineTree Timeline, int? Count)
    {
        this.Timeline = Timeline;
        this.Count = Count;
    }

    /// <summary>
    /// Initializes a new instance of TimelineRepeatOptions with positional values.
    /// </summary>
    public TimelineRepeatOptions(TimelineTree Timeline, int? Count, bool? PingPong)
    {
        this.Timeline = Timeline;
        this.Count = Count;
        this.PingPong = PingPong;
    }
}

/// <summary>
/// Reverse a timeline in time about a start and end time.
/// </summary>
public sealed class TimelineReverseOptions
{
    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineReverseOptions.
    /// </summary>
    public TimelineReverseOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineReverseOptions with positional values.
    /// </summary>
    public TimelineReverseOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineReverseOptions with positional values.
    /// </summary>
    public TimelineReverseOptions(TimelineTree Timeline, double? End)
    {
        this.Timeline = Timeline;
        this.End = End;
    }

    /// <summary>
    /// Initializes a new instance of TimelineReverseOptions with positional values.
    /// </summary>
    public TimelineReverseOptions(TimelineTree Timeline, double? End, double? Start)
    {
        this.Timeline = Timeline;
        this.End = End;
        this.Start = Start;
    }
}

/// <summary>
/// Scale a timeline in time about an anchor by a factor.
/// </summary>
public sealed class TimelineScaleOptions
{
    /// <summary>
    /// The scaling anchor time.
    /// </summary>
    public double? Anchor { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineScaleOptions.
    /// </summary>
    public TimelineScaleOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineScaleOptions with positional values.
    /// </summary>
    public TimelineScaleOptions(double Factor, TimelineTree Timeline)
    {
        this.Factor = Factor;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineScaleOptions with positional values.
    /// </summary>
    public TimelineScaleOptions(double Factor, TimelineTree Timeline, double? Anchor)
    {
        this.Factor = Factor;
        this.Timeline = Timeline;
        this.Anchor = Anchor;
    }
}

/// <summary>
/// Shift a timeline and its children by a delta in milliseconds.
/// </summary>
public sealed class TimelineShiftOptions
{
    /// <summary>
    /// The shift delta.
    /// </summary>
    public double Delta { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineShiftOptions.
    /// </summary>
    public TimelineShiftOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineShiftOptions with positional values.
    /// </summary>
    public TimelineShiftOptions(double Delta, TimelineTree Timeline)
    {
        this.Delta = Delta;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Extract a sub-timeline over a time range and rebase it to zero.
/// </summary>
public sealed class TimelineSliceOptions
{
    /// <summary>
    /// The slice end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The slice start.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineSliceOptions.
    /// </summary>
    public TimelineSliceOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineSliceOptions with positional values.
    /// </summary>
    public TimelineSliceOptions(double Start, TimelineTree Timeline)
    {
        this.Start = Start;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of TimelineSliceOptions with positional values.
    /// </summary>
    public TimelineSliceOptions(double Start, TimelineTree Timeline, double? End)
    {
        this.Start = Start;
        this.Timeline = Timeline;
        this.End = End;
    }
}

/// <summary>
/// Offset each clip in a timeline by an index times a step.
/// </summary>
public sealed class TimelineStaggerOptions
{
    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineStaggerOptions.
    /// </summary>
    public TimelineStaggerOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineStaggerOptions with positional values.
    /// </summary>
    public TimelineStaggerOptions(double Step, TimelineTree Timeline)
    {
        this.Step = Step;
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Return a timeline's occupied start and end time, or null when empty.
/// </summary>
public sealed class TimelineTimeRangeOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of TimelineTimeRangeOptions.
    /// </summary>
    public TimelineTimeRangeOptions() { }

    /// <summary>
    /// Initializes a new instance of TimelineTimeRangeOptions with positional values.
    /// </summary>
    public TimelineTimeRangeOptions(TimelineTree Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// A stateless `Beatmap.timingTicks` request.
/// </summary>
public sealed class TimingTickOptions
{
    /// <summary>
    /// The range end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The subdivision count per beat (for example `4` for quarter beats).
    /// </summary>
    public int SnapDivisor { get; set; }

    /// <summary>
    /// The range start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of TimingTickOptions.
    /// </summary>
    public TimingTickOptions() { }

    /// <summary>
    /// Initializes a new instance of TimingTickOptions with positional values.
    /// </summary>
    public TimingTickOptions(double EndTime, int SnapDivisor, double StartTime)
    {
        this.EndTime = EndTime;
        this.SnapDivisor = SnapDivisor;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// A runtime `Generator.timingTicks` request against the active beatmap.
/// </summary>
public sealed class TimingTickSpanOptions
{
    /// <summary>
    /// The range end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The subdivision count per beat (for example `4` for quarter beats).
    /// </summary>
    public int SnapDivisor { get; set; }

    /// <summary>
    /// The range start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// Initializes a new instance of TimingTickSpanOptions.
    /// </summary>
    public TimingTickSpanOptions() { }

    /// <summary>
    /// Initializes a new instance of TimingTickSpanOptions with positional values.
    /// </summary>
    public TimingTickSpanOptions(double EndTime, int SnapDivisor, double StartTime)
    {
        this.EndTime = EndTime;
        this.SnapDivisor = SnapDivisor;
        this.StartTime = StartTime;
    }
}

/// <summary>
/// Update a 2D triangle's state, flags and geometry.
/// </summary>
public sealed class Triangle2dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The initial anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// Whether the object starts horizontally flipped.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// Whether the object starts vertically flipped.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The triangle point channels.
    /// </summary>
    public List<Channel2d> Points { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions.
    /// </summary>
    public Triangle2dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation, Vector2 Scale)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dConfigureOptions with positional values.
    /// </summary>
    public Triangle2dConfigureOptions(bool? Additive, Vector2 Anchor, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, bool? DofDisabled, int? DofLevel, bool? Exclude, bool? FlipH, bool? FlipV, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, OsbOrigin? Origin, List<Channel2d> Points, Vector2 Position, double? Rotation, Vector2 Scale, string TexturePath)
    {
        this.Additive = Additive;
        this.Anchor = Anchor;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.FlipH = FlipH;
        this.FlipV = FlipV;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Origin = Origin;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.Scale = Scale;
        this.TexturePath = TexturePath;
    }
}

/// <summary>
/// Create a 2D triangle node with optional texture, origin and bitmap size.
/// </summary>
public sealed class Triangle2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional triangle node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The triangle anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The triangle texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Triangle2dCreateOptions.
    /// </summary>
    public Triangle2dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Triangle2dCreateOptions with positional values.
    /// </summary>
    public Triangle2dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dCreateOptions with positional values.
    /// </summary>
    public Triangle2dCreateOptions(string TexturePath, List<double> BitmapSize)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dCreateOptions with positional values.
    /// </summary>
    public Triangle2dCreateOptions(string TexturePath, List<double> BitmapSize, OsbOrigin? Origin)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Triangle2dCreateOptions with positional values.
    /// </summary>
    public Triangle2dCreateOptions(string TexturePath, List<double> BitmapSize, OsbOrigin? Origin, string Name)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Origin = Origin;
        this.Name = Name;
    }
}

/// <summary>
/// Update a 3D triangle's state, flags and geometry.
/// </summary>
public sealed class Triangle3dConfigureOptions
{
    /// <summary>
    /// Whether the sprite starts additive.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The initial tint color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The command split threshold for `.osb` export.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The object dimensions.
    /// </summary>
    public Vector3 Dimensions { get; set; }

    /// <summary>
    /// Whether depth-of-field processing is disabled.
    /// </summary>
    public bool? DofDisabled { get; set; }

    /// <summary>
    /// The active depth-of-field level.
    /// </summary>
    public int? DofLevel { get; set; }

    /// <summary>
    /// Whether the object is excluded from output.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The osu! layer assignment.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// Whether level-of-detail processing is disabled.
    /// </summary>
    public bool? LodDisabled { get; set; }

    /// <summary>
    /// The active level-of-detail level.
    /// </summary>
    public int? LodLevel { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The orientation quaternion.
    /// </summary>
    public Vector4 Orientation { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The local pivot.
    /// </summary>
    public Vector3 Pivot { get; set; }

    /// <summary>
    /// The triangle point channels.
    /// </summary>
    public List<List<Keyframe3>> Points { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector3 Position { get; set; }

    /// <summary>
    /// The initial rotation.
    /// </summary>
    public Vector3 Rotation { get; set; }

    /// <summary>
    /// The independent X rotation.
    /// </summary>
    public double? RotationX { get; set; }

    /// <summary>
    /// The independent Y rotation.
    /// </summary>
    public double? RotationY { get; set; }

    /// <summary>
    /// The independent Z rotation.
    /// </summary>
    public double? RotationZ { get; set; }

    /// <summary>
    /// The initial scale.
    /// </summary>
    public Vector3 Scale { get; set; }

    /// <summary>
    /// The child ordering strategy.
    /// </summary>
    public SorterType? Sorter { get; set; }

    /// <summary>
    /// The sort key used by index sorters.
    /// </summary>
    public double? SortIndex { get; set; }

    /// <summary>
    /// The texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// The painter's-algorithm depth.
    /// </summary>
    public double? ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions.
    /// </summary>
    public Triangle3dConfigureOptions() { }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive)
    {
        this.Additive = Additive;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dConfigureOptions with positional values.
    /// </summary>
    public Triangle3dConfigureOptions(bool? Additive, List<double> BitmapSize, Color4 Color, double? CommandSplitThreshold, Vector3 Dimensions, bool? DofDisabled, int? DofLevel, bool? Exclude, OsbLayer? Layer, bool? LodDisabled, int? LodLevel, string Name, double? Opacity, Vector4 Orientation, int? Origin, Vector3 Pivot, List<List<Keyframe3>> Points, Vector3 Position, Vector3 Rotation, double? RotationX, double? RotationY, double? RotationZ, Vector3 Scale, SorterType? Sorter, double? SortIndex, string TexturePath, double? ZDepth)
    {
        this.Additive = Additive;
        this.BitmapSize = BitmapSize;
        this.Color = Color;
        this.CommandSplitThreshold = CommandSplitThreshold;
        this.Dimensions = Dimensions;
        this.DofDisabled = DofDisabled;
        this.DofLevel = DofLevel;
        this.Exclude = Exclude;
        this.Layer = Layer;
        this.LodDisabled = LodDisabled;
        this.LodLevel = LodLevel;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Origin = Origin;
        this.Pivot = Pivot;
        this.Points = Points;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Sorter = Sorter;
        this.SortIndex = SortIndex;
        this.TexturePath = TexturePath;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// Create a 3D triangle node with optional texture, origin and bitmap size.
/// </summary>
public sealed class Triangle3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional triangle node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The triangle anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The triangle texture path.
    /// </summary>
    public string TexturePath { get; set; }

    /// <summary>
    /// Initializes a new instance of Triangle3dCreateOptions.
    /// </summary>
    public Triangle3dCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of Triangle3dCreateOptions with positional values.
    /// </summary>
    public Triangle3dCreateOptions(string TexturePath)
    {
        this.TexturePath = TexturePath;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dCreateOptions with positional values.
    /// </summary>
    public Triangle3dCreateOptions(string TexturePath, List<double> BitmapSize)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dCreateOptions with positional values.
    /// </summary>
    public Triangle3dCreateOptions(string TexturePath, List<double> BitmapSize, string Name)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of Triangle3dCreateOptions with positional values.
    /// </summary>
    public Triangle3dCreateOptions(string TexturePath, List<double> BitmapSize, string Name, int? Origin)
    {
        this.TexturePath = TexturePath;
        this.BitmapSize = BitmapSize;
        this.Name = Name;
        this.Origin = Origin;
    }
}

/// <summary>
/// Wire request for `World.addCamera` with its payload fields.
/// </summary>
public sealed class WorldAddCameraOptions
{
    /// <summary>
    /// The camera to add.
    /// </summary>
    public SceneCameraValue Camera { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldAddCameraOptions.
    /// </summary>
    public WorldAddCameraOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldAddCameraOptions with positional values.
    /// </summary>
    public WorldAddCameraOptions(SceneCameraValue Camera)
    {
        this.Camera = Camera;
    }
}

/// <summary>
/// Wire request for `World.addScene` with its payload fields.
/// </summary>
public sealed class WorldAddSceneOptions
{
    /// <summary>
    /// The scene to add.
    /// </summary>
    public Scene Scene { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldAddSceneOptions.
    /// </summary>
    public WorldAddSceneOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldAddSceneOptions with positional values.
    /// </summary>
    public WorldAddSceneOptions(Scene Scene)
    {
        this.Scene = Scene;
    }
}

/// <summary>
/// Wire request for `World.addTimeline` with its payload fields.
/// </summary>
public sealed class WorldAddTimelineOptions
{
    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldAddTimelineOptions.
    /// </summary>
    public WorldAddTimelineOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldAddTimelineOptions with positional values.
    /// </summary>
    public WorldAddTimelineOptions(TimelineContext Timeline)
    {
        this.Timeline = Timeline;
    }
}

/// <summary>
/// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
/// </summary>
public sealed class WorldCreateOptions
{
    /// <summary>
    /// Top-level nodes hosted by the world; they inherit the world node transform.
    /// </summary>
    public List<Node3d> Children { get; set; }

    /// <summary>
    /// World-root tint keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe4> Color { get; set; }

    /// <summary>
    /// Optionally create an initial empty scene of this dimension in the world.
    /// </summary>
    public DimensionKind? Kind { get; set; }

    /// <summary>
    /// An optional label for the world.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// World-root opacity keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe1> Opacity { get; set; }

    /// <summary>
    /// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
    /// </summary>
    public List<Keyframe4> Orientation { get; set; }

    /// <summary>
    /// World-root pivot keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe3> Pivot { get; set; }

    /// <summary>
    /// World-root position keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe3> Position { get; set; }

    /// <summary>
    /// World-root Euler rotation keyframes in radians applied to elements in the world.
    /// </summary>
    public List<Keyframe3> Rotation { get; set; }

    /// <summary>
    /// World-root X-axis rotation keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe1> RotationX { get; set; }

    /// <summary>
    /// World-root Y-axis rotation keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe1> RotationY { get; set; }

    /// <summary>
    /// World-root Z-axis rotation keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe1> RotationZ { get; set; }

    /// <summary>
    /// World-root scale keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe3> Scale { get; set; }

    /// <summary>
    /// The world space configuration.
    /// </summary>
    public WorldSpace Space { get; set; }

    /// <summary>
    /// The world node's per-field transform timeline applied to elements in the world.
    /// </summary>
    public TransformTimeline3d Timeline { get; set; }

    /// <summary>
    /// World-root depth-offset keyframes applied to elements in the world.
    /// </summary>
    public List<Keyframe1> ZDepth { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions.
    /// </summary>
    public WorldCreateOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children)
    {
        this.Children = Children;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color)
    {
        this.Children = Children;
        this.Color = Color;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY, List<Keyframe1> RotationZ)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY, List<Keyframe1> RotationZ, List<Keyframe3> Scale)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY, List<Keyframe1> RotationZ, List<Keyframe3> Scale, WorldSpace Space)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Space = Space;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY, List<Keyframe1> RotationZ, List<Keyframe3> Scale, WorldSpace Space, TransformTimeline3d Timeline)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Space = Space;
        this.Timeline = Timeline;
    }

    /// <summary>
    /// Initializes a new instance of WorldCreateOptions with positional values.
    /// </summary>
    public WorldCreateOptions(List<Node3d> Children, List<Keyframe4> Color, DimensionKind? Kind, string Name, List<Keyframe1> Opacity, List<Keyframe4> Orientation, List<Keyframe3> Pivot, List<Keyframe3> Position, List<Keyframe3> Rotation, List<Keyframe1> RotationX, List<Keyframe1> RotationY, List<Keyframe1> RotationZ, List<Keyframe3> Scale, WorldSpace Space, TransformTimeline3d Timeline, List<Keyframe1> ZDepth)
    {
        this.Children = Children;
        this.Color = Color;
        this.Kind = Kind;
        this.Name = Name;
        this.Opacity = Opacity;
        this.Orientation = Orientation;
        this.Pivot = Pivot;
        this.Position = Position;
        this.Rotation = Rotation;
        this.RotationX = RotationX;
        this.RotationY = RotationY;
        this.RotationZ = RotationZ;
        this.Scale = Scale;
        this.Space = Space;
        this.Timeline = Timeline;
        this.ZDepth = ZDepth;
    }
}

/// <summary>
/// A world distance query (LOD/DOF).
/// </summary>
public sealed class WorldDistanceOptions
{
    /// <summary>
    /// The distance in world units.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldDistanceOptions.
    /// </summary>
    public WorldDistanceOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldDistanceOptions with positional values.
    /// </summary>
    public WorldDistanceOptions(double Distance)
    {
        this.Distance = Distance;
    }
}

/// <summary>
/// Wire request for `World.generate` with its payload fields.
/// </summary>
public sealed class WorldGenerateOptions
{
    /// <summary>
    /// The bake options.
    /// </summary>
    public BakeOptions Options { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldGenerateOptions.
    /// </summary>
    public WorldGenerateOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldGenerateOptions with positional values.
    /// </summary>
    public WorldGenerateOptions(BakeOptions Options)
    {
        this.Options = Options;
    }
}

/// <summary>
/// A world active-selection query at a time.
/// </summary>
public sealed class WorldTimeOptions
{
    /// <summary>
    /// The query time in milliseconds (any time when omitted).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// Initializes a new instance of WorldTimeOptions.
    /// </summary>
    public WorldTimeOptions() { }

    /// <summary>
    /// Initializes a new instance of WorldTimeOptions with positional values.
    /// </summary>
    public WorldTimeOptions(double? Time)
    {
        this.Time = Time;
    }
}

/// <summary>
/// Global options for a Generator runtime.
/// </summary>
public sealed class GeneratorOptions : GeneratorContextOptions
{
    /// <summary>Creates generator options with the default resolution.</summary>
    public GeneratorOptions()
    {
    }

    /// <summary>Creates generator options with the given width and height in pixels.</summary>
    public GeneratorOptions(double width, double height)
    {
        Width = width;
        Height = height;
    }

    /// <summary>Creates generator options with the given width and the default height.</summary>
    public GeneratorOptions(double width)
        : this(width, 480)
    {
    }

    /// <summary>The client configuration used to execute generated API requests.</summary>
    public Configuration Configuration { get; set; }
}
