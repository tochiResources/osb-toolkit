package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `HDR Highlight Compression` Utility effect.
 */
public final class CreateHDRHighlightCompressionOptions {
    /**
     * Amount [range 0..100].
     */
    public final Double amount;

    private CreateHDRHighlightCompressionOptions(Builder builder) {
        this.amount = builder.amount;
    }

    /**
     * Creates options for `CreateHDRHighlightCompressionOptions` with positional values.
     */
    public CreateHDRHighlightCompressionOptions() {
        this.amount = null;
    }

    /**
     * Creates options for `CreateHDRHighlightCompressionOptions` with positional values.
     */
    public CreateHDRHighlightCompressionOptions(Double amount) {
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
     * Builder for {@link CreateHDRHighlightCompressionOptions}.
     */
    public static final class Builder {
        private Double amount;

        /**
         * Amount [range 0..100].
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
        public CreateHDRHighlightCompressionOptions build() {
            return new CreateHDRHighlightCompressionOptions(this);
        }
    }
}
