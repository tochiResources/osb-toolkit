package moe.tochi.osbtk.client;

import java.util.List;

/**
 * An image-sequence encoding request (frames -> video).
 */
public final class EncodeVideoOptions {
    /**
     * The video codec (default `libx264`).
     */
    public final String codec;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better).
     */
    public final Integer crf;
    /**
     * The frame rate.
     */
    public final Double fps;
    /**
     * The input filename pattern (e.g. `frames/frame_%04d.png`).
     */
    public final String inputPattern;
    /**
     * The output video path.
     */
    public final String output;
    /**
     * The output pixel format (default `yuv420p`).
     */
    public final String pixelFormat;

    private EncodeVideoOptions(Builder builder) {
        this.codec = builder.codec;
        this.crf = builder.crf;
        this.fps = builder.fps;
        this.inputPattern = builder.inputPattern;
        this.output = builder.output;
        this.pixelFormat = builder.pixelFormat;
    }

    /**
     * Creates options for `EncodeVideoOptions` with positional values.
     */
    public EncodeVideoOptions(String inputPattern, String output, Double fps) {
        java.util.Objects.requireNonNull(inputPattern, "inputPattern");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(fps, "fps");
        this.codec = null;
        this.crf = null;
        this.fps = fps;
        this.inputPattern = inputPattern;
        this.output = output;
        this.pixelFormat = null;
    }

    /**
     * Creates options for `EncodeVideoOptions` with positional values.
     */
    public EncodeVideoOptions(String inputPattern, String output, Double fps, String codec) {
        java.util.Objects.requireNonNull(inputPattern, "inputPattern");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(fps, "fps");
        this.codec = codec;
        this.crf = null;
        this.fps = fps;
        this.inputPattern = inputPattern;
        this.output = output;
        this.pixelFormat = null;
    }

    /**
     * Creates options for `EncodeVideoOptions` with positional values.
     */
    public EncodeVideoOptions(String inputPattern, String output, Double fps, String codec, Integer crf) {
        java.util.Objects.requireNonNull(inputPattern, "inputPattern");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(fps, "fps");
        this.codec = codec;
        this.crf = crf;
        this.fps = fps;
        this.inputPattern = inputPattern;
        this.output = output;
        this.pixelFormat = null;
    }

    /**
     * Creates options for `EncodeVideoOptions` with positional values.
     */
    public EncodeVideoOptions(String inputPattern, String output, Double fps, String codec, Integer crf, String pixelFormat) {
        java.util.Objects.requireNonNull(inputPattern, "inputPattern");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(fps, "fps");
        this.codec = codec;
        this.crf = crf;
        this.fps = fps;
        this.inputPattern = inputPattern;
        this.output = output;
        this.pixelFormat = pixelFormat;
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
     * Builder for {@link EncodeVideoOptions}.
     */
    public static final class Builder {
        private String codec;
        private Integer crf;
        private Double fps;
        private String inputPattern;
        private String output;
        private String pixelFormat;

        /**
         * The video codec (default `libx264`).
         */
        public Builder codec(String value) {
            this.codec = value;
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
         * The frame rate.
         */
        public Builder fps(Double value) {
            this.fps = value;
            return this;
        }

        /**
         * The input filename pattern (e.g. `frames/frame_%04d.png`).
         */
        public Builder inputPattern(String value) {
            this.inputPattern = value;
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
         * Builds the options.
         *
         * @return the built options
         */
        public EncodeVideoOptions build() {
            java.util.Objects.requireNonNull(fps, "fps");
            java.util.Objects.requireNonNull(inputPattern, "inputPattern");
            java.util.Objects.requireNonNull(output, "output");
            return new EncodeVideoOptions(this);
        }
    }
}
