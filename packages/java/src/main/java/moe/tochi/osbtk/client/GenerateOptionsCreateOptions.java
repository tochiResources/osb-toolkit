package moe.tochi.osbtk.client;

import moe.tochi.osbtk.model.AeProjectionMode;
import moe.tochi.osbtk.model.CommandLoop;
import moe.tochi.osbtk.model.CommandOffset;
import moe.tochi.osbtk.model.CommandSampling;
import moe.tochi.osbtk.model.EasingBake;
import moe.tochi.osbtk.model.EasingIntensity;
import moe.tochi.osbtk.model.GenerateFilter;
import moe.tochi.osbtk.model.OcclusionOptions;
import moe.tochi.osbtk.model.ProcessingBackend;
import java.util.List;
import java.util.Map;

/**
 * `Generator.createGenerateOptions`: build generate options.
 */
public final class GenerateOptionsCreateOptions {
    /**
     * Use Adobe After Effects disk-cache composition frames (default true).
     */
    public final Boolean adobeDiskCache;
    /**
     * Additional Adobe After Effects disk-cache folders to search.
     */
    public final List<String> adobeDiskCacheDirectories;
    /**
     * Adobe After Effects disk-cache folder (created when missing).
     */
    public final String adobeDiskCacheDirectory;
    /**
     * Render resolution multiplier for generated animation frames.
     */
    public final Double animationScale;
    /**
     * Processing backend preference (`auto`/`cpu`/`gpu`).
     */
    public final ProcessingBackend backend;
    /**
     * Cache generated results in the shared memory/disk cache (true by
     * default; false disables cache reads and writes).
     */
    public final Boolean cache;
    /**
     * Cache folder paths.
     */
    public final List<String> cacheDirectories;
    /**
     * Explicit logical CPU core indices.
     */
    public final List<Integer> cpuCores;
    /**
     * Store generated artifacts in a disk cache.
     */
    public final Boolean diskCache;
    /**
     * Converts selected easings into sampled linear commands (disabled by default).
     */
    public final EasingBake easingBake;
    /**
     * Easing intensities, from `Generator.createEasingIntensity`.
     */
    public final List<EasingIntensity> easingIntensities;
    /**
     * What to drop, from `Generator.createGenerateFilter`.
     */
    public final GenerateFilter exclude;
    /**
     * Preferred GPU adapter name substring.
     */
    public final String gpuAdapter;
    /**
     * Explicit GPU adapter index.
     */
    public final Integer gpuIndex;
    /**
     * Enable GPU hardware acceleration where available (default true; false
     * forces CPU processing and reports GPU-only effects as skipped).
     */
    public final Boolean hardwareAcceleration;
    /**
     * What to keep, from `Generator.createGenerateFilter`.
     */
    public final GenerateFilter include;
    /**
     * Loop groups, from `Generator.createCommandLoop`.
     */
    public final List<CommandLoop> loops;
    /**
     * Maximum CPU worker threads.
     */
    public final Integer maxCpuCores;
    /**
     * Maximum GPU frames allowed in flight.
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
     * Generate concurrently with multiple threads (default `true`).
     */
    public final Boolean multithreaded;
    /**
     * Occlusion culling / hidden-surface removal / visible-surface
     * determination options applied to the bake.
     */
    public final OcclusionOptions occlusion;
    /**
     * Time offsets, from `Generator.createCommandOffset`.
     */
    public final List<CommandOffset> offsets;
    /**
     * How 3D layers and cameras are projected (`auto`/`flat2d`/
     * `orthographic`/`perspective`).
     */
    public final AeProjectionMode projection;
    /**
     * Fade/clip layers near or behind the camera (default true).
     */
    public final Boolean projectionDepthFade;
    /**
     * Perspective-correctly warp baked 3D textures into screen space (default
     * true).
     */
    public final Boolean projectionWarp;
    /**
     * The command sampling, from `Generator.createSampling`.
     */
    public final CommandSampling sampling;
    /**
     * Render resolution multiplier for generated sprites.
     */
    public final Double spriteScale;
    /**
     * The sample step in milliseconds for baked objects.
     */
    public final Double timeStep;

    private GenerateOptionsCreateOptions(Builder builder) {
        this.adobeDiskCache = builder.adobeDiskCache;
        this.adobeDiskCacheDirectories = builder.adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = builder.adobeDiskCacheDirectory;
        this.animationScale = builder.animationScale;
        this.backend = builder.backend;
        this.cache = builder.cache;
        this.cacheDirectories = builder.cacheDirectories;
        this.cpuCores = builder.cpuCores;
        this.diskCache = builder.diskCache;
        this.easingBake = builder.easingBake;
        this.easingIntensities = builder.easingIntensities;
        this.exclude = builder.exclude;
        this.gpuAdapter = builder.gpuAdapter;
        this.gpuIndex = builder.gpuIndex;
        this.hardwareAcceleration = builder.hardwareAcceleration;
        this.include = builder.include;
        this.loops = builder.loops;
        this.maxCpuCores = builder.maxCpuCores;
        this.maxGpuFrames = builder.maxGpuFrames;
        this.maxGpuVramMb = builder.maxGpuVramMb;
        this.maxMemoryMb = builder.maxMemoryMb;
        this.multithreaded = builder.multithreaded;
        this.occlusion = builder.occlusion;
        this.offsets = builder.offsets;
        this.projection = builder.projection;
        this.projectionDepthFade = builder.projectionDepthFade;
        this.projectionWarp = builder.projectionWarp;
        this.sampling = builder.sampling;
        this.spriteScale = builder.spriteScale;
        this.timeStep = builder.timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions() {
        this.adobeDiskCache = null;
        this.adobeDiskCacheDirectories = null;
        this.adobeDiskCacheDirectory = null;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = null;
        this.spriteScale = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling) {
        this.adobeDiskCache = null;
        this.adobeDiskCacheDirectories = null;
        this.adobeDiskCacheDirectory = null;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = null;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep) {
        this.adobeDiskCache = null;
        this.adobeDiskCacheDirectories = null;
        this.adobeDiskCacheDirectory = null;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = null;
        this.adobeDiskCacheDirectory = null;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = null;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = null;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = null;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = null;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = null;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = null;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = null;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = null;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = null;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = null;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = null;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = null;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = null;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = null;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = null;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = null;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = null;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = null;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = null;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = null;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = null;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = null;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion, List<CommandOffset> offsets) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = offsets;
        this.projection = null;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion, List<CommandOffset> offsets, AeProjectionMode projection) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = offsets;
        this.projection = projection;
        this.projectionDepthFade = null;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion, List<CommandOffset> offsets, AeProjectionMode projection, Boolean projectionDepthFade) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = offsets;
        this.projection = projection;
        this.projectionDepthFade = projectionDepthFade;
        this.projectionWarp = null;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion, List<CommandOffset> offsets, AeProjectionMode projection, Boolean projectionDepthFade, Boolean projectionWarp) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = offsets;
        this.projection = projection;
        this.projectionDepthFade = projectionDepthFade;
        this.projectionWarp = projectionWarp;
        this.sampling = sampling;
        this.spriteScale = null;
        this.timeStep = timeStep;
    }

    /**
     * Creates options for `GenerateOptionsCreateOptions` with positional values.
     */
    public GenerateOptionsCreateOptions(CommandSampling sampling, Double timeStep, Boolean adobeDiskCache, List<String> adobeDiskCacheDirectories, String adobeDiskCacheDirectory, Double animationScale, ProcessingBackend backend, Boolean cache, List<String> cacheDirectories, List<Integer> cpuCores, Boolean diskCache, EasingBake easingBake, List<EasingIntensity> easingIntensities, GenerateFilter exclude, String gpuAdapter, Integer gpuIndex, Boolean hardwareAcceleration, GenerateFilter include, List<CommandLoop> loops, Integer maxCpuCores, Integer maxGpuFrames, Integer maxGpuVramMb, Integer maxMemoryMb, Boolean multithreaded, OcclusionOptions occlusion, List<CommandOffset> offsets, AeProjectionMode projection, Boolean projectionDepthFade, Boolean projectionWarp, Double spriteScale) {
        this.adobeDiskCache = adobeDiskCache;
        this.adobeDiskCacheDirectories = adobeDiskCacheDirectories;
        this.adobeDiskCacheDirectory = adobeDiskCacheDirectory;
        this.animationScale = animationScale;
        this.backend = backend;
        this.cache = cache;
        this.cacheDirectories = cacheDirectories;
        this.cpuCores = cpuCores;
        this.diskCache = diskCache;
        this.easingBake = easingBake;
        this.easingIntensities = easingIntensities;
        this.exclude = exclude;
        this.gpuAdapter = gpuAdapter;
        this.gpuIndex = gpuIndex;
        this.hardwareAcceleration = hardwareAcceleration;
        this.include = include;
        this.loops = loops;
        this.maxCpuCores = maxCpuCores;
        this.maxGpuFrames = maxGpuFrames;
        this.maxGpuVramMb = maxGpuVramMb;
        this.maxMemoryMb = maxMemoryMb;
        this.multithreaded = multithreaded;
        this.occlusion = occlusion;
        this.offsets = offsets;
        this.projection = projection;
        this.projectionDepthFade = projectionDepthFade;
        this.projectionWarp = projectionWarp;
        this.sampling = sampling;
        this.spriteScale = spriteScale;
        this.timeStep = timeStep;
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
     * Builder for {@link GenerateOptionsCreateOptions}.
     */
    public static final class Builder {
        private Boolean adobeDiskCache;
        private List<String> adobeDiskCacheDirectories;
        private String adobeDiskCacheDirectory;
        private Double animationScale;
        private ProcessingBackend backend;
        private Boolean cache;
        private List<String> cacheDirectories;
        private List<Integer> cpuCores;
        private Boolean diskCache;
        private EasingBake easingBake;
        private List<EasingIntensity> easingIntensities;
        private GenerateFilter exclude;
        private String gpuAdapter;
        private Integer gpuIndex;
        private Boolean hardwareAcceleration;
        private GenerateFilter include;
        private List<CommandLoop> loops;
        private Integer maxCpuCores;
        private Integer maxGpuFrames;
        private Integer maxGpuVramMb;
        private Integer maxMemoryMb;
        private Boolean multithreaded;
        private OcclusionOptions occlusion;
        private List<CommandOffset> offsets;
        private AeProjectionMode projection;
        private Boolean projectionDepthFade;
        private Boolean projectionWarp;
        private CommandSampling sampling;
        private Double spriteScale;
        private Double timeStep;

        /**
         * Use Adobe After Effects disk-cache composition frames (default true).
         */
        public Builder adobeDiskCache(Boolean value) {
            this.adobeDiskCache = value;
            return this;
        }

        /**
         * Additional Adobe After Effects disk-cache folders to search.
         */
        public Builder adobeDiskCacheDirectories(List<String> value) {
            this.adobeDiskCacheDirectories = value;
            return this;
        }

        /**
         * Adobe After Effects disk-cache folder (created when missing).
         */
        public Builder adobeDiskCacheDirectory(String value) {
            this.adobeDiskCacheDirectory = value;
            return this;
        }

        /**
         * Render resolution multiplier for generated animation frames.
         */
        public Builder animationScale(Double value) {
            this.animationScale = value;
            return this;
        }

        /**
         * Processing backend preference (`auto`/`cpu`/`gpu`).
         */
        public Builder backend(ProcessingBackend value) {
            this.backend = value;
            return this;
        }

        /**
         * Cache generated results in the shared memory/disk cache (true by
         * default; false disables cache reads and writes).
         */
        public Builder cache(Boolean value) {
            this.cache = value;
            return this;
        }

        /**
         * Cache folder paths.
         */
        public Builder cacheDirectories(List<String> value) {
            this.cacheDirectories = value;
            return this;
        }

        /**
         * Explicit logical CPU core indices.
         */
        public Builder cpuCores(List<Integer> value) {
            this.cpuCores = value;
            return this;
        }

        /**
         * Store generated artifacts in a disk cache.
         */
        public Builder diskCache(Boolean value) {
            this.diskCache = value;
            return this;
        }

        /**
         * Converts selected easings into sampled linear commands (disabled by default).
         */
        public Builder easingBake(EasingBake value) {
            this.easingBake = value;
            return this;
        }

        /**
         * Easing intensities, from `Generator.createEasingIntensity`.
         */
        public Builder easingIntensities(List<EasingIntensity> value) {
            this.easingIntensities = value;
            return this;
        }

        /**
         * What to drop, from `Generator.createGenerateFilter`.
         */
        public Builder exclude(GenerateFilter value) {
            this.exclude = value;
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
         * Enable GPU hardware acceleration where available (default true; false
         * forces CPU processing and reports GPU-only effects as skipped).
         */
        public Builder hardwareAcceleration(Boolean value) {
            this.hardwareAcceleration = value;
            return this;
        }

        /**
         * What to keep, from `Generator.createGenerateFilter`.
         */
        public Builder include(GenerateFilter value) {
            this.include = value;
            return this;
        }

        /**
         * Loop groups, from `Generator.createCommandLoop`.
         */
        public Builder loops(List<CommandLoop> value) {
            this.loops = value;
            return this;
        }

        /**
         * Maximum CPU worker threads.
         */
        public Builder maxCpuCores(Integer value) {
            this.maxCpuCores = value;
            return this;
        }

        /**
         * Maximum GPU frames allowed in flight.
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
         * Generate concurrently with multiple threads (default `true`).
         */
        public Builder multithreaded(Boolean value) {
            this.multithreaded = value;
            return this;
        }

        /**
         * Occlusion culling / hidden-surface removal / visible-surface
         * determination options applied to the bake.
         */
        public Builder occlusion(OcclusionOptions value) {
            this.occlusion = value;
            return this;
        }

        /**
         * Time offsets, from `Generator.createCommandOffset`.
         */
        public Builder offsets(List<CommandOffset> value) {
            this.offsets = value;
            return this;
        }

        /**
         * How 3D layers and cameras are projected (`auto`/`flat2d`/
         * `orthographic`/`perspective`).
         */
        public Builder projection(AeProjectionMode value) {
            this.projection = value;
            return this;
        }

        /**
         * Fade/clip layers near or behind the camera (default true).
         */
        public Builder projectionDepthFade(Boolean value) {
            this.projectionDepthFade = value;
            return this;
        }

        /**
         * Perspective-correctly warp baked 3D textures into screen space (default
         * true).
         */
        public Builder projectionWarp(Boolean value) {
            this.projectionWarp = value;
            return this;
        }

        /**
         * The command sampling, from `Generator.createSampling`.
         */
        public Builder sampling(CommandSampling value) {
            this.sampling = value;
            return this;
        }

        /**
         * Render resolution multiplier for generated sprites.
         */
        public Builder spriteScale(Double value) {
            this.spriteScale = value;
            return this;
        }

        /**
         * The sample step in milliseconds for baked objects.
         */
        public Builder timeStep(Double value) {
            this.timeStep = value;
            return this;
        }

        /**
         * Builds the options.
         *
         * @return the built options
         */
        public GenerateOptionsCreateOptions build() {
            return new GenerateOptionsCreateOptions(this);
        }
    }
}
