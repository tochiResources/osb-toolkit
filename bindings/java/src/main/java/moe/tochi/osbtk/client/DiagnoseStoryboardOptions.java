package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Storyboard;
import java.util.List;

/**
 * A diagnostics request for the storyboard model.
 */
public final class DiagnoseStoryboardOptions {
    /**
     * The storyboard model.
     */
    public final Storyboard storyboard;

    private DiagnoseStoryboardOptions(Builder builder) {
        this.storyboard = builder.storyboard;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Storyboard storyboard;

        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        public DiagnoseStoryboardOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new DiagnoseStoryboardOptions(this);
        }
    }
}
