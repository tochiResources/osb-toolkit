package moe.tochi.osbtk;

import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.model.FilesystemContext;

/**
 * Global options for the runtime initialized by
 * {@link osb.Storyboarding#createStoryboard(StoryboardOptions, StoryboardAction)}.
 */
public final class StoryboardOptions extends GeneratorContextOptions {
    /**
     * Whether to close the runtime after the callback completes (default
     * {@code true}). Set to {@code false} to keep the runtime alive for the
     * caller to close explicitly.
     */
    public final boolean dispose;

    private StoryboardOptions(Builder builder) {
        super(builder);
        this.dispose = builder.dispose;
    }

    /** Creates options with the default storyboard resolution and disposal enabled. */
    public StoryboardOptions() {
        this(builder());
    }

    /** Creates options with the given width and height in pixels. */
    public StoryboardOptions(double width, double height) {
        this(builder().width(width).height(height));
    }

    /** Creates options with the given width and the default height (480 pixels). */
    public StoryboardOptions(double width) {
        this(width, 480.0);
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
    public static final class Builder extends GeneratorContextOptions.Builder {
        private boolean dispose = true;

        @Override
        public Builder baseName(String value) {
            super.baseName(value);
            return this;
        }

        @Override
        public Builder filesystem(FilesystemContext value) {
            super.filesystem(value);
            return this;
        }

        @Override
        public Builder mapsetPath(String value) {
            super.mapsetPath(value);
            return this;
        }

        @Override
        public Builder multithreaded(Boolean value) {
            super.multithreaded(value);
            return this;
        }

        @Override
        public Builder name(String value) {
            super.name(value);
            return this;
        }

        @Override
        public Builder projectPath(String value) {
            super.projectPath(value);
            return this;
        }

        @Override
        public Builder randomSeed(Long value) {
            super.randomSeed(value);
            return this;
        }

        @Override
        public Builder storyboardFolder(String value) {
            super.storyboardFolder(value);
            return this;
        }

        @Override
        public Builder width(Double value) {
            super.width(value);
            return this;
        }

        @Override
        public Builder height(Double value) {
            super.height(value);
            return this;
        }

        /** Sets whether to close the runtime after the callback completes. */
        public Builder dispose(boolean value) {
            this.dispose = value;
            return this;
        }

        /** Builds the options. */
        @Override
        public StoryboardOptions build() {
            return new StoryboardOptions(this);
        }
    }
}
