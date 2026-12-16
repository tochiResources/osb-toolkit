import { setGlobalIOHost, StatelessIO, type IO, type IOFileHost } from '../io/index.js';
import { Stateless } from '../runtime/stateless/index.js';

type NodeFs = typeof import('node:fs');

function nodeFs(): NodeFs {
  const process = (globalThis as { process?: { getBuiltinModule?: (id: string) => unknown } })
    .process;
  const module = process?.getBuiltinModule?.('node:fs') as NodeFs | undefined;
  if (!module) {
    throw new Error('The Node IO host requires the node:fs built-in module.');
  }
  return module;
}

function createNodeHost(): IOFileHost {
  const fs = nodeFs();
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

export type { IO, BytesWriteResult, TextWriteResult, IOFileHost } from '../io/index.js';
