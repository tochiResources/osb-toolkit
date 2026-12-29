import { spawnSync } from 'node:child_process';
import { cpSync, existsSync, mkdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { dirname, join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

export const root = resolve(dirname(fileURLToPath(import.meta.url)), '..');

export type TargetOs = 'windows' | 'linux' | 'macos' | 'wasm';
/** `x86` is 32-bit Intel (i686); `arm` is 32-bit ARMv7 with hardware floats. */
export type TargetArch = 'x64' | 'x86' | 'arm64' | 'arm' | 'wasm32';
export type Profile = 'release' | 'debug';

export interface SdkTarget {
    id: string;
    rustTarget: string;
    os: TargetOs;
    arch: TargetArch;
    rid?: string;
    nativeLibrary?: string;
    /** Tag shared with the Java resource layout and Python wheel native directory. */
    platformTag: string;
}

const TARGETS: Record<string, SdkTarget> = {
    'windows-x64': {
        id: 'windows-x64',
        rustTarget: 'x86_64-pc-windows-msvc',
        os: 'windows',
        arch: 'x64',
        rid: 'win-x64',
        nativeLibrary: 'osb_native.dll',
        platformTag: 'windows-x64',
    },
    'windows-x86': {
        id: 'windows-x86',
        rustTarget: 'i686-pc-windows-msvc',
        os: 'windows',
        arch: 'x86',
        rid: 'win-x86',
        nativeLibrary: 'osb_native.dll',
        platformTag: 'windows-x86',
    },
    'windows-arm64': {
        id: 'windows-arm64',
        rustTarget: 'aarch64-pc-windows-msvc',
        os: 'windows',
        arch: 'arm64',
        rid: 'win-arm64',
        nativeLibrary: 'osb_native.dll',
        platformTag: 'windows-arm64',
    },
    'linux-x64': {
        id: 'linux-x64',
        rustTarget: 'x86_64-unknown-linux-gnu',
        os: 'linux',
        arch: 'x64',
        rid: 'linux-x64',
        nativeLibrary: 'libosb_native.so',
        platformTag: 'linux-x64',
    },
    'linux-x86': {
        id: 'linux-x86',
        rustTarget: 'i686-unknown-linux-gnu',
        os: 'linux',
        arch: 'x86',
        rid: 'linux-x86',
        nativeLibrary: 'libosb_native.so',
        platformTag: 'linux-x86',
    },
    'linux-arm64': {
        id: 'linux-arm64',
        rustTarget: 'aarch64-unknown-linux-gnu',
        os: 'linux',
        arch: 'arm64',
        rid: 'linux-arm64',
        nativeLibrary: 'libosb_native.so',
        platformTag: 'linux-arm64',
    },
    'linux-arm': {
        id: 'linux-arm',
        rustTarget: 'armv7-unknown-linux-gnueabihf',
        os: 'linux',
        arch: 'arm',
        rid: 'linux-arm',
        nativeLibrary: 'libosb_native.so',
        platformTag: 'linux-arm',
    },
    'macos-x64': {
        id: 'macos-x64',
        rustTarget: 'x86_64-apple-darwin',
        os: 'macos',
        arch: 'x64',
        rid: 'osx-x64',
        nativeLibrary: 'libosb_native.dylib',
        platformTag: 'macos-x64',
    },
    'macos-arm64': {
        id: 'macos-arm64',
        rustTarget: 'aarch64-apple-darwin',
        os: 'macos',
        arch: 'arm64',
        rid: 'osx-arm64',
        nativeLibrary: 'libosb_native.dylib',
        platformTag: 'macos-arm64',
    },
    'wasm32-unknown-unknown': {
        id: 'wasm32-unknown-unknown',
        rustTarget: 'wasm32-unknown-unknown',
        os: 'wasm',
        arch: 'wasm32',
        platformTag: 'wasm32',
    },
};

export const SDK_TARGETS = TARGETS;

const ALIASES: Record<string, string> = {
    windows: 'windows-x64',
    win: 'windows-x64',
    'win-x64': 'windows-x64',
    'windows-x64': 'windows-x64',
    'win-x86': 'windows-x86',
    'windows-x86': 'windows-x86',
    'win-arm64': 'windows-arm64',
    'windows-arm64': 'windows-arm64',
    linux: 'linux-x64',
    'linux-x64': 'linux-x64',
    'linux-x86': 'linux-x86',
    'linux-arm64': 'linux-arm64',
    'linux-arm': 'linux-arm',
    'linux-armv7': 'linux-arm',
    macos: 'macos-x64',
    mac: 'macos-x64',
    osx: 'macos-x64',
    darwin: 'macos-x64',
    'macos-x64': 'macos-x64',
    'osx-x64': 'macos-x64',
    'macos-arm64': 'macos-arm64',
    'osx-arm64': 'macos-arm64',
    wasm: 'wasm32-unknown-unknown',
    wasm32: 'wasm32-unknown-unknown',
    'wasm32-unknown-unknown': 'wasm32-unknown-unknown',
};

export function resolveTarget(input: string): SdkTarget {
    const key = input.trim().toLowerCase();
    const id = ALIASES[key] ?? (key in TARGETS ? key : undefined);
    if (!id) {
        throw new Error(
            `Unknown SDK target "${input}". Supported targets: ${Object.keys(TARGETS).join(', ')}`
        );
    }
    return TARGETS[id]!;
}

export function allTargets(): SdkTarget[] {
    return Object.values(TARGETS);
}

/** The target arch of a Node `process.arch` value. */
function archOf(nodeArch: string): string {
    switch (nodeArch) {
        case 'ia32':
            return 'x86';
        case 'arm':
        case 'arm64':
            return nodeArch;
        default:
            return 'x64';
    }
}

export function hostTarget(): SdkTarget {
    const platform =
        process.platform === 'win32'
            ? 'windows'
            : process.platform === 'darwin'
              ? 'macos'
              : 'linux';
    return resolveTarget(`${platform}-${archOf(process.arch)}`);
}

export function resolvePlatform(input: string, arch?: string): SdkTarget {
    const platform = input.trim().toLowerCase();
    if (platform === 'wasm' || platform === 'wasm32' || platform === 'wasm32-unknown-unknown') {
        return resolveTarget('wasm32-unknown-unknown');
    }
    const resolvedPlatform =
        platform === 'win' || platform === 'windows'
            ? 'windows'
            : platform === 'osx' || platform === 'darwin' || platform === 'mac'
              ? 'macos'
              : platform;
    const resolvedArch = arch ?? archOf(process.arch);
    if (!['x64', 'x86', 'arm64', 'arm'].includes(resolvedArch)) {
        throw new Error(`Unsupported arch "${resolvedArch}" (expected x64, x86, arm64 or arm)`);
    }
    return resolveTarget(`${resolvedPlatform}-${resolvedArch}`);
}

export function defaultOutDir(): string {
    return join(root, 'dist', 'sdk');
}

export function targetOutputDir(target: SdkTarget, outDir = defaultOutDir()): string {
    return join(outDir, target.id);
}

export function parseList(value: string): string[] {
    return value
        .split(',')
        .map(item => item.trim())
        .filter(Boolean);
}

const IS_WINDOWS = process.platform === 'win32';
let dryRunMode = false;

export function setDryRun(value: boolean): void {
    dryRunMode = value;
}

export interface RunOptions {
    cwd?: string;
    env?: Record<string, string | undefined>;
    /** Print the command before running. */
    quiet?: boolean;
    /** Return the exit code instead of throwing. */
    allowFailure?: boolean;
}

function commandFor(command: string): string {
    if (!IS_WINDOWS) return command;
    if (command === 'yarn') return 'yarn.cmd';
    if (command === 'mvn') return 'mvn.cmd';
    if (command.endsWith('.cmd') || command.endsWith('.exe')) return command;
    return command;
}

export function quoteArg(value: string): string {
    if (!/\s/.test(value)) return value;
    return `"${value.replaceAll('"', '\\"')}"`;
}

export function run(command: string, args: string[], options: RunOptions = {}): number {
    const cwd = options.cwd ?? root;
    // No MSBuild worker nodes outlive a `dotnet` build (the compiler server is
    // off in `Directory.Build.props`), so builds leave no processes behind.
    const env: NodeJS.ProcessEnv = { MSBUILDDISABLENODEREUSE: '1', ...process.env };
    for (const [key, value] of Object.entries(options.env ?? {})) {
        if (value === undefined) delete env[key];
        else env[key] = value;
    }
    const executable = commandFor(command);
    const useShell = IS_WINDOWS && /\.(?:cmd|bat)$/i.test(executable);
    const printable = [executable, ...args.map(quoteArg)].join(' ');
    if (dryRunMode) {
        console.log(`[dry-run] ${printable}`);
        return 0;
    }
    if (!options.quiet) {
        console.log(`> ${printable}`);
    }
    const result = spawnSync(executable, useShell ? args.map(quoteArg) : args, {
        cwd,
        env,
        encoding: 'utf8',
        shell: useShell,
        maxBuffer: 64 * 1024 * 1024,
    });
    if (result.stdout) process.stdout.write(result.stdout);
    if (result.stderr) process.stderr.write(result.stderr);
    if (result.error) throw result.error;
    const code = result.status ?? 1;
    if (code !== 0 && !options.allowFailure) {
        throw new Error(`Command failed with exit code ${code}: ${printable}`);
    }
    return code;
}

export function capture(command: string, args: string[], cwd = root): string {
    const executable = commandFor(command);
    const useShell = IS_WINDOWS && /\.(?:cmd|bat)$/i.test(executable);
    const result = spawnSync(executable, useShell ? args.map(quoteArg) : args, {
        cwd,
        encoding: 'utf8',
        shell: useShell,
        maxBuffer: 64 * 1024 * 1024,
    });
    if (result.error) throw result.error;
    if (result.status !== 0) {
        throw new Error(
            `Command failed with exit code ${result.status ?? 1}: ${command} ${args.join(' ')}\n${result.stderr ?? ''}`
        );
    }
    return (result.stdout ?? '').trim();
}

export function localBin(name: string): string {
    return join(root, 'node_modules', '.bin', IS_WINDOWS ? `${name}.cmd` : name);
}

export function hostRustTriple(): string {
    const output = capture('rustc', ['-vV']);
    const match = /^host:\s*(.+)$/m.exec(output);
    if (!match) throw new Error('Unable to determine host Rust target from `rustc -vV`');
    return match[1]!.trim();
}

export function cargoBuildArgs(
    packages: string[],
    target: SdkTarget,
    profile: Profile,
    hostTriple = hostRustTriple()
): string[] {
    const args = ['build'];
    for (const pkg of packages) args.push('-p', pkg);
    const explicitTarget = target.rustTarget !== hostTriple;
    if (explicitTarget) args.push('--target', target.rustTarget);
    if (profile === 'release') args.push('--release');
    return args;
}

export function cargoBuildDir(
    target: SdkTarget,
    profile: Profile,
    hostTriple = hostRustTriple()
): string {
    if (target.rustTarget === hostTriple) return join(root, 'target', profile);
    return join(root, 'target', target.rustTarget, profile);
}

export function ensureDir(path: string): void {
    mkdirSync(path, { recursive: true });
}

export function resetDir(path: string): void {
    rmSync(path, { recursive: true, force: true });
    mkdirSync(path, { recursive: true });
}

export function copyPath(source: string, destination: string): void {
    ensureDir(dirname(destination));
    cpSync(source, destination, { recursive: true, force: true });
}

export function writeJson(path: string, value: unknown): void {
    ensureDir(dirname(path));
    writeFileSync(path, `${JSON.stringify(value, null, 2)}\n`, 'utf8');
}

export function readJson<T>(path: string): T {
    return JSON.parse(readFileSync(path, 'utf8')) as T;
}

export function readText(path: string): string {
    return readFileSync(path, 'utf8');
}

export function readVersion(file: string, pattern: RegExp): string {
    const match = pattern.exec(readText(file));
    if (!match?.[1]) throw new Error(`Unable to read version from ${file}`);
    return match[1];
}

export interface SdkManifest {
    schemaVersion: number;
    target: string;
    rustTarget: string;
    profile: Profile;
    platformTag: string;
    builtAt: string;
    commit?: string;
    artifacts: {
        native?: string;
        wasm?: string;
        npm?: { nodeModulesDir: string; packages: string[] };
        dotnet?: { packagePath: string; packageId: string; version: string };
        java?: { jarPath: string; classpathFile: string; version: string };
        python?: { wheels: string[]; version: string };
        go?: { moduleDir: string };
        rust?: { sourceDir: string };
        cpp?: { includeDir: string; nativeLibrary?: string };
        nativeAddon?: string;
    };
}

export function targetExists(target: SdkTarget, outDir = defaultOutDir()): boolean {
    return existsSync(targetOutputDir(target, outDir));
}

// --- Package metadata -------------------------------------------------------

export function packageVersions(): {
    dotnet: string;
    java: string;
    python: string;
    js: string;
    wasm: string;
} {
    const js = readJson<{ version: string }>(join(root, 'packages/js/package.json'));
    const wasm = readJson<{ version: string }>(join(root, 'packages/wasm/package.json'));
    const pyproject = readText(join(root, 'packages/python/pyproject.toml'));
    const pom = readText(join(root, 'packages/java/pom.xml'));
    const csproj = readText(join(root, 'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj'));
    const pythonMatch = /^version\s*=\s*"([^"]+)"/m.exec(pyproject);
    const javaMatch = /<artifactId>osbtk-sdk<\/artifactId>\s*<version>([^<]+)<\/version>/.exec(pom);
    const dotnetMatch = /<Version>([^<]+)<\/Version>/.exec(csproj);
    if (!pythonMatch?.[1] || !javaMatch?.[1] || !dotnetMatch?.[1]) {
        throw new Error('Unable to read SDK package versions from manifests');
    }
    return {
        dotnet: dotnetMatch[1],
        java: javaMatch[1],
        python: pythonMatch[1],
        js: js.version,
        wasm: wasm.version,
    };
}

/**
 * The WASM builds of `osb-wasm`. Both are staged in `wasm/`:
 *
 * - `mvp` (the default, and the one published) is restricted to WebAssembly 1.0,
 *   built on nightly with `-Zbuild-std` because the prebuilt `std` already uses
 *   newer features. It loads on Node 12+ (Adobe CEP 10 and newer).
 * - `full` keeps every WebAssembly feature rustc enables for
 *   `wasm32-unknown-unknown` (reference types, multi-value, bulk memory, sign
 *   extension and non-trapping float-to-int) and needs Node 17+ (V8 9.6+). It is
 *   opt-in for local builds (`yarn build:wasm --full`) and never published.
 */
export type WasmBuild = 'mvp' | 'full';

/**
 * The C toolchain for the SQLite that `osb-sqlite` compiles into the WASM build
 * (`sqlite-wasm-rs` builds it with clang, without Emscripten). `cc` looks for
 * `clang` and `llvm-ar` on `PATH`; on Windows the default LLVM install folder is
 * used when they are not there. The MVP build also keeps the C code to
 * WebAssembly 1.0.
 */
function wasmCEnv(build: WasmBuild): Record<string, string> {
    const env: Record<string, string> = {};
    const llvm = 'C:\\Program Files\\LLVM\\bin';
    const onPath = (tool: string) =>
        spawnSync(tool, ['--version'], { stdio: 'ignore', shell: false }).status === 0;
    if (process.platform === 'win32' && !onPath('clang') && existsSync(join(llvm, 'clang.exe'))) {
        env.CC_wasm32_unknown_unknown = join(llvm, 'clang.exe');
        env.AR_wasm32_unknown_unknown = join(llvm, 'llvm-ar.exe');
    }
    if (build === 'mvp') env.CFLAGS_wasm32_unknown_unknown = '-mcpu=mvp -Oz';
    return env;
}

/** Builds `osb-wasm` and returns the path of the raw `.wasm` file. */
export function cargoBuildWasm(build: WasmBuild, profile: Profile): string {
    const target = 'wasm32-unknown-unknown';
    const release = profile === 'release' ? ['--release'] : [];
    if (build === 'full') {
        run('cargo', ['build', '-p', 'osb-wasm', '--target', target, ...release], {
            env: wasmCEnv(build),
        });
        return join(root, 'target', target, profile, 'osb_wasm.wasm');
    }
    // A separate target directory keeps the nightly MVP artifacts from evicting
    // the stable host ones (different toolchain and flags rebuild every crate).
    const targetDir = join(root, 'target', 'wasm-mvp');
    run(
        'cargo',
        [
            '+nightly',
            'build',
            '-p',
            'osb-wasm',
            '--target',
            target,
            ...release,
            '-Zbuild-std=std,panic_abort',
            '--target-dir',
            targetDir,
        ],
        {
            env: {
                // MVP features only (CEP 10 ships Chromium 74, without bulk memory).
                // Optimize for speed: the loaders compile asynchronously, so the
                // synchronous-compile size limit does not apply, and `opt-level=z`
                // made allocation-heavy work such as `.aep` parsing ~20x slower than
                // native.
                RUSTFLAGS: '-C target-cpu=mvp -C opt-level=3 -C panic=abort -C strip=symbols',
                ...wasmCEnv(build),
            },
        }
    );
    return join(targetDir, target, profile, 'osb_wasm.wasm');
}

/** Generates the wasm-bindgen Node bindings of a raw `.wasm` file into `outDir`. */
/**
 * Writes `osb_wasm_async.js` next to wasm-bindgen's Node loader: the same
 * module, but initialized lazily through `WebAssembly.compile()` instead of the
 * synchronous top-level `new WebAssembly.Module()` that hosts like Adobe
 * CEP/NW.js block on the main thread for binaries over 4 KiB.
 */
function writeAsyncWasmLoader(outDir: string): void {
    const syncPath = join(outDir, 'osb_wasm.js');
    const source = readFileSync(syncPath, 'utf8');
    const start = source.lastIndexOf('const wasmPath =');
    if (start < 0 || !source.includes('new WebAssembly.Module')) {
        throw new Error('wasm-bindgen output is missing the expected synchronous loader footer');
    }
    const asyncLoader = `const wasmPath = \`\${__dirname}/osb_wasm_bg.wasm\`;
let wasmBytes;
let wasmInstance;
let wasm;

async function __osbtk_async_init() {
    if (wasm) return wasm;
    if (!wasmBytes) {
        wasmBytes = require('fs').readFileSync(wasmPath);
    }
    const compiled = await WebAssembly.compile(wasmBytes);
    const instance = await WebAssembly.instantiate(compiled, __wbg_get_imports());
    wasmInstance = instance;
    wasm = instance.exports;
    return wasm;
}
exports.__osbtk_async_init = __osbtk_async_init;
exports.init = __osbtk_async_init;
exports.initialize = __osbtk_async_init;
exports.__osbtk_memory_bytes = () => (wasm && wasm.memory ? wasm.memory.buffer.byteLength : 0);
`;
    const asyncSource = `${source.slice(0, start)}${asyncLoader}`;
    if (asyncSource.includes('new WebAssembly.Module')) {
        throw new Error('async wasm loader still contains a synchronous WebAssembly.Module');
    }
    writeFileSync(join(outDir, 'osb_wasm_async.js'), asyncSource, 'utf8');
}

export function bindgenWasm(wasmPath: string, outDir: string): void {
    resetDir(outDir);
    run('wasm-bindgen', [
        '--target',
        'nodejs',
        '--out-dir',
        outDir,
        '--out-name',
        'osb_wasm',
        wasmPath,
    ]);
    writeFileSync(join(outDir, 'package.json'), JSON.stringify({ type: 'commonjs' }), 'utf8');
    writeAsyncWasmLoader(outDir);
}
