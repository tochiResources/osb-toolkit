package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * Write one sprite to its `.osb` text form with writer settings.
 */
public final class SpriteWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettingsInput exportSettings;

    private SpriteWriteOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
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
     * Builder for {@link SpriteWriteOsbOptions}.
     */
    public static final class Builder {
        private ExportSettingsInput exportSettings;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SpriteWriteOsbOptions build() {
            return new SpriteWriteOsbOptions(this);
        }
    }
}
