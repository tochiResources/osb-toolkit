// Default `node:module` access for source execution and tests. The packaged
// builds alias `@osbtk/require-host` to the ESM or CommonJS host variant.
import type { NodeModuleApi, NodeRequire, NodeScope } from './require.js';

/** The host's own CommonJS `require` when one is exposed globally. */
export function hostRequire(): NodeRequire | undefined {
    const scope = globalThis as NodeScope;
    if (typeof scope.require === 'function') return scope.require;
    if (typeof scope.cep_node?.require === 'function') return scope.cep_node.require;
    return undefined;
}

/** `module.createRequire` from `process.getBuiltinModule`, when available. */
export function createRequireFactory(): ((url: string) => NodeRequire) | undefined {
    const scope = globalThis as NodeScope;
    const builtin = scope.process?.getBuiltinModule?.('node:module') as NodeModuleApi | undefined;
    if (builtin?.createRequire) return builtin.createRequire;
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
