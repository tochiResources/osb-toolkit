#!/usr/bin/env -S tsx
import { cpSync, existsSync, readdirSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { join, relative } from 'node:path';

import {
    defaultOutDir,
    ensureDir,
    hostTarget,
    localBin,
    parseList,
    readJson,
    readText,
    resetDir,
    root,
    run,
    type SdkManifest,
    type SdkTarget,
    resolveTarget,
    targetOutputDir,
} from './sdk-targets';

type Language = 'cpp' | 'csharp' | 'java' | 'python' | 'go' | 'rust' | 'typescript';

const ALL_LANGUAGES: Language[] = ['cpp', 'csharp', 'java', 'python', 'go', 'rust', 'typescript'];

const LANGUAGE_ALIASES: Record<string, Language> = {
    cpp: 'cpp',
    'c++': 'cpp',
    csharp: 'csharp',
    'c#': 'csharp',
    dotnet: 'csharp',
    java: 'java',
    python: 'python',
    go: 'go',
    rust: 'rust',
    typescript: 'typescript',
    ts: 'typescript',
};

interface TestOptions {
    target: SdkTarget;
    outDir: string;
    languages?: Language[];
    help: boolean;
}

function usage(): string {
    return `Usage: yarn sdk:test [options]

Run the SDK examples against the staged built artifacts in dist/sdk/<target>/.
The imported SDK is switched to the built package/headers/module for each
language, and the staged native library is tested for that target.

Options:
  -t, --target <target>       Target id/alias (default: host target)
  -l, --language <list>       Languages: cpp, csharp, java, python, go, rust, typescript
      --languages <list>      Comma-separated languages
  -o, --out <dir>             Staged artifact root (default: dist/sdk)
  -h, --help                  Show this help

Examples:
  yarn sdk:test --target windows-x64
  yarn sdk:test --target windows-x64 --languages cpp,python
  yarn sdk:test --target wasm32-unknown-unknown --languages typescript
`;
}

function parseArgs(argv: string[]): TestOptions {
    let target = hostTarget();
    let outDir = defaultOutDir();
    let languages: Language[] | undefined;
    let help = false;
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
            case '--target': {
                const value = next();
                if (value.includes(',')) throw new Error('Pass one target per sdk:test invocation');
                target = resolveTarget(value);
                break;
            }
            case '-l':
            case '--language':
            case '--languages': {
                const requested = parseList(next());
                languages = requested.map(name => {
                    const language = LANGUAGE_ALIASES[name.toLowerCase()];
                    if (!language) {
                        throw new Error(
                            `Unknown language "${name}". Valid languages: ${ALL_LANGUAGES.join(', ')}`
                        );
                    }
                    return language;
                });
                break;
            }
            case '-o':
            case '--out':
                outDir = next();
                break;
            default:
                throw new Error(`Unknown option: ${raw}`);
        }
    }
    return { target, outDir, languages, help };
}

function exampleFiles(
    languageDir: string,
    extensions: string[],
    categories = ['storyboard', 'runtime', 'libraries']
): string[] {
    const files: string[] = [];
    for (const category of categories) {
        const directory = join(languageDir, category);
        if (!existsSync(directory)) continue;
        for (const entry of readdirSync(directory, { withFileTypes: true })) {
            if (!entry.isFile()) continue;
            if (!extensions.some(extension => entry.name.endsWith(extension))) continue;
            files.push(join(directory, entry.name));
        }
    }
    return files.sort();
}

function copyExamples(
    source: string,
    destination: string,
    excludedDirectories = new Set(['bin', 'obj', 'target', 'node_modules', '__pycache__'])
): void {
    resetDir(destination);
    cpSync(source, destination, {
        recursive: true,
        force: true,
        filter: file => {
            const rel = relative(source, file);
            if (!rel) return true;
            return !rel.split(/[\\/]/).some(segment => excludedDirectories.has(segment));
        },
    });
}

function nativePathFor(targetDir: string, manifest: SdkManifest): string {
    if (!manifest.artifacts.native) {
        throw new Error(`Target ${manifest.target} has no staged native library`);
    }
    const path = join(targetDir, manifest.artifacts.native);
    if (!existsSync(path)) throw new Error(`Missing staged native library: ${path}`);
    return path;
}

function testCpp(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.cpp) throw new Error('Manifest has no staged C++ headers');
    const includeDir = join(targetDir, manifest.artifacts.cpp.includeDir);
    const bundled = manifest.artifacts.cpp.nativeLibrary
        ? join(targetDir, manifest.artifacts.cpp.nativeLibrary)
        : undefined;
    const nativePath =
        bundled && existsSync(bundled) ? bundled : nativePathFor(targetDir, manifest);
    const outDir = join(testDir, 'cpp-build');
    const script = join(root, 'examples', 'cpp', 'build.ps1');
    const shell = process.platform === 'win32' ? 'powershell' : 'pwsh';
    run(shell, ['-NoProfile', '-File', script, '-All', '-NoBenchmarks'], {
        cwd: root,
        env: {
            OSBTK_CPP_INCLUDE: includeDir,
            OSBTK_CPP_OUT: outDir,
            OSBTK_NATIVE_LIB: nativePath,
        },
    });
    return exampleFiles(join(root, 'examples', 'cpp'), ['.cpp']).length;
}

function testJava(targetDir: string, manifest: SdkManifest): number {
    if (!manifest.artifacts.java) throw new Error('Manifest has no staged Java artifact');
    const classpathFile = join(targetDir, manifest.artifacts.java.classpathFile);
    const classpath = readText(classpathFile).trim();
    if (!classpath) throw new Error(`Empty Java classpath file: ${classpathFile}`);
    run('node', [join(root, 'examples', 'java', 'run.mjs'), '--run-all'], {
        cwd: root,
        env: {
            OSBTK_JAVA_SDK_CLASSPATH: classpath,
            OSBTK_NATIVE_LIB: undefined,
        },
    });
    return exampleFiles(join(root, 'examples', 'java'), ['.java']).length;
}

function testPython(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.python) throw new Error('Manifest has no staged Python wheel');
    const pyDir = join(targetDir, 'python');
    const wheel = manifest.artifacts.python.wheels
        .map(relative => join(targetDir, relative))
        .find(candidate => existsSync(candidate));
    if (!wheel) throw new Error(`No staged Python wheel found in ${pyDir}`);
    const site = join(testDir, 'python-site');
    resetDir(site);
    run('python', ['-m', 'pip', 'install', '--no-deps', '--target', site, '--upgrade', wheel], {
        cwd: root,
    });
    const files = exampleFiles(join(root, 'examples', 'python'), ['.py']);
    for (const file of files) {
        const name = relative(join(root, 'examples', 'python'), file);
        console.log(`=== python ${name} ===`);
        run('python', [file], {
            cwd: root,
            env: {
                PYTHONPATH: site,
                OSBTK_USE_BUILT_SDK: '1',
                OSBTK_NATIVE_LIB: undefined,
            },
        });
    }
    const operations = join(root, 'examples', 'python', 'operations', 'all_operations.py');
    if (existsSync(operations)) {
        console.log('=== python operations/all_operations.py ===');
        run('python', [operations], {
            cwd: root,
            env: {
                PYTHONPATH: site,
                OSBTK_USE_BUILT_SDK: '1',
                OSBTK_NATIVE_LIB: undefined,
            },
        });
        return files.length + 1;
    }
    return files.length;
}

function testGo(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.go) throw new Error('Manifest has no staged Go module');
    const stagedGo = join(targetDir, manifest.artifacts.go.moduleDir);
    const nativePath = nativePathFor(targetDir, manifest);
    const workspace = join(testDir, 'go');
    copyExamples(join(root, 'examples', 'go'), workspace);
    const goModPath = join(workspace, 'go.mod');
    const goMod = readFileSync(goModPath, 'utf8').replace(
        /^replace github\.com\/tochiResources\/osb-toolkit\/packages\/go => .*$/m,
        `replace github.com/tochiResources/osb-toolkit/packages/go => ${stagedGo.replaceAll('\\', '/')}`
    );
    writeFileSync(goModPath, goMod, 'utf8');
    const files = exampleFiles(workspace, ['.go']);
    for (const file of files) {
        const name = relative(workspace, file).replaceAll('\\', '/');
        console.log(`=== go ${name} ===`);
        run('go', ['run', `./${name}`], {
            cwd: workspace,
            env: { OSBTK_NATIVE_LIB: nativePath },
        });
    }
    const operations = join(workspace, 'operations', 'all_operations.go');
    if (existsSync(operations)) {
        console.log('=== go operations/all_operations.go ===');
        run('go', ['run', './operations/all_operations.go'], {
            cwd: workspace,
            env: { OSBTK_NATIVE_LIB: nativePath },
        });
        return files.length + 1;
    }
    return files.length;
}

function testRust(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.rust) throw new Error('Manifest has no staged Rust SDK');
    const stagedRust = join(targetDir, manifest.artifacts.rust.sourceDir);
    const stagedCrate = join(stagedRust, 'crates', 'osb-sdk').replaceAll('\\', '/');
    const workspace = join(testDir, 'rust');
    copyExamples(join(root, 'examples', 'rust'), workspace);
    const cargoPath = join(workspace, 'Cargo.toml');
    const cargoToml = readText(cargoPath).replace(
        /osb-sdk\s*=\s*\{\s*path\s*=\s*"[^"]+"\s*\}/,
        `osb-sdk = { path = "${stagedCrate}" }`
    );
    writeFileSync(cargoPath, cargoToml, 'utf8');
    // Benchmark and operation-cycle examples are local tools, not SDK tests.
    const names = [
        ...cargoToml.matchAll(/\[\[example\]\]\s*\nname\s*=\s*"([^"]+)"\s*\npath\s*=\s*"([^"]+)"/g),
    ]
        .filter(match => /^(storyboard|runtime|libraries)\//.test(match[2]!))
        .map(match => match[1]!);
    const profileArgs = manifest.profile === 'release' ? ['--release'] : [];
    for (const name of names) {
        console.log(`=== rust ${name} ===`);
        run('cargo', ['run', ...profileArgs, '--manifest-path', cargoPath, '--example', name], {
            cwd: workspace,
            env: {
                CARGO_TARGET_DIR: join(root, 'target'),
                CARGO_INCREMENTAL: '0',
            },
        });
    }
    return names.length;
}

function testCsharp(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.dotnet) throw new Error('Manifest has no staged NuGet package');
    const packageInfo = manifest.artifacts.dotnet;
    const packagePath = join(targetDir, packageInfo.packagePath);
    if (!existsSync(packagePath)) throw new Error(`Missing NuGet package: ${packagePath}`);
    const workspace = join(testDir, 'csharp');
    copyExamples(join(root, 'examples', 'csharp'), workspace);
    const csprojPath = join(workspace, 'Examples.csproj');
    const csproj = readText(csprojPath).replace(
        /<ProjectReference Include="[^"]*tochiRes\.osbTK\.csproj" \/>/,
        `<PackageReference Include="${packageInfo.packageId}" Version="${packageInfo.version}" />`
    );
    writeFileSync(csprojPath, csproj, 'utf8');
    const sourceDir = join(targetDir, 'csharp');
    const nugetConfig = `<?xml version="1.0" encoding="utf-8"?>
<configuration>
  <packageSources>
    <clear />
    <add key="local" value="${sourceDir.replaceAll('&', '&amp;').replaceAll('"', '&quot;')}" />
    <add key="nuget.org" value="https://api.nuget.org/v3/index.json" />
  </packageSources>
</configuration>
`;
    writeFileSync(join(workspace, 'NuGet.config'), nugetConfig, 'utf8');
    const dotnetEnv = { NUGET_PACKAGES: join(workspace, 'nuget-packages') };
    run('dotnet', ['restore', 'Examples.csproj', '--configfile', 'NuGet.config', '--nologo'], {
        cwd: workspace,
        env: dotnetEnv,
    });
    const dotnetConfiguration = manifest.profile === 'release' ? 'Release' : 'Debug';
    run(
        'dotnet',
        ['build', 'Examples.csproj', '-c', dotnetConfiguration, '--no-restore', '--nologo'],
        {
            cwd: workspace,
            env: dotnetEnv,
        }
    );
    const files = exampleFiles(workspace, ['.cs']);
    const startups: string[] = [];
    for (const file of files) {
        const text = readText(file);
        const namespace = /^namespace\s+([\w.]+)\s*;/m.exec(text)?.[1];
        const className = /public\s+(?:static\s+)?class\s+(\w+)/.exec(text)?.[1];
        if (!namespace || !className) {
            throw new Error(`Unable to determine C# example entry point in ${file}`);
        }
        startups.push(`${namespace}.${className}`);
    }
    for (const startup of startups) {
        console.log(`=== csharp ${startup} ===`);
        run(
            'dotnet',
            [
                'run',
                '--project',
                'Examples.csproj',
                '-c',
                dotnetConfiguration,
                '--no-restore',
                '-p:ExampleStartup=' + startup,
            ],
            {
                cwd: workspace,
                env: {
                    NUGET_PACKAGES: join(workspace, 'nuget-packages'),
                    OSBTK_NATIVE_LIB: undefined,
                },
            }
        );
    }
    return startups.length;
}

function testTypescript(targetDir: string, manifest: SdkManifest, testDir: string): number {
    if (!manifest.artifacts.npm) {
        throw new Error('Manifest has no staged npm packages; build the wasm/js components first');
    }
    const npmModules = join(targetDir, manifest.artifacts.npm.nodeModulesDir);
    const workspace = join(testDir, 'typescript');
    copyExamples(join(root, 'examples', 'typescript'), workspace);
    const targetModules = join(workspace, 'node_modules');
    ensureDir(targetModules);
    cpSync(npmModules, targetModules, { recursive: true, force: true });
    const errorsSource = join(root, 'node_modules', '@tochii', 'errors');
    if (existsSync(errorsSource)) {
        const errorsDestination = join(targetModules, '@tochii', 'errors');
        ensureDir(join(targetModules, '@tochii'));
        cpSync(errorsSource, errorsDestination, { recursive: true, force: true });
    }
    const files = exampleFiles(workspace, ['.ts']);
    for (const file of files) {
        const name = relative(workspace, file).replaceAll('\\', '/');
        console.log(`=== typescript ${name} ===`);
        run(localBin('tsx'), [file], {
            cwd: workspace,
            env: { OSBTK_NATIVE_LIB: undefined },
        });
    }
    return files.length;
}

function testLanguage(
    language: Language,
    targetDir: string,
    manifest: SdkManifest,
    testDir: string
): number {
    switch (language) {
        case 'cpp':
            return testCpp(targetDir, manifest, testDir);
        case 'csharp':
            return testCsharp(targetDir, manifest, testDir);
        case 'java':
            return testJava(targetDir, manifest);
        case 'python':
            return testPython(targetDir, manifest, testDir);
        case 'go':
            return testGo(targetDir, manifest, testDir);
        case 'rust':
            return testRust(targetDir, manifest, testDir);
        case 'typescript':
            return testTypescript(targetDir, manifest, testDir);
    }
}

function availableLanguages(manifest: SdkManifest): Language[] {
    const available: Language[] = [];
    const artifacts = manifest.artifacts;
    if (artifacts.cpp) available.push('cpp');
    if (artifacts.dotnet) available.push('csharp');
    if (artifacts.java) available.push('java');
    if (artifacts.python) available.push('python');
    if (artifacts.go) available.push('go');
    if (artifacts.rust) available.push('rust');
    if (artifacts.npm) available.push('typescript');
    return available;
}

function main(): void {
    const options = parseArgs(process.argv.slice(2));
    if (options.help) {
        console.log(usage());
        return;
    }
    const targetDir = targetOutputDir(options.target, options.outDir);
    const manifestPath = join(targetDir, 'manifest.json');
    if (!existsSync(manifestPath)) {
        throw new Error(
            `No staged artifacts for ${options.target.id} at ${targetDir}; run \`yarn sdk:build --target ${options.target.id}\` first`
        );
    }
    const manifest = readJson<SdkManifest>(manifestPath);
    const detected = availableLanguages(manifest);
    const languages = (options.languages ?? detected).filter(language =>
        detected.includes(language)
    );
    if (languages.length === 0) {
        throw new Error(
            `No testable SDK artifacts found for ${options.target.id}. Build components for it first.`
        );
    }
    const testRoot = join(targetDir, 'tests');
    rmSync(testRoot, { recursive: true, force: true });
    ensureDir(testRoot);
    let total = 0;
    for (const language of languages) {
        const languageDir = join(testRoot, language);
        ensureDir(languageDir);
        console.log(`\n==> testing ${language} examples against ${options.target.id} artifacts`);
        const count = testLanguage(language, targetDir, manifest, languageDir);
        console.log(`==> ${language}: ${count} examples passed`);
        total += count;
    }
    console.log(
        `\nSDK tests passed for ${options.target.id}: ${total} examples across ${languages.length} SDKs`
    );
}

try {
    main();
} catch (error) {
    console.error(error instanceof Error ? error.message : String(error));
    process.exit(1);
}
