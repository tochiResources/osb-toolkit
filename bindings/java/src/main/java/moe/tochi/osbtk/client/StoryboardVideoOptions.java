package moe.tochi.osbtk.client;

import java.util.List;

/**
 * A storyboard-to-video export request.
 */
public final class StoryboardVideoOptions {
    /**
     * An optional audio track to mux.
     */
    public final String audioPath;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better).
     */
    public final Integer crf;
    /**
     * The end time in seconds (defaults to the storyboard's duration).
     */
    public final Double end;
    /**
     * The frame rate (default `60`).
     */
    public final Double fps;
    /**
     * The output height in pixels.
     */
    public final Integer height;
    /**
     * The output video path.
     */
    public final String output;
    /**
     * The output pixel format (default `yuv420p`).
     */
    public final String pixelFormat;
    /**
     * The storyboard playfield width (default `640`).
     */
    public final Double resolutionX;
    /**
     * The storyboard playfield height (default `480`).
     */
    public final Double resolutionY;
    /**
     * The directory textures are resolved against.
     */
    public final String resourceDir;
    /**
     * The start time in seconds.
     */
    public final Double start;
    /**
     * The `.osb` storyboard text.
     */
    public final String text;
    /**
     * The output width in pixels.
     */
    public final Integer width;

    private StoryboardVideoOptions(Builder builder) {
        this.audioPath = builder.audioPath;
        this.crf = builder.crf;
        this.end = builder.end;
        this.fps = builder.fps;
        this.height = builder.height;
        this.output = builder.output;
        this.pixelFormat = builder.pixelFormat;
        this.resolutionX = builder.resolutionX;
        this.resolutionY = builder.resolutionY;
        this.resourceDir = builder.resourceDir;
        this.start = builder.start;
        this.text = builder.text;
        this.width = builder.width;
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
     * Builder for {@link StoryboardVideoOptions}.
     */
    public static final class Builder {
        private String audioPath;
        private Integer crf;
        private Double end;
        private Double fps;
        private Integer height;
        private String output;
        private String pixelFormat;
        private Double resolutionX;
        private Double resolutionY;
        private String resourceDir;
        private Double start;
        private String text;
        private Integer width;

        /**
         * An optional audio track to mux.
         */
        public Builder audioPath(String value) {
            this.audioPath = value;
            return this;
        }

        /**
         * The constant-rate-factor quality (`0`-`51`; lower is better).
         */
        public Builder crf(Integer value) {
            this.crf = value;
            return this;
        }

        /**
         * The end time in seconds (defaults to the storyboard's duration).
         */
        public Builder end(Double value) {
            this.end = value;
            return this;
        }

        /**
         * The frame rate (default `60`).
         */
        public Builder fps(Double value) {
            this.fps = value;
            return this;
        }

        /**
         * The output height in pixels.
         */
        public Builder height(Integer value) {
            this.height = value;
            return this;
        }

        /**
         * The output video path.
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The output pixel format (default `yuv420p`).
         */
        public Builder pixelFormat(String value) {
            this.pixelFormat = value;
            return this;
        }

        /**
         * The storyboard playfield width (default `640`).
         */
        public Builder resolutionX(Double value) {
            this.resolutionX = value;
            return this;
        }

        /**
         * The storyboard playfield height (default `480`).
         */
        public Builder resolutionY(Double value) {
            this.resolutionY = value;
            return this;
        }

        /**
         * The directory textures are resolved against.
         */
        public Builder resourceDir(String value) {
            this.resourceDir = value;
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
         * The `.osb` storyboard text.
         */
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * The output width in pixels.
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
        public StoryboardVideoOptions build() {
            java.util.Objects.requireNonNull(height, "height");
            java.util.Objects.requireNonNull(output, "output");
            java.util.Objects.requireNonNull(resourceDir, "resourceDir");
            java.util.Objects.requireNonNull(text, "text");
            java.util.Objects.requireNonNull(width, "width");
            return new StoryboardVideoOptions(this);
        }
    }
}
