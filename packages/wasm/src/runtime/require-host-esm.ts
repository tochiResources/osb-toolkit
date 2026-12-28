// ESM build: avoid bare `require` (Rolldown would replace it with a throwing
// shim) and avoid a static `node:module` import (browser graphs must not pull a
// Node built-in). On older Node ESM, load `node:module` once at startup with a
// top-level await; browsers and Node 22.3+ skip it entirely.
import type { NodeModuleApi, NodeRequire, NodeScope } from './require.js';

let esmCreateRequire: ((url: string) => NodeRequire) | undefined;

const scope = globalThis as NodeScope;
const needsNodeModule =
    typeof process !== 'undefined' &&
    Boolean(process.versions?.node) &&
    typeof process.getBuiltinModule !== 'function' &&
    typeof scope.cep_node?.require !== 'function';
if (needsNodeModule) {
    try {
        const specifier = ['node', 'module'].join(':');
        const moduleApi = (await import(/* @vite-ignore */ specifier)) as NodeModuleApi;
        esmCreateRequire = moduleApi.createRequire;
    } catch {
        // Older hosts without module.createRequire fall back to the host require.
    }
}

/** The host's own CommonJS `require` when one is exposed globally. */
export function hostRequire(): NodeRequire | undefined {
    const current = globalThis as NodeScope;
    if (typeof current.require === 'function') return current.require;
    if (typeof current.cep_node?.require === 'function') return current.cep_node.require;
    return undefined;
}

/** `module.createRequire` from Node/CEP without a static `node:` import. */
export function createRequireFactory(): ((url: string) => NodeRequire) | undefined {
    const current = globalThis as NodeScope;
    const builtin = current.process?.getBuiltinModule?.('node:module') as NodeModuleApi | undefined;
    if (builtin?.createRequire) return builtin.createRequire;
    if (esmCreateRequire) return esmCreateRequire;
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
