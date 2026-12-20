package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AudioCodec;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.FrameImageFormat;
import moe.tochi.osbtk.model.GameplayOptions;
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
     * An optional beatmap model: its audio timeline, metadata, background,
     * hit objects and replay timing are used for the export.
     */
    public final Beatmap beatmap;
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
     * Embed the beatmap metadata as video metadata (default when a beatmap is
     * given).
     */
    public final Boolean embedMetadata;
    /**
     * Embed a thumbnail in the video (default when a beatmap or thumbnail is
     * available).
     */
    public final Boolean embedThumbnail;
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
     * The image format for `Media.exportStoryboardFrames` (default PNG).
     */
    public final FrameImageFormat format;
    /**
     * The frame rate (default `60`).
     */
    public final Double fps;
    /**
     * Gameplay rendering options and per-element visibility toggles.
     */
    public final GameplayOptions gameplay;
    /**
     * The output height in pixels.
     */
    public final Integer height;
    /**
     * Draw the beatmap's osu! hit objects (default when a beatmap is given).
     */
    public final Boolean hitobjects;
    /**
     * Enable gameplay hitsounds mixed into the soundtrack (default: enabled
     * when a beatmap is supplied). Samples come from `mapsetPath` when given,
     * otherwise from the skin.
     */
    public final Boolean hitsounds;
    /**
     * The JPEG quality for exported frames (`1`-`100`, default `90`).
     */
    public final Integer jpegQuality;
    /**
     * The mapset folder (or `.osz` archive / `.osu` file) used to load
     * beatmap hitsound samples and default audio/background assets.
     */
    public final String mapsetPath;
    /**
     * The output path: the video/GIF file, or the output directory for
     * exported frames.
     */
    public final String output;
    /**
     * The output directory for `Media.exportStoryboardFrames` (overrides
     * `output` when set).
     */
    public final String outputDir;
    /**
     * The output pixel format (default `yuv420p`).
     */
    public final PixelFormat pixelFormat;
    /**
     * The encoder speed/size trade-off (ffmpeg `-preset`; native only).
     */
    public final VideoPreset preset;
    /**
     * An `.osr` replay file whose cursor is rendered over the gameplay.
     */
    public final String replayPath;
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
     * Use the skin's hitsound samples instead of samples from `mapsetPath`
     * (default `false`).
     */
    public final Boolean skinHitsounds;
    /**
     * A skin folder path or `.osk` archive used to draw hit objects and
     * resolve skin hitsounds (default: the bundled Crystler -reloaded- skin).
     */
    public final String skinPath;
    /**
     * The start time in seconds (default: the beatmap audio timeline's start,
     * usually `0`; an explicit negative pre-roll starts at the storyboard's
     * first command).
     */
    public final Double start;
    /**
     * How much to darken the storyboard under the gameplay (`0` = none, `1` =
     * fully black); values above `1` are treated as percentages.
     */
    public final Double storyboardDim;
    /**
     * The `.osb` storyboard text.
     */
    public final String text;
    /**
     * An explicit thumbnail image path (default: the beatmap background, or a
     * frame at `PreviewTime + 5s` when available).
     */
    public final String thumbnailPath;
    /**
     * The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
     */
    public final Double thumbnailTime;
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
        this.beatmap = builder.beatmap;
        this.codec = builder.codec;
        this.crf = builder.crf;
        this.embedMetadata = builder.embedMetadata;
        this.embedThumbnail = builder.embedThumbnail;
        this.end = builder.end;
        this.ffmpegPath = builder.ffmpegPath;
        this.ffprobePath = builder.ffprobePath;
        this.format = builder.format;
        this.fps = builder.fps;
        this.gameplay = builder.gameplay;
        this.height = builder.height;
        this.hitobjects = builder.hitobjects;
        this.hitsounds = builder.hitsounds;
        this.jpegQuality = builder.jpegQuality;
        this.mapsetPath = builder.mapsetPath;
        this.output = builder.output;
        this.outputDir = builder.outputDir;
        this.pixelFormat = builder.pixelFormat;
        this.preset = builder.preset;
        this.replayPath = builder.replayPath;
        this.resolutionX = builder.resolutionX;
        this.resolutionY = builder.resolutionY;
        this.resourceDir = builder.resourceDir;
        this.skinHitsounds = builder.skinHitsounds;
        this.skinPath = builder.skinPath;
        this.start = builder.start;
        this.storyboardDim = builder.storyboardDim;
        this.text = builder.text;
        this.thumbnailPath = builder.thumbnailPath;
        this.thumbnailTime = builder.thumbnailTime;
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
        this.beatmap = null;
        this.codec = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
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
        this.beatmap = null;
        this.codec = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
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
        this.beatmap = null;
        this.codec = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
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
        this.beatmap = null;
        this.codec = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = null;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = null;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath, Double start) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, String thumbnailPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, String thumbnailPath, Double thumbnailTime) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, Beatmap beatmap, VideoCodec codec, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, String outputDir, PixelFormat pixelFormat, VideoPreset preset, String replayPath, Double resolutionX, Double resolutionY, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, String thumbnailPath, Double thumbnailTime, Integer videoBitrate) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.beatmap = beatmap;
        this.codec = codec;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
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
        private Beatmap beatmap;
        private VideoCodec codec;
        private Integer crf;
        private Boolean embedMetadata;
        private Boolean embedThumbnail;
        private Double end;
        private String ffmpegPath;
        private String ffprobePath;
        private FrameImageFormat format;
        private Double fps;
        private GameplayOptions gameplay;
        private Integer height;
        private Boolean hitobjects;
        private Boolean hitsounds;
        private Integer jpegQuality;
        private String mapsetPath;
        private String output;
        private String outputDir;
        private PixelFormat pixelFormat;
        private VideoPreset preset;
        private String replayPath;
        private Double resolutionX;
        private Double resolutionY;
        private String resourceDir;
        private Boolean skinHitsounds;
        private String skinPath;
        private Double start;
        private Double storyboardDim;
        private String text;
        private String thumbnailPath;
        private Double thumbnailTime;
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
         * An optional beatmap model: its audio timeline, metadata, background,
         * hit objects and replay timing are used for the export.
         */
        public Builder beatmap(Beatmap value) {
            this.beatmap = value;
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
         * Embed the beatmap metadata as video metadata (default when a beatmap is
         * given).
         */
        public Builder embedMetadata(Boolean value) {
            this.embedMetadata = value;
            return this;
        }

        /**
         * Embed a thumbnail in the video (default when a beatmap or thumbnail is
         * available).
         */
        public Builder embedThumbnail(Boolean value) {
            this.embedThumbnail = value;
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
         * The image format for `Media.exportStoryboardFrames` (default PNG).
         */
        public Builder format(FrameImageFormat value) {
            this.format = value;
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
         * Gameplay rendering options and per-element visibility toggles.
         */
        public Builder gameplay(GameplayOptions value) {
            this.gameplay = value;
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
         * Draw the beatmap's osu! hit objects (default when a beatmap is given).
         */
        public Builder hitobjects(Boolean value) {
            this.hitobjects = value;
            return this;
        }

        /**
         * Enable gameplay hitsounds mixed into the soundtrack (default: enabled
         * when a beatmap is supplied). Samples come from `mapsetPath` when given,
         * otherwise from the skin.
         */
        public Builder hitsounds(Boolean value) {
            this.hitsounds = value;
            return this;
        }

        /**
         * The JPEG quality for exported frames (`1`-`100`, default `90`).
         */
        public Builder jpegQuality(Integer value) {
            this.jpegQuality = value;
            return this;
        }

        /**
         * The mapset folder (or `.osz` archive / `.osu` file) used to load
         * beatmap hitsound samples and default audio/background assets.
         */
        public Builder mapsetPath(String value) {
            this.mapsetPath = value;
            return this;
        }

        /**
         * The output path: the video/GIF file, or the output directory for
         * exported frames.
         */
        public Builder output(String value) {
            this.output = value;
            return this;
        }

        /**
         * The output directory for `Media.exportStoryboardFrames` (overrides
         * `output` when set).
         */
        public Builder outputDir(String value) {
            this.outputDir = value;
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
         * An `.osr` replay file whose cursor is rendered over the gameplay.
         */
        public Builder replayPath(String value) {
            this.replayPath = value;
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
         * Use the skin's hitsound samples instead of samples from `mapsetPath`
         * (default `false`).
         */
        public Builder skinHitsounds(Boolean value) {
            this.skinHitsounds = value;
            return this;
        }

        /**
         * A skin folder path or `.osk` archive used to draw hit objects and
         * resolve skin hitsounds (default: the bundled Crystler -reloaded- skin).
         */
        public Builder skinPath(String value) {
            this.skinPath = value;
            return this;
        }

        /**
         * The start time in seconds (default: the beatmap audio timeline's start,
         * usually `0`; an explicit negative pre-roll starts at the storyboard's
         * first command).
         */
        public Builder start(Double value) {
            this.start = value;
            return this;
        }

        /**
         * How much to darken the storyboard under the gameplay (`0` = none, `1` =
         * fully black); values above `1` are treated as percentages.
         */
        public Builder storyboardDim(Double value) {
            this.storyboardDim = value;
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
         * An explicit thumbnail image path (default: the beatmap background, or a
         * frame at `PreviewTime + 5s` when available).
         */
        public Builder thumbnailPath(String value) {
            this.thumbnailPath = value;
            return this;
        }

        /**
         * The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
         */
        public Builder thumbnailTime(Double value) {
            this.thumbnailTime = value;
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
