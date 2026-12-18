package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A sprite-atlas packing request.
 */
public final class AtlasOptions {
    /**
     * The maximum atlas width in pixels.
     */
    public final Integer maxWidth;
    /**
     * The atlas output path.
     */
    public final String output;
    /**
     * The padding between frames in pixels (default `0`).
     */
    public final Integer padding;
    /**
     * The frame image paths.
     */
    public final List<String> paths;

    private AtlasOptions(Builder builder) {
        this.maxWidth = builder.maxWidth;
        this.output = builder.output;
        this.padding = builder.padding;
        this.paths = builder.paths;
    }

    /**
     * Creates options for `AtlasOptions` with positional values.
     */
    public AtlasOptions(List<String> paths, String output, Integer maxWidth) {
        java.util.Objects.requireNonNull(paths, "paths");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(maxWidth, "maxWidth");
        this.maxWidth = maxWidth;
        this.output = output;
        this.padding = null;
        this.paths = paths;
    }

    /**
     * Creates options for `AtlasOptions` with positional values.
     */
    public AtlasOptions(List<String> paths, String output, Integer maxWidth, Integer padding) {
        java.util.Objects.requireNonNull(paths, "paths");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(maxWidth, "maxWidth");
        this.maxWidth = maxWidth;
        this.output = output;
        this.padding = padding;
        this.paths = paths;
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
     * Builder for {@link AtlasOptions}.
     */
    public static final class Builder {
        private Integer maxWidth;
        private String output;
        private Integer padding;
        private List<String> paths;

        /**
         * The maximum atlas width in pixels.
         */
        public Builder maxWidth(Integer value) {
            this.maxWidth = value;
            return this;
        }

        /**
         * The atlas output path.
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The padding between frames in pixels (default `0`).
         */
        public Builder padding(Integer value) {
            this.padding = value;
            return this;
        }

        /**
         * The frame image paths.
         */
        public Builder paths(List<String> value) {
            this.paths = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public AtlasOptions build() {
            java.util.Objects.requireNonNull(maxWidth, "maxWidth");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(paths, "paths");
            return new AtlasOptions(this);
        }
    }
}
