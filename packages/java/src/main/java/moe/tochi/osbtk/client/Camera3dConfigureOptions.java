package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ActiveSpan;
import moe.tochi.osbtk.model.DOFSpriteInfo;
import moe.tochi.osbtk.model.Effect;
import moe.tochi.osbtk.model.LODSpriteInfo;
import moe.tochi.osbtk.model.OcclusionOptions;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Set a 3D camera's static configuration.
 */
public final class Camera3dConfigureOptions {
    /**
     * The in/out point pairs the object is active in, replacing the current
     * ones (an empty list clears them): its sprites start and end exactly at
     * each resolved span, one sprite per span, like an After Effects layer.
     * Children inherit them.
     */
    public final List<ActiveSpan> activeSpans;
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
     * Occlusion culling / hidden-surface removal options.
     */
    public final OcclusionOptions occlusion;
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
     * The painter's-algorithm depth.
     */
    public final Double zDepth;

    private Camera3dConfigureOptions(Builder builder) {
        this.activeSpans = builder.activeSpans;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.dofSprites = builder.dofSprites;
        this.effects = builder.effects;
        this.exclude = builder.exclude;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.lodSprites = builder.lodSprites;
        this.name = builder.name;
        this.occlusion = builder.occlusion;
        this.origin = builder.origin;
        this.pivot = builder.pivot;
        this.sorter = builder.sorter;
        this.sortIndex = builder.sortIndex;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions() {
        this.activeSpans = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = null;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = null;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = null;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = null;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion, Integer origin) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = origin;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion, Integer origin, Vector3 pivot) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = origin;
        this.pivot = pivot;
        this.sorter = null;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion, Integer origin, Vector3 pivot, SorterType sorter) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = origin;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = origin;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.zDepth = null;
    }

    /**
     * Creates options for `Camera3dConfigureOptions` with positional values.
     */
    public Camera3dConfigureOptions(List<ActiveSpan> activeSpans, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, List<DOFSpriteInfo> dofSprites, List<Effect> effects, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, List<LODSpriteInfo> lodSprites, String name, OcclusionOptions occlusion, Integer origin, Vector3 pivot, SorterType sorter, Double sortIndex, Double zDepth) {
        this.activeSpans = activeSpans;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.dofSprites = dofSprites;
        this.effects = effects;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.lodSprites = lodSprites;
        this.name = name;
        this.occlusion = occlusion;
        this.origin = origin;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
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
     * Builder for {@link Camera3dConfigureOptions}.
     */
    public static final class Builder {
        private List<ActiveSpan> activeSpans;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private List<DOFSpriteInfo> dofSprites;
        private List<Effect> effects;
        private Boolean exclude;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private List<LODSpriteInfo> lodSprites;
        private String name;
        private OcclusionOptions occlusion;
        private Integer origin;
        private Vector3 pivot;
        private SorterType sorter;
        private Double sortIndex;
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
         * Occlusion culling / hidden-surface removal options.
         */
        public Builder occlusion(OcclusionOptions value) {
            this.occlusion = value;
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
        public Camera3dConfigureOptions build() {
            return new Camera3dConfigureOptions(this);
        }
    }
}
