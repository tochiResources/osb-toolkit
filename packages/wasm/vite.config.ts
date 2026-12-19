import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

export default defineConfig({
  plugins: [
    dbx({
      toolchain: {
        project: {
          type: 'monorepo-workspace',
          name: 'osb-sdk-wasm',
          scope: '@tochii',
          nodeVersion: '22',
          packageManager: 'yarn',
          packageManagerVersion: '4.17.1',
        },
      },
    }),
  ],
  resolve: { tsconfigPaths: true },
  pack: {
    entry: {
      index: 'src/index.ts',
      runtime: 'src/runtime/index.ts',
      node: 'src/node/index.ts',
      browser: 'src/browser/index.ts',
      compat: 'src/compat/index.ts',
      types: 'src/types/index.ts',
      'types/node': 'src/types/node.ts',
      'types/browser': 'src/types/browser.ts',
      'types/runtime': 'src/types/runtime.ts',
      'types/stateless': 'src/types/stateless.ts',
    },
    format: ['esm'],
    platform: 'neutral',
    fixedExtension: false,
    deps: { neverBundle: [/^node:/] },
    dts: { tsconfig: 'tsconfig.build.json', sourcemap: false },
    clean: true,
    sourcemap: false,
    target: 'es2022',
    tsconfig: 'tsconfig.build.json',
  },
  test: { environment: 'node', include: ['tests/**/*.test.ts'] },
  run: {
    tasks: {
      build: {
        command: 'yarn build:pkg',
        cache: {
          input: [{ auto: true }, '!dist/**', '!wasm/**'],
          output: ['dist/**', 'wasm/**'],
        },
      },
      test: {
        command: 'yarn build:wasm && vp test run',
        cache: { input: [{ auto: true }], output: [] },
      },
      typecheck: {
        command: 'yarn build:wasm && tsc -p tsconfig.build.json --noEmit',
        cache: { input: [{ auto: true }], output: [] },
      },
    },
  },
});
