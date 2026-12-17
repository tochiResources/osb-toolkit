package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Return the stagger offset for an element index and step.
 */
public final class KeyframeStaggerOptions {
    /**
     * The stagger index.
     */
    public final Integer index;
    /**
     * The stagger step.
     */
    public final Double step;

    private KeyframeStaggerOptions(Builder builder) {
        this.index = builder.index;
        this.step = builder.step;
    }

    /**
     * Creates options for `KeyframeStaggerOptions` with positional values.
     */
    public KeyframeStaggerOptions(Integer index, Double step) {
        java.util.Objects.requireNonNull(index, "index");
        java.util.Objects.requireNonNull(step, "step");
        this.index = index;
        this.step = step;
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
     * Builder for {@link KeyframeStaggerOptions}.
     */
    public static final class Builder {
        private Integer index;
        private Double step;

        /**
         * The stagger index.
         */
        public Builder index(Integer value) {
            this.index = value;
            return this;
        }

        /**
         * The stagger step.
         */
        public Builder step(Double value) {
            this.step = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public KeyframeStaggerOptions build() {
            java.util.Objects.requireNonNull(index, "index");
            java.util.Objects.requireNonNull(step, "step");
            return new KeyframeStaggerOptions(this);
        }
    }
}
