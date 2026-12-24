import { initialize as initializeWasm } from '@tochii/osb-sdk-wasm/async';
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

export { RawClient, RawGenerator, RawSession, TypedSession } from '@tochii/osb-sdk-wasm/runtime';
