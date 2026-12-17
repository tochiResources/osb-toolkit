package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Update a 2D camera node's state and flags.
 */
public final class Camera2dConfigureOptions {
    /**
     * The initial anchor offset.
     */
    public final Vector2 anchor;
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

    private Camera2dConfigureOptions(Builder builder) {
        this.anchor = builder.anchor;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.dofDisabled = builder.dofDisabled;
        this.dofLevel = builder.dofLevel;
        this.exclude = builder.exclude;
        this.flipH = builder.flipH;
        this.flipV = builder.flipV;
        this.layer = builder.layer;
        this.lodDisabled = builder.lodDisabled;
        this.lodLevel = builder.lodLevel;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.origin = builder.origin;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.scale = builder.scale;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions() {
        this.anchor = null;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor) {
        this.anchor = anchor;
        this.commandSplitThreshold = null;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = null;
        this.dofLevel = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = null;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = null;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = null;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = null;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, OsbOrigin origin) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = null;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, OsbOrigin origin, Vector2 position) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = null;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.scale = null;
    }

    /**
     * Creates options for `Camera2dConfigureOptions` with positional values.
     */
    public Camera2dConfigureOptions(Vector2 anchor, Double commandSplitThreshold, Boolean dofDisabled, Integer dofLevel, Boolean exclude, Boolean flipH, Boolean flipV, OsbLayer layer, Boolean lodDisabled, Integer lodLevel, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation, Vector2 scale) {
        this.anchor = anchor;
        this.commandSplitThreshold = commandSplitThreshold;
        this.dofDisabled = dofDisabled;
        this.dofLevel = dofLevel;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.layer = layer;
        this.lodDisabled = lodDisabled;
        this.lodLevel = lodLevel;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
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
     * Builder for {@link Camera2dConfigureOptions}.
     */
    public static final class Builder {
        private Vector2 anchor;
        private Double commandSplitThreshold;
        private Boolean dofDisabled;
        private Integer dofLevel;
        private Boolean exclude;
        private Boolean flipH;
        private Boolean flipV;
        private OsbLayer layer;
        private Boolean lodDisabled;
        private Integer lodLevel;
        private String name;
        private Double opacity;
        private OsbOrigin origin;
        private Vector2 position;
        private Double rotation;
        private Vector2 scale;

        /**
         * The initial anchor offset.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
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
         * Whether the object is excluded from output.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public Camera2dConfigureOptions build() {
            return new Camera2dConfigureOptions(this);
        }
    }
}
