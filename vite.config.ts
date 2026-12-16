import { DEFAULT_FMT_IGNORE_PATTERNS } from '@deltabox/toolchain';
import { dbx } from '@deltabox/toolchain/vite';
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
            scopes: ['docs', 'csharp', 'codegen', 'ci', 'release', 'deps'],
          },
        },
        ci: {
          changelog: {
            branches: { main: 'dev', dev: 'dev' },
            // Never publish a major from Conventional Commits: breaking
            // changes and feats bump minor, everything else bumps patch.
            // A major release needs this rule changed deliberately.
            versioning: {
              bump: {
                major: false,
                minor: [{ breaking: true }, { type: 'feat' }],
                patch: true,
              },
            },
          },
          ci: {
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
          sync: true,
        },
      },
    }),
  ],
  resolve: { tsconfigPaths: true },
});
