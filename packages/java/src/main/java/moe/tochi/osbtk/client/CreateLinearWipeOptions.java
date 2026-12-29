package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Linear Wipe` Transition effect.
 */
public final class CreateLinearWipeOptions {
    /**
     * Wipe Angle.
     */
    public final Double angle;
    /**
     * Transition Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Feather [range 0..32000].
     */
    public final Double feather;

    private CreateLinearWipeOptions(Builder builder) {
        this.angle = builder.angle;
        this.completion = builder.completion;
        this.feather = builder.feather;
    }

    /**
     * Creates options for `CreateLinearWipeOptions` with positional values.
     */
    public CreateLinearWipeOptions() {
        this.angle = null;
        this.completion = null;
        this.feather = null;
    }

    /**
     * Creates options for `CreateLinearWipeOptions` with positional values.
     */
    public CreateLinearWipeOptions(Double completion) {
        this.angle = null;
        this.completion = completion;
        this.feather = null;
    }

    /**
     * Creates options for `CreateLinearWipeOptions` with positional values.
     */
    public CreateLinearWipeOptions(Double completion, Double angle) {
        this.angle = angle;
        this.completion = completion;
        this.feather = null;
    }

    /**
     * Creates options for `CreateLinearWipeOptions` with positional values.
     */
    public CreateLinearWipeOptions(Double completion, Double angle, Double feather) {
        this.angle = angle;
        this.completion = completion;
        this.feather = feather;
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
     * Builder for {@link CreateLinearWipeOptions}.
     */
    public static final class Builder {
        private Double angle;
        private Double completion;
        private Double feather;

        /**
         * Wipe Angle.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Transition Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Feather [range 0..32000].
         */
        public Builder feather(Double value) {
            this.feather = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLinearWipeOptions build() {
            return new CreateLinearWipeOptions(this);
        }
    }
}
