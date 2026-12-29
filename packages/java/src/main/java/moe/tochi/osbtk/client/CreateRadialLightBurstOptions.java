package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Radial Light Burst` Generate effect.
 */
public final class CreateRadialLightBurstOptions {
    /**
     * Burst (0: Straight, 1: Fade, 2: Center).
     */
    public final Long burst;
    /**
     * Center.
     */
    public final Vector2 center;
    /**
     * Color.
     */
    public final Color4 color;
    /**
     * Halo Alpha.
     */
    public final Boolean haloAlpha;
    /**
     * Intensity [range 0..600].
     */
    public final Double intensity;
    /**
     * Ray Length [range 0..100].
     */
    public final Double rayLength;
    /**
     * Set Color.
     */
    public final Boolean setColor;

    private CreateRadialLightBurstOptions(Builder builder) {
        this.burst = builder.burst;
        this.center = builder.center;
        this.color = builder.color;
        this.haloAlpha = builder.haloAlpha;
        this.intensity = builder.intensity;
        this.rayLength = builder.rayLength;
        this.setColor = builder.setColor;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions() {
        this.burst = null;
        this.center = null;
        this.color = null;
        this.haloAlpha = null;
        this.intensity = null;
        this.rayLength = null;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center) {
        this.burst = null;
        this.center = center;
        this.color = null;
        this.haloAlpha = null;
        this.intensity = null;
        this.rayLength = null;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity) {
        this.burst = null;
        this.center = center;
        this.color = null;
        this.haloAlpha = null;
        this.intensity = intensity;
        this.rayLength = null;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity, Double rayLength) {
        this.burst = null;
        this.center = center;
        this.color = null;
        this.haloAlpha = null;
        this.intensity = intensity;
        this.rayLength = rayLength;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity, Double rayLength, Long burst) {
        this.burst = burst;
        this.center = center;
        this.color = null;
        this.haloAlpha = null;
        this.intensity = intensity;
        this.rayLength = rayLength;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity, Double rayLength, Long burst, Boolean haloAlpha) {
        this.burst = burst;
        this.center = center;
        this.color = null;
        this.haloAlpha = haloAlpha;
        this.intensity = intensity;
        this.rayLength = rayLength;
        this.setColor = null;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity, Double rayLength, Long burst, Boolean haloAlpha, Boolean setColor) {
        this.burst = burst;
        this.center = center;
        this.color = null;
        this.haloAlpha = haloAlpha;
        this.intensity = intensity;
        this.rayLength = rayLength;
        this.setColor = setColor;
    }

    /**
     * Creates options for `CreateRadialLightBurstOptions` with positional values.
     */
    public CreateRadialLightBurstOptions(Vector2 center, Double intensity, Double rayLength, Long burst, Boolean haloAlpha, Boolean setColor, Color4 color) {
        this.burst = burst;
        this.center = center;
        this.color = color;
        this.haloAlpha = haloAlpha;
        this.intensity = intensity;
        this.rayLength = rayLength;
        this.setColor = setColor;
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
     * Builder for {@link CreateRadialLightBurstOptions}.
     */
    public static final class Builder {
        private Long burst;
        private Vector2 center;
        private Color4 color;
        private Boolean haloAlpha;
        private Double intensity;
        private Double rayLength;
        private Boolean setColor;

        /**
         * Burst (0: Straight, 1: Fade, 2: Center).
         */
        public Builder burst(Long value) {
            this.burst = value;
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
         * Color.
         */
        public Builder color(Color4 value) {
            this.color = value;
            return this;
        }

        /**
         * Halo Alpha.
         */
        public Builder haloAlpha(Boolean value) {
            this.haloAlpha = value;
            return this;
        }

        /**
         * Intensity [range 0..600].
         */
        public Builder intensity(Double value) {
            this.intensity = value;
            return this;
        }

        /**
         * Ray Length [range 0..100].
         */
        public Builder rayLength(Double value) {
            this.rayLength = value;
            return this;
        }

        /**
         * Set Color.
         */
        public Builder setColor(Boolean value) {
            this.setColor = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateRadialLightBurstOptions build() {
            return new CreateRadialLightBurstOptions(this);
        }
    }
}
