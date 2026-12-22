import { execFileSync } from 'node:child_process';
import { cpSync, existsSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';

import { describe, expect, it } from 'vitest';

import { BrowserIO } from '@tochii/osb-sdk-wasm/browser';

import { resolveFilesystem, resolveIO } from '../../src/generated/bridge';
import {
  createClient,
  createStoryboard,
  Engine,
  Generator,
  IO,
  OsbOrigin,
} from '../../src/native/index';

describe('@tochii/osb-sdk-js/native', () => {
  it('uses the native FFI bridge with the native filesystem by default', async () => {
    const root = mkdtempSync(join(tmpdir(), 'osbtk-native-entry-'));
    const file = join(root, 'native.txt').replaceAll('\\', '/');
    try {
      expect(await IO.environment()).toBe('native');
      expect(resolveIO().environmentSync()).toBe('native');

      const written = await IO.writeString(file, 'through native ffi');
      expect(written.written).toBe(true);
      expect(existsSync(file)).toBe(true);
      expect(IO.readStringSync(file)).toBe('through native ffi');

      const created = createClient();
      expect(created.version()).toBe(await Engine.version());
    } finally {
      rmSync(root, { recursive: true, force: true });
      resolveFilesystem('native');
    }
  });

  it('runs storyboard runtime clients through the native runtime handle', async () => {
    const generator = new Generator();
    try {
      const layer = await generator.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      await sprite.fade(0, 1000, 0, 1);
      expect((await sprite.stateAt(500)).opacity).toBeCloseTo(0.5, 6);
    } finally {
      generator.dispose();
    }
  });

  it('keeps real filesystem IO when the native addon is unavailable', () => {
    const packageDir = fileURLToPath(new URL('../..', import.meta.url));
    const staging = mkdtempSync(join(packageDir, '.native-fallback-'));
    const root = mkdtempSync(join(tmpdir(), 'osbtk-native-fallback-'));
    const file = join(root, 'fallback.txt').replaceAll('\\', '/');
    const env = { ...process.env };
    delete env.OSBTK_NATIVE_PATH;
    delete env.OSBTK_NATIVE_ADDON;
    try {
      cpSync(join(packageDir, 'dist'), join(staging, 'dist'), {
        recursive: true,
        filter: source => !source.endsWith('.node'),
      });
      const nativeUrl = pathToFileURL(join(staging, 'dist', 'native.js')).href;
      const script = `
        const sdk = await import(${JSON.stringify(nativeUrl)});
        const file = ${JSON.stringify(file)};
        const environment = await sdk.IO.environment();
        const written = await sdk.IO.writeString(file, 'disk via fallback');
        console.log(JSON.stringify({
          environment,
          written: written.written,
          exists: sdk.IO.existsSync(file),
          content: sdk.IO.readStringSync(file),
        }));
      `;
      const output = execFileSync(process.execPath, ['--input-type=module', '--eval', script], {
        cwd: packageDir,
        env,
        encoding: 'utf8',
      });
      expect(JSON.parse(output)).toEqual({
        environment: 'node',
        written: true,
        exists: true,
        content: 'disk via fallback',
      });
      expect(existsSync(file)).toBe(true);
    } finally {
      rmSync(staging, { recursive: true, force: true });
      rmSync(root, { recursive: true, force: true });
    }
  });

  it('can switch from the native context to the browser/memory context and back', async () => {
    const root = mkdtempSync(join(tmpdir(), 'osbtk-native-switch-'));
    const diskFile = join(root, 'disk.txt').replaceAll('\\', '/');
    const client = createClient();
    try {
      expect(await IO.environment()).toBe('native');

      const browserIO = resolveFilesystem('memory');
      expect(browserIO).toBeInstanceOf(BrowserIO);
      expect(await IO.environment()).toBe('browser');

      await createStoryboard({ filesystem: 'memory' }, async () => {
        await client.io.writeString({ path: '/virtual/file.txt', content: 'memory' });
        expect(await client.io.readString({ path: '/virtual/file.txt' })).toBe('memory');
        expect(await client.io.exists({ path: diskFile })).toBe(false);
      });
      expect(existsSync(diskFile)).toBe(false);

      resolveFilesystem('native');
      expect(await IO.environment()).toBe('native');
      await client.io.writeString({ path: diskFile, content: 'disk' });
      expect(existsSync(diskFile)).toBe(true);
      expect(await client.io.readString({ path: diskFile })).toBe('disk');
    } finally {
      rmSync(root, { recursive: true, force: true });
      resolveFilesystem('native');
    }
  });
});
