package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Posterize Time` Time effect.
 */
public final class CreatePosterizeTimeOptions {
    /**
     * Frame Rate [range 0.1..99].
     */
    public final Double frameRate;

    private CreatePosterizeTimeOptions(Builder builder) {
        this.frameRate = builder.frameRate;
    }

    /**
     * Creates options for `CreatePosterizeTimeOptions` with positional values.
     */
    public CreatePosterizeTimeOptions() {
        this.frameRate = null;
    }

    /**
     * Creates options for `CreatePosterizeTimeOptions` with positional values.
     */
    public CreatePosterizeTimeOptions(Double frameRate) {
        this.frameRate = frameRate;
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
     * Builder for {@link CreatePosterizeTimeOptions}.
     */
    public static final class Builder {
        private Double frameRate;

        /**
         * Frame Rate [range 0.1..99].
         */
        public Builder frameRate(Double value) {
            this.frameRate = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePosterizeTimeOptions build() {
            return new CreatePosterizeTimeOptions(this);
        }
    }
}
