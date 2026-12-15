package moe.tochi.osbtk;

/**
 * Global options for the runtime initialized by
 * {@link osb.Storyboarding#createStoryboard(StoryboardOptions, StoryboardAction)}.
 */
public final class StoryboardOptions {
    /** The storyboard width in pixels (default {@code 640}). */
    public final double width;

    /** The storyboard height in pixels (default {@code 480}). */
    public final double height;

    /**
     * Whether to close the runtime after the callback completes (default
     * {@code true}). Set to {@code false} to keep the runtime alive for the
     * caller to close explicitly.
     */
    public final boolean dispose;

    private StoryboardOptions(Builder builder) {
        this.width = builder.width;
        this.height = builder.height;
        this.dispose = builder.dispose;
    }

    /** Creates options with the default storyboard resolution. */
    public static StoryboardOptions defaults() {
        return builder().build();
    }

    /** Creates a new builder for these options. */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link StoryboardOptions}. */
    public static final class Builder {
        private double width = 640.0;
        private double height = 480.0;
        private boolean dispose = true;

        /** Sets the storyboard width in pixels. */
        public Builder width(double value) {
            this.width = value;
            return this;
        }

        /** Sets the storyboard height in pixels. */
        public Builder height(double value) {
            this.height = value;
            return this;
        }

        /** Sets whether to close the runtime after the callback completes. */
        public Builder dispose(boolean value) {
            this.dispose = value;
            return this;
        }

        /** Builds the options. */
        public StoryboardOptions build() {
            return new StoryboardOptions(this);
        }
    }
}
