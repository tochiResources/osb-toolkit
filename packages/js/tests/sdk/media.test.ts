import { spawnSync } from 'node:child_process';
import { existsSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { ShapeKind, client } from '../../src/index';

const hasFfmpeg = () =>
  spawnSync('ffmpeg', ['-version'], { stdio: 'ignore' }).status === 0 &&
  spawnSync('ffprobe', ['-version'], { stdio: 'ignore' }).status === 0;

const OSB = '[Events]\nSprite,Foreground,Centre,"dot.png",32,24\n F,0,0,400,1,1\n';

async function failureMessage(promise: Promise<unknown>): Promise<string> {
  try {
    await promise;
  } catch (error) {
    const response = (error as { response?: Response }).response;
    if (response) {
      const body = (await response.json()) as { error?: unknown };
      if (typeof body.error === 'string') return body.error;
    }
    return error instanceof Error ? error.message : String(error);
  }
  throw new Error('expected the call to fail');
}

async function renderDot(root: string): Promise<void> {
  await client.imageGen.renderShapes({
    width: 8,
    height: 8,
    output: join(root, 'dot.png'),
    shapes: [
      {
        kind: ShapeKind.Rect,
        center: { x: 4, y: 4 },
        size: { x: 8, y: 8 },
        fill: { r: 255, g: 64, b: 32, a: 255 },
      },
    ],
  });
}

describe('media video export (Node ffmpeg)', () => {
  it.skipIf(!hasFfmpeg())('exports a storyboard to .mp4 and probes it', async () => {
    const root = mkdtempSync(join(tmpdir(), 'osbtk-media-export-')).replaceAll('\\', '/');
    try {
      await renderDot(root);
      const output = join(root, 'out.mp4');
      const info = await client.media.exportStoryboardVideo(OSB, root, output, 64, 48, {
        fps: 5,
        end: 0.4,
        crf: 45,
        preset: 'ultrafast',
      });
      expect(existsSync(output)).toBe(true);
      expect(info.width).toBe(64);
      expect(info.height).toBe(48);
      expect(info.videoCodec).toBe('h264');
      expect(info.duration).toBeGreaterThan(0.2);
      expect(info.duration).toBeLessThan(0.8);

      const probed = await client.media.info(output);
      expect(probed.width).toBe(64);
      expect(probed.height).toBe(48);
      expect(probed.videoCodec).toBe('h264');
    } finally {
      rmSync(root, { recursive: true, force: true });
    }
  });

  it.skipIf(!hasFfmpeg())('exports storyboard GIF and PNG/JPEG frames', async () => {
    const root = mkdtempSync(join(tmpdir(), 'osbtk-media-frames-')).replaceAll('\\', '/');
    try {
      await renderDot(root);
      const pngDir = join(root, 'png');
      const png = await client.media.exportStoryboardFrames(OSB, root, pngDir, 32, 24, {
        fps: 5,
        end: 0.4,
        format: 'png',
      });
      expect(png.count).toBe(2);
      expect(png.pattern).toBe('frame_%04d.png');
      expect(existsSync(join(pngDir, 'frame_0000.png'))).toBe(true);
      expect(existsSync(join(pngDir, 'frame_0001.png'))).toBe(true);

      const jpgDir = join(root, 'jpg');
      const jpg = await client.media.exportStoryboardFrames(OSB, root, pngDir, 32, 24, {
        outputDir: jpgDir,
        fps: 5,
        end: 0.4,
        format: 'jpeg',
        jpegQuality: 80,
      });
      expect(jpg.pattern).toBe('frame_%04d.jpg');
      expect(existsSync(join(jpgDir, 'frame_0000.jpg'))).toBe(true);

      const gif = join(root, 'out.gif');
      const info = await client.media.exportStoryboardGIF(OSB, root, gif, 32, 24, {
        fps: 5,
        end: 0.4,
      });
      expect(info.format).toBe('gif');
      expect(info.width).toBe(32);
      expect(info.height).toBe(24);
      expect(existsSync(gif)).toBe(true);
    } finally {
      rmSync(root, { recursive: true, force: true });
    }
  });

  it('explains a missing ffmpeg path from the request', async () => {
    const error = await failureMessage(
      client.media.exportStoryboardVideo(OSB, tmpdir(), join(tmpdir(), 'missing.mp4'), 64, 48, {
        ffmpegPath: 'Z:/nowhere/ffmpeg.exe',
      })
    );
    expect(error).toMatch(/ffmpegPath.*Z:\/nowhere/);
  });

  it('uses the Media.setTools process setting for ffmpeg', async () => {
    try {
      await client.media.setTools({ ffmpeg: 'Z:/nowhere/ffmpeg.exe' });
      const error = await failureMessage(
        client.media.exportStoryboardVideo(OSB, tmpdir(), join(tmpdir(), 'missing.mp4'), 64, 48)
      );
      expect(error).toMatch(/Media\.setTools.*Z:\/nowhere/);
    } finally {
      await client.media.resetTools();
    }
  });
});
