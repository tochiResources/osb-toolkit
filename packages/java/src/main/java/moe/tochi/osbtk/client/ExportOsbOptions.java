package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import java.util.List;
import java.util.Map;

/**
 * A direct `.osb` export request from raw text.
 */
public final class ExportOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettings exportSettings;
    /**
     * The `.osb` storyboard text to re-export.
     */
    public final String text;

    private ExportOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
        this.text = builder.text;
    }

    /**
     * Creates options for `ExportOsbOptions` with positional values.
     */
    public ExportOsbOptions(String text) {
        java.util.Objects.requireNonNull(text, "text");
        this.exportSettings = null;
        this.text = text;
    }

    /**
     * Creates options for `ExportOsbOptions` with positional values.
     */
    public ExportOsbOptions(String text, ExportSettings exportSettings) {
        java.util.Objects.requireNonNull(text, "text");
        this.exportSettings = exportSettings;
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
     * Builder for {@link ExportOsbOptions}.
     */
    public static final class Builder {
        private ExportSettings exportSettings;
        private String text;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettings value) {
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
