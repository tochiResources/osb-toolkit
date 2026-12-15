package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * Write one sprite to its `.osb` text form with writer settings.
 */
public final class SpriteWriteOsbOptions {
    /**
     * The `exportSettings` value.
     */
    public final ExportSettingsInput exportSettings;

    private SpriteWriteOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ExportSettingsInput exportSettings;

        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        public SpriteWriteOsbOptions build() {
            return new SpriteWriteOsbOptions(this);
        }
    }
}
