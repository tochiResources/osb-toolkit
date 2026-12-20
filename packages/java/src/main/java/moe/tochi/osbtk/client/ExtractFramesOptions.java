package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.PixelFormat;
import java.util.List;
import java.util.Map;

/**
 * A frame-extraction request (video -> image sequence).
 */
public final class ExtractFramesOptions {
    /**
     * The maximum number of frames to extract.
     */
    public final Integer count;
    /**
     * The end time in seconds (exclusive).
     */
    public final Double end;
    /**
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    public final String ffmpegPath;
    /**
     * The sampling rate (frames per second); defaults to the source rate.
     */
    public final Double fps;
    /**
     * Scale frames to this height.
     */
    public final Integer height;
    /**
     * The input media path.
     */
    public final String input;
    /**
     * The directory to write frames into.
     */
    public final String outputDir;
    /**
     * The output pixel format (default `png` for frames).
     */
    public final PixelFormat pixelFormat;
    /**
     * The start time in seconds.
     */
    public final Double start;
    /**
     * Scale frames to this width.
     */
    public final Integer width;

    private ExtractFramesOptions(Builder builder) {
        this.count = builder.count;
        this.end = builder.end;
        this.ffmpegPath = builder.ffmpegPath;
        this.fps = builder.fps;
        this.height = builder.height;
        this.input = builder.input;
        this.outputDir = builder.outputDir;
        this.pixelFormat = builder.pixelFormat;
        this.start = builder.start;
        this.width = builder.width;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = null;
        this.end = null;
        this.ffmpegPath = null;
        this.fps = null;
        this.height = null;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = null;
        this.ffmpegPath = null;
        this.fps = null;
        this.height = null;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = null;
        this.fps = null;
        this.height = null;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = null;
        this.height = null;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath, Double fps) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = fps;
        this.height = null;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath, Double fps, Integer height) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = fps;
        this.height = height;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath, Double fps, Integer height, PixelFormat pixelFormat) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = fps;
        this.height = height;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.start = null;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath, Double fps, Integer height, PixelFormat pixelFormat, Double start) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = fps;
        this.height = height;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.start = start;
        this.width = null;
    }

    /**
     * Creates options for `ExtractFramesOptions` with positional values.
     */
    public ExtractFramesOptions(String input, String outputDir, Integer count, Double end, String ffmpegPath, Double fps, Integer height, PixelFormat pixelFormat, Double start, Integer width) {
        java.util.Objects.requireNonNull(input, "input");
        java.util.Objects.requireNonNull(outputDir, "outputDir");
        this.count = count;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.fps = fps;
        this.height = height;
        this.input = input;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.start = start;
        this.width = width;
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
     * Builder for {@link ExtractFramesOptions}.
     */
    public static final class Builder {
        private Integer count;
        private Double end;
        private String ffmpegPath;
        private Double fps;
        private Integer height;
        private String input;
        private String outputDir;
        private PixelFormat pixelFormat;
        private Double start;
        private Integer width;

        /**
         * The maximum number of frames to extract.
         */
        public Builder count(Integer value) {
            this.count = value;
            return this;
        }

        /**
         * The end time in seconds (exclusive).
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
         */
        public Builder ffmpegPath(String value) {
            this.ffmpegPath = value;
            return this;
        }

        /**
         * The sampling rate (frames per second); defaults to the source rate.
         */
        public Builder fps(Double value) {
            this.fps = value;
            return this;
        }

        /**
         * Scale frames to this height.
         */
        public Builder height(Integer value) {
            this.height = value;
            return this;
        }

        /**
         * The input media path.
         */
        public Builder input(String value) {
            this.input = value;
            return this;
        }

        /**
         * The directory to write frames into.
         */
        public Builder outputDir(String value) {
            this.outputDir = value;
            return this;
        }

        /**
         * The output pixel format (default `png` for frames).
         */
        public Builder pixelFormat(PixelFormat value) {
            this.pixelFormat = value;
            return this;
        }

        /**
         * The start time in seconds.
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * Scale frames to this width.
         */
        public Builder width(Integer value) {
            this.width = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public ExtractFramesOptions build() {
            java.util.Objects.requireNonNull(input, "input");
            java.util.Objects.requireNonNull(outputDir, "outputDir");
            return new ExtractFramesOptions(this);
        }
    }
}
