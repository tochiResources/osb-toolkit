package moe.tochi.osbtk.client;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.model.FilesystemContext;

/**
 * Global options for a Generator runtime.
 */
public final class GeneratorOptions extends GeneratorContextOptions {
    /** The client configuration used to execute generated API requests. */
    public final ApiClient configuration;

    private GeneratorOptions(Builder builder) {
        super(builder);
        this.configuration = builder.configuration;
    }

    /** Creates options with default context values. */
    public GeneratorOptions() {
        this(builder());
    }

    /** Creates options with the given width and height in pixels. */
    public GeneratorOptions(double width, double height) {
        this(builder().width(width).height(height));
    }

    /** Creates options with the given width and the default height (480 pixels). */
    public GeneratorOptions(double width) {
        this(width, 480.0);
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
     * Builder for {@link GeneratorOptions}.
     */
    public static final class Builder extends GeneratorContextOptions.Builder {
        private ApiClient configuration;

        /**
         * Sets the client configuration.
         *
         * @param value the client configuration
         * @return this builder
         */
        public Builder configuration(ApiClient value) {
            this.configuration = value;
            return this;
        }

        /**
         * The script base identifier.
         */
        @Override
        public Builder baseName(String value) {
            super.baseName(value);
            return this;
        }

        /**
         * The filesystem context (`native` or `memory`; default `native`).
         */
        @Override
        public Builder filesystem(FilesystemContext value) {
            super.filesystem(value);
            return this;
        }

        /**
         * The storyboard height in pixels (default `480`).
         */
        @Override
        public Builder height(Double value) {
            super.height(value);
            return this;
        }

        /**
         * The mapset root directory.
         */
        @Override
        public Builder mapsetPath(String value) {
            super.mapsetPath(value);
            return this;
        }

        /**
         * Whether the effect is marked multithreaded (default `true`).
         */
        @Override
        public Builder multithreaded(Boolean value) {
            super.multithreaded(value);
            return this;
        }

        /**
         * The script name.
         */
        @Override
        public Builder name(String value) {
            super.name(value);
            return this;
        }

        /**
         * The project root directory.
         */
        @Override
        public Builder projectPath(String value) {
            super.projectPath(value);
            return this;
        }

        /**
         * Optionally reseed the deterministic RNG.
         */
        @Override
        public Builder randomSeed(Long value) {
            super.randomSeed(value);
            return this;
        }

        /**
         * The storyboard folder name.
         */
        @Override
        public Builder storyboardFolder(String value) {
            super.storyboardFolder(value);
            return this;
        }

        /**
         * The storyboard width in pixels (default `640`).
         */
        @Override
        public Builder width(Double value) {
            super.width(value);
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        @Override
        public GeneratorOptions build() {
            return new GeneratorOptions(this);
        }
    }
}
