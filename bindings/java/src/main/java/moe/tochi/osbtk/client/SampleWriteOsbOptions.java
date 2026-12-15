package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * Write one sample to its `.osb` text line with writer settings.
 */
public final class SampleWriteOsbOptions {
    /**
     * The `exportSettings` value.
     */
    public final ExportSettingsInput exportSettings;

    private SampleWriteOsbOptions(Builder builder) {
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

        public SampleWriteOsbOptions build() {
            return new SampleWriteOsbOptions(this);
        }
    }
}
