// Resolves a CommonJS `require` on any Node-capable host.
//
// - Node 22.3+: `process.getBuiltinModule('node:module').createRequire(...)`,
//   which needs no static `node:` import (so browser-oriented builds can still
//   inspect the module graph).
// - Older Node ESM (14.8+): the ESM build resolves `module.createRequire` at
//   startup without a static `node:` import, so the loader never mistakes a
//   bundler `require` shim for a host require.
// - CommonJS builds and Adobe CEP panels: the host's CommonJS `require` (the
//   module's own `require`, a global `require`, or `cep_node.require`) directly
//   or through its `module.createRequire`.
import { createRequireFactory, hostRequire } from './require-host.js';

/** A CommonJS `require`. */
export type NodeRequire = (id: string) => unknown;

export interface NodeModuleApi {
    createRequire?: (url: string) => NodeRequire;
}

export interface NodeScope {
    process?: {
        getBuiltinModule?: (id: string) => unknown;
        versions?: { node?: string };
    };
    require?: NodeRequire;
    cep_node?: { require?: NodeRequire };
}

/** A Node built-in module (`node:fs`, ...), or `undefined` outside Node. */
export function nodeBuiltin<T>(id: string): T | undefined {
    const scope = globalThis as NodeScope;
    const builtin = scope.process?.getBuiltinModule?.(id);
    if (builtin) return builtin as T;
    const required = nodeRequire((import.meta as { url?: string }).url);
    if (!required) return undefined;
    try {
        return required(id) as T;
    } catch {
        // Node < 14.18 does not know the `node:` prefix.
        return required(id.replace(/^node:/, '')) as T;
    }
}

/**
 * A `require` resolving relative to `url` (this module), or the host's own
 * `require` when there is no module URL (the CommonJS build, where it is the
 * module's own `require`) or `module.createRequire` is unavailable.
 */
export function nodeRequire(url: string | undefined): NodeRequire | undefined {
    if (!url) return hostRequire();
    const createRequire = createRequireFactory();
    if (createRequire) {
        try {
            return createRequire(url);
        } catch {
            // Fall through to a host require when the URL is not file-like.
        }
    }
    return hostRequire();
}
