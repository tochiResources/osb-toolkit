import { defineConfig } from '@deltabox/toolchain';

export default defineConfig({
  toolchain: {
    project: {
      type: 'monorepo-workspace',
      name: 'osb-sdk-js',
      scope: '@tochii',
      nodeVersion: '22',
      packageManager: 'yarn',
      packageManagerVersion: '4.17.1',
    },
    vite: {
      pack: {
        entry: { index: 'src/index.ts', core: 'src/core/index.ts' },
        format: ['esm'],
        platform: 'node',
        fixedExtension: false,
        deps: { neverBundle: [/^node:/, '@tochii/osb-toolkit-native'] },
        dts: { tsconfig: 'tsconfig.dts.json', sourcemap: false },
        clean: true,
        sourcemap: false,
        target: 'es2022',
        tsconfig: 'tsconfig.build.json',
      },
      test: { environment: 'node', include: ['tests/**/*.test.ts'] },
    },
  },
});
