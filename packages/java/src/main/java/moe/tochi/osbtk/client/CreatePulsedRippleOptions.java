package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Pulsed Ripple` Distort effect.
 */
public final class CreatePulsedRippleOptions {
    /**
     * Amplitude [range -1000..1000].
     */
    public final Double amplitude;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Pulse Level (animate) [range -1000..1000].
     */
    public final Double pulseLevel;
    /**
     * Render Bump As Well.
     */
    public final Boolean renderBump;
    /**
     * Time Span (sec) [range 0.01..100].
     */
    public final Double timeSpan;

    private CreatePulsedRippleOptions(Builder builder) {
        this.amplitude = builder.amplitude;
        this.center = builder.center;
        this.pulseLevel = builder.pulseLevel;
        this.renderBump = builder.renderBump;
        this.timeSpan = builder.timeSpan;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions() {
        this.amplitude = null;
        this.center = null;
        this.pulseLevel = null;
        this.renderBump = null;
        this.timeSpan = null;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions(Vector2 center) {
        this.amplitude = null;
        this.center = center;
        this.pulseLevel = null;
        this.renderBump = null;
        this.timeSpan = null;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions(Vector2 center, Double pulseLevel) {
        this.amplitude = null;
        this.center = center;
        this.pulseLevel = pulseLevel;
        this.renderBump = null;
        this.timeSpan = null;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions(Vector2 center, Double pulseLevel, Double timeSpan) {
        this.amplitude = null;
        this.center = center;
        this.pulseLevel = pulseLevel;
        this.renderBump = null;
        this.timeSpan = timeSpan;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions(Vector2 center, Double pulseLevel, Double timeSpan, Double amplitude) {
        this.amplitude = amplitude;
        this.center = center;
        this.pulseLevel = pulseLevel;
        this.renderBump = null;
        this.timeSpan = timeSpan;
    }

    /**
     * Creates options for `CreatePulsedRippleOptions` with positional values.
     */
    public CreatePulsedRippleOptions(Vector2 center, Double pulseLevel, Double timeSpan, Double amplitude, Boolean renderBump) {
        this.amplitude = amplitude;
        this.center = center;
        this.pulseLevel = pulseLevel;
        this.renderBump = renderBump;
        this.timeSpan = timeSpan;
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
     * Builder for {@link CreatePulsedRippleOptions}.
     */
    public static final class Builder {
        private Double amplitude;
        private Vector2 center;
        private Double pulseLevel;
        private Boolean renderBump;
        private Double timeSpan;

        /**
         * Amplitude [range -1000..1000].
         */
        public Builder amplitude(Double value) {
            this.amplitude = value;
            return this;
        }

        /**
         * Center.
         */
        public Builder center(Vector2 value) {
            this.center = value;
            return this;
        }

        /**
         * Pulse Level (animate) [range -1000..1000].
         */
        public Builder pulseLevel(Double value) {
            this.pulseLevel = value;
            return this;
        }

        /**
         * Render Bump As Well.
         */
        public Builder renderBump(Boolean value) {
            this.renderBump = value;
            return this;
        }

        /**
         * Time Span (sec) [range 0.01..100].
         */
        public Builder timeSpan(Double value) {
            this.timeSpan = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePulsedRippleOptions build() {
            return new CreatePulsedRippleOptions(this);
        }
    }
}
