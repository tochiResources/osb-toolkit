import { dbx } from '@deltabox/toolchain/vite';
import { defineConfig } from 'vite-plus';

export default defineConfig({
  plugins: [
    dbx({
      toolchain: {
        project: {
          type: 'project',
          name: 'osb-toolkit-docs',
          scope: '@tochii',
          nodeVersion: '22',
          packageManager: 'yarn',
          packageManagerVersion: '4.17.1',
        },
      },
    }),
  ],
  resolve: { tsconfigPaths: true },
  run: {
    tasks: {
      // Bundling the ~1,400 SDK reference pages needs more than Node's default 4 GB heap.
      build: {
        command: 'cross-env NODE_OPTIONS=--max-old-space-size=8192 vitepress build',
        cache: { input: [{ auto: true }], output: ['dist/**'] },
      },
      'build:release': {
        command: 'cross-env NODE_OPTIONS=--max-old-space-size=8192 vitepress build',
        cache: { input: [{ auto: true }], output: ['dist/**'] },
      },
      test: {
        command: 'vp test run --passWithNoTests',
        cache: { input: [{ auto: true }], output: [] },
      },
      typecheck: {
        command: 'tsc -p tsconfig.json --noEmit',
        cache: { input: [{ auto: true }], output: [] },
      },
    },
  },
});
