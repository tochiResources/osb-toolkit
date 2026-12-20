// Host-agnostic media export and probing for the WASM SDK.
//
// The native library renders storyboard frames and resolves the encoding
// settings; the JavaScript host does the encoding: Mediabunny (WebCodecs) in
// the browser, the system ffmpeg on Node.
import { currentIOContext, createStoryboardVideo } from '../runtime/wasm.js';
import type { IOFileHost } from '../types/index.js';
import { exportStoryboardVideo as exportWithFfmpeg, mediaInfo as probeWithFfprobe } from './node.js';
import type {
  MediaInfo,
  MediaInfoRequest,
  StoryboardVideoExportRequest,
  WebVideoSettings,
} from './types.js';
import { encodeVideo, probe } from './web.js';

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

function mediaHost(): IOFileHost {
  const host = (globalThis as { __osbtk_io?: IOFileHost }).__osbtk_io;
  if (!host) {
    throw new Error(
      'No IO host is installed; create a BrowserIO/NodeIO (or the JS SDK client) before exporting media.'
    );
  }
  return host;
}

async function exportInBrowser(request: StoryboardVideoExportRequest): Promise<MediaInfo> {
  const frames = createStoryboardVideo(request);
  try {
    const settings = JSON.parse(frames.webSettings()) as WebVideoSettings;
    const host = mediaHost();
    const audio = settings.audioPath ? host.read(settings.audioPath) : undefined;
    const thumbnail = settings.thumbnailPath
      ? host.read(settings.thumbnailPath)
      : undefined;
    const hitsounds = settings.hitsoundPath
      ? host.read(settings.hitsoundPath)
      : undefined;
    const { bytes, info } = await encodeVideo(frames, settings, audio, thumbnail, hitsounds);
    host.write(settings.output, bytes);
    return info;
  } finally {
    frames.free();
  }
}

async function infoInBrowser(request: MediaInfoRequest): Promise<MediaInfo> {
  return await probe(mediaHost().read(request.path));
}

/** Renders a storyboard to a video file and returns its metadata. */
export async function exportStoryboardVideo(
  request: StoryboardVideoExportRequest
): Promise<MediaInfo> {
  return currentIOContext() === 'node'
    ? await exportWithFfmpeg(request)
    : await exportInBrowser(request);
}

/** Reads a media file's container, stream and duration metadata. */
export async function mediaInfo(request: MediaInfoRequest): Promise<MediaInfo> {
  return currentIOContext() === 'node'
    ? await probeWithFfprobe(request)
    : await infoInBrowser(request);
}
