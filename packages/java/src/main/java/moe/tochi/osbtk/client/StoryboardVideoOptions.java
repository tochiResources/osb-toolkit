package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AudioCodec;
import moe.tochi.osbtk.model.PixelFormat;
import moe.tochi.osbtk.model.VideoCodec;
import moe.tochi.osbtk.model.VideoPreset;
import java.util.List;
import java.util.Map;

/**
 * A storyboard-to-video export request.
 */
public final class StoryboardVideoOptions {
    /**
     * The audio bitrate in kbit/s (unset: the encoder's default).
     */
    public final Integer audioBitrate;
    /**
     * The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
     */
    public final AudioCodec audioCodec;
    /**
     * An optional audio track to mux.
     */
    public final String audioPath;
    /**
     * The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
     * The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
     * `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264,
     * HEVC, VP8, VP9, AV1 or ProRes).
     */
    public final VideoCodec codec;
    /**
     * The constant-rate-factor quality (`0`-`51`; lower is better). In the
     * browser it is the encoder's quantizer.
     */
    public final Integer crf;
    /**
     * The end time in seconds (default: the last command's end time, even past the soundtrack).
     */
    public final Double end;
    /**
     * The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
     */
    public final String ffmpegPath;
    /**
     * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
     * `ffmpeg`, then `PATH`).
     */
    public final String ffprobePath;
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
    public final PixelFormat pixelFormat;
    /**
     * The encoder speed/size trade-off (ffmpeg `-preset`; native only).
     */
    public final VideoPreset preset;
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
     * The start time in seconds (default: the first command's start time, clamped to `0`).
     */
    public final Double start;
    /**
     * The `.osb` storyboard text.
     */
    public final String text;
    /**
     * The video bitrate in kbit/s (unset: quality-based, from `crf`).
     */
    public final Integer videoBitrate;
    /**
     * The output width in pixels.
     */
    public final Integer width;

    private StoryboardVideoOptions(Builder builder) {
        this.audioBitrate = builder.audioBitrate;
        this.audioCodec = builder.audioCodec;
        this.audioPath = builder.audioPath;
        this.codec = builder.codec;
        this.crf = builder.crf;
        this.end = builder.end;
        this.ffmpegPath = builder.ffmpegPath;
        this.ffprobePath = builder.ffprobePath;
        this.fps = builder.fps;
        this.height = builder.height;
        this.output = builder.output;
        this.pixelFormat = builder.pixelFormat;
        this.preset = builder.preset;
        this.resolutionX = builder.resolutionX;
        this.resolutionY = builder.resolutionY;
        this.resourceDir = builder.resourceDir;
        this.start = builder.start;
        this.text = builder.text;
        this.videoBitrate = builder.videoBitrate;
        this.width = builder.width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = null;
        this.audioCodec = null;
        this.audioPath = null;
        this.codec = null;
        this.crf = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = null;
        this.audioPath = null;
        this.codec = null;
        this.crf = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = null;
        this.codec = null;
        this.crf = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = null;
        this.crf = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = null;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = null;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = null;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat, VideoPreset preset) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat, VideoPreset preset, Double resolutionX) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.resolutionX = resolutionX;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat, VideoPreset preset, Double resolutionX, Double resolutionY) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.start = null;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat, VideoPreset preset, Double resolutionX, Double resolutionY, Double start) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.start = start;
        this.text = text;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, VideoCodec codec, Integer crf, Double end, String ffmpegPath, String ffprobePath, Double fps, PixelFormat pixelFormat, VideoPreset preset, Double resolutionX, Double resolutionY, Double start, Integer videoBitrate) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.codec = codec;
        this.crf = crf;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.fps = fps;
        this.height = height;
        this.output = output;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.start = start;
        this.text = text;
        this.videoBitrate = videoBitrate;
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
     * Builder for {@link StoryboardVideoOptions}.
     */
    public static final class Builder {
        private Integer audioBitrate;
        private AudioCodec audioCodec;
        private String audioPath;
        private VideoCodec codec;
        private Integer crf;
        private Double end;
        private String ffmpegPath;
        private String ffprobePath;
        private Double fps;
        private Integer height;
        private String output;
        private PixelFormat pixelFormat;
        private VideoPreset preset;
        private Double resolutionX;
        private Double resolutionY;
        private String resourceDir;
        private Double start;
        private String text;
        private Integer videoBitrate;
        private Integer width;

        /**
         * The audio bitrate in kbit/s (unset: the encoder's default).
         */
        public Builder audioBitrate(Integer value) {
            this.audioBitrate = value;
            return this;
        }

        /**
         * The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
         */
        public Builder audioCodec(AudioCodec value) {
            this.audioCodec = value;
            return this;
        }

        /**
         * An optional audio track to mux.
         */
        public Builder audioPath(String value) {
            this.audioPath = value;
            return this;
        }

        /**
         * The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
         * The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
         * `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264,
         * HEVC, VP8, VP9, AV1 or ProRes).
         */
        public Builder codec(VideoCodec value) {
            this.codec = value;
            return this;
        }

        /**
         * The constant-rate-factor quality (`0`-`51`; lower is better). In the
         * browser it is the encoder's quantizer.
         */
        public Builder crf(Integer value) {
            this.crf = value;
            return this;
        }

        /**
         * The end time in seconds (default: the last command's end time, even past the soundtrack).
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
         * The `ffprobe` executable for this call (default: `Media.setTools`, then next to
         * `ffmpeg`, then `PATH`).
         */
        public Builder ffprobePath(String value) {
            this.ffprobePath = value;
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
        public Builder pixelFormat(PixelFormat value) {
            this.pixelFormat = value;
            return this;
        }

        /**
         * The encoder speed/size trade-off (ffmpeg `-preset`; native only).
         */
        public Builder preset(VideoPreset value) {
            this.preset = value;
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
         * The start time in seconds (default: the first command's start time, clamped to `0`).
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
         * The video bitrate in kbit/s (unset: quality-based, from `crf`).
         */
        public Builder videoBitrate(Integer value) {
            this.videoBitrate = value;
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
