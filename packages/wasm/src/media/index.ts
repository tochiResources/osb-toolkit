// Host-agnostic media export and probing for the WASM SDK.
//
// The native library renders storyboard frames and resolves the encoding
// settings; the JavaScript host does the encoding: Mediabunny (WebCodecs) in
// the browser, the system ffmpeg on Node.
import { currentIOContext, createStoryboardVideo, invoke } from '../runtime/wasm.js';
import { reportHostProgress } from '../runtime/progress.js';
import type { ProgressCallback } from '../runtime/progress.js';
import type { IOFileHost } from '../types/index.js';
import type { Json } from '../types/runtime.js';
import {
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
import type {
  MediaInfo,
  MediaInfoRequest,
  StoryboardVideoExportRequest,
  WebVideoSettings,
} from './types.js';
import { encodeVideo as encodeWebVideo, probe } from './web.js';

export type {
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

function mediaHost(): IOFileHost {
  const host = (globalThis as { __osbtk_io?: IOFileHost }).__osbtk_io;
  if (!host) {
    throw new Error(
      'No IO host is installed; create a BrowserIO/NodeIO (or the JS SDK client) before exporting media.'
    );
  }
  return host;
}

async function exportInBrowser(
  request: StoryboardVideoExportRequest,
  onProgress?: ProgressCallback
): Promise<MediaInfo> {
  const frames = createStoryboardVideo(request);
  try {
    const settings = JSON.parse(frames.webSettings()) as WebVideoSettings;
    const host = mediaHost();
    const audio = settings.audioPath ? host.read(settings.audioPath) : undefined;
    const thumbnail = settings.thumbnailPath ? host.read(settings.thumbnailPath) : undefined;
    const hitsounds = settings.hitsoundPath ? host.read(settings.hitsoundPath) : undefined;
    const { bytes, info } = await encodeWebVideo(
      frames,
      settings,
      audio,
      thumbnail,
      hitsounds,
      onProgress
    );
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'write', 0, 1);
    host.write(settings.output, bytes);
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'complete', 1, 1, undefined, true);
    return info;
  } finally {
    frames.free();
  }
}

async function infoInBrowser(request: MediaInfoRequest, onProgress?: ProgressCallback): Promise<MediaInfo> {
  reportHostProgress(onProgress, 'Media.info', 'probe', 0, 1);
  const info = await probe(mediaHost().read(request.path));
  reportHostProgress(onProgress, 'Media.info', 'complete', 1, 1, undefined, true);
  return info;
}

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
    } catch {
      // Fall back to the host encoder when the pure-Rust codecs do not cover the request.
    }
  }
  return currentIOContext() === 'node'
    ? await exportWithFfmpeg(request, progress)
    : await exportInBrowser(request, progress);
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
    } catch {
      // Fall back to ffprobe/Mediabunny for formats the native probe does not recognize.
    }
  }
  if (currentIOContext() === 'node') {
    reportHostProgress(progress, 'Media.info', 'probe', 0, 1);
    const info = await probeWithFfprobe(request);
    reportHostProgress(progress, 'Media.info', 'complete', 1, 1, undefined, true);
    return info;
  }
  return await infoInBrowser(request, progress);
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

/** Extracts frames with the Node ffmpeg host (`Media.extractFrames`). */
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
  requireNodeMediaHost('Media.extractFrames');
  reportHostProgress(progress, 'Media.extractFrames', 'start', 0, 1);
  const result = extractFramesSync(request);
  reportHostProgress(progress, 'Media.extractFrames', 'complete', 1, 1, undefined, true);
  return result;
}

/** Encodes an image sequence with the Node ffmpeg host (`Media.encodeVideo`). */
export function encodeVideo(
  request: EncodeVideoExportRequest,
  onProgress?: ProgressCallback
): MediaInfo {
  const progress = onProgress ?? request.onProgress;
  if (currentIOContext() !== 'node') {
    const parent = browserParentDir(request.output);
    if (parent) browserMediaHost()?.createDirAll(parent);
  }
  requireNodeMediaHost('Media.encodeVideo');
  reportHostProgress(progress, 'Media.encodeVideo', 'start', 0, 1);
  const result = encodeVideoSync(request);
  reportHostProgress(progress, 'Media.encodeVideo', 'complete', 1, 1, undefined, true);
  return result;
}

/** Extracts audio with the Node ffmpeg host (`Media.extractAudio`). */
export function extractAudio(
  request: ExtractAudioExportRequest,
  onProgress?: ProgressCallback
): { ok: true } {
  const progress = onProgress ?? request.onProgress;
  if (currentIOContext() !== 'node') {
    const parent = browserParentDir(request.output);
    if (parent) browserMediaHost()?.createDirAll(parent);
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
