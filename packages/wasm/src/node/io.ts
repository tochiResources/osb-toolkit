import { setGlobalIOHost, StatelessIO } from '../io/index.js';
import { nodeBuiltin } from '../runtime/require.js';
import { Stateless } from '../runtime/stateless/index.js';
import type { IO, IOFileHost } from '../types/node.js';

type NodeFs = typeof import('node:fs');
type NodeOs = typeof import('node:os');

function nodeFs(): NodeFs {
    const module = nodeBuiltin<NodeFs>('node:fs');
    if (!module) {
        throw new Error('The Node IO host requires the node:fs built-in module.');
    }
    return module;
}

function nodeOs(): NodeOs {
    const module = nodeBuiltin<NodeOs>('node:os');
    if (!module) {
        throw new Error('The Node IO host requires the node:os built-in module.');
    }
    return module;
}

function createNodeHost(): IOFileHost {
    const fs = nodeFs();
    const os = nodeOs();
    const host: IOFileHost = {
        read: path => new Uint8Array(fs.readFileSync(path)),
        write: (path, bytes) => {
            fs.writeFileSync(path, bytes);
        },
        exists: path => fs.existsSync(path),
        isFile: path => {
            try {
                return fs.statSync(path).isFile();
            } catch {
                return false;
            }
        },
        isDir: path => {
            try {
                return fs.statSync(path).isDirectory();
            } catch {
                return false;
            }
        },
        fileSize: path => fs.statSync(path).size,
        list: path => fs.readdirSync(path).sort(),
        createDirAll: path => {
            fs.mkdirSync(path, { recursive: true });
        },
        removeFile: path => {
            fs.rmSync(path);
        },
        removeDirAll: path => {
            fs.rmSync(path, { recursive: true, force: true });
        },
        copy: (from, to) => {
            fs.copyFileSync(from, to);
        },
        rename: (from, to) => {
            fs.renameSync(from, to);
        },
        stat: path => {
            const stats = fs.statSync(path);
            let isSymlink = false;
            try {
                isSymlink = fs.lstatSync(path).isSymbolicLink();
            } catch {
                // stat succeeded, so only a race removes the link here
            }
            let readonly = false;
            try {
                fs.accessSync(path, fs.constants.W_OK);
            } catch {
                readonly = true;
            }
            return {
                isFile: stats.isFile(),
                isDir: stats.isDirectory(),
                isSymlink,
                size: stats.isDirectory() ? 0 : stats.size,
                mtimeMs: stats.mtimeMs,
                // A zero birth time means the file system does not record one.
                birthtimeMs: stats.birthtimeMs > 0 ? stats.birthtimeMs : undefined,
                atimeMs: stats.atimeMs,
                readonly,
            };
        },
        setModified: (path, modifiedMs) => {
            const stats = fs.statSync(path);
            fs.utimesSync(path, stats.atime, new Date(modifiedMs));
        },
        tempDir: () => os.tmpdir(),
    };
    return host;
}

/**
 * Installs the Node filesystem host into `globalThis.__osbtk_io` and tells the
 * WASM bridge to use it. Returns the detected environment string.
 */
export function installNodeIOHost(): string {
    setGlobalIOHost(createNodeHost(), 'node');
    return (Stateless.IO.installGlobalHost() as { value: string }).value;
}

/** The stateless IO implementation backed by the Node filesystem host. */
export class NodeIO extends StatelessIO {
    constructor() {
        super();
    }

    protected installHost(): void {
        installNodeIOHost();
    }
}

/** Builds a Node-backed stateless IO implementation. */
export function createNodeIO(): IO {
    return new NodeIO();
}
