package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Serrated Wipe` Transition effect.
 */
public final class CreateSerratedWipeOptions {
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Direction.
     */
    public final Double direction;
    /**
     * Height [range 0..100].
     */
    public final Double height;
    /**
     * Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).
     */
    public final Long shape;
    /**
     * Width [range 1..1000].
     */
    public final Double width;

    private CreateSerratedWipeOptions(Builder builder) {
        this.center = builder.center;
        this.completion = builder.completion;
        this.direction = builder.direction;
        this.height = builder.height;
        this.shape = builder.shape;
        this.width = builder.width;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions() {
        this.center = null;
        this.completion = null;
        this.direction = null;
        this.height = null;
        this.shape = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion) {
        this.center = null;
        this.completion = completion;
        this.direction = null;
        this.height = null;
        this.shape = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion, Vector2 center) {
        this.center = center;
        this.completion = completion;
        this.direction = null;
        this.height = null;
        this.shape = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion, Vector2 center, Double direction) {
        this.center = center;
        this.completion = completion;
        this.direction = direction;
        this.height = null;
        this.shape = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion, Vector2 center, Double direction, Double height) {
        this.center = center;
        this.completion = completion;
        this.direction = direction;
        this.height = height;
        this.shape = null;
        this.width = null;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion, Vector2 center, Double direction, Double height, Double width) {
        this.center = center;
        this.completion = completion;
        this.direction = direction;
        this.height = height;
        this.shape = null;
        this.width = width;
    }

    /**
     * Creates options for `CreateSerratedWipeOptions` with positional values.
     */
    public CreateSerratedWipeOptions(Double completion, Vector2 center, Double direction, Double height, Double width, Long shape) {
        this.center = center;
        this.completion = completion;
        this.direction = direction;
        this.height = height;
        this.shape = shape;
        this.width = width;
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
     * Builder for {@link CreateSerratedWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double completion;
        private Double direction;
        private Double height;
        private Long shape;
        private Double width;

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
         * Direction.
         */
        public Builder direction(Double value) {
            this.direction = value;
            return this;
        }

        /**
         * Height [range 0..100].
         */
        public Builder height(Double value) {
            this.height = value;
            return this;
        }

        /**
         * Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves).
         */
        public Builder shape(Long value) {
            this.shape = value;
            return this;
        }

        /**
         * Width [range 1..1000].
         */
        public Builder width(Double value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSerratedWipeOptions build() {
            return new CreateSerratedWipeOptions(this);
        }
    }
}
