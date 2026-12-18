package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.CommandLoop;
import moe.tochi.osbtk.model.CommandOffset;
import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingIntensity;
import moe.tochi.osbtk.model.GenerateFilter;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createGenerateOptions`: build generate options.
 */
public final class GenerateOptionsCreateOptions {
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
        this.easingIntensities = builder.easingIntensities;
        this.exclude = builder.exclude;
        this.include = builder.include;
        this.loops = builder.loops;
        this.offsets = builder.offsets;
        this.sampling = builder.sampling;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions() {
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.offsets = null;
        this.sampling = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling) {
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep) {
        this.easingIntensities = null;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, List<EasingIntensity> easingIntensities) {
        this.easingIntensities = easingIntensities;
        this.exclude = null;
        this.include = null;
        this.loops = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, List<EasingIntensity> easingIntensities, GenerateFilter exclude) {
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = null;
        this.loops = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include) {
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = null;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include, List<CommandLoop> loops) {
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = loops;
        this.offsets = null;
        this.sampling = sampling;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, List<EasingIntensity> easingIntensities, GenerateFilter exclude, GenerateFilter include, List<CommandLoop> loops, List<CommandOffset> offsets) {
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.include = include;
        this.loops = loops;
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
        private List<EasingIntensity> easingIntensities;
        private GenerateFilter exclude;
        private GenerateFilter include;
        private List<CommandLoop> loops;
        private List<CommandOffset> offsets;
        private CommandSampling sampling;
        private Double timeStep;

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
