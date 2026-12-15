package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import java.util.List;

/**
 * An `.osb` optimization request.
 */
public final class OptimizeOptions {
    /**
     * Optional writer/export settings for the optimized `.osb` text.
     */
    public final ExportSettingsInput exportSettings;
    /**
     * The optimization options.
     */
    public final OptimizeOptionsInput options;
    /**
     * The `.osb` storyboard text.
     */
    public final String text;

    private OptimizeOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.options = builder.options;
        this.text = builder.text;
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
     * Builder for {@link OptimizeOptions}.
     */
    public static final class Builder {
        private ExportSettingsInput exportSettings;
        private OptimizeOptionsInput options;
        private String text;

        /**
         * Optional writer/export settings for the optimized `.osb` text.
         */
        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * The optimization options.
         */
        public Builder options(OptimizeOptionsInput value) {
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
        public OptimizeOptions build() {
            java.util.Objects.requireNonNull(options, "options");
            java.util.Objects.requireNonNull(text, "text");
            return new OptimizeOptions(this);
        }
    }
}
