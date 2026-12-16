import { describe, expect, it } from 'vitest';

import { BrowserIO, browserBasename, createBrowserIO } from '../../src/browser/io.js';
describe('@tochii/osb-toolkit-native browser IO', () => {
  it('uses the shared IO implementation with an in-memory browser host', () => {
    const io = createBrowserIO();
    expect(io).toBeInstanceOf(BrowserIO);
    expect(io.environment()).toBe('browser');
    const written = io.writeText('/virtual/dir/hello.txt', 'hello');
    expect(written.content).toBe('hello');
    expect(written.filepath).toBe('hello.txt');
    expect(io.exists('/virtual/dir/hello.txt')).toBe(true);
    expect(io.readText('/virtual/dir/hello.txt')).toBe('hello');
    expect(io.list('/virtual/dir')).toEqual(['hello.txt']);
    io.copy('/virtual/dir/hello.txt', '/virtual/dir/copy.txt');
    io.rename('/virtual/dir/copy.txt', '/virtual/dir/renamed.txt');
    expect(io.readText('/virtual/dir/renamed.txt')).toBe('hello');
    io.removeDirAll('/virtual');
    expect(io.exists('/virtual/dir/hello.txt')).toBe(false);
    expect(browserBasename('/virtual/dir/hello.txt')).toBe('hello.txt');
  });

  it('reduces written binary paths to base names in a browser', () => {
    const io = new BrowserIO();
    const result = io.write('/virtual/assets/data.bin', Uint8Array.from([1, 2, 3]));
    expect(Array.from(result.content)).toEqual([1, 2, 3]);
    expect(result.filepath).toBe('data.bin');
    expect(Array.from(io.read('/virtual/assets/data.bin'))).toEqual([1, 2, 3]);
  });
});
