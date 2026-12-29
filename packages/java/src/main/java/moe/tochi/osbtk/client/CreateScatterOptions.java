package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Scatter` Stylize effect.
 */
public final class CreateScatterOptions {
    /**
     * Scatter Amount [range 0..1000].
     */
    public final Double amount;
    /**
     * Grain (0: Both, 1: Horizontal, 2: Vertical).
     */
    public final Long grain;
    /**
     * Scatter Randomness.
     */
    public final Boolean randomizeEveryFrame;

    private CreateScatterOptions(Builder builder) {
        this.amount = builder.amount;
        this.grain = builder.grain;
        this.randomizeEveryFrame = builder.randomizeEveryFrame;
    }

    /**
     * Creates options for `CreateScatterOptions` with positional values.
     */
    public CreateScatterOptions() {
        this.amount = null;
        this.grain = null;
        this.randomizeEveryFrame = null;
    }

    /**
     * Creates options for `CreateScatterOptions` with positional values.
     */
    public CreateScatterOptions(Double amount) {
        this.amount = amount;
        this.grain = null;
        this.randomizeEveryFrame = null;
    }

    /**
     * Creates options for `CreateScatterOptions` with positional values.
     */
    public CreateScatterOptions(Double amount, Long grain) {
        this.amount = amount;
        this.grain = grain;
        this.randomizeEveryFrame = null;
    }

    /**
     * Creates options for `CreateScatterOptions` with positional values.
     */
    public CreateScatterOptions(Double amount, Long grain, Boolean randomizeEveryFrame) {
        this.amount = amount;
        this.grain = grain;
        this.randomizeEveryFrame = randomizeEveryFrame;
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
     * Builder for {@link CreateScatterOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Long grain;
        private Boolean randomizeEveryFrame;

        /**
         * Scatter Amount [range 0..1000].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Grain (0: Both, 1: Horizontal, 2: Vertical).
         */
        public Builder grain(Long value) {
            this.grain = value;
            return this;
        }

        /**
         * Scatter Randomness.
         */
        public Builder randomizeEveryFrame(Boolean value) {
            this.randomizeEveryFrame = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateScatterOptions build() {
            return new CreateScatterOptions(this);
        }
    }
}
