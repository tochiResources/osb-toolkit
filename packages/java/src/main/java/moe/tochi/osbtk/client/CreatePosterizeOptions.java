package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Posterize` Stylize effect.
 */
public final class CreatePosterizeOptions {
    /**
     * Level [range 2..255].
     */
    public final Double level;

    private CreatePosterizeOptions(Builder builder) {
        this.level = builder.level;
    }

    /**
     * Creates options for `CreatePosterizeOptions` with positional values.
     */
    public CreatePosterizeOptions() {
        this.level = null;
    }

    /**
     * Creates options for `CreatePosterizeOptions` with positional values.
     */
    public CreatePosterizeOptions(Double level) {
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
     * Builder for {@link CreatePosterizeOptions}.
     */
    public static final class Builder {
        private Double level;

        /**
         * Level [range 2..255].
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
        public CreatePosterizeOptions build() {
            return new CreatePosterizeOptions(this);
        }
    }
}
