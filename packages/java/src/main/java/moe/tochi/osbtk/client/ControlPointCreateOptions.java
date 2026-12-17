package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.SampleSet;
import java.util.List;
import java.util.Map;

/**
 * A `ControlPoint` create request.
 */
public final class ControlPointCreateOptions {
    /**
     * Beat duration in milliseconds.
     */
    public final Double beatDuration;
    /**
     * Beats per measure.
     */
    public final Integer beatPerMeasure;
    /**
     * The custom sample-set index.
     */
    public final Integer customSampleSet;
    /**
     * The osu! effect flags bitfield.
     */
    public final Integer effectFlags;
    /**
     * Whether kiai time is active.
     */
    public final Boolean isKiai;
    /**
     * Whether the first bar line is omitted.
     */
    public final Boolean omitFirstBarLine;
    /**
     * The sample set.
     */
    public final SampleSet sampleSet;
    /**
     * Slider velocity multiplier.
     */
    public final Double speedMultiplier;
    /**
     * The point's start time in milliseconds.
     */
    public final Double time;
    /**
     * Whether this is a red line.
     */
    public final Boolean timingChange;
    /**
     * The default sample volume.
     */
    public final Double volume;

    private ControlPointCreateOptions(Builder builder) {
        this.beatDuration = builder.beatDuration;
        this.beatPerMeasure = builder.beatPerMeasure;
        this.customSampleSet = builder.customSampleSet;
        this.effectFlags = builder.effectFlags;
        this.isKiai = builder.isKiai;
        this.omitFirstBarLine = builder.omitFirstBarLine;
        this.sampleSet = builder.sampleSet;
        this.speedMultiplier = builder.speedMultiplier;
        this.time = builder.time;
        this.timingChange = builder.timingChange;
        this.volume = builder.volume;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions() {
        this.beatDuration = null;
        this.beatPerMeasure = null;
        this.customSampleSet = null;
        this.effectFlags = null;
        this.isKiai = null;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = null;
        this.customSampleSet = null;
        this.effectFlags = null;
        this.isKiai = null;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = null;
        this.effectFlags = null;
        this.isKiai = null;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = null;
        this.isKiai = null;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = null;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = null;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = null;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = sampleSet;
        this.speedMultiplier = null;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = sampleSet;
        this.speedMultiplier = speedMultiplier;
        this.time = null;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = sampleSet;
        this.speedMultiplier = speedMultiplier;
        this.time = time;
        this.timingChange = null;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time, Boolean timingChange) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = sampleSet;
        this.speedMultiplier = speedMultiplier;
        this.time = time;
        this.timingChange = timingChange;
        this.volume = null;
    }

    /**
     * Creates options for `ControlPointCreateOptions` with positional values.
     */
    public ControlPointCreateOptions(Double beatDuration, Integer beatPerMeasure, Integer customSampleSet, Integer effectFlags, Boolean isKiai, Boolean omitFirstBarLine, SampleSet sampleSet, Double speedMultiplier, Double time, Boolean timingChange, Double volume) {
        this.beatDuration = beatDuration;
        this.beatPerMeasure = beatPerMeasure;
        this.customSampleSet = customSampleSet;
        this.effectFlags = effectFlags;
        this.isKiai = isKiai;
        this.omitFirstBarLine = omitFirstBarLine;
        this.sampleSet = sampleSet;
        this.speedMultiplier = speedMultiplier;
        this.time = time;
        this.timingChange = timingChange;
        this.volume = volume;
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
     * Builder for {@link ControlPointCreateOptions}.
     */
    public static final class Builder {
        private Double beatDuration;
        private Integer beatPerMeasure;
        private Integer customSampleSet;
        private Integer effectFlags;
        private Boolean isKiai;
        private Boolean omitFirstBarLine;
        private SampleSet sampleSet;
        private Double speedMultiplier;
        private Double time;
        private Boolean timingChange;
        private Double volume;

        /**
         * Beat duration in milliseconds.
         */
        public Builder beatDuration(Double value) {
            this.beatDuration = value;
            return this;
        }

        /**
         * Beats per measure.
         */
        public Builder beatPerMeasure(Integer value) {
            this.beatPerMeasure = value;
            return this;
        }

        /**
         * The custom sample-set index.
         */
        public Builder customSampleSet(Integer value) {
            this.customSampleSet = value;
            return this;
        }

        /**
         * The osu! effect flags bitfield.
         */
        public Builder effectFlags(Integer value) {
            this.effectFlags = value;
            return this;
        }

        /**
         * Whether kiai time is active.
         */
        public Builder isKiai(Boolean value) {
            this.isKiai = value;
            return this;
        }

        /**
         * Whether the first bar line is omitted.
         */
        public Builder omitFirstBarLine(Boolean value) {
            this.omitFirstBarLine = value;
            return this;
        }

        /**
         * The sample set.
         */
        public Builder sampleSet(SampleSet value) {
            this.sampleSet = value;
            return this;
        }

        /**
         * Slider velocity multiplier.
         */
        public Builder speedMultiplier(Double value) {
            this.speedMultiplier = value;
            return this;
        }

        /**
         * The point's start time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Whether this is a red line.
         */
        public Builder timingChange(Boolean value) {
            this.timingChange = value;
            return this;
        }

        /**
         * The default sample volume.
         */
        public Builder volume(Double value) {
            this.volume = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ControlPointCreateOptions build() {
            return new ControlPointCreateOptions(this);
        }
    }
}
