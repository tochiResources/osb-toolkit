package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `Optimize.reduceCommands`: resample and simplify an existing storyboard's
 * commands with the generate sampling (per kind; loops and triggers kept).
 */
public final class OptimizeReduceCommandsOptions {
    /**
     * Detect repeating commands as loops when parsing `text` (default `true`).
     */
    public final Boolean detectLoops;
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * Export the reduced storyboard as `.osb` text with these settings and
     * return `osb` instead of `storyboard`.
     */
    public final ExportSettings exportSettings;
    /**
     * The per-kind sampling (the generate defaults when absent).
     */
    public final CommandSampling sampling;
    /**
     * The storyboard model. Give `text` instead to parse, reduce and (with
     * `exportSettings`) export in one call.
     */
    public final Storyboard storyboard;
    /**
     * `.osb` or `.osu` text to parse (alternative to `storyboard`).
     */
    public final String text;
    /**
     * The sample step in milliseconds when the sampling sets none (default `16`).
     */
    public final Double timeStep;

    private OptimizeReduceCommandsOptions(Builder builder) {
        this.detectLoops = builder.detectLoops;
        this.easingBake = builder.easingBake;
        this.exportSettings = builder.exportSettings;
        this.sampling = builder.sampling;
        this.storyboard = builder.storyboard;
        this.text = builder.text;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions() {
        this.detectLoops = null;
        this.easingBake = null;
        this.exportSettings = null;
        this.sampling = null;
        this.storyboard = null;
        this.text = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard) {
        this.detectLoops = null;
        this.easingBake = null;
        this.exportSettings = null;
        this.sampling = null;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling) {
        this.detectLoops = null;
        this.easingBake = null;
        this.exportSettings = null;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling, Double timeStep) {
        this.detectLoops = null;
        this.easingBake = null;
        this.exportSettings = null;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling, Double timeStep, Boolean detectLoops) {
        this.detectLoops = detectLoops;
        this.easingBake = null;
        this.exportSettings = null;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling, Double timeStep, Boolean detectLoops, EasingBake easingBake) {
        this.detectLoops = detectLoops;
        this.easingBake = easingBake;
        this.exportSettings = null;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling, Double timeStep, Boolean detectLoops, EasingBake easingBake, ExportSettings exportSettings) {
        this.detectLoops = detectLoops;
        this.easingBake = easingBake;
        this.exportSettings = exportSettings;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, CommandSampling sampling, Double timeStep, Boolean detectLoops, EasingBake easingBake, ExportSettings exportSettings, String text) {
        this.detectLoops = detectLoops;
        this.easingBake = easingBake;
        this.exportSettings = exportSettings;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.text = text;
        this.timeStep = timeStep;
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
     * Builder for {@link OptimizeReduceCommandsOptions}.
     */
    public static final class Builder {
        private Boolean detectLoops;
        private EasingBake easingBake;
        private ExportSettings exportSettings;
        private CommandSampling sampling;
        private Storyboard storyboard;
        private String text;
        private Double timeStep;

        /**
         * Detect repeating commands as loops when parsing `text` (default `true`).
         */
        public Builder detectLoops(Boolean value) {
            this.detectLoops = value;
            return this;
        }

        /**
         * Converts selected easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * Export the reduced storyboard as `.osb` text with these settings and
         * return `osb` instead of `storyboard`.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * The per-kind sampling (the generate defaults when absent).
         */
        public Builder sampling(CommandSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * The storyboard model. Give `text` instead to parse, reduce and (with
         * `exportSettings`) export in one call.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * `.osb` or `.osu` text to parse (alternative to `storyboard`).
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * The sample step in milliseconds when the sampling sets none (default `16`).
         */
        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public OptimizeReduceCommandsOptions build() {
            return new OptimizeReduceCommandsOptions(this);
        }
    }
}
