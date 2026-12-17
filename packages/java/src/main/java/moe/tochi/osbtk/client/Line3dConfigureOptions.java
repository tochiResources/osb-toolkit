package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import java.util.List;
import java.util.Map;

/**
 * Update a 3D line's state, flags and geometry.
 */
public final class Line3dConfigureOptions {
    /**
     * Whether the sprite starts additive.
     */
    public final Boolean additive;
    /**
     * The texture size used for scale conversion.
     */
    public final List<Double> bitmapSize;
    /**
     * The extended-line cap overlap.
     */
    public final Double capOverlap;
    /**
     * The optional extended-line cap sprite.
     */
    public final String capSprite;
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
     * The extended-line edge overlap.
     */
    public final Double edgeOverlap;
    /**
     * The optional extended-line edge sprite.
     */
    public final String edgeSprite;
    /**
     * Whether the extended-line end cap is enabled.
     */
    public final Boolean enableEndCap;
    /**
     * Whether the extended-line start cap is enabled.
     */
    public final Boolean enableStartCap;
    /**
     * The line end keyframes.
     */
    public final List<Keyframe3> end;
    /**
     * Extended-line end thickness keyframes.
     */
    public final List<Keyframe1> endThickness;
    /**
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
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
     * Whether extended-line caps rotate with the line direction.
     */
    public final Boolean orientedCaps;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The local pivot.
     */
    public final Vector3 pivot;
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
     * The child ordering strategy.
     */
    public final SorterType sorter;
    /**
     * The sort key used by index sorters.
     */
    public final Double sortIndex;
    /**
     * The line start keyframes.
     */
    public final List<Keyframe3> start;
    /**
     * Extended-line start thickness keyframes.
     */
    public final List<Keyframe1> startThickness;
    /**
     * The texture path.
     */
    public final String texturePath;
    /**
     * The line thickness keyframes.
     */
    public final List<Keyframe1> thickness;
    /**
     * The painter's-algorithm depth.
     */
    public final Double zDepth;

    private Line3dConfigureOptions(Builder builder) {
        this.additive = builder.additive;
        this.bitmapSize = builder.bitmapSize;
        this.capOverlap = builder.capOverlap;
        this.capSprite = builder.capSprite;
        this.color = builder.color;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dimensions = builder.dimensions;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.edgeOverlap = builder.edgeOverlap;
        this.edgeSprite = builder.edgeSprite;
        this.enableEndCap = builder.enableEndCap;
        this.enableStartCap = builder.enableStartCap;
        this.end = builder.end;
        this.endThickness = builder.endThickness;
        this.exclude = builder.exclude;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.orientation = builder.orientation;
        this.orientedCaps = builder.orientedCaps;
        this.origin = builder.origin;
        this.pivot = builder.pivot;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.rotationX = builder.rotationX;
        this.rotationY = builder.rotationY;
        this.rotationZ = builder.rotationZ;
        this.scale = builder.scale;
        this.sorter = builder.sorter;
        this.sortIndex = builder.sortIndex;
        this.start = builder.start;
        this.startThickness = builder.startThickness;
        this.texturePath = builder.texturePath;
        this.thickness = builder.thickness;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions() {
        this.additive = null;
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive) {
        this.additive = additive;
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = null;
        this.capSprite = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = null;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = null;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = null;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = null;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = null;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = null;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = null;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = null;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = null;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = null;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = null;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = null;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = null;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = null;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = null;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex, List<Keyframe3> start) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = start;
        this.startThickness = null;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = start;
        this.startThickness = startThickness;
        this.texturePath = null;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = start;
        this.startThickness = startThickness;
        this.texturePath = texturePath;
        this.thickness = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath, List<Keyframe1> thickness) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = start;
        this.startThickness = startThickness;
        this.texturePath = texturePath;
        this.thickness = thickness;
        this.zDepth = null;
    }

    /**
     * Creates options for `Line3dConfigureOptions` with positional values.
     */
    public Line3dConfigureOptions(Boolean additive, List<Double> bitmapSize, Double capOverlap, String capSprite, Color4 color, Double commandSplitThreshold, Vector3 dimensions, Boolean dofDisabled, Integer dofLevel, Double edgeOverlap, String edgeSprite, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, Vector4 orientation, Boolean orientedCaps, Integer origin, Vector3 pivot, Vector3 position, Vector3 rotation, Double rotationX, Double rotationY, Double rotationZ, Vector3 scale, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath, List<Keyframe1> thickness, Double zDepth) {
        this.additive = additive;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dimensions = dimensions;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.orientation = orientation;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
        this.position = position;
        this.rotation = rotation;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
        this.scale = scale;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.start = start;
        this.startThickness = startThickness;
        this.texturePath = texturePath;
        this.thickness = thickness;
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
     * Builder for {@link Line3dConfigureOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private List<Double> bitmapSize;
        private Double capOverlap;
        private String capSprite;
        private Color4 color;
        private Double commandSplitThreshold;
        private Vector3 dimensions;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Double edgeOverlap;
        private String edgeSprite;
        private Boolean enableEndCap;
        private Boolean enableStartCap;
        private List<Keyframe3> end;
        private List<Keyframe1> endThickness;
        private Boolean exclude;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private String name;
        private Double opacity;
        private Vector4 orientation;
        private Boolean orientedCaps;
        private Integer origin;
        private Vector3 pivot;
        private Vector3 position;
        private Vector3 rotation;
        private Double rotationX;
        private Double rotationY;
        private Double rotationZ;
        private Vector3 scale;
        private SorterType sorter;
        private Double sortIndex;
        private List<Keyframe3> start;
        private List<Keyframe1> startThickness;
        private String texturePath;
        private List<Keyframe1> thickness;
        private Double zDepth;

        /**
         * Whether the sprite starts additive.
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
         * The extended-line cap overlap.
         */
        public Builder capOverlap(Double value) {
            this.capOverlap = value;
            return this;
        }

        /**
         * The optional extended-line cap sprite.
         */
        public Builder capSprite(String value) {
            this.capSprite = value;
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
         * The extended-line edge overlap.
         */
        public Builder edgeOverlap(Double value) {
            this.edgeOverlap = value;
            return this;
        }

        /**
         * The optional extended-line edge sprite.
         */
        public Builder edgeSprite(String value) {
            this.edgeSprite = value;
            return this;
        }

        /**
         * Whether the extended-line end cap is enabled.
         */
        public Builder enableEndCap(Boolean value) {
            this.enableEndCap = value;
            return this;
        }

        /**
         * Whether the extended-line start cap is enabled.
         */
        public Builder enableStartCap(Boolean value) {
            this.enableStartCap = value;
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
         * Extended-line end thickness keyframes.
         */
        public Builder endThickness(List<Keyframe1> value) {
            this.endThickness = value;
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
         * Whether extended-line caps rotate with the line direction.
         */
        public Builder orientedCaps(Boolean value) {
            this.orientedCaps = value;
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
         * The child ordering strategy.
         */
        public Builder sorter(SorterType value) {
            this.sorter = value;
            return this;
        }

        /**
         * The sort key used by index sorters.
         */
        public Builder sortIndex(Double value) {
            this.sortIndex = value;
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
         * Extended-line start thickness keyframes.
         */
        public Builder startThickness(List<Keyframe1> value) {
            this.startThickness = value;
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
        public Line3dConfigureOptions build() {
            return new Line3dConfigureOptions(this);
        }
    }
}
