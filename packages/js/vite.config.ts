import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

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
  pack: {
    entry: {
      index: 'src/index.ts',
      core: 'src/core/index.ts',
      node: 'src/node/index.ts',
      browser: 'src/browser/index.ts',
      compat: 'src/compat/index.ts',
    },
    format: ['esm'],
    platform: 'node',
    fixedExtension: false,
    deps: { neverBundle: [/^node:/, /^@tochii\/osb-sdk-wasm(\/|$)/] },
    dts: { tsconfig: 'tsconfig.dts.json', sourcemap: false },
    clean: true,
    sourcemap: false,
    target: 'es2022',
    tsconfig: 'tsconfig.build.json',
  },
  test: { environment: 'node', include: ['tests/**/*.test.ts'] },
  run: {
    tasks: {
      build: {
        command: 'vp pack',
        cache: { input: [{ auto: true }, '!dist/**'], output: ['dist/**'] },
      },
      test: {
        command: 'yarn workspace @tochii/osb-sdk-wasm build:pkg && vp test run',
        cache: { input: [{ auto: true }], output: [] },
      },
      typecheck: {
        command: 'tsc -p tsconfig.build.json --noEmit',
        cache: { input: [{ auto: true }], output: [] },
      },
    },
  },
});
