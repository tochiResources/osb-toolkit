import { execFileSync } from 'node:child_process';
import {
  cpSync,
  existsSync,
  mkdirSync,
  mkdtempSync,
  readFileSync,
  rmSync,
  writeFileSync,
} from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

const packageDir = fileURLToPath(new URL('../..', import.meta.url));

function targetId(): string {
  const os =
    process.platform === 'win32' ? 'windows' : process.platform === 'darwin' ? 'macos' : 'linux';
  const arch =
    process.arch === 'x64'
      ? 'x64'
      : process.arch === 'ia32'
        ? 'x86'
        : process.arch === 'arm64'
          ? 'arm64'
          : 'arm';
  return `${os}-${arch}`;
}

function extension(): string {
  return process.platform === 'win32' ? 'dll' : process.platform === 'darwin' ? 'dylib' : 'so';
}

describe('@tochii/osb-sdk-js postinstall', () => {
  it('installs and refreshes the native library from the repository libs/native directory', () => {
    const root = mkdtempSync(join(tmpdir(), 'osbtk-postinstall-'));
    const fakePackage = join(root, 'packages', 'js');
    const version = (
      JSON.parse(readFileSync(join(packageDir, 'package.json'), 'utf8')) as { version: string }
    ).version;
    const suffix = extension();
    const fileName = `osb_native_js-${version}-${targetId()}.${suffix}`;
    const libsDir = join(root, 'libs', 'native');
    const nativeDir = join(fakePackage, 'native', targetId());
    const destination = join(nativeDir, `osb_native_js.${suffix}`);
    const legacyDestination = join(nativeDir, 'osb_native_js.node');
    try {
      mkdirSync(join(fakePackage, 'scripts'), { recursive: true });
      mkdirSync(libsDir, { recursive: true });
      mkdirSync(nativeDir, { recursive: true });
      writeFileSync(join(fakePackage, 'package.json'), JSON.stringify({ version }));
      writeFileSync(legacyDestination, 'legacy node addon');
      cpSync(
        join(packageDir, 'scripts', 'postinstall.cjs'),
        join(fakePackage, 'scripts', 'postinstall.cjs')
      );
      const script = join(fakePackage, 'scripts', 'postinstall.cjs');
      writeFileSync(join(libsDir, fileName), 'first build');
      execFileSync(process.execPath, [script], { cwd: root, encoding: 'utf8' });
      expect(readFileSync(destination, 'utf8')).toBe('first build');
      expect(existsSync(legacyDestination)).toBe(false);

      // A newer local build must replace the previously installed library.
      writeFileSync(join(libsDir, fileName), 'second build');
      execFileSync(process.execPath, [script], { cwd: root, encoding: 'utf8' });
      expect(readFileSync(destination, 'utf8')).toBe('second build');
      expect(readFileSync(join(nativeDir, 'artifact.txt'), 'utf8').trim()).toBe(fileName);
    } finally {
      rmSync(root, { recursive: true, force: true });
    }
  });
});
