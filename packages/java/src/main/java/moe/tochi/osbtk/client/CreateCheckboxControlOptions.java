package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Checkbox Control` Expression Controls effect.
 */
public final class CreateCheckboxControlOptions {
    /**
     * Checkbox.
     */
    public final Boolean checkbox;

    private CreateCheckboxControlOptions(Builder builder) {
        this.checkbox = builder.checkbox;
    }

    /**
     * Creates options for `CreateCheckboxControlOptions` with positional values.
     */
    public CreateCheckboxControlOptions() {
        this.checkbox = null;
    }

    /**
     * Creates options for `CreateCheckboxControlOptions` with positional values.
     */
    public CreateCheckboxControlOptions(Boolean checkbox) {
        this.checkbox = checkbox;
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
     * Builder for {@link CreateCheckboxControlOptions}.
     */
    public static final class Builder {
        private Boolean checkbox;

        /**
         * Checkbox.
         */
        public Builder checkbox(Boolean value) {
            this.checkbox = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateCheckboxControlOptions build() {
            return new CreateCheckboxControlOptions(this);
        }
    }
}
