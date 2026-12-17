package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Update a sprite's initial state, name or exclusion flag.
 */
public final class SpriteInitialStateOptions {
    /**
     * The new initial additive flag.
     */
    public final Boolean additive;
    /**
     * The new initial color.
     */
    public final Color4 color;
    /**
     * The new command split threshold.
     */
    public final Double commandSplitThreshold;
    /**
     * The new excluded flag.
     */
    public final Boolean exclude;
    /**
     * The new initial horizontal-flip flag.
     */
    public final Boolean flipH;
    /**
     * The new initial vertical-flip flag.
     */
    public final Boolean flipV;
    /**
     * The new sprite name.
     */
    public final String name;
    /**
     * The new initial opacity in `0..=1`.
     */
    public final Double opacity;
    /**
     * The new anchor origin.
     */
    public final OsbOrigin origin;
    /**
     * The new initial position.
     */
    public final Vector2 position;
    /**
     * The new initial rotation in radians.
     */
    public final Double rotation;
    /**
     * The new initial scale.
     */
    public final Vector2 scale;
    /**
     * The new texture path.
     */
    public final String texturePath;

    private SpriteInitialStateOptions(Builder builder) {
        this.additive = builder.additive;
        this.color = builder.color;
        this.commandSplitThreshold = builder.commandSplitThreshold;
        this.exclude = builder.exclude;
        this.flipH = builder.flipH;
        this.flipV = builder.flipV;
        this.name = builder.name;
        this.opacity = builder.opacity;
        this.origin = builder.origin;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.scale = builder.scale;
        this.texturePath = builder.texturePath;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions() {
        this.additive = null;
        this.color = null;
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive) {
        this.additive = additive;
        this.color = null;
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = null;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = null;
        this.flipH = null;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = null;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = null;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = null;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = null;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = null;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = null;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = null;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.scale = null;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation, Vector2 scale) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
        this.texturePath = null;
    }

    /**
     * Creates options for `SpriteInitialStateOptions` with positional values.
     */
    public SpriteInitialStateOptions(Boolean additive, Color4 color, Double commandSplitThreshold, Boolean exclude, Boolean flipH, Boolean flipV, String name, Double opacity, OsbOrigin origin, Vector2 position, Double rotation, Vector2 scale, String texturePath) {
        this.additive = additive;
        this.color = color;
        this.commandSplitThreshold = commandSplitThreshold;
        this.exclude = exclude;
        this.flipH = flipH;
        this.flipV = flipV;
        this.name = name;
        this.opacity = opacity;
        this.origin = origin;
        this.position = position;
        this.rotation = rotation;
        this.scale = scale;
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
     * Builder for {@link SpriteInitialStateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private Color4 color;
        private Double commandSplitThreshold;
        private Boolean exclude;
        private Boolean flipH;
        private Boolean flipV;
        private String name;
        private Double opacity;
        private OsbOrigin origin;
        private Vector2 position;
        private Double rotation;
        private Vector2 scale;
        private String texturePath;

        /**
         * The new initial additive flag.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * The new initial color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * The new command split threshold.
         */
        public Builder commandSplitThreshold(Double value) {
            this.commandSplitThreshold = value;
            return this;
        }

        /**
         * The new excluded flag.
         */
        public Builder exclude(Boolean value) {
            this.exclude = value;
            return this;
        }

        /**
         * The new initial horizontal-flip flag.
         */
        public Builder flipH(Boolean value) {
            this.flipH = value;
            return this;
        }

        /**
         * The new initial vertical-flip flag.
         */
        public Builder flipV(Boolean value) {
            this.flipV = value;
            return this;
        }

        /**
         * The new sprite name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * The new initial opacity in `0..=1`.
         */
        public Builder opacity(Double value) {
            this.opacity = value;
            return this;
        }

        /**
         * The new anchor origin.
         */
        public Builder origin(OsbOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * The new initial position.
         */
        public Builder position(Vector2 value) {
            this.position = value;
            return this;
        }

        /**
         * The new initial rotation in radians.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * The new initial scale.
         */
        public Builder scale(Vector2 value) {
            this.scale = value;
            return this;
        }

        /**
         * The new texture path.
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
        public SpriteInitialStateOptions build() {
            return new SpriteInitialStateOptions(this);
        }
    }
}
