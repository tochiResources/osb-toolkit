package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Color4;
import java.util.List;
import java.util.Map;

/**
 * Request to create the `Glow` Stylize effect.
 */
public final class CreateGlowOptions {
    /**
     * A & B Midpoint [range 0..100].
     */
    public final Double abMidpoint;
    /**
     * Glow Based On (0: Alpha Channel, 1: Color Channels).
     */
    public final Long based;
    /**
     * Color A.
     */
    public final Color4 colorA;
    /**
     * Color B.
     */
    public final Color4 colorB;
    /**
     * Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
     */
    public final Long colorLooping;
    /**
     * Color Loops [range 1..127].
     */
    public final Double colorLoops;
    /**
     * Color Phase.
     */
    public final Double colorPhase;
    /**
     * Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
     */
    public final Long colors;
    /**
     * Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
     */
    public final Long glowDimensions;
    /**
     * Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
     */
    public final Long glowOperation;
    /**
     * Glow Intensity [range 0..255].
     */
    public final Double intensity;
    /**
     * Composite Original (0: On Top, 1: Behind, 2: None).
     */
    public final Long operation;
    /**
     * Glow Radius [range 0..1000].
     */
    public final Double radius;
    /**
     * Glow Threshold [range 0..100].
     */
    public final Double threshold;

    private CreateGlowOptions(Builder builder) {
        this.abMidpoint = builder.abMidpoint;
        this.based = builder.based;
        this.colorA = builder.colorA;
        this.colorB = builder.colorB;
        this.colorLooping = builder.colorLooping;
        this.colorLoops = builder.colorLoops;
        this.colorPhase = builder.colorPhase;
        this.colors = builder.colors;
        this.glowDimensions = builder.glowDimensions;
        this.glowOperation = builder.glowOperation;
        this.intensity = builder.intensity;
        this.operation = builder.operation;
        this.radius = builder.radius;
        this.threshold = builder.threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions() {
        this.abMidpoint = null;
        this.based = null;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = null;
        this.operation = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = null;
        this.operation = null;
        this.radius = null;
        this.threshold = null;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = null;
        this.operation = null;
        this.radius = null;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = null;
        this.operation = null;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = intensity;
        this.operation = null;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = null;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = null;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = null;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = colorLooping;
        this.colorLoops = null;
        this.colorPhase = null;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = null;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase) {
        this.abMidpoint = null;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = colorPhase;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase, Double abMidpoint) {
        this.abMidpoint = abMidpoint;
        this.based = based;
        this.colorA = null;
        this.colorB = null;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = colorPhase;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase, Double abMidpoint, Color4 colorA) {
        this.abMidpoint = abMidpoint;
        this.based = based;
        this.colorA = colorA;
        this.colorB = null;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = colorPhase;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase, Double abMidpoint, Color4 colorA, Color4 colorB) {
        this.abMidpoint = abMidpoint;
        this.based = based;
        this.colorA = colorA;
        this.colorB = colorB;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = colorPhase;
        this.colors = colors;
        this.glowDimensions = null;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
    }

    /**
     * Creates options for `CreateGlowOptions` with positional values.
     */
    public CreateGlowOptions(Long based, Double threshold, Double radius, Double intensity, Long operation, Long glowOperation, Long colors, Long colorLooping, Double colorLoops, Double colorPhase, Double abMidpoint, Color4 colorA, Color4 colorB, Long glowDimensions) {
        this.abMidpoint = abMidpoint;
        this.based = based;
        this.colorA = colorA;
        this.colorB = colorB;
        this.colorLooping = colorLooping;
        this.colorLoops = colorLoops;
        this.colorPhase = colorPhase;
        this.colors = colors;
        this.glowDimensions = glowDimensions;
        this.glowOperation = glowOperation;
        this.intensity = intensity;
        this.operation = operation;
        this.radius = radius;
        this.threshold = threshold;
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
     * Builder for {@link CreateGlowOptions}.
     */
    public static final class Builder {
        private Double abMidpoint;
        private Long based;
        private Color4 colorA;
        private Color4 colorB;
        private Long colorLooping;
        private Double colorLoops;
        private Double colorPhase;
        private Long colors;
        private Long glowDimensions;
        private Long glowOperation;
        private Double intensity;
        private Long operation;
        private Double radius;
        private Double threshold;

        /**
         * A & B Midpoint [range 0..100].
         */
        public Builder abMidpoint(Double value) {
            this.abMidpoint = value;
            return this;
        }

        /**
         * Glow Based On (0: Alpha Channel, 1: Color Channels).
         */
        public Builder based(Long value) {
            this.based = value;
            return this;
        }

        /**
         * Color A.
         */
        public Builder colorA(Color4 value) {
            this.colorA = value;
            return this;
        }

        /**
         * Color B.
         */
        public Builder colorB(Color4 value) {
            this.colorB = value;
            return this;
        }

        /**
         * Color Looping (0: Sawtooth A>B, 1: Sawtooth B>A, 2: Triangle A>B>A, 3: Triangle B>A>B).
         */
        public Builder colorLooping(Long value) {
            this.colorLooping = value;
            return this;
        }

        /**
         * Color Loops [range 1..127].
         */
        public Builder colorLoops(Double value) {
            this.colorLoops = value;
            return this;
        }

        /**
         * Color Phase.
         */
        public Builder colorPhase(Double value) {
            this.colorPhase = value;
            return this;
        }

        /**
         * Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).
         */
        public Builder colors(Long value) {
            this.colors = value;
            return this;
        }

        /**
         * Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).
         */
        public Builder glowDimensions(Long value) {
            this.glowDimensions = value;
            return this;
        }

        /**
         * Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity).
         */
        public Builder glowOperation(Long value) {
            this.glowOperation = value;
            return this;
        }

        /**
         * Glow Intensity [range 0..255].
         */
        public Builder intensity(Double value) {
            this.intensity = value;
            return this;
        }

        /**
         * Composite Original (0: On Top, 1: Behind, 2: None).
         */
        public Builder operation(Long value) {
            this.operation = value;
            return this;
        }

        /**
         * Glow Radius [range 0..1000].
         */
        public Builder radius(Double value) {
            this.radius = value;
            return this;
        }

        /**
         * Glow Threshold [range 0..100].
         */
        public Builder threshold(Double value) {
            this.threshold = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateGlowOptions build() {
            return new CreateGlowOptions(this);
        }
    }
}
