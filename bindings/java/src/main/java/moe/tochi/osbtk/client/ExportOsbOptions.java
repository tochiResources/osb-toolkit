package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * A direct `.osb` export request from raw text.
 */
public final class ExportOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettingsInput exportSettings;
    /**
     * The `.osb` storyboard text to re-export.
     */
    public final String text;

    private ExportOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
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
     * Builder for {@link ExportOsbOptions}.
     */
    public static final class Builder {
        private ExportSettingsInput exportSettings;
        private String text;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * The `.osb` storyboard text to re-export.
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
        public ExportOsbOptions build() {
            java.util.Objects.requireNonNull(text, "text");
            return new ExportOsbOptions(this);
        }
    }
}
