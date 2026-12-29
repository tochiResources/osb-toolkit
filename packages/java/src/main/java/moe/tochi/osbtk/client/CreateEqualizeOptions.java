package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Equalize` Color Correction effect.
 */
public final class CreateEqualizeOptions {
    /**
     * Amount to Equalize [range 0..100].
     */
    public final Double amount;
    /**
     * Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
     */
    public final Long style;

    private CreateEqualizeOptions(Builder builder) {
        this.amount = builder.amount;
        this.style = builder.style;
    }

    /**
     * Creates options for `CreateEqualizeOptions` with positional values.
     */
    public CreateEqualizeOptions() {
        this.amount = null;
        this.style = null;
    }

    /**
     * Creates options for `CreateEqualizeOptions` with positional values.
     */
    public CreateEqualizeOptions(Long style) {
        this.amount = null;
        this.style = style;
    }

    /**
     * Creates options for `CreateEqualizeOptions` with positional values.
     */
    public CreateEqualizeOptions(Long style, Double amount) {
        this.amount = amount;
        this.style = style;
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
     * Builder for {@link CreateEqualizeOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Long style;

        /**
         * Amount to Equalize [range 0..100].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
         */
        public Builder style(Long value) {
            this.style = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateEqualizeOptions build() {
            return new CreateEqualizeOptions(this);
        }
    }
}
