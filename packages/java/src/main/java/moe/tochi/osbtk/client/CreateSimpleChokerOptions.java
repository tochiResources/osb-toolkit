package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Simple Choker` Matte effect.
 */
public final class CreateSimpleChokerOptions {
    /**
     * Choke Matte [range -100..100].
     */
    public final Double chokeMatte;
    /**
     * View (0: Final Output, 1: Matte).
     */
    public final Long view;

    private CreateSimpleChokerOptions(Builder builder) {
        this.chokeMatte = builder.chokeMatte;
        this.view = builder.view;
    }

    /**
     * Creates options for `CreateSimpleChokerOptions` with positional values.
     */
    public CreateSimpleChokerOptions() {
        this.chokeMatte = null;
        this.view = null;
    }

    /**
     * Creates options for `CreateSimpleChokerOptions` with positional values.
     */
    public CreateSimpleChokerOptions(Long view) {
        this.chokeMatte = null;
        this.view = view;
    }

    /**
     * Creates options for `CreateSimpleChokerOptions` with positional values.
     */
    public CreateSimpleChokerOptions(Long view, Double chokeMatte) {
        this.chokeMatte = chokeMatte;
        this.view = view;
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
     * Builder for {@link CreateSimpleChokerOptions}.
     */
    public static final class Builder {
        private Double chokeMatte;
        private Long view;

        /**
         * Choke Matte [range -100..100].
         */
        public Builder chokeMatte(Double value) {
            this.chokeMatte = value;
            return this;
        }

        /**
         * View (0: Final Output, 1: Matte).
         */
        public Builder view(Long value) {
            this.view = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateSimpleChokerOptions build() {
            return new CreateSimpleChokerOptions(this);
        }
    }
}
