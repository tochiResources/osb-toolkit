package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Lens Flare` Generate effect.
 */
public final class CreateLensFlareOptions {
    /**
     * Blend With Original [range 0..100].
     */
    public final Double blendWithOriginal;
    /**
     * Flare Brightness [range 0..300].
     */
    public final Double flareBrightness;
    /**
     * Flare Center.
     */
    public final Vector2 flareCenter;
    /**
     * Flare Color.
     */
    public final Color4 flareColor;
    /**
     * Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
     */
    public final Long lensType;
    /**
     * Spike Color.
     */
    public final Color4 spikeColor;
    /**
     * Spike Length [range 0..400].
     */
    public final Double spikeLength;
    /**
     * Spike Rotation.
     */
    public final Double spikeRotation;

    private CreateLensFlareOptions(Builder builder) {
        this.blendWithOriginal = builder.blendWithOriginal;
        this.flareBrightness = builder.flareBrightness;
        this.flareCenter = builder.flareCenter;
        this.flareColor = builder.flareColor;
        this.lensType = builder.lensType;
        this.spikeColor = builder.spikeColor;
        this.spikeLength = builder.spikeLength;
        this.spikeRotation = builder.spikeRotation;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions() {
        this.blendWithOriginal = null;
        this.flareBrightness = null;
        this.flareCenter = null;
        this.flareColor = null;
        this.lensType = null;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = null;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter) {
        this.blendWithOriginal = null;
        this.flareBrightness = null;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = null;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = null;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness) {
        this.blendWithOriginal = null;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = null;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = null;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType) {
        this.blendWithOriginal = null;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = lensType;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = null;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal) {
        this.blendWithOriginal = blendWithOriginal;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = lensType;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = null;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal, Double spikeRotation) {
        this.blendWithOriginal = blendWithOriginal;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = lensType;
        this.spikeColor = null;
        this.spikeLength = null;
        this.spikeRotation = spikeRotation;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal, Double spikeRotation, Double spikeLength) {
        this.blendWithOriginal = blendWithOriginal;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = null;
        this.lensType = lensType;
        this.spikeColor = null;
        this.spikeLength = spikeLength;
        this.spikeRotation = spikeRotation;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal, Double spikeRotation, Double spikeLength, Color4 flareColor) {
        this.blendWithOriginal = blendWithOriginal;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = flareColor;
        this.lensType = lensType;
        this.spikeColor = null;
        this.spikeLength = spikeLength;
        this.spikeRotation = spikeRotation;
    }

    /**
     * Creates options for `CreateLensFlareOptions` with positional values.
     */
    public CreateLensFlareOptions(Vector2 flareCenter, Double flareBrightness, Long lensType, Double blendWithOriginal, Double spikeRotation, Double spikeLength, Color4 flareColor, Color4 spikeColor) {
        this.blendWithOriginal = blendWithOriginal;
        this.flareBrightness = flareBrightness;
        this.flareCenter = flareCenter;
        this.flareColor = flareColor;
        this.lensType = lensType;
        this.spikeColor = spikeColor;
        this.spikeLength = spikeLength;
        this.spikeRotation = spikeRotation;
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
     * Builder for {@link CreateLensFlareOptions}.
     */
    public static final class Builder {
        private Double blendWithOriginal;
        private Double flareBrightness;
        private Vector2 flareCenter;
        private Color4 flareColor;
        private Long lensType;
        private Color4 spikeColor;
        private Double spikeLength;
        private Double spikeRotation;

        /**
         * Blend With Original [range 0..100].
         */
        public Builder blendWithOriginal(Double value) {
            this.blendWithOriginal = value;
            return this;
        }

        /**
         * Flare Brightness [range 0..300].
         */
        public Builder flareBrightness(Double value) {
            this.flareBrightness = value;
            return this;
        }

        /**
         * Flare Center.
         */
        public Builder flareCenter(Vector2 value) {
            this.flareCenter = value;
            return this;
        }

        /**
         * Flare Color.
         */
        public Builder flareColor(Color4 value) {
            this.flareColor = value;
            return this;
        }

        /**
         * Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
         */
        public Builder lensType(Long value) {
            this.lensType = value;
            return this;
        }

        /**
         * Spike Color.
         */
        public Builder spikeColor(Color4 value) {
            this.spikeColor = value;
            return this;
        }

        /**
         * Spike Length [range 0..400].
         */
        public Builder spikeLength(Double value) {
            this.spikeLength = value;
            return this;
        }

        /**
         * Spike Rotation.
         */
        public Builder spikeRotation(Double value) {
            this.spikeRotation = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateLensFlareOptions build() {
            return new CreateLensFlareOptions(this);
        }
    }
}
