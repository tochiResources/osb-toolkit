import { initialize as initializeWasm } from '@tochii/osb-sdk-wasm/async';
import type { IOContext } from '@tochii/osb-sdk-wasm/types';

import type { Client } from '../client';
import { createClient as createSdkClient } from '../client';
import type { Configuration } from '../generated/runtime';
import '../hosts/browser';

/** Initializes the WASM runtime through the asynchronous loader. */
export async function initialize(): Promise<void> {
    await initializeWasm();
}

/** Alias for {@link initialize}. */
export const init = initialize;

/**
 * Initializes the async WASM loader, then creates an SDK client with only the
 * browser in-memory IO host installed (like `@tochii/osb-sdk-js/browser`).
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
