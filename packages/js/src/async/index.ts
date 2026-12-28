import { initialize as initializeWasm } from '@tochii/osb-sdk-wasm/async';
import { recycleWasm } from '@tochii/osb-sdk-wasm/runtime';
import type { IOContext } from '@tochii/osb-sdk-wasm/types';

import type { Client } from '../client';
import { createClient as createSdkClient } from '../client';
import type { Configuration } from '../generated/runtime';
import '../hosts/node';
import '../hosts/browser';

/**
 * Initializes the osbTK WASM runtime through `osb_wasm_async.js` (async
 * `WebAssembly.compile()`), avoiding synchronous module compilation on hosts
 * such as Adobe CEP/NW.js. Call this before creating an SDK client.
 */
export async function initialize(): Promise<void> {
    await initializeWasm();
}

/** Alias for {@link initialize}. */
export const init = initialize;

/**
 * Initializes the async WASM loader, then creates an SDK client with both IO
 * hosts installed (like `@tochii/osb-sdk-js`).
 */
export async function createClient(
    configuration?: Configuration,
    context?: IOContext
): Promise<Client> {
    await initialize();
    return createSdkClient(configuration, context);
}

/** Alias for {@link createClient}. */
export const createClientAsync = createClient;

/**
 * Recycles the WASM runtime: the next call starts a fresh instance with new
 * linear memory (WASM memory never shrinks). Use it after a runtime trap, or
 * to give a memory peak back in a long-lived host while no call is in flight.
 * Open runtime handles (SQLite databases, sessions) do not carry over.
 */
export async function resetRuntime(): Promise<void> {
    await recycleWasm();
    await initialize();
}

/**
 * The WASM runtime's linear memory size in bytes (0 before it loads), and a
 * listener for the automatic idle recycle. Configure when it happens with
 * `client.engine.configureMemory({ recycleBytes, recycleIdleMs, cacheBytes })`.
 */
export { onWasmRecycle, wasmMemoryBytes } from '@tochii/osb-sdk-wasm/runtime';
export type { WasmRecycleEvent } from '@tochii/osb-sdk-wasm/runtime';

export { RawClient, RawGenerator, RawSession, TypedSession } from '@tochii/osb-sdk-wasm/runtime';
