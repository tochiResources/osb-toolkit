import { defineConfig } from '@deltabox/toolchain';

export default defineConfig({
    toolchain: {
        project: {
            type: 'monorepo-root',
            name: 'osb-toolkit',
            scope: '@tochii',
            license: 'MIT',
            homepage: 'https://osb-toolkit.tochi.moe',
            description:
                'osu! Storyboarding Toolkit provides useful tools for storyboarding development as SDKs in C#, Java, JavaScript/TypeScript, Go, Rust, Python, and C++.',
            repo: 'https://github.com/tochiResources/osb-toolkit',
            nodeVersion: '22',
            packageManager: 'yarn',
            packageManagerVersion: '4.17.1',
        },
        fmt: {
            vscode: true,
            oxc: {
                ignorePatterns: [
                    '/vite.config.ts',
                    'docs/reference/api/**',
                    '**/node_modules/**',
                    '**/dist/**',
                    '**/.turbo/**',
                    '**/.generated/**',
                    '**/generated/**',
                    'packages/*/src/lib/**',
                    '**/conformance/golden/**',
                    '**/extensions/**',
                    'packages/*/src/build/**',
                    'packages/native/wasm/**',
                    '**/.vitepress/cache/**',
                    '**/.vitepress/dist/**',
                    '*.json',
                    'docs/*/*.json',
                    '**/tsconfig*.json',
                    '**/*.yml',
                    '**/*.yaml',
                    '**/CHANGELOG.md',
                ],
            },
        },
        lint: { vscode: true, oxc: true },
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
            },
            ci: {
                steps: {
                    before: [
                        {
                            uses: 'dtolnay/rust-toolchain@stable',
                            with: { components: 'rustfmt, clippy' },
                        },
                        {
                            uses: 'actions/setup-dotnet@v4',
                            with: { 'dotnet-version': '10.0.x' },
                        },
                    ],
                    after: [
                        { run: 'dotnet tool restore' },
                        { run: 'yarn typecheck' },
                        { run: 'yarn lint' },
                        { run: 'yarn test' },
                        { run: 'yarn clean:rust:if-large' },
                        { run: 'tsx scripts/cargo.ts test --workspace' },
                        { run: 'rustup target add wasm32-unknown-unknown' },
                        {
                            run: 'cargo install wasm-bindgen-cli --version 0.2.129 --locked',
                        },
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
});
