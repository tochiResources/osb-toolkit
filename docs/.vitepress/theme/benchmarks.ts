// The benchmark results `yarn bench --write` saves, and the chart helpers the
// benchmark components share.
import data from '../data/benchmarks.json';

/** Read/write timings of one SDK's IO context, in milliseconds. */
export interface IoContextTimes {
    writeMs: number;
    readMs: number;
}

/** The median times of one SDK in one scenario, in milliseconds. */
export interface BenchmarkTimes {
    parseOsbMs: number;
    diagnoseOsbMs: number;
    optimizeOsbMs: number;
    exportOsbMs?: number;
    /** `Media.exportStoryboardVideo` per frame of the scenario storyboard. */
    videoMsPerFrame?: number;
    /** `Media.exportStoryboardVideo` per second of video. */
    videoMsPerSecond?: number;
    /** `IO.writeString` / `IO.readString` timings in the native and memory contexts. */
    io?: { native?: IoContextTimes; memory?: IoContextTimes };
}

export interface BenchmarkScenario {
    id: string;
    /** Plain-text name (a generated size, a file name, or a beatmap's artist and title). */
    name: string;
    /** The osu! beatmap set page, for real storyboards. */
    link?: string;
    commands: number;
    bytes: number;
    results: Record<string, BenchmarkTimes>;
}

export interface OptimizationProfileBenchmark {
    id: string;
    label: string;
    commandsBefore: number;
    commandsAfter: number;
    bytesBefore: number;
    bytesAfter: number;
    /** Median optimization time in milliseconds, by SDK. */
    times: Record<string, number>;
}

export interface BenchmarkOptimization {
    scenarioId: string;
    scenarioName: string;
    scenarioLink?: string;
    profiles: OptimizationProfileBenchmark[];
}

/** One SDK's median operation time over the completed scenarios. */
export interface OverallMetricResult {
    medianMs: number;
    /** Speedup over the slowest SDK in this column (higher is better). */
    ratio: number;
    /** Slowdown against the fastest SDK in this column (lower is better). */
    slowdownRatio: number;
}

export interface OverallSdkResult {
    id: string;
    title: string;
    rank: number;
    /** Median of the SDK's operation speedups; higher is better. */
    overallRatio: number;
    /** Median of the SDK's operation slowdowns; lower is better. */
    slowdownRatio: number;
    metrics: Record<string, OverallMetricResult>;
}

export interface BenchmarkOverall {
    scenarios: string[];
    winner: string;
    sdks: OverallSdkResult[];
}

export interface BenchmarkData {
    machine: string;
    generatedAt: string;
    sdks: { id: string; title: string }[];
    /** `Engine.version` per call, in microseconds, by SDK. */
    transport: Record<string, number>;
    scenarios: BenchmarkScenario[];
    /** Per-option optimization results for the showcase storyboard. */
    optimization?: BenchmarkOptimization;
    /** Median comparison across the completed scenarios. */
    overall?: BenchmarkOverall;
}

export const benchmarks = data as BenchmarkData;

/** The operations a scenario measures, in table order. */
export const OPERATIONS = [
    { key: 'parseOsbMs', label: 'Parsing.parseOsb', color: '#3b82f6' },
    { key: 'diagnoseOsbMs', label: 'Diagnostics.diagnoseOsb', color: '#f59e0b' },
    { key: 'optimizeOsbMs', label: 'Optimize.optimizeOsb', color: '#10b981' },
    { key: 'exportOsbMs', label: 'IO.exportStoryboard + write', color: '#ec4899' },
    { key: 'videoMsPerFrame', label: 'Media.exportStoryboardVideo / frame', color: '#0ea5e9' },
    { key: 'videoMsPerSecond', label: 'Media.exportStoryboardVideo / second', color: '#f97316' },
] as const satisfies readonly { key: keyof BenchmarkTimes; label: string; color: string }[];

/** A duration in the largest unit that keeps it at or above 1: ms, s, min or h. */
export function duration(milliseconds: number): string {
    const units: [string, number][] = [
        ['h', 3_600_000],
        ['min', 60_000],
        ['s', 1000],
    ];
    for (const [unit, size] of units) {
        if (milliseconds >= size) return `${(milliseconds / size).toFixed(2)} ${unit}`;
    }
    return `${milliseconds >= 100 ? milliseconds.toFixed(0) : milliseconds.toFixed(1)} ms`;
}

/** Axis, grid and legend colours that follow the VitePress light/dark mode. */
export function themeColors(isDark: boolean) {
    return isDark
        ? {
              text: 'rgba(255, 255, 245, 0.86)',
              muted: 'rgba(235, 235, 245, 0.6)',
              grid: 'rgba(84, 84, 88, 0.48)',
          }
        : {
              text: 'rgba(60, 60, 67)',
              muted: 'rgba(60, 60, 67, 0.78)',
              grid: 'rgba(60, 60, 67, 0.12)',
          };
}
