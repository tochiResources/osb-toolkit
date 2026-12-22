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
      build: {
        command: 'vitepress build --outDir dist',
        cache: { input: [{ auto: true }], output: ['dist/**'] },
      },
      'build:release': {
        command: 'vitepress build --outDir dist',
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
