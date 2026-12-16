import { existsSync, mkdtempSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import { NodeIO, createNodeIO, installNodeIOHost } from '../../src/node/io.js';
describe('@tochii/osb-toolkit-native node IO', () => {
  it('installs the Node host and reports the Node environment', () => {
    expect(installNodeIOHost()).toBe('node');
    const io = createNodeIO();
    expect(io).toBeInstanceOf(NodeIO);
    expect(io.environment()).toBe('node');
  });

  it('round-trips files through the shared IO implementation', () => {
    const io = new NodeIO();
    const root = mkdtempSync(join(tmpdir(), 'osbtk-native-node-io-'));
    const file = join(root, 'a.txt');
    try {
      const written = io.writeText(file, 'hello');
      expect(written.content).toBe('hello');
      expect(written.filepath).toBe(file);
      expect(io.exists(file)).toBe(true);
      expect(io.isFile(file)).toBe(true);
      expect(io.isDir(root)).toBe(true);
      expect(io.fileSize(file)).toBe(5);
      expect(io.readText(file)).toBe('hello');
      expect(io.list(root)).toEqual(['a.txt']);

      io.copy(file, join(root, 'b.txt'));
      io.rename(join(root, 'b.txt'), join(root, 'c.txt'));
      expect(io.readText(join(root, 'c.txt'))).toBe('hello');
      expect(io.exists(join(root, 'b.txt'))).toBe(false);
      io.removeFile(join(root, 'c.txt'));
      expect(io.exists(join(root, 'c.txt'))).toBe(false);
    } finally {
      io.removeDirAll(root);
    }
    expect(existsSync(root)).toBe(false);
  });
});
