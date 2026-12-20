// Browser video export and probing through Mediabunny (WebCodecs).
//
// WASM cannot start ffmpeg, so in the browser the native library renders the
// storyboard frames and Mediabunny encodes and muxes them with the browser's own
// WebCodecs encoders. Mediabunny (MPL-2.0) is loaded on first use, so Node and
// CommonJS hosts that never export a video never load it.
import type * as Mediabunny from 'mediabunny';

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
  audio: Uint8Array | undefined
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
  });
  output.addVideoTrack(video, { frameRate: frames.fps });

  let input: Mediabunny.Input | undefined;
  let audioTrack: Mediabunny.InputAudioTrack | null = null;
  let audioSource: Mediabunny.AudioSampleSource | undefined;
  if (audio) {
    input = new mb.Input({ source: new mb.BufferSource(audio), formats: mb.ALL_FORMATS });
    audioTrack = await input.getPrimaryAudioTrack();
    if (!audioTrack) throw new Error(`The audio file has no audio track: ${settings.audioPath}`);
    audioSource = new mb.AudioSampleSource({
      codec: settings.audioCodec as Mediabunny.AudioCodec,
      quality: quality(mb, settings.audioBitrate, undefined),
    });
    output.addAudioTrack(audioSource);
  }

  await output.start();
  const frameDuration = 1 / frames.fps;
  const end = frames.frameCount * frameDuration;

  const encodeFrames = async (): Promise<void> => {
    for (let index = 0; index < frames.frameCount; index++) {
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
    }
    video.close();
  };

  // The audio from `start`, shifted to begin at 0 and cut where the video ends
  // (ffmpeg's `-shortest`).
  const encodeAudio = async (): Promise<void> => {
    if (!audioTrack || !audioSource) return;
    const sink = new mb.AudioSampleSink(audioTrack);
    for await (const sample of sink.samples(settings.start, settings.start + end)) {
      try {
        sample.setTimestamp(sample.timestamp - settings.start);
        if (sample.timestamp >= 0 && sample.timestamp < end) await audioSource.add(sample);
      } finally {
        sample.close();
      }
    }
    audioSource.close();
  };

  try {
    // Both tracks run at once so the muxer can interleave them.
    await Promise.all([encodeFrames(), encodeAudio()]);
    await output.finalize();
  } catch (error) {
    if (output.state !== 'finalized') await output.cancel();
    throw error;
  } finally {
    input?.dispose();
  }

  const buffer = target.buffer;
  if (!buffer) throw new Error('Mediabunny produced no output.');
  return {
    bytes: new Uint8Array(buffer),
    info: {
      duration: end,
      width: frames.width,
      height: frames.height,
      format: settings.container,
      videoCodec: settings.videoCodec,
      ...(audioTrack ? { audioCodec: settings.audioCodec } : {}),
    },
  };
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
