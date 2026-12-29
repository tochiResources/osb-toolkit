package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A media probe request (`Media.info`).
 */
public final class MediaInfoOptions {
    /**
     * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
     * `ffmpeg`, then `PATH`).
     */
    public final String ffprobePath;
    /**
     * The media file to read.
     */
    public final String path;

    private MediaInfoOptions(Builder builder) {
        this.ffprobePath = builder.ffprobePath;
        this.path = builder.path;
    }

    /**
     * Creates options for `MediaInfoOptions` with positional values.
     */
    public MediaInfoOptions(String path) {
        java.util.Objects.requireNonNull(path, "path");
        this.ffprobePath = null;
        this.path = path;
    }

    /**
     * Creates options for `MediaInfoOptions` with positional values.
     */
    public MediaInfoOptions(String path, String ffprobePath) {
        java.util.Objects.requireNonNull(path, "path");
        this.ffprobePath = ffprobePath;
        this.path = path;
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
     * Builder for {@link MediaInfoOptions}.
     */
    public static final class Builder {
        private String ffprobePath;
        private String path;

        /**
         * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
         * `ffmpeg`, then `PATH`).
         */
        public Builder ffprobePath(String value) {
            this.ffprobePath = value;
            return this;
        }

        /**
         * The media file to read.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MediaInfoOptions build() {
            java.util.Objects.requireNonNull(path, "path");
            return new MediaInfoOptions(this);
        }
    }
}
