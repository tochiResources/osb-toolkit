// Node video export and probing through the system ffmpeg/ffprobe binaries.
//
// WASM cannot start processes, so on Node the native library renders frames and
// builds the ffmpeg arguments; this host runs ffmpeg and feeds it the frames.
import type * as ChildProcess from 'node:child_process';
import type * as Fs from 'node:fs';
import type * as Path from 'node:path';

import { reportHostProgress } from '../runtime/progress.js';
import type { ProgressCallback } from '../runtime/progress.js';
import { nodeBuiltin } from '../runtime/require.js';
import { createStoryboardVideo, invoke, mediaProbeArgs, parseMediaProbe } from '../runtime/wasm.js';
import type {
    ExportedSegment,
    MediaInfo,
    MediaInfoRequest,
    StoryboardVideoExportRequest,
    StoryboardVideoFrames,
} from './types.js';

const FFMPEG_DOWNLOAD = 'https://ffmpeg.org/download.html';

interface MediaTools {
    ffmpeg?: string;
    ffprobe?: string;
}

interface NodeProcess {
    env: Record<string, string | undefined>;
    platform: string;
}

function nodeProcess(): NodeProcess {
    const process = (globalThis as { process?: NodeProcess }).process;
    if (!process) throw new Error('The Node media host requires a Node process.');
    return process;
}

function builtin<T>(id: string): T {
    const module = nodeBuiltin<T>(id);
    if (!module) throw new Error(`The Node media host requires the ${id} built-in module.`);
    return module;
}

function fs(): typeof Fs {
    return builtin<typeof Fs>('node:fs');
}

function path(): typeof Path {
    return builtin<typeof Path>('node:path');
}

function childProcess(): typeof ChildProcess {
    return builtin<typeof ChildProcess>('node:child_process');
}

function configuredTools(): MediaTools {
    const value = invoke({ op: 'Media.tools' });
    if (typeof value !== 'object' || value === null) return {};
    const tools = value as Record<string, unknown>;
    return {
        ...(typeof tools.ffmpeg === 'string' ? { ffmpeg: tools.ffmpeg } : {}),
        ...(typeof tools.ffprobe === 'string' ? { ffprobe: tools.ffprobe } : {}),
    };
}

/** The ffmpeg/ffprobe tools configured through `Media.setTools` (no PATH search). */
export function configuredMediaTools(): MediaTools {
    const tools = configuredTools();
    const ffmpeg = nonBlank(tools.ffmpeg);
    const ffprobe = nonBlank(tools.ffprobe);
    return {
        ...(ffmpeg ? { ffmpeg } : {}),
        ...(ffprobe ? { ffprobe } : {}),
    };
}

function nonBlank(value: string | null | undefined): string | undefined {
    if (typeof value !== 'string') return undefined;
    const trimmed = value.trim();
    return trimmed.length > 0 ? trimmed : undefined;
}

function isFile(file: string): boolean {
    try {
        return fs().existsSync(file) && fs().statSync(file).isFile();
    } catch {
        return false;
    }
}

function executableName(name: string): string {
    return nodeProcess().platform === 'win32' ? `${name}.exe` : name;
}

function missingToolMessage(name: string, option: string): string {
    return (
        `${name} was not found on PATH. Install FFmpeg (${FFMPEG_DOWNLOAD}) and add its bin ` +
        `folder to PATH, or point osbTK at the executable: \`${option}\` on the request, or ` +
        '`Media.setTools` for every media operation.'
    );
}

function findOnPath(name: string): string | undefined {
    const process = nodeProcess();
    const directories = (process.env.PATH ?? process.env.Path ?? '').split(path().delimiter);
    const extensions =
        process.platform === 'win32'
            ? (process.env.PATHEXT ?? '.EXE;.CMD;.BAT;.COM').split(';').filter(Boolean)
            : [];
    for (const directory of directories) {
        if (!directory) continue;
        if (process.platform !== 'win32') {
            const candidate = path().join(directory, name);
            if (isFile(candidate)) return candidate;
        }
        for (const extension of extensions) {
            const candidate = path().join(directory, `${name}${extension}`);
            if (isFile(candidate)) return candidate;
        }
    }
    return undefined;
}

function existingTool(name: string, file: string, source: string): string {
    if (isFile(file)) return file;
    throw new Error(`the ${name} executable set with ${source} does not exist: ${file}`);
}

function resolveTool(
    name: 'ffmpeg' | 'ffprobe',
    requestPath: string | null | undefined,
    configured: string | undefined,
    sibling?: () => string | undefined
): string {
    const option = name === 'ffmpeg' ? 'ffmpegPath' : 'ffprobePath';
    const requested = nonBlank(requestPath);
    if (requested) return existingTool(name, requested, `\`${option}\``);
    const processConfigured = nonBlank(configured);
    if (processConfigured) return existingTool(name, processConfigured, '`Media.setTools`');
    const nextToFfmpeg = sibling?.();
    if (nextToFfmpeg) return nextToFfmpeg;
    const found = findOnPath(name);
    if (found) return found;
    throw new Error(missingToolMessage(name, option));
}

function ffprobeSibling(configuredFfmpeg: string | undefined): string | undefined {
    const ffmpeg = nonBlank(configuredFfmpeg);
    if (!ffmpeg) return undefined;
    const candidate = path().join(path().dirname(ffmpeg), executableName('ffprobe'));
    return isFile(candidate) ? candidate : undefined;
}

function spawnError(error: unknown, name: string, option: string): Error {
    if ((error as { code?: unknown } | null)?.code === 'ENOENT') {
        return new Error(missingToolMessage(name, option));
    }
    return error instanceof Error ? error : new Error(String(error));
}

async function runTool(
    executable: string,
    name: 'ffmpeg' | 'ffprobe',
    option: string,
    args: string[]
): Promise<{ code: number | null; signal: string | null; stdout: string; stderr: string }> {
    const { spawn } = childProcess();
    let child: ChildProcess.ChildProcess;
    try {
        child = spawn(executable, args, { stdio: ['ignore', 'pipe', 'pipe'] });
    } catch (error) {
        throw spawnError(error, name, option);
    }
    const stdout: Buffer[] = [];
    const stderr: Buffer[] = [];
    return await new Promise((resolve, reject) => {
        let settled = false;
        child.once('error', error => {
            if (settled) return;
            settled = true;
            reject(spawnError(error, name, option));
        });
        child.stdout?.on('data', (chunk: Buffer) => stdout.push(chunk));
        child.stderr?.on('data', (chunk: Buffer) => stderr.push(chunk));
        child.once('close', (code, signal) => {
            if (settled) return;
            settled = true;
            resolve({
                code,
                signal,
                stdout: Buffer.concat(stdout).toString('utf8'),
                stderr: Buffer.concat(stderr).toString('utf8'),
            });
        });
    });
}

async function probeOutput(
    file: string,
    ffprobePath: string | null | undefined
): Promise<MediaInfo> {
    const configured = configuredTools();
    const ffprobe = resolveTool('ffprobe', ffprobePath, configured.ffprobe, () =>
        ffprobeSibling(configured.ffmpeg)
    );
    const result = await runTool(ffprobe, 'ffprobe', 'ffprobePath', mediaProbeArgs(file));
    if (result.code !== 0) {
        const message = result.stderr.trim();
        throw new Error(message || `ffprobe could not read ${file}`);
    }
    return parseMediaProbe(result.stdout);
}

async function encodeFrames(
    frames: StoryboardVideoFrames,
    args: string[],
    ffmpeg: string,
    onProgress?: ProgressCallback
): Promise<void> {
    const { spawn } = childProcess();
    let child: ChildProcess.ChildProcess;
    try {
        child = spawn(ffmpeg, args, { stdio: ['pipe', 'ignore', 'pipe'] });
    } catch (error) {
        throw spawnError(error, 'ffmpeg', 'ffmpegPath');
    }
    let spawnFailure: Error | undefined;
    let stdinFailure: Error | undefined;
    let wake: (() => void) | undefined;
    const wakeWriter = (): void => {
        const listener = wake;
        wake = undefined;
        listener?.();
    };

    let exitSettled = false;
    let resolveExit: (result: { code: number | null; signal: string | null }) => void = () => {};
    const exited = new Promise<{ code: number | null; signal: string | null }>(resolve => {
        resolveExit = resolve;
    });
    const finishExit = (code: number | null, signal: string | null): void => {
        if (exitSettled) return;
        exitSettled = true;
        resolveExit({ code, signal });
    };
    child.once('error', error => {
        spawnFailure = spawnError(error, 'ffmpeg', 'ffmpegPath');
        wakeWriter();
        finishExit(null, null);
    });
    child.once('close', (code, signal) => finishExit(code, signal));
    const stderr: Buffer[] = [];
    child.stderr?.on('data', (chunk: Buffer) => stderr.push(chunk));
    const stdin = child.stdin;
    if (!stdin) {
        child.kill();
        throw new Error('ffmpeg: no stdin');
    }
    stdin.on('error', error => {
        stdinFailure ??= error;
        wakeWriter();
    });
    stdin.on('drain', wakeWriter);
    stdin.on('close', wakeWriter);

    let writeFailure: Error | undefined;
    const total = frames.frameCount;
    reportHostProgress(onProgress, 'Media.exportStoryboardVideo', 'encode', 0, total);
    try {
        for (let index = 0; index < total; index++) {
            if (spawnFailure || stdinFailure) {
                writeFailure = spawnFailure ?? stdinFailure;
                break;
            }
            if (stdin.destroyed) {
                writeFailure = new Error('stdin closed');
                break;
            }
            let flushed: boolean;
            try {
                flushed = stdin.write(frames.render(index));
            } catch (error) {
                writeFailure = error instanceof Error ? error : new Error(String(error));
                break;
            }
            if (!flushed) {
                await new Promise<void>(resolve => {
                    wake = resolve;
                    if (spawnFailure || stdinFailure || stdin.destroyed) wakeWriter();
                });
            }
            reportHostProgress(
                onProgress,
                'Media.exportStoryboardVideo',
                'encode',
                index + 1,
                total
            );
        }
        if (!writeFailure && !spawnFailure && !stdinFailure) stdin.end();
        else stdin.destroy();
    } catch (error) {
        writeFailure = error instanceof Error ? error : new Error(String(error));
        stdin.destroy();
    }

    const result = await exited;
    if (spawnFailure) throw spawnFailure;
    if (result.code !== 0) {
        const message = Buffer.concat(stderr).toString('utf8').trim();
        throw new Error(
            message ||
                `ffmpeg exited with ${result.signal ? `signal ${result.signal}` : `code ${result.code}`}`
        );
    }
    if (writeFailure) throw new Error(`ffmpeg: ${writeFailure.message}`);
}

/** Renders a storyboard to a video with the system ffmpeg on Node (one file per segment). */
export async function exportStoryboardVideo(
    request: StoryboardVideoExportRequest,
    onProgress?: ProgressCallback
): Promise<MediaInfo> {
    const progress = onProgress ?? request.onProgress;
    if (request.time != null || request.times != null) {
        throw new Error(
            '`time`/`times` only apply to `Media.exportStoryboardFrames`; use `start`/`end` or `segments`'
        );
    }
    const segments = request.segments;
    if (segments == null) return await exportOneVideo(request, progress);
    if (segments.length === 0) {
        throw new Error('`segments` is empty: pass at least one `{ start, end }`');
    }
    const digits = Math.max(2, String(segments.length).length);
    const outputs = new Set<string>();
    const exported: ExportedSegment[] = [];
    let total: MediaInfo | undefined;
    for (const [index, segment] of segments.entries()) {
        const number = index + 1;
        const start = segment.start ?? request.start ?? null;
        const end = segment.end ?? request.end ?? null;
        if (start != null && end != null && end <= start) {
            throw new Error(
                `segment ${number}: \`end\` (${end}) must be after \`start\` (${start})`
            );
        }
        const output = segment.output?.trim() || numberedFile(request.output, number, digits);
        if (outputs.has(output)) {
            throw new Error(`segment ${number}: another segment already writes \`${output}\``);
        }
        outputs.add(output);
        const one: StoryboardVideoExportRequest = {
            ...request,
            segments: null,
            start,
            end,
            output,
        };
        let info: MediaInfo;
        try {
            info = await exportOneVideo(one, progress);
        } catch (error) {
            throw new Error(
                `segment ${number}: ${error instanceof Error ? error.message : String(error)}`
            );
        }
        const resolvedStart = start ?? 0;
        exported.push({
            output,
            start: resolvedStart,
            end: resolvedStart + info.duration,
            duration: info.duration,
            frames: Math.round(info.duration * (request.fps ?? 60)),
        });
        total = total ? { ...total, duration: total.duration + info.duration } : { ...info };
    }
    return { ...(total as MediaInfo), segments: exported };
}

/** `out/preview.mp4` -> `out/preview_01.mp4` (the native exporter's naming). */
function numberedFile(file: string, number: number, digits: number): string {
    const nameStart = Math.max(file.lastIndexOf('/'), file.lastIndexOf('\\')) + 1;
    const dot = file.lastIndexOf('.');
    const suffix = `_${String(number).padStart(digits, '0')}`;
    return dot > nameStart
        ? `${file.slice(0, dot)}${suffix}${file.slice(dot)}`
        : `${file}${suffix}`;
}

async function exportOneVideo(
    request: StoryboardVideoExportRequest,
    progress?: ProgressCallback
): Promise<MediaInfo> {
    const frames = createStoryboardVideo(request);
    try {
        const args = JSON.parse(frames.ffmpegArgs()) as string[];
        const configured = configuredTools();
        const ffmpeg = resolveTool('ffmpeg', request.ffmpegPath, configured.ffmpeg);
        const directory = path().dirname(request.output);
        if (directory && directory !== '.') {
            fs().mkdirSync(directory, { recursive: true });
        }
        await encodeFrames(frames, args, ffmpeg, progress);
    } finally {
        frames.free();
    }
    reportHostProgress(progress, 'Media.exportStoryboardVideo', 'probe', 0, 1);
    const info = await probeOutput(request.output, request.ffprobePath);
    reportHostProgress(progress, 'Media.exportStoryboardVideo', 'complete', 1, 1, undefined, true);
    return info;
}

/** Reads a media file's metadata with the system ffprobe on Node. */
export async function mediaInfo(request: MediaInfoRequest): Promise<MediaInfo> {
    return await probeOutput(request.path, request.ffprobePath);
}

function runToolSync(
    executable: string,
    name: 'ffmpeg' | 'ffprobe',
    option: string,
    args: string[]
): { status: number | null; stdout: string; stderr: string; error?: Error } {
    const { spawnSync } = childProcess();
    const result = spawnSync(executable, args, {
        encoding: 'utf8',
        maxBuffer: 64 * 1024 * 1024,
    }) as ChildProcess.SpawnSyncReturns<string>;
    if (result.error) {
        return {
            status: null,
            stdout: result.stdout ?? '',
            stderr: result.stderr ?? '',
            error: spawnError(result.error, name, option),
        };
    }
    return {
        status: result.status,
        stdout: result.stdout ?? '',
        stderr: result.stderr ?? '',
    };
}

function probeOutputSync(file: string, ffprobePath: string | null | undefined): MediaInfo {
    const configured = configuredTools();
    const ffprobe = resolveTool('ffprobe', ffprobePath, configured.ffprobe, () =>
        ffprobeSibling(configured.ffmpeg)
    );
    const result = runToolSync(ffprobe, 'ffprobe', 'ffprobePath', mediaProbeArgs(file));
    if (result.error) throw result.error;
    if (result.status !== 0) {
        const message = result.stderr.trim();
        throw new Error(message || `ffprobe could not read ${file}`);
    }
    return parseMediaProbe(result.stdout);
}

function ffmpegPathFor(requestFfmpegPath: string | null | undefined): string {
    const configured = configuredTools();
    return resolveTool('ffmpeg', requestFfmpegPath, configured.ffmpeg);
}

function runFfmpegSync(args: string[], requestFfmpegPath: string | null | undefined): void {
    const ffmpeg = ffmpegPathFor(requestFfmpegPath);
    const result = runToolSync(ffmpeg, 'ffmpeg', 'ffmpegPath', args);
    if (result.error) throw result.error;
    if (result.status !== 0) {
        const message = result.stderr.trim();
        throw new Error(message || `ffmpeg exited with code ${result.status}`);
    }
}

function ensureParent(file: string): void {
    const directory = path().dirname(file);
    if (directory && directory !== '.') fs().mkdirSync(directory, { recursive: true });
}

/** The media tools found now (ffmpeg/ffprobe), for `Media.findTools` on Node. */
export function findMediaTools(): { ffmpeg?: string; ffprobe?: string } {
    const configured = configuredTools();
    const ffmpeg = nonBlank(configured.ffmpeg) ?? findOnPath('ffmpeg');
    const ffprobe =
        nonBlank(configured.ffprobe) ?? ffprobeSibling(configured.ffmpeg) ?? findOnPath('ffprobe');
    return {
        ...(ffmpeg ? { ffmpeg } : {}),
        ...(ffprobe ? { ffprobe } : {}),
    };
}

export interface ExtractFramesExportRequest {
    onProgress?: ProgressCallback;
    input: string;
    outputDir: string;
    fps?: number | null;
    start?: number | null;
    end?: number | null;
    pixelFormat?: string | null;
    count?: number | null;
    width?: number | null;
    height?: number | null;
    ffmpegPath?: string | null;
}

export interface EncodeVideoExportRequest {
    onProgress?: ProgressCallback;
    inputPattern: string;
    output: string;
    fps: number;
    codec?: string | null;
    crf?: number | null;
    pixelFormat?: string | null;
    ffmpegPath?: string | null;
    ffprobePath?: string | null;
}

export interface ExtractAudioExportRequest {
    onProgress?: ProgressCallback;
    input: string;
    output: string;
    ffmpegPath?: string | null;
}

/** Extracts image frames with the system ffmpeg on Node (`Media.extractFrames`). */
export function extractFramesSync(request: ExtractFramesExportRequest): {
    count: number;
    outputDir: string;
    pattern: string;
} {
    const outputDir = request.outputDir;
    fs().mkdirSync(outputDir, { recursive: true });
    const pattern = path().join(outputDir, 'frame_%04d.png');
    const args = ['-y', '-v', 'error'];
    if (request.start !== undefined && request.start !== null) {
        args.push('-ss', String(request.start));
    }
    args.push('-i', request.input);
    if (request.end !== undefined && request.end !== null) {
        const start = request.start ?? 0;
        args.push('-t', String(Math.max(0, request.end - start)));
    }
    const filters: string[] = [];
    if (request.fps !== undefined && request.fps !== null) {
        filters.push(`fps=${request.fps}`);
    }
    if (
        (request.width !== undefined && request.width !== null) ||
        (request.height !== undefined && request.height !== null)
    ) {
        const width = request.width ?? -2;
        const height = request.height ?? -2;
        filters.push(`scale=${width}:${height}`);
    }
    if (filters.length > 0) args.push('-vf', filters.join(','));
    if (request.pixelFormat) args.push('-pix_fmt', request.pixelFormat);
    if (request.count !== undefined && request.count !== null) {
        args.push('-frames:v', String(request.count));
    }
    args.push('-start_number', '0');
    args.push(pattern);
    runFfmpegSync(args, request.ffmpegPath);
    const count = fs()
        .readdirSync(outputDir)
        .filter(entry => entry.startsWith('frame_')).length;
    return { count, outputDir, pattern: 'frame_%04d.png' };
}

/** Encodes an image sequence with the system ffmpeg on Node (`Media.encodeVideo`). */
export function encodeVideoSync(request: EncodeVideoExportRequest): MediaInfo {
    ensureParent(request.output);
    const args = [
        '-y',
        '-v',
        'error',
        '-framerate',
        String(request.fps),
        '-i',
        request.inputPattern,
        '-c:v',
        request.codec ?? 'libx264',
        '-pix_fmt',
        request.pixelFormat ?? 'yuv420p',
    ];
    if (request.crf !== undefined && request.crf !== null) {
        args.push('-crf', String(request.crf));
    }
    args.push(request.output);
    runFfmpegSync(args, request.ffmpegPath);
    return probeOutputSync(request.output, request.ffprobePath);
}

/** Extracts a media file's audio with the system ffmpeg on Node (`Media.extractAudio`). */
export function extractAudioSync(request: ExtractAudioExportRequest): { ok: true } {
    ensureParent(request.output);
    runFfmpegSync(
        ['-y', '-v', 'error', '-i', request.input, '-vn', request.output],
        request.ffmpegPath
    );
    return { ok: true };
}
