package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.OsbEasing;
import java.util.List;
import java.util.Map;

/**
 * An FFT request against the runtime's loaded audio.
 */
public final class GetFftOptions {
    /**
     * A normalization cut-off fraction in `0..=1`.
     */
    public final Double cutoff;
    /**
     * The easing applied across the bins.
     */
    public final OsbEasing easing;
    /**
     * Number of raw FFT floating-point values (default 1024).
     */
    public final Integer floatingPointValues;
    /**
     * A frequency cut-off in hertz (enables advanced spectrum sampling).
     */
    public final Double frequencyCutoff;
    /**
     * Output length multiplier (source default 10 for advanced sampling).
     */
    public final Integer lengthMultiplier;
    /**
     * Number of frequency bins.
     */
    public final Integer magnitudes;
    /**
     * Optional audio path (relative to the mapset root) to sample instead of
     * the loaded audio.
     */
    public final String path;
    /**
     * Whether to duplicate each bin into separate channel values.
     */
    public final Boolean splitChannels;
    /**
     * Spectrum stretch factor (1.0 by default).
     */
    public final Double stretch;
    /**
     * Sample time in milliseconds.
     */
    public final Double time;

    private GetFftOptions(Builder builder) {
        this.cutoff = builder.cutoff;
        this.easing = builder.easing;
        this.floatingPointValues = builder.floatingPointValues;
        this.frequencyCutoff = builder.frequencyCutoff;
        this.lengthMultiplier = builder.lengthMultiplier;
        this.magnitudes = builder.magnitudes;
        this.path = builder.path;
        this.splitChannels = builder.splitChannels;
        this.stretch = builder.stretch;
        this.time = builder.time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = null;
        this.easing = null;
        this.floatingPointValues = null;
        this.frequencyCutoff = null;
        this.lengthMultiplier = null;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = null;
        this.floatingPointValues = null;
        this.frequencyCutoff = null;
        this.lengthMultiplier = null;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = null;
        this.frequencyCutoff = null;
        this.lengthMultiplier = null;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = null;
        this.lengthMultiplier = null;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = frequencyCutoff;
        this.lengthMultiplier = null;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = frequencyCutoff;
        this.lengthMultiplier = lengthMultiplier;
        this.magnitudes = magnitudes;
        this.path = null;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = frequencyCutoff;
        this.lengthMultiplier = lengthMultiplier;
        this.magnitudes = magnitudes;
        this.path = path;
        this.splitChannels = null;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = frequencyCutoff;
        this.lengthMultiplier = lengthMultiplier;
        this.magnitudes = magnitudes;
        this.path = path;
        this.splitChannels = splitChannels;
        this.stretch = null;
        this.time = time;
    }

    /**
     * Creates options for `GetFftOptions` with positional values.
     */
    public GetFftOptions(Double time, Integer magnitudes, Double cutoff, OsbEasing easing, Integer floatingPointValues, Double frequencyCutoff, Integer lengthMultiplier, String path, Boolean splitChannels, Double stretch) {
        java.util.Objects.requireNonNull(time, "time");
        java.util.Objects.requireNonNull(magnitudes, "magnitudes");
        this.cutoff = cutoff;
        this.easing = easing;
        this.floatingPointValues = floatingPointValues;
        this.frequencyCutoff = frequencyCutoff;
        this.lengthMultiplier = lengthMultiplier;
        this.magnitudes = magnitudes;
        this.path = path;
        this.splitChannels = splitChannels;
        this.stretch = stretch;
        this.time = time;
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
     * Builder for {@link GetFftOptions}.
     */
    public static final class Builder {
        private Double cutoff;
        private OsbEasing easing;
        private Integer floatingPointValues;
        private Double frequencyCutoff;
        private Integer lengthMultiplier;
        private Integer magnitudes;
        private String path;
        private Boolean splitChannels;
        private Double stretch;
        private Double time;

        /**
         * A normalization cut-off fraction in `0..=1`.
         */
        public Builder cutoff(Double value) {
            this.cutoff = value;
            return this;
        }

        /**
         * The easing applied across the bins.
         */
        public Builder easing(OsbEasing value) {
            this.easing = value;
            return this;
        }

        /**
         * Number of raw FFT floating-point values (default 1024).
         */
        public Builder floatingPointValues(Integer value) {
            this.floatingPointValues = value;
            return this;
        }

        /**
         * A frequency cut-off in hertz (enables advanced spectrum sampling).
         */
        public Builder frequencyCutoff(Double value) {
            this.frequencyCutoff = value;
            return this;
        }

        /**
         * Output length multiplier (source default 10 for advanced sampling).
         */
        public Builder lengthMultiplier(Integer value) {
            this.lengthMultiplier = value;
            return this;
        }

        /**
         * Number of frequency bins.
         */
        public Builder magnitudes(Integer value) {
            this.magnitudes = value;
            return this;
        }

        /**
         * Optional audio path (relative to the mapset root) to sample instead of
         * the loaded audio.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Whether to duplicate each bin into separate channel values.
         */
        public Builder splitChannels(Boolean value) {
            this.splitChannels = value;
            return this;
        }

        /**
         * Spectrum stretch factor (1.0 by default).
         */
        public Builder stretch(Double value) {
            this.stretch = value;
            return this;
        }

        /**
         * Sample time in milliseconds.
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GetFftOptions build() {
            java.util.Objects.requireNonNull(magnitudes, "magnitudes");
            java.util.Objects.requireNonNull(time, "time");
            return new GetFftOptions(this);
        }
    }
}
