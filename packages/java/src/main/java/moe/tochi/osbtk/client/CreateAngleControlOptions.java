package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Angle Control` Expression Controls effect.
 */
public final class CreateAngleControlOptions {
    /**
     * Angle.
     */
    public final Double angle;

    private CreateAngleControlOptions(Builder builder) {
        this.angle = builder.angle;
    }

    /**
     * Creates options for `CreateAngleControlOptions` with positional values.
     */
    public CreateAngleControlOptions() {
        this.angle = null;
    }

    /**
     * Creates options for `CreateAngleControlOptions` with positional values.
     */
    public CreateAngleControlOptions(Double angle) {
        this.angle = angle;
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
     * Builder for {@link CreateAngleControlOptions}.
     */
    public static final class Builder {
        private Double angle;

        /**
         * Angle.
         */
        public Builder angle(Double value) {
            this.angle = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateAngleControlOptions build() {
            return new CreateAngleControlOptions(this);
        }
    }
}
