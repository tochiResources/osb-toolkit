package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;

/**
 * Update a group's initial transform state.
 */
public final class GroupInitialStateOptions {
    /**
     * The new initial additive flag.
     */
    public final Boolean additive;
    /**
     * The new initial origin anchor offset.
     */
    public final Vector2 anchor;
    /**
     * The new initial color tint.
     */
    public final Color4 color;
    /**
     * The new initial horizontal-flip flag.
     */
    public final Boolean flipH;
    /**
     * The new initial vertical-flip flag.
     */
    public final Boolean flipV;
    /**
     * The new initial opacity in `0..=1`.
     */
    public final Double opacity;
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

    private GroupInitialStateOptions(Builder builder) {
        this.additive = builder.additive;
        this.anchor = builder.anchor;
        this.color = builder.color;
        this.flipH = builder.flipH;
        this.flipV = builder.flipV;
        this.opacity = builder.opacity;
        this.position = builder.position;
        this.rotation = builder.rotation;
        this.scale = builder.scale;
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
     * Builder for {@link GroupInitialStateOptions}.
     */
    public static final class Builder {
        private Boolean additive;
        private Vector2 anchor;
        private Color4 color;
        private Boolean flipH;
        private Boolean flipV;
        private Double opacity;
        private Vector2 position;
        private Double rotation;
        private Vector2 scale;

        /**
         * The new initial additive flag.
         */
        public Builder additive(Boolean value) {
            this.additive = value;
            return this;
        }

        /**
         * The new initial origin anchor offset.
         */
        public Builder anchor(Vector2 value) {
            this.anchor = value;
            return this;
        }

        /**
         * The new initial color tint.
         */
        public Builder color(Color4 value) {
            this.color = value;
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
         * The new initial opacity in `0..=1`.
         */
        public Builder opacity(Double value) {
            this.opacity = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public GroupInitialStateOptions build() {
            return new GroupInitialStateOptions(this);
        }
    }
}
