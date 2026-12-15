package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import java.util.List;

/**
 * Write one sprite to its `.osb` text form with writer settings.
 */
public final class SpriteWriteOsbOptions {
    /**
     * The `export` value.
     */
    public final ExportSettingsInput export;

    private SpriteWriteOsbOptions(Builder builder) {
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

        public SpriteWriteOsbOptions build() {
            return new SpriteWriteOsbOptions(this);
        }
    }
}
