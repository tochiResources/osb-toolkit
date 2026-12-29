package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeBuildOptions;
import moe.tochi.osbtk.model.ImportPlan;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.buildAep`: build an executable `.aep` document from a
 * storyboard or an import plan.
 */
public final class AeBuildAepOptions {
    /**
     * Build options.
     */
    public final AeBuildOptions options;
    /**
     * An already planned import (alternative to `storyboard`).
     */
    public final ImportPlan plan;
    /**
     * The storyboard model to plan and convert (alternative to `plan`).
     */
    public final Storyboard storyboard;

    private AeBuildAepOptions(Builder builder) {
        this.options = builder.options;
        this.plan = builder.plan;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `AeBuildAepOptions` with positional values.
     */
    public AeBuildAepOptions() {
        this.options = null;
        this.plan = null;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepOptions` with positional values.
     */
    public AeBuildAepOptions(AeBuildOptions options) {
        this.options = options;
        this.plan = null;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepOptions` with positional values.
     */
    public AeBuildAepOptions(AeBuildOptions options, ImportPlan plan) {
        this.options = options;
        this.plan = plan;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepOptions` with positional values.
     */
    public AeBuildAepOptions(AeBuildOptions options, ImportPlan plan, Storyboard storyboard) {
        this.options = options;
        this.plan = plan;
        this.storyboard = storyboard;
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
     * Builder for {@link AeBuildAepOptions}.
     */
    public static final class Builder {
        private AeBuildOptions options;
        private ImportPlan plan;
        private Storyboard storyboard;

        /**
         * Build options.
         */
        public Builder options(AeBuildOptions value) {
            this.options = value;
            return this;
        }

        /**
         * An already planned import (alternative to `storyboard`).
         */
        public Builder plan(ImportPlan value) {
            this.plan = value;
            return this;
        }

        /**
         * The storyboard model to plan and convert (alternative to `plan`).
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AeBuildAepOptions build() {
            return new AeBuildAepOptions(this);
        }
    }
}
