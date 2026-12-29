package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * Request to create the `Block Reveal` Stylize effect.
 */
public final class CreateBlockRevealOptions {
    /**
     * Bilinear.
     */
    public final Boolean bilinear;
    /**
     * Completion [range 0..100].
     */
    public final Double completion;
    /**
     * Scanlines.
     */
    public final Boolean scanlines;
    /**
     * Scans [range 1..32].
     */
    public final Double scans;
    /**
     * Smoothing.
     */
    public final Boolean smoothing;
    /**
     * Start Cleared.
     */
    public final Boolean startCleared;

    private CreateBlockRevealOptions(Builder builder) {
        this.bilinear = builder.bilinear;
        this.completion = builder.completion;
        this.scanlines = builder.scanlines;
        this.scans = builder.scans;
        this.smoothing = builder.smoothing;
        this.startCleared = builder.startCleared;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions() {
        this.bilinear = null;
        this.completion = null;
        this.scanlines = null;
        this.scans = null;
        this.smoothing = null;
        this.startCleared = null;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion) {
        this.bilinear = null;
        this.completion = completion;
        this.scanlines = null;
        this.scans = null;
        this.smoothing = null;
        this.startCleared = null;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion, Double scans) {
        this.bilinear = null;
        this.completion = completion;
        this.scanlines = null;
        this.scans = scans;
        this.smoothing = null;
        this.startCleared = null;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion, Double scans, Boolean scanlines) {
        this.bilinear = null;
        this.completion = completion;
        this.scanlines = scanlines;
        this.scans = scans;
        this.smoothing = null;
        this.startCleared = null;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion, Double scans, Boolean scanlines, Boolean smoothing) {
        this.bilinear = null;
        this.completion = completion;
        this.scanlines = scanlines;
        this.scans = scans;
        this.smoothing = smoothing;
        this.startCleared = null;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion, Double scans, Boolean scanlines, Boolean smoothing, Boolean startCleared) {
        this.bilinear = null;
        this.completion = completion;
        this.scanlines = scanlines;
        this.scans = scans;
        this.smoothing = smoothing;
        this.startCleared = startCleared;
    }

    /**
     * Creates options for `CreateBlockRevealOptions` with positional values.
     */
    public CreateBlockRevealOptions(Double completion, Double scans, Boolean scanlines, Boolean smoothing, Boolean startCleared, Boolean bilinear) {
        this.bilinear = bilinear;
        this.completion = completion;
        this.scanlines = scanlines;
        this.scans = scans;
        this.smoothing = smoothing;
        this.startCleared = startCleared;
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
     * Builder for {@link CreateBlockRevealOptions}.
     */
    public static final class Builder {
        private Boolean bilinear;
        private Double completion;
        private Boolean scanlines;
        private Double scans;
        private Boolean smoothing;
        private Boolean startCleared;

        /**
         * Bilinear.
         */
        public Builder bilinear(Boolean value) {
            this.bilinear = value;
            return this;
        }

        /**
         * Completion [range 0..100].
         */
        public Builder completion(Double value) {
            this.completion = value;
            return this;
        }

        /**
         * Scanlines.
         */
        public Builder scanlines(Boolean value) {
            this.scanlines = value;
            return this;
        }

        /**
         * Scans [range 1..32].
         */
        public Builder scans(Double value) {
            this.scans = value;
            return this;
        }

        /**
         * Smoothing.
         */
        public Builder smoothing(Boolean value) {
            this.smoothing = value;
            return this;
        }

        /**
         * Start Cleared.
         */
        public Builder startCleared(Boolean value) {
            this.startCleared = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public CreateBlockRevealOptions build() {
            return new CreateBlockRevealOptions(this);
        }
    }
}
