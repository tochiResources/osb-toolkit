package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.FrameStatsOptions;
import moe.tochi.osbtk.model.Storyboard;
import java.util.List;
import java.util.Map;

/**
 * A frame-load analysis request for the storyboard model.
 */
public final class FrameStatsRequestOptions {
    /**
     * How the frames are sampled (every 100ms over the storyboard by default).
     */
    public final FrameStatsOptions options;
    /**
     * The storyboard model.
     */
    public final Storyboard storyboard;

    private FrameStatsRequestOptions(Builder builder) {
        this.options = builder.options;
        this.storyboard = builder.storyboard;
    }

    /**
     * Creates options for `FrameStatsRequestOptions` with positional values.
     */
    public FrameStatsRequestOptions(Storyboard storyboard) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.options = null;
        this.storyboard = storyboard;
    }

    /**
     * Creates options for `FrameStatsRequestOptions` with positional values.
     */
    public FrameStatsRequestOptions(Storyboard storyboard, FrameStatsOptions options) {
        java.util.Objects.requireNonNull(storyboard, "storyboard");
        this.options = options;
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
     * Builder for {@link FrameStatsRequestOptions}.
     */
    public static final class Builder {
        private FrameStatsOptions options;
        private Storyboard storyboard;

        /**
         * How the frames are sampled (every 100ms over the storyboard by default).
         */
        public Builder options(FrameStatsOptions value) {
            this.options = value;
            return this;
        }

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
        public FrameStatsRequestOptions build() {
            java.util.Objects.requireNonNull(storyboard, "storyboard");
            return new FrameStatsRequestOptions(this);
        }
    }
}
