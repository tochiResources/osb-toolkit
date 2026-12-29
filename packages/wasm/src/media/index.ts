import { reportHostProgress } from '../runtime/progress.js';
import type { ProgressCallback } from '../runtime/progress.js';
// Host-agnostic media export and probing for the WASM SDK.
//
// The native Rust library renders and encodes/decodes the media; the
// JavaScript host only supplies the filesystem and, for Node hosts only, an
// explicit ffmpeg/ffprobe fallback.
import { currentIOContext, invoke } from '../runtime/wasm.js';
import type { IOFileHost } from '../types/index.js';
import type { Json } from '../types/runtime.js';
import {
    configuredMediaTools,
    encodeVideoSync,
    exportStoryboardVideo as exportWithFfmpeg,
    extractAudioSync,
    extractFramesSync,
    findMediaTools,
    mediaInfo as probeWithFfprobe,
    type EncodeVideoExportRequest,
    type ExtractAudioExportRequest,
    type ExtractFramesExportRequest,
} from './node.js';
import type { MediaInfo, MediaInfoRequest, StoryboardVideoExportRequest } from './types.js';

export type {
    ExportSegment,
    ExportedSegment,
    GameplayElementTogglesRequest,
    GameplayOptionsRequest,
    MediaInfo,
    MediaInfoRequest,
    StoryboardVideoExportRequest,
    StoryboardVideoFrames,
    WebVideoMetadata,
    WebVideoSettings,
} from './types.js';
export type { EncodeVideoExportRequest, ExtractAudioExportRequest, ExtractFramesExportRequest };

function invokeMedia(request: Record<string, unknown>, onProgress?: ProgressCallback): Json {
    const result = invoke(request as Json, onProgress);
    if (
        typeof result === 'object' &&
        result !== null &&
        !Array.isArray(result) &&
        typeof (result as { error?: unknown }).error === 'string'
    ) {
        throw new Error((result as { error: string }).error);
    }
    return result;
}

/** Renders a storyboard to a video file and returns its metadata. */
export async function exportStoryboardVideo(
    request: StoryboardVideoExportRequest,
    onProgress?: ProgressCallback
): Promise<MediaInfo> {
    const progress = onProgress ?? request.onProgress;
    if (!request.ffmpegPath) {
        try {
            return invokeMedia(
                {
                    ...request,
                    op: 'Media.exportStoryboardVideo',
                },
                progress
            ) as unknown as MediaInfo;
        } catch (error) {
            if (currentIOContext() !== 'node' || !configuredMediaTools().ffmpeg) throw error;
            // Node hosts may use an explicitly configured ffmpeg for unsupported codecs.
        }
    }
    requireNodeMediaHost('Media.exportStoryboardVideo');
    return await exportWithFfmpeg(request, progress);
}

/** Reads a media file's container, stream and duration metadata. */
export async function mediaInfo(
    request: MediaInfoRequest,
    onProgress?: ProgressCallback
): Promise<MediaInfo> {
    const progress = onProgress ?? request.onProgress;
    if (!request.ffprobePath) {
        try {
            return invokeMedia(
                {
                    ...request,
                    op: 'Media.info',
                },
                progress
            ) as unknown as MediaInfo;
        } catch (error) {
            const configured = configuredMediaTools();
            if (currentIOContext() !== 'node' || (!configured.ffprobe && !configured.ffmpeg)) {
                throw error;
            }
            // Node hosts may use an explicitly configured ffprobe for unsupported formats.
        }
    }
    requireNodeMediaHost('Media.info');
    reportHostProgress(progress, 'Media.info', 'probe', 0, 1);
    const info = await probeWithFfprobe(request);
    reportHostProgress(progress, 'Media.info', 'complete', 1, 1, undefined, true);
    return info;
}

function browserMediaHost(): IOFileHost | undefined {
    return (globalThis as { __osbtk_io?: IOFileHost }).__osbtk_io;
}

function requireNodeMediaHost(feature: string): void {
    if (currentIOContext() !== 'node') {
        throw new Error(
            `${feature} needs a Node host with ffmpeg (or a native SDK); the browser cannot start media processes.`
        );
    }
}

function browserParentDir(path: string): string | undefined {
    const normalized = path.replaceAll('\\', '/');
    const slash = normalized.lastIndexOf('/');
    return slash <= 0 ? undefined : normalized.slice(0, slash);
}

/** Extracts frames with native Rust decoders, falling back to the Node ffmpeg host. */
export function extractFrames(
    request: ExtractFramesExportRequest,
    onProgress?: ProgressCallback
): {
    count: number;
    outputDir: string;
    pattern: string;
} {
    const progress = onProgress ?? request.onProgress;
    if (currentIOContext() !== 'node') {
        browserMediaHost()?.createDirAll(request.outputDir);
    }
    if (!request.ffmpegPath) {
        try {
            return invokeMedia(
                {
                    ...request,
                    op: 'Media.extractFrames',
                },
                progress
            ) as unknown as {
                count: number;
                outputDir: string;
                pattern: string;
            };
        } catch (error) {
            if (currentIOContext() !== 'node' || !configuredMediaTools().ffmpeg) throw error;
            // Fall back to the Node ffmpeg host for unsupported containers/codecs.
        }
    }
    requireNodeMediaHost('Media.extractFrames');
    reportHostProgress(progress, 'Media.extractFrames', 'start', 0, 1);
    const result = extractFramesSync(request);
    reportHostProgress(progress, 'Media.extractFrames', 'complete', 1, 1, undefined, true);
    return result;
}

/** Encodes an image sequence with native Rust codecs, falling back to the Node host. */
export function encodeVideo(
    request: EncodeVideoExportRequest,
    onProgress?: ProgressCallback
): MediaInfo {
    const progress = onProgress ?? request.onProgress;
    if (currentIOContext() !== 'node') {
        const parent = browserParentDir(request.output);
        if (parent) browserMediaHost()?.createDirAll(parent);
    }
    if (!request.ffmpegPath) {
        try {
            return invokeMedia(
                {
                    ...request,
                    op: 'Media.encodeVideo',
                },
                progress
            ) as unknown as MediaInfo;
        } catch (error) {
            if (currentIOContext() !== 'node' || !configuredMediaTools().ffmpeg) throw error;
            // Fall back to the Node ffmpeg host for unsupported codec/container combinations.
        }
    }
    requireNodeMediaHost('Media.encodeVideo');
    reportHostProgress(progress, 'Media.encodeVideo', 'start', 0, 1);
    const result = encodeVideoSync(request);
    reportHostProgress(progress, 'Media.encodeVideo', 'complete', 1, 1, undefined, true);
    return result;
}

/** Extracts an audio track with native decoding/encoding, falling back to the Node host. */
export function extractAudio(
    request: ExtractAudioExportRequest,
    onProgress?: ProgressCallback
): { ok: true } {
    const progress = onProgress ?? request.onProgress;
    if (currentIOContext() !== 'node') {
        const parent = browserParentDir(request.output);
        if (parent) browserMediaHost()?.createDirAll(parent);
    }
    if (!request.ffmpegPath) {
        try {
            invokeMedia(
                {
                    ...request,
                    op: 'Media.extractAudio',
                },
                progress
            );
            return { ok: true };
        } catch (error) {
            if (currentIOContext() !== 'node' || !configuredMediaTools().ffmpeg) throw error;
            // Fall back to the Node ffmpeg host for formats native decoding does not cover.
        }
    }
    requireNodeMediaHost('Media.extractAudio');
    reportHostProgress(progress, 'Media.extractAudio', 'start', 0, 1);
    const result = extractAudioSync(request);
    reportHostProgress(progress, 'Media.extractAudio', 'complete', 1, 1, undefined, true);
    return result;
}

/** Finds the media tools (`Media.findTools`) on Node, or reports none in the browser. */
export function findTools(): { ffmpeg?: string; ffprobe?: string } {
    if (currentIOContext() !== 'node') return {};
    try {
        return findMediaTools();
    } catch {
        return {};
    }
}
