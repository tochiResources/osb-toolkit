package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Key Cleaner` Keying effect.
 */
public final class CreateKeyCleanerOptions {
    /**
     * Additional Edge Radius [range 0..100].
     */
    public final Double additionalEdgeRadius;
    /**
     * Alpha Contrast [range 100..500].
     */
    public final Double alphaContrast;
    /**
     * Reduce Chatter.
     */
    public final Boolean reduceChatter;
    /**
     * Strength [range 0..100].
     */
    public final Double strength;

    private CreateKeyCleanerOptions(Builder builder) {
        this.additionalEdgeRadius = builder.additionalEdgeRadius;
        this.alphaContrast = builder.alphaContrast;
        this.reduceChatter = builder.reduceChatter;
        this.strength = builder.strength;
    }

    /**
     * Creates options for `CreateKeyCleanerOptions` with positional values.
     */
    public CreateKeyCleanerOptions() {
        this.additionalEdgeRadius = null;
        this.alphaContrast = null;
        this.reduceChatter = null;
        this.strength = null;
    }

    /**
     * Creates options for `CreateKeyCleanerOptions` with positional values.
     */
    public CreateKeyCleanerOptions(Double additionalEdgeRadius) {
        this.additionalEdgeRadius = additionalEdgeRadius;
        this.alphaContrast = null;
        this.reduceChatter = null;
        this.strength = null;
    }

    /**
     * Creates options for `CreateKeyCleanerOptions` with positional values.
     */
    public CreateKeyCleanerOptions(Double additionalEdgeRadius, Boolean reduceChatter) {
        this.additionalEdgeRadius = additionalEdgeRadius;
        this.alphaContrast = null;
        this.reduceChatter = reduceChatter;
        this.strength = null;
    }

    /**
     * Creates options for `CreateKeyCleanerOptions` with positional values.
     */
    public CreateKeyCleanerOptions(Double additionalEdgeRadius, Boolean reduceChatter, Double alphaContrast) {
        this.additionalEdgeRadius = additionalEdgeRadius;
        this.alphaContrast = alphaContrast;
        this.reduceChatter = reduceChatter;
        this.strength = null;
    }

    /**
     * Creates options for `CreateKeyCleanerOptions` with positional values.
     */
    public CreateKeyCleanerOptions(Double additionalEdgeRadius, Boolean reduceChatter, Double alphaContrast, Double strength) {
        this.additionalEdgeRadius = additionalEdgeRadius;
        this.alphaContrast = alphaContrast;
        this.reduceChatter = reduceChatter;
        this.strength = strength;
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
     * Builder for {@link CreateKeyCleanerOptions}.
     */
    public static final class Builder {
        private Double additionalEdgeRadius;
        private Double alphaContrast;
        private Boolean reduceChatter;
        private Double strength;

        /**
         * Additional Edge Radius [range 0..100].
         */
        public Builder additionalEdgeRadius(Double value) {
            this.additionalEdgeRadius = value;
            return this;
        }

        /**
         * Alpha Contrast [range 100..500].
         */
        public Builder alphaContrast(Double value) {
            this.alphaContrast = value;
            return this;
        }

        /**
         * Reduce Chatter.
         */
        public Builder reduceChatter(Boolean value) {
            this.reduceChatter = value;
            return this;
        }

        /**
         * Strength [range 0..100].
         */
        public Builder strength(Double value) {
            this.strength = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateKeyCleanerOptions build() {
            return new CreateKeyCleanerOptions(this);
        }
    }
}
