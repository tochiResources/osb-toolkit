package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Reverb` Audio effect.
 */
public final class CreateReverbOptions {
    /**
     * Brightness [range 0..100].
     */
    public final Double brightness;
    /**
     * Decay [range 0..100].
     */
    public final Double decay;
    /**
     * Diffusion [range 0..100].
     */
    public final Double diffusion;
    /**
     * Dry Out [range 0..100].
     */
    public final Double dryOut;
    /**
     * Reverb Time (milliseconds) [range 1..5000].
     */
    public final Double reverbTime;
    /**
     * Wet Out [range 0..100].
     */
    public final Double wetOut;

    private CreateReverbOptions(Builder builder) {
        this.brightness = builder.brightness;
        this.decay = builder.decay;
        this.diffusion = builder.diffusion;
        this.dryOut = builder.dryOut;
        this.reverbTime = builder.reverbTime;
        this.wetOut = builder.wetOut;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions() {
        this.brightness = null;
        this.decay = null;
        this.diffusion = null;
        this.dryOut = null;
        this.reverbTime = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime) {
        this.brightness = null;
        this.decay = null;
        this.diffusion = null;
        this.dryOut = null;
        this.reverbTime = reverbTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime, Double diffusion) {
        this.brightness = null;
        this.decay = null;
        this.diffusion = diffusion;
        this.dryOut = null;
        this.reverbTime = reverbTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime, Double diffusion, Double decay) {
        this.brightness = null;
        this.decay = decay;
        this.diffusion = diffusion;
        this.dryOut = null;
        this.reverbTime = reverbTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime, Double diffusion, Double decay, Double brightness) {
        this.brightness = brightness;
        this.decay = decay;
        this.diffusion = diffusion;
        this.dryOut = null;
        this.reverbTime = reverbTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime, Double diffusion, Double decay, Double brightness, Double dryOut) {
        this.brightness = brightness;
        this.decay = decay;
        this.diffusion = diffusion;
        this.dryOut = dryOut;
        this.reverbTime = reverbTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateReverbOptions` with positional values.
     */
    public CreateReverbOptions(Double reverbTime, Double diffusion, Double decay, Double brightness, Double dryOut, Double wetOut) {
        this.brightness = brightness;
        this.decay = decay;
        this.diffusion = diffusion;
        this.dryOut = dryOut;
        this.reverbTime = reverbTime;
        this.wetOut = wetOut;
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
     * Builder for {@link CreateReverbOptions}.
     */
    public static final class Builder {
        private Double brightness;
        private Double decay;
        private Double diffusion;
        private Double dryOut;
        private Double reverbTime;
        private Double wetOut;

        /**
         * Brightness [range 0..100].
         */
        public Builder brightness(Double value) {
            this.brightness = value;
            return this;
        }

        /**
         * Decay [range 0..100].
         */
        public Builder decay(Double value) {
            this.decay = value;
            return this;
        }

        /**
         * Diffusion [range 0..100].
         */
        public Builder diffusion(Double value) {
            this.diffusion = value;
            return this;
        }

        /**
         * Dry Out [range 0..100].
         */
        public Builder dryOut(Double value) {
            this.dryOut = value;
            return this;
        }

        /**
         * Reverb Time (milliseconds) [range 1..5000].
         */
        public Builder reverbTime(Double value) {
            this.reverbTime = value;
            return this;
        }

        /**
         * Wet Out [range 0..100].
         */
        public Builder wetOut(Double value) {
            this.wetOut = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateReverbOptions build() {
            return new CreateReverbOptions(this);
        }
    }
}
