package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeStoryboardOptions;
import moe.tochi.osbtk.model.GenerateOptions;
import java.util.List;
import java.util.Map;

/**
 * `ImportPlan.fromAeProject`.
 */
public final class ImportPlanFromAeProjectOptions {
    /**
     * Generate options applied to the layers' keyframes before baking: per-kind
     * sampling, kind filters, easing intensities, offsets and loops.
     */
    public final GenerateOptions generate;
    /**
     * The baking options.
     */
    public final AeStoryboardOptions options;
    /**
     * The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
     */
    public final AeProject project;

    private ImportPlanFromAeProjectOptions(Builder builder) {
        this.generate = builder.generate;
        this.options = builder.options;
        this.project = builder.project;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project) {
        java.util.Objects.requireNonNull(project, "project");
        this.generate = null;
        this.options = null;
        this.project = project;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options) {
        java.util.Objects.requireNonNull(project, "project");
        this.generate = null;
        this.options = options;
        this.project = project;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options, GenerateOptions generate) {
        java.util.Objects.requireNonNull(project, "project");
        this.generate = generate;
        this.options = options;
        this.project = project;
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
     * Builder for {@link ImportPlanFromAeProjectOptions}.
     */
    public static final class Builder {
        private GenerateOptions generate;
        private AeStoryboardOptions options;
        private AeProject project;

        /**
         * Generate options applied to the layers' keyframes before baking: per-kind
         * sampling, kind filters, easing intensities, offsets and loops.
         */
        public Builder generate(GenerateOptions value) {
            this.generate = value;
            return this;
        }

        /**
         * The baking options.
         */
        public Builder options(AeStoryboardOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
         */
        public Builder project(AeProject value) {
            this.project = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImportPlanFromAeProjectOptions build() {
            java.util.Objects.requireNonNull(project, "project");
            return new ImportPlanFromAeProjectOptions(this);
        }
    }
}
