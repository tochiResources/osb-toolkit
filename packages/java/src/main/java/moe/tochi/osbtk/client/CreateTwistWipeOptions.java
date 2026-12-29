package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Twist Wipe` Transition effect.
 */
public final class CreateTwistWipeOptions {
    /**
     * Axis.
     */
    public final Double axis;
    /**
     * Backside.
     */
    public final Integer backside;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Shading.
     */
    public final Boolean shading;

    private CreateTwistWipeOptions(Builder builder) {
        this.axis = builder.axis;
        this.backside = builder.backside;
        this.center = builder.center;
        this.completion = builder.completion;
        this.shading = builder.shading;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions() {
        this.axis = null;
        this.backside = null;
        this.center = null;
        this.completion = null;
        this.shading = null;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions(Double completion) {
        this.axis = null;
        this.backside = null;
        this.center = null;
        this.completion = completion;
        this.shading = null;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions(Double completion, Integer backside) {
        this.axis = null;
        this.backside = backside;
        this.center = null;
        this.completion = completion;
        this.shading = null;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions(Double completion, Integer backside, Boolean shading) {
        this.axis = null;
        this.backside = backside;
        this.center = null;
        this.completion = completion;
        this.shading = shading;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions(Double completion, Integer backside, Boolean shading, Vector2 center) {
        this.axis = null;
        this.backside = backside;
        this.center = center;
        this.completion = completion;
        this.shading = shading;
    }

    /**
     * Creates options for `CreateTwistWipeOptions` with positional values.
     */
    public CreateTwistWipeOptions(Double completion, Integer backside, Boolean shading, Vector2 center, Double axis) {
        this.axis = axis;
        this.backside = backside;
        this.center = center;
        this.completion = completion;
        this.shading = shading;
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
     * Builder for {@link CreateTwistWipeOptions}.
     */
    public static final class Builder {
        private Double axis;
        private Integer backside;
        private Vector2 center;
        private Double completion;
        private Boolean shading;

        /**
         * Axis.
         */
        public Builder axis(Double value) {
            this.axis = value;
            return this;
        }

        /**
         * Backside.
         */
        public Builder backside(Integer value) {
            this.backside = value;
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
         * Shading.
         */
        public Builder shading(Boolean value) {
            this.shading = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateTwistWipeOptions build() {
            return new CreateTwistWipeOptions(this);
        }
    }
}
