package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Bubbles` Simulation effect.
 */
public final class CreateBubblesOptions {
    /**
     * Bubble Amount [range 0..10000].
     */
    public final Double bubbleAmount;
    /**
     * Bubble Size [range 0..20].
     */
    public final Double bubbleSize;
    /**
     * Bubble Speed [range -10..10].
     */
    public final Double bubbleSpeed;
    /**
     * Reflection Type (0: Liquid, 1: Metal).
     */
    public final Long reflectionType;
    /**
     * Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).
     */
    public final Long shadingType;
    /**
     * Wobble Amplitude [range 0..500].
     */
    public final Double wobbleAmplitude;
    /**
     * Wobble Frequency [range 0..50].
     */
    public final Double wobbleFrequency;

    private CreateBubblesOptions(Builder builder) {
        this.bubbleAmount = builder.bubbleAmount;
        this.bubbleSize = builder.bubbleSize;
        this.bubbleSpeed = builder.bubbleSpeed;
        this.reflectionType = builder.reflectionType;
        this.shadingType = builder.shadingType;
        this.wobbleAmplitude = builder.wobbleAmplitude;
        this.wobbleFrequency = builder.wobbleFrequency;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions() {
        this.bubbleAmount = null;
        this.bubbleSize = null;
        this.bubbleSpeed = null;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = null;
        this.wobbleFrequency = null;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = null;
        this.bubbleSpeed = null;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = null;
        this.wobbleFrequency = null;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = null;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = null;
        this.wobbleFrequency = null;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = null;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = wobbleAmplitude;
        this.wobbleFrequency = null;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude, Double wobbleFrequency) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = null;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = wobbleAmplitude;
        this.wobbleFrequency = wobbleFrequency;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude, Double wobbleFrequency, Double bubbleSize) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = bubbleSize;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = null;
        this.shadingType = null;
        this.wobbleAmplitude = wobbleAmplitude;
        this.wobbleFrequency = wobbleFrequency;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude, Double wobbleFrequency, Double bubbleSize, Long reflectionType) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = bubbleSize;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = reflectionType;
        this.shadingType = null;
        this.wobbleAmplitude = wobbleAmplitude;
        this.wobbleFrequency = wobbleFrequency;
    }

    /**
     * Creates options for `CreateBubblesOptions` with positional values.
     */
    public CreateBubblesOptions(Double bubbleAmount, Double bubbleSpeed, Double wobbleAmplitude, Double wobbleFrequency, Double bubbleSize, Long reflectionType, Long shadingType) {
        this.bubbleAmount = bubbleAmount;
        this.bubbleSize = bubbleSize;
        this.bubbleSpeed = bubbleSpeed;
        this.reflectionType = reflectionType;
        this.shadingType = shadingType;
        this.wobbleAmplitude = wobbleAmplitude;
        this.wobbleFrequency = wobbleFrequency;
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
     * Builder for {@link CreateBubblesOptions}.
     */
    public static final class Builder {
        private Double bubbleAmount;
        private Double bubbleSize;
        private Double bubbleSpeed;
        private Long reflectionType;
        private Long shadingType;
        private Double wobbleAmplitude;
        private Double wobbleFrequency;

        /**
         * Bubble Amount [range 0..10000].
         */
        public Builder bubbleAmount(Double value) {
            this.bubbleAmount = value;
            return this;
        }

        /**
         * Bubble Size [range 0..20].
         */
        public Builder bubbleSize(Double value) {
            this.bubbleSize = value;
            return this;
        }

        /**
         * Bubble Speed [range -10..10].
         */
        public Builder bubbleSpeed(Double value) {
            this.bubbleSpeed = value;
            return this;
        }

        /**
         * Reflection Type (0: Liquid, 1: Metal).
         */
        public Builder reflectionType(Long value) {
            this.reflectionType = value;
            return this;
        }

        /**
         * Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards).
         */
        public Builder shadingType(Long value) {
            this.shadingType = value;
            return this;
        }

        /**
         * Wobble Amplitude [range 0..500].
         */
        public Builder wobbleAmplitude(Double value) {
            this.wobbleAmplitude = value;
            return this;
        }

        /**
         * Wobble Frequency [range 0..50].
         */
        public Builder wobbleFrequency(Double value) {
            this.wobbleFrequency = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBubblesOptions build() {
            return new CreateBubblesOptions(this);
        }
    }
}
