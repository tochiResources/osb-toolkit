package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.MeshFace;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Set a 3D mesh's static configuration and geometry.
 */
public final class Mesh3dConfigureOptions {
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
     * The effects applied to this object and its descendants.
     */
    public final List<Effect> effects;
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
     * Level-of-detail fallback textures.
     */
    public final List<LODSpriteInfo> lodSprites;
    /**
     * Material name to sprite path.
     */
    public final Map<String, String> materials;
    /**
     * A label for debugging.
     */
    public final String name;
    /**
     * The sprite anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The local pivot.
     */
    public final Vector3 pivot;
    /**
     * The mesh point channels.
     */
    public final List<List<Keyframe3>> points;
    /**
     * The child ordering strategy.
     */
    public final SorterType sorter;
    /**
     * The sort key used by index sorters.
     */
    public final Double sortIndex;
    /**
     * The texture path.
     */
    public final String texturePath;
    /**
     * The mesh vertices.
     */
    public final List<Vector3> vertices;
    /**
     * The painter's-algorithm depth.
     */
    public final Double zDepth;

    private Mesh3dConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.bitmapSize = builder.bitmapSize;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.dofSprites = builder.dofSprites;
        this.effects = builder.effects;
        this.exclude = builder.exclude;
        this.faces = builder.faces;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.lodSprites = builder.lodSprites;
        this.materials = builder.materials;
        this.name = builder.name;
        this.origin = builder.origin;
        this.pivot = builder.pivot;
        this.points = builder.points;
        this.sorter = builder.sorter;
        this.sortIndex = builder.sortIndex;
        this.texturePath = builder.texturePath;
        this.vertices = builder.vertices;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions() {
        this.activeSpans = null;
        this.bitmapSize = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.bitmapSize = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = null;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = null;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = null;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = null;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = null;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = null;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = null;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, SorterType sorter) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = sorter;
        this.sortIndex = null;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, SorterType sorter, Double sortIndex) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = null;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, SorterType sorter, Double sortIndex, String texturePath) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = texturePath;
        this.vertices = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, SorterType sorter, Double sortIndex, String texturePath, List<Vector3> vertices) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = texturePath;
        this.vertices = vertices;
        this.zDepth = null;
    }

    /**
     * Creates options for `Mesh3dConfigureOptions` with positional values.
     */
    public Mesh3dConfigureOptions(List<ActiveSpan> activeSpans, List<Double> bitmapSize, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, List<MeshFace> faces, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, Map<String, String> materials, String name, Integer origin, Vector3 pivot, List<List<Keyframe3>> points, SorterType sorter, Double sortIndex, String texturePath, List<Vector3> vertices, Double zDepth) {
        this.activeSpans = activeSpans;
        this.bitmapSize = bitmapSize;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.faces = faces;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.materials = materials;
        this.name = name;
        this.origin = origin;
        this.pivot = pivot;
        this.points = points;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = texturePath;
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
     * Builder for {@link Mesh3dConfigureOptions}.
     */
    public static final class Builder {
        private List<ActiveSpan> activeSpans;
        private List<Double> bitmapSize;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<DOFSpriteInfo> dofSprites;
        private List<Effect> effects;
        private Boolean exclude;
        private List<MeshFace> faces;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private List<LODSpriteInfo> lodSprites;
        private Map<String, String> materials;
        private String name;
        private Integer origin;
        private Vector3 pivot;
        private List<List<Keyframe3>> points;
        private SorterType sorter;
        private Double sortIndex;
        private String texturePath;
        private List<Vector3> vertices;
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
         * The effects applied to this object and its descendants.
         */
        public Builder effects(List<Effect> value) {
            this.effects = value;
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
         * Level-of-detail fallback textures.
         */
        public Builder lodSprites(List<LODSpriteInfo> value) {
            this.lodSprites = value;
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
         * The mesh point channels.
         */
        public Builder points(List<List<Keyframe3>> value) {
            this.points = value;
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
         * The texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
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
        public Mesh3dConfigureOptions build() {
            return new Mesh3dConfigureOptions(this);
        }
    }
}
