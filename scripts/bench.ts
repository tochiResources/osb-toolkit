#!/usr/bin/env -S tsx
// Runs every SDK's benchmark example (`examples/<language>/benchmark/`) over a set
// of scenarios, one SDK after another, and tabulates them: the per-call cost of
// the smallest call (`Engine.version`), `Parsing.parseOsb`,
// `Diagnostics.diagnoseOsb`, `Optimize.optimizeOsb` and export (the parsed
// model back to `.osb` text with `IO.exportStoryboard`, written to a file) on
// each scenario's storyboard, IO context read/write timings, per-option
// optimization feature timings on the showcase storyboard, and video export
// (`Media.exportStoryboardVideo`) reported per frame and per second of video.
// Each benchmark reads its settings from `OSBTK_BENCH_*` variables
// and prints one `BENCH {json}` line.
//
// Scenarios are generated storyboards (`small`, `medium`, `large`, or `custom`
// from --sprites/--commands) and real ones: `.osb` files given with --osb, and
// the beatmap-set storyboards in fixtures/storyboards (listed in its index.json,
// tracked in git so every local run measures the same files). Benchmarks are
// local-only and are never run by CI.
//
// The native SDKs load the release `osb-native` library, which is built first;
// the TypeScript SDK runs on the WASM package (`yarn workspace
// @tochii/osb-sdk-wasm build:wasm:release` builds it).
//
// Usage: tsx scripts/bench.ts [options]
//   --only <sdks>          run only these SDKs (rust,cpp,csharp,java,go,python,typescript)
//   --scenarios <names>    generated scenarios to run (default: small,medium,large)
//   --sprites <n>          add a `custom` generated scenario with n sprites ...
//   --commands <n>         ... and n commands per sprite (default 24)
//   --osb <file>           add a `.osb` file scenario (repeatable)
//   --beatmaps <ids>       beatmap-set storyboards to run, by ID (default: every
//                          fixture; `none` for only the generated scenarios)
//   --runs <n>             timed runs per operation (default 7; 3 for real storyboards)
//   --warmups <n>          untimed warm-up runs per operation (default 1)
//   --version-calls <n>    `Engine.version` calls per timed run (default 10000)
//   --write                replace the results in docs/benchmarks.md and save them for
//                          the docs charts (docs/.vitepress/data/benchmarks.json)
import { spawnSync } from 'node:child_process';
import { mkdirSync, readdirSync, readFileSync, statSync, writeFileSync } from 'node:fs';
import { cpus, release } from 'node:os';
import { join } from 'node:path';

import { root } from './sdk-targets';

/** The generated scenarios: sprites, and commands per sprite. */
const GENERATED: Record<string, { sprites: number; commands: number }> = {
    small: { sprites: 1000, commands: 10 },
    medium: { sprites: 4000, commands: 24 },
    large: { sprites: 20000, commands: 50 },
};

interface OptimizationProfileResult {
    id: string;
    ms: number;
    commandsBefore: number;
    commandsAfter: number;
    bytesBefore: number;
    bytesAfter: number;
}

interface IoContextResult {
    writeMs: number;
    readMs: number;
}

interface IoBenchmark {
    native?: IoContextResult;
    memory?: IoContextResult;
}

interface Result {
    sdk: string;
    versionUs: number;
    parseOsbMs: number;
    diagnoseOsbMs: number;
    optimizeOsbMs: number;
    /** File read/write timings in each SDK's IO contexts. */
    io?: IoBenchmark;
    /** `IO.exportStoryboard` of the model plus writing the text to a file. */
    exportOsbMs?: number;
    /** The video export benchmark (the full scenario storyboard). */
    videoExportMs?: number;
    videoFrames?: number;
    videoSeconds?: number;
    /** `videoExportMs` divided by the frame count. */
    videoMsPerFrame?: number;
    /** `videoExportMs` divided by the video duration in seconds. */
    videoMsPerSecond?: number;
    /** Per-option optimization-shape benchmark results. */
    optimization?: OptimizationProfileResult[];
}

interface Bench {
    sdk: string;
    title: string;
    command: string;
    args: string[];
    cwd?: string;
    env?: Record<string, string>;
}

interface Scenario {
    id: string;
    /** Markdown heading text. */
    title: string;
    /** Plain-text name for the docs charts. */
    name: string;
    /** The osu! beatmap set page, for beatmap-set scenarios. */
    link?: string;
    env: Record<string, string>;
    commands: number;
    bytes: number;
    real: boolean;
}

const IS_WINDOWS = process.platform === 'win32';

const BENCHES: Bench[] = [
    {
        sdk: 'rust',
        title: 'Rust (in-process)',
        command: 'cargo',
        args: [
            'run',
            '--release',
            '--quiet',
            '--manifest-path',
            'examples/rust/Cargo.toml',
            '--example',
            'benchmark',
        ],
        // Share the workspace's target directory, so the engine is not rebuilt.
        env: { CARGO_TARGET_DIR: join(root, 'target') },
    },
    {
        sdk: 'cpp',
        title: 'C++',
        command: 'pwsh',
        args: ['-NoProfile', '-File', 'examples/cpp/build.ps1', 'benchmark/benchmark'],
    },
    {
        sdk: 'csharp',
        title: 'C#',
        command: 'dotnet',
        args: [
            'run',
            '-c',
            'Release',
            '--project',
            'examples/csharp/Examples.csproj',
            '-p:ExampleStartup=OsbExamples.Benchmark.Benchmark',
        ],
    },
    {
        sdk: 'java',
        title: 'Java',
        command: 'node',
        args: ['examples/java/run.mjs', 'benchmark/Benchmark.java'],
    },
    {
        sdk: 'go',
        title: 'Go',
        command: 'go',
        args: ['run', './benchmark/benchmark.go'],
        cwd: join(root, 'examples', 'go'),
    },
    {
        sdk: 'python',
        title: 'Python',
        command: IS_WINDOWS ? 'python' : 'python3',
        args: ['examples/python/benchmark/benchmark.py'],
    },
    {
        sdk: 'typescript',
        title: 'TypeScript (WASM)',
        command: 'node',
        args: ['--import', 'tsx', 'examples/typescript/benchmark/benchmark.ts'],
    },
];

// ---- options -----------------------------------------------------------------

function options(name: string): string[] {
    const values: string[] = [];
    process.argv.forEach((arg, index) => {
        const value = process.argv[index + 1];
        if (arg === name && value !== undefined) values.push(value);
    });
    return values;
}
const option = (name: string) => options(name).at(-1);
const list = (name: string) =>
    option(name)
        ?.split(',')
        .map(value => value.trim())
        .filter(Boolean);
function integer(name: string): number | undefined {
    const value = option(name);
    if (value === undefined) return undefined;
    const parsed = Number.parseInt(value, 10);
    if (Number.isNaN(parsed) || parsed < 0)
        throw new Error(`${name} expects a non-negative integer`);
    return parsed;
}

const only = list('--only');
const write = process.argv.includes('--write');
const fromLog = process.argv.includes('--from-log');
const runs = integer('--runs');
const warmups = integer('--warmups') ?? 1;
const versionCalls = Math.max(1, integer('--version-calls') ?? 10000);

// ---- scenarios -----------------------------------------------------------------

const number = (value: number) => value.toLocaleString('en-US');
const megabytes = (bytes: number) => `${(bytes / 1024 / 1024).toFixed(1)} MB`;

/** The text of a storyboard's `[Events]` section (the whole text when it has none). */
function events(text: string): string {
    const start = text.search(/^\[Events\]\s*$/m);
    if (start === -1) return text;
    const rest = text.slice(start + 1);
    const next = rest.search(/^\[[A-Za-z]+\]\s*$/m);
    return next === -1 ? rest : rest.slice(0, next);
}

/** Commands in a storyboard: its indented `[Events]` lines (loops and triggers included). */
function countCommands(text: string): number {
    return events(text)
        .split(/\r?\n/)
        .filter(line => /^[ _]+[A-Z]/.test(line)).length;
}

/** The generated storyboard's size, without building it (the same text every benchmark builds). */
function generatedBytes(sprites: number, commands: number): number {
    let bytes = '[Events]\n'.length;
    for (let i = 0; i < sprites; i++) {
        bytes += `Sprite,Foreground,Centre,"sb/p${i % 50}.png",320,240\n`.length;
        for (let k = 0; k < commands; k++) {
            const c = Math.floor(k / 2);
            const s = i * 10 + c * 500;
            bytes += (
                k % 2 === 0
                    ? ` F,0,${s},${s + 500},0,1\n`
                    : ` M,1,${s},${s + 500},${c},${c * 2},${c + 10},${c * 3}\n`
            ).length;
        }
    }
    return bytes;
}

function generated(id: string, sprites: number, commands: number): Scenario {
    return {
        id,
        title: `Generated \`${id}\`: ${number(sprites)} sprites × ${number(commands)} commands`,
        name: `${id} (generated)`,
        env: { OSBTK_BENCH_SPRITES: String(sprites), OSBTK_BENCH_COMMANDS: String(commands) },
        commands: sprites * commands,
        bytes: generatedBytes(sprites, commands),
        real: false,
    };
}

/** The `.osu` file used for the scenario's beatmap preview/audio timing. */
function beatmapPathFor(directory: string): string | undefined {
    try {
        let best: { path: string; size: number } | undefined;
        for (const entry of readdirSync(directory, { withFileTypes: true })) {
            if (!entry.isFile() || !entry.name.toLowerCase().endsWith('.osu')) continue;
            const path = `${directory}/${entry.name}`;
            const size = statSync(path).size;
            if (!best || size > best.size) best = { path, size };
        }
        return best?.path;
    } catch {
        return undefined;
    }
}

function fileScenario(
    id: string,
    title: string,
    path: string,
    name: string,
    link?: string,
    beatmapPath: string | undefined = beatmapPathFor(path.replace(/[\\/][^\\/]*$/, ''))
): Scenario {
    return {
        id,
        title,
        name,
        ...(link ? { link } : {}),
        env: {
            OSBTK_BENCH_OSB: path,
            ...(beatmapPath ? { OSBTK_BENCH_BEATMAP: beatmapPath } : {}),
        },
        commands: countCommands(readFileSync(path, 'utf8')),
        bytes: statSync(path).size,
        real: true,
    };
}

/** One storyboard in `fixtures/storyboards/index.json`. */
interface Fixture {
    id: number;
    file: string;
    artist: string;
    title: string;
    link: string;
}

const FIXTURES = join(root, 'fixtures', 'storyboards');
const fixtures: Fixture[] = JSON.parse(
    readFileSync(join(FIXTURES, 'index.json'), 'utf8')
).storyboards;

/** Optimization passes benchmarked for the showcase storyboard. */
const OPTIMIZATION_PROFILES: Record<string, string> = {
    removeRedundant: 'Remove zero-duration no-op commands',
    deduplicate: 'Remove duplicate commands',
    mergeAdjacent: 'Merge continuous commands',
    deduplicateSprites: 'Remove duplicate sprites',
    removeInvisibleSprites: 'Remove never-drawn sprites',
    flattenLoops: 'Expand loop groups',
    flattenTriggers: 'Expand trigger groups',
    splitThreshold: 'Split commands longer than 1000 ms',
    sortSprites: 'Sort sprites by earliest command',
    all: 'Combine the shrinking passes (except split/flatten)',
};

/** The showcase storyboard: pipeline-built export model and optimization profiles. */
const SHOWCASE_ID = 2301567;

/** A beatmap set's storyboard from the fixtures, named by artist and title. */
function beatmapScenario(fixture: Fixture): Scenario {
    const name = `${fixture.artist} - ${fixture.title}`;
    return fileScenario(
        `beatmapset-${fixture.id}`,
        `[${name}](${fixture.link})`,
        join(FIXTURES, fixture.file),
        name,
        fixture.link,
        beatmapPathFor(join(FIXTURES, String(fixture.id)))
    );
}

const scenarios: Scenario[] = [];
for (const id of list('--scenarios') ?? Object.keys(GENERATED)) {
    const config = GENERATED[id];
    if (!config) {
        throw new Error(`Unknown scenario "${id}" (expected ${Object.keys(GENERATED).join(', ')})`);
    }
    scenarios.push(generated(id, config.sprites, config.commands));
}
const customSprites = integer('--sprites');
if (customSprites !== undefined) {
    scenarios.push(generated('custom', customSprites, integer('--commands') ?? 24));
}
for (const [index, path] of options('--osb').entries()) {
    const file = path.split(/[\\/]/).pop() ?? path;
    scenarios.push(fileScenario(`osb-${index + 1}`, `\`${file}\``, path, file));
}
const beatmaps = list('--beatmaps');
for (const fixture of fixtures) {
    if (beatmaps && !beatmaps.includes(String(fixture.id))) continue;
    scenarios.push(beatmapScenario(fixture));
}

// ---- run -----------------------------------------------------------------------

// The SDKs look in `target/debug` before `target/release`, so a leftover debug
// build would be measured instead: pin the release library built above.
const RELEASE_NATIVE_LIB = join(
    process.env.CARGO_TARGET_DIR || join(root, 'target'),
    'release',
    IS_WINDOWS
        ? 'osb_native.dll'
        : process.platform === 'darwin'
          ? 'libosb_native.dylib'
          : 'libosb_native.so'
);

function spawn(bench: Bench, env: Record<string, string>) {
    return spawnSync(bench.command, bench.args, {
        cwd: bench.cwd ?? root,
        // No MSBuild worker nodes outlive a C# run.
        env: {
            ...process.env,
            MSBUILDDISABLENODEREUSE: '1',
            OSBTK_NATIVE_LIB: RELEASE_NATIVE_LIB,
            ...bench.env,
            ...env,
        },
        encoding: 'utf8',
        shell: IS_WINDOWS,
        maxBuffer: 64 * 1024 * 1024,
        stdio: ['ignore', 'pipe', 'inherit'],
    });
}

const selected = BENCHES.filter(bench => !only || only.includes(bench.sdk));
if (!fromLog && selected.some(bench => bench.sdk !== 'rust' && bench.sdk !== 'typescript')) {
    console.log('==> building the release osb-native library');
    const build = spawnSync(
        'node',
        ['--import', 'tsx', 'scripts/cargo.ts', 'build', '-p', 'osb-native', '--release'],
        { cwd: root, stdio: 'inherit', shell: IS_WINDOWS }
    );
    if (build.status !== 0) process.exit(build.status ?? 1);
}

// Whatever happens, stop the .NET build servers the C# benchmark may start, so
// the run leaves no processes behind.
process.on('exit', () => {
    if (!fromLog && selected.some(bench => bench.sdk === 'csharp')) {
        spawnSync('dotnet', ['build-server', 'shutdown'], { stdio: 'ignore', shell: IS_WINDOWS });
    }
});
process.on('SIGINT', () => process.exit(130));

// ---- report helpers -------------------------------------------------------------

/** A duration in the largest unit that keeps it at or above 1: ms, s, min or h. */
function duration(milliseconds: number): string {
    const units: Array<[string, number]> = [
        ['h', 3_600_000],
        ['min', 60_000],
        ['s', 1000],
    ];
    for (const [unit, size] of units) {
        if (milliseconds >= size) return `${(milliseconds / size).toFixed(2)} ${unit}`;
    }
    return `${milliseconds >= 100 ? milliseconds.toFixed(0) : milliseconds.toFixed(1)} ms`;
}

function ms(value: number | undefined, base?: number): string {
    if (value === undefined) return '-';
    const ratio = base && base > 0 ? ` (${(value / base).toFixed(2)}x)` : '';
    return `${duration(value)}${ratio}`;
}

/** A line only the docs page gets: a chart component VitePress renders. */
const CHART = '@@chart ';

function bytesLabel(bytes: number): string {
    if (bytes >= 1024 * 1024) return `${(bytes / 1024 / 1024).toFixed(2)} MB`;
    if (bytes >= 1024) return `${(bytes / 1024).toFixed(1)} KB`;
    return `${bytes} B`;
}

function change(before: number, after: number, format: (value: number) => string): string {
    const percent = before === 0 ? 0 : ((after - before) / before) * 100;
    const sign = percent > 0 ? '+' : '';
    return `${format(before)} -> ${format(after)} (${sign}${percent.toFixed(1)}%)`;
}

interface OverallMetricResult {
    medianMs: number;
    /** Speedup over the slowest SDK in this column (higher is better). */
    ratio: number;
    /** Slowdown relative to the fastest SDK in this column (lower is better; chart metric). */
    slowdownRatio: number;
}

interface OverallSdkResult {
    id: string;
    title: string;
    rank: number;
    /** Median of the SDK's column speedups (higher is better). */
    overallRatio: number;
    /** Median of the SDK's column slowdowns (lower is better; chart metric). */
    slowdownRatio: number;
    metrics: Record<string, OverallMetricResult>;
}

interface OverallBenchmark {
    scenarios: string[];
    winner: string;
    sdks: OverallSdkResult[];
}

const OVERALL_METRICS = [
    { key: 'parseOsbMs', label: '`Parsing.parseOsb`' },
    { key: 'diagnoseOsbMs', label: '`Diagnostics.diagnoseOsb`' },
    { key: 'optimizeOsbMs', label: '`Optimize.optimizeOsb`' },
    { key: 'exportOsbMs', label: 'Export' },
    { key: 'videoMsPerFrame', label: 'Video / frame' },
    { key: 'videoMsPerSecond', label: 'Video / second' },
] as const satisfies readonly { key: keyof Result; label: string }[];

type OverallMetricKey = (typeof OVERALL_METRICS)[number]['key'];

type CrownTone = 'gold' | 'silver' | 'bronze';

const CROWN_TONES: Record<
    CrownTone,
    {
        id: string;
        label: string;
        stops: [string, string, string];
        stroke: string;
        gem: string;
        base: string;
        highlight: string;
    }
> = {
    gold: {
        id: 'osbtk-crown-gold',
        label: 'Overall winner',
        stops: ['#fff3a3', '#f7c948', '#d99a16'],
        stroke: '#a16207',
        gem: '#fff7cc',
        base: '#b7791f',
        highlight: '#fde68a',
    },
    silver: {
        id: 'osbtk-crown-silver',
        label: 'Second place',
        stops: ['#ffffff', '#cbd5e1', '#94a3b8'],
        stroke: '#475569',
        gem: '#f8fafc',
        base: '#64748b',
        highlight: '#f1f5f9',
    },
    bronze: {
        id: 'osbtk-crown-bronze',
        label: 'Third place',
        stops: ['#fcd9b6', '#cd7f32', '#92400e'],
        stroke: '#78350f',
        gem: '#fff7ed',
        base: '#92400e',
        highlight: '#fed7aa',
    },
};

function crownSvg(tone: CrownTone): string {
    const style = CROWN_TONES[tone];
    const [top, mid, bottom] = style.stops;
    return `<svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" role="img" aria-label="${style.label}" style="display:inline-block;vertical-align:-3px;margin-right:6px"><defs><linearGradient id="${style.id}" x1="0" y1="0" x2="0" y2="1"><stop offset="0" stop-color="${top}"/><stop offset="0.55" stop-color="${mid}"/><stop offset="1" stop-color="${bottom}"/></linearGradient></defs><path d="M2.5 7.5 7 11l5-7 5 7 4.5-3.5-1.8 11.5H4.3L2.5 7.5Z" fill="url(#${style.id})" stroke="${style.stroke}" stroke-width="1.2" stroke-linejoin="round"/><circle cx="12" cy="4" r="1.7" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.9"/><circle cx="2.7" cy="7.2" r="1.4" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.8"/><circle cx="21.3" cy="7.2" r="1.4" fill="${style.gem}" stroke="${style.stroke}" stroke-width="0.8"/><rect x="4.4" y="17.3" width="15.2" height="2.7" rx="1.1" fill="${style.base}"/><path d="M5.3 17.3h13.4l-.5 1.6H5.8l-.5-1.6Z" fill="${style.highlight}" opacity="0.7"/></svg>`;
}

function medianOf(values: number[]): number {
    if (!values.length) return 0;
    const sorted = [...values].sort((a, b) => a - b);
    const mid = Math.floor(sorted.length / 2);
    return sorted.length % 2 === 1 ? sorted[mid]! : (sorted[mid - 1]! + sorted[mid]!) / 2;
}

/** Median speedup of each SDK's per-dataset operation times relative to the slowest SDK. */
function buildOverall(): OverallBenchmark | undefined {
    const active = selected.filter(bench =>
        scenarios.some(scenario => results.get(scenario.id)?.has(bench.sdk))
    );
    if (active.length < 2) return undefined;
    const everyoneHasResults = (scenario: Scenario) =>
        active.every(bench => results.get(scenario.id)?.has(bench.sdk));
    let used = scenarios.filter(
        scenario => results.get(scenario.id)?.size && everyoneHasResults(scenario)
    );
    if (!used.length) used = scenarios.filter(scenario => results.get(scenario.id)?.size);
    if (!used.length) return undefined;

    const metricStats = new Map<
        OverallMetricKey,
        {
            medians: Record<string, number>;
            speedups: Record<string, number>;
            slowdowns: Record<string, number>;
        }
    >();
    for (const metric of OVERALL_METRICS) {
        const valid = active.filter(bench =>
            used.every(scenario => {
                const value = results.get(scenario.id)?.get(bench.sdk)?.[metric.key];
                return typeof value === 'number' && Number.isFinite(value) && value > 0;
            })
        );
        if (!valid.length) continue;
        const medians: Record<string, number> = {};
        for (const bench of valid) {
            medians[bench.sdk] = medianOf(
                used.map(
                    scenario => results.get(scenario.id)!.get(bench.sdk)![metric.key] as number
                )
            );
        }
        const best = Math.min(...Object.values(medians));
        const worst = Math.max(...Object.values(medians));
        if (!(best > 0 && worst > 0)) continue;
        const speedups: Record<string, number> = {};
        const slowdowns: Record<string, number> = {};
        for (const [sdk, median] of Object.entries(medians)) {
            speedups[sdk] = worst / median;
            slowdowns[sdk] = median / best;
        }
        metricStats.set(metric.key, { medians, speedups, slowdowns });
    }

    const rows = active
        .map(bench => {
            const metrics: Record<string, OverallMetricResult> = {};
            const speedups: number[] = [];
            const slowdowns: number[] = [];
            for (const metric of OVERALL_METRICS) {
                const stats = metricStats.get(metric.key);
                const medianMs = stats?.medians[bench.sdk];
                const ratio = stats?.speedups[bench.sdk];
                const slowdownRatio = stats?.slowdowns[bench.sdk];
                if (medianMs === undefined || ratio === undefined || slowdownRatio === undefined)
                    continue;
                metrics[metric.key] = { medianMs, ratio, slowdownRatio };
                speedups.push(ratio);
                slowdowns.push(slowdownRatio);
            }
            return {
                id: bench.sdk,
                title: bench.title,
                rank: 0,
                overallRatio: speedups.length ? medianOf(speedups) : 0,
                slowdownRatio: slowdowns.length ? medianOf(slowdowns) : Number.POSITIVE_INFINITY,
                metrics,
            };
        })
        .filter(row => Object.keys(row.metrics).length > 0)
        .sort((a, b) => b.overallRatio - a.overallRatio || a.title.localeCompare(b.title));
    if (!rows.length) return undefined;
    const sdks = rows.map((row, index) => ({ ...row, rank: index + 1 }));
    return {
        scenarios: used.map(scenario => scenario.id),
        winner: sdks[0]!.id,
        sdks,
    };
}

interface BenchmarkOutputs {
    report: string;
    docReport: string;
    machine: string;
    data: Record<string, unknown>;
}

function buildOutputs(): BenchmarkOutputs {
    const firstScenario = scenarios[0];
    const firstResults = firstScenario ? results.get(firstScenario.id) : undefined;
    const sections: string[] = [];
    const first = firstResults;
    if (first?.size) {
        sections.push(
            '### Per-call transport',
            '',
            '`Engine.version`, the smallest call, averaged over each timed run.',
            '',
            '| SDK | `Engine.version` per call |',
            '| --- | --- |',
            ...selected
                .filter(bench => first.has(bench.sdk))
                .map(
                    bench => `| ${bench.title} | ${first.get(bench.sdk)!.versionUs.toFixed(2)} µs |`
                ),
            '',
            `${CHART}<BenchmarkChart transport />`,
            ''
        );
    }
    for (const scenario of scenarios) {
        const byScenario = results.get(scenario.id);
        if (!byScenario?.size) continue;
        const base = byScenario.get('rust');
        sections.push(
            `### ${scenario.title}`,
            '',
            `${number(scenario.commands)} commands, ${megabytes(scenario.bytes)}.`,
            '',
            '| SDK | `Parsing.parseOsb` | `Diagnostics.diagnoseOsb` | `Optimize.optimizeOsb` | Export | Video / frame | Video / second |',
            '| --- | --- | --- | --- | --- | --- | --- |',
            ...selected
                .filter(bench => byScenario.has(bench.sdk))
                .map(bench => {
                    const r = byScenario.get(bench.sdk)!;
                    const b = bench.sdk === 'rust' ? undefined : base;
                    return `| ${bench.title} | ${ms(r.parseOsbMs, b?.parseOsbMs)} | ${ms(r.diagnoseOsbMs, b?.diagnoseOsbMs)} | ${ms(r.optimizeOsbMs, b?.optimizeOsbMs)} | ${ms(r.exportOsbMs, b?.exportOsbMs)} | ${ms(r.videoMsPerFrame, b?.videoMsPerFrame)} | ${ms(r.videoMsPerSecond, b?.videoMsPerSecond)} |`;
                }),
            '',
            `${CHART}<BenchmarkChart scenario="${scenario.id}" />`,
            '',
            '**IO context** (`IO.writeString` / `IO.readString` of the scenario storyboard text, native file system and in-memory context):',
            '',
            '| SDK | Native write | Native read | Memory write | Memory read |',
            '| --- | --- | --- | --- | --- |',
            ...selected
                .filter(bench => byScenario.has(bench.sdk) && byScenario.get(bench.sdk)?.io)
                .map(bench => {
                    const r = byScenario.get(bench.sdk)!;
                    const baseIo = bench.sdk === 'rust' ? undefined : base?.io;
                    return `| ${bench.title} | ${ms(r.io?.native?.writeMs, baseIo?.native?.writeMs)} | ${ms(r.io?.native?.readMs, baseIo?.native?.readMs)} | ${ms(r.io?.memory?.writeMs, baseIo?.memory?.writeMs)} | ${ms(r.io?.memory?.readMs, baseIo?.memory?.readMs)} |`;
                }),
            '',
            `${CHART}<BenchmarkChart scenario="${scenario.id}" io />`,
            ''
        );
    }

    const showcaseScenario = scenarios.find(item => item.id === `beatmapset-${SHOWCASE_ID}`);
    const showcaseResults = showcaseScenario ? results.get(showcaseScenario.id) : undefined;
    const optimizationBySdk = new Map<string, OptimizationProfileResult[]>();
    for (const bench of selected) {
        const profiles = showcaseResults?.get(bench.sdk)?.optimization;
        if (profiles?.length) optimizationBySdk.set(bench.sdk, profiles);
    }
    const referenceOptimization =
        optimizationBySdk.get('rust') ?? optimizationBySdk.values().next().value ?? [];
    if (showcaseScenario && referenceOptimization.length) {
        const sdkHeaders = selected.filter(bench => optimizationBySdk.has(bench.sdk));
        sections.push(
            '### Optimization features',
            '',
            `Measured on ${showcaseScenario.title} with \`Optimize.optimizeOsb\`; each row enables one option (or the combined \`all\` set). Command counts come from the optimizer stats, sizes are the UTF-8 \`.osb\` bytes before and after.`,
            '',
            `| Pass | Commands | Size | ${sdkHeaders.map(bench => bench.title).join(' | ')} |`,
            `| --- | --- | --- | ${sdkHeaders.map(() => '---').join(' | ')} |`,
            ...referenceOptimization.map(profile => {
                const rust = optimizationBySdk.get('rust')?.find(item => item.id === profile.id);
                const times = sdkHeaders
                    .map(bench => {
                        const value = optimizationBySdk
                            .get(bench.sdk)
                            ?.find(item => item.id === profile.id)?.ms;
                        return ms(value, bench.sdk === 'rust' ? undefined : rust?.ms);
                    })
                    .join(' | ');
                const label = OPTIMIZATION_PROFILES[profile.id] ?? profile.id;
                return `| \`${profile.id}\`: ${label} | ${change(profile.commandsBefore, profile.commandsAfter, value => number(value))} | ${change(profile.bytesBefore, profile.bytesAfter, bytesLabel)} | ${times} |`;
            }),
            '',
            `${CHART}<OptimizationChart />`,
            '',
            `${CHART}<OptimizationChart mode="time" />`,
            ''
        );
    }

    const overall = buildOverall();
    if (overall) {
        const columns = OVERALL_METRICS.filter(metric =>
            overall.sdks.some(row => row.metrics[metric.key])
        );
        const count = overall.scenarios.length;
        sections.push(
            '### Overall comparison',
            '',
            `Median of each SDK's per-dataset time for every operation over the ${number(count)} completed ${count === 1 ? 'scenario' : 'scenarios'}, with each median shown as a speedup relative to the slowest SDK in its column (1.00x = slowest; higher is faster). The **overall** figure is the median of an SDK's column speedups (higher wins), and the top three are marked with gold, silver and bronze crowns.`,
            '',
            `| # | SDK | ${columns.map(metric => metric.label).join(' | ')} | Overall |`,
            `| --- | --- | ${columns.map(() => '---').join(' | ')} | --- |`,
            ...overall.sdks.map(row => {
                const cells = columns.map(metric => {
                    const stat = row.metrics[metric.key];
                    return stat ? `${duration(stat.medianMs)} (${stat.ratio.toFixed(2)}x)` : '-';
                });
                const winner = row.id === overall.winner;
                const podium = row.rank >= 1 && row.rank <= 3;
                const tone: CrownTone | undefined =
                    row.rank === 1
                        ? 'gold'
                        : row.rank === 2
                          ? 'silver'
                          : row.rank === 3
                            ? 'bronze'
                            : undefined;
                const title = `${tone ? `${crownSvg(tone)} ` : ''}${podium ? `**${row.title}**` : row.title}`;
                const overallCell = winner
                    ? `**${row.overallRatio.toFixed(2)}x**`
                    : `${row.overallRatio.toFixed(2)}x`;
                return `| ${row.rank} | ${title} | ${cells.join(' | ')} | ${overallCell} |`;
            }),
            '',
            `${CHART}<OverallChart />`,
            ''
        );
    }

    const machine = `${process.platform} ${release()}, ${cpus()[0]?.model.trim() ?? 'unknown CPU'}`;
    const report = sections
        .filter(line => !line.startsWith(CHART))
        .join('\n')
        .replace(/\n{3,}/g, '\n\n')
        .trimEnd();
    const docReport = sections
        .map(line => (line.startsWith(CHART) ? line.slice(CHART.length) : line))
        .join('\n')
        .trimEnd();
    const data: Record<string, unknown> = {
        machine,
        generatedAt: new Date().toISOString(),
        sdks: selected
            .filter(bench => scenarios.some(scenario => results.get(scenario.id)?.has(bench.sdk)))
            .map(bench => ({ id: bench.sdk, title: bench.title })),
        transport: Object.fromEntries(
            [...(first ?? new Map<string, Result>())].map(([sdk, result]) => [
                sdk,
                result.versionUs,
            ])
        ),
        scenarios: scenarios
            .filter(scenario => results.get(scenario.id)?.size)
            .map(scenario => ({
                id: scenario.id,
                name: scenario.name,
                ...(scenario.link ? { link: scenario.link } : {}),
                commands: scenario.commands,
                bytes: scenario.bytes,
                results: Object.fromEntries(
                    [...results.get(scenario.id)!].map(
                        ([
                            sdk,
                            {
                                sdk: _sdk,
                                versionUs: _version,
                                optimization: _optimization,
                                ...times
                            },
                        ]) => [sdk, times]
                    )
                ),
            })),
        ...(showcaseScenario && referenceOptimization.length
            ? {
                  optimization: {
                      scenarioId: showcaseScenario.id,
                      scenarioName: showcaseScenario.name,
                      ...(showcaseScenario.link ? { scenarioLink: showcaseScenario.link } : {}),
                      profiles: referenceOptimization.map(profile => ({
                          id: profile.id,
                          label: OPTIMIZATION_PROFILES[profile.id] ?? profile.id,
                          commandsBefore: profile.commandsBefore,
                          commandsAfter: profile.commandsAfter,
                          bytesBefore: profile.bytesBefore,
                          bytesAfter: profile.bytesAfter,
                          times: Object.fromEntries(
                              [...optimizationBySdk]
                                  .map(([sdk, profiles]) => [
                                      sdk,
                                      profiles.find(item => item.id === profile.id)?.ms,
                                  ])
                                  .filter(
                                      (entry): entry is [string, number] => entry[1] !== undefined
                                  )
                          ),
                      })),
                  },
              }
            : {}),
        ...(overall
            ? {
                  overall: {
                      scenarios: overall.scenarios,
                      winner: overall.winner,
                      sdks: overall.sdks,
                  },
              }
            : {}),
    };
    return { report, docReport, machine, data };
}

function rawResultsSnapshot(outputs: BenchmarkOutputs): Record<string, unknown> {
    return {
        schemaVersion: 1,
        machine: outputs.machine,
        generatedAt: new Date().toISOString(),
        options: {
            runs: runs ?? null,
            warmups,
            versionCalls,
            videoSeconds: process.env.OSBTK_BENCH_VIDEO_SECONDS ?? null,
            only: only ?? null,
        },
        selectedSdks: selected.map(bench => ({ id: bench.sdk, title: bench.title })),
        scenarios: scenarios
            .filter(scenario => results.get(scenario.id)?.size)
            .map(scenario => ({
                id: scenario.id,
                title: scenario.title,
                name: scenario.name,
                ...(scenario.link ? { link: scenario.link } : {}),
                real: scenario.real,
                commands: scenario.commands,
                bytes: scenario.bytes,
                env: Object.fromEntries(
                    Object.entries(scenario.env).map(([key, value]) => [
                        key,
                        value.startsWith(root) ? `~${value.slice(root.length)}` : value,
                    ])
                ),
                results: Object.fromEntries(results.get(scenario.id)!),
            })),
        skipped: [...skipped],
    };
}

/**
 * Saves a checkpoint after every completed individual benchmark. The partial
 * results are written to `artifacts/bench-results.json`; with `--write`, the
 * docs page and chart data are refreshed too, so a failure later in the run
 * still leaves every completed result recorded.
 */
function persistProgress(outputs: BenchmarkOutputs, announce = false): void {
    const artifactsDir = join(root, 'artifacts');
    mkdirSync(artifactsDir, { recursive: true });
    const snapshotPath = join(artifactsDir, 'bench-results.json');
    writeFileSync(snapshotPath, `${JSON.stringify(rawResultsSnapshot(outputs), null, 4)}\n`);

    if (write) {
        const path = join(root, 'docs', 'benchmarks.md');
        const start = '<!-- bench:start -->';
        const end = '<!-- bench:end -->';
        const doc = readFileSync(path, 'utf8');
        const from = doc.indexOf(start);
        const to = doc.indexOf(end);
        if (from === -1 || to === -1) throw new Error(`${path} has no ${start} / ${end} markers`);
        const videoSeconds = process.env.OSBTK_BENCH_VIDEO_SECONDS;
        const snapshotOptions = [
            `${runs ?? 'default'} timed ${runs === 1 ? 'run' : 'runs'}`,
            `${warmups} warm-${warmups === 1 ? 'up' : 'ups'}`,
            `${number(versionCalls)} version calls`,
            videoSeconds
                ? `video ${videoSeconds}s clip from the export start time`
                : 'full-length video',
        ].join(', ');
        const body = `${start}\n\nMeasured on ${outputs.machine}. The ratio beside each figure is against the Rust SDK.\n\nSnapshot options: ${snapshotOptions}.\n\n${outputs.docReport}\n\n${end}`;
        writeFileSync(path, doc.slice(0, from) + body + doc.slice(to + end.length));
        // The same results for the docs charts (docs/.vitepress/theme/benchmarks.ts).
        const dataPath = join(root, 'docs', '.vitepress', 'data', 'benchmarks.json');
        writeFileSync(dataPath, `${JSON.stringify(outputs.data, null, 4)}\n`);
    }
    if (announce) console.log(`saved progress -> ${snapshotPath}${write ? ' (docs updated)' : ''}`);
    else console.log(`    saved progress -> ${snapshotPath}${write ? ' (docs updated)' : ''}`);
}

// ---- run -----------------------------------------------------------------------

/** results[scenario id][sdk] */
const results = new Map<string, Map<string, Result>>();
const skipped = new Set<string>();

if (fromLog) {
    // Rebuild the docs checkpoint from a live benchmark log (for a run started
    // before checkpoints were written to disk after every benchmark).
    const logPath = join(root, 'artifacts', 'bench-live.log');
    const benchByTitle = new Map(BENCHES.map(bench => [bench.title, bench]));
    const scenarioById = new Map(scenarios.map(scenario => [scenario.id, scenario]));
    let current: Scenario | undefined;
    const log = readFileSync(logPath, 'utf8').replace(/^\uFEFF/, '');
    for (const raw of log.split(/\r?\n/)) {
        if (raw.startsWith('=== ')) {
            const id = raw.slice(4).split(':')[0]?.trim() ?? '';
            current = scenarioById.get(id);
            if (current && !results.has(id)) results.set(id, new Map());
            continue;
        }
        if (!current) continue;
        const content = raw.trimStart();
        const separator = content.indexOf(': ');
        if (separator === -1) continue;
        const bench = benchByTitle.get(content.slice(0, separator));
        if (!bench) continue;
        const payload = content.slice(separator + 2);
        if (payload.startsWith('skipped')) {
            skipped.add(bench.title);
            continue;
        }
        try {
            const result = JSON.parse(payload) as Result;
            if (result.videoExportMs !== undefined && result.videoFrames && result.videoSeconds) {
                result.videoMsPerFrame = +(result.videoExportMs / result.videoFrames).toFixed(2);
                result.videoMsPerSecond = +(result.videoExportMs / result.videoSeconds).toFixed(2);
            }
            results.get(current.id)!.set(bench.sdk, result);
        } catch {
            // Ignore an incomplete line while the log is still being written.
        }
    }
    const outputs = buildOutputs();
    console.log(outputs.report);
    persistProgress(outputs, true);
    process.exit(0);
}

for (const [index, scenario] of scenarios.entries()) {
    console.log(
        `\n=== ${scenario.id}: ${number(scenario.commands)} commands, ${megabytes(scenario.bytes)}`
    );
    const byScenario = new Map<string, Result>();
    results.set(scenario.id, byScenario);
    const env: Record<string, string> = {
        ...scenario.env,
        OSBTK_BENCH_RUNS: String(runs ?? (scenario.real ? 3 : 7)),
        OSBTK_BENCH_WARMUPS: String(warmups),
        // The per-call cost is measured once, in the first scenario.
        OSBTK_BENCH_VERSION_CALLS: String(index === 0 ? versionCalls : 1),
        ...(scenario.id === `beatmapset-${SHOWCASE_ID}`
            ? { OSBTK_BENCH_PIPELINE: '1', OSBTK_BENCH_OPTIMIZE: '1' }
            : {}),
    };
    for (const bench of selected) {
        const child = spawn(bench, env);
        const line = child.stdout?.split(/\r?\n/).find(text => text.startsWith('BENCH '));
        if (child.status !== 0 || !line) {
            const reason = child.error
                ? child.error.message
                : `exit ${child.status}, no BENCH line`;
            console.log(`    ${bench.title}: skipped (${reason})`);
            skipped.add(bench.title);
            persistProgress(buildOutputs());
            continue;
        }
        const result = JSON.parse(line.slice('BENCH '.length)) as Result;
        if (result.videoExportMs !== undefined && result.videoFrames && result.videoSeconds) {
            result.videoMsPerFrame = +(result.videoExportMs / result.videoFrames).toFixed(2);
            result.videoMsPerSecond = +(result.videoExportMs / result.videoSeconds).toFixed(2);
        }
        console.log(`    ${bench.title}: ${JSON.stringify(result)}`);
        byScenario.set(bench.sdk, result);
        persistProgress(buildOutputs());
    }
}

const outputs = buildOutputs();
console.log(`\n${outputs.report}\n\nMeasured on ${outputs.machine}.`);
if (skipped.size) console.log(`skipped: ${[...skipped].join(', ')}`);
persistProgress(outputs, true);
if (write) {
    console.log(`wrote ${join(root, 'docs', 'benchmarks.md')}`);
    console.log(`wrote ${join(root, 'docs', '.vitepress', 'data', 'benchmarks.json')}`);
}
