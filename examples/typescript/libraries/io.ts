// Filesystem IO library: directories, text/bytes, copies, listings and host info.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/io.ts

import { join } from 'node:path';

import { osb } from '@tochii/osb-sdk-js';

import { createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('libraries-io');
  const ioDir = join(root, 'io');
  osb.io.createDirAll(ioDir);
  const ioPath = join(ioDir, 'a.txt');
  osb.io.writeText(ioPath, 'hello');
  const copied = join(ioDir, 'b.txt');
  osb.io.copy(ioPath, copied);
  const renamed = join(ioDir, 'c.txt');
  osb.io.rename(copied, renamed);

  try {
    const summary = {
      environment: osb.io.environment(),
      globalHost: osb.io.installGlobalHost(),
      exists: osb.io.exists(renamed),
      isFile: osb.io.isFile(renamed),
      isDir: osb.io.isDir(ioDir),
      size: osb.io.fileSize(renamed),
      text: osb.io.readText(renamed),
      bytes: osb.io.read(renamed).length,
      entries: osb.io.list(ioDir),
    };

    console.log(summary);
  } finally {
    osb.io.removeFile(join(ioDir, 'c.txt'));
    osb.io.removeFile(join(ioDir, 'a.txt'));
    osb.io.removeDirAll(root);
  }
}

await main();
