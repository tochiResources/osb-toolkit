#!/usr/bin/env -S tsx
import { spawnSync } from 'node:child_process';
import {
    cpSync,
    existsSync,
    mkdirSync,
    readdirSync,
    readFileSync,
    rmSync,
    writeFileSync,
} from 'node:fs';
import { dirname, join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = resolve(dirname(fileURLToPath(import.meta.url)), '..');

interface PublishOptions {
    dryRun: boolean;
    help: boolean;
}

interface NativeTarget {
    id: string;
    rid: string;
    library: string;
    csprojProperty: string;
}

const NATIVE_TARGETS: NativeTarget[] = [
    {
        id: 'windows-x64',
        rid: 'win-x64',
        library: 'osb_native.dll',
        csprojProperty: 'OsbtkNativeWinX64',
    },
    {
        id: 'windows-x86',
        rid: 'win-x86',
        library: 'osb_native.dll',
        csprojProperty: 'OsbtkNativeWinX86',
    },
    {
        id: 'windows-arm64',
        rid: 'win-arm64',
        library: 'osb_native.dll',
        csprojProperty: 'OsbtkNativeWinArm64',
    },
    {
        id: 'linux-x64',
        rid: 'linux-x64',
        library: 'libosb_native.so',
        csprojProperty: 'OsbtkNativeLinuxX64',
    },
    {
        id: 'linux-x86',
        rid: 'linux-x86',
        library: 'libosb_native.so',
        csprojProperty: 'OsbtkNativeLinuxX86',
    },
    {
        id: 'linux-arm64',
        rid: 'linux-arm64',
        library: 'libosb_native.so',
        csprojProperty: 'OsbtkNativeLinuxArm64',
    },
    {
        id: 'linux-arm',
        rid: 'linux-arm',
        library: 'libosb_native.so',
        csprojProperty: 'OsbtkNativeLinuxArm',
    },
    {
        id: 'macos-x64',
        rid: 'osx-x64',
        library: 'libosb_native.dylib',
        csprojProperty: 'OsbtkNativeMacosX64',
    },
    {
        id: 'macos-arm64',
        rid: 'osx-arm64',
        library: 'libosb_native.dylib',
        csprojProperty: 'OsbtkNativeMacosArm64',
    },
];

const RUST_PUBLISH_ORDER = [
    'osb-core',
    'osb-ae',
    'osb-runtime',
    'osb-media',
    'osb-image',
    'osb-project',
    'osb-scriptgen',
    'osb-api',
    'osb-image-gen',
    'osb-native',
    'osb-sdk',
    'osb-wasm',
];

let dryRun = false;

function usage(): string {
    return `Usage: yarn tsx scripts/publish-sdks.ts [--dry-run]

Publishes changed SDK versions for the current checkout. Versions are gated by
git tags so unchanged SDKs are skipped. Intended for the dbx release workflow;
registry credentials are read from environment variables.
`;
}

function parseArgs(argv: string[]): PublishOptions {
    let help = false;
    for (const raw of argv) {
        if (raw === '-h' || raw === '--help') help = true;
        else if (raw === '-n' || raw === '--dry-run') dryRun = true;
        else throw new Error(`Unknown option: ${raw}`);
    }
    return { dryRun, help };
}

function quote(value: string): string {
    return /\s/.test(value) ? `"${value.replaceAll('"', '\\"')}"` : value;
}

function commandFor(command: string): { executable: string; shell: boolean } {
    if (process.platform === 'win32' && command === 'yarn') {
        return { executable: 'yarn.cmd', shell: true };
    }
    if (process.platform === 'win32' && command === 'mvn') {
        return { executable: 'mvn.cmd', shell: true };
    }
    return {
        executable: command,
        shell: process.platform === 'win32' && /\.(?:cmd|bat)$/i.test(command),
    };
}

function run(
    command: string,
    args: string[],
    options: {
        cwd?: string;
        env?: Record<string, string | undefined>;
        allowFailure?: boolean;
        redact?: string[];
    } = {}
): number {
    const printableArgs = args.map(arg => {
        let printable = arg;
        for (const secret of options.redact ?? []) {
            if (secret) printable = printable.replaceAll(secret, '***');
        }
        return quote(printable);
    });
    const printable = [command, ...printableArgs].join(' ');
    if (dryRun) {
        console.log(`[dry-run] ${printable}`);
        return 0;
    }
    console.log(`> ${printable}`);
    const { executable, shell } = commandFor(command);
    const result = spawnSync(executable, shell ? args.map(quote) : args, {
        cwd: options.cwd ?? root,
        env: { MSBUILDDISABLENODEREUSE: '1', ...process.env, ...options.env },
        encoding: 'utf8',
        stdio: ['ignore', 'inherit', 'inherit'],
        shell,
    });
    if (result.error) throw result.error;
    if (result.stdout) process.stdout.write(result.stdout);
    if (result.stderr) process.stderr.write(result.stderr);
    const status = result.status ?? 1;
    if (status !== 0 && !options.allowFailure) {
        throw new Error(`Command failed with exit code ${status}: ${printable}`);
    }
    return status;
}

function capture(command: string, args: string[], cwd = root): string {
    const { executable, shell } = commandFor(command);
    const result = spawnSync(executable, shell ? args.map(quote) : args, {
        cwd,
        encoding: 'utf8',
        stdio: ['ignore', 'pipe', 'pipe'],
        shell,
    });
    if (result.error) throw result.error;
    if (result.status !== 0) {
        throw new Error(
            `Command failed with exit code ${result.status ?? 1}: ${command} ${args.join(' ')}\n${result.stderr ?? ''}`
        );
    }
    return (result.stdout ?? '').trim();
}

function readText(relativePath: string): string {
    return readFileSync(join(root, relativePath), 'utf8');
}

function readVersion(relativePath: string, pattern: RegExp): string {
    const match = pattern.exec(readText(relativePath));
    if (!match?.[1]) throw new Error(`Unable to read version from ${relativePath}`);
    return match[1].trim();
}

function versions(): {
    root: string;
    npmWasm: string;
    npmJs: string;
    dotnet: string;
    java: string;
    python: string;
    go: string;
    rust: string;
    cpp: string;
} {
    return {
        root: (JSON.parse(readText('package.json')) as { version: string }).version,
        npmWasm: (JSON.parse(readText('packages/wasm/package.json')) as { version: string })
            .version,
        npmJs: (JSON.parse(readText('packages/js/package.json')) as { version: string }).version,
        dotnet: readVersion(
            'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj',
            /<Version>([^<]+)<\/Version>/
        ),
        java: readVersion(
            'packages/java/pom.xml',
            /<artifactId>osbtk-sdk<\/artifactId>\s*<version>([^<]+)<\/version>/
        ),
        python: readVersion('packages/python/pyproject.toml', /^version\s*=\s*"([^"]+)"/m),
        go: readText('packages/go/VERSION').trim(),
        rust: readVersion('Cargo.toml', /\[workspace\.package\][\s\S]*?^version\s*=\s*"([^"]+)"/m),
        cpp: readVersion('packages/cpp/CMakeLists.txt', /project\(osbtk\s+VERSION\s+([^\s)]+)/),
    };
}

function tagExists(tag: string): boolean {
    try {
        capture('git', ['rev-parse', '--verify', `refs/tags/${tag}`]);
        return true;
    } catch {
        return false;
    }
}

function createTag(tag: string): void {
    run('git', ['tag', tag]);
    run('git', ['push', 'origin', tag]);
}

function envValue(name: string): string {
    const value = process.env[name];
    if (value) return value;
    if (dryRun) return `$${name}`;
    throw new Error(`Missing required environment variable ${name}`);
}

function redaction(value: string): string[] {
    return dryRun ? [] : [value];
}

function availableNativeTargets(): NativeTarget[] {
    const available = NATIVE_TARGETS.filter(target =>
        existsSync(join(root, 'dist', 'sdk', target.id, 'native', target.library))
    );
    return available.length > 0 || !dryRun ? available : NATIVE_TARGETS;
}

function findNpmTarball(packageName: string, fallback: string): string {
    const sdkDir = join(root, 'dist', 'sdk');
    if (existsSync(sdkDir)) {
        for (const entry of readdirSync(sdkDir, { withFileTypes: true })) {
            if (!entry.isDirectory()) continue;
            const candidate = join(sdkDir, entry.name, 'npm', `${packageName}.tgz`);
            if (existsSync(candidate)) return candidate;
        }
    }
    if (dryRun) return join(root, fallback);
    throw new Error(`Unable to find staged npm tarball ${packageName}.tgz`);
}

function ensureDir(dir: string): void {
    if (!dryRun) mkdirSync(dir, { recursive: true });
}

function publishNpm(
    version: string,
    tag: string,
    packageName: string,
    fallbackTarball: string
): boolean {
    if (tagExists(tag)) {
        console.log(`==> npm: skip ${packageName}@${version} (tag ${tag} exists)`);
        return false;
    }
    const tarball = findNpmTarball(packageName, fallbackTarball);
    const npmTag = version.includes('-')
        ? version.slice(version.indexOf('-') + 1).split(/[.+]/, 1)[0]!
        : 'latest';
    console.log(
        `==> npm: publish ${packageName}@${version} (tag ${npmTag}) via OIDC trusted publishing`
    );
    const directStatus = run('npm', ['publish', tarball, '--access', 'public', '--tag', npmTag], {
        allowFailure: true,
    });
    if (directStatus !== 0) {
        console.log('Direct npm publish failed; falling back to staged publishing.');
        run('npm', ['stage', 'publish', tarball, '--access', 'public', '--tag', npmTag]);
    }
    createTag(tag);
    return true;
}

function publishGo(version: string): boolean {
    const tag = `packages/go/v${version}`;
    if (tagExists(tag)) {
        console.log(`==> go: skip ${version} (tag ${tag} exists)`);
        return false;
    }
    console.log(`==> go: tag ${tag}`);
    createTag(tag);
    return true;
}

function publishCsharp(version: string, targets: NativeTarget[]): boolean {
    const tag = `csharp-v${version}`;
    if (tagExists(tag)) {
        console.log(`==> csharp: skip ${version} (tag ${tag} exists)`);
        return false;
    }
    const apiKey = envValue('NUGET_API_KEY');
    const outDir = join(root, 'artifacts', 'release', 'csharp');
    if (!dryRun) {
        rmSync(outDir, { recursive: true, force: true });
        mkdirSync(outDir, { recursive: true });
    }
    const availableIds = new Set(targets.map(target => target.id));
    const props = NATIVE_TARGETS.map(
        target =>
            `-p:${target.csprojProperty}=${
                availableIds.has(target.id)
                    ? join(root, 'dist', 'sdk', target.id, 'native', target.library)
                    : ''
            }`
    );
    console.log(`==> csharp: pack ${version} (${targets.map(target => target.rid).join(', ')})`);
    run('dotnet', [
        'pack',
        join(root, 'packages', 'csharp', 'tochiRes.osbTK', 'tochiRes.osbTK.csproj'),
        '-c',
        'Release',
        '-o',
        outDir,
        '--nologo',
        ...props,
    ]);
    const packagePath = join(outDir, `tochiRes.osbTK.${version}.nupkg`);
    run(
        'dotnet',
        [
            'nuget',
            'push',
            packagePath,
            '--api-key',
            apiKey,
            '--source',
            'https://api.nuget.org/v3/index.json',
            '--skip-duplicate',
        ],
        { redact: redaction(apiKey) }
    );
    createTag(tag);
    return true;
}

function publishJava(version: string, targets: NativeTarget[]): boolean {
    const tag = `java-v${version}`;
    if (tagExists(tag)) {
        console.log(`==> java: skip ${version} (tag ${tag} exists)`);
        return false;
    }
    const username = envValue('MAVEN_CENTRAL_USERNAME');
    const password = envValue('MAVEN_CENTRAL_PASSWORD');
    const passphrase = process.env.MAVEN_GPG_PASSPHRASE ?? '';
    const resources = join(root, 'artifacts', 'release', 'java', 'native-resources');
    if (!dryRun) {
        rmSync(resources, { recursive: true, force: true });
        for (const target of targets) {
            const destination = join(
                resources,
                'moe',
                'tochi',
                'osbtk',
                'native',
                target.id,
                target.library
            );
            mkdirSync(dirname(destination), { recursive: true });
            cpSync(join(root, 'dist', 'sdk', target.id, 'native', target.library), destination);
        }
        mkdirSync(join(resources, 'META-INF'), { recursive: true });
        cpSync(join(root, 'LICENSE'), join(resources, 'META-INF', 'LICENSE'));
    }
    console.log(`==> java: deploy ${version} (${targets.map(target => target.id).join(', ')})`);
    const args = [
        '-B',
        '-f',
        join(root, 'packages', 'java', 'pom.xml'),
        '-Prelease',
        'clean',
        'deploy',
        '-DskipTests',
        `-Dosbtk.native.resources=${resources}`,
        ...(passphrase ? [`-Dgpg.passphrase=${passphrase}`] : []),
    ];
    run('mvn', args, {
        env: {
            MAVEN_CENTRAL_USERNAME: username,
            MAVEN_CENTRAL_PASSWORD: password,
            MAVEN_GPG_PASSPHRASE: passphrase,
        },
        redact: [password, passphrase],
    });
    createTag(tag);
    return true;
}

function preparePython(version: string, targets: NativeTarget[]): boolean {
    const tag = `python-v${version}`;
    if (tagExists(tag)) {
        console.log(`==> python: skip ${version} (tag ${tag} exists)`);
        return false;
    }
    const releaseDir = join(root, 'artifacts', 'release', 'python');
    const stage = join(releaseDir, 'stage');
    const wheelsDir = join(releaseDir, 'wheels');
    if (!dryRun) {
        rmSync(releaseDir, { recursive: true, force: true });
        mkdirSync(wheelsDir, { recursive: true });
        cpSync(join(root, 'packages', 'python', 'osbtk'), join(stage, 'osbtk'), {
            recursive: true,
        });
        cpSync(join(root, 'packages', 'python', 'pyproject.toml'), join(stage, 'pyproject.toml'));
        cpSync(join(root, 'packages', 'python', 'README.md'), join(stage, 'README.md'));
        cpSync(join(root, 'LICENSE'), join(stage, 'LICENSE'));
        for (const target of targets) {
            const destination = join(stage, 'osbtk', 'native', target.id, target.library);
            mkdirSync(dirname(destination), { recursive: true });
            cpSync(join(root, 'dist', 'sdk', target.id, 'native', target.library), destination);
        }
    }
    console.log(
        `==> python: prepare wheel ${version} (${targets.map(target => target.id).join(', ')})`
    );
    run('python', ['-m', 'build', '--wheel', '--outdir', wheelsDir], {
        cwd: dryRun ? root : stage,
    });
    if (dryRun) {
        const wheelName = `osbtk_sdk-${version}-py3-none-any.whl`;
        console.log(
            `[dry-run] pypa/gh-action-pypi-publish packages-dir=${join(wheelsDir, wheelName)}`
        );
    } else {
        writeFileSync(join(releaseDir, 'version.txt'), `${version}\n`, 'utf8');
    }
    return true;
}

function sleep(milliseconds: number): void {
    if (!dryRun) {
        Atomics.wait(new Int32Array(new SharedArrayBuffer(4)), 0, 0, milliseconds);
    }
}

function publishRust(version: string): boolean {
    let publishedAny = false;
    const token = () => envValue('CARGO_REGISTRY_TOKEN');
    for (const crate of RUST_PUBLISH_ORDER) {
        const tag = `crates/${crate}/v${version}`;
        if (tagExists(tag)) {
            console.log(`==> rust: skip ${crate} ${version} (tag ${tag} exists)`);
            continue;
        }
        console.log(`==> rust: publish ${crate} ${version}`);
        const registryToken = token();
        const crateDir = join(root, 'crates', crate);
        const licensePath = join(crateDir, 'LICENSE');
        const addedLicense = !existsSync(licensePath);
        if (addedLicense && !dryRun) cpSync(join(root, 'LICENSE'), licensePath);
        try {
            let attempts = 0;
            while (true) {
                attempts += 1;
                const status = run('cargo', ['publish', '-p', crate, '--locked'], {
                    env: { CARGO_REGISTRY_TOKEN: registryToken },
                    allowFailure: true,
                    redact: redaction(registryToken),
                });
                if (status === 0) break;
                if (attempts >= 4) {
                    throw new Error(
                        `cargo publish failed for ${crate} ${version} after ${attempts} attempts`
                    );
                }
                console.log(
                    `cargo publish for ${crate} failed; waiting for registry propagation...`
                );
                sleep(15_000);
            }
        } finally {
            if (addedLicense && !dryRun) rmSync(licensePath, { force: true });
        }
        createTag(tag);
        publishedAny = true;
        if (!dryRun) sleep(5_000);
    }
    return publishedAny;
}

function publishCpp(
    version: string,
    targets: NativeTarget[]
): { changed: boolean; assets: string[]; tag: string } {
    const tag = `cpp-v${version}`;
    const outputDir = join(root, 'artifacts', 'release', 'cpp');
    if (tagExists(tag)) {
        console.log(`==> cpp: skip ${version} (tag ${tag} exists)`);
        return { changed: false, assets: [], tag };
    }
    ensureDir(outputDir);
    const sourceArchive = join(outputDir, `osbtk-cpp-${version}.tar.gz`);
    console.log(`==> cpp: archive ${version}`);
    run('tar', ['-czf', sourceArchive, '-C', root, 'packages/cpp', 'LICENSE']);
    const assets = [sourceArchive];
    for (const target of targets) {
        const archive = join(outputDir, `osbtk-cpp-${version}-${target.id}.tar.gz`);
        const staged = join(root, 'dist', 'sdk', target.id, 'cpp');
        if (existsSync(join(staged, 'lib', target.library))) {
            run('tar', ['-czf', archive, '-C', staged, '.']);
        } else {
            run('tar', [
                '-czf',
                archive,
                '-C',
                root,
                'packages/cpp',
                'LICENSE',
                `dist/sdk/${target.id}/native/${target.library}`,
            ]);
        }
        assets.push(archive);
    }
    return { changed: true, assets, tag };
}

function nativeReleaseAssets(): string[] {
    const libsDir = join(root, 'libs', 'native');
    if (!existsSync(libsDir)) return [];
    return readdirSync(libsDir)
        .filter(file => /^osb_native-.+\.(?:dll|dylib|so)$/.test(file))
        .sort()
        .map(file => join(libsDir, file));
}

function publishGitHubRelease(
    version: string,
    cppResult: { changed: boolean; assets: string[]; tag: string }
): boolean {
    const tag = `v${version}`;
    const releaseExists = tagExists(tag);
    const ghToken = process.env.GH_TOKEN ?? process.env.GITHUB_TOKEN ?? envValue('GH_TOKEN');
    const assets = [...cppResult.assets, ...nativeReleaseAssets()];
    if (releaseExists) {
        if (assets.length > 0) {
            console.log(`==> github release: upload release assets to existing ${tag}`);
            run('gh', ['release', 'upload', tag, ...assets, '--clobber'], {
                env: { GH_TOKEN: ghToken },
                redact: redaction(ghToken),
            });
        } else {
            console.log(`==> github release: skip ${tag} (already exists)`);
        }
        if (cppResult.changed) createTag(cppResult.tag);
        return false;
    }
    const notes =
        capture('yarn', ['dbx', 'changelog', '--release-body', version]) || `Release ${version}`;
    const notesPath = join(root, 'artifacts', 'release', `osbtk-${version}-release-notes.md`);
    if (!dryRun) {
        mkdirSync(dirname(notesPath), { recursive: true });
        writeFileSync(notesPath, `${notes}\n`, 'utf8');
    }
    const args = [
        'release',
        'create',
        tag,
        '--title',
        `v${version}`,
        '--notes-file',
        notesPath,
        ...assets,
    ];
    console.log(`==> github release: create ${tag} with ${assets.length} asset(s)`);
    if (version.includes('-')) args.push('--prerelease');
    console.log(`==> github release: create ${tag}`);
    run('gh', args, {
        env: { GH_TOKEN: ghToken },
        redact: redaction(ghToken),
    });
    if (cppResult.changed) createTag(cppResult.tag);
    return true;
}

function main(): void {
    const options = parseArgs(process.argv.slice(2));
    if (options.help) {
        console.log(usage());
        return;
    }
    dryRun = options.dryRun;
    const current = versions();
    const targets = availableNativeTargets();
    console.log(
        `SDK publish for root ${current.root}${dryRun ? ' [dry-run]' : ''}; native targets: ${
            targets.length > 0
                ? targets.map(target => target.id).join(', ')
                : '(staged packages only)'
        }`
    );

    const published: string[] = [];
    if (publishCsharp(current.dotnet, targets)) published.push('csharp');
    if (publishRust(current.rust)) published.push('rust crates');
    if (publishJava(current.java, targets)) published.push('java');
    if (preparePython(current.python, targets)) published.push('python wheel prepared');
    if (publishGo(current.go)) published.push('go');
    const cppResult = publishCpp(current.cpp, targets);
    if (cppResult.changed) published.push('cpp');
    if (
        publishNpm(
            current.npmWasm,
            `@tochii/osb-sdk-wasm@${current.npmWasm}`,
            'tochii-osb-sdk-wasm',
            'dist/sdk/wasm32-unknown-unknown/npm/tochii-osb-sdk-wasm.tgz'
        )
    ) {
        published.push('npm wasm');
    }
    if (
        publishNpm(
            current.npmJs,
            `@tochii/osb-sdk-js@${current.npmJs}`,
            'tochii-osb-sdk-js',
            'dist/sdk/wasm32-unknown-unknown/npm/tochii-osb-sdk-js.tgz'
        )
    ) {
        published.push('npm js');
    }
    if (publishGitHubRelease(current.root, cppResult)) published.push('github release');

    console.log(
        published.length > 0
            ? `${dryRun ? '[dry-run] would publish' : 'Published'}: ${published.join(', ')}`
            : 'All SDK versions are already released; nothing to publish.'
    );
}

try {
    main();
} catch (error) {
    console.error(error instanceof Error ? error.message : String(error));
    process.exit(1);
}
