#!/usr/bin/env -S tsx
import { execFileSync } from 'node:child_process';
import { existsSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { dirname, join, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

import type { ChangelogConfig, ToolchainHooks } from '@deltabox/toolchain';
import { loadToolchainConfig, resolveChangelogConfig } from '@deltabox/toolchain';
import {
    buildSummary,
    reformatChangelogContent,
    renderChangelogEntry,
} from '@deltabox/toolchain/changelog';

type AfterVersionHookInfo = Parameters<NonNullable<ToolchainHooks['afterVersion']>>[0];

const root = resolve(dirname(fileURLToPath(import.meta.url)), '..');

interface CommitInfo {
    hash: string;
    subject: string;
    body: string;
    author: string;
    authorEmail: string;
    files: string[];
}

interface FileEdit {
    path: string;
    absolutePath: string;
    before: string;
    after: string;
    existed: boolean;
}

interface SdkDefinition {
    id: string;
    name: string;
    /** Folder where the SDK changelog lives, relative to the repository root. */
    changelogPath: string;
    /** Commit scopes that identify this SDK. */
    scopes: string[];
    /** Path prefixes owned by this SDK. */
    sourcePrefixes: string[];
    /** Exact files owned by this SDK in addition to sourcePrefixes. */
    sourceFiles?: string[];
    /** Read the current SDK version from its manifest. */
    readVersion(root: string): string | undefined;
    /** Plan all manifest/metadata edits for a new version. */
    planVersionEdits(root: string, version: string): FileEdit[];
}

interface CliOptions {
    dryRun: boolean;
    formatOnly: boolean;
    help: boolean;
    hookInfo?: AfterVersionHookInfo;
    version?: string;
    root: string;
    sdks?: string[];
}

interface ChangelogSection {
    version: string;
    content: string;
}

const SHARED_SCOPES = new Set([
    'sdk',
    'sdk-wide',
    'shared',
    'api',
    'core',
    'native',
    'runtime',
    'codegen',
    'openapi',
]);

const SHARED_NATIVE_PATH_PREFIXES = [
    'crates/osb-core/',
    'crates/osb-runtime/',
    'crates/osb-media/',
    'crates/osb-image/',
    'crates/osb-api/',
    'crates/osb-image-gen/',
    'crates/osb-ae/',
    'crates/osb-project/',
    'crates/osb-scriptgen/',
    'crates/osb-native/',
    'packages/openapi/',
    'scripts/generate-openapi/',
];

function normalizePath(path: string): string {
    return path.replaceAll('\\', '/');
}

function isSharedSdkCommit(commit: CommitInfo): boolean {
    for (const scope of commitScopes(commit.subject)) {
        if (SHARED_SCOPES.has(scope)) return true;
    }
    return commit.files.some(file => {
        const normalized = normalizePath(file);
        if (normalized === 'Cargo.toml' || normalized === 'Cargo.lock') return true;
        return SHARED_NATIVE_PATH_PREFIXES.some(prefix => normalized.startsWith(prefix));
    });
}

function commitScopes(subject: string): string[] {
    const match = /^[A-Za-z][\w-]*(?:\(([^)]*)\))?[!]?:/.exec(subject.trim());
    if (!match?.[1]) return [];
    return match[1]
        .split(/[,\s/]+/)
        .map(scope => scope.trim().toLowerCase())
        .filter(Boolean);
}

function isSdkCommit(sdk: SdkDefinition, commit: CommitInfo): boolean {
    if (isSharedSdkCommit(commit)) return true;
    if (commitScopes(commit.subject).some(scope => sdk.scopes.includes(scope))) return true;
    return commit.files.some(file => {
        const normalized = normalizePath(file);
        if (sdk.sourceFiles?.includes(normalized)) return true;
        return sdk.sourcePrefixes.some(
            prefix => normalized === prefix.replace(/\/$/, '') || normalized.startsWith(prefix)
        );
    });
}

function readText(rootDir: string, relativePath: string): string | undefined {
    const absolutePath = join(rootDir, relativePath);
    return existsSync(absolutePath) ? readFileSync(absolutePath, 'utf8') : undefined;
}

function editFile(
    rootDir: string,
    relativePath: string,
    transform: (source: string) => string
): FileEdit | undefined {
    const absolutePath = join(rootDir, relativePath);
    const existed = existsSync(absolutePath);
    const before = existed ? readFileSync(absolutePath, 'utf8') : '';
    const after = transform(before);
    if (existed && after === before) return undefined;
    return { path: relativePath, absolutePath, before, after, existed };
}

function replaceRequired(
    source: string,
    pattern: RegExp,
    replacement: string,
    context: string
): string {
    if (!pattern.test(source)) {
        throw new Error(`Unable to find ${context}`);
    }
    return source.replace(pattern, replacement);
}

function semverFromFile(
    rootDir: string,
    relativePath: string,
    pattern: RegExp
): string | undefined {
    const text = readText(rootDir, relativePath);
    return text ? pattern.exec(text)?.[1]?.trim() : undefined;
}

function csharpVersion(rootDir: string): string | undefined {
    return semverFromFile(
        rootDir,
        'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj',
        /<Version>([^<]+)<\/Version>/
    );
}

function javaVersion(rootDir: string): string | undefined {
    return (
        semverFromFile(
            rootDir,
            'packages/java/pom.xml',
            /<artifactId>osbtk-sdk<\/artifactId>\s*<version>([^<]+)<\/version>/
        ) ??
        semverFromFile(rootDir, 'packages/java/build.gradle', /^version\s*=\s*['"]([^'"]+)['"]/m)
    );
}

function pythonVersion(rootDir: string): string | undefined {
    return semverFromFile(rootDir, 'packages/python/pyproject.toml', /^version\s*=\s*"([^"]+)"/m);
}

function goVersion(rootDir: string): string | undefined {
    return readText(rootDir, 'packages/go/VERSION')?.trim() || undefined;
}

function cppVersion(rootDir: string): string | undefined {
    return semverFromFile(
        rootDir,
        'packages/cpp/CMakeLists.txt',
        /project\(osbtk\s+VERSION\s+([^\s)]+)/
    );
}

function rustVersion(rootDir: string): string | undefined {
    const rootCargo = readText(rootDir, 'Cargo.toml') ?? '';
    const workspace = /\[workspace\.package\][\s\S]*?^version\s*=\s*"([^"]+)"/m.exec(rootCargo);
    if (workspace?.[1]) return workspace[1];
    return semverFromFile(rootDir, 'crates/osb-sdk/Cargo.toml', /^version\s*=\s*"([^"]+)"/m);
}

function rustWorkspaceCrates(rootDir: string): { name: string; dir: string }[] {
    const cratesDir = join(rootDir, 'crates');
    if (!existsSync(cratesDir)) return [];
    const crates: { name: string; dir: string }[] = [];
    for (const entry of readdirSync(cratesDir, { withFileTypes: true })) {
        if (!entry.isDirectory()) continue;
        const dir = `crates/${entry.name}`;
        const text = readText(rootDir, `${dir}/Cargo.toml`) ?? '';
        const name = /^name\s*=\s*"([^"]+)"/m.exec(text)?.[1];
        if (name) crates.push({ name, dir });
    }
    return crates.sort((a, b) => a.name.localeCompare(b.name));
}

function planRustVersionEdits(rootDir: string, version: string): FileEdit[] {
    const edits: FileEdit[] = [];
    const rootCargo = editFile(rootDir, 'Cargo.toml', source =>
        replaceRequired(
            source,
            /(\[workspace\.package\][\s\S]*?^version\s*=\s*")[^"]+(")/m,
            `$1${version}$2`,
            'Cargo.toml workspace.package version'
        )
    );
    if (rootCargo) edits.push(rootCargo);

    const crates = rustWorkspaceCrates(rootDir);
    for (const crate of crates) {
        const manifestPath = `${crate.dir}/Cargo.toml`;
        const edit = editFile(rootDir, manifestPath, source => {
            let next = source.replace(/(\[package\][\s\S]*?)(?=\n\[|$)/, section =>
                section.replace(/^(version\s*=\s*")[^"]+(")/m, `$1${version}$2`)
            );
            next = next.replace(
                /^(\s*osb-[a-z0-9-]+\s*=\s*\{[^}\n]*\bversion\s*=\s*")[^"]+("[^}\n]*\})/gm,
                `$1${version}$2`
            );
            return next;
        });
        if (edit) edits.push(edit);
    }

    const crateNames = new Set(crates.map(crate => crate.name));
    const lockEdit = editFile(rootDir, 'Cargo.lock', source =>
        source.replace(
            /(\[\[package\]\]\r?\nname = "([^"]+)"\r?\nversion = ")[^"]+(")/g,
            (match, prefix: string, name: string, suffix: string) =>
                crateNames.has(name) ? `${prefix}${version}${suffix}` : match
        )
    );
    if (lockEdit) edits.push(lockEdit);
    return edits;
}

const SDKS: SdkDefinition[] = [
    {
        id: 'csharp',
        name: 'C#',
        changelogPath: 'packages/csharp/tochiRes.osbTK/CHANGELOG.md',
        scopes: ['csharp', 'c#', 'dotnet', 'nuget'],
        sourcePrefixes: ['packages/csharp/', 'bindings/csharp/'],
        sourceFiles: ['Directory.Build.props'],
        readVersion: csharpVersion,
        planVersionEdits(rootDir, version) {
            const edit = editFile(
                rootDir,
                'packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj',
                source =>
                    replaceRequired(
                        source,
                        /(<Version>)[^<]+(<\/Version>)/,
                        `$1${version}$2`,
                        'C# package version'
                    )
            );
            return edit ? [edit] : [];
        },
    },
    {
        id: 'java',
        name: 'Java',
        changelogPath: 'packages/java/CHANGELOG.md',
        scopes: ['java', 'maven'],
        sourcePrefixes: ['packages/java/', 'bindings/java/'],
        readVersion: javaVersion,
        planVersionEdits(rootDir, version) {
            const edits: FileEdit[] = [];
            const pom = editFile(rootDir, 'packages/java/pom.xml', source =>
                replaceRequired(
                    source,
                    /(<artifactId>osbtk-sdk<\/artifactId>\s*<version>)[^<]+(<\/version>)/,
                    `$1${version}$2`,
                    'Maven project version'
                )
            );
            if (pom) edits.push(pom);
            const gradle = editFile(rootDir, 'packages/java/build.gradle', source =>
                replaceRequired(
                    source,
                    /^(version\s*=\s*['"])[^'"]+(['"])/m,
                    `$1${version}$2`,
                    'Gradle project version'
                )
            );
            if (gradle) edits.push(gradle);
            return edits;
        },
    },
    {
        id: 'python',
        name: 'Python',
        changelogPath: 'packages/python/CHANGELOG.md',
        scopes: ['python', 'py', 'pypi'],
        sourcePrefixes: ['packages/python/', 'bindings/python/'],
        readVersion: pythonVersion,
        planVersionEdits(rootDir, version) {
            const edit = editFile(rootDir, 'packages/python/pyproject.toml', source =>
                replaceRequired(
                    source,
                    /^(version\s*=\s*")[^"]+(")/m,
                    `$1${version}$2`,
                    'Python project version'
                )
            );
            return edit ? [edit] : [];
        },
    },
    {
        id: 'go',
        name: 'Go',
        changelogPath: 'packages/go/CHANGELOG.md',
        scopes: ['go', 'golang'],
        sourcePrefixes: ['packages/go/', 'bindings/go/'],
        readVersion: goVersion,
        planVersionEdits(rootDir, version) {
            const edit = editFile(rootDir, 'packages/go/VERSION', () => `${version}\n`);
            return edit ? [edit] : [];
        },
    },
    {
        id: 'rust',
        name: 'Rust',
        changelogPath: 'crates/osb-sdk/CHANGELOG.md',
        scopes: ['rust', 'cargo', 'crate', 'crates'],
        sourcePrefixes: ['crates/'],
        sourceFiles: ['Cargo.toml', 'Cargo.lock'],
        readVersion: rustVersion,
        planVersionEdits: planRustVersionEdits,
    },
    {
        id: 'cpp',
        name: 'C++',
        changelogPath: 'packages/cpp/CHANGELOG.md',
        scopes: ['cpp', 'c++', 'cxx'],
        sourcePrefixes: ['packages/cpp/', 'bindings/cpp/'],
        readVersion: cppVersion,
        planVersionEdits(rootDir, version) {
            const edit = editFile(rootDir, 'packages/cpp/CMakeLists.txt', source =>
                replaceRequired(
                    source,
                    /(project\(osbtk\s+VERSION\s+)[^\s)]+/,
                    `$1${version}`,
                    'C++ CMake project version'
                )
            );
            return edit ? [edit] : [];
        },
    },
];

function parseChangelogSections(markdown: string): ChangelogSection[] {
    const lines = markdown.replace(/\r\n/g, '\n').split('\n');
    const headings: { index: number; version: string }[] = [];
    for (let index = 0; index < lines.length; index += 1) {
        const line = lines[index]!;
        const match =
            /^##\s+\[?v?(\d+\.\d+\.\d+(?:[-+][0-9A-Za-z.-]+)?)(?:\]\([^)]*\)|\])?\s*(?:\([^)]*\))?\s*(?:-.*)?$/.exec(
                line
            );
        if (match?.[1]) headings.push({ index, version: match[1] });
    }
    const sections: ChangelogSection[] = [];
    for (let index = 0; index < headings.length; index += 1) {
        const heading = headings[index]!;
        const next = headings[index + 1];
        const end = next ? next.index : lines.length;
        sections.push({
            version: heading.version,
            content: lines.slice(heading.index, end).join('\n').trimEnd(),
        });
    }
    return sections;
}

function extractCommitHashes(section: ChangelogSection): string[] {
    const hashes: string[] = [];
    const seen = new Set<string>();
    const add = (hash: string) => {
        const normalized = hash.toLowerCase();
        if (!seen.has(normalized)) {
            seen.add(normalized);
            hashes.push(hash);
        }
    };
    for (const match of section.content.matchAll(/\/commit\/([0-9a-f]{7,40})\b/gi)) {
        add(match[1]!);
    }
    for (const match of section.content.matchAll(/<!--\s*dbx-commits:\s*([^>]*?)-->/gi)) {
        for (const hash of (match[1] ?? '').split(/\s+/)) {
            if (/^[0-9a-f]{7,40}$/i.test(hash)) add(hash);
        }
    }
    return hashes;
}

function git(rootDir: string, args: string[]): string {
    return execFileSync('git', args, {
        cwd: rootDir,
        encoding: 'utf8',
        stdio: ['ignore', 'pipe', 'pipe'],
        maxBuffer: 32 * 1024 * 1024,
    }).trim();
}

function resolveCommitInfo(rootDir: string, hash: string): CommitInfo | undefined {
    try {
        const fullHash = git(rootDir, ['rev-parse', '--verify', `${hash}^{commit}`]);
        const metadata = git(rootDir, [
            'show',
            '--no-patch',
            '--format=%H%x1f%s%x1f%b%x1f%an%x1f%ae',
            fullHash,
        ]);
        const [resolved, subject = '', body = '', author = '', authorEmail = ''] =
            metadata.split('\u001f');
        if (!resolved) return undefined;
        const files = git(rootDir, [
            'diff-tree',
            '--no-commit-id',
            '--name-only',
            '-r',
            '--root',
            fullHash,
        ])
            .split(/\r?\n/)
            .map(file => normalizePath(file.trim()))
            .filter(Boolean);
        return {
            hash: resolved.trim(),
            subject: subject.trim(),
            body: body.trim(),
            author: author.trim(),
            authorEmail: authorEmail.trim(),
            files,
        };
    } catch {
        return undefined;
    }
}

function changelogHasVersion(markdown: string, version: string): boolean {
    return parseChangelogSections(markdown).some(section => section.version === version);
}

function insertChangelogEntry(markdown: string | undefined, entry: string): string {
    const normalized = (markdown ?? '').replace(/\r\n/g, '\n');
    const trimmed = normalized.trimStart();
    const header = trimmed.startsWith('# ')
        ? trimmed.slice(0, trimmed.indexOf('\n')).trim()
        : '# Changelog';
    const body = trimmed.startsWith('# ')
        ? trimmed.slice(trimmed.indexOf('\n') + 1).replace(/^\n+/, '')
        : trimmed;
    const combined = [header, '', entry.trimEnd(), '', body.trimStart()]
        .filter((part, index) => !(index === 0 && !part))
        .join('\n')
        .replace(/\n{3,}/g, '\n\n')
        .trimEnd();
    return `${combined}\n`;
}

function changelogDetails(config: ChangelogConfig | undefined): unknown {
    const versioning = config?.versioning;
    if (!versioning || typeof versioning !== 'object') return undefined;
    const commit = versioning.commit;
    if (!commit || typeof commit !== 'object' || Array.isArray(commit)) return undefined;
    return (commit as { details?: unknown }).details;
}

function repositorySlug(rootDir: string): string | undefined {
    try {
        const manifest = JSON.parse(readFileSync(join(rootDir, 'package.json'), 'utf8')) as {
            repository?: string | { url?: string };
        };
        const url =
            typeof manifest.repository === 'string'
                ? manifest.repository
                : manifest.repository?.url;
        if (!url) return undefined;
        const match = /github\.com[/:]([^/]+)\/([^/]+?)(?:\.git)?$/i.exec(
            url.replace(/^git\+/, '')
        );
        if (!match?.[1] || !match[2]) return undefined;
        return `${match[1]}/${match[2].replace(/\.git$/i, '')}`;
    } catch {
        return undefined;
    }
}

function formatSdkChangelog(
    markdown: string,
    config: ChangelogConfig | undefined,
    repo: string | undefined
): string {
    return reformatChangelogContent(
        markdown,
        repo,
        true,
        false,
        config?.groups,
        config?.breaking,
        changelogDetails(config),
        false
    );
}

function buildSdkEntry(
    records: CommitInfo[],
    version: string,
    config: ChangelogConfig | undefined,
    date: Date
): string {
    const summary = buildSummary(records, {
        commitlint: config?.commitlint !== false,
        ...(config?.groups !== undefined ? { groups: config.groups } : {}),
        ...(config?.breaking !== undefined ? { breaking: config.breaking } : {}),
    });
    return renderChangelogEntry(version, summary, date, true);
}

function closestChangelogConfig(
    hookInfo: AfterVersionHookInfo | undefined
): ChangelogConfig | undefined {
    return hookInfo?.changelog;
}

async function loadConfig(rootDir: string): Promise<ChangelogConfig | undefined> {
    try {
        const loaded = await loadToolchainConfig(rootDir, { skipHooks: true, tolerant: true });
        return resolveChangelogConfig(loaded.config);
    } catch {
        return undefined;
    }
}

function usage(): string {
    return `Usage: yarn sdk:changelog [options]

Sync the root changelog version and release notes to the non-workspace SDK
manifests (C#, Java, Python, Go, Rust, C++) and their per-SDK CHANGELOG.md.

Options:
  -n, --dry-run               Show the planned version and changelog updates
                              without writing any files
      --hook-info <json>      JSON payload from toolchain.hooks.afterVersion
                              (cwd, version, changelog)
      --version <version>     Override the version read from root package.json
      --format-only           Only reformat existing SDK changelogs
      --sdk <list>            Comma-separated SDK ids: csharp, java, python, go, rust, cpp
  -h, --help                  Show this help

Examples:
  yarn sdk:changelog --dry-run
  yarn sdk:changelog --dry-run --sdk csharp,java
  yarn sdk:changelog --format-only
  yarn sdk:changelog --hook-info '{"cwd":"...","version":"0.11.0"}'
`;
}

function parseHookInfo(raw: string): AfterVersionHookInfo {
    let parsed: unknown;
    try {
        parsed = JSON.parse(raw);
    } catch (error) {
        throw new Error(
            `Invalid --hook-info JSON: ${error instanceof Error ? error.message : String(error)}`
        );
    }
    if (!parsed || typeof parsed !== 'object') {
        throw new Error('Invalid --hook-info payload: expected an object');
    }
    const value = parsed as Record<string, unknown>;
    if (typeof value.cwd !== 'string' || typeof value.version !== 'string') {
        throw new Error('Invalid --hook-info payload: expected string "cwd" and "version" fields');
    }
    return value as unknown as AfterVersionHookInfo;
}

function parseArgs(argv: string[]): CliOptions {
    let dryRun = false;
    let formatOnly = false;
    let help = false;
    let hookInfo: AfterVersionHookInfo | undefined;
    let version: string | undefined;
    let rootDir = root;
    let sdks: string[] | undefined;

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
            case '-n':
            case '--dry-run':
                dryRun = true;
                break;
            case '--format-only':
                formatOnly = true;
                break;
            case '--hook-info':
            case '--after-version':
                hookInfo = parseHookInfo(next());
                break;
            case '--version':
                version = next();
                break;
            case '--sdk':
            case '--sdks':
                sdks = next()
                    .split(',')
                    .map(value => value.trim().toLowerCase())
                    .filter(Boolean);
                break;
            default:
                throw new Error(`Unknown option: ${raw}`);
        }
    }

    if (hookInfo?.cwd) {
        const hookCwd = resolve(hookInfo.cwd);
        if (existsSync(join(hookCwd, 'package.json'))) rootDir = hookCwd;
    }
    return { dryRun, formatOnly, help, hookInfo, version, root: rootDir, sdks };
}

function applyEdits(edits: FileEdit[], dryRun: boolean): void {
    if (dryRun) return;
    for (const edit of edits) {
        writeFileSync(edit.absolutePath, edit.after, 'utf8');
    }
}

async function main(): Promise<void> {
    const options = parseArgs(process.argv.slice(2));
    if (options.help) {
        console.log(usage());
        return;
    }
    const rootDir = options.root;
    const repo = repositorySlug(rootDir);
    const config =
        closestChangelogConfig(options.hookInfo) ?? (await loadConfig(rootDir)) ?? undefined;
    const requestedSdkIds = options.sdks ? new Set(options.sdks) : undefined;
    const validIds = new Set(SDKS.map(sdk => sdk.id));
    for (const id of requestedSdkIds ?? []) {
        if (!validIds.has(id)) {
            throw new Error(
                `Unknown SDK "${id}". Valid SDKs: ${SDKS.map(sdk => sdk.id).join(', ')}`
            );
        }
    }

    if (options.formatOnly) {
        console.log(`SDK changelog format${options.dryRun ? ' [dry-run]' : ''}`);
        for (const sdk of SDKS) {
            if (requestedSdkIds && !requestedSdkIds.has(sdk.id)) continue;
            const existing = readText(rootDir, sdk.changelogPath);
            if (!existing) {
                console.log(`==> ${sdk.id}: skipped (no changelog)`);
                continue;
            }
            const formatted = formatSdkChangelog(existing, config, repo);
            if (formatted === existing) {
                console.log(`==> ${sdk.id}: already formatted`);
                continue;
            }
            console.log(
                `==> ${sdk.id}: ${options.dryRun ? 'would format' : 'formatting'} ${sdk.changelogPath}`
            );
            if (!options.dryRun) writeFileSync(join(rootDir, sdk.changelogPath), formatted, 'utf8');
        }
        return;
    }

    const rootPackagePath = join(rootDir, 'package.json');
    if (!existsSync(rootPackagePath)) {
        throw new Error(`Root package.json not found at ${rootPackagePath}`);
    }
    const rootPackage = JSON.parse(readFileSync(rootPackagePath, 'utf8')) as { version?: string };
    const version = options.version ?? options.hookInfo?.version ?? rootPackage.version;
    if (!version) throw new Error('Unable to determine the root package version');
    if (
        !options.dryRun &&
        options.hookInfo?.version &&
        rootPackage.version &&
        options.hookInfo.version !== rootPackage.version
    ) {
        throw new Error(
            `Root package.json version ${rootPackage.version} does not match hook version ${options.hookInfo.version}`
        );
    }

    const rootChangelogPath = join(rootDir, 'CHANGELOG.md');
    if (!existsSync(rootChangelogPath)) {
        throw new Error(`Root CHANGELOG.md not found at ${rootChangelogPath}`);
    }
    const rootChangelog = readFileSync(rootChangelogPath, 'utf8');
    const sections = parseChangelogSections(rootChangelog);
    const latest = sections[0];
    if (!latest) throw new Error('Root CHANGELOG.md has no version entries');
    if (latest.version !== version) {
        throw new Error(
            `Latest root changelog entry is ${latest.version}, but root package version is ${version}`
        );
    }

    const hashes = extractCommitHashes(latest);
    const commits = hashes
        .map(hash => resolveCommitInfo(rootDir, hash))
        .filter((commit): commit is CommitInfo => Boolean(commit));
    if (commits.length === 0) {
        console.warn(
            `No commit hashes found in root CHANGELOG.md entry ${version}; skipping SDK sync.`
        );
        return;
    }
    for (const hash of hashes) {
        if (!commits.some(commit => commit.hash.startsWith(hash))) {
            console.warn(
                `Could not resolve changelog commit ${hash}; it will not be matched to SDKs.`
            );
        }
    }

    const date = new Date();

    console.log(
        `SDK changelog sync for ${version} (${commits.length} commit(s) from root changelog)${
            options.dryRun ? ' [dry-run]' : ''
        }`
    );

    for (const sdk of SDKS) {
        if (requestedSdkIds && !requestedSdkIds.has(sdk.id)) continue;
        const related = commits.filter(commit => isSdkCommit(sdk, commit));
        if (related.length === 0) {
            console.log(`==> ${sdk.id}: skipped (no related commits in ${version})`);
            continue;
        }

        const currentVersion = sdk.readVersion(rootDir);
        const edits = sdk.planVersionEdits(rootDir, version);
        const existingChangelog = readText(rootDir, sdk.changelogPath);
        const alreadyInChangelog = existingChangelog
            ? changelogHasVersion(existingChangelog, version)
            : false;
        const entry = alreadyInChangelog
            ? undefined
            : buildSdkEntry(related, version, config, date);
        const formattedExisting = existingChangelog
            ? formatSdkChangelog(existingChangelog, config, repo)
            : undefined;
        const changelogNeedsFormat = formattedExisting !== existingChangelog;

        if (edits.length === 0 && alreadyInChangelog && !changelogNeedsFormat) {
            console.log(`==> ${sdk.id}: already at ${version}; nothing to update`);
            continue;
        }

        console.log(
            `==> ${sdk.id}: ${related.length} related commit(s)${currentVersion ? ` (${currentVersion} -> ${version})` : ''}`
        );
        for (const edit of edits) {
            console.log(`  ${options.dryRun ? 'would update' : 'updating'} ${edit.path}`);
        }
        if (edits.length === 0 && !options.dryRun) {
            console.log(`  manifest already at ${version}`);
        }
        if (entry) {
            console.log(`  ${options.dryRun ? 'would update' : 'updating'} ${sdk.changelogPath}`);
            if (options.dryRun) {
                console.log('  --- proposed changelog entry ---');
                console.log(
                    entry
                        .split('\n')
                        .map(line => `  ${line}`)
                        .join('\n')
                );
                console.log('  --- end proposed changelog entry ---');
            }
        } else {
            console.log(`  ${sdk.changelogPath} already has ${version}`);
        }
        if (changelogNeedsFormat) {
            console.log(`  ${options.dryRun ? 'would format' : 'formatting'} ${sdk.changelogPath}`);
        }

        if (!options.dryRun) {
            applyEdits(edits, false);
            if (entry) {
                const absolutePath = join(rootDir, sdk.changelogPath);
                // Ensure the SDK root exists when creating its first changelog.
                if (!existsSync(dirname(absolutePath))) {
                    throw new Error(`SDK root folder does not exist: ${dirname(absolutePath)}`);
                }
                const nextChangelog = formatSdkChangelog(
                    insertChangelogEntry(existingChangelog, entry),
                    config,
                    repo
                );
                writeFileSync(absolutePath, nextChangelog, 'utf8');
            } else if (formattedExisting !== undefined && changelogNeedsFormat) {
                writeFileSync(join(rootDir, sdk.changelogPath), formattedExisting, 'utf8');
            }
        }
    }
}

main().catch(error => {
    console.error(error instanceof Error ? error.message : String(error));
    process.exit(1);
});
