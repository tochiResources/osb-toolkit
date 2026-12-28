package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeLiveSnapshot;
import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.AeStoryboardOptions;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.GenerateOptions;
import java.util.List;
import java.util.Map;

/**
 * `ImportPlan.fromAeProject`.
 */
public final class ImportPlanFromAeProjectOptions {
    /**
     * `ImportPlan.bakeAeProject` only: also export the baked storyboard as
     * `.osb` text with these settings and return `osb` instead of `storyboard`.
     */
    public final ExportSettings exportSettings;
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
     * Give `snapshot` instead to parse a live snapshot and bake in one call.
     */
    public final AeProject project;
    /**
     * Live After Effects rows to parse with the default parse options
     * (alternative to `project`, as `AfterEffects.parseLive` would).
     */
    public final AeLiveSnapshot snapshot;

    private ImportPlanFromAeProjectOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.generate = builder.generate;
        this.options = builder.options;
        this.project = builder.project;
        this.snapshot = builder.snapshot;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions() {
        this.exportSettings = null;
        this.generate = null;
        this.options = null;
        this.project = null;
        this.snapshot = null;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project) {
        this.exportSettings = null;
        this.generate = null;
        this.options = null;
        this.project = project;
        this.snapshot = null;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options) {
        this.exportSettings = null;
        this.generate = null;
        this.options = options;
        this.project = project;
        this.snapshot = null;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options, GenerateOptions generate) {
        this.exportSettings = null;
        this.generate = generate;
        this.options = options;
        this.project = project;
        this.snapshot = null;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options, GenerateOptions generate, ExportSettings exportSettings) {
        this.exportSettings = exportSettings;
        this.generate = generate;
        this.options = options;
        this.project = project;
        this.snapshot = null;
    }

    /**
     * Creates options for `ImportPlanFromAeProjectOptions` with positional values.
     */
    public ImportPlanFromAeProjectOptions(AeProject project, AeStoryboardOptions options, GenerateOptions generate, ExportSettings exportSettings, AeLiveSnapshot snapshot) {
        this.exportSettings = exportSettings;
        this.generate = generate;
        this.options = options;
        this.project = project;
        this.snapshot = snapshot;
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
        private ExportSettings exportSettings;
        private GenerateOptions generate;
        private AeStoryboardOptions options;
        private AeProject project;
        private AeLiveSnapshot snapshot;

        /**
         * `ImportPlan.bakeAeProject` only: also export the baked storyboard as
         * `.osb` text with these settings and return `osb` instead of `storyboard`.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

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
         * Give `snapshot` instead to parse a live snapshot and bake in one call.
         */
        public Builder project(AeProject value) {
            this.project = value;
            return this;
        }

        /**
         * Live After Effects rows to parse with the default parse options
         * (alternative to `project`, as `AfterEffects.parseLive` would).
         */
        public Builder snapshot(AeLiveSnapshot value) {
            this.snapshot = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImportPlanFromAeProjectOptions build() {
            return new ImportPlanFromAeProjectOptions(this);
        }
    }
}
