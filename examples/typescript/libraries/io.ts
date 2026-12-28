// Filesystem IO library: directories, text/bytes, copies, listings and host info.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/io.ts

import { join } from 'node:path';

import { createClient } from '@tochii/osb-sdk-js';

import { createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-io', client);
    const ioDir = join(root, 'io');
    await client.io.createDirAll(ioDir);
    const ioPath = join(ioDir, 'a.txt');
    await client.io.writeString(ioPath, 'hello');
    const copied = join(ioDir, 'b.txt');
    await client.io.copy({ from: ioPath, to: copied });
    const renamed = join(ioDir, 'c.txt');
    await client.io.rename({ from: copied, to: renamed });

    // Query the file system host and files: the environment, the global host, existence and type
    // checks, size, text and bytes.
    try {
        const summary = {
            environment: await client.io.environment(),
            globalHost: await client.io.installGlobalHost(),
            exists: await client.io.exists(renamed),
            isFile: await client.io.isFile(renamed),
            isDir: await client.io.isDir(ioDir),
            size: await client.io.fileSize(renamed),
            text: await client.io.readString(renamed),
            bytes: (await client.io.read(renamed)).length,
            bytesSync: client.io.readSync(renamed).length,
            entries: (await client.io.list(ioDir)).entries,
        };

        console.log(summary);
    } finally {
        await client.io.removeFile({ path: join(ioDir, 'c.txt') });
        await client.io.removeFile({ path: join(ioDir, 'a.txt') });
        await client.io.removeDirAll(root);
    }
}

await main();
