package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Keyframe1;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Set a 3D line's static configuration and geometry.
 */
public final class Line3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    public final List<ActiveSpan> activeSpans;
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
     * Depth-of-field fallback textures.
     */
    public final List<DOFSpriteInfo> dofSprites;
    /**
     * The extended-line edge overlap.
     */
    public final Double edgeOverlap;
    /**
     * The optional extended-line edge sprite.
     */
    public final String edgeSprite;
    /**
     * The effects applied to this object and its descendants.
     */
    public final List<Effect> effects;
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
     * Level-of-detail fallback textures.
     */
    public final List<LODSpriteInfo> lodSprites;
    /**
     * A label for debugging.
     */
    public final String name;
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
        this.activeSpans = builder.activeSpans;
        this.bitmapSize = builder.bitmapSize;
        this.capOverlap = builder.capOverlap;
        this.capSprite = builder.capSprite;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.dofSprites = builder.dofSprites;
        this.edgeOverlap = builder.edgeOverlap;
        this.edgeSprite = builder.edgeSprite;
        this.effects = builder.effects;
        this.enableEndCap = builder.enableEndCap;
        this.enableStartCap = builder.enableStartCap;
        this.end = builder.end;
        this.endThickness = builder.endThickness;
        this.exclude = builder.exclude;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.lodSprites = builder.lodSprites;
        this.name = builder.name;
        this.orientedCaps = builder.orientedCaps;
        this.origin = builder.origin;
        this.pivot = builder.pivot;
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
        this.activeSpans = null;
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.bitmapSize = null;
        this.capOverlap = null;
        this.capSprite = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = null;
        this.capSprite = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = null;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = null;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = null;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = null;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = null;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = null;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = null;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = null;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = null;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = null;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = null;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = null;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, List<Keyframe3> start) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath, List<Keyframe1> thickness) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
    public Line3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double capOverlap, String capSprite, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, Double edgeOverlap, String edgeSprite, List<Effect> effects, Boolean enableEndCap, Boolean enableStartCap, List<Keyframe3> end, List<Keyframe1> endThickness, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, Boolean orientedCaps, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, List<Keyframe3> start, List<Keyframe1> startThickness, String texturePath, List<Keyframe1> thickness, Double zDepth) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.capOverlap = capOverlap;
        this.capSprite = capSprite;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.edgeOverlap = edgeOverlap;
        this.edgeSprite = edgeSprite;
        this.effects = effects;
        this.enableEndCap = enableEndCap;
        this.enableStartCap = enableStartCap;
        this.end = end;
        this.endThickness = endThickness;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.orientedCaps = orientedCaps;
        this.origin = origin;
        this.pivot = pivot;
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
        private List<ActiveSpan> activeSpans;
        private List<Double> bitmapSize;
        private Double capOverlap;
        private String capSprite;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<DOFSpriteInfo> dofSprites;
        private Double edgeOverlap;
        private String edgeSprite;
        private List<Effect> effects;
        private Boolean enableEndCap;
        private Boolean enableStartCap;
        private List<Keyframe3> end;
        private List<Keyframe1> endThickness;
        private Boolean exclude;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private List<LODSpriteInfo> lodSprites;
        private String name;
        private Boolean orientedCaps;
        private Integer origin;
        private Vector3 pivot;
        private SorterType sorter;
        private Double sortIndex;
        private List<Keyframe3> start;
        private List<Keyframe1> startThickness;
        private String texturePath;
        private List<Keyframe1> thickness;
        private Double zDepth;

        /**
         * The in/out point pairs the object is active in, replacing the current
         * ones (an empty list clears them): its sprites start and end exactly at
         * each resolved span, one sprite per span, like an After Effects layer.
         * Children inherit them.
         */
        public Builder activeSpans(List<ActiveSpan> value) {
            this.activeSpans = value;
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
         * Depth-of-field fallback textures.
         */
        public Builder dofSprites(List<DOFSpriteInfo> value) {
            this.dofSprites = value;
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
         * The effects applied to this object and its descendants.
         */
        public Builder effects(List<Effect> value) {
            this.effects = value;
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
         * Level-of-detail fallback textures.
         */
        public Builder lodSprites(List<LODSpriteInfo> value) {
            this.lodSprites = value;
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
