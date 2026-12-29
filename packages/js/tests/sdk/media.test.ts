import { spawnSync } from 'node:child_process';
import { existsSync, mkdtempSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { Parsing, ShapeKind, VideoCodec, createClient } from '../../src/index';

const client = createClient();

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

const OSU = `osu file format v14

[General]
AudioFilename: song.wav

[Metadata]
Title:Gameplay
Artist:Test
Creator:Tester
Version:Hard

[Difficulty]
ApproachRate: 8
CircleSize: 4
OverallDifficulty: 7

[TimingPoints]
0,500,4,1,0,80,1,0

[HitObjects]
128,96,300,1,0,0:0:0:0:
256,192,500,2,0,L|356:192,1,200,0:0:0:0:
256,192,700,8,0,900,0:0:0:0:
`;

async function gameplayBeatmap() {
    return await Parsing.parseOsu({ text: OSU });
}

function writeSineWav(path: string, seconds: number): void {
    const rate = 44100;
    const samples = Math.floor(rate * seconds);
    const data = Buffer.alloc(samples * 2);
    for (let i = 0; i < samples; i += 1) {
        const value = Math.round(Math.sin((i / rate) * Math.PI * 2 * 440) * 8000);
        data.writeInt16LE(value, i * 2);
    }
    const header = Buffer.alloc(44);
    header.write('RIFF', 0);
    header.writeUInt32LE(36 + data.length, 4);
    header.write('WAVE', 8);
    header.write('fmt ', 12);
    header.writeUInt32LE(16, 16);
    header.writeUInt16LE(1, 20);
    header.writeUInt16LE(1, 22);
    header.writeUInt32LE(rate, 24);
    header.writeUInt32LE(rate * 2, 28);
    header.writeUInt16LE(2, 32);
    header.writeUInt16LE(16, 34);
    header.write('data', 36);
    header.writeUInt32LE(data.length, 40);
    writeFileSync(path, Buffer.concat([header, data]));
}

describe('media video export (Node ffmpeg)', () => {
    it('lists the GPU adapters visible to processing options', async () => {
        const result = await client.media.gpuAdapters();
        expect(Array.isArray(result.adapters)).toBe(true);
    });

    it.skipIf(!hasFfmpeg())('exports a storyboard to .mp4 and probes it', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-media-export-')).replaceAll('\\', '/');
        try {
            await renderDot(root);
            const output = join(root, 'out.mp4');
            const progress: {
                operation: string;
                phase: string;
                done: boolean;
                total?: number;
                current: number;
            }[] = [];
            const info = await client.media.exportStoryboardVideo(OSB, root, output, 64, 48, {
                fps: 5,
                end: 0.4,
                crf: 45,
                preset: 'ultrafast',
                onProgress: event => progress.push(event),
            });
            expect(progress[0]).toMatchObject({
                operation: 'Media.exportStoryboardVideo',
                phase: 'start',
            });
            expect(progress.some(event => event.phase === 'encode' && (event.total ?? 0) > 0)).toBe(
                true
            );
            expect(progress.at(-1)?.done).toBe(true);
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
            const frameProgress: {
                phase: string;
                current: number;
                total?: number;
                done: boolean;
            }[] = [];
            const png = await client.media.exportStoryboardFrames(OSB, root, pngDir, 32, 24, {
                fps: 5,
                end: 0.4,
                format: 'png',
                onProgress: event => frameProgress.push(event),
            });
            expect(frameProgress.some(event => event.phase === 'render' && event.total === 2)).toBe(
                true
            );
            expect(frameProgress.at(-1)?.done).toBe(true);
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
            const gifProgress: { phase: string; done: boolean }[] = [];
            const info = await client.media.exportStoryboardGIF(OSB, root, gif, 32, 24, {
                fps: 5,
                end: 0.4,
                onProgress: event => gifProgress.push(event),
            });
            expect(gifProgress.some(event => event.phase === 'encode')).toBe(true);
            expect(gifProgress.at(-1)?.done).toBe(true);
            expect(info.format).toBe('gif');
            expect(info.width).toBe(32);
            expect(info.height).toBe(24);
            expect(existsSync(gif)).toBe(true);
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it('exports one GIF per segment and only the frames at the given times', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-media-segments-')).replaceAll('\\', '/');
        try {
            await renderDot(root);
            const gif = join(root, 'clip.gif').replaceAll('\\', '/');
            const info = await client.media.exportStoryboardGIF(OSB, root, gif, 32, 24, {
                fps: 5,
                segments: [
                    { start: 0, end: 0.2 },
                    { start: 0.2, end: 0.4 },
                ],
            });
            expect(info.segments?.map(segment => segment.output)).toEqual([
                join(root, 'clip_01.gif').replaceAll('\\', '/'),
                join(root, 'clip_02.gif').replaceAll('\\', '/'),
            ]);
            expect(info.duration).toBeCloseTo(0.4, 6);
            expect(existsSync(join(root, 'clip_01.gif'))).toBe(true);
            expect(existsSync(join(root, 'clip_02.gif'))).toBe(true);

            const framesDir = join(root, 'frames');
            const frames = await client.media.exportStoryboardFrames(OSB, root, framesDir, 32, 24, {
                times: [0.1, 0.3, 0.35],
            });
            expect(frames.count).toBe(3);
            expect(frames.files).toHaveLength(3);
            expect(existsSync(join(framesDir, 'frame_0002.png'))).toBe(true);
            expect(existsSync(join(framesDir, 'frame_0003.png'))).toBe(false);
        } finally {
            rmSync(root, { recursive: true, force: true });
        }
    });

    it.skipIf(!hasFfmpeg())(
        'exports gameplay with shared options, mods, replay, hitsounds and spinners',
        async () => {
            const root = mkdtempSync(join(tmpdir(), 'osbtk-media-gameplay-')).replaceAll('\\', '/');
            try {
                await renderDot(root);
                const audioPath = join(root, 'song.wav').replaceAll('\\', '/');
                writeSineWav(audioPath, 1.5);
                const beatmap = await gameplayBeatmap();
                const output = join(root, 'gameplay.mp4');
                const info = await client.media.exportStoryboardVideo(OSB, root, output, 64, 48, {
                    fps: 5,
                    end: 0.7,
                    crf: 45,
                    preset: 'ultrafast',
                    beatmap,
                    audioPath,
                    mapsetPath: root,
                    hitobjects: true,
                    hitsounds: true,
                    skinHitsounds: true,
                    mods: ['HD', 'DT'],
                    replayMode: 'autopilot',
                    gameplay: {
                        scale: 0.75,
                        audioOffset: 0,
                        elements: {
                            approachCircle: false,
                            comboNumbers: false,
                            sliderBody: true,
                            sliderBall: true,
                            cursor: true,
                            cursorTrail: true,
                        },
                    },
                });
                expect(existsSync(output)).toBe(true);
                expect(info.width).toBe(64);
                expect(info.height).toBe(48);
                expect(info.videoCodec).toBe('h264');
                expect(info.audioCodec).toBe('aac');
                expect(info.duration).toBeGreaterThan(0.2);
            } finally {
                rmSync(root, { recursive: true, force: true });
            }
        }
    );

    it('rejects incompatible mods from the JS SDK', async () => {
        const beatmap = await gameplayBeatmap();
        const error = await failureMessage(
            client.media.exportStoryboardVideo(OSB, tmpdir(), join(tmpdir(), 'mods.mp4'), 64, 48, {
                beatmap,
                mods: ['RX', 'AP'],
                end: 0.1,
            })
        );
        expect(error).toMatch(/incompatible/i);
    });

    it('explains a missing ffmpeg path from the request', async () => {
        const error = await failureMessage(
            client.media.exportStoryboardVideo(
                OSB,
                tmpdir(),
                join(tmpdir(), 'missing.mp4'),
                64,
                48,
                {
                    ffmpegPath: 'Z:/nowhere/ffmpeg.exe',
                }
            )
        );
        expect(error).toMatch(/ffmpegPath.*Z:\/nowhere/);
    });

    it('uses the Media.setTools process setting for ffmpeg', async () => {
        try {
            await client.media.setTools({ ffmpeg: 'Z:/nowhere/ffmpeg.exe' });
            const error = await failureMessage(
                client.media.exportStoryboardVideo(
                    OSB,
                    tmpdir(),
                    join(tmpdir(), 'missing.mp4'),
                    64,
                    48,
                    {
                        codec: VideoCodec.H264Nvenc,
                    }
                )
            );
            expect(error).toMatch(/Media\.setTools.*Z:\/nowhere/);
        } finally {
            await client.media.resetTools();
        }
    });

    it('uses the pure-Rust codecs without ffmpeg configured', async () => {
        const root = mkdtempSync(join(tmpdir(), 'osbtk-media-native-')).replaceAll('\\', '/');
        try {
            await renderDot(root);
            const output = join(root, 'native.mp4');
            await client.media.setTools({ ffmpeg: 'Z:/nowhere/ffmpeg.exe' });
            const info = await client.media.exportStoryboardVideo(OSB, root, output, 32, 24, {
                fps: 5,
                end: 0.4,
                crf: 45,
            });
            expect(info.width).toBe(32);
            expect(info.height).toBe(24);
            expect(info.videoCodec).toBe('h264');
            expect(existsSync(output)).toBe(true);
            const probed = await client.media.info(output);
            expect(probed.width).toBe(32);
            expect(probed.videoCodec).toBe('h264');
        } finally {
            await client.media.resetTools();
            rmSync(root, { recursive: true, force: true });
        }
    });

    it.skipIf(!hasFfmpeg())(
        'routes findTools, extractFrames, encodeVideo and extractAudio through the Node host',
        async () => {
            const root = mkdtempSync(join(tmpdir(), 'osbtk-media-host-')).replaceAll('\\', '/');
            try {
                await renderDot(root);
                const tools = client.media.findTools();
                expect(tools.ffmpeg).toBeTruthy();
                expect(tools.ffprobe).toBeTruthy();

                const frames = join(root, 'frames');
                await client.media.exportStoryboardFrames(OSB, root, frames, 32, 24, {
                    fps: 5,
                    end: 0.4,
                });
                const video = join(root, 'encoded.mp4');
                const info = client.media.encodeVideo({
                    inputPattern: join(frames, 'frame_%04d.png'),
                    output: video,
                    fps: 5,
                    codec: VideoCodec.Libx264,
                    crf: 45,
                });
                expect(info.width).toBe(32);
                expect(info.height).toBe(24);
                expect(existsSync(video)).toBe(true);

                const extracted = join(root, 'extracted');
                const result = client.media.extractFrames({
                    input: video,
                    outputDir: extracted,
                    count: 2,
                });
                expect(result.count).toBe(2);
                expect(existsSync(join(extracted, 'frame_0000.png'))).toBe(true);

                const audio = join(root, 'song.wav').replaceAll('\\', '/');
                writeSineWav(audio, 0.3);
                const extractedAudio = join(root, 'audio.wav');
                client.media.extractAudio({ input: audio, output: extractedAudio });
                expect(existsSync(extractedAudio)).toBe(true);
            } finally {
                rmSync(root, { recursive: true, force: true });
            }
        }
    );
});
