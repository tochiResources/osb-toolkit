package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandLoop;
import moe.tochi.osbtk.model.CommandOffset;
import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.EasingIntensity;
import moe.tochi.osbtk.model.GenerateFilter;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createGenerateOptions`: build generate options.
 */
public final class GenerateOptionsCreateOptions {
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * Easing intensities, from `Generator.createEasingIntensity`.
     */
    public final List<EasingIntensity> easingIntensities;
    /**
     * What to drop, from `Generator.createGenerateFilter`.
     */
    public final GenerateFilter exclude;
    /**
     * What to keep, from `Generator.createGenerateFilter`.
     */
    public final GenerateFilter include;
    /**
     * Loop groups, from `Generator.createCommandLoop`.
     */
    public final List<CommandLoop> loops;
    /**
     * Generate concurrently with multiple threads (default `true`).
     */
    public final Boolean multithreaded;
    /**
     * Time offsets, from `Generator.createCommandOffset`.
     */
    public final List<CommandOffset> offsets;
    /**
     * The command sampling, from `Generator.createSampling`.
     */
    public final CommandSampling sampling;
    /**
     * The sample step in milliseconds for baked objects.
     */
    public final Double timeStep;

    private GenerateOptionsCreateOptions(Builder builder) {
        this.easingBake = builder.easingBake;
        this.easingIntensities = builder.easingIntensities;
        this.exclude = builder.exclude;
        this.include = builder.include;
        this.loops = builder.loops;
        this.multithreaded = builder.multithreaded;
        this.offsets = builder.offsets;
        this.sampling = builder.sampling;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions() {
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling) {
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep) {
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake) {
        this.easingBake = easingBake;
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = null;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = null;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include, List<CommandLoop> loops) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = loops;
        this.multithreaded = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include, List<CommandLoop> loops, Boolean multithreaded) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = loops;
        this.multithreaded = multithreaded;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include, List<CommandLoop> loops, Boolean multithreaded, List<CommandOffset> offsets) {
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = loops;
        this.multithreaded = multithreaded;
        this.offsets = offsets;
        this.sampling = sampling;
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
     * Builder for {@link GenerateOptionsCreateOptions}.
     */
    public static final class Builder {
        private EasingBake easingBake;
        private List<EasingIntensity> easingIntensities;
        private GenerateFilter exclude;
        private GenerateFilter include;
        private List<CommandLoop> loops;
        private Boolean multithreaded;
        private List<CommandOffset> offsets;
        private CommandSampling sampling;
        private Double timeStep;

        /**
         * Converts selected easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * Easing intensities, from `Generator.createEasingIntensity`.
         */
        public Builder easingIntensities(List<EasingIntensity> value) {
            this.easingIntensities = value;
            return this;
        }

        /**
         * What to drop, from `Generator.createGenerateFilter`.
         */
        public Builder exclude(GenerateFilter value) {
            this.exclude = value;
            return this;
        }

        /**
         * What to keep, from `Generator.createGenerateFilter`.
         */
        public Builder include(GenerateFilter value) {
            this.include = value;
            return this;
        }

        /**
         * Loop groups, from `Generator.createCommandLoop`.
         */
        public Builder loops(List<CommandLoop> value) {
            this.loops = value;
            return this;
        }

        /**
         * Generate concurrently with multiple threads (default `true`).
         */
        public Builder multithreaded(Boolean value) {
            this.multithreaded = value;
            return this;
        }

        /**
         * Time offsets, from `Generator.createCommandOffset`.
         */
        public Builder offsets(List<CommandOffset> value) {
            this.offsets = value;
            return this;
        }

        /**
         * The command sampling, from `Generator.createSampling`.
         */
        public Builder sampling(CommandSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * The sample step in milliseconds for baked objects.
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
        public GenerateOptionsCreateOptions build() {
            return new GenerateOptionsCreateOptions(this);
        }
    }
}
