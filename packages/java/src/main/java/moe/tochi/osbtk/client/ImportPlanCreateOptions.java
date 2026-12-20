package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ImportPlanOptions;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * `ImportPlan.create`.
 */
public final class ImportPlanCreateOptions {
    /**
     * The plan options.
     */
    public final ImportPlanOptions options;
    /**
     * The storyboard to import (e.g. from `Parsing.parseStoryboard`).
     */
    public final Storyboard storyboard;

    private ImportPlanCreateOptions(Builder builder) {
        this.options = builder.options;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions(Storyboard storyboard) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.options = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions(Storyboard storyboard, ImportPlanOptions options) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.options = options;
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
     * Builder for {@link ImportPlanCreateOptions}.
     */
    public static final class Builder {
        private ImportPlanOptions options;
        private Storyboard storyboard;

        /**
         * The plan options.
         */
        public Builder options(ImportPlanOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The storyboard to import (e.g. from `Parsing.parseStoryboard`).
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
        public ImportPlanCreateOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new ImportPlanCreateOptions(this);
        }
    }
}
