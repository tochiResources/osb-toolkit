package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImportPlan;
import java.util.List;
import java.util.Map;

/**
 * `ImportPlan.estimate`.
 */
public final class ImportPlanEstimateOptions {
    /**
     * At most this many layers per composition (`0`/absent = no cap).
     */
    public final Integer maxLayersPerComp;
    /**
     * The plan to estimate.
     */
    public final ImportPlan plan;

    private ImportPlanEstimateOptions(Builder builder) {
        this.maxLayersPerComp = builder.maxLayersPerComp;
        this.plan = builder.plan;
    }

    /**
     * Creates options for `ImportPlanEstimateOptions` with positional values.
     */
    public ImportPlanEstimateOptions(ImportPlan plan) {
        java.util.Objects.requireNonNull(plan, "plan");
        this.maxLayersPerComp = null;
        this.plan = plan;
    }

    /**
     * Creates options for `ImportPlanEstimateOptions` with positional values.
     */
    public ImportPlanEstimateOptions(ImportPlan plan, Integer maxLayersPerComp) {
        java.util.Objects.requireNonNull(plan, "plan");
        this.maxLayersPerComp = maxLayersPerComp;
        this.plan = plan;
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
     * Builder for {@link ImportPlanEstimateOptions}.
     */
    public static final class Builder {
        private Integer maxLayersPerComp;
        private ImportPlan plan;

        /**
         * At most this many layers per composition (`0`/absent = no cap).
         */
        public Builder maxLayersPerComp(Integer value) {
            this.maxLayersPerComp = value;
            return this;
        }

        /**
         * The plan to estimate.
         */
        public Builder plan(ImportPlan value) {
            this.plan = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImportPlanEstimateOptions build() {
            java.util.Objects.requireNonNull(plan, "plan");
            return new ImportPlanEstimateOptions(this);
        }
    }
}
