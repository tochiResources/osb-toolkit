import * as native from '@tochii/osb-toolkit-native/runtime';
import { BrowserIO } from '@tochii/osb-toolkit-native/browser';
import { NodeIO } from '@tochii/osb-toolkit-native/node';
import type { IO } from '@tochii/osb-toolkit-native/types';

import { Configuration, type FetchAPI } from './runtime';

/**
 * The SDK's bridge transport helpers: route the generated OpenAPI clients to the
 * native JSON bridge instead of the network. Generated client supersets use
 * `resolveClientConfiguration` to bind a live runtime or an explicit client
 * configuration.
 */

/** An SDK object that owns native resources and releases them when disposed. */
export interface Disposable {
  /** Releases the object's native resources. Safe to call more than once. */
  dispose(): void;
}

/** A bridge executor: takes a JSON request object and returns the JSON response. */
export type BridgeExec = (request: unknown) => unknown;

/**
 * A `FetchAPI` that routes the generated clients' HTTP calls to the native JSON
 * bridge instead of the network. The operation is the last path segment (which is
 * exactly the native `op`); the request body is merged with it. Bridge errors come
 * back as a non-2xx response, so the generated client raises them.
 */
export function bridgeFetch(exec: BridgeExec): FetchAPI {
  return async (url, init) => {
    const href = typeof url === 'string' ? url : url instanceof URL ? url.href : url.url;
    const path = new URL(href, 'http://osbtk.invalid').pathname;
    const op = path.split('/').filter(Boolean).pop() ?? '';
    const body =
      typeof init?.body === 'string' && init.body.length > 0
        ? (JSON.parse(init.body) as Record<string, unknown>)
        : {};
    try {
      const response = exec({ ...body, op });
      return jsonResponse(
        isError(response) ? response : (response ?? null),
        isError(response) ? 400 : 200
      );
    } catch (error) {
      const message = error instanceof Error ? error.message : String(error);
      return jsonResponse({ error: message }, 500);
    }
  };
}

/**
 * A `FetchAPI` over the stateless native bridge (`osbtk_exec`): the non-runtime
 * surface - parsing, curves, easing, image, media, diagnostics, optimization,
 * helpers and the 3D bake.
 */
export function nativeFetch(): FetchAPI {
  return bridgeFetch(request => {
    resolveIO();
    return native.invoke(request);
  });
}

/**
 * A `FetchAPI` over a live runtime handle's bridge (`osbtk_runtime_exec`): the
 * storyboard runtime surface (`Generator`/`Layer`/`Sprite` and the loaded audio).
 */
export function runtimeFetch(handle: { exec(request: unknown): unknown }): FetchAPI {
  return bridgeFetch(request => handle.exec(request));
}

/** A `Configuration` whose transport is the stateless native bridge. */
export function nativeConfiguration(): Configuration {
  return new Configuration({ fetchApi: nativeFetch() });
}

let sharedStatelessConfiguration: Configuration | undefined;

/**
 * The shared `Configuration` wired to the superset SDK's stateless native
 * bridge. Generated stateless clients resolve their protected static
 * `configuration` and `api` members through this dynamic getter.
 */
export function statelessConfiguration(): Configuration {
  resolveIO();
  sharedStatelessConfiguration ??= nativeConfiguration();
  return sharedStatelessConfiguration;
}

function isNodeRuntime(): boolean {
  const process = (
    globalThis as {
      process?: { versions?: { node?: string } };
    }
  ).process;
  return typeof process !== 'undefined' && Boolean(process?.versions?.node);
}

let sharedIO: IO | undefined;

/**
 * Resolves the stateless IO implementation for the current host context. Mixed
 * contexts (for example a browser-like environment running under Node, such as
 * Electron with node integration or a DOM test harness) prefer the Node host;
 * pure browser contexts use the in-memory browser host.
 */
export function resolveIO(): IO {
  sharedIO ??= isNodeRuntime() ? new NodeIO() : new BrowserIO();
  return sharedIO;
}

let sharedIOConfiguration: Configuration | undefined;

/**
 * The shared stateless bridge configuration used by the generated `IO` client.
 * Resolving it installs the correct context-specific WASM IO host first.
 */
export function ioConfiguration(): Configuration {
  if (!sharedIOConfiguration) {
    resolveIO();
    sharedIOConfiguration = statelessConfiguration();
  }
  return sharedIOConfiguration;
}

/** A `Configuration` whose transport is a live runtime handle's bridge. */
export function runtimeConfiguration(handle: { exec(request: unknown): unknown }): Configuration {
  return new Configuration({ fetchApi: runtimeFetch(handle) });
}

/** The client configuration and owned bridge lifecycle for a generated client superset. */
export interface ResolvedClientConfiguration {
  /** The generated client configuration used to build the API clients. */
  configuration: Configuration;
  /** Releases the owned runtime bridge, if this client created one. */
  dispose(): void;
}

interface OwnedRuntime {
  handle: native.Runtime;
  configuration: Configuration;
  dispose(): void;
}

const finalizer = new FinalizationRegistry<native.Runtime>(handle => handle.dispose());

/**
 * Resolves the configuration for a stateless generated client superset. When no
 * configuration is supplied it builds a shared stateless bridge configuration;
 * an explicit configuration is used as-is and is never owned by the client.
 */
export function resolveClientConfiguration(configuration?: Configuration): ResolvedClientConfiguration {
  return { configuration: configuration ?? nativeConfiguration(), dispose: () => {} };
}

/**
 * Resolves the configuration for a runtime-bound generated client superset.
 *
 * When no configuration is supplied the superset creates and owns a live native
 * runtime bridge; disposing the superset releases it. When a configuration is
 * supplied (for example from a parent client's factory method or
 * `createStoryboard`) the superset shares it and disposing the superset is a
 * no-op.
 */
export function resolveRuntimeConfiguration(
  configuration?: Configuration,
  width = 640,
  height = 480
): ResolvedClientConfiguration {
  if (configuration) {
    resolveIO();
    return { configuration, dispose: () => {} };
  }
  resolveIO();
  const handle = new native.Runtime(width, height);
  const owned: OwnedRuntime = {
    handle,
    configuration: new Configuration({ fetchApi: bridgeFetch(request => handle.exec(request)) }),
    dispose: () => {
      finalizer.unregister(owned);
      handle.dispose();
    },
  };
  finalizer.register(owned, handle, owned);
  return { configuration: owned.configuration, dispose: owned.dispose };
}

interface ClientLifecycle {
  disposed: boolean;
  dispose(): void;
}

const lifecycles = new WeakMap<object, ClientLifecycle>();

/** Registers the bridge lifecycle owned by a generated client superset. */
export function registerClientLifecycle(
  client: object,
  dispose: () => void
): void {
  lifecycles.set(client, {
    disposed: false,
    dispose: () => dispose(),
  });
}

/** Releases a generated client's owned bridge. Safe to call more than once. */
export function disposeClient(client: object): void {
  const lifecycle = lifecycles.get(client);
  if (!lifecycle || lifecycle.disposed) {
    return;
  }
  lifecycle.disposed = true;
  lifecycle.dispose();
}

/** Whether a generated client's owned bridge has been released. */
export function isClientDisposed(client: object): boolean {
  return lifecycles.get(client)?.disposed ?? false;
}

function isError(value: unknown): value is { error: unknown } {
  return typeof value === 'object' && value !== null && 'error' in value;
}

function jsonResponse(value: unknown, status: number): Response {
  return new Response(JSON.stringify(value), {
    status,
    headers: { 'Content-Type': 'application/json' },
  });
}
