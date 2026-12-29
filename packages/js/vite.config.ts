import { baseTsdownConfig } from '@deltabox/toolchain/pack';
import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';
import type { PackUserConfig } from 'vite-plus/pack';

const pack = {
  entry: {
    index: 'src/index.ts',
    async: 'src/async/index.ts',
    'async/node': 'src/async/node.ts',
    'async/browser': 'src/async/browser.ts',
    core: 'src/core/index.ts',
    node: 'src/node/index.ts',
    browser: 'src/browser/index.ts',
    native: 'src/native/index.ts',
  },
  platform: 'neutral',
  fixedExtension: false,
  dts: { tsconfig: 'tsconfig.dts.json', sourcemap: false },
  sourcemap: false,
  target: 'es2022',
  tsconfig: 'tsconfig.build.json',
} satisfies PackUserConfig;

const neverBundle = [/^node:/, /^@tochii\/osb-sdk-wasm(\/|$)/];

export default defineConfig({
  plugins: [
    dbx({
      toolchain: {
        project: {
          type: 'monorepo-workspace',
          name: 'osb-sdk-js',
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
  // build runs first and cleans `dist/`. `@tochii/errors` is ESM-only, so the
  // CommonJS build bundles it for hosts that cannot `require` ES modules.
  pack: [
    {
      ...baseTsdownConfig,
      ...pack,
      format: ['esm'],
      clean: true,
      exports: false,
      deps: { neverBundle },
    },
    {
      ...baseTsdownConfig,
      ...pack,
      format: ['cjs'],
      clean: false,
      exports: false,
      deps: { neverBundle, alwaysBundle: [/^@tochii\/errors(\/|$)/] },
    },
  ],
  test: { environment: 'node', include: ['tests/**/*.test.ts'] },
  run: {
    tasks: {
      build: {
        command: 'vp pack',
        cache: { input: [{ auto: true }, '!dist/**'], output: ['dist/**'] },
      },
      'build:release': {
        command: 'vp pack',
        cache: { input: [{ auto: true }, '!dist/**'], output: ['dist/**'] },
      },
      test: {
        command:
          // `/native` tests load the shared osb_native library from `target/`.
          'yarn workspace @tochii/osb-sdk-wasm build:pkg && vp pack && tsx ../../scripts/ensure-native.ts && vp test run',
        cache: { input: [{ auto: true }], output: [] },
      },
      typecheck: {
        command: 'tsc -p tsconfig.build.json --noEmit',
        cache: { input: [{ auto: true }], output: [] },
      },
    },
  },
});
