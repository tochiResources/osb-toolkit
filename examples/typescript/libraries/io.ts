// Filesystem IO library: directories, text/bytes, copies, listings and host info.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/io.ts

import { join } from 'node:path';

import { client } from '@tochii/osb-sdk-js';

import { createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('libraries-io');
  const ioDir = join(root, 'io');
  client.io.createDirAll(ioDir);
  const ioPath = join(ioDir, 'a.txt');
  client.io.writeText(ioPath, 'hello');
  const copied = join(ioDir, 'b.txt');
  client.io.copy(ioPath, copied);
  const renamed = join(ioDir, 'c.txt');
  client.io.rename(copied, renamed);

  try {
    const summary = {
      environment: client.io.environment(),
      globalHost: client.io.installGlobalHost(),
      exists: client.io.exists(renamed),
      isFile: client.io.isFile(renamed),
      isDir: client.io.isDir(ioDir),
      size: client.io.fileSize(renamed),
      text: client.io.readText(renamed),
      bytes: client.io.read(renamed).length,
      entries: client.io.list(ioDir),
    };

    console.log(summary);
  } finally {
    client.io.removeFile(join(ioDir, 'c.txt'));
    client.io.removeFile(join(ioDir, 'a.txt'));
    client.io.removeDirAll(root);
  }
}

await main();
