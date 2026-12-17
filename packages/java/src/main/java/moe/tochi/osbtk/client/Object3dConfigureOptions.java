package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Update a 3D object's initial state and flags.
 */
public final class Object3dConfigureOptions {
    /**
     * Whether the object starts additive.
     */
    public final Boolean additive;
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
     * The object dimensions.
     */
    public final Vector3 dimensions;
    /**
     * Whether depth-of-field processing is disabled.
     */
    public final Boolean dofDisabled;
    /**
     * The active depth-of-field level.
     */
    public final Integer dofLevel;
    /**
     * The line end keyframes.
     */
    public final List<Keyframe3> end;
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The mesh faces.
     */
    public final List<MeshFace> faces;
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
     * The orientation quaternion.
     */
    public final Vector4 orientation;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The local pivot.
     */
    public final Vector3 pivot;
    /**
     * The triangle point channels.
     */
    public final List<List<Keyframe3>> points;
    /**
     * The initial position.
     */
    public final Vector3 position;
    /**
     * The initial rotation.
     */
    public final Vector3 rotation;
    /**
     * The independent X rotation.
     */
    public final Double rotationX;
    /**
     * The independent Y rotation.
     */
    public final Double rotationY;
    /**
     * The independent Z rotation.
     */
    public final Double rotationZ;
    /**
     * The initial scale.
     */
    public final Vector3 scale;
    /**
     * The line start keyframes.
     */
    public final List<Keyframe3> start;
    /**
     * The texture path.
     */
    public final String texturePath;
    /**
     * The line thickness keyframes.
     */
    public final List<Keyframe1> thickness;
    /**
     * The mesh vertices.
     */
    public final List<Vector3> vertices;
    /**
     * The painter's-algorithm depth.
     */
    public final Double zDepth;

    private Object3dConfigureOptions(Builder builder) {
        this.additive = builder.additive;
        this.bitmapSize = builder.bitmapSize;
        this.color = builder.color;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dimensions = builder.dimensions;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.end = builder.end;
        this.exclude = builder.exclude;
        this.faces = builder.faces;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.materials = builder.materials;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.orientation = builder.orientation;
        this.origin = builder.origin;
        this.pivot = builder.pivot;
        this.points = builder.points;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.rotationX = builder.rotationX;
        this.rotationY = builder.rotationY;
        this.rotationZ = builder.rotationZ;
        this.scale = builder.scale;
        this.start = builder.start;
        this.texturePath = builder.texturePath;
        this.thickness = builder.thickness;
        this.vertices = builder.vertices;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions() {
        this.additive = null;
        this.bitmapSize = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive) {
        this.additive = additive;
        this.bitmapSize = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = null;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = null;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = null;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = null;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = null;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = start;
        this.texturePath = null;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.vertices = vertices;
        this.zDepth = null;
    }

    /**
     * Creates options for `Object3dConfigureOptions` with positional values.
     */
    public Object3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, List<Keyframe3> end, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, Map<String, String> materials, String name, Double opacity, Vector4 orientation, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, List<Keyframe3> start, String texturePath, List<Keyframe1> thickness, List<Vector3> vertices, Double zDepth) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.end = end;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.materials = materials;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.start = start;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.vertices = vertices;
        this.zDepth = zDepth;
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
     * Builder for {@link Object3dConfigureOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private List<Double> bitmapSize;
        private Color4 color;
        private Double commandSplitThreshold;
        private Vector3 dimensions;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<Keyframe3> end;
        private Boolean exclude;
        private List<MeshFace> faces;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private Map<String, String> materials;
        private String name;
        private Double opacity;
        private Vector4 orientation;
        private Integer origin;
        private Vector3 pivot;
        private List<List<Keyframe3>> points;
        private Vector3 position;
        private Vector3 rotation;
        private Double rotationX;
        private Double rotationY;
        private Double rotationZ;
        private Vector3 scale;
        private List<Keyframe3> start;
        private String texturePath;
        private List<Keyframe1> thickness;
        private List<Vector3> vertices;
        private Double zDepth;

        /**
         * Whether the object starts additive.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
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
         * The object dimensions.
         */
        public Builder dimensions(Vector3 value) {
            this.dimensions = value;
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
         * The line end keyframes.
         */
        public Builder end(List<Keyframe3> value) {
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
         * The orientation quaternion.
         */
        public Builder orientation(Vector4 value) {
            this.orientation = value;
            return this;
        }

        /**
         * The sprite anchor origin id (`0..8`).
         */
        public Builder origin(Integer value) {
            this.origin = value;
            return this;
        }

        /**
         * The local pivot.
         */
        public Builder pivot(Vector3 value) {
            this.pivot = value;
            return this;
        }

        /**
         * The triangle point channels.
         */
        public Builder points(List<List<Keyframe3>> value) {
            this.points = value;
            return this;
        }

        /**
         * The initial position.
         */
        public Builder position(Vector3 value) {
            this.position = value;
            return this;
        }

        /**
         * The initial rotation.
         */
        public Builder rotation(Vector3 value) {
            this.rotation = value;
            return this;
        }

        /**
         * The independent X rotation.
         */
        public Builder rotationX(Double value) {
            this.rotationX = value;
            return this;
        }

        /**
         * The independent Y rotation.
         */
        public Builder rotationY(Double value) {
            this.rotationY = value;
            return this;
        }

        /**
         * The independent Z rotation.
         */
        public Builder rotationZ(Double value) {
            this.rotationZ = value;
            return this;
        }

        /**
         * The initial scale.
         */
        public Builder scale(Vector3 value) {
            this.scale = value;
            return this;
        }

        /**
         * The line start keyframes.
         */
        public Builder start(List<Keyframe3> value) {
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
         * The line thickness keyframes.
         */
        public Builder thickness(List<Keyframe1> value) {
            this.thickness = value;
            return this;
        }

        /**
         * The mesh vertices.
         */
        public Builder vertices(List<Vector3> value) {
            this.vertices = value;
            return this;
        }

        /**
         * The painter's-algorithm depth.
         */
        public Builder zDepth(Double value) {
            this.zDepth = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Object3dConfigureOptions build() {
            return new Object3dConfigureOptions(this);
        }
    }
}
