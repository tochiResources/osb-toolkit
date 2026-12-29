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
     * The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give
     * `text` instead to parse and plan in one call.
     */
    public final Storyboard storyboard;
    /**
     * The `.osb` or `.osu` text to parse and plan (alternative to
     * `storyboard`), honouring `options.detectLoops`.
     */
    public final String text;

    private ImportPlanCreateOptions(Builder builder) {
        this.options = builder.options;
        this.storyboard = builder.storyboard;
        this.text = builder.text;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions() {
        this.options = null;
        this.storyboard = null;
        this.text = null;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions(Storyboard storyboard) {
        this.options = null;
        this.storyboard = storyboard;
        this.text = null;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions(Storyboard storyboard, ImportPlanOptions options) {
        this.options = options;
        this.storyboard = storyboard;
        this.text = null;
    }

    /**
     * Creates options for `ImportPlanCreateOptions` with positional values.
     */
    public ImportPlanCreateOptions(Storyboard storyboard, ImportPlanOptions options, String text) {
        this.options = options;
        this.storyboard = storyboard;
        this.text = text;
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
        private String text;

        /**
         * The plan options.
         */
        public Builder options(ImportPlanOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give
         * `text` instead to parse and plan in one call.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * The `.osb` or `.osu` text to parse and plan (alternative to
         * `storyboard`), honouring `options.detectLoops`.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ImportPlanCreateOptions build() {
            return new ImportPlanCreateOptions(this);
        }
    }
}
