package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import java.util.List;
import java.util.Map;

/**
 * Set a 2D animation's static configuration.
 */
public final class Animation2dConfigureOptions {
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
     * The sprite anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The sprite texture path.
     */
    public final String texturePath;

    private Animation2dConfigureOptions(Builder builder) {
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.exclude = builder.exclude;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.name = builder.name;
        this.origin = builder.origin;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions() {
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer, Boolean lodDisabled) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = null;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, OsbOrigin origin) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.texturePath = null;
    }

    /**
     * Creates options for `Animation2dConfigureOptions` with positional values.
     */
    public Animation2dConfigureOptions(Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, OsbOrigin origin, String texturePath) {
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.origin = origin;
        this.texturePath = texturePath;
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
     * Builder for {@link Animation2dConfigureOptions}.
     */
    public static final class Builder {
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Boolean exclude;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private String name;
        private OsbOrigin origin;
        private String texturePath;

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
         * The sprite anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The sprite texture path.
         */
        public Builder texturePath(String value) {
            this.texturePath = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public Animation2dConfigureOptions build() {
            return new Animation2dConfigureOptions(this);
        }
    }
}
