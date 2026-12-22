// Native Node-API transport backed by `crates/osb-native-js` (the Rust
// `osb-sdk` compiled as a `.node` addon). It is opt-in through the
// `@tochii/osb-sdk-js/native` entry point and falls back to the WASM runtime
// when the addon is unavailable for the current host.

interface NativeBlobResult {
  meta: string;
  bytes: Uint8Array;
}

interface NativeAddon {
  version(): string;
  exec(request: string): string;
  execBlob(request: string, input: Uint8Array): NativeBlobResult;
  createRuntime(width: number, height: number): unknown;
  runtimeExec(handle: unknown, request: string): string;
  runtimeFree(handle: unknown): void;
}

export interface NativeRuntimeBridge {
  exec(request: unknown): unknown;
  dispose(): void;
}

type NodeRequire = (id: string) => unknown;

interface NodeModuleApi {
  createRequire?: (url: string) => NodeRequire;
}

interface NativeScope {
  __osbtk_native?: unknown;
  __osbtk_native_path?: string;
  __osbtk_io_environment?: string;
  process?: {
    env?: Record<string, string | undefined>;
    getBuiltinModule?: (id: string) => unknown;
  };
  require?: NodeRequire;
  cep_node?: { require?: NodeRequire };
}

function hostRequire(): NodeRequire | undefined {
  if (typeof require === 'function') return require as NodeRequire;
  const scope = globalThis as NativeScope;
  if (typeof scope.require === 'function') return scope.require;
  if (typeof scope.cep_node?.require === 'function') return scope.cep_node.require;
  return undefined;
}

function moduleRequire(): NodeRequire | undefined {
  const url = (import.meta as { url?: string }).url;
  if (!url) return hostRequire();
  const scope = globalThis as NativeScope;
  const builtin = scope.process?.getBuiltinModule?.('node:module') as NodeModuleApi | undefined;
  if (builtin?.createRequire) return builtin.createRequire(url);
  const host = hostRequire();
  if (!host) return undefined;
  try {
    const moduleApi = (builtin ?? host('node:module')) as NodeModuleApi | undefined;
    if (moduleApi?.createRequire) return moduleApi.createRequire(url);
  } catch {
    // Older Node hosts do not know the `node:` prefix.
    try {
      const moduleApi = host('module') as NodeModuleApi | undefined;
      if (moduleApi?.createRequire) return moduleApi.createRequire(url);
    } catch {
      // No createRequire; fall back to the host's own require.
    }
  }
  return host;
}

function isNativeAddon(value: unknown): value is NativeAddon {
  if (typeof value !== 'object' || value === null) return false;
  const addon = value as Partial<NativeAddon>;
  return (
    typeof addon.version === 'function' &&
    typeof addon.exec === 'function' &&
    typeof addon.execBlob === 'function' &&
    typeof addon.createRuntime === 'function' &&
    typeof addon.runtimeExec === 'function' &&
    typeof addon.runtimeFree === 'function'
  );
}

let probed: NativeAddon | null | undefined;
let nativeTransportMode = false;

/** Enables the native FFI transport for this module instance (`/native` entry). */
export function enableNativeTransport(): void {
  nativeTransportMode = true;
}

/** Enables or disables the native FFI transport (used by tests). */
export function setNativeTransportEnabled(enabled: boolean): void {
  nativeTransportMode = enabled;
}

/** Whether the native FFI transport was selected by the imported entry point. */
export function nativeTransportEnabled(): boolean {
  return nativeTransportMode;
}

/** Clears the cached addon probe (used by tests). */
export function resetNativeAddonProbe(): void {
  probed = undefined;
}

/**
 * Loads the native Rust addon when available. The module is probed lazily by
 * the `/native` entry so the WASM entries never touch the native loader.
 */
export function nativeAddon(): NativeAddon | undefined {
  const scope = globalThis as NativeScope;
  if (isNativeAddon(scope.__osbtk_native)) return scope.__osbtk_native;
  if (probed !== undefined) return probed ?? undefined;

  const require = moduleRequire();
  if (!require) {
    probed = null;
    return undefined;
  }
  const env = scope.process?.env ?? {};
  const candidates = [
    scope.__osbtk_native_path,
    env.OSBTK_NATIVE_PATH,
    env.OSBTK_NATIVE_ADDON,
    './osb_native_js.node',
    '../dist/osb_native_js.node',
    '../../target/debug/osb_native_js.node',
    '../../target/release/osb_native_js.node',
    '../native/build/Release/osb_native_js.node',
    '../native/build/Debug/osb_native_js.node',
  ].filter((candidate): candidate is string => Boolean(candidate));
  for (const candidate of [...new Set(candidates)]) {
    try {
      const module = require(candidate);
      if (isNativeAddon(module)) {
        probed = module;
        return module;
      }
    } catch {
      // Try the next location; absence simply falls back to WASM.
    }
  }
  probed = null;
  return undefined;
}

/** Runs a bridge request directly against the native Rust SDK. */
export function nativeBridgeExec(request: unknown): unknown {
  const addon = nativeAddon();
  if (!addon) throw new Error('the native osbTK SDK addon is unavailable');
  return JSON.parse(addon.exec(JSON.stringify(request))) as unknown;
}

/** Runs a byte-carrying IO bridge request directly against the native Rust SDK. */
export function nativeBridgeExecBlob(
  request: unknown,
  input: Uint8Array
): { meta: unknown; bytes: Uint8Array } {
  const addon = nativeAddon();
  if (!addon) throw new Error('the native osbTK SDK addon is unavailable');
  const result = addon.execBlob(JSON.stringify(request), input);
  return { meta: JSON.parse(result.meta) as unknown, bytes: result.bytes };
}

/** Creates a native runtime handle when the addon is available. */
export function createNativeBridgeRuntime(
  width: number,
  height: number
): NativeRuntimeBridge | undefined {
  const addon = nativeAddon();
  if (!addon) return undefined;
  try {
    const handle = addon.createRuntime(width, height);
    let disposed = false;
    return {
      exec(request: unknown): unknown {
        if (disposed) throw new Error('the native osbTK runtime has been disposed');
        return JSON.parse(addon.runtimeExec(handle, JSON.stringify(request))) as unknown;
      },
      dispose(): void {
        if (disposed) return;
        disposed = true;
        try {
          addon.runtimeFree(handle);
        } catch {
          // Already finalized by the host.
        }
      },
    };
  } catch {
    return undefined;
  }
}
