// Browser video export and probing through Mediabunny (WebCodecs).
//
// WASM cannot start ffmpeg, so in the browser the native library renders the
// storyboard frames and Mediabunny encodes and muxes them with the browser's own
// WebCodecs encoders. Mediabunny (MPL-2.0) is loaded on first use, so Node and
// CommonJS hosts that never export a video never load it.
import type * as Mediabunny from 'mediabunny';

import type { ProgressCallback } from '../runtime/progress.js';
import { reportHostProgress } from '../runtime/progress.js';
import type { MediaInfo, StoryboardVideoFrames, WebVideoSettings } from './types.js';

let loaded: Promise<typeof Mediabunny> | undefined;

function mediabunny(): Promise<typeof Mediabunny> {
  loaded ??= import('mediabunny');
  return loaded;
}

/** Whether this host has the WebCodecs encoders Mediabunny needs. */
export function hasWebCodecs(): boolean {
  return typeof (globalThis as { VideoEncoder?: unknown }).VideoEncoder === 'function';
}

function requireWebCodecs(): void {
  if (!hasWebCodecs()) {
    throw new Error(
      'Exporting a video in the browser needs the WebCodecs API (VideoEncoder), which this host lacks. Use a current Chromium, Firefox or Safari, or a native SDK (with ffmpeg) instead.'
    );
  }
}

function outputFormat(mb: typeof Mediabunny, container: WebVideoSettings['container']) {
  switch (container) {
    case 'mp4':
      return new mb.Mp4OutputFormat();
    case 'mov':
      return new mb.MovOutputFormat();
    case 'webm':
      return new mb.WebMOutputFormat();
    case 'mkv':
      return new mb.MkvOutputFormat();
  }
}

function quality(
  mb: typeof Mediabunny,
  bitrate: number | undefined,
  quantizer: number | undefined
): Mediabunny.Quality {
  if (bitrate === undefined && quantizer === undefined) return new mb.Quality('high');
  return new mb.Quality({
    ...(bitrate === undefined ? {} : { bitrate }),
    ...(quantizer === undefined ? {} : { quantizer }),
  });
}

/**
 * Encodes the rendered frames (and the trimmed audio track, if any) and returns
 * the file's bytes and metadata.
 */
export async function encodeVideo(
  frames: StoryboardVideoFrames,
  settings: WebVideoSettings,
  audio: Uint8Array | undefined,
  thumbnail?: Uint8Array,
  hitsounds?: Uint8Array,
  onProgress?: ProgressCallback
): Promise<{ bytes: Uint8Array; info: MediaInfo }> {
  requireWebCodecs();
  const mb = await mediabunny();
  const videoCodec = settings.videoCodec as Mediabunny.VideoCodec;
  if (!(await mb.canEncodeVideo(videoCodec, { width: frames.width, height: frames.height }))) {
    throw new Error(
      `This browser cannot encode ${settings.videoCodec} video at ${frames.width}x${frames.height}; pick another codec or size.`
    );
  }

  const target = new mb.BufferTarget();
  const output = new mb.Output({ format: outputFormat(mb, settings.container), target });
  const video = new mb.VideoSampleSource({
    codec: videoCodec,
    quality: quality(mb, settings.videoBitrate, settings.quantizer),
    ...(settings.hardwareAcceleration
      ? { hardwareAcceleration: settings.hardwareAcceleration }
      : {}),
  });
  output.addVideoTrack(video, { frameRate: frames.fps });
  const metadata = settings.metadata;
  const tags: Mediabunny.MetadataTags = {};
  if (metadata) {
    const title = metadata.title || metadata.titleUnicode;
    const artist = metadata.artist || metadata.artistUnicode;
    if (title) tags.title = title;
    if (artist) tags.artist = artist;
    if (artist) tags.albumArtist = artist;
    if (metadata.creator || metadata.version) {
      tags.comment = [metadata.creator, metadata.version && `(${metadata.version})`]
        .filter(Boolean)
        .join(' ');
    }
    if (metadata.source) tags.description = metadata.source;
    tags.raw = {
      ...(metadata.creator ? { creator: metadata.creator } : {}),
      ...(metadata.version ? { version: metadata.version } : {}),
      ...(metadata.source ? { source: metadata.source } : {}),
      ...(metadata.tags ? { tags: metadata.tags } : {}),
      ...(metadata.titleUnicode ? { title_unicode: metadata.titleUnicode } : {}),
      ...(metadata.artistUnicode ? { artist_unicode: metadata.artistUnicode } : {}),
      ...(metadata.beatmapId ? { beatmap_id: String(metadata.beatmapId) } : {}),
      ...(metadata.beatmapSetId ? { beatmap_set_id: String(metadata.beatmapSetId) } : {}),
    };
  }
  if (thumbnail && thumbnail.length > 0) {
    tags.images = [
      {
        data: thumbnail,
        mimeType: settings.thumbnailMimeType ?? 'image/png',
        kind: 'coverFront',
      },
    ];
  }
  if (Object.keys(tags).length > 0) output.setMetadataTags(tags);

  let input: Mediabunny.Input | undefined;
  let audioTrack: Mediabunny.InputAudioTrack | null = null;
  let audioSource: Mediabunny.AudioSampleSource | undefined;
  let audioBufferSource: Mediabunny.AudioBufferSource | undefined;
  let mixedBuffer: AudioBuffer | undefined;
  const hasHitsounds = Boolean(hitsounds && hitsounds.length > 0);
  const audioRate = settings.audioRate ?? 1;
  const useWebAudio = hasHitsounds || Math.abs(audioRate - 1) > 1e-9;
  const frameDuration = 1 / frames.fps;
  const end = frames.frameCount * frameDuration;
  if (useWebAudio && (audio || hasHitsounds)) {
    mixedBuffer = await mixSoundtrack(settings, end, audio, hitsounds);
    if (mixedBuffer) {
      audioBufferSource = new mb.AudioBufferSource({
        codec: settings.audioCodec as Mediabunny.AudioCodec,
        quality: quality(mb, settings.audioBitrate, undefined),
      });
      output.addAudioTrack(audioBufferSource);
    }
  } else if (audio) {
    input = new mb.Input({ source: new mb.BufferSource(audio), formats: mb.ALL_FORMATS });
    audioTrack = await input.getPrimaryAudioTrack();
    if (!audioTrack) throw new Error(`The audio file has no audio track: ${settings.audioPath}`);
    audioSource = new mb.AudioSampleSource({
      codec: settings.audioCodec as Mediabunny.AudioCodec,
      quality: quality(mb, settings.audioBitrate, undefined),
    });
    output.addAudioTrack(audioSource);
  }
  const hasAudioTrack = Boolean(audioBufferSource || audioTrack);

  await output.start();

  const encodeFrames = async (): Promise<void> => {
    const total = frames.frameCount;
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'encode', 0, total);
    for (let index = 0; index < total; index++) {
      const sample = new mb.VideoSample(frames.render(index), {
        format: 'RGBA',
        codedWidth: frames.width,
        codedHeight: frames.height,
        timestamp: index * frameDuration,
        duration: frameDuration,
      });
      try {
        await video.add(sample);
      } finally {
        sample.close();
      }
      reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'encode', index + 1, total);
    }
    video.close();
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'mux', 0, 1);
  };

  // The audio starting at `audioStart` (negative delays it for pre-roll),
  // shifted to video time zero and cut where the video ends (ffmpeg's
  // `-shortest`).
  const encodeAudio = async (): Promise<void> => {
    if (audioBufferSource) {
      if (mixedBuffer) await audioBufferSource.add(mixedBuffer);
      audioBufferSource.close();
      return;
    }
    if (!audioTrack || !audioSource) return;
    const audioStart = settings.audioStart ?? settings.start;
    const from = Math.max(0, audioStart);
    const until = audioStart + end;
    const sink = new mb.AudioSampleSink(audioTrack);
    if (until > from) {
      for await (const sample of sink.samples(from, until)) {
        try {
          sample.setTimestamp(sample.timestamp - audioStart);
          if (sample.timestamp >= 0 && sample.timestamp < end) await audioSource.add(sample);
        } finally {
          sample.close();
        }
      }
    }
    audioSource.close();
  };

  try {
    // Both tracks run at once so the muxer can interleave them.
    await Promise.all([encodeFrames(), encodeAudio()]);
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'mux', 0, 1);
    await output.finalize();
  } catch (error) {
    if (output.state !== 'finalized') await output.cancel();
    throw error;
  } finally {
    input?.dispose();
  }

  const buffer = target.buffer;
  if (!buffer) throw new Error('Mediabunny produced no output.');
  reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'complete', 1, 1, undefined, true);
  return {
    bytes: new Uint8Array(buffer),
    info: {
      duration: end,
      width: frames.width,
      height: frames.height,
      format: settings.container,
      videoCodec: settings.videoCodec,
      ...(hasAudioTrack ? { audioCodec: settings.audioCodec } : {}),
    },
  };
}

/** Mixes the soundtrack (trimmed/delayed by `audioStart`) with hitsounds. */
async function mixSoundtrack(
  settings: WebVideoSettings,
  duration: number,
  audio: Uint8Array | undefined,
  hitsounds: Uint8Array | undefined
): Promise<AudioBuffer | undefined> {
  const Offline = globalThis.OfflineAudioContext;
  const hasRate = Math.abs((settings.audioRate ?? 1) - 1) > 1e-9;
  if (typeof Offline !== 'function' && (hitsounds?.length || hasRate)) {
    throw new Error(
      'Mixing or rate-adjusting audio in the browser needs the Web Audio API (OfflineAudioContext).'
    );
  }
  const sampleRate = 44_100;
  const context = new Offline(2, Math.max(1, Math.ceil(duration * sampleRate)), sampleRate);
  const decode = async (bytes: Uint8Array): Promise<AudioBuffer> => {
    const copy = new Uint8Array(bytes);
    return await context.decodeAudioData(copy.buffer);
  };
  let mixed = false;
  if (audio) {
    const buffer = await decode(audio);
    const rate = Math.max(1e-6, settings.audioRate ?? 1);
    const audioStart = settings.audioStart ?? settings.start;
    const delay = Math.max(0, -audioStart / rate);
    const offset = Math.max(0, audioStart);
    const remaining = Math.max(0, duration - delay);
    if (remaining > 0 && offset < buffer.duration) {
      const source = context.createBufferSource();
      source.buffer = buffer;
      source.playbackRate.value = rate;
      source.connect(context.destination);
      const bufferDuration = Math.min(buffer.duration - offset, remaining * rate);
      source.start(delay, offset, bufferDuration);
      mixed = true;
    }
  }
  if (hitsounds && hitsounds.length > 0) {
    const buffer = await decode(hitsounds);
    const source = context.createBufferSource();
    source.buffer = buffer;
    source.connect(context.destination);
    source.start(0);
    mixed = true;
  }
  if (!mixed) return undefined;
  return await context.startRendering();
}

/** Reads a media file's container, size, duration and codecs (`Media.info`). */
export async function probe(bytes: Uint8Array): Promise<MediaInfo> {
  const mb = await mediabunny();
  const input = new mb.Input({ source: new mb.BufferSource(bytes), formats: mb.ALL_FORMATS });
  try {
    if (!(await input.canRead())) throw new Error('Unsupported or unreadable media file.');
    const [format, duration, video, audio] = await Promise.all([
      input.getFormat(),
      input.computeDuration(),
      input.getPrimaryVideoTrack(),
      input.getPrimaryAudioTrack(),
    ]);
    return {
      duration,
      width: video?.displayWidth ?? 0,
      height: video?.displayHeight ?? 0,
      format: format.name,
      ...(video?.codec ? { videoCodec: video.codec } : {}),
      ...(audio?.codec ? { audioCodec: audio.codec } : {}),
    };
  } finally {
    input.dispose();
  }
}
