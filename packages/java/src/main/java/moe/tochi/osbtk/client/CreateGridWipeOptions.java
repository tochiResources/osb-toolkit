package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Grid Wipe` Transition effect.
 */
public final class CreateGridWipeOptions {
    /**
     * Border [range 0..100].
     */
    public final Double border;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Reverse Transition.
     */
    public final Boolean reverse;
    /**
     * Rotation.
     */
    public final Double rotation;
    /**
     * Shape (0: Doors, 1: Radial, 2: Rectangular).
     */
    public final Long shape;
    /**
     * Tiles [range 1..500].
     */
    public final Double tiles;

    private CreateGridWipeOptions(Builder builder) {
        this.border = builder.border;
        this.center = builder.center;
        this.completion = builder.completion;
        this.reverse = builder.reverse;
        this.rotation = builder.rotation;
        this.shape = builder.shape;
        this.tiles = builder.tiles;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions() {
        this.border = null;
        this.center = null;
        this.completion = null;
        this.reverse = null;
        this.rotation = null;
        this.shape = null;
        this.tiles = null;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion) {
        this.border = null;
        this.center = null;
        this.completion = completion;
        this.reverse = null;
        this.rotation = null;
        this.shape = null;
        this.tiles = null;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center) {
        this.border = null;
        this.center = center;
        this.completion = completion;
        this.reverse = null;
        this.rotation = null;
        this.shape = null;
        this.tiles = null;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center, Double rotation) {
        this.border = null;
        this.center = center;
        this.completion = completion;
        this.reverse = null;
        this.rotation = rotation;
        this.shape = null;
        this.tiles = null;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center, Double rotation, Double border) {
        this.border = border;
        this.center = center;
        this.completion = completion;
        this.reverse = null;
        this.rotation = rotation;
        this.shape = null;
        this.tiles = null;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center, Double rotation, Double border, Double tiles) {
        this.border = border;
        this.center = center;
        this.completion = completion;
        this.reverse = null;
        this.rotation = rotation;
        this.shape = null;
        this.tiles = tiles;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center, Double rotation, Double border, Double tiles, Long shape) {
        this.border = border;
        this.center = center;
        this.completion = completion;
        this.reverse = null;
        this.rotation = rotation;
        this.shape = shape;
        this.tiles = tiles;
    }

    /**
     * Creates options for `CreateGridWipeOptions` with positional values.
     */
    public CreateGridWipeOptions(Double completion, Vector2 center, Double rotation, Double border, Double tiles, Long shape, Boolean reverse) {
        this.border = border;
        this.center = center;
        this.completion = completion;
        this.reverse = reverse;
        this.rotation = rotation;
        this.shape = shape;
        this.tiles = tiles;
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
     * Builder for {@link CreateGridWipeOptions}.
     */
    public static final class Builder {
        private Double border;
        private Vector2 center;
        private Double completion;
        private Boolean reverse;
        private Double rotation;
        private Long shape;
        private Double tiles;

        /**
         * Border [range 0..100].
         */
        public Builder border(Double value) {
            this.border = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Reverse Transition.
         */
        public Builder reverse(Boolean value) {
            this.reverse = value;
            return this;
        }

        /**
         * Rotation.
         */
        public Builder rotation(Double value) {
            this.rotation = value;
            return this;
        }

        /**
         * Shape (0: Doors, 1: Radial, 2: Rectangular).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Tiles [range 1..500].
         */
        public Builder tiles(Double value) {
            this.tiles = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGridWipeOptions build() {
            return new CreateGridWipeOptions(this);
        }
    }
}
