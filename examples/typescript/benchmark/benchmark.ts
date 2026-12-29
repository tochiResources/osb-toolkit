// Benchmark: per-call transport cost and four storyboard-sized native operations.
//
// Times `Engine.version` (the smallest call: what crossing into the WASM engine
// and decoding the result costs) and `Parsing.parseOsb`, `Diagnostics.diagnoseOsb`,
// `Optimize.optimizeOsb` and the export (the `Storyboard` model back to `.osb`
// text with `IO.exportStoryboard`, then written to a file) on one storyboard:
// the `.osb` file at OSBTK_BENCH_OSB, or a generated one of
// OSBTK_BENCH_SPRITES sprites (default 4,000) with OSBTK_BENCH_COMMANDS
// commands each (default 24). OSBTK_BENCH_RUNS (default 7),
// OSBTK_BENCH_WARMUPS (default 1) and OSBTK_BENCH_VERSION_CALLS (default
// 10,000) set the timing. `OSBTK_BENCH_PIPELINE=1` builds the export model with
// the Angelic Layer pipeline instead of parsing the fixture, and
// `OSBTK_BENCH_OPTIMIZE=1` also times the optimization passes. Prints one
// `BENCH {json}` line; `yarn bench` runs every SDK's benchmark over several
// scenarios and tabulates them.
//
// Run from the repository root:
//   yarn tsx examples/typescript/benchmark/benchmark.ts

import { existsSync, readFileSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { dirname, join } from 'node:path';
import { performance } from 'node:perf_hooks';

import { createClient, type OptimizeOptions } from '@tochii/osb-sdk-js';

import { buildAngelicLayer } from '../storyboard/angelic';

const client = createClient();

function setting(name: string, fallback: number): number {
    const value = Number.parseInt(process.env[name] ?? '', 10);
    return Number.isNaN(value) ? fallback : value;
}

const RUNS = Math.max(1, setting('OSBTK_BENCH_RUNS', 7));
const WARMUPS = setting('OSBTK_BENCH_WARMUPS', 1);
const VERSION_CALLS = setting('OSBTK_BENCH_VERSION_CALLS', 10000);

function positiveSetting(name: string, fallback: number): number {
    const value = Number.parseFloat(process.env[name] ?? '');
    return Number.isFinite(value) && value > 0 ? value : fallback;
}

const VIDEO_WIDTH = Math.max(1, Math.round(positiveSetting('OSBTK_BENCH_VIDEO_WIDTH', 320)));
const VIDEO_HEIGHT = Math.max(1, Math.round(positiveSetting('OSBTK_BENCH_VIDEO_HEIGHT', 180)));
const VIDEO_FPS = positiveSetting('OSBTK_BENCH_VIDEO_FPS', 24);
const VIDEO_SECONDS = positiveSetting('OSBTK_BENCH_VIDEO_SECONDS', 0);

/**
 * Exports the storyboard from the beatmap preview time (full length unless
 * `OSBTK_BENCH_VIDEO_SECONDS` is set).
 */
async function videoExport(
    osb: string,
    resourceDir: string,
    beatmap: Awaited<ReturnType<typeof client.parsing.parseOsu>> | undefined
): Promise<{ ms: number; duration: number }> {
    const output = join(tmpdir(), `osbtk-bench-video-${process.pid}.mp4`);

    const previewSeconds =
        beatmap?.previewTime !== undefined &&
        beatmap.previewTime !== null &&
        beatmap.previewTime >= 0
            ? beatmap.previewTime / 1000
            : 0;

    let duration = 0;

    try {
        const milliseconds = await median(async () => {
            const info = await client.media.exportStoryboardVideo(
                osb,
                resourceDir,
                output,
                VIDEO_WIDTH,
                VIDEO_HEIGHT,
                {
                    fps: VIDEO_FPS,
                    ...(beatmap ? { beatmap } : {}),
                    ...(VIDEO_SECONDS > 0 ? { end: previewSeconds + VIDEO_SECONDS } : {}),
                    crf: 40,
                    preset: 'ultrafast',
                }
            );

            duration = info.duration;
        });

        return { ms: milliseconds, duration };
    } finally {
        rmSync(output, { force: true });
    }
}

/**
 * The OSBTK_BENCH_OSB file, or the generated storyboard every SDK's benchmark builds the same way.
 */
function storyboard(): string {
    const path = process.env.OSBTK_BENCH_OSB;
    if (path) return readFileSync(path, 'utf8');
    const sprites = setting('OSBTK_BENCH_SPRITES', 4000);
    const commands = setting('OSBTK_BENCH_COMMANDS', 24);
    const lines = ['[Events]'];

    for (let i = 0; i < sprites; i++) {
        lines.push(`Sprite,Foreground,Centre,"sb/p${i % 50}.png",320,240`);

        for (let k = 0; k < commands; k++) {
            const c = Math.floor(k / 2);
            const s = i * 10 + c * 500;

            lines.push(
                k % 2 === 0
                    ? ` F,0,${s},${s + 500},0,1`
                    : ` M,1,${s},${s + 500},${c},${c * 2},${c + 10},${c * 3}`
            );
        }
    }

    return `${lines.join('\n')}\n`;
}

/** The median of `RUNS` timed runs after the warm-ups, in milliseconds. */
async function median(action: () => unknown): Promise<number> {
    for (let i = 0; i < WARMUPS; i++) await action();
    const runs: number[] = [];

    for (let i = 0; i < RUNS; i++) {
        const start = performance.now();
        await action();
        runs.push(performance.now() - start);
    }

    return runs.sort((a, b) => a - b)[Math.floor(RUNS / 2)]!;
}

const OPTIMIZE_PROFILES: { id: string; options: OptimizeOptions }[] = [
    { id: 'removeRedundant', options: { removeRedundant: true } },
    { id: 'deduplicate', options: { deduplicate: true } },
    { id: 'mergeAdjacent', options: { mergeAdjacent: true } },
    { id: 'deduplicateSprites', options: { deduplicateSprites: true } },
    { id: 'removeInvisibleSprites', options: { removeInvisibleSprites: true } },
    { id: 'flattenLoops', options: { flattenLoops: true } },
    { id: 'flattenTriggers', options: { flattenTriggers: true } },
    { id: 'splitThreshold', options: { splitThreshold: 1000 } },
    { id: 'sortSprites', options: { sortSprites: true } },
    {
        id: 'all',
        options: {
            removeRedundant: true,
            deduplicate: true,
            mergeAdjacent: true,
            deduplicateSprites: true,
            removeInvisibleSprites: true,
            sortSprites: true,
        },
    },
];

const byteLength = (text: string) => new TextEncoder().encode(text).length;

async function optimizationProfiles(osb: string) {
    const bytesBefore = byteLength(osb);
    const profiles = [];

    for (const profile of OPTIMIZE_PROFILES) {
        let result: Awaited<ReturnType<typeof client.optimize.optimizeOsb>> | undefined;

        const ms = await median(async () => {
            result = client.optimize.optimizeOsb(osb, profile.options);
        });

        const stats = result!.stats;

        profiles.push({
            id: profile.id,
            ms: +ms.toFixed(1),
            commandsBefore: stats.commandsBefore,
            commandsAfter: stats.commandsAfter,
            bytesBefore,
            bytesAfter: byteLength(result!.osb),
        });
    }

    return profiles;
}

async function ioContextBenchmarks(osb: string) {
    const nativePath = join(tmpdir(), `osbtk-bench-io-${process.pid}.osb`);
    let nativeWrite = 0;
    let nativeRead = 0;

    try {
        nativeWrite = await median(async () => {
            await client.io.writeString(nativePath, osb);
        });

        nativeRead = await median(async () => {
            const text = await client.io.readString(nativePath);
            if (text.length !== osb.length) throw new Error('IO read length mismatch');
        });
    } finally {
        rmSync(nativePath, { force: true });
    }

    const memoryClient = createClient(undefined, 'memory');
    const memoryPath = '/osbtk-bench-io.osb';
    let memoryWrite = 0;
    let memoryRead = 0;

    try {
        memoryWrite = await median(async () => {
            await memoryClient.io.writeString(memoryPath, osb);
        });

        memoryRead = await median(async () => {
            const text = await memoryClient.io.readString(memoryPath);
            if (text.length !== osb.length) throw new Error('IO read length mismatch');
        });

        await memoryClient.io.removeFile(memoryPath);
    } finally {
        createClient(undefined, 'node');
    }

    return {
        native: { writeMs: +nativeWrite.toFixed(1), readMs: +nativeRead.toFixed(1) },
        memory: { writeMs: +memoryWrite.toFixed(1), readMs: +memoryRead.toFixed(1) },
    };
}

async function main(): Promise<void> {
    const osb = storyboard();

    const optimizeOptions = {
        deduplicate: true,
        removeRedundant: false,
        mergeAdjacent: false,
        splitThreshold: null,
        flattenLoops: false,
        flattenTriggers: false,
        deduplicateSprites: false,
        sortSprites: false,
    };

    const versionMs = await median(() => {
        for (let i = 0; i < VERSION_CALLS; i++) client.version();
    });

    const parseMs = await median(() => client.parsing.parseOsb(osb));
    const diagnoseMs = await median(() => client.diagnostics.diagnoseOsb(osb));
    const optimizeMs = await median(() => client.optimize.optimizeOsb(osb, optimizeOptions));

    // The export starts from the storyboard model, the way a script that builds
    // or edits a storyboard ends: model -> .osb text -> file. The Angelic Layer
    // scenario can build that model through the pipeline instead of parsing the
    // fixture text.
    const model =
        process.env.OSBTK_BENCH_PIPELINE === '1'
            ? buildAngelicLayer(client)
            : client.parsing.parseStoryboard(osb);

    const exportPath = join(tmpdir(), `osbtk-bench-${process.pid}.osb`);

    const exportMs = await median(async () => {
        const text = await client.io.exportStoryboard(model);
        await client.io.writeString(exportPath, text);
    });

    rmSync(exportPath, { force: true });

    const sourcePath = process.env.OSBTK_BENCH_OSB;
    const resourceDir = sourcePath ? dirname(sourcePath) : '.';
    const beatmapPath = process.env.OSBTK_BENCH_BEATMAP;

    const beatmap =
        beatmapPath && existsSync(beatmapPath)
            ? client.parsing.parseOsu({ text: readFileSync(beatmapPath, 'utf8') })
            : undefined;

    const video = await videoExport(osb, resourceDir, beatmap);

    const optimization =
        process.env.OSBTK_BENCH_OPTIMIZE === '1' ? await optimizationProfiles(osb) : undefined;

    const io = await ioContextBenchmarks(osb);

    const result = {
        sdk: 'typescript',
        versionUs: +((versionMs * 1000) / VERSION_CALLS).toFixed(2),
        parseOsbMs: +parseMs.toFixed(1),
        diagnoseOsbMs: +diagnoseMs.toFixed(1),
        optimizeOsbMs: +optimizeMs.toFixed(1),
        exportOsbMs: +exportMs.toFixed(1),
        videoExportMs: +video.ms.toFixed(1),
        videoFrames: Math.max(1, Math.round(video.duration * VIDEO_FPS)),
        videoSeconds: +video.duration.toFixed(3),
        io,
        ...(optimization ? { optimization } : {}),
    };

    console.log(`BENCH ${JSON.stringify(result)}`);
}

void main();
