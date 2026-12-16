// Filesystem IO library: directories, text/bytes, copies, listings and host info.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/io.ts

import { join } from 'node:path';

import { client } from '@tochii/osb-sdk-js';

import { createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = await createTempRoot('libraries-io');
  const ioDir = join(root, 'io');
  await client.io.createDirAll({ path: ioDir });
  const ioPath = join(ioDir, 'a.txt');
  await client.io.writeString({ path: ioPath, content: 'hello' });
  const copied = join(ioDir, 'b.txt');
  await client.io.copy({ from: ioPath, to: copied });
  const renamed = join(ioDir, 'c.txt');
  await client.io.rename({ from: copied, to: renamed });

  try {
    const summary = {
      environment: await client.io.environment(),
      globalHost: await client.io.installGlobalHost(),
      exists: await client.io.exists({ path: renamed }),
      isFile: await client.io.isFile({ path: renamed }),
      isDir: await client.io.isDir({ path: ioDir }),
      size: await client.io.fileSize({ path: renamed }),
      text: await client.io.readString({ path: renamed }),
      bytes: (await client.io.read({ path: renamed })).content.length,
      entries: (await client.io.list({ path: ioDir })).entries,
    };

    console.log(summary);
  } finally {
    await client.io.removeFile({ path: join(ioDir, 'c.txt') });
    await client.io.removeFile({ path: join(ioDir, 'a.txt') });
    await client.io.removeDirAll({ path: root });
  }
}

await main();
