import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

export default defineConfig({
  plugins: [
    dbx({
      toolchain: {
        project: {
          type: 'monorepo-workspace',
          name: 'osb-toolkit-native',
          scope: '@tochii',
          nodeVersion: '22',
          packageManager: 'yarn',
          packageManagerVersion: '4.17.1',
        },
      },
    }),
  ],
  resolve: { tsconfigPaths: true },
  test: { environment: 'node', include: ['tests/**/*.test.ts'] },
  run: {
    tasks: {
      build: {
        command: 'yarn build:wasm',
        cache: { input: [{ auto: true }], output: [] },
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
