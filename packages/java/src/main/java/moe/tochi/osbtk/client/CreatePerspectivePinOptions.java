package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Perspective Pin` Distort effect.
 */
public final class CreatePerspectivePinOptions {
    /**
     * Bottom Left.
     */
    public final Vector2 bottomLeft;
    /**
     * Bottom Right.
     */
    public final Vector2 bottomRight;
    /**
     * Bottom [range -200..1000].
     */
    public final Double expandBottom;
    /**
     * Left [range -200..1000].
     */
    public final Double expandLeft;
    /**
     * Right [range -200..1000].
     */
    public final Double expandRight;
    /**
     * Top [range -200..1000].
     */
    public final Double expandTop;
    /**
     * Perspective [range 0..100].
     */
    public final Double perspective;
    /**
     * Top Left.
     */
    public final Vector2 topLeft;
    /**
     * Top Right.
     */
    public final Vector2 topRight;
    /**
     * Unstretch.
     */
    public final Boolean unstretch;

    private CreatePerspectivePinOptions(Builder builder) {
        this.bottomLeft = builder.bottomLeft;
        this.bottomRight = builder.bottomRight;
        this.expandBottom = builder.expandBottom;
        this.expandLeft = builder.expandLeft;
        this.expandRight = builder.expandRight;
        this.expandTop = builder.expandTop;
        this.perspective = builder.perspective;
        this.topLeft = builder.topLeft;
        this.topRight = builder.topRight;
        this.unstretch = builder.unstretch;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions() {
        this.bottomLeft = null;
        this.bottomRight = null;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = null;
        this.topLeft = null;
        this.topRight = null;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft) {
        this.bottomLeft = null;
        this.bottomRight = null;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = null;
        this.topLeft = topLeft;
        this.topRight = null;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight) {
        this.bottomLeft = null;
        this.bottomRight = null;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = null;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = null;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = null;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = null;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = null;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = null;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = unstretch;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch, Double expandTop) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = null;
        this.expandRight = null;
        this.expandTop = expandTop;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = unstretch;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch, Double expandTop, Double expandLeft) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = expandLeft;
        this.expandRight = null;
        this.expandTop = expandTop;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = unstretch;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch, Double expandTop, Double expandLeft, Double expandRight) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = null;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandTop = expandTop;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = unstretch;
    }

    /**
     * Creates options for `CreatePerspectivePinOptions` with positional values.
     */
    public CreatePerspectivePinOptions(Vector2 topLeft, Vector2 topRight, Vector2 bottomLeft, Vector2 bottomRight, Double perspective, Boolean unstretch, Double expandTop, Double expandLeft, Double expandRight, Double expandBottom) {
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
        this.expandBottom = expandBottom;
        this.expandLeft = expandLeft;
        this.expandRight = expandRight;
        this.expandTop = expandTop;
        this.perspective = perspective;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.unstretch = unstretch;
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
     * Builder for {@link CreatePerspectivePinOptions}.
     */
    public static final class Builder {
        private Vector2 bottomLeft;
        private Vector2 bottomRight;
        private Double expandBottom;
        private Double expandLeft;
        private Double expandRight;
        private Double expandTop;
        private Double perspective;
        private Vector2 topLeft;
        private Vector2 topRight;
        private Boolean unstretch;

        /**
         * Bottom Left.
         */
        public Builder bottomLeft(Vector2 value) {
            this.bottomLeft = value;
            return this;
        }

        /**
         * Bottom Right.
         */
        public Builder bottomRight(Vector2 value) {
            this.bottomRight = value;
            return this;
        }

        /**
         * Bottom [range -200..1000].
         */
        public Builder expandBottom(Double value) {
            this.expandBottom = value;
            return this;
        }

        /**
         * Left [range -200..1000].
         */
        public Builder expandLeft(Double value) {
            this.expandLeft = value;
            return this;
        }

        /**
         * Right [range -200..1000].
         */
        public Builder expandRight(Double value) {
            this.expandRight = value;
            return this;
        }

        /**
         * Top [range -200..1000].
         */
        public Builder expandTop(Double value) {
            this.expandTop = value;
            return this;
        }

        /**
         * Perspective [range 0..100].
         */
        public Builder perspective(Double value) {
            this.perspective = value;
            return this;
        }

        /**
         * Top Left.
         */
        public Builder topLeft(Vector2 value) {
            this.topLeft = value;
            return this;
        }

        /**
         * Top Right.
         */
        public Builder topRight(Vector2 value) {
            this.topRight = value;
            return this;
        }

        /**
         * Unstretch.
         */
        public Builder unstretch(Boolean value) {
            this.unstretch = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePerspectivePinOptions build() {
            return new CreatePerspectivePinOptions(this);
        }
    }
}
