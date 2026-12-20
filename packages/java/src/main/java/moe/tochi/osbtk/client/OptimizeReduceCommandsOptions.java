package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `Optimize.reduceCommands`: resample and simplify an existing storyboard's
 * commands with the generate sampling (per kind; loops and triggers kept).
 */
public final class OptimizeReduceCommandsOptions {
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * The per-kind sampling (the generate defaults when absent).
     */
    public final CommandSampling sampling;
    /**
     * The storyboard model.
     */
    public final Storyboard storyboard;
    /**
     * The sample step in milliseconds when the sampling sets none (default `16`).
     */
    public final Double timeStep;

    private OptimizeReduceCommandsOptions(Builder builder) {
        this.easingBake = builder.easingBake;
        this.sampling = builder.sampling;
        this.storyboard = builder.storyboard;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.easingBake = null;
        this.sampling = null;
        this.storyboard = storyboard;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, EasingBake easingBake) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.easingBake = easingBake;
        this.sampling = null;
        this.storyboard = storyboard;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, EasingBake easingBake, CommandSampling sampling) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.easingBake = easingBake;
        this.sampling = sampling;
        this.storyboard = storyboard;
        this.timeStep = null;
    }

    /**
     * Creates options for `OptimizeReduceCommandsOptions` with positional values.
     */
    public OptimizeReduceCommandsOptions(Storyboard storyboard, EasingBake easingBake, CommandSampling sampling, Double timeStep) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.easingBake = easingBake;
        this.sampling = sampling;
        this.storyboard = storyboard;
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
        private EasingBake easingBake;
        private CommandSampling sampling;
        private Storyboard storyboard;
        private Double timeStep;

        /**
         * Converts selected easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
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
         * The storyboard model.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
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
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new OptimizeReduceCommandsOptions(this);
        }
    }
}
