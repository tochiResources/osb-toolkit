package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Sharpen` Blur & Sharpen effect.
 */
public final class CreateSharpenOptions {
    /**
     * Sharpen Amount [range 0..4000].
     */
    public final Double amount;

    private CreateSharpenOptions(Builder builder) {
        this.amount = builder.amount;
    }

    /**
     * Creates options for `CreateSharpenOptions` with positional values.
     */
    public CreateSharpenOptions() {
        this.amount = null;
    }

    /**
     * Creates options for `CreateSharpenOptions` with positional values.
     */
    public CreateSharpenOptions(Double amount) {
        this.amount = amount;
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
     * Builder for {@link CreateSharpenOptions}.
     */
    public static final class Builder {
        private Double amount;

        /**
         * Sharpen Amount [range 0..4000].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSharpenOptions build() {
            return new CreateSharpenOptions(this);
        }
    }
}
