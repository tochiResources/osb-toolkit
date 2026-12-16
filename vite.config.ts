import { spawnSync } from 'node:child_process';

import { DEFAULT_FMT_IGNORE_PATTERNS } from '@deltabox/toolchain';
import type { GitHubWorkflowSetting } from '@deltabox/toolchain';
import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

const vscode = {
  exclude: ['*.formatOnSave', '*.formatOnSaveMode', '*.fixAll', '*.format'],
};

function quoteShellArgument(value: string): string {
    return `"${value.replaceAll('"', '\\"')}"`;
}

const changelogWorkflow: GitHubWorkflowSetting = {
    provider: 'github',
    workflow: {
        name: 'Changelog',
        on: {
            push: { branches: ['dev'] },
        },
        permissions: { contents: 'write' },
        concurrency: { group: 'changelog-dev', 'cancel-in-progress': false },
        jobs: {
            'generate-changelog': {
                'runs-on': 'ubuntu-latest',
                if: "!startsWith(github.event.head_commit.message, 'chore: version packages ') && !startsWith(github.event.head_commit.message, 'release: ')",
                env: { GITHUB_TOKEN: '${{ secrets.GITHUB_TOKEN }}' },
                steps: [
                    {
                        name: 'Checkout',
                        uses: 'actions/checkout@v5',
                        with: {
                            'fetch-depth': 0,
                            token: '${{ secrets.GITHUB_TOKEN }}',
                        },
                    },
                    {
                        name: 'Setup Vite+',
                        uses: 'voidzero-dev/setup-vp@v1.22.0',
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
    },
};

const nativeSdkComponents = 'native,dotnet,java,python,go,rust,cpp';
const sdkNativeBuild = `yarn sdk:build --platform`;
const sdkWorkflow: GitHubWorkflowSetting['workflow'] = {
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
              build: 'yarn sdk:build --target wasm32-unknown-unknown --components wasm,js',
              test: 'yarn sdk:test --target wasm32-unknown-unknown',
            },
          ],
        },
      },
      steps: [
        {
          name: 'Checkout',
          uses: 'actions/checkout@v5',
          with: { 'fetch-depth': 0 },
        },
        {
          name: 'Setup Vite+',
          uses: 'voidzero-dev/setup-vp@v1.22.0',
          with: { 'node-version': '22', cache: true },
        },
        {
          name: 'Install JavaScript dependencies',
          run: 'yarn install --immutable',
        },
        {
          name: 'Install Rust toolchain',
          if: "matrix.platform != 'wasm'",
          uses: 'dtolnay/rust-toolchain@stable',
          with: { components: 'rustfmt, clippy' },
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
          run: 'cargo install wasm-bindgen-cli --version 0.2.129 --locked',
        },
        {
          name: 'Setup .NET',
          if: "matrix.platform != 'wasm'",
          uses: 'actions/setup-dotnet@v4',
          with: { 'dotnet-version': '10.0.x' },
        },
        {
          name: 'Setup Java',
          if: "matrix.platform != 'wasm'",
          uses: 'actions/setup-java@v4',
          with: { distribution: 'temurin', 'java-version': '25' },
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
          uses: 'actions/setup-python@v5',
          with: { 'python-version': '3.13' },
        },
        {
          name: 'Install Python dependencies',
          if: "matrix.platform != 'wasm'",
          run: 'python -m pip install --upgrade pip pydantic urllib3 python-dateutil typing-extensions build setuptools wheel',
        },
        {
          name: 'Setup Go',
          if: "matrix.platform != 'wasm'",
          uses: 'actions/setup-go@v5',
          with: { 'go-version': '1.25.x' },
        },
        {
          name: 'Build SDK artifacts',
          run: '${{ matrix.build }}',
        },
        {
          name: 'Upload built SDK artifacts',
          uses: 'actions/upload-artifact@v4',
          with: {
            name: 'sdk-${{ matrix.name }}',
            path: 'dist/sdk',
            'if-no-files-found': 'error',
          },
        },
        {
          name: 'Test SDK examples against built artifacts',
          run: '${{ matrix.test }}',
        },
      ],
    },
  },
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
          homepage: 'https://osb-toolkit.tochi.moe',
          repo: 'https://github.com/tochiResources/osb-toolkit',
          nodeVersion: '22',
          packageManager: 'yarn',
          packageManagerVersion: '4.17.1',
        },
        fmt: {
          vscode,
          oxc: {
            ignorePatterns: [
              ...DEFAULT_FMT_IGNORE_PATTERNS,
              '**/vite.config.ts',
              'docs/reference/api/**',
              '**/.generated/**',
              '**/generated/**',
              'packages/js/src/generated/**',
              '**/conformance/golden/**',
              '**/extensions/**',
              'packages/*/src/build/**',
              'packages/wasm/wasm/**',
              '**/.vitepress/cache/**',
              '*.json',
              'docs/*/*.json',
              '**/tsconfig*.json',
              '**/CHANGELOG.md',
              'commitlint.config.mjs',
            ],
          },
        },
        lint: {
            vscode,
            oxc: {
                rules: {
                    eqeqeq: 'allow',
                }
            }
        },
        tsconfig: {
          indent: 4,
        },
        changelog: {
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
          changelog: changelogWorkflow,
          ci: {
            pushBranches: ['dev'],
            steps: {
              before: [
                {
                  uses: 'dtolnay/rust-toolchain@stable',
                  with: {
                    components: 'rustfmt, clippy',
                    targets: 'wasm32-unknown-unknown',
                  },
                },
                {
                  uses: 'actions/setup-dotnet@v4',
                  with: { 'dotnet-version': '10.0.x' },
                },
                {
                  run: 'cargo install wasm-bindgen-cli --version 0.2.129 --locked',
                },
              ],
              after: [
                { run: 'dotnet tool restore' },
                { run: 'yarn typecheck' },
                { run: 'yarn lint' },
                { run: 'yarn test' },
                { run: 'yarn clean:rust:if-large' },
                { run: 'tsx scripts/cargo.ts test --workspace' },
                { run: 'yarn build:native' },
                { run: 'yarn test:csharp' },
                { run: 'yarn test:cpp' },
                { run: 'yarn test:python' },
                { run: 'yarn test:wasm' },
              ],
            },
          },
          sync: { pushBranches: ['dev'] },
          custom: {
            sdk: {
              provider: 'github',
              filename: 'sdk.yml',
              workflow: sdkWorkflow,
            },
          },
        },
      },
    }),
  ],
  resolve: { tsconfigPaths: true },
});
