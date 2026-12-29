package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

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

    /**
     * Creates options for `DiagnoseStoryboardOptions` with positional values.
     */
    public DiagnoseStoryboardOptions(Storyboard storyboard) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.storyboard = storyboard;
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
     * Builder for {@link DiagnoseStoryboardOptions}.
     */
    public static final class Builder {
        private Storyboard storyboard;

        /**
         * The storyboard model.
         */
        public Builder storyboard(Storyboard value) {
            this.storyboard = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public DiagnoseStoryboardOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new DiagnoseStoryboardOptions(this);
        }
    }
}
