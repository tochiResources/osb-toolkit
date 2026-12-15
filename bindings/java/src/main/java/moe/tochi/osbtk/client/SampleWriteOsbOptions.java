package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * Write one sample to its `.osb` text line with writer settings.
 */
public final class SampleWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettingsInput export;

    private SampleWriteOsbOptions(Builder builder) {
        this.export = builder.export;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ExportSettingsInput export;

        public Builder export(ExportSettingsInput value) {
            this.export = value;
            return this;
        }

        public SampleWriteOsbOptions build() {
            return new SampleWriteOsbOptions(this);
        }
    }
}
