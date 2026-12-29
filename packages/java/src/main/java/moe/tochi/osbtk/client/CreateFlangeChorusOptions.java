package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Flange & Chorus` Audio effect.
 */
public final class CreateFlangeChorusOptions {
    /**
     * Dry Out [range 0..100].
     */
    public final Double dryOut;
    /**
     * Invert Phase.
     */
    public final Boolean invertPhase;
    /**
     * Modulation Depth [range 0..100].
     */
    public final Double modulationDepth;
    /**
     * Modulation Rate [range 0..10].
     */
    public final Double modulationRate;
    /**
     * Stereo Voices.
     */
    public final Boolean stereoVoices;
    /**
     * Voice Phase Change.
     */
    public final Double voicePhaseChange;
    /**
     * Voices [range 1..8].
     */
    public final Double voices;
    /**
     * Voice Separation Time (ms) [range 0..100].
     */
    public final Double voiceSeparationTime;
    /**
     * Wet Out [range 0..100].
     */
    public final Double wetOut;

    private CreateFlangeChorusOptions(Builder builder) {
        this.dryOut = builder.dryOut;
        this.invertPhase = builder.invertPhase;
        this.modulationDepth = builder.modulationDepth;
        this.modulationRate = builder.modulationRate;
        this.stereoVoices = builder.stereoVoices;
        this.voicePhaseChange = builder.voicePhaseChange;
        this.voices = builder.voices;
        this.voiceSeparationTime = builder.voiceSeparationTime;
        this.wetOut = builder.wetOut;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions() {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = null;
        this.modulationRate = null;
        this.stereoVoices = null;
        this.voicePhaseChange = null;
        this.voices = null;
        this.voiceSeparationTime = null;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime) {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = null;
        this.modulationRate = null;
        this.stereoVoices = null;
        this.voicePhaseChange = null;
        this.voices = null;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices) {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = null;
        this.modulationRate = null;
        this.stereoVoices = null;
        this.voicePhaseChange = null;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate) {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = null;
        this.modulationRate = modulationRate;
        this.stereoVoices = null;
        this.voicePhaseChange = null;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth) {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = null;
        this.voicePhaseChange = null;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange) {
        this.dryOut = null;
        this.invertPhase = null;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = null;
        this.voicePhaseChange = voicePhaseChange;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange, Boolean invertPhase) {
        this.dryOut = null;
        this.invertPhase = invertPhase;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = null;
        this.voicePhaseChange = voicePhaseChange;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange, Boolean invertPhase, Boolean stereoVoices) {
        this.dryOut = null;
        this.invertPhase = invertPhase;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = stereoVoices;
        this.voicePhaseChange = voicePhaseChange;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange, Boolean invertPhase, Boolean stereoVoices, Double dryOut) {
        this.dryOut = dryOut;
        this.invertPhase = invertPhase;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = stereoVoices;
        this.voicePhaseChange = voicePhaseChange;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
        this.wetOut = null;
    }

    /**
     * Creates options for `CreateFlangeChorusOptions` with positional values.
     */
    public CreateFlangeChorusOptions(Double voiceSeparationTime, Double voices, Double modulationRate, Double modulationDepth, Double voicePhaseChange, Boolean invertPhase, Boolean stereoVoices, Double dryOut, Double wetOut) {
        this.dryOut = dryOut;
        this.invertPhase = invertPhase;
        this.modulationDepth = modulationDepth;
        this.modulationRate = modulationRate;
        this.stereoVoices = stereoVoices;
        this.voicePhaseChange = voicePhaseChange;
        this.voices = voices;
        this.voiceSeparationTime = voiceSeparationTime;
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
     * Builder for {@link CreateFlangeChorusOptions}.
     */
    public static final class Builder {
        private Double dryOut;
        private Boolean invertPhase;
        private Double modulationDepth;
        private Double modulationRate;
        private Boolean stereoVoices;
        private Double voicePhaseChange;
        private Double voices;
        private Double voiceSeparationTime;
        private Double wetOut;

        /**
         * Dry Out [range 0..100].
         */
        public Builder dryOut(Double value) {
            this.dryOut = value;
            return this;
        }

        /**
         * Invert Phase.
         */
        public Builder invertPhase(Boolean value) {
            this.invertPhase = value;
            return this;
        }

        /**
         * Modulation Depth [range 0..100].
         */
        public Builder modulationDepth(Double value) {
            this.modulationDepth = value;
            return this;
        }

        /**
         * Modulation Rate [range 0..10].
         */
        public Builder modulationRate(Double value) {
            this.modulationRate = value;
            return this;
        }

        /**
         * Stereo Voices.
         */
        public Builder stereoVoices(Boolean value) {
            this.stereoVoices = value;
            return this;
        }

        /**
         * Voice Phase Change.
         */
        public Builder voicePhaseChange(Double value) {
            this.voicePhaseChange = value;
            return this;
        }

        /**
         * Voices [range 1..8].
         */
        public Builder voices(Double value) {
            this.voices = value;
            return this;
        }

        /**
         * Voice Separation Time (ms) [range 0..100].
         */
        public Builder voiceSeparationTime(Double value) {
            this.voiceSeparationTime = value;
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
        public CreateFlangeChorusOptions build() {
            return new CreateFlangeChorusOptions(this);
        }
    }
}
