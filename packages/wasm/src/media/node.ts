// Node video export and probing through the system ffmpeg/ffprobe binaries.
//
// WASM cannot start processes, so on Node the native library renders frames and
// builds the ffmpeg arguments; this host runs ffmpeg and feeds it the frames.
import type * as ChildProcess from 'node:child_process';
import type * as Fs from 'node:fs';
import type * as Path from 'node:path';

import { nodeBuiltin } from '../runtime/require.js';
import { createStoryboardVideo, invoke, mediaProbeArgs, parseMediaProbe } from '../runtime/wasm.js';
import type {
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
  ffmpeg: string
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
  try {
    for (let index = 0; index < frames.frameCount; index++) {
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

/** Renders a storyboard to a video with the system ffmpeg on Node. */
export async function exportStoryboardVideo(
  request: StoryboardVideoExportRequest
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
    await encodeFrames(frames, args, ffmpeg);
  } finally {
    frames.free();
  }
  return await probeOutput(request.output, request.ffprobePath);
}

/** Reads a media file's metadata with the system ffprobe on Node. */
export async function mediaInfo(request: MediaInfoRequest): Promise<MediaInfo> {
  return await probeOutput(request.path, request.ffprobePath);
}
