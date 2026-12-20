import { exportStoryboardVideo, mediaInfo } from '@tochii/osb-sdk-wasm';
import type { MediaInfoRequest, StoryboardVideoExportRequest } from '@tochii/osb-sdk-wasm';
import * as native from '@tochii/osb-sdk-wasm/runtime';
import type { IO, IOContext } from '@tochii/osb-sdk-wasm/types';

import { Configuration, ResponseError, type FetchAPI, type Middleware } from './runtime';

/** A filesystem option value accepted by the SDK factories and options. */
export type FilesystemOption = IOContext | 'native' | 'memory';

type RequestFilesystem = 'native' | 'memory';

type ResolvedIOContext = Exclude<IOContext, 'auto'>;

const requestContextState: { filesystem: RequestFilesystem } = { filesystem: 'native' };

/** The filesystem context attached to outgoing native bridge requests. */
export function currentRequestFilesystem(): RequestFilesystem {
  return requestContextState.filesystem;
}

function filesystemForContext(context: ResolvedIOContext): RequestFilesystem {
  return context === 'node' ? 'native' : 'memory';
}

/**
 * A request middleware that attaches the resolved filesystem context to every
 * generated client request before it reaches the native bridge.
 */
export function requestContextMiddleware(
  _filesystem?: RequestFilesystem
): Middleware {
  return {
    pre: async context => {
      const body = context.init.body;
      if (typeof body !== 'string' || body.length === 0) {
        return;
      }
      try {
        const parsed = JSON.parse(body) as unknown;
        if (typeof parsed !== 'object' || parsed === null || Array.isArray(parsed)) {
          return;
        }
        const fields = parsed as Record<string, unknown>;
        const op = context.url.split('?')[0]!.split('/').filter(Boolean).pop() ?? '';
        let active = currentRequestFilesystem();
        if (typeof fields.filesystem === 'string') {
          if (op === 'Generator.configureContext') {
            resolveFilesystem(fields.filesystem as FilesystemOption);
            active = currentRequestFilesystem();
          } else if (fields.filesystem === 'native' || fields.filesystem === 'memory') {
            active = fields.filesystem;
          }
        }
        const request = { ...fields, filesystem: active };
        return {
          url: context.url,
          init: { ...context.init, body: JSON.stringify(request) },
        };
      } catch {
        return;
      }
    },
  };
}

function withRequestFilesystem(request: unknown): unknown {
  if (typeof request !== 'object' || request === null || Array.isArray(request)) {
    return request;
  }
  const fields = request as Record<string, unknown>;
  return {
    ...fields,
    filesystem:
      fields.filesystem === 'native' || fields.filesystem === 'memory'
        ? fields.filesystem
        : currentRequestFilesystem(),
  };
}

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

/** A bridge executor: takes a JSON request object and returns (or resolves to) the JSON response. */
export type BridgeExec = (request: unknown) => unknown | Promise<unknown>;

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
      const response = await exec({ ...body, op });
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
  return bridgeFetch(async request => {
    resolveIO();
    const fields =
      typeof request === 'object' && request !== null && !Array.isArray(request)
        ? (request as Record<string, unknown>)
        : undefined;
    const op = fields?.op;
    if (op === 'Media.exportStoryboardVideo' || op === 'Media.info') {
      const payload: Record<string, unknown> = { ...fields };
      delete payload.op;
      delete payload.filesystem;
      if (op === 'Media.exportStoryboardVideo') {
        return await exportStoryboardVideo(payload as unknown as StoryboardVideoExportRequest);
      }
      return await mediaInfo(payload as unknown as MediaInfoRequest);
    }
    return native.invoke(withRequestFilesystem(request));
  });
}

/**
 * A `FetchAPI` over a live runtime handle's bridge (`osbtk_runtime_exec`): the
 * storyboard runtime surface (`Generator`/`Layer`/`Sprite` and the loaded audio).
 */
export function runtimeFetch(handle: { exec(request: unknown): unknown }): FetchAPI {
  return bridgeFetch(request => handle.exec(withRequestFilesystem(request)));
}

type SyncBridgeExec = (op: string, request: Record<string, unknown>) => unknown;

const syncExecutors = new WeakMap<Configuration, SyncBridgeExec>();

function syncStatelessRequest(op: string, request: Record<string, unknown>): unknown {
  resolveIO();
  if (op === 'Media.info' || op === 'Media.exportStoryboardVideo') {
    throw new Error(`The ${op} operation is asynchronous; use the async method instead.`);
  }
  return native.invoke(withRequestFilesystem(request));
}

/** A `Configuration` whose transport is the stateless native bridge. */
export function nativeConfiguration(
  filesystem: RequestFilesystem = currentRequestFilesystem()
): Configuration {
  const configuration = new Configuration({
    fetchApi: nativeFetch(),
    middleware: [requestContextMiddleware(filesystem)],
  });
  syncExecutors.set(configuration, syncStatelessRequest);
  return configuration;
}

let sharedStatelessConfiguration: Configuration | undefined;

/**
 * The shared `Configuration` wired to the superset SDK's stateless native
 * bridge. Generated stateless clients resolve their protected static
 * `configuration` and `api` members through this dynamic getter.
 */
export function statelessConfiguration(): Configuration {
  resolveIO();
  sharedStatelessConfiguration ??= nativeConfiguration(currentRequestFilesystem());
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

/** Creates an IO host for one context. */
export type IOHostFactory = () => IO;

const ioHosts: Partial<Record<ResolvedIOContext, IOHostFactory>> = {};

/**
 * Installs the IO host of a context. The package entry points install theirs:
 * `@tochii/osb-sdk-js` installs both, `/node` installs the Node host plus the
 * in-memory browser host (for `filesystem: 'memory'`), and `/browser` installs
 * the browser host only.
 */
export function registerIOHost(context: ResolvedIOContext, create: IOHostFactory): void {
  ioHosts[context] = create;
}

function detectIOContext(): ResolvedIOContext {
  const detected: ResolvedIOContext = isNodeRuntime() ? 'node' : 'browser';
  if (ioHosts[detected]) return detected;
  return ioHosts.browser ? 'browser' : detected;
}

function createIO(context: ResolvedIOContext): IO {
  const create = ioHosts[context];
  if (!create) {
    throw new Error(
      `No ${context} IO host is installed; import \`@tochii/osb-sdk-js\` or \`@tochii/osb-sdk-js/${context}\`.`
    );
  }
  return create();
}

function resetSharedConfigurations(): void {
  sharedStatelessConfiguration = undefined;
  sharedIOConfiguration = undefined;
}

/**
 * Resolves the stateless IO implementation for the current host context. Mixed
 * contexts (for example a browser-like environment running under Node, such as
 * Electron with node integration or a DOM test harness) prefer the Node host;
 * pure browser contexts use the in-memory browser host.
 *
 * An explicit context selects that host; `'auto'` resolves the detected host.
 * Passing no context keeps the current shared host (or resolves it on first use).
 */
export function resolveIO(context?: IOContext): IO {
  if (context !== undefined) {
    const resolved: ResolvedIOContext = context === 'auto' ? detectIOContext() : context;
    sharedIO = createIO(resolved);
    requestContextState.filesystem = filesystemForContext(resolved);
    resetSharedConfigurations();
    return sharedIO;
  }
  if (!sharedIO) {
    const resolved = detectIOContext();
    sharedIO = createIO(resolved);
    requestContextState.filesystem = filesystemForContext(resolved);
  }
  return sharedIO;
}

/**
 * Resolves the IO host for a `filesystem` SDK option. `'memory'` uses the
 * in-memory browser host, `'native'` resolves the detected host, and an
 * `IOContext` selects it explicitly.
 */
export function resolveFilesystem(filesystem?: FilesystemOption | null): IO {
  if (filesystem === undefined || filesystem === null) {
    return resolveIO();
  }
  if (filesystem === 'memory') {
    return resolveIO('browser');
  }
  if (filesystem === 'native') {
    return resolveIO('auto');
  }
  return resolveIO(filesystem);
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
export function runtimeConfiguration(
  handle: { exec(request: unknown): unknown },
  filesystem: RequestFilesystem = currentRequestFilesystem()
): Configuration {
  const configuration = new Configuration({
    fetchApi: runtimeFetch(handle),
    middleware: [requestContextMiddleware(filesystem)],
  });
  syncExecutors.set(configuration, (_op, request) =>
    handle.exec(withRequestFilesystem(request))
  );
  return configuration;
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
  height = 480,
  filesystem?: FilesystemOption | null
): ResolvedClientConfiguration {
  resolveFilesystem(filesystem);
  if (configuration) {
    return { configuration, dispose: () => {} };
  }
  const handle = new native.Runtime(width, height);
  const owned: OwnedRuntime = {
    handle,
    configuration: runtimeConfiguration(handle),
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

function prepareSyncRequest(op: string, body: unknown): Record<string, unknown> {
  const fields =
    typeof body === 'object' && body !== null && !Array.isArray(body)
      ? { ...(body as Record<string, unknown>) }
      : {};
  let active = currentRequestFilesystem();
  if (typeof fields.filesystem === 'string') {
    if (op === 'Generator.configureContext') {
      resolveFilesystem(fields.filesystem as FilesystemOption);
      active = currentRequestFilesystem();
    } else if (fields.filesystem === 'native' || fields.filesystem === 'memory') {
      active = fields.filesystem;
    }
  }
  return { ...fields, filesystem: active, op };
}

/**
 * Calls one operation on a configuration that has a synchronous native bridge,
 * serializes/deserializes with the generated model codecs and raises the same
 * typed bridge error as the async fetch transport.
 */
export function syncBridgeCall<T>(
  configuration: Configuration | undefined,
  op: string,
  body: unknown,
  fromJSON: (json: any) => T
): T {
  const exec = configuration ? syncExecutors.get(configuration) : undefined;
  if (!exec) {
    throw new Error(
      'Synchronous calls require a native bridge configuration; use the async method for custom or HTTP configurations.'
    );
  }
  const request = prepareSyncRequest(op, body);
  let response: unknown;
  try {
    response = exec(op, request);
  } catch (error) {
    const message = error instanceof Error ? error.message : String(error);
    throw new ResponseError(jsonResponse({ error: message }, 500), 'The request failed');
  }
  if (isError(response)) {
    throw new ResponseError(jsonResponse(response, 400), 'Response returned an error code');
  }
  return fromJSON(response ?? null);
}

/**
 * Runs an IO bridge request synchronously over the installed WASM host. This is
 * what every IO.*Sync client method calls: Rust/WASM executes synchronously,
 * and the JS IO helpers transform its byte payload into the expected data type.
 */
export function syncIOExec(request: unknown): unknown {
  resolveIO();
  return native.invoke(withRequestFilesystem(request));
}
