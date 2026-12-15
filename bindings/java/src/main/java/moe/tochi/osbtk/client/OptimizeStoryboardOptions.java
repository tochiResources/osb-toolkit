package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;

/**
 * A live-model optimization/export request.
 */
public final class OptimizeStoryboardOptions {
    /**
     * Optional writer/export settings for the optimized `.osb` text.
     */
    public final ExportSettingsInput exportSettings;
    /**
     * The optimization options.
     */
    public final OptimizeOptionsInput options;
    /**
     * The storyboard model (`Generator.storyboard` shape).
     */
    public final Storyboard storyboard;

    private OptimizeStoryboardOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.options = builder.options;
        this.storyboard = builder.storyboard;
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
     * Builder for {@link OptimizeStoryboardOptions}.
     */
    public static final class Builder {
        private ExportSettingsInput exportSettings;
        private OptimizeOptionsInput options;
        private Storyboard storyboard;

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
         * The storyboard model (`Generator.storyboard` shape).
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
        public OptimizeStoryboardOptions build() {
            java.util.Objects.requireNonNull(options, "options");
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new OptimizeStoryboardOptions(this);
        }
    }
}
