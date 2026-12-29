package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Vector Blur` Blur & Sharpen effect.
 */
public final class CreateVectorBlurOptions {
    /**
     * Amount [range 0..500].
     */
    public final Double amount;
    /**
     * Angle Offset.
     */
    public final Double angleOffset;
    /**
     * Map Softness [range 0..100].
     */
    public final Double mapSoftness;
    /**
     * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
     */
    public final Long property;
    /**
     * Ridge Smoothness [range 0..100].
     */
    public final Double ridgeSmoothness;
    /**
     * Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
     */
    public final Long type;
    /**
     * Vector Map.
     */
    public final Integer vectorMap;

    private CreateVectorBlurOptions(Builder builder) {
        this.amount = builder.amount;
        this.angleOffset = builder.angleOffset;
        this.mapSoftness = builder.mapSoftness;
        this.property = builder.property;
        this.ridgeSmoothness = builder.ridgeSmoothness;
        this.type = builder.type;
        this.vectorMap = builder.vectorMap;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions() {
        this.amount = null;
        this.angleOffset = null;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = null;
        this.type = null;
        this.vectorMap = null;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type) {
        this.amount = null;
        this.angleOffset = null;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = null;
        this.type = type;
        this.vectorMap = null;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount) {
        this.amount = amount;
        this.angleOffset = null;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = null;
        this.type = type;
        this.vectorMap = null;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount, Double angleOffset) {
        this.amount = amount;
        this.angleOffset = angleOffset;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = null;
        this.type = type;
        this.vectorMap = null;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount, Double angleOffset, Double ridgeSmoothness) {
        this.amount = amount;
        this.angleOffset = angleOffset;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = ridgeSmoothness;
        this.type = type;
        this.vectorMap = null;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount, Double angleOffset, Double ridgeSmoothness, Integer vectorMap) {
        this.amount = amount;
        this.angleOffset = angleOffset;
        this.mapSoftness = null;
        this.property = null;
        this.ridgeSmoothness = ridgeSmoothness;
        this.type = type;
        this.vectorMap = vectorMap;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount, Double angleOffset, Double ridgeSmoothness, Integer vectorMap, Long property) {
        this.amount = amount;
        this.angleOffset = angleOffset;
        this.mapSoftness = null;
        this.property = property;
        this.ridgeSmoothness = ridgeSmoothness;
        this.type = type;
        this.vectorMap = vectorMap;
    }

    /**
     * Creates options for `CreateVectorBlurOptions` with positional values.
     */
    public CreateVectorBlurOptions(Long type, Double amount, Double angleOffset, Double ridgeSmoothness, Integer vectorMap, Long property, Double mapSoftness) {
        this.amount = amount;
        this.angleOffset = angleOffset;
        this.mapSoftness = mapSoftness;
        this.property = property;
        this.ridgeSmoothness = ridgeSmoothness;
        this.type = type;
        this.vectorMap = vectorMap;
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
     * Builder for {@link CreateVectorBlurOptions}.
     */
    public static final class Builder {
        private Double amount;
        private Double angleOffset;
        private Double mapSoftness;
        private Long property;
        private Double ridgeSmoothness;
        private Long type;
        private Integer vectorMap;

        /**
         * Amount [range 0..500].
         */
        public Builder amount(Double value) {
            this.amount = value;
            return this;
        }

        /**
         * Angle Offset.
         */
        public Builder angleOffset(Double value) {
            this.angleOffset = value;
            return this;
        }

        /**
         * Map Softness [range 0..100].
         */
        public Builder mapSoftness(Double value) {
            this.mapSoftness = value;
            return this;
        }

        /**
         * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
         */
        public Builder property(Long value) {
            this.property = value;
            return this;
        }

        /**
         * Ridge Smoothness [range 0..100].
         */
        public Builder ridgeSmoothness(Double value) {
            this.ridgeSmoothness = value;
            return this;
        }

        /**
         * Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading).
         */
        public Builder type(Long value) {
            this.type = value;
            return this;
        }

        /**
         * Vector Map.
         */
        public Builder vectorMap(Integer value) {
            this.vectorMap = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateVectorBlurOptions build() {
            return new CreateVectorBlurOptions(this);
        }
    }
}
