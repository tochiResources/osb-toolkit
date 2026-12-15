package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;

/**
 * A direct `.osb` export request from a storyboard model.
 */
public final class ExportStoryboardOptions {
    /**
     * Optional writer/export settings.
     */
    public final ExportSettingsInput export;
    /**
     * The storyboard model to export.
     */
    public final Storyboard storyboard;

    private ExportStoryboardOptions(Builder builder) {
        this.export = builder.export;
        this.storyboard = builder.storyboard;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ExportSettingsInput export;
        private Storyboard storyboard;

        public Builder export(ExportSettingsInput value) {
            this.export = value;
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
