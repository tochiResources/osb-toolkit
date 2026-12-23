package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Vector2;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Palette Map` Stylize effect.
 */
public final class CreatePaletteMapOptions {
    /**
     * Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).
     */
    public final Long colorLoop;
    /**
     * Flow Layer.
     */
    public final Integer flowLayer;
    /**
     * Phase.
     */
    public final Double phase;
    /**
     * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
     */
    public final Long property;
    /**
     * Sample A.
     */
    public final Vector2 sampleA;
    /**
     * Sample B.
     */
    public final Vector2 sampleB;
    /**
     * Smoothness [range 0..200].
     */
    public final Double smoothness;

    private CreatePaletteMapOptions(Builder builder) {
        this.colorLoop = builder.colorLoop;
        this.flowLayer = builder.flowLayer;
        this.phase = builder.phase;
        this.property = builder.property;
        this.sampleA = builder.sampleA;
        this.sampleB = builder.sampleB;
        this.smoothness = builder.smoothness;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions() {
        this.colorLoop = null;
        this.flowLayer = null;
        this.phase = null;
        this.property = null;
        this.sampleA = null;
        this.sampleB = null;
        this.smoothness = null;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = null;
        this.property = null;
        this.sampleA = null;
        this.sampleB = null;
        this.smoothness = null;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = null;
        this.property = property;
        this.sampleA = null;
        this.sampleB = null;
        this.smoothness = null;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property, Double smoothness) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = null;
        this.property = property;
        this.sampleA = null;
        this.sampleB = null;
        this.smoothness = smoothness;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property, Double smoothness, Vector2 sampleA) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = null;
        this.property = property;
        this.sampleA = sampleA;
        this.sampleB = null;
        this.smoothness = smoothness;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property, Double smoothness, Vector2 sampleA, Vector2 sampleB) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = null;
        this.property = property;
        this.sampleA = sampleA;
        this.sampleB = sampleB;
        this.smoothness = smoothness;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property, Double smoothness, Vector2 sampleA, Vector2 sampleB, Double phase) {
        this.colorLoop = null;
        this.flowLayer = flowLayer;
        this.phase = phase;
        this.property = property;
        this.sampleA = sampleA;
        this.sampleB = sampleB;
        this.smoothness = smoothness;
    }

    /**
     * Creates options for `CreatePaletteMapOptions` with positional values.
     */
    public CreatePaletteMapOptions(Integer flowLayer, Long property, Double smoothness, Vector2 sampleA, Vector2 sampleB, Double phase, Long colorLoop) {
        this.colorLoop = colorLoop;
        this.flowLayer = flowLayer;
        this.phase = phase;
        this.property = property;
        this.sampleA = sampleA;
        this.sampleB = sampleB;
        this.smoothness = smoothness;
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
     * Builder for {@link CreatePaletteMapOptions}.
     */
    public static final class Builder {
        private Long colorLoop;
        private Integer flowLayer;
        private Double phase;
        private Long property;
        private Vector2 sampleA;
        private Vector2 sampleB;
        private Double smoothness;

        /**
         * Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).
         */
        public Builder colorLoop(Long value) {
            this.colorLoop = value;
            return this;
        }

        /**
         * Flow Layer.
         */
        public Builder flowLayer(Integer value) {
            this.flowLayer = value;
            return this;
        }

        /**
         * Phase.
         */
        public Builder phase(Double value) {
            this.phase = value;
            return this;
        }

        /**
         * Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation).
         */
        public Builder property(Long value) {
            this.property = value;
            return this;
        }

        /**
         * Sample A.
         */
        public Builder sampleA(Vector2 value) {
            this.sampleA = value;
            return this;
        }

        /**
         * Sample B.
         */
        public Builder sampleB(Vector2 value) {
            this.sampleB = value;
            return this;
        }

        /**
         * Smoothness [range 0..200].
         */
        public Builder smoothness(Double value) {
            this.smoothness = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreatePaletteMapOptions build() {
            return new CreatePaletteMapOptions(this);
        }
    }
}
