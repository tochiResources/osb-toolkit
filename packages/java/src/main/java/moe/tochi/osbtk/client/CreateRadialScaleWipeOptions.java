package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radial Scale Wipe` Transition effect.
 */
public final class CreateRadialScaleWipeOptions {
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

    private CreateRadialScaleWipeOptions(Builder builder) {
        this.center = builder.center;
        this.completion = builder.completion;
        this.reverse = builder.reverse;
    }

    /**
     * Creates options for `CreateRadialScaleWipeOptions` with positional values.
     */
    public CreateRadialScaleWipeOptions() {
        this.center = null;
        this.completion = null;
        this.reverse = null;
    }

    /**
     * Creates options for `CreateRadialScaleWipeOptions` with positional values.
     */
    public CreateRadialScaleWipeOptions(Double completion) {
        this.center = null;
        this.completion = completion;
        this.reverse = null;
    }

    /**
     * Creates options for `CreateRadialScaleWipeOptions` with positional values.
     */
    public CreateRadialScaleWipeOptions(Double completion, Vector2 center) {
        this.center = center;
        this.completion = completion;
        this.reverse = null;
    }

    /**
     * Creates options for `CreateRadialScaleWipeOptions` with positional values.
     */
    public CreateRadialScaleWipeOptions(Double completion, Vector2 center, Boolean reverse) {
        this.center = center;
        this.completion = completion;
        this.reverse = reverse;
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
     * Builder for {@link CreateRadialScaleWipeOptions}.
     */
    public static final class Builder {
        private Vector2 center;
        private Double completion;
        private Boolean reverse;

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
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadialScaleWipeOptions build() {
            return new CreateRadialScaleWipeOptions(this);
        }
    }
}
