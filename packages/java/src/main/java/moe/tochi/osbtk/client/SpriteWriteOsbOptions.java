package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettings;
import java.util.List;
import java.util.Map;

/**
 * Write one sprite to its `.osb` text form with writer settings.
 */
public final class SpriteWriteOsbOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettings exportSettings;

    private SpriteWriteOsbOptions(Builder builder) {
        this.exportSettings = builder.exportSettings;
    }

    /**
     * Creates options for `SpriteWriteOsbOptions` with positional values.
     */
    public SpriteWriteOsbOptions() {
        this.exportSettings = null;
    }

    /**
     * Creates options for `SpriteWriteOsbOptions` with positional values.
     */
    public SpriteWriteOsbOptions(ExportSettings exportSettings) {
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
     * Builder for {@link SpriteWriteOsbOptions}.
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
        public SpriteWriteOsbOptions build() {
            return new SpriteWriteOsbOptions(this);
        }
    }
}
