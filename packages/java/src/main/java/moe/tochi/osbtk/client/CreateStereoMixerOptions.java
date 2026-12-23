package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Stereo Mixer` Audio effect.
 */
public final class CreateStereoMixerOptions {
    /**
     * Invert Phase.
     */
    public final Boolean invertPhase;
    /**
     * Left Level [range 0..400].
     */
    public final Double leftLevel;
    /**
     * Left Pan [range -100..100].
     */
    public final Double leftPan;
    /**
     * Right Level [range 0..400].
     */
    public final Double rightLevel;
    /**
     * Right Pan [range -100..100].
     */
    public final Double rightPan;

    private CreateStereoMixerOptions(Builder builder) {
        this.invertPhase = builder.invertPhase;
        this.leftLevel = builder.leftLevel;
        this.leftPan = builder.leftPan;
        this.rightLevel = builder.rightLevel;
        this.rightPan = builder.rightPan;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions() {
        this.invertPhase = null;
        this.leftLevel = null;
        this.leftPan = null;
        this.rightLevel = null;
        this.rightPan = null;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions(Double leftLevel) {
        this.invertPhase = null;
        this.leftLevel = leftLevel;
        this.leftPan = null;
        this.rightLevel = null;
        this.rightPan = null;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions(Double leftLevel, Double rightLevel) {
        this.invertPhase = null;
        this.leftLevel = leftLevel;
        this.leftPan = null;
        this.rightLevel = rightLevel;
        this.rightPan = null;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions(Double leftLevel, Double rightLevel, Double leftPan) {
        this.invertPhase = null;
        this.leftLevel = leftLevel;
        this.leftPan = leftPan;
        this.rightLevel = rightLevel;
        this.rightPan = null;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions(Double leftLevel, Double rightLevel, Double leftPan, Double rightPan) {
        this.invertPhase = null;
        this.leftLevel = leftLevel;
        this.leftPan = leftPan;
        this.rightLevel = rightLevel;
        this.rightPan = rightPan;
    }

    /**
     * Creates options for `CreateStereoMixerOptions` with positional values.
     */
    public CreateStereoMixerOptions(Double leftLevel, Double rightLevel, Double leftPan, Double rightPan, Boolean invertPhase) {
        this.invertPhase = invertPhase;
        this.leftLevel = leftLevel;
        this.leftPan = leftPan;
        this.rightLevel = rightLevel;
        this.rightPan = rightPan;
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
     * Builder for {@link CreateStereoMixerOptions}.
     */
    public static final class Builder {
        private Boolean invertPhase;
        private Double leftLevel;
        private Double leftPan;
        private Double rightLevel;
        private Double rightPan;

        /**
         * Invert Phase.
         */
        public Builder invertPhase(Boolean value) {
            this.invertPhase = value;
            return this;
        }

        /**
         * Left Level [range 0..400].
         */
        public Builder leftLevel(Double value) {
            this.leftLevel = value;
            return this;
        }

        /**
         * Left Pan [range -100..100].
         */
        public Builder leftPan(Double value) {
            this.leftPan = value;
            return this;
        }

        /**
         * Right Level [range 0..400].
         */
        public Builder rightLevel(Double value) {
            this.rightLevel = value;
            return this;
        }

        /**
         * Right Pan [range -100..100].
         */
        public Builder rightPan(Double value) {
            this.rightPan = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateStereoMixerOptions build() {
            return new CreateStereoMixerOptions(this);
        }
    }
}
