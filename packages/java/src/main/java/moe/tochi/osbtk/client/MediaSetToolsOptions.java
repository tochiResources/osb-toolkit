package moe.tochi.osbtk.client;

import java.util.List;
import java.util.Map;

/**
 * A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
 * media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
 */
public final class MediaSetToolsOptions {
    /**
     * The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     */
    public final String ffmpeg;
    /**
     * The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
     */
    public final String ffprobe;

    private MediaSetToolsOptions(Builder builder) {
        this.ffmpeg = builder.ffmpeg;
        this.ffprobe = builder.ffprobe;
    }

    /**
     * Creates options for `MediaSetToolsOptions` with positional values.
     */
    public MediaSetToolsOptions() {
        this.ffmpeg = null;
        this.ffprobe = null;
    }

    /**
     * Creates options for `MediaSetToolsOptions` with positional values.
     */
    public MediaSetToolsOptions(String ffmpeg) {
        this.ffmpeg = ffmpeg;
        this.ffprobe = null;
    }

    /**
     * Creates options for `MediaSetToolsOptions` with positional values.
     */
    public MediaSetToolsOptions(String ffmpeg, String ffprobe) {
        this.ffmpeg = ffmpeg;
        this.ffprobe = ffprobe;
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
     * Builder for {@link MediaSetToolsOptions}.
     */
    public static final class Builder {
        private String ffmpeg;
        private String ffprobe;

        /**
         * The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
         */
        public Builder ffmpeg(String value) {
            this.ffmpeg = value;
            return this;
        }

        /**
         * The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
         */
        public Builder ffprobe(String value) {
            this.ffprobe = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public MediaSetToolsOptions build() {
            return new MediaSetToolsOptions(this);
        }
    }
}
