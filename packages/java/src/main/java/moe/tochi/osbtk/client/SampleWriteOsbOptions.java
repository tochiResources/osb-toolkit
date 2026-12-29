package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import java.util.List;
import java.util.Map;

/**
 * Write one sample to its `.osb` text line with writer settings.
 */
public final class SampleWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettings exportSettings;

    private SampleWriteOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
    }

    /**
     * Creates options for `SampleWriteOsbOptions` with positional values.
     */
    public SampleWriteOsbOptions() {
        this.exportSettings = null;
    }

    /**
     * Creates options for `SampleWriteOsbOptions` with positional values.
     */
    public SampleWriteOsbOptions(ExportSettings exportSettings) {
        this.exportSettings = exportSettings;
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
     * Builder for {@link SampleWriteOsbOptions}.
     */
    public static final class Builder {
        private ExportSettings exportSettings;

        /**
         * Optional writer/export settings.
         */
        public Builder exportSettings(ExportSettings value) {
            this.exportSettings = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public SampleWriteOsbOptions build() {
            return new SampleWriteOsbOptions(this);
        }
    }
}
