package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeProject;
import moe.tochi.osbtk.model.BakePlanOptions;
import java.util.List;
import java.util.Map;

/**
 * `Render.planBakes`.
 */
public final class RenderPlanBakesOptions {
    /**
     * The planning options.
     */
    public final BakePlanOptions options;
    /**
     * The After Effects project.
     */
    public final AeProject project;

    private RenderPlanBakesOptions(Builder builder) {
        this.options = builder.options;
        this.project = builder.project;
    }

    /**
     * Creates options for `RenderPlanBakesOptions` with positional values.
     */
    public RenderPlanBakesOptions(AeProject project) {
        java.util.Objects.requireNonNull(project, "project");
        this.options = null;
        this.project = project;
    }

    /**
     * Creates options for `RenderPlanBakesOptions` with positional values.
     */
    public RenderPlanBakesOptions(AeProject project, BakePlanOptions options) {
        java.util.Objects.requireNonNull(project, "project");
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
     * Builder for {@link RenderPlanBakesOptions}.
     */
    public static final class Builder {
        private BakePlanOptions options;
        private AeProject project;

        /**
         * The planning options.
         */
        public Builder options(BakePlanOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The After Effects project.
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
        public RenderPlanBakesOptions build() {
            java.util.Objects.requireNonNull(project, "project");
            return new RenderPlanBakesOptions(this);
        }
    }
}
