package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;

/**
 * A direct `.osb` export request from a storyboard model.
 */
public final class ExportStoryboardOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettingsInput exportSettings;
    /**
     * The storyboard model to export.
     */
    public final Storyboard storyboard;

    private ExportStoryboardOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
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
     * Builder for {@link ExportStoryboardOptions}.
     */
    public static final class Builder {
        private ExportSettingsInput exportSettings;
        private Storyboard storyboard;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * The storyboard model to export.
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
        public ExportStoryboardOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new ExportStoryboardOptions(this);
        }
    }
}
