package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;

/**
 * A direct `.osb` export request from a storyboard model.
 */
public final class ExportStoryboardOptions {
    /**
     * The `exportSettings` value.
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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ExportSettingsInput exportSettings;
        private Storyboard storyboard;

        public Builder exportSettings(ExportSettingsInput value) {
            this.exportSettings = value;
            return this;
        }

        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        public ExportStoryboardOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new ExportStoryboardOptions(this);
        }
    }
}
