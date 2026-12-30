#!/usr/bin/env -S tsx
// Benchmark and retain storyboard media exports for every real-world fixture.
//
// Loads the shared `osb_native` library (the one every native SDK uses) through
// the JS SDK's `/native` entry and exports a clip starting at the beatmap
// preview time to video, animated GIF and PNG frames. The library is built with
// `cargo build -p osb-native --release`, which cargo skips when it is already
// up to date, so the benchmark never re-links a separate binary. All outputs
// are kept under `artifacts/media-bench/<id>/` so the videos/GIFs can be
// watched later; timings and metadata go to `results.json` (and, with
// `--write`, a media section in `docs/benchmarks.md`). With `--full`, each
// storyboard is also exported to video over its whole length, from 0 s to its
// end, as `<id>-full.mp4`.
//
// Usage: yarn bench:media [--seconds 15] [--only 2301567,582089]
//        [--runs 1] [--full] [--write]
// Local-only retained benchmark; never run by CI.
import { spawnSync } from 'node:child_process';
import {
    existsSync,
    mkdirSync,
    readdirSync,
    readFileSync,
    rmSync,
    statSync,
    writeFileSync,
} from 'node:fs';
import { cpus, release } from 'node:os';
import { join, resolve } from 'node:path';
import { repoBlob } from './repo-links';

const root = resolve('.');
const targetDir = process.env.CARGO_TARGET_DIR || join(root, 'target');
const nativeLibrary = join(
    targetDir,
    'release',
    process.platform === 'win32'
        ? 'osb_native.dll'
        : process.platform === 'darwin'
          ? 'libosb_native.dylib'
          : 'libosb_native.so'
);
const OPTIONS = {
    video: { width: 640, height: 360, fps: 24 },
    gif: { width: 480, height: 270, fps: 12 },
    frames: { width: 640, height: 360, fps: 2 },
};
const ReplayModeAutopilot = 'autopilot';
const VideoPresetUltrafast = 'ultrafast';
const OUTPUT_DIR = join(root, 'artifacts', 'media-bench');
const artifactLink = (path: string) => `[\`${path}\`](${repoBlob}/${path})`;

function option(name: string): string | undefined {
    const index = process.argv.indexOf(name);
    return index === -1 ? undefined : process.argv[index + 1];
}
function positiveNumber(name: string, fallback: number): number {
    const parsed = Number.parseFloat(option(name) ?? '');
    return Number.isFinite(parsed) && parsed > 0 ? parsed : fallback;
}
const SECONDS = positiveNumber('--seconds', 15);
const RUNS = Math.max(1, Math.round(positiveNumber('--runs', 1)));
const ONLY = (option('--only') ?? '')
    .split(',')
    .map(value => value.trim())
    .filter(Boolean);
const WRITE = process.argv.includes('--write');
const FULL = process.argv.includes('--full');

interface Fixture {
    id: number;
    file: string;
    artist: string;
    title: string;
    link: string;
}

function beatmapPath(directory: string): string {
    const candidates = readdirSync(directory, { withFileTypes: true })
        .filter(entry => entry.isFile() && entry.name.toLowerCase().endsWith('.osu'))
        .map(entry => {
            const path = join(directory, entry.name);
            return { path, size: statSync(path).size };
        })
        .sort((left, right) => right.size - left.size || left.path.localeCompare(right.path));
    if (!candidates.length) throw new Error(`no .osu file in ${directory}`);
    return candidates[0]!.path;
}

/** Builds (or confirms up to date) the release `osb_native` library. */
function ensureNativeLibrary(): string {
    const result = spawnSync('tsx', [join('scripts', 'ensure-native.ts'), '--release'], {
        cwd: root,
        env: { ...process.env, OSBTK_NATIVE_READY: '' },
        stdio: 'inherit',
        shell: process.platform === 'win32',
    });
    if (result.status !== 0 || !existsSync(nativeLibrary)) {
        throw new Error(`osb-native release library did not build: ${nativeLibrary}`);
    }
    return nativeLibrary;
}

type NativeSdk = typeof import('../packages/js/src/native/index');

async function loadNativeSdk(library: string): Promise<NativeSdk> {
    // Pin the release build so a newer debug library never skews timings.
    process.env.OSBTK_NATIVE_PATH = library;
    return import('../packages/js/src/native/index');
}

async function median(action: () => unknown, runs: number): Promise<number> {
    const times: number[] = [];
    for (let run = 0; run < Math.max(1, runs); run++) {
        const started = performance.now();
        await action();
        times.push(performance.now() - started);
    }
    times.sort((a, b) => a - b);
    return times[Math.floor(times.length / 2)]!;
}

/** Exports one fixture's clip to video, GIF and PNG frames and times each. */
async function benchmarkFixture(
    sdk: NativeSdk,
    storyboard: string,
    mapsetDir: string,
    osuPath: string,
    outputBase: string
): Promise<Record<string, unknown>> {
    const { Media, Parsing } = sdk;
    const osb = readFileSync(storyboard, 'utf8');
    const beatmap = Parsing.parseOsu({ text: readFileSync(osuPath, 'utf8') });
    const preview = beatmap.previewTime;
    const previewMs =
        preview !== undefined && Number.isFinite(preview) && preview >= 0 ? preview : 0;
    const end = previewMs / 1000 + SECONDS;
    const videoPath = `${outputBase}.mp4`;
    const fullVideoPath = `${outputBase}-full.mp4`;
    const gifPath = `${outputBase}.gif`;
    const framesDir = `${outputBase}-frames`;
    rmSync(videoPath, { force: true });
    rmSync(fullVideoPath, { force: true });
    rmSync(gifPath, { force: true });
    rmSync(framesDir, { recursive: true, force: true });

    const base = {
        text: osb,
        resourceDir: mapsetDir,
        beatmap,
        mapsetPath: mapsetDir,
        hitobjects: true,
        replayMode: ReplayModeAutopilot,
        end,
        crf: 40,
        preset: VideoPresetUltrafast,
        hitsounds: false,
        embedMetadata: false,
        embedThumbnail: false,
    } as const;
    let videoDuration = 0;
    const videoMs = await median(async () => {
        videoDuration = (
            await Media.exportStoryboardVideo({
                ...base,
                output: videoPath,
                width: OPTIONS.video.width,
                height: OPTIONS.video.height,
                fps: OPTIONS.video.fps,
            })
        ).duration;
    }, RUNS);
    let gifDuration = 0;
    const gifMs = await median(() => {
        gifDuration = Media.exportStoryboardGIF({
            ...base,
            output: gifPath,
            width: OPTIONS.gif.width,
            height: OPTIONS.gif.height,
            fps: OPTIONS.gif.fps,
        }).duration;
    }, RUNS);
    let frameCount = 0;
    const framesMs = await median(() => {
        frameCount = Media.exportStoryboardFrames({
            ...base,
            output: framesDir,
            width: OPTIONS.frames.width,
            height: OPTIONS.frames.height,
            fps: OPTIONS.frames.fps,
        }).count;
    }, RUNS);
    let fullVideo: Record<string, unknown> | undefined;
    if (FULL) {
        // The whole storyboard: an explicit 0 s start (unset starts at the preview
        // time) and no end.
        const { end: _clipEnd, ...whole } = base;
        let fullDuration = 0;
        const fullMs = await median(async () => {
            fullDuration = (
                await Media.exportStoryboardVideo({
                    ...whole,
                    start: 0,
                    output: fullVideoPath,
                    width: OPTIONS.video.width,
                    height: OPTIONS.video.height,
                    fps: OPTIONS.video.fps,
                })
            ).duration;
        }, RUNS);
        fullVideo = {
            ms: Number(fullMs.toFixed(1)),
            duration: Number(fullDuration.toFixed(3)),
            ...OPTIONS.video,
            path: fullVideoPath,
        };
    }
    const round = (value: number, digits: number) => Number(value.toFixed(digits));
    return {
        previewTimeMs: previewMs,
        startSeconds: previewMs / 1000,
        clipSeconds: SECONDS,
        video: {
            ms: round(videoMs, 1),
            duration: round(videoDuration, 3),
            frames: Math.max(1, Math.round(videoDuration * OPTIONS.video.fps)),
            ...OPTIONS.video,
            path: videoPath,
        },
        gif: {
            ms: round(gifMs, 1),
            duration: round(gifDuration, 3),
            ...OPTIONS.gif,
            path: gifPath,
        },
        framesExport: {
            ms: round(framesMs, 1),
            count: frameCount,
            ...OPTIONS.frames,
            path: framesDir,
        },
        ...(fullVideo ? { fullVideo } : {}),
    };
}

async function main(): Promise<void> {
    const sdk = await loadNativeSdk(ensureNativeLibrary());
    const fixtures = (
        JSON.parse(readFileSync(join(root, 'fixtures', 'storyboards', 'index.json'), 'utf8')) as {
            storyboards: Fixture[];
        }
    ).storyboards.filter(fixture => !ONLY.length || ONLY.includes(String(fixture.id)));
    mkdirSync(OUTPUT_DIR, { recursive: true });
    const entries: Record<string, unknown>[] = [];
    for (const fixture of fixtures) {
        const fixtureDir = join(root, 'fixtures', 'storyboards', String(fixture.id));
        const storyboard = join(root, 'fixtures', 'storyboards', fixture.file);
        const osu = beatmapPath(fixtureDir);
        const outDir = join(OUTPUT_DIR, String(fixture.id));
        mkdirSync(outDir, { recursive: true });
        const outputBase = join(outDir, String(fixture.id));
        console.log(`==> ${fixture.id}: ${fixture.artist} - ${fixture.title}`);
        const timings = await benchmarkFixture(sdk, storyboard, fixtureDir, osu, outputBase);
        const entry = {
            id: String(fixture.id),
            name: `${fixture.artist} - ${fixture.title}`,
            link: fixture.link,
            storyboard,
            beatmap: osu,
            ...timings,
        };
        entries.push(entry);
        const video = timings.video as { ms: number; duration: number };
        const gif = timings.gif as { ms: number; duration: number };
        const frames = timings.framesExport as { ms: number; count: number };
        const full = timings.fullVideo as { ms: number; duration: number } | undefined;
        console.log(
            `    video ${video.ms} ms (${video.duration}s) | gif ${gif.ms} ms (${gif.duration}s) | frames ${frames.ms} ms (${frames.count})${full ? ` | full video ${full.ms} ms (${full.duration}s)` : ''}`
        );
    }

    const machine = `${process.platform} ${release()}, ${cpus()[0]?.model.trim() ?? 'unknown CPU'}`;
    const payload = {
        schemaVersion: 1,
        machine,
        generatedAt: new Date().toISOString(),
        options: {
            seconds: SECONDS,
            runs: RUNS,
            full: FULL,
            video: { ...OPTIONS.video, crf: 40, preset: 'ultrafast' },
            gif: OPTIONS.gif,
            frames: OPTIONS.frames,
        },
        scenarios: entries,
    };
    writeFileSync(join(OUTPUT_DIR, 'results.json'), `${JSON.stringify(payload, null, 4)}\n`);

    const report = [
        '### Media export clips (preview-time start, gameplay + autopilot cursor)',
        '',
        `Rendered on ${machine} with the shared \`osb_native\` library (loaded through the JS SDK's \`/native\` entry): video 640x360/24 fps (CRF 40, ultrafast), GIF 480x270/12 fps and PNG frames 640x360/2 fps. Gameplay hit objects (including follow points) and a generated autopilot cursor are enabled. Each clip starts at the beatmap's preview time (the request leaves \`start\` unset; \`end = preview + ${SECONDS}s\`) and lasts ${SECONDS} s.${FULL ? ' The full video renders the whole storyboard, from 0 s to its end, at the video settings.' : ''}`,
        '',
        `| Storyboard | Preview | Video | GIF | Frames |${FULL ? ' Full video |' : ''} Retained video |`,
        `| --- | --- | --- | --- | --- |${FULL ? ' --- |' : ''} --- |`,
        ...entries.map(entry => {
            const preview = entry.previewTimeMs as number;
            const video = entry.video as { ms: number; duration: number };
            const gif = entry.gif as { ms: number; duration: number };
            const frames = entry.framesExport as { ms: number; count: number };
            const full = entry.fullVideo as { ms: number; duration: number } | undefined;
            return [
                `| ${entry.name}`,
                `${(preview / 1000).toFixed(3)} s`,
                `${video.ms.toFixed(1)} ms (${video.duration.toFixed(3)} s)`,
                `${gif.ms.toFixed(1)} ms (${gif.duration.toFixed(3)} s)`,
                `${frames.ms.toFixed(1)} ms (${frames.count} frames)`,
                ...(full ? [`${full.ms.toFixed(1)} ms (${full.duration.toFixed(3)} s)`] : []),
                `${artifactLink(`artifacts/media-bench/${entry.id}/${entry.id}${full ? '-full' : ''}.mp4`)} |`,
            ].join(' | ');
        }),
        '',
        `Raw timings and retained artifact paths: ${artifactLink('artifacts/media-bench/results.json')}.`,
        '',
    ].join('\n');
    writeFileSync(join(OUTPUT_DIR, 'report.md'), report);
    console.log(`\n${report}`);
    if (WRITE) {
        const docsPath = join(root, 'docs', 'benchmarks.md');
        const startMarker = '<!-- media-bench:start -->';
        const endMarker = '<!-- media-bench:end -->';
        const body = `${startMarker}\n\n${report}\n${endMarker}`;
        const docs = readFileSync(docsPath, 'utf8');
        if (docs.includes(startMarker) && docs.includes(endMarker)) {
            const start = docs.indexOf(startMarker);
            const end = docs.indexOf(endMarker) + endMarker.length;
            writeFileSync(docsPath, docs.slice(0, start) + body + docs.slice(end));
        } else {
            writeFileSync(docsPath, `${docs.replace(/\s*$/, '')}\n\n${body}\n`);
        }
        console.log(`updated ${docsPath}`);
    }
}

main().catch(error => {
    console.error(error instanceof Error ? error.message : String(error));
    process.exitCode = 1;
});
