// CommonJS build: the module's own `require` is real. This file is only wired
// into the CJS pack; ESM output never contains the bare `require` identifier.
import type { NodeModuleApi, NodeRequire, NodeScope } from './require.js';

/** The host's own CommonJS `require`. */
export function hostRequire(): NodeRequire | undefined {
    if (typeof require === 'function') return require as NodeRequire;
    const scope = globalThis as NodeScope;
    if (typeof scope.require === 'function') return scope.require;
    if (typeof scope.cep_node?.require === 'function') return scope.cep_node.require;
    return undefined;
}

/** `module.createRequire` from the require bound to the current bundle file. */
export function createRequireFactory(): ((url: string) => NodeRequire) | undefined {
    const host = hostRequire();
    if (!host) return undefined;
    try {
        return (host('node:module') as NodeModuleApi)?.createRequire;
    } catch {
        try {
            return (host('module') as NodeModuleApi)?.createRequire;
        } catch {
            return undefined;
        }
    }
}
