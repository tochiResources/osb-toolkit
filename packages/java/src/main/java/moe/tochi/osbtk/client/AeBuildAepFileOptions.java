package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeBuildOptions;
import moe.tochi.osbtk.model.ImportPlan;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import
 * plan and write it to `path` in one call, without returning the document.
 */
public final class AeBuildAepFileOptions {
    /**
     * Build options.
     */
    public final AeBuildOptions options;
    /**
     * The `.aep` file to write. Missing parent folders are created.
     */
    public final String path;
    /**
     * An already planned import (alternative to `storyboard`).
     */
    public final ImportPlan plan;
    /**
     * The storyboard model to plan and convert (alternative to `plan`).
     */
    public final Storyboard storyboard;

    private AeBuildAepFileOptions(Builder builder) {
        this.options = builder.options;
        this.path = builder.path;
        this.plan = builder.plan;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `AeBuildAepFileOptions` with positional values.
     */
    public AeBuildAepFileOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
        this.options = null;
        this.path = path;
        this.plan = null;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepFileOptions` with positional values.
     */
    public AeBuildAepFileOptions(String path, AeBuildOptions options) {
        java.util.Objects.requireNonNull(path, "path");
        this.options = options;
        this.path = path;
        this.plan = null;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepFileOptions` with positional values.
     */
    public AeBuildAepFileOptions(String path, AeBuildOptions options, ImportPlan plan) {
        java.util.Objects.requireNonNull(path, "path");
        this.options = options;
        this.path = path;
        this.plan = plan;
        this.storyboard = null;
    }

    /**
     * Creates options for `AeBuildAepFileOptions` with positional values.
     */
    public AeBuildAepFileOptions(String path, AeBuildOptions options, ImportPlan plan, Storyboard storyboard) {
        java.util.Objects.requireNonNull(path, "path");
        this.options = options;
        this.path = path;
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
     * Builder for {@link AeBuildAepFileOptions}.
     */
    public static final class Builder {
        private AeBuildOptions options;
        private String path;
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
         * The `.aep` file to write. Missing parent folders are created.
         */
        public Builder path(String value) {
            this.path = value;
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
        public AeBuildAepFileOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new AeBuildAepFileOptions(this);
        }
    }
}
