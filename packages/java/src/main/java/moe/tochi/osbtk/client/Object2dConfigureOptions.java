package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Update a 2D object's initial state and flags.
 */
public final class Object2dConfigureOptions {
    /**
     * Whether the sprite starts additive.
     */
    public final Boolean additive;
    /**
     * The initial anchor offset.
     */
    public final Vector2 anchor;
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * The initial tint color.
     */
    public final Color4 color;
    /**
     * The command split threshold for `.osb` export.
     */
    public final Double commandSplitThreshold;
    /**
     * Whether depth-of-field processing is disabled.
     */
    public final Boolean dofDisabled;
    /**
     * The active depth-of-field level.
     */
    public final Integer dofLevel;
    /**
     * The line end channel.
     */
    public final Channel2d end;
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The mesh faces.
     */
    public final List<MeshFace> faces;
    /**
     * Whether the object starts horizontally flipped.
     */
    public final Boolean flipH;
    /**
     * Whether the object starts vertically flipped.
     */
    public final Boolean flipV;
    /**
     * The osu! layer assignment.
     */
    public final OsbLayer layer;
    /**
     * Whether level-of-detail processing is disabled.
     */
    public final Boolean lodDisabled;
    /**
     * The active level-of-detail level.
     */
    public final Integer lodLevel;
    /**
     * Material name to sprite path.
     */
    public final Map<String, String> materials;
    /**
     * A label for debugging.
     */
    public final String name;
    /**
     * The initial opacity in `0..=1`.
     */
    public final Double opacity;
    /**
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The triangle point channels.
     */
    public final List<Channel2d> points;
    /**
     * The initial position.
     */
    public final Vector2 position;
    /**
     * The initial rotation in radians.
     */
    public final Double rotation;
    /**
     * The initial scale.
     */
    public final Vector2 scale;
    /**
     * The line start channel.
     */
    public final Channel2d start;
    /**
     * The texture path.
     */
    public final String texturePath;
    /**
     * The line thickness channel.
     */
    public final Channel2d thickness;
    /**
     * The mesh vertices.
     */
    public final List<Vector2> vertices;

    private Object2dConfigureOptions(Builder builder) {
        this.additive = builder.additive;
        this.anchor = builder.anchor;
        this.bitmapSize = builder.bitmapSize;
        this.color = builder.color;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.end = builder.end;
        this.exclude = builder.exclude;
        this.faces = builder.faces;
        this.flipH = builder.flipH;
        this.flipV = builder.flipV;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.materials = builder.materials;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.origin = builder.origin;
        this.points = builder.points;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.scale = builder.scale;
        this.start = builder.start;
        this.texturePath = builder.texturePath;
        this.thickness = builder.thickness;
        this.vertices = builder.vertices;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions() {
        this.additive = null;
        this.anchor = null;
        this.bitmapSize = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive) {
        this.additive = additive;
        this.anchor = null;
        this.bitmapSize = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = null;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = null;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.start = start;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = null;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.vertices = null;
    }

    /**
     * Creates options for `Object2dConfigureOptions` with positional values.
     */
    public Object2dConfigureOptions(Boolean additive, Vector2 anchor, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Channel2d end, Boolean exclude, List<MeshFace> faces, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, OsbOrigin origin, List<Channel2d> points, Vector2 position, Double rotation, Vector2 scale, Channel2d start, String texturePath, Channel2d thickness, List<Vector2> vertices) {
        this.additive = additive;
        this.anchor = anchor;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.vertices = vertices;
    }

    /**
     * Creates a new builder for these options.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link Object2dConfigureOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private Vector2 anchor;
        private List<Double> bitmapSize;
        private Color4 color;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Channel2d end;
        private Boolean exclude;
        private List<MeshFace> faces;
        private Boolean flipH;
        private Boolean flipV;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private Map<String, String> materials;
        private String name;
        private Double opacity;
        private OsbOrigin origin;
        private List<Channel2d> points;
        private Vector2 position;
        private Double rotation;
        private Vector2 scale;
        private Channel2d start;
        private String texturePath;
        private Channel2d thickness;
        private List<Vector2> vertices;

        /**
         * Whether the sprite starts additive.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * The initial anchor offset.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
            return this;
        }

        /**
         * The texture size used for scale conversion.
         */
        public Builder bitmapSize(List<Double> value) {
            this.bitmapSize = value;
            return this;
        }

        /**
         * The initial tint color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The command split threshold for `.osb` export.
         */
        public Builder commandSplitThreshold(Double value) {
            this.commandSplitThreshold = value;
            return this;
        }

        /**
         * Whether depth-of-field processing is disabled.
         */
        public Builder dofDisabled(Boolean value) {
            this.dofDisabled = value;
            return this;
        }

        /**
         * The active depth-of-field level.
         */
        public Builder dofLevel(Integer value) {
            this.dofLevel = value;
            return this;
        }

        /**
         * The line end channel.
         */
        public Builder end(Channel2d value) {
            this.end = value;
            return this;
        }

        /**
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The mesh faces.
         */
        public Builder faces(List<MeshFace> value) {
            this.faces = value;
            return this;
        }

        /**
         * Whether the object starts horizontally flipped.
         */
        public Builder flipH(Boolean value) {
            this.flipH = value;
            return this;
        }

        /**
         * Whether the object starts vertically flipped.
         */
        public Builder flipV(Boolean value) {
            this.flipV = value;
            return this;
        }

        /**
         * The osu! layer assignment.
         */
        public Builder layer(OsbLayer value) {
            this.layer = value;
            return this;
        }

        /**
         * Whether level-of-detail processing is disabled.
         */
        public Builder lodDisabled(Boolean value) {
            this.lodDisabled = value;
            return this;
        }

        /**
         * The active level-of-detail level.
         */
        public Builder lodLevel(Integer value) {
            this.lodLevel = value;
            return this;
        }

        /**
         * Material name to sprite path.
         */
        public Builder materials(Map<String, String> value) {
            this.materials = value;
            return this;
        }

        /**
         * A label for debugging.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The initial opacity in `0..=1`.
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * The sprite anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The triangle point channels.
         */
        public Builder points(List<Channel2d> value) {
            this.points = value;
            return this;
        }

        /**
         * The initial position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * The initial rotation in radians.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * The initial scale.
         */
        public Builder scale(Vector2 value) {
            this.scale = value;
            return this;
        }

        /**
         * The line start channel.
         */
        public Builder start(Channel2d value) {
            this.start = value;
            return this;
        }

        /**
         * The texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * The line thickness channel.
         */
        public Builder thickness(Channel2d value) {
            this.thickness = value;
            return this;
        }

        /**
         * The mesh vertices.
         */
        public Builder vertices(List<Vector2> value) {
            this.vertices = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object2dConfigureOptions build() {
            return new Object2dConfigureOptions(this);
        }
    }
}
