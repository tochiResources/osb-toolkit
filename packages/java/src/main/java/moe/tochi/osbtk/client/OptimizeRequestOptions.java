package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OptimizeOptions;
import java.util.List;
import java.util.Map;

/**
 * An `.osb` optimization request.
 */
public final class OptimizeRequestOptions {
    /**
     * Optional writer/export settings for the optimized `.osb` text.
     */
    public final ExportSettings exportSettings;
    /**
     * The optimization options.
     */
    public final OptimizeOptions options;
    /**
     * The `.osb` storyboard text.
     */
    public final String text;

    private OptimizeRequestOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.options = builder.options;
        this.text = builder.text;
    }

    /**
     * Creates options for `OptimizeRequestOptions` with positional values.
     */
    public OptimizeRequestOptions(String text, OptimizeOptions options) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(options, "options");
        this.exportSettings = null;
        this.options = options;
        this.text = text;
    }

    /**
     * Creates options for `OptimizeRequestOptions` with positional values.
     */
    public OptimizeRequestOptions(String text, OptimizeOptions options, ExportSettings exportSettings) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(options, "options");
        this.exportSettings = exportSettings;
        this.options = options;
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
     * Builder for {@link OptimizeRequestOptions}.
     */
    public static final class Builder {
        private ExportSettings exportSettings;
        private OptimizeOptions options;
        private String text;

        /**
         * Optional writer/export settings for the optimized `.osb` text.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * The optimization options.
         */
        public Builder options(OptimizeOptions value) {
            this.options = value;
            return this;
        }

        /**
         * The `.osb` storyboard text.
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
        public OptimizeRequestOptions build() {
            java.util.Objects.requireNonNull(options, "options");
            java.util.Objects.requireNonNull(text, "text");
            return new OptimizeRequestOptions(this);
        }
    }
}
