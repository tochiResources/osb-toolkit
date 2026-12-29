package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `PS Arbitrary Map` Color Correction effect.
 */
public final class CreatePSArbitraryMapOptions {
    /**
     * Apply Phase Map To Alpha.
     */
    public final Boolean applyPhaseMapToAlpha;
    /**
     * Phase [range -1000..1000].
     */
    public final Double phase;

    private CreatePSArbitraryMapOptions(Builder builder) {
        this.applyPhaseMapToAlpha = builder.applyPhaseMapToAlpha;
        this.phase = builder.phase;
    }

    /**
     * Creates options for `CreatePSArbitraryMapOptions` with positional values.
     */
    public CreatePSArbitraryMapOptions() {
        this.applyPhaseMapToAlpha = null;
        this.phase = null;
    }

    /**
     * Creates options for `CreatePSArbitraryMapOptions` with positional values.
     */
    public CreatePSArbitraryMapOptions(Double phase) {
        this.applyPhaseMapToAlpha = null;
        this.phase = phase;
    }

    /**
     * Creates options for `CreatePSArbitraryMapOptions` with positional values.
     */
    public CreatePSArbitraryMapOptions(Double phase, Boolean applyPhaseMapToAlpha) {
        this.applyPhaseMapToAlpha = applyPhaseMapToAlpha;
        this.phase = phase;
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
     * Builder for {@link CreatePSArbitraryMapOptions}.
     */
    public static final class Builder {
        private Boolean applyPhaseMapToAlpha;
        private Double phase;

        /**
         * Apply Phase Map To Alpha.
         */
        public Builder applyPhaseMapToAlpha(Boolean value) {
            this.applyPhaseMapToAlpha = value;
            return this;
        }

        /**
         * Phase [range -1000..1000].
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePSArbitraryMapOptions build() {
            return new CreatePSArbitraryMapOptions(this);
        }
    }
}
