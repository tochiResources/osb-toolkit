package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Threshold` Stylize effect.
 */
public final class CreateThresholdOptions {
    /**
     * Level [range 0..255].
     */
    public final Double level;

    private CreateThresholdOptions(Builder builder) {
        this.level = builder.level;
    }

    /**
     * Creates options for `CreateThresholdOptions` with positional values.
     */
    public CreateThresholdOptions() {
        this.level = null;
    }

    /**
     * Creates options for `CreateThresholdOptions` with positional values.
     */
    public CreateThresholdOptions(Double level) {
        this.level = level;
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
     * Builder for {@link CreateThresholdOptions}.
     */
    public static final class Builder {
        private Double level;

        /**
         * Level [range 0..255].
         */
        public Builder level(Double value) {
            this.level = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateThresholdOptions build() {
            return new CreateThresholdOptions(this);
        }
    }
}
