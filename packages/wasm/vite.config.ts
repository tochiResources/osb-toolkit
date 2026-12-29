import { fileURLToPath } from 'node:url';

import { baseTsdownConfig } from '@deltabox/toolchain/pack';
import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';
import type { PackUserConfig } from 'vite-plus/pack';

const sourceFile = (path: string) => fileURLToPath(new URL(path, import.meta.url));

const pack = {
  entry: {
    index: 'src/index.ts',
    async: 'src/async/index.ts',
    'async/node': 'src/async/node.ts',
    'async/browser': 'src/async/browser.ts',
    runtime: 'src/runtime/index.ts',
    node: 'src/node/index.ts',
    browser: 'src/browser/index.ts',
    types: 'src/types/index.ts',
    'types/node': 'src/types/node.ts',
    'types/browser': 'src/types/browser.ts',
    'types/runtime': 'src/types/runtime.ts',
    'types/stateless': 'src/types/stateless.ts',
  },
  platform: 'neutral',
  fixedExtension: false,
  deps: { neverBundle: [/^node:/] },
  dts: { tsconfig: 'tsconfig.build.json', sourcemap: false },
  sourcemap: false,
  target: 'es2022',
  tsconfig: 'tsconfig.build.json',
} satisfies PackUserConfig;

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
  // ESM (`import`) and CommonJS (`require`) builds of every entry point; the ESM
  // build runs first and cleans `dist/`. The ESM require host loads
  // `node:module` lazily so browser graphs never contain a static `node:` import;
  // the CJS build uses its real module `require`.
  pack: [
    {
      ...baseTsdownConfig,
      ...pack,
      format: ['esm'],
      clean: true,
      exports: false,
      alias: {
        './require-host.js': sourceFile('./src/runtime/require-host-esm.ts'),
      },
    },
    {
      ...baseTsdownConfig,
      ...pack,
      format: ['cjs'],
      clean: false,
      exports: false,
      alias: {
        './require-host.js': sourceFile('./src/runtime/require-host-cjs.ts'),
      },
    },
  ],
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
      'build:release': {
        command: 'yarn build:pkg:release',
        cache: {
          input: [{ auto: true }, '!dist/**', '!wasm/**'],
          output: ['dist/**', 'wasm/**'],
        },
      },
      test: {
        command: 'yarn build:pkg && vp test run',
        cache: { input: [{ auto: true }], output: [] },
      },
      typecheck: {
        command: 'yarn build:wasm && tsc -p tsconfig.build.json --noEmit',
        cache: { input: [{ auto: true }], output: [] },
      },
    },
  },
});
