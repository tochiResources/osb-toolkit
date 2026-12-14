package moe.tochi.osbtk.client;

import java.util.List;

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

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Integer maxWidth;
        private String output;
        private Integer padding;
        private List<String> paths;

        public Builder maxWidth(Integer value) {
            this.maxWidth = value;
            return this;
        }

        public Builder output(String value) {
            this.output = value;
            return this;
        }

        public Builder padding(Integer value) {
            this.padding = value;
            return this;
        }

        public Builder paths(List<String> value) {
            this.paths = value;
            return this;
        }

        public AtlasOptions build() {
            java.util.Objects.requireNonNull(maxWidth, "maxWidth");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(paths, "paths");
            return new AtlasOptions(this);
        }
    }
}
