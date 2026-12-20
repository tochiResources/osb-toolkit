// Resolves a CommonJS `require` on any Node-capable host.
//
// - Node 22.3+: `process.getBuiltinModule('node:module').createRequire(...)`,
//   which needs no static `node:` import (so browser-oriented builds can still
//   inspect the module graph).
// - Older Node (12.2+), including Adobe CEP panels with Node enabled and their
//   Node workers: the host's CommonJS `require` (a CommonJS bundle's module
//   `require`, the global `require`, or CEP's `cep_node.require`), used directly
//   or through its `module.createRequire`.

/** A CommonJS `require`. */
export type NodeRequire = (id: string) => unknown;

interface NodeModuleApi {
  createRequire?: (url: string) => NodeRequire;
}

interface NodeScope {
  process?: { getBuiltinModule?: (id: string) => unknown };
  require?: NodeRequire;
  cep_node?: { require?: NodeRequire };
}

/** The host's own CommonJS `require`, when it has one. */
function hostRequire(): NodeRequire | undefined {
  // In a CommonJS bundle `require` is the module's own; elsewhere it is absent.
  if (typeof require === 'function') return require as NodeRequire;
  const scope = globalThis as NodeScope;
  if (typeof scope.require === 'function') return scope.require;
  if (typeof scope.cep_node?.require === 'function') return scope.cep_node.require;
  return undefined;
}

/** A Node built-in module (`node:fs`, ...), or `undefined` outside Node. */
export function nodeBuiltin<T>(id: string): T | undefined {
  const scope = globalThis as NodeScope;
  const builtin = scope.process?.getBuiltinModule?.(id);
  if (builtin) return builtin as T;
  const required = hostRequire();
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
  const moduleApi = nodeBuiltin<NodeModuleApi>('node:module');
  return moduleApi?.createRequire?.(url) ?? hostRequire();
}
