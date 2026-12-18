package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.SorterType;
import moe.tochi.osbtk.model.Vector3;
import java.util.List;
import java.util.Map;

/**
 * Set a 3D animation's static configuration.
 */
public final class Animation3dConfigureOptions {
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
     * Whether the object is excluded from output.
     */
    public final Boolean exclude;
    /**
     * The in point (ms): sprites start exactly there, like an After Effects
     * layer. Children inherit it.
     */
    public final Double inPoint;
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
     * The sprite anchor origin id (`0..8`).
     */
    public final Integer origin;
    /**
     * The out point (ms): sprites end exactly there. Children inherit it.
     */
    public final Double outPoint;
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
     * The texture path.
     */
    public final String texturePath;
    /**
     * The painter's-algorithm depth.
     */
    public final Double zDepth;

    private Animation3dConfigureOptions(Builder builder) {
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.exclude = builder.exclude;
        this.inPoint = builder.inPoint;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.name = builder.name;
        this.origin = builder.origin;
        this.outPoint = builder.outPoint;
        this.pivot = builder.pivot;
        this.sorter = builder.sorter;
        this.sortIndex = builder.sortIndex;
        this.texturePath = builder.texturePath;
        this.zDepth = builder.zDepth;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions() {
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.exclude = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = null;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = null;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = null;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = null;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = null;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint, Vector3 pivot) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = pivot;
        this.sorter = null;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint, Vector3 pivot, SorterType sorter) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = null;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint, Vector3 pivot, SorterType sorter, Double sortIndex) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = null;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint, Vector3 pivot, SorterType sorter, Double sortIndex, String texturePath) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = texturePath;
        this.zDepth = null;
    }

    /**
     * Creates options for `Animation3dConfigureOptions` with positional values.
     */
    public Animation3dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Double inPoint, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Integer origin, Double outPoint, Vector3 pivot, SorterType sorter, Double sortIndex, String texturePath, Double zDepth) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.inPoint = inPoint;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.outPoint = outPoint;
        this.pivot = pivot;
        this.sorter = sorter;
        this.sortIndex = sortIndex;
        this.texturePath = texturePath;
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
     * Builder for {@link Animation3dConfigureOptions}.
     */
    public static final class Builder {
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Boolean exclude;
        private Double inPoint;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private String name;
        private Integer origin;
        private Double outPoint;
        private Vector3 pivot;
        private SorterType sorter;
        private Double sortIndex;
        private String texturePath;
        private Double zDepth;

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
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The in point (ms): sprites start exactly there, like an After Effects
         * layer. Children inherit it.
         */
        public Builder inPoint(Double value) {
            this.inPoint = value;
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
         * The sprite anchor origin id (`0..8`).
         */
        public Builder origin(Integer value) {
            this.origin = value;
            return this;
        }

        /**
         * The out point (ms): sprites end exactly there. Children inherit it.
         */
        public Builder outPoint(Double value) {
            this.outPoint = value;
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
         * The texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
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
        public Animation3dConfigureOptions build() {
            return new Animation3dConfigureOptions(this);
        }
    }
}
