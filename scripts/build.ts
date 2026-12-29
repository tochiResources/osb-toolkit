#!/usr/bin/env -S tsx
import { cpSync, existsSync, mkdirSync, readdirSync, rmSync, writeFileSync } from 'node:fs';
import { dirname, join } from 'node:path';

import { stageNativeReleaseAsset } from './native-addon';
import {
    allTargets,
    bindgenWasm,
    cargoBuildArgs,
    cargoBuildWasm,
    cargoBuildDir,
    copyPath,
    defaultOutDir,
    ensureDir,
    hostTarget,
    hostRustTriple,
    localBin,
    packageVersions,
    parseList,
    readText,
    resetDir,
    resolvePlatform,
    resolveTarget,
    root,
    run,
    setDryRun,
    type SdkManifest,
    type SdkTarget,
    type Profile,
    targetOutputDir,
    writeJson,
} from './sdk-targets';

type Component = 'native' | 'wasm' | 'js' | 'dotnet' | 'java' | 'python' | 'go' | 'rust' | 'cpp';

const ALL_COMPONENTS: Component[] = [
    'native',
    'wasm',
    'js',
    'dotnet',
    'java',
    'python',
    'go',
    'rust',
    'cpp',
];

interface BuildOptions {
    targets: SdkTarget[];
    profile: Profile;
    components?: Set<Component>;
    outDir: string;
    clean: boolean;
    dryRun: boolean;
    help: boolean;
}

function usage(): string {
    return `Usage: yarn sdk:build [options]

Build native runtime libraries and staged SDK packages for one or more targets.
Artifacts are written to dist/sdk/<target>/ with a manifest.json.

Targets (--target accepts aliases and comma-separated lists):
  windows-x64, windows-x86, windows-arm64, linux-x64, linux-x86, linux-arm64,
  linux-arm (32-bit ARMv7), macos-x64, macos-arm64
  wasm32-unknown-unknown  (alias: wasm, wasm32)

Options:
  -t, --target <target>       Target id/alias (repeatable or comma-separated)
      --targets <list>        Comma-separated targets
  -p, --platform <name>       windows | linux | macos | wasm (uses --arch)
  -a, --arch <x64|x86|arm64|arm>  Architecture for --platform (default: host arch)
      --all                   Build all targets
      --profile <name>        debug (default) or release
      --release               Use the release profile (same as --profile release)
      --components <list>     native,wasm,js,dotnet,java,python,go,rust,cpp,all
                              (js packs the npm packages for wasm and builds the
                              Node-API native library for native targets)
  -o, --out <dir>             Output root (default: dist/sdk)
      --clean                 Remove each target output before building
      --dry-run               Print commands without executing them
  -h, --help                  Show this help

Examples:
  yarn sdk:build
  yarn sdk:build --target windows-x64
  yarn sdk:build --target windows-x64 --components native,cpp
  yarn sdk:build --release --target windows-x64
  yarn sdk:build --platform windows --arch x64
  yarn sdk:build --target linux-x64,macos-arm64,wasm32-unknown-unknown --all-components
`;
}

function parseArgs(argv: string[]): BuildOptions {
    const targets: string[] = [];
    let profile: Profile = 'debug';
    let components: Set<Component> | undefined;
    let outDir = defaultOutDir();
    let clean = false;
    let dryRun = false;
    let help = false;
    let all = false;
    let platform: string | undefined;
    let arch: string | undefined;

    for (let index = 0; index < argv.length; index += 1) {
        const raw = argv[index]!;
        const [flag, inline] = raw.includes('=') ? raw.split('=', 2) : [raw, undefined];
        const next = (): string => {
            if (inline !== undefined) return inline;
            const value = argv[index + 1];
            if (value === undefined) throw new Error(`Missing value for ${flag}`);
            index += 1;
            return value;
        };
        switch (flag) {
            case '-h':
            case '--help':
                help = true;
                break;
            case '-t':
            case '--target':
            case '--targets':
                targets.push(...parseList(next()));
                break;
            case '-p':
            case '--platform':
                platform = next();
                break;
            case '-a':
            case '--arch':
                arch = next();
                break;
            case '--all':
                all = true;
                break;
            case '--release':
                profile = 'release';
                break;
            case '--profile': {
                const value = next();
                if (value !== 'release' && value !== 'debug') {
                    throw new Error(`Unknown profile "${value}" (expected release or debug)`);
                }
                profile = value;
                break;
            }
            case '--components':
            case '--all-components': {
                const value = flag === '--all-components' ? 'all' : next();
                const requested = parseList(value);
                components = new Set<Component>();
                for (const name of requested) {
                    if (name === 'all') {
                        for (const component of ALL_COMPONENTS) components.add(component);
                    } else if ((ALL_COMPONENTS as string[]).includes(name)) {
                        components.add(name as Component);
                    } else {
                        throw new Error(
                            `Unknown component "${name}". Valid components: ${ALL_COMPONENTS.join(', ')}, all`
                        );
                    }
                }
                break;
            }
            case '-o':
            case '--out':
                outDir = next();
                break;
            case '--clean':
                clean = true;
                break;
            case '--dry-run':
                dryRun = true;
                break;
            default:
                throw new Error(`Unknown option: ${raw}`);
        }
    }

    let resolvedTargets: SdkTarget[] = [];
    if (all) {
        resolvedTargets = allTargets();
    } else if (targets.length > 0) {
        resolvedTargets = targets.includes('all') ? allTargets() : targets.map(resolveTarget);
    } else if (platform) {
        resolvedTargets = [resolvePlatform(platform, arch)];
    } else {
        resolvedTargets = [hostTarget()];
    }

    const uniqueTargets = [...new Map(resolvedTargets.map(target => [target.id, target])).values()];
    return {
        targets: uniqueTargets,
        profile,
        components,
        outDir,
        clean,
        dryRun,
        help,
    };
}

function defaultComponents(target: SdkTarget): Component[] {
    if (target.os === 'wasm') return ['wasm', 'js'];
    return [...ALL_COMPONENTS];
}

function runCargo(args: string[], dryRun: boolean): void {
    if (dryRun) {
        console.log(`[dry-run] cargo ${args.join(' ')}`);
        return;
    }
    run('cargo', args);
}

function copyLicense(destinationDir: string, dryRun: boolean): void {
    if (dryRun) return;
    ensureDir(destinationDir);
    cpSync(join(root, 'LICENSE'), join(destinationDir, 'LICENSE'), { force: true });
}

function buildNative(
    target: SdkTarget,
    targetDir: string,
    profile: Profile,
    dryRun: boolean
): string {
    if (!target.nativeLibrary) throw new Error(`Target ${target.id} has no native library`);
    const hostTriple = hostRustTriple();
    const args = cargoBuildArgs(['osb-native'], target, profile, hostTriple);
    runCargo(args, dryRun);
    const buildDir = cargoBuildDir(target, profile, hostTriple);
    const source = join(buildDir, target.nativeLibrary);
    const destination = join(targetDir, 'native', target.nativeLibrary);
    if (dryRun) {
        console.log(`[dry-run] copy ${source} -> ${destination}`);
        return `native/${target.nativeLibrary}`;
    }
    if (!existsSync(source)) {
        throw new Error(`Built native library not found: ${source}`);
    }
    ensureDir(dirname(destination));
    cpSync(source, destination, { force: true });
    copyLicense(join(targetDir, 'native'), dryRun);
    return `native/${target.nativeLibrary}`;
}

function buildWasm(
    _target: SdkTarget,
    targetDir: string,
    profile: Profile,
    dryRun: boolean
): string {
    const outDir = join(targetDir, 'wasm');
    if (dryRun) {
        console.log(`[dry-run] build the MVP osb-wasm and wasm-bindgen it -> ${outDir}`);
        return 'wasm';
    }
    bindgenWasm(cargoBuildWasm('mvp', profile), outDir);
    copyLicense(outDir, dryRun);
    // Keep the workspace package's local copy in sync for local builds.
    const workspaceDir = join(root, 'packages', 'wasm', 'wasm');
    resetDir(workspaceDir);
    cpSync(outDir, workspaceDir, { recursive: true, force: true });
    return 'wasm';
}

function packNpmPackages(targetDir: string, dryRun: boolean): SdkManifest['artifacts']['npm'] {
    const npmDir = join(targetDir, 'npm');
    const nodeModulesDir = join(npmDir, 'node_modules');
    if (dryRun) {
        console.log('[dry-run] vp pack packages/wasm packages/js and extract npm tarballs');
        return {
            nodeModulesDir: 'npm/node_modules',
            packages: ['@tochii/osb-sdk-wasm', '@tochii/osb-sdk-js'],
        };
    }
    run(localBin('vp'), ['pack'], { cwd: join(root, 'packages', 'wasm') });
    run(localBin('vp'), ['pack'], { cwd: join(root, 'packages', 'js') });
    resetDir(join(nodeModulesDir, '@tochii'));
    const rootLicense = join(root, 'LICENSE');
    for (const [packageDir, packageName] of [
        ['wasm', '@tochii/osb-sdk-wasm'],
        ['js', '@tochii/osb-sdk-js'],
    ] as const) {
        const packageRoot = join(root, 'packages', packageDir);
        const rootLicenseCopy = join(packageRoot, 'LICENSE');
        const distLicenseCopy = join(packageRoot, 'dist', 'LICENSE');
        ensureDir(join(packageRoot, 'dist'));
        cpSync(rootLicense, rootLicenseCopy, { force: true });
        cpSync(rootLicense, distLicenseCopy, { force: true });
        const tarball = join(npmDir, `${packageName.replace(/^@/, '').replace('/', '-')}.tgz`);
        try {
            run('yarn', ['pack', '--out', tarball], { cwd: packageRoot });
        } finally {
            rmSync(rootLicenseCopy, { force: true });
        }
        const extractDir = join(nodeModulesDir, ...packageName.split('/'));
        ensureDir(extractDir);
        run('tar', ['-xzf', tarball, '-C', extractDir, '--strip-components=1']);
    }
    copyLicense(npmDir, dryRun);
    return {
        nodeModulesDir: 'npm/node_modules',
        packages: ['@tochii/osb-sdk-wasm', '@tochii/osb-sdk-js'],
    };
}

function buildDotnet(
    target: SdkTarget,
    targetDir: string,
    nativePath: string,
    profile: Profile,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['dotnet']> {
    const version = packageVersions().dotnet;
    const outDir = join(targetDir, 'csharp');
    if (!dryRun) resetDir(outDir);
    run(
        'dotnet',
        [
            'pack',
            join(root, 'packages', 'csharp', 'tochiRes.osbTK', 'tochiRes.osbTK.csproj'),
            '-c',
            profile === 'release' ? 'Release' : 'Debug',
            '-o',
            outDir,
            '--nologo',
            `-p:OsbtkNativeRid=${target.rid}`,
            `-p:OsbtkNativeLibrary=${nativePath}`,
        ],
        { cwd: root }
    );
    const packagePath = join(outDir, `tochiRes.osbTK.${version}.nupkg`);
    if (!dryRun && !existsSync(packagePath)) {
        throw new Error(`Expected NuGet package was not produced: ${packagePath}`);
    }
    copyLicense(outDir, dryRun);
    return {
        packagePath: `csharp/tochiRes.osbTK.${version}.nupkg`,
        packageId: 'tochiRes.osbTK',
        version,
    };
}

function buildJava(
    target: SdkTarget,
    targetDir: string,
    nativePath: string,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['java']> {
    const version = packageVersions().java;
    const javaDir = join(targetDir, 'java');
    if (!dryRun) resetDir(javaDir);
    const resources = join(javaDir, 'native-resources');
    const resourceDir = join(resources, 'moe', 'tochi', 'osbtk', 'native', target.platformTag);
    if (!dryRun) {
        ensureDir(resourceDir);
        cpSync(nativePath, join(resourceDir, target.nativeLibrary!), { force: true });
        copyLicense(join(resources, 'META-INF'), dryRun);
    }
    run(
        'mvn',
        [
            '-B',
            '-q',
            '-f',
            join(root, 'packages', 'java', 'pom.xml'),
            'clean',
            'package',
            '-DskipTests',
            `-Dosbtk.native.resources=${resources}`,
        ],
        { cwd: root }
    );
    const jarSource = join(root, 'packages', 'java', 'target', `osbtk-sdk-${version}.jar`);
    const jarDestination = join(javaDir, `osbtk-sdk-${version}.jar`);
    if (dryRun) {
        console.log(`[dry-run] copy ${jarSource} -> ${jarDestination}`);
        return {
            jarPath: `java/osbtk-sdk-${version}.jar`,
            classpathFile: 'java/classpath.txt',
            version,
        };
    }
    if (!existsSync(jarSource)) throw new Error(`Expected Java JAR was not produced: ${jarSource}`);
    cpSync(jarSource, jarDestination, { force: true });
    const classpathFile = join(javaDir, 'classpath.txt');
    run(
        'mvn',
        [
            '-B',
            '-q',
            '-f',
            join(root, 'packages', 'java', 'pom.xml'),
            'dependency:build-classpath',
            `-Dmdep.outputFile=${classpathFile}`,
            '-DincludeScope=runtime',
        ],
        { cwd: root }
    );
    const separator = process.platform === 'win32' ? ';' : ':';
    const deps = readText(classpathFile).trim();
    writeFileSync(classpathFile, `${jarDestination}${deps ? `${separator}${deps}` : ''}\n`, 'utf8');
    rmSync(resources, { recursive: true, force: true });
    copyLicense(javaDir, dryRun);
    return {
        jarPath: `java/osbtk-sdk-${version}.jar`,
        classpathFile: 'java/classpath.txt',
        version,
    };
}

function buildPython(
    target: SdkTarget,
    targetDir: string,
    nativePath: string,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['python']> {
    const version = packageVersions().python;
    const pythonDir = join(targetDir, 'python');
    if (!dryRun) resetDir(pythonDir);
    const stage = join(pythonDir, 'stage');
    if (!dryRun) {
        copyPath(join(root, 'packages', 'python', 'osbtk'), join(stage, 'osbtk'));
        cpSync(join(root, 'packages', 'python', 'pyproject.toml'), join(stage, 'pyproject.toml'));
        cpSync(join(root, 'packages', 'python', 'README.md'), join(stage, 'README.md'));
        cpSync(join(root, 'LICENSE'), join(stage, 'LICENSE'));
        const nativeDestination = join(
            stage,
            'osbtk',
            'native',
            target.platformTag,
            target.nativeLibrary!
        );
        ensureDir(dirname(nativeDestination));
        cpSync(nativePath, nativeDestination, { force: true });
    }
    run('python', ['-m', 'build', '--wheel', '--outdir', pythonDir], {
        cwd: stage,
    });
    if (dryRun) {
        return {
            wheels: [`python/osbtk_sdk-${version}-py3-none-any.whl`],
            version,
        };
    }
    rmSync(stage, { recursive: true, force: true });
    const wheels = readdirSync(pythonDir)
        .filter(file => file.endsWith('.whl'))
        .sort();
    if (wheels.length === 0) throw new Error(`No Python wheel produced in ${pythonDir}`);
    copyLicense(pythonDir, dryRun);
    return {
        wheels: wheels.map(file => `python/${file}`),
        version,
    };
}

function buildGo(
    target: SdkTarget,
    targetDir: string,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['go']> {
    const goDir = join(targetDir, 'go');
    if (dryRun) {
        console.log(`[dry-run] stage Go module into ${goDir}`);
        return { moduleDir: 'go' };
    }
    resetDir(goDir);
    cpSync(join(root, 'packages', 'go'), goDir, { recursive: true, force: true });
    copyLicense(goDir, dryRun);
    const goos = target.os === 'macos' ? 'darwin' : target.os;
    const goarch = { x64: 'amd64', x86: '386', arm64: 'arm64', arm: 'arm' }[
        target.arch as 'x64' | 'x86' | 'arm64' | 'arm'
    ];
    run('go', ['build', './...'], {
        cwd: goDir,
        env: {
            GOOS: goos,
            GOARCH: goarch,
            GOARM: target.arch === 'arm' ? '7' : undefined,
            CGO_ENABLED: '0',
        },
    });
    return { moduleDir: 'go' };
}

function buildRust(
    target: SdkTarget,
    targetDir: string,
    profile: Profile,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['rust']> {
    const hostTriple = hostRustTriple();
    const args = cargoBuildArgs(['osb-sdk'], target, profile, hostTriple);
    runCargo(args, dryRun);
    const rustDir = join(targetDir, 'rust');
    if (dryRun) {
        console.log(`[dry-run] stage Rust SDK workspace into ${rustDir}`);
        return { sourceDir: 'rust' };
    }
    resetDir(rustDir);
    cpSync(join(root, 'crates'), join(rustDir, 'crates'), { recursive: true, force: true });
    cpSync(join(root, 'Cargo.toml'), join(rustDir, 'Cargo.toml'));
    cpSync(join(root, 'Cargo.lock'), join(rustDir, 'Cargo.lock'));
    copyLicense(rustDir, dryRun);
    for (const entry of readdirSync(join(rustDir, 'crates'), { withFileTypes: true })) {
        if (entry.isDirectory()) copyLicense(join(rustDir, 'crates', entry.name), dryRun);
    }
    return { sourceDir: 'rust' };
}

function buildCpp(
    target: SdkTarget,
    targetDir: string,
    nativePath: string,
    dryRun: boolean
): NonNullable<SdkManifest['artifacts']['cpp']> {
    const cppDir = join(targetDir, 'cpp');
    const nativeRelative = `lib/${target.nativeLibrary}`;
    if (dryRun) {
        console.log(`[dry-run] stage C++ headers and ${target.nativeLibrary} into ${cppDir}`);
        return { includeDir: 'cpp', nativeLibrary: nativeRelative };
    }
    if (!target.nativeLibrary || !existsSync(nativePath)) {
        throw new Error(
            `C++ SDK staging for ${target.id} needs the native library ${target.nativeLibrary}; build the native component first`
        );
    }
    resetDir(cppDir);
    for (const file of ['osbtk.hpp', 'osbtk_sdk.hpp', 'osbtk_osb_client.hpp', 'CMakeLists.txt']) {
        cpSync(join(root, 'packages', 'cpp', file), join(cppDir, file));
    }
    cpSync(join(root, 'packages', 'cpp', 'osbtk'), join(cppDir, 'osbtk'), {
        recursive: true,
        force: true,
    });
    if (existsSync(join(root, 'packages', 'cpp', 'cmake'))) {
        cpSync(join(root, 'packages', 'cpp', 'cmake'), join(cppDir, 'cmake'), {
            recursive: true,
            force: true,
        });
    }
    const nativeDestination = join(cppDir, nativeRelative);
    ensureDir(dirname(nativeDestination));
    cpSync(nativePath, nativeDestination, { force: true });
    copyLicense(cppDir, dryRun);
    return { includeDir: 'cpp', nativeLibrary: `cpp/${nativeRelative}` };
}

function buildTarget(target: SdkTarget, options: BuildOptions): void {
    const targetDir = targetOutputDir(target, options.outDir);
    if (options.clean) {
        if (options.dryRun) console.log(`[dry-run] clean ${targetDir}`);
        else rmSync(targetDir, { recursive: true, force: true });
    }
    if (!options.dryRun) mkdirSync(targetDir, { recursive: true });
    copyLicense(targetDir, options.dryRun);

    const requested = options.components ?? new Set(defaultComponents(target));
    const components = new Set(
        [...requested].filter(component => {
            if (target.os === 'wasm') {
                return component === 'wasm' || component === 'js';
            }
            return true;
        })
    );
    if (components.size === 0) {
        throw new Error(`No applicable components selected for target ${target.id}`);
    }

    console.log(`\n==> building SDK artifacts for ${target.id} (${target.rustTarget})`);
    const manifest: SdkManifest = {
        schemaVersion: 1,
        target: target.id,
        rustTarget: target.rustTarget,
        profile: options.profile,
        platformTag: target.platformTag,
        builtAt: new Date().toISOString(),
        ...(process.env.GITHUB_SHA ? { commit: process.env.GITHUB_SHA } : {}),
        artifacts: {},
    };
    const existingManifest = join(targetDir, 'manifest.json');
    if (!options.clean && existsSync(existingManifest)) {
        const previous = JSON.parse(readText(existingManifest)) as SdkManifest;
        if (previous.target === target.id && previous.profile === options.profile) {
            manifest.artifacts = { ...previous.artifacts };
        }
    }

    if (target.os === 'wasm') {
        if (components.has('wasm')) {
            manifest.artifacts.wasm = buildWasm(target, targetDir, options.profile, options.dryRun);
        }
        if (components.has('js')) {
            manifest.artifacts.npm = packNpmPackages(targetDir, options.dryRun);
        }
    } else {
        let nativePath = join(targetDir, 'native', target.nativeLibrary!);
        if (components.has('native')) {
            const relative = buildNative(target, targetDir, options.profile, options.dryRun);
            manifest.artifacts.native = relative;
            nativePath = join(targetDir, relative);
        } else if (existsSync(nativePath)) {
            manifest.artifacts.native = `native/${target.nativeLibrary}`;
        }

        if (components.has('cpp')) {
            manifest.artifacts.cpp = buildCpp(target, targetDir, nativePath, options.dryRun);
        }
        if (components.has('dotnet')) {
            manifest.artifacts.dotnet = buildDotnet(
                target,
                targetDir,
                nativePath,
                options.profile,
                options.dryRun
            );
        }
        if (components.has('java')) {
            manifest.artifacts.java = buildJava(target, targetDir, nativePath, options.dryRun);
        }
        if (components.has('python')) {
            manifest.artifacts.python = buildPython(target, targetDir, nativePath, options.dryRun);
        }
        if (components.has('go'))
            manifest.artifacts.go = buildGo(target, targetDir, options.dryRun);
        if (components.has('rust')) {
            manifest.artifacts.rust = buildRust(target, targetDir, options.profile, options.dryRun);
        }
        if (components.has('wasm')) {
            buildWasm(
                resolveTarget('wasm32-unknown-unknown'),
                targetDir,
                options.profile,
                options.dryRun
            );
            manifest.artifacts.wasm = 'wasm';
        }
        if (components.has('js')) {
            // `/native` loads the shared osb_native library; stage it as the
            // release asset the JS postinstall script downloads.
            if (!options.dryRun && !existsSync(nativePath)) {
                const relative = buildNative(target, targetDir, options.profile, options.dryRun);
                manifest.artifacts.native = relative;
                nativePath = join(targetDir, relative);
            }
            manifest.artifacts.nativeAddon = stageNativeReleaseAsset(
                packageVersions().js,
                target,
                targetDir,
                nativePath,
                { dryRun: options.dryRun }
            );
        }
    }

    if (options.dryRun) {
        console.log(`[dry-run] manifest ${join(targetDir, 'manifest.json')}`);
        return;
    }
    writeJson(join(targetDir, 'manifest.json'), manifest);
    console.log(`==> staged ${target.id} artifacts in ${targetDir}`);
}

function main(): void {
    const options = parseArgs(process.argv.slice(2));
    if (options.help) {
        console.log(usage());
        return;
    }
    setDryRun(options.dryRun);
    console.log(
        `SDK build: targets=${options.targets.map(target => target.id).join(', ')} profile=${options.profile}`
    );
    for (const target of options.targets) {
        buildTarget(target, options);
    }
}

try {
    main();
} catch (error) {
    console.error(error instanceof Error ? error.message : String(error));
    process.exit(1);
}
