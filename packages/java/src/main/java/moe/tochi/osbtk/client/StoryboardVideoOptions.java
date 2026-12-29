package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AudioCodec;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.ExportSegment;
import moe.tochi.osbtk.model.FrameImageFormat;
import moe.tochi.osbtk.model.GameplayOptions;
import moe.tochi.osbtk.model.PixelFormat;
import moe.tochi.osbtk.model.ProcessingBackend;
import moe.tochi.osbtk.model.ReplayMode;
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
     * Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).
     */
    public final ProcessingBackend backend;
    /**
     * An optional beatmap model: its audio timeline, metadata, background,
     * hit objects and replay timing are used for the export.
     */
    public final Beatmap beatmap;
    /**
     * The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
     * The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
     * `.mkv`, ...).
     */
    public final VideoCodec codec;
    /**
     * Explicit logical CPU core indices to use.
     */
    public final List<Integer> cpuCores;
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
     * Opacity of the whole gameplay composite (all hit objects, follow
     * points, overlays and the replay cursor grouped together), from `0`
     * (transparent) to `1` (opaque; default). The composite is flattened
     * before fading, so hit-object pieces never show through each other.
     */
    public final Double gameplayOpacity;
    /**
     * Preferred GPU adapter name substring.
     */
    public final String gpuAdapter;
    /**
     * Explicit GPU adapter index.
     */
    public final Integer gpuIndex;
    /**
     * Use GPU hardware acceleration for frame rendering when available (default `true`).
     */
    public final Boolean hardwareAcceleration;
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
     * Maximum CPU worker threads used while rendering frames.
     */
    public final Integer maxCpuCores;
    /**
     * Maximum number of GPU frames in flight.
     */
    public final Integer maxGpuFrames;
    /**
     * Maximum GPU VRAM budget in MiB.
     */
    public final Integer maxGpuVramMb;
    /**
     * Maximum CPU memory budget in MiB.
     */
    public final Integer maxMemoryMb;
    /**
     * Enabled osu!standard mods by acronym or name (for example `["HD",
     * "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
     * gameplay for storyboard showcases) when neither `replayPath` nor
     * `replayMode` is given; an empty list enables NoMod (visible gameplay).
     */
    public final List<String> mods;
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
     * How to produce cursor input when no `replayPath` is given (default:
     * generated by the active automation mod; an explicit `replayPath` wins).
     */
    public final ReplayMode replayMode;
    /**
     * An `.osr` replay file whose cursor is rendered over the gameplay.
     */
    public final String replayPath;
    /**
     * The storyboard playfield width in pixels (default `854`, the widescreen
     * field centered on `x = 320` with bounds `-107..747`).
     */
    public final Double resolutionX;
    /**
     * The storyboard playfield height in pixels (default `480`).
     */
    public final Double resolutionY;
    /**
     * The directory textures are resolved against.
     */
    public final String resourceDir;
    /**
     * Export several time ranges at once: one video/GIF file or frame
     * directory per segment. Each segment's missing `start`/`end` falls back
     * to the request's.
     */
    public final List<ExportSegment> segments;
    /**
     * Use the skin's hitsound samples instead of samples from `mapsetPath`
     * (default `false`).
     */
    public final Boolean skinHitsounds;
    /**
     * A skin folder path or `.osk` archive used to draw hit objects and
     * resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
     */
    public final String skinPath;
    /**
     * The start time in seconds in the beatmap/audio timeline (default: the
     * beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio
     * timeline or the storyboard's first command without one; negative
     * storyboard pre-roll is preserved by shifting).
     */
    public final Double start;
    /**
     * How much to darken the storyboard under the gameplay (`0` = none, `1` =
     * fully black); values above `1` are treated as percentages.
     */
    public final Double storyboardDim;
    /**
     * Opacity of the storyboard composite (all storyboard sprites grouped
     * together, above and below the gameplay layer), from `0` (transparent)
     * to `1` (opaque; default). The composite is flattened before fading.
     */
    public final Double storyboardOpacity;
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
     * `Media.exportStoryboardFrames` only: export just the frame at this time
     * in seconds (same timeline as `start`).
     */
    public final Double time;
    /**
     * `Media.exportStoryboardFrames` only: export just the frames at these
     * times in seconds (same timeline as `start`), one file each.
     */
    public final List<Double> times;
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
        this.backend = builder.backend;
        this.beatmap = builder.beatmap;
        this.codec = builder.codec;
        this.cpuCores = builder.cpuCores;
        this.crf = builder.crf;
        this.embedMetadata = builder.embedMetadata;
        this.embedThumbnail = builder.embedThumbnail;
        this.end = builder.end;
        this.ffmpegPath = builder.ffmpegPath;
        this.ffprobePath = builder.ffprobePath;
        this.format = builder.format;
        this.fps = builder.fps;
        this.gameplay = builder.gameplay;
        this.gameplayOpacity = builder.gameplayOpacity;
        this.gpuAdapter = builder.gpuAdapter;
        this.gpuIndex = builder.gpuIndex;
        this.hardwareAcceleration = builder.hardwareAcceleration;
        this.height = builder.height;
        this.hitobjects = builder.hitobjects;
        this.hitsounds = builder.hitsounds;
        this.jpegQuality = builder.jpegQuality;
        this.mapsetPath = builder.mapsetPath;
        this.maxCpuCores = builder.maxCpuCores;
        this.maxGpuFrames = builder.maxGpuFrames;
        this.maxGpuVramMb = builder.maxGpuVramMb;
        this.maxMemoryMb = builder.maxMemoryMb;
        this.mods = builder.mods;
        this.output = builder.output;
        this.outputDir = builder.outputDir;
        this.pixelFormat = builder.pixelFormat;
        this.preset = builder.preset;
        this.replayMode = builder.replayMode;
        this.replayPath = builder.replayPath;
        this.resolutionX = builder.resolutionX;
        this.resolutionY = builder.resolutionY;
        this.resourceDir = builder.resourceDir;
        this.segments = builder.segments;
        this.skinHitsounds = builder.skinHitsounds;
        this.skinPath = builder.skinPath;
        this.start = builder.start;
        this.storyboardDim = builder.storyboardDim;
        this.storyboardOpacity = builder.storyboardOpacity;
        this.text = builder.text;
        this.thumbnailPath = builder.thumbnailPath;
        this.thumbnailTime = builder.thumbnailTime;
        this.time = builder.time;
        this.times = builder.times;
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
        this.backend = null;
        this.beatmap = null;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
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
        this.backend = null;
        this.beatmap = null;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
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
        this.backend = null;
        this.beatmap = null;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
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
        this.backend = null;
        this.beatmap = null;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = null;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = null;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = null;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = null;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = null;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = null;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = null;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = null;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = null;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = null;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = null;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = null;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = null;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = null;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = null;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = null;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = null;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = null;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = null;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = null;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = null;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = null;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = null;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = null;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = null;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = null;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = null;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = null;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = null;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = null;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = null;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = null;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity, String thumbnailPath) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = null;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity, String thumbnailPath, Double thumbnailTime) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
        this.time = null;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity, String thumbnailPath, Double thumbnailTime, Double time) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
        this.time = time;
        this.times = null;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity, String thumbnailPath, Double thumbnailTime, Double time, List<Double> times) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
        this.time = time;
        this.times = times;
        this.videoBitrate = null;
        this.width = width;
    }

    /**
     * Creates options for `StoryboardVideoOptions` with positional values.
     */
    public StoryboardVideoOptions(String text, String resourceDir, String output, Integer width, Integer height, Integer audioBitrate, AudioCodec audioCodec, String audioPath, ProcessingBackend backend, Beatmap beatmap, VideoCodec codec, List<Integer> cpuCores, Integer crf, Boolean embedMetadata, Boolean embedThumbnail, Double end, String ffmpegPath, String ffprobePath, FrameImageFormat format, Double fps, GameplayOptions gameplay, Double gameplayOpacity, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, Boolean hitobjects, Boolean hitsounds, Integer jpegQuality, String mapsetPath, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, List<String> mods, String outputDir, PixelFormat pixelFormat, VideoPreset preset, ReplayMode replayMode, String replayPath, Double resolutionX, Double resolutionY, List<ExportSegment> segments, Boolean skinHitsounds, String skinPath, Double start, Double storyboardDim, Double storyboardOpacity, String thumbnailPath, Double thumbnailTime, Double time, List<Double> times, Integer videoBitrate) {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(resourceDir, "resourceDir");
        java.util.Objects.requireNonNull(output, "output");
        java.util.Objects.requireNonNull(width, "width");
        java.util.Objects.requireNonNull(height, "height");
        this.audioBitrate = audioBitrate;
        this.audioCodec = audioCodec;
        this.audioPath = audioPath;
        this.backend = backend;
        this.beatmap = beatmap;
        this.codec = codec;
        this.cpuCores = cpuCores;
        this.crf = crf;
        this.embedMetadata = embedMetadata;
        this.embedThumbnail = embedThumbnail;
        this.end = end;
        this.ffmpegPath = ffmpegPath;
        this.ffprobePath = ffprobePath;
        this.format = format;
        this.fps = fps;
        this.gameplay = gameplay;
        this.gameplayOpacity = gameplayOpacity;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.height = height;
        this.hitobjects = hitobjects;
        this.hitsounds = hitsounds;
        this.jpegQuality = jpegQuality;
        this.mapsetPath = mapsetPath;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.mods = mods;
        this.output = output;
        this.outputDir = outputDir;
        this.pixelFormat = pixelFormat;
        this.preset = preset;
        this.replayMode = replayMode;
        this.replayPath = replayPath;
        this.resolutionX = resolutionX;
        this.resolutionY = resolutionY;
        this.resourceDir = resourceDir;
        this.segments = segments;
        this.skinHitsounds = skinHitsounds;
        this.skinPath = skinPath;
        this.start = start;
        this.storyboardDim = storyboardDim;
        this.storyboardOpacity = storyboardOpacity;
        this.text = text;
        this.thumbnailPath = thumbnailPath;
        this.thumbnailTime = thumbnailTime;
        this.time = time;
        this.times = times;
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
        private ProcessingBackend backend;
        private Beatmap beatmap;
        private VideoCodec codec;
        private List<Integer> cpuCores;
        private Integer crf;
        private Boolean embedMetadata;
        private Boolean embedThumbnail;
        private Double end;
        private String ffmpegPath;
        private String ffprobePath;
        private FrameImageFormat format;
        private Double fps;
        private GameplayOptions gameplay;
        private Double gameplayOpacity;
        private String gpuAdapter;
        private Integer gpuIndex;
        private Boolean hardwareAcceleration;
        private Integer height;
        private Boolean hitobjects;
        private Boolean hitsounds;
        private Integer jpegQuality;
        private String mapsetPath;
        private Integer maxCpuCores;
        private Integer maxGpuFrames;
        private Integer maxGpuVramMb;
        private Integer maxMemoryMb;
        private List<String> mods;
        private String output;
        private String outputDir;
        private PixelFormat pixelFormat;
        private VideoPreset preset;
        private ReplayMode replayMode;
        private String replayPath;
        private Double resolutionX;
        private Double resolutionY;
        private String resourceDir;
        private List<ExportSegment> segments;
        private Boolean skinHitsounds;
        private String skinPath;
        private Double start;
        private Double storyboardDim;
        private Double storyboardOpacity;
        private String text;
        private String thumbnailPath;
        private Double thumbnailTime;
        private Double time;
        private List<Double> times;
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
         * Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).
         */
        public Builder backend(ProcessingBackend value) {
            this.backend = value;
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
         * `.mkv`, ...).
         */
        public Builder codec(VideoCodec value) {
            this.codec = value;
            return this;
        }

        /**
         * Explicit logical CPU core indices to use.
         */
        public Builder cpuCores(List<Integer> value) {
            this.cpuCores = value;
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
         * Opacity of the whole gameplay composite (all hit objects, follow
         * points, overlays and the replay cursor grouped together), from `0`
         * (transparent) to `1` (opaque; default). The composite is flattened
         * before fading, so hit-object pieces never show through each other.
         */
        public Builder gameplayOpacity(Double value) {
            this.gameplayOpacity = value;
            return this;
        }

        /**
         * Preferred GPU adapter name substring.
         */
        public Builder gpuAdapter(String value) {
            this.gpuAdapter = value;
            return this;
        }

        /**
         * Explicit GPU adapter index.
         */
        public Builder gpuIndex(Integer value) {
            this.gpuIndex = value;
            return this;
        }

        /**
         * Use GPU hardware acceleration for frame rendering when available (default `true`).
         */
        public Builder hardwareAcceleration(Boolean value) {
            this.hardwareAcceleration = value;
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
         * Maximum CPU worker threads used while rendering frames.
         */
        public Builder maxCpuCores(Integer value) {
            this.maxCpuCores = value;
            return this;
        }

        /**
         * Maximum number of GPU frames in flight.
         */
        public Builder maxGpuFrames(Integer value) {
            this.maxGpuFrames = value;
            return this;
        }

        /**
         * Maximum GPU VRAM budget in MiB.
         */
        public Builder maxGpuVramMb(Integer value) {
            this.maxGpuVramMb = value;
            return this;
        }

        /**
         * Maximum CPU memory budget in MiB.
         */
        public Builder maxMemoryMb(Integer value) {
            this.maxMemoryMb = value;
            return this;
        }

        /**
         * Enabled osu!standard mods by acronym or name (for example `["HD",
         * "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
         * gameplay for storyboard showcases) when neither `replayPath` nor
         * `replayMode` is given; an empty list enables NoMod (visible gameplay).
         */
        public Builder mods(List<String> value) {
            this.mods = value;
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
         * How to produce cursor input when no `replayPath` is given (default:
         * generated by the active automation mod; an explicit `replayPath` wins).
         */
        public Builder replayMode(ReplayMode value) {
            this.replayMode = value;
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
         * The storyboard playfield width in pixels (default `854`, the widescreen
         * field centered on `x = 320` with bounds `-107..747`).
         */
        public Builder resolutionX(Double value) {
            this.resolutionX = value;
            return this;
        }

        /**
         * The storyboard playfield height in pixels (default `480`).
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
         * Export several time ranges at once: one video/GIF file or frame
         * directory per segment. Each segment's missing `start`/`end` falls back
         * to the request's.
         */
        public Builder segments(List<ExportSegment> value) {
            this.segments = value;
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
         * resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
         */
        public Builder skinPath(String value) {
            this.skinPath = value;
            return this;
        }

        /**
         * The start time in seconds in the beatmap/audio timeline (default: the
         * beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio
         * timeline or the storyboard's first command without one; negative
         * storyboard pre-roll is preserved by shifting).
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
         * Opacity of the storyboard composite (all storyboard sprites grouped
         * together, above and below the gameplay layer), from `0` (transparent)
         * to `1` (opaque; default). The composite is flattened before fading.
         */
        public Builder storyboardOpacity(Double value) {
            this.storyboardOpacity = value;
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
         * `Media.exportStoryboardFrames` only: export just the frame at this time
         * in seconds (same timeline as `start`).
         */
        public Builder time(Double value) {
            this.time = value;
            return this;
        }

        /**
         * `Media.exportStoryboardFrames` only: export just the frames at these
         * times in seconds (same timeline as `start`), one file each.
         */
        public Builder times(List<Double> value) {
            this.times = value;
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
