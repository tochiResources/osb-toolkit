import { spawnSync } from 'node:child_process';

import { DEFAULT_FMT_IGNORE_PATTERNS, DEFAULT_LINT_IGNORE_PATTERNS } from '@deltabox/toolchain';
import type { CiChangelogConfig, GitHubWorkflowSetting } from '@deltabox/toolchain';
import { dbx, viteFmt, viteLint } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

const vscode = {
    exclude: ['*.formatOnSave', '*.formatOnSaveMode', '*.fixAll', '*.format'],
};

export default defineConfig({
    plugins: [
        dbx({
            toolchain: {
                project: {
                    type: 'monorepo-root',
                    name: 'osb-toolkit',
                    scope: '@tochii',
                    license: 'MIT',
                    homepage: 'https://osbtk.tochi.moe',
                    repo: 'https://github.com/tochiResources/osb-toolkit',
                    nodeVersion: '22',
                    packageManager: 'yarn',
                    packageManagerVersion: '4.17.1',
                },
                tsconfig: {
                    indent: 4,
                },
                changelog: {
                    vscode: true,
                    commitlint: {
                        scopes: [
                            'docs',
                            'csharp',
                            'java',
                            'python',
                            'go',
                            'rust',
                            'cpp',
                            'js',
                            'wasm',
                            'sdk',
                            'api',
                            'core',
                            'native',
                            'runtime',
                            'openapi',
                            'codegen',
                            'ci',
                            'release',
                            'deps',
                            'deps-dev',
                        ],
                    },
                    versioning: {
                        target: 'individual',
                        // Never publish a major from Conventional Commits: breaking
                        // changes and feats bump minor, everything else bumps patch.
                        // A major release needs this rule changed deliberately.
                        bump: {
                            major: false,
                            minor: [{ breaking: true }, { type: 'feat' }],
                            patch: true,
                        },
                    },
                },
                hooks: {
                    afterVersion: info => {
                        const payload = JSON.stringify(info);
                        const args = [
                            'sdk:changelog',
                            '--hook-info',
                            process.platform === 'win32' ? quoteShellArgument(payload) : payload,
                        ];
                        const result = spawnSync('yarn', args, {
                            cwd: info.cwd,
                            env: process.env,
                            stdio: 'inherit',
                            shell: process.platform === 'win32',
                        });
                        if (result.error) throw result.error;
                        if (result.status !== 0) {
                            throw new Error(`yarn sdk:changelog failed with exit code ${result.status ?? 1}`);
                        }
                    },
                },
                ci: {
                    changelog: changelogWorkflow(),
                    release: releaseWorkflow(),
                    sync: { tokens: { setupVpVersion: 'v1.23.1' } },
                    ci: {
                        tokens: { setupVpVersion: 'v1.23.1' },
                        // CI builds the packages in the debug profile only; the umbrella
                        // `yarn build` also regenerates the SDKs and docs, which is for
                        // local runs, and `yarn build:release` is for release builds.
                        build: 'yarn build:packages',
                        jobOverrides: {
                            ci: {
                                env: {
                                    RUSTC_WRAPPER: 'sccache',
                                    SCCACHE_GHA_ENABLED: 'true',
                                    CARGO_INCREMENTAL: '0',
                                },
                            },
                        },
                        pullRequestBranches: [
                            'main',
                            'dev',
                            'release/**',
                            'feat/**',
                            'feature/**',
                            'fix/**',
                            'chore/**',
                            'dependabot/**',
                        ],
                        steps: {
                            before: [
                                {
                                    // The WebAssembly 1.0 build (`-Zbuild-std`); installed
                                    // first so stable stays the default toolchain.
                                    uses: 'dtolnay/rust-toolchain@nightly',
                                    with: {
                                        components: 'rust-src',
                                        targets: 'wasm32-unknown-unknown',
                                    },
                                },
                                {
                                    uses: 'dtolnay/rust-toolchain@stable',
                                    with: {
                                        components: 'rustfmt, clippy',
                                        targets: 'wasm32-unknown-unknown',
                                    },
                                },
                                {
                                    uses: 'actions/setup-dotnet@v6',
                                    with: { 'dotnet-version': '8.0.x\n10.0.x' },
                                },
                                {
                                    uses: 'stCarolas/setup-maven@v5',
                                    with: { 'maven-version': '3.9.9' },
                                },
                                installWasmBindgen(),
                                {
                                    name: 'Install clang for the WASM SQLite',
                                    run: 'sudo apt-get update && sudo apt-get install -y clang llvm',
                                },
                                // Caches each compiled crate in the Actions cache; unlike a
                                // `target/` cache it needs no checkout, so it can run here.
                                { uses: 'mozilla-actions/sccache-action@v0.0.9' },
                            ],
                            // Setups that cache against a lockfile run after the checkout, so the
                            // file is there to hash.
                            afterCheckout: [
                                {
                                    uses: 'actions/setup-go@v7',
                                    with: {
                                        'go-version': '1.25.x',
                                        'cache-dependency-path': 'packages/go/go.sum\nexamples/go/go.sum',
                                    },
                                },
                                {
                                    uses: 'actions/setup-java@v6',
                                    with: {
                                        distribution: 'temurin',
                                        'java-version': '25',
                                        cache: 'maven',
                                        'cache-dependency-path': 'packages/java/pom.xml',
                                    },
                                },
                                {
                                    uses: 'actions/setup-python@v7',
                                    with: {
                                        'python-version': '3.13',
                                        cache: 'pip',
                                        'cache-dependency-path': 'packages/python/pyproject.toml',
                                    },
                                },
                                nugetCache(),
                                cargoRegistryCache(),
                            ],
                            after: [
                                { run: 'dotnet tool restore' },
                                {
                                    name: 'Install the Python SDK dependencies',
                                    run: 'python -m pip install pydantic urllib3 python-dateutil typing-extensions',
                                },
                                // One step per script; the umbrella scripts (test:all,
                                // check:all) are for local runs.
                                { name: 'Typecheck', run: 'yarn typecheck' },
                                { name: 'Lint', run: 'yarn lint' },
                                { name: 'Test the TypeScript packages', run: 'yarn test' },
                                { name: 'Test the Rust workspace', run: 'yarn test:rust' },
                                { name: 'Build the native library', run: 'yarn build:native' },
                                { name: 'Test the C# native bindings', run: 'yarn test:csharp' },
                                { name: 'Test the C# SDK', run: 'yarn test:sdk' },
                                { name: 'Test the C++ SDK', run: 'yarn test:cpp' },
                                { name: 'Test the Python SDK', run: 'yarn test:python' },
                                { name: 'Test the Go SDK', run: 'yarn test:go' },
                                { name: 'Test the Java SDK', run: 'yarn test:java' },
                                { name: 'Test the WASM SDK', run: 'yarn test:wasm' },
                            ],
                        },
                    },
                    dependabot: {
                        ecosystems: ['github-actions', 'npm', 'cargo'],
                        groups: {
                            'version-updates': {
                                'applies-to': 'version-updates',
                                patterns: ['*'],
                            },
                        },
                        security: {
                            vulnerabilities: { severity: 'all' },
                            pr: { strategy: 'grouped' },
                            workflow: true,
                        },
                    },
                    custom: {
                        sdk: {
                            provider: 'github',
                            filename: 'sdk.yml',
                            workflow: sdkWorkflow(),
                        },
                    },
                },
            },
        }),
    ],
    fmt: viteFmt({
        vscode,
        oxc: {
            tabWidth: 4,
            ignorePatterns: [
                ...DEFAULT_FMT_IGNORE_PATTERNS,
                '**/vite.config.ts',
                '**/.generated/**',
                '**/generated/**',
                'packages/js/src/generated/**',
                '**/conformance/golden/**',
                '**/extensions/**',
                'packages/*/src/build/**',
                'packages/wasm/wasm/**',
                '**/.vitepress/cache/**',
                'docs/examples/**',
                '*.json',
                'docs/*/*.json',
                '**/tsconfig*.json',
                '**/CHANGELOG.md',
                'commitlint.config.mjs',
            ],
        },
    }),
    lint: viteLint({
        vscode,
        oxc: {
            // Build output only; generated SDK sources are linted.
            ignorePatterns: [
                ...DEFAULT_LINT_IGNORE_PATTERNS,
                'packages/wasm/wasm/**',
                '**/.vitepress/cache/**',
            ],
            rules: {
                eqeqeq: 'allow',
            },
        },
    }),
    resolve: { tsconfigPaths: true },
});


/** wasm-bindgen as a prebuilt binary (`cargo install` would compile it on every run). */
function installWasmBindgen() {
    return {
        name: 'Install wasm-bindgen',
        uses: 'taiki-e/install-action@v2',
        with: { tool: 'wasm-bindgen@0.2.129' },
    };
}

/**
 * The Cargo registry and `target/` of a matrix job, restored after checkout (which
 * would wipe it) and pruned of stale artifacts before it is saved.
 */
function rustCache() {
    return {
        name: 'Cache Rust build',
        uses: 'Swatinem/rust-cache@v2',
        with: { key: '${{ matrix.name }}', 'cache-on-failure': true },
    };
}

/**
 * The NuGet package folder. It lives outside the checkout, so it may be restored
 * before it; each run saves a new entry and restores the newest.
 */
function nugetCache() {
    return {
        name: 'Cache NuGet packages',
        uses: 'actions/cache@v5',
        with: {
            path: '~/.nuget/packages',
            key: "nuget-${{ runner.os }}-${{ hashFiles('packages/csharp/**/*.csproj', 'examples/csharp/**/*.csproj') }}",
            'restore-keys': 'nuget-${{ runner.os }}-',
        },
    };
}

/** The crates downloaded from crates.io; sccache already keeps the compiled ones. */
function cargoRegistryCache() {
    return {
        name: 'Cache Cargo registry',
        uses: 'actions/cache@v5',
        with: {
            path: '~/.cargo/registry/index\n~/.cargo/registry/cache\n~/.cargo/git/db',
            key: "cargo-registry-${{ runner.os }}-${{ hashFiles('Cargo.lock', 'examples/rust/Cargo.lock') }}",
            'restore-keys': 'cargo-registry-${{ runner.os }}-',
        },
    };
}

function quoteShellArgument(value: string): string {
    return `"${value.replaceAll('"', '\\"')}"`;
}

function changelogWorkflow(): CiChangelogConfig {
    return {
        branches: { dev: 'dev' },
        release: { group: true },
        jobs: {
            'generate-changelog': {
                'runs-on': 'ubuntu-latest',
                if: "!startsWith(github.event.head_commit.message, 'chore: version packages ') && !startsWith(github.event.head_commit.message, 'release: ')",
                env: { GITHUB_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                steps: [
                    {
                        name: 'Checkout',
                        uses: 'actions/checkout@v7',
                        with: {
                            'fetch-depth': 0,
                            token: '${{ secrets.GITHUB_TOKEN }}',
                        },
                    },
                    {
                        name: 'Setup Vite+',
                        uses: 'voidzero-dev/setup-vp@v1.23.1',
                        with: { 'node-version': '22', cache: true },
                    },
                    {
                        name: 'Generate changelog + bump versions',
                        env: { GITHUB_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                        run: `set -euo pipefail
after="\${{ github.event.after }}"; [ -n "$after" ] || after="HEAD"
boundary="\$(git log --format=%H --grep='^chore: version packages ' -1 || true)"
if [ -n "$boundary" ]; then range="$boundary..$after"; else range="$after"; fi
yarn dbx changelog --range "$range"`,
                    },
                    {
                        name: 'Commit + push changelog updates',
                        env: { GITHUB_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                        run: `set -euo pipefail
if [ -z "$(git status --porcelain)" ]; then echo "No changelog changes."; exit 0; fi
git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -A
git commit -m "chore: version packages (\$(node -p "require('./package.json').version"))"
git push origin dev`,
                    },
                ],
            },
        },
    };
}

/**
 * Cross-built SDK targets. The 32-bit targets also package the native SDKs;
 * the remaining arm64/macOS targets only build the Node-API native library so every
 * supported target has a `libs/native/` artifact. `clean` adds `--clean` (the
 * release build starts from an empty `dist/sdk`).
 */
function crossSdkMatrix(clean: boolean, release = false): Record<string, string>[] {
    const components = 'native,dotnet,java,python,go,cpp,js';
    const script = release ? 'sdk:build:release' : 'sdk:build';
    const suffix = clean ? ' --clean' : '';
    const build = (target: string) =>
        `yarn ${script} --target ${target} --components ${components}${suffix}`;
    const addonOnly = (target: string) =>
        `yarn ${script} --target ${target} --components js${suffix}`;
    return [
        {
            name: 'windows-x86',
            os: 'windows-latest',
            platform: 'windows',
            'rust-targets': 'i686-pc-windows-msvc',
            'node-arch': 'ia32',
            apt: '',
            build: build('windows-x86'),
            test: '',
        },
        {
            name: 'linux-x86',
            os: 'ubuntu-latest',
            platform: 'linux',
            'rust-targets': 'i686-unknown-linux-gnu',
            apt: 'gcc-multilib g++-multilib',
            build: build('linux-x86'),
            test: '',
        },
        {
            name: 'linux-arm',
            os: 'ubuntu-latest',
            platform: 'linux',
            'rust-targets': 'armv7-unknown-linux-gnueabihf',
            apt: 'gcc-arm-linux-gnueabihf g++-arm-linux-gnueabihf',
            build: build('linux-arm'),
            test: '',
        },
        {
            name: 'windows-arm64',
            os: 'windows-latest',
            platform: 'windows',
            'rust-targets': 'aarch64-pc-windows-msvc',
            'node-arch': 'arm64',
            apt: '',
            build: addonOnly('windows-arm64'),
            test: '',
        },
        {
            name: 'linux-arm64',
            os: 'ubuntu-latest',
            platform: 'linux',
            'rust-targets': 'aarch64-unknown-linux-gnu',
            apt: 'gcc-aarch64-linux-gnu g++-aarch64-linux-gnu',
            build: addonOnly('linux-arm64'),
            test: '',
        },
        {
            name: 'macos-x64',
            os: 'macos-latest',
            platform: 'macos',
            'rust-targets': 'x86_64-apple-darwin',
            apt: '',
            build: addonOnly('macos-x64'),
            test: '',
        },
        {
            name: 'macos-arm64',
            os: 'macos-latest',
            platform: 'macos',
            'rust-targets': 'aarch64-apple-darwin',
            apt: '',
            build: addonOnly('macos-arm64'),
            test: '',
        },
    ];
}

/** Cross linker and C compilers for the ARM Linux targets (unused by the others). */
function crossBuildEnv(): Record<string, string> {
    return {
        CARGO_TARGET_ARMV7_UNKNOWN_LINUX_GNUEABIHF_LINKER: 'arm-linux-gnueabihf-gcc',
        CC_armv7_unknown_linux_gnueabihf: 'arm-linux-gnueabihf-gcc',
        CXX_armv7_unknown_linux_gnueabihf: 'arm-linux-gnueabihf-g++',
        CARGO_TARGET_AARCH64_UNKNOWN_LINUX_GNU_LINKER: 'aarch64-linux-gnu-gcc',
        CC_aarch64_unknown_linux_gnu: 'aarch64-linux-gnu-gcc',
        CXX_aarch64_unknown_linux_gnu: 'aarch64-linux-gnu-g++',
    };
}

function releaseWorkflow(): GitHubWorkflowSetting {
    return {
        provider: 'github',
        workflow: {
            name: 'Release',
            // Manual only for now: pushes to `main` release nothing until this is
            // switched back to `push: { branches: ['main'] }`.
            on: {
                workflow_dispatch: {},
            },
            permissions: { contents: 'write' },
            concurrency: { group: 'release', 'cancel-in-progress': false },
            jobs: {
                'build-sdks': {
                    'runs-on': '${{ matrix.os }}',
                    strategy: {
                        'fail-fast': false,
                        matrix: {
                            include: [
                                {
                                    name: 'windows',
                                    os: 'windows-latest',
                                    platform: 'windows',
                                    'rust-targets': '',
                                    build: 'yarn sdk:build:release --platform windows --components native,dotnet,java,python,go,rust,cpp,js --clean',
                                    test: 'yarn sdk:test',
                                },
                                {
                                    name: 'linux',
                                    os: 'ubuntu-latest',
                                    platform: 'linux',
                                    'rust-targets': '',
                                    build: 'yarn sdk:build:release --platform linux --components native,dotnet,java,python,go,rust,cpp,js --clean',
                                    test: 'yarn sdk:test',
                                },
                                {
                                    name: 'macos',
                                    os: 'macos-latest',
                                    platform: 'macos',
                                    'rust-targets': '',
                                    build: 'yarn sdk:build:release --platform macos --components native,dotnet,java,python,go,rust,cpp,js --clean',
                                    test: 'yarn sdk:test',
                                },
                                {
                                    name: 'wasm',
                                    os: 'ubuntu-latest',
                                    platform: 'wasm',
                                    'rust-targets': 'wasm32-unknown-unknown',
                                    // clang and llvm-ar compile SQLite for wasm32 (osb-sqlite).
                                    apt: 'clang llvm',
                                    build: 'yarn sdk:build:release --target wasm32-unknown-unknown --components wasm,js --clean',
                                    test: 'yarn sdk:test --target wasm32-unknown-unknown',
                                },
                                ...crossSdkMatrix(true, true),
                            ],
                        },
                    },
                    steps: [
                        {
                            name: 'Checkout',
                            uses: 'actions/checkout@v7',
                            with: { 'fetch-depth': 0 },
                        },
                        {
                            name: 'Setup Vite+',
                            uses: 'voidzero-dev/setup-vp@v1.23.1',
                            with: { 'node-version': '22', cache: true },
                        },
                        { name: 'Install JavaScript dependencies', run: 'yarn install --immutable' },
                        {
                            name: 'Install Node headers for target architecture',
                            if: "matrix.node-arch == 'ia32' || matrix.node-arch == 'arm64'",
                            run: 'npx --yes node-gyp@latest install --arch ${{ matrix.node-arch }}',
                        },
                        {
                            name: 'Install Rust toolchain',
                            if: "matrix.platform != 'wasm'",
                            uses: 'dtolnay/rust-toolchain@stable',
                            with: { components: 'rustfmt, clippy', targets: '${{ matrix.rust-targets }}' },
                        },
                        {
                            name: 'Install cross compilers',
                            if: "matrix.apt != ''",
                            run: 'sudo apt-get update && sudo apt-get install -y ${{ matrix.apt }}',
                        },
                        {
                            name: 'Install Rust nightly for the WASM build',
                            if: "matrix.platform == 'wasm'",
                            uses: 'dtolnay/rust-toolchain@nightly',
                            with: { components: 'rust-src', targets: '${{ matrix.rust-targets }}' },
                        },
                        {
                            name: 'Install Rust wasm toolchain',
                            if: "matrix.platform == 'wasm'",
                            uses: 'dtolnay/rust-toolchain@stable',
                            with: { targets: '${{ matrix.rust-targets }}' },
                        },
                        {
                            name: 'Install wasm-bindgen',
                            if: "matrix.platform == 'wasm'",
                            ...installWasmBindgen(),
                        },
                        {
                            name: 'Setup .NET',
                            if: "matrix.platform != 'wasm'",
                            uses: 'actions/setup-dotnet@v6',
                            with: { 'dotnet-version': '8.0.x\n10.0.x' },
                        },
                        {
                            name: 'Setup Java',
                            if: "matrix.platform != 'wasm'",
                            uses: 'actions/setup-java@v6',
                            with: {
                                distribution: 'temurin',
                                'java-version': '25',
                                cache: 'maven',
                                'cache-dependency-path': 'packages/java/pom.xml',
                            },
                        },
                        {
                            name: 'Setup Maven',
                            if: "matrix.platform != 'wasm'",
                            uses: 'stCarolas/setup-maven@v5',
                            with: { 'maven-version': '3.9.9' },
                        },
                        {
                            name: 'Setup Python',
                            if: "matrix.platform != 'wasm'",
                            uses: 'actions/setup-python@v7',
                            with: {
                                'python-version': '3.13',
                                cache: 'pip',
                                'cache-dependency-path': 'packages/python/pyproject.toml',
                            },
                        },
                        {
                            name: 'Install Python dependencies',
                            if: "matrix.platform != 'wasm'",
                            run: 'python -m pip install --upgrade pip pydantic urllib3 python-dateutil typing-extensions build setuptools wheel',
                        },
                        {
                            name: 'Setup Go',
                            if: "matrix.platform != 'wasm'",
                            uses: 'actions/setup-go@v7',
                            with: {
                                'go-version': '1.25.x',
                                'cache-dependency-path': 'packages/go/go.sum\nexamples/go/go.sum',
                            },
                        },
                        rustCache(),
                        { ...nugetCache(), if: "matrix.platform != 'wasm'" },
                        { name: 'Build SDK artifacts', run: '${{ matrix.build }}', env: crossBuildEnv() },
                        {
                            name: 'Upload built SDK artifacts',
                            uses: 'actions/upload-artifact@v7',
                            with: {
                                name: 'sdk-${{ matrix.name }}',
                                path: 'dist/sdk',
                                'if-no-files-found': 'error',
                            },
                        },
                        {
                            name: 'Test SDK examples against built artifacts',
                            if: "matrix.test != ''",
                            run: '${{ matrix.test }}',
                        },
                    ],
                },
                'publish-sdks': {
                    needs: ['build-sdks'],
                    'runs-on': 'ubuntu-latest',
                    permissions: {
                        contents: 'write',
                        packages: 'write',
                        'id-token': 'write',
                    },
                    env: {
                        GITHUB_TOKEN: '${{ secrets.GITHUB_TOKEN }}',
                        GH_TOKEN: '${{ secrets.GITHUB_TOKEN }}',
                        MAVEN_CENTRAL_USERNAME: '${{ secrets.MAVEN_CENTRAL_USERNAME }}',
                        MAVEN_CENTRAL_PASSWORD: '${{ secrets.MAVEN_CENTRAL_PASSWORD }}',
                        MAVEN_GPG_PRIVATE_KEY: '${{ secrets.MAVEN_GPG_PRIVATE_KEY }}',
                        MAVEN_GPG_PASSPHRASE: '${{ secrets.MAVEN_GPG_PASSPHRASE }}',
                    },
                    steps: [
                        {
                            name: 'Checkout',
                            uses: 'actions/checkout@v7',
                            with: {
                                ref: 'main',
                                'fetch-depth': 0,
                                token: '${{ secrets.GITHUB_TOKEN }}',
                            },
                        },
                        {
                            name: 'Setup Node',
                            uses: 'actions/setup-node@v7',
                            with: {
                                'node-version': '22',
                                'registry-url': 'https://registry.npmjs.org',
                                'package-manager-cache': false,
                            },
                        },
                        {
                            name: 'Enable Corepack',
                            run: 'corepack enable\ncorepack prepare yarn@4.17.1 --activate',
                        },
                        { name: 'Install JavaScript dependencies', run: 'yarn install --immutable' },
                        {
                            name: 'Upgrade npm for trusted publishing',
                            run: 'npm install -g npm@^11.15.1',
                        },
                        {
                            name: 'Install Rust toolchain',
                            uses: 'dtolnay/rust-toolchain@stable',
                        },
                        {
                            name: 'Authenticate with crates.io (OIDC)',
                            id: 'crates-auth',
                            uses: 'rust-lang/crates-io-auth-action@v1',
                        },
                        {
                            name: 'Setup .NET',
                            uses: 'actions/setup-dotnet@v6',
                            with: { 'dotnet-version': '8.0.x\n10.0.x' },
                        },
                        {
                            name: 'Setup Java',
                            uses: 'actions/setup-java@v6',
                            with: {
                                distribution: 'temurin',
                                'java-version': '25',
                                cache: 'maven',
                                'cache-dependency-path': 'packages/java/pom.xml',
                            },
                        },
                        {
                            name: 'Setup Maven',
                            uses: 'stCarolas/setup-maven@v5',
                            with: { 'maven-version': '3.9.9' },
                        },
                        {
                            name: 'Setup Python',
                            uses: 'actions/setup-python@v7',
                            with: {
                                'python-version': '3.13',
                                cache: 'pip',
                                'cache-dependency-path': 'packages/python/pyproject.toml',
                            },
                        },
                        {
                            name: 'Install Python build dependencies',
                            run: 'python -m pip install --upgrade pip build setuptools wheel',
                        },
                        {
                            name: 'Download built SDK artifacts',
                            uses: 'actions/download-artifact@v8',
                            with: {
                                pattern: 'sdk-*',
                                path: 'dist/sdk',
                                'merge-multiple': true,
                            },
                        },
                        {
                            name: 'Collect native library release assets',
                            run: `set -euo pipefail
mkdir -p libs/native
find dist/sdk -type f -path '*/native-addon/osb_native-*' -exec cp -f {} libs/native/ \\;
ls -la libs/native`,
                        },
                        {
                            name: 'Extract release notes',
                            env: { GH_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                            run: `set -euo pipefail
version="$(node -p "require('./package.json').version")"
notes="$(yarn dbx changelog --release-body "$version")"
[ -n "$notes" ] || notes="Release v$version"
printf '%s\\n' "$notes" > RELEASE_NOTES.md`,
                        },
                        {
                            name: 'Create GitHub tag and release',
                            env: { GH_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                            run: `set -euo pipefail
version="$(node -p "require('./package.json').version")"
tag="v$version"
if gh release view "$tag" >/dev/null 2>&1; then
  echo "GitHub Release $tag already exists; skipping tag/release creation."
  exit 0
fi
args=(--title "$tag" --notes-file RELEASE_NOTES.md)
if [[ "$version" == *-* ]]; then
  args+=(--prerelease)
fi
if ! git rev-parse "$tag" >/dev/null 2>&1; then
  git tag "$tag"
fi
git push origin "$tag" || true
gh release create "$tag" "\${args[@]}"`,
                        },
                        {
                            name: 'Upload native libraries to GitHub release',
                            env: { GH_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                            run: `set -euo pipefail
version="$(node -p "require('./package.json').version")"
tag="v$version"
shopt -s nullglob
assets=(libs/native/*)
if [ \${#assets[@]} -eq 0 ]; then
  echo "No native libraries to upload."
  exit 0
fi
gh release upload "$tag" "\${assets[@]}" --clobber`,
                        },
                        {
                            name: 'Configure Maven Central credentials',
                            env: {
                                MAVEN_CENTRAL_USERNAME: '${{ secrets.MAVEN_CENTRAL_USERNAME }}',
                                MAVEN_CENTRAL_PASSWORD: '${{ secrets.MAVEN_CENTRAL_PASSWORD }}',
                            },
                            run: `mkdir -p ~/.m2
cat > ~/.m2/settings.xml <<EOF
<settings>
  <servers>
    <server>
      <id>central</id>
      <username>\${MAVEN_CENTRAL_USERNAME}</username>
      <password>\${MAVEN_CENTRAL_PASSWORD}</password>
    </server>
  </servers>
</settings>
EOF`,
                        },
                        {
                            name: 'Import Maven signing key',
                            env: {
                                MAVEN_GPG_PRIVATE_KEY: '${{ secrets.MAVEN_GPG_PRIVATE_KEY }}',
                            },
                            run: 'if [ -n "$MAVEN_GPG_PRIVATE_KEY" ]; then printf "%s" "$MAVEN_GPG_PRIVATE_KEY" | gpg --batch --import; fi',
                        },
                        {
                            name: 'Authenticate with NuGet (OIDC)',
                            id: 'nuget-login',
                            uses: 'NuGet/login@v1',
                            with: { user: '${{ vars.NUGET_USER }}' },
                        },
                        {
                            name: 'Publish SDKs',
                            run: 'yarn sdk:publish',
                            env: {
                                NUGET_API_KEY: '${{ steps.nuget-login.outputs.NUGET_API_KEY }}',
                                CARGO_REGISTRY_TOKEN: '${{ steps.crates-auth.outputs.token }}',
                            },
                        },
                        {
                            name: 'Publish Python package to PyPI',
                            if: "hashFiles('artifacts/release/python/wheels/*.whl') != ''",
                            uses: 'pypa/gh-action-pypi-publish@release/v1',
                            with: {
                                'packages-dir': 'artifacts/release/python/wheels',
                                'skip-existing': true,
                            },
                        },
                        {
                            name: 'Tag Python release',
                            if: "hashFiles('artifacts/release/python/version.txt') != ''",
                            run: `set -euo pipefail
version="$(cat artifacts/release/python/version.txt)"
tag="python-v$version"
if git tag --list "$tag" | grep -q .; then exit 0; fi
git tag "$tag"
git push origin "$tag"`,
                        },
                    ],
                },
            },
        },
    };
}

function sdkWorkflow(): GitHubWorkflowSetting['workflow'] {
    const nativeSdkComponents = 'native,dotnet,java,python,go,rust,cpp,js';
    const sdkNativeBuild = `yarn sdk:build --platform`;
    return {
        name: 'SDK cross-platform build',
        on: {
            push: { branches: ['dev'] },
            pull_request: {
                branches: ['release/**', 'feat/**', 'feature/**', 'fix/**', 'chore/**'],
            },
            workflow_dispatch: {},
        },
        permissions: { contents: 'read' },
        jobs: {
            sdk: {
                'runs-on': '${{ matrix.os }}',
                strategy: {
                    'fail-fast': false,
                    matrix: {
                        include: [
                            {
                                name: 'windows',
                                os: 'windows-latest',
                                platform: 'windows',
                                'rust-targets': '',
                                build: `${sdkNativeBuild} windows --components ${nativeSdkComponents}`,
                                test: 'yarn sdk:test',
                            },
                            {
                                name: 'linux',
                                os: 'ubuntu-latest',
                                platform: 'linux',
                                'rust-targets': '',
                                build: `${sdkNativeBuild} linux --components ${nativeSdkComponents}`,
                                test: 'yarn sdk:test',
                            },
                            {
                                name: 'macos',
                                os: 'macos-latest',
                                platform: 'macos',
                                'rust-targets': '',
                                build: `${sdkNativeBuild} macos --components ${nativeSdkComponents}`,
                                test: 'yarn sdk:test',
                            },
                            {
                                name: 'wasm',
                                os: 'ubuntu-latest',
                                platform: 'wasm',
                                'rust-targets': 'wasm32-unknown-unknown',
                                // clang and llvm-ar compile SQLite for wasm32 (osb-sqlite).
                                apt: 'clang llvm',
                                build: 'yarn sdk:build --target wasm32-unknown-unknown --components wasm,js',
                                test: 'yarn sdk:test --target wasm32-unknown-unknown',
                            },
                            ...crossSdkMatrix(false),
                        ],
                    },
                },
                steps: [
                    {
                        name: 'Checkout',
                        uses: 'actions/checkout@v7',
                        with: { 'fetch-depth': 0 },
                    },
                    {
                        name: 'Setup Vite+',
                        uses: 'voidzero-dev/setup-vp@v1.23.1',
                        with: { 'node-version': '22', cache: true },
                    },
                    {
                        name: 'Install JavaScript dependencies',
                        run: 'yarn install --immutable',
                    },
                    {
                        name: 'Install Node headers for target architecture',
                        if: "matrix.node-arch == 'ia32' || matrix.node-arch == 'arm64'",
                        run: 'npx --yes node-gyp@latest install --arch ${{ matrix.node-arch }}',
                    },
                    {
                        name: 'Install Rust toolchain',
                        if: "matrix.platform != 'wasm'",
                        uses: 'dtolnay/rust-toolchain@stable',
                        with: { components: 'rustfmt, clippy', targets: '${{ matrix.rust-targets }}' },
                    },
                    {
                        name: 'Install cross compilers',
                        if: "matrix.apt != ''",
                        run: 'sudo apt-get update && sudo apt-get install -y ${{ matrix.apt }}',
                    },
                    {
                        name: 'Install Rust nightly for the WASM build',
                        if: "matrix.platform == 'wasm'",
                        uses: 'dtolnay/rust-toolchain@nightly',
                        with: { components: 'rust-src', targets: '${{ matrix.rust-targets }}' },
                    },
                    {
                        name: 'Install Rust wasm toolchain',
                        if: "matrix.platform == 'wasm'",
                        uses: 'dtolnay/rust-toolchain@stable',
                        with: { targets: '${{ matrix.rust-targets }}' },
                    },
                    {
                        name: 'Install wasm-bindgen',
                        if: "matrix.platform == 'wasm'",
                        ...installWasmBindgen(),
                    },
                    {
                        name: 'Setup .NET',
                        if: "matrix.platform != 'wasm'",
                        uses: 'actions/setup-dotnet@v6',
                        with: { 'dotnet-version': '8.0.x\n10.0.x' },
                    },
                    {
                        name: 'Setup Java',
                        if: "matrix.platform != 'wasm'",
                        uses: 'actions/setup-java@v6',
                        with: {
                                distribution: 'temurin',
                                'java-version': '25',
                                cache: 'maven',
                                'cache-dependency-path': 'packages/java/pom.xml',
                            },
                    },
                    {
                        name: 'Setup Maven',
                        if: "matrix.platform != 'wasm'",
                        uses: 'stCarolas/setup-maven@v5',
                        with: { 'maven-version': '3.9.9' },
                    },
                    {
                        name: 'Setup Python',
                        if: "matrix.platform != 'wasm'",
                        uses: 'actions/setup-python@v7',
                        with: {
                                'python-version': '3.13',
                                cache: 'pip',
                                'cache-dependency-path': 'packages/python/pyproject.toml',
                            },
                    },
                    {
                        name: 'Install Python dependencies',
                        if: "matrix.platform != 'wasm'",
                        run: 'python -m pip install --upgrade pip pydantic urllib3 python-dateutil typing-extensions build setuptools wheel',
                    },
                    {
                        name: 'Setup Go',
                        if: "matrix.platform != 'wasm'",
                        uses: 'actions/setup-go@v7',
                        with: {
                                'go-version': '1.25.x',
                                'cache-dependency-path': 'packages/go/go.sum\nexamples/go/go.sum',
                            },
                    },
                    rustCache(),
                    { ...nugetCache(), if: "matrix.platform != 'wasm'" },
                    {
                        name: 'Build SDK artifacts',
                        run: '${{ matrix.build }}',
                        env: crossBuildEnv(),
                    },
                    {
                        name: 'Upload built SDK artifacts',
                        uses: 'actions/upload-artifact@v7',
                        with: {
                            name: 'sdk-${{ matrix.name }}',
                            path: 'dist/sdk',
                            'if-no-files-found': 'error',
                        },
                    },
                    {
                        name: 'Test SDK examples against built artifacts',
                        if: "matrix.test != ''",
                        run: '${{ matrix.test }}',
                    },
                ],
            },
        },
    };
}
