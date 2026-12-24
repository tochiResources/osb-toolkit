import {
  encodeVideo,
  exportStoryboardVideo,
  extractAudio,
  extractFrames,
  findTools,
  mediaInfo,
} from '@tochii/osb-sdk-wasm';
import type {
  EncodeVideoExportRequest,
  ExtractAudioExportRequest,
  ExtractFramesExportRequest,
  MediaInfoRequest,
  StoryboardVideoExportRequest,
} from '@tochii/osb-sdk-wasm';
import * as native from '@tochii/osb-sdk-wasm/runtime';
import { reportHostProgress } from '@tochii/osb-sdk-wasm/runtime';
import type { ProgressCallback } from '../progress';
import type { IO, IOContext } from '@tochii/osb-sdk-wasm/types';

import {
  createNativeBridgeRuntime,
  nativeBridgeExec,
  nativeBridgeExecBlob,
  nativeTransportEnabled,
  requireNativeAddon,
  type NativeRuntimeBridge,
} from '../native';
import {
  Configuration,
  jsonResponse,
  REQUEST_PROGRESS,
  type FetchAPI,
  type FetchResponse,
  type Middleware,
} from './runtime';

/** A filesystem option value accepted by the SDK factories and options. */
export type FilesystemOption = IOContext | 'native' | 'memory';

type RequestFilesystem = 'native' | 'memory';

type ResolvedIOContext = Exclude<IOContext, 'auto'> | 'native';

const requestContextState: { filesystem: RequestFilesystem } = { filesystem: 'native' };

/** The filesystem context attached to outgoing native bridge requests. */
export function currentRequestFilesystem(): RequestFilesystem {
  return requestContextState.filesystem;
}

function filesystemForContext(context: ResolvedIOContext): RequestFilesystem {
  return context === 'node' || context === 'native' ? 'native' : 'memory';
}

/**
 * A request middleware that attaches the resolved filesystem context to every
 * generated client request before it reaches the native bridge.
 */
export function requestContextMiddleware(
  _filesystem?: RequestFilesystem
): Middleware {
  return {
    pre: context => {
      const body = context.init.body;
      if (typeof body !== 'object' || body === null || Array.isArray(body)) {
        return;
      }
      const fields = body as unknown as Record<string, unknown>;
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
        init: { ...context.init, body: request as unknown as BodyInit },
      };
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

function isNativeMode(): boolean {
  return nativeTransportEnabled();
}

function shouldUseNativeTransport(_request: unknown): boolean {
  if (!isNativeMode()) return false;
  requireNativeAddon();
  return true;
}

function nativeResult(request: unknown, response: unknown): unknown {
  if (typeof request !== 'object' || request === null || Array.isArray(request)) {
    return response;
  }
  if (typeof response !== 'object' || response === null || Array.isArray(response)) {
    return response;
  }
  const op = (request as Record<string, unknown>).op;
  const result = response as Record<string, unknown>;
  if ((op === 'IO.tempDir' || op === 'IO.tempDirSync') && typeof result.value === 'string') {
    const value = result.value;
    const rootDrive = /^[A-Za-z]:[\\/]$/.test(value);
    const trimmed = value.replace(/[\\/]+$/, '');
    return { ...result, value: rootDrive || trimmed.length === 0 ? value : trimmed };
  }
  return response;
}

function nativeRequest(request: unknown, onProgress?: ProgressCallback): unknown {
  return nativeResult(request, nativeBridgeExec(request, onProgress));
}

/** A raw binary result from the in-process bridge. */
export interface RawBridgeResult {
  meta: unknown;
  bytes: Uint8Array;
}

const RAW_IO_OPS = new Set([
  'IO.read',
  'IO.readSync',
  'IO.readBuffer',
  'IO.readBufferSync',
  'IO.readBlob',
  'IO.readBlobSync',
  'IO.write',
  'IO.writeSync',
  'IO.writeBuffer',
  'IO.writeBufferSync',
  'IO.writeBlob',
  'IO.writeBlobSync',
  'IO.append',
  'IO.appendSync',
  'IO.appendBuffer',
  'IO.appendBufferSync',
  'IO.appendBlob',
  'IO.appendBlobSync',
  'IO.readStreamChunk',
  'IO.readStreamChunkSync',
  'IO.writeStreamChunk',
  'IO.writeStreamChunkSync',
  'IO.closeWriteStream',
  'IO.closeWriteStreamSync',
]);

function opOf(request: unknown): string {
  return typeof request === 'object' && request !== null && !Array.isArray(request)
    ? String((request as Record<string, unknown>).op ?? '')
    : '';
}

function isRawIoOp(op: string): boolean {
  return RAW_IO_OPS.has(op);
}

function bytesFrom(value: unknown): Uint8Array | undefined {
  if (value === undefined || value === null) return undefined;
  if (Array.isArray(value)) return Uint8Array.from(value as number[]);
  if (value instanceof Uint8Array) return value;
  if (value instanceof ArrayBuffer) return new Uint8Array(value);
  if (ArrayBuffer.isView(value)) {
    return new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
  }
  return undefined;
}

function splitRawIoRequest(
  request: unknown,
  explicitInput?: Uint8Array
): { meta: Record<string, unknown>; input: Uint8Array } {
  const fields =
    typeof request === 'object' && request !== null && !Array.isArray(request)
      ? { ...(request as Record<string, unknown>) }
      : {};
  let input = explicitInput ?? new Uint8Array();
  const content = fields.content;
  if (explicitInput === undefined) {
    const bytes = bytesFrom(content);
    if (bytes !== undefined) input = bytes;
  }
  delete fields.content;
  const buffer = fields.buffer;
  if (typeof buffer === 'object' && buffer !== null && !Array.isArray(buffer)) {
    if (explicitInput === undefined) {
      const bytes = bytesFrom((buffer as Record<string, unknown>).content);
      if (bytes !== undefined) input = bytes;
    }
    delete fields.buffer;
  }
  const blob = fields.blob;
  if (typeof blob === 'object' && blob !== null && !Array.isArray(blob)) {
    const blobFields = blob as Record<string, unknown>;
    if (explicitInput === undefined) {
      const bytes = bytesFrom(blobFields.content);
      if (bytes !== undefined) input = bytes;
    }
    if (fields.mimeType === undefined && typeof blobFields.mimeType === 'string') {
      fields.mimeType = blobFields.mimeType;
    }
    delete fields.blob;
  }
  return { meta: fields, input };
}

function rawIoResponse(op: string, result: RawBridgeResult): unknown {
  const meta =
    typeof result.meta === 'object' && result.meta !== null && !Array.isArray(result.meta)
      ? (result.meta as Record<string, unknown>)
      : {};
  if (
    op.includes('read') ||
    op.includes('write') ||
    op.includes('closeWriteStream')
  ) {
    if (
      op.includes('readStreamChunk') ||
      op.includes('read') ||
      op.includes('write') ||
      op.includes('closeWriteStream')
    ) {
      return { ...meta, content: Array.from(result.bytes) };
    }
  }
  return meta;
}

function nativeBlobResult(request: unknown, input: Uint8Array): RawBridgeResult {
  const result = nativeBridgeExecBlob(request, input);
  return { meta: nativeResult(request, result.meta), bytes: result.bytes };
}

function runRawIo(request: unknown, explicitInput?: Uint8Array): RawBridgeResult {
  const routed = withRequestFilesystem(request);
  const { meta, input } = splitRawIoRequest(routed, explicitInput);
  const metaOp = opOf(meta);
  const routedMeta = { ...meta, op: metaOp };
  if (shouldUseNativeTransport(routedMeta)) {
    return nativeBlobResult(routedMeta, input);
  }
  const result = native.invokeBlob(routedMeta, input);
  return {
    meta: nativeResult(routedMeta, result.meta),
    bytes: result.bytes,
  };
}

/**
 * Runs a byte-carrying IO operation over the raw in-process transport. The
 * payload bytes stay out of JSON and are returned separately from metadata.
 */
export function syncIORaw(request: unknown, input?: Uint8Array): RawBridgeResult {
  resolveIO();
  return runRawIo(request, input);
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
export type BridgeExec = (
  request: unknown,
  onProgress?: ProgressCallback
) => unknown | Promise<unknown>;

/**
 * A `FetchAPI` that routes the generated clients' HTTP calls to the native JSON
 * bridge instead of the network. The operation is the last path segment (which is
 * exactly the native `op`); the request body is merged with it. Bridge errors come
 * back as a non-2xx response, so the generated client raises them.
 */
export function bridgeFetch(exec: BridgeExec): FetchAPI {
  return (url, init) => {
    const href = url;
    const path = new URL(href, 'http://osbtk.invalid').pathname;
    const op = path.split('/').filter(Boolean).pop() ?? '';
    const rawBody = init?.body;
    const body =
      typeof rawBody === 'object' && rawBody !== null && !Array.isArray(rawBody)
        ? (rawBody as unknown as Record<string, unknown>)
        : typeof rawBody === 'string' && rawBody.length > 0
          ? (JSON.parse(rawBody) as Record<string, unknown>)
          : {};
    const toResponse = (response: unknown): FetchResponse => {
      const payload = response ?? null;
      return jsonResponse(payload, isError(payload) ? 400 : 200, href);
    };
    const errorResponse = (error: unknown): FetchResponse => {
      const message = error instanceof Error ? error.message : String(error);
      return jsonResponse({ error: message }, 500, href);
    };
    const progress = (init as unknown as Record<PropertyKey, unknown>)[REQUEST_PROGRESS] as
      | ProgressCallback
      | undefined;
    try {
      const response = exec({ ...body, op }, progress);
      if (
        typeof response === 'object' &&
        response !== null &&
        typeof (response as PromiseLike<unknown>).then === 'function'
      ) {
        return Promise.resolve(response).then(toResponse, errorResponse);
      }
      return toResponse(response);
    } catch (error) {
      return errorResponse(error);
    }
  };
}

/**
 * A `FetchAPI` over the stateless native bridge (`osbtk_exec`): the non-runtime
 * surface - parsing, curves, easing, image, media, diagnostics, optimization,
 * helpers and the 3D bake.
 */
export function nativeFetch(): FetchAPI {
  return bridgeFetch((request, onProgress) => {
    resolveIO();
    const fields =
      typeof request === 'object' && request !== null && !Array.isArray(request)
        ? (request as Record<string, unknown>)
        : undefined;
    const op = fields?.op;
    const routed = withRequestFilesystem(request);
    if (typeof op === 'string' && isRawIoOp(op)) {
      reportHostProgress(onProgress, op, 'start', 0, 1);
      const raw = runRawIo(routed);
      reportHostProgress(onProgress, op, 'complete', 1, 1, undefined, true);
      return rawIoResponse(op, raw);
    }
    if (shouldUseNativeTransport(routed)) {
      return nativeRequest(routed, onProgress);
    }
    if (op === 'Media.exportStoryboardVideo' || op === 'Media.info') {
      const payload: Record<string, unknown> = { ...fields };
      delete payload.op;
      delete payload.filesystem;
      if (op === 'Media.exportStoryboardVideo') {
        return exportStoryboardVideo(payload as unknown as StoryboardVideoExportRequest, onProgress);
      }
      return mediaInfo(payload as unknown as MediaInfoRequest, onProgress);
    }
    if (
      op === 'Media.extractFrames' ||
      op === 'Media.encodeVideo' ||
      op === 'Media.extractAudio'
    ) {
      const payload: Record<string, unknown> = { ...fields };
      delete payload.op;
      delete payload.filesystem;
      if (op === 'Media.extractFrames') {
        return extractFrames(payload as unknown as ExtractFramesExportRequest, onProgress);
      }
      if (op === 'Media.encodeVideo') {
        return encodeVideo(payload as unknown as EncodeVideoExportRequest, onProgress);
      }
      return extractAudio(payload as unknown as ExtractAudioExportRequest, onProgress);
    }
    if (op === 'Media.findTools') {
      return findTools();
    }
    return native.invoke(routed, onProgress);
  });
}

/**
 * A `FetchAPI` over a live runtime handle's bridge (`osbtk_runtime_exec`): the
 * storyboard runtime surface (`Generator`/`Layer`/`Sprite` and the loaded audio).
 */
export function runtimeFetch(handle: {
  exec(request: unknown, onProgress?: ProgressCallback): unknown;
}): FetchAPI {
  return bridgeFetch((request, onProgress) =>
    handle.exec(withRequestFilesystem(request), onProgress)
  );
}

/** A `Configuration` whose transport is the stateless native bridge. */
export function nativeConfiguration(
  filesystem: RequestFilesystem = currentRequestFilesystem()
): Configuration {
  return new Configuration({
    fetchApi: nativeFetch(),
    middleware: [requestContextMiddleware(filesystem)],
  });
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

type RegisteredIOContext = ResolvedIOContext | 'native';

const ioHosts: Partial<Record<RegisteredIOContext, IOHostFactory>> = {};

/**
 * Installs the IO host of a context. The package entry points install theirs:
 * `@tochii/osb-sdk-js` installs both, `/node` installs the Node host plus the
 * in-memory browser host (for `filesystem: 'memory'`), `/native` installs only
 * the native FFI host (no WASM/browser fallback), and `/browser` installs the
 * browser host only.
 */
export function registerIOHost(context: RegisteredIOContext, create: IOHostFactory): void {
  ioHosts[context] = create;
}

function detectIOContext(): ResolvedIOContext {
  if (isNativeMode()) {
    requireNativeAddon();
    if (!ioHosts.native) {
      throw new Error(
        'No native IO host is installed; import `@tochii/osb-sdk-js/native`.'
      );
    }
    return 'native';
  }
  const detected: ResolvedIOContext = isNodeRuntime() ? 'node' : 'browser';
  if (ioHosts[detected]) return detected;
  return ioHosts.browser ? 'browser' : detected;
}

function createIO(context: RegisteredIOContext): IO {
  const create = ioHosts[context];
  if (!create) {
    throw new Error(
      `No ${context} IO host is installed; import \`@tochii/osb-sdk-js\` or \`@tochii/osb-sdk-js/${context}\`.`
    );
  }
  return create();
}

function createResolvedIO(context: ResolvedIOContext): IO {
  if (isNativeMode()) {
    if (context === 'browser') return createIO('browser');
    requireNativeAddon();
    if (!ioHosts.native) {
      throw new Error(
        'No native IO host is installed; import `@tochii/osb-sdk-js/native`.'
      );
    }
    return createIO('native');
  }
  return createIO(context);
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
export function resolveIO(context?: IOContext | 'native' | 'memory'): IO {
  const select = (resolved: ResolvedIOContext): IO => {
    sharedIO = createResolvedIO(resolved);
    requestContextState.filesystem = filesystemForContext(resolved);
    if (resolved === 'node') {
      (globalThis as { __osbtk_io_environment?: string }).__osbtk_io_environment = 'node';
    } else if (resolved === 'native') {
      (globalThis as { __osbtk_io_environment?: string }).__osbtk_io_environment = 'native';
    }
    return sharedIO;
  };
  if (context !== undefined) {
    const resolved: ResolvedIOContext =
      context === 'auto'
        ? detectIOContext()
        : context === 'browser' || context === 'memory'
          ? 'browser'
          : context === 'native'
            ? isNativeMode()
              ? 'native'
              : detectIOContext()
            : 'node';
    const io = select(resolved);
    resetSharedConfigurations();
    return io;
  }
  if (!sharedIO) {
    return select(detectIOContext());
  }
  return sharedIO;
}

/**
 * Resolves the IO host for a `filesystem` SDK option. `'memory'` uses the
 * in-memory browser host (which `/native` does not install), `'native'` resolves
 * the detected host, and an `IOContext` selects it explicitly.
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
  handle: { exec(request: unknown, onProgress?: ProgressCallback): unknown },
  filesystem: RequestFilesystem = currentRequestFilesystem()
): Configuration {
  return new Configuration({
    fetchApi: runtimeFetch(handle),
    middleware: [requestContextMiddleware(filesystem)],
  });
}

/** The client configuration and owned bridge lifecycle for a generated client superset. */
export interface ResolvedClientConfiguration {
  /** The generated client configuration used to build the API clients. */
  configuration: Configuration;
  /** Releases the owned runtime bridge, if this client created one. */
  dispose(): void;
}

interface OwnedRuntime {
  handle: native.Runtime | NativeRuntimeBridge;
  configuration: Configuration;
  dispose(): void;
}

interface FramedRuntime {
  dispose(): void;
}

const finalizer = new FinalizationRegistry<FramedRuntime>(handle => handle.dispose());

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
  let handle: native.Runtime | NativeRuntimeBridge | undefined;
  if (isNativeMode()) {
    requireNativeAddon();
    handle = createNativeBridgeRuntime(width, height);
  }
  const runtimeHandle = handle ?? new native.Runtime(width, height);
  const owned: OwnedRuntime = {
    handle: runtimeHandle,
    configuration: runtimeConfiguration(runtimeHandle),
    dispose: () => {
      finalizer.unregister(owned);
      runtimeHandle.dispose();
    },
  };
  finalizer.register(owned, runtimeHandle, owned);
  return { configuration: owned.configuration, dispose: owned.dispose };
}

/** The engine version from the active native or WASM transport. */
export function engineVersion(): string {
  resolveIO();
  const request = withRequestFilesystem({ op: 'Engine.version' });
  if (shouldUseNativeTransport(request)) {
    const result = nativeRequest(request) as { version?: string };
    if (typeof result.version === 'string') return result.version;
  }
  return (native.Stateless.Engine.version() as { version: string }).version;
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

/**
 * Runs an IO bridge request synchronously over the installed WASM host. This is
 * what every IO.*Sync client method calls: Rust/WASM executes synchronously,
 * and the JS IO helpers transform its byte payload into the expected data type.
 */
export function syncIOExec(request: unknown): unknown {
  resolveIO();
  const op = opOf(request);
  const progress = (request as { onProgress?: ProgressCallback } | null | undefined)?.onProgress;
  if (isRawIoOp(op)) {
    reportHostProgress(progress, op, 'start', 0, 1);
    const result = rawIoResponse(op, runRawIo(request));
    reportHostProgress(progress, op, 'complete', 1, 1, undefined, true);
    return result;
  }
  const routed = withRequestFilesystem(request);
  if (shouldUseNativeTransport(routed)) {
    return nativeRequest(routed, progress);
  }
  return native.invoke(routed, progress);
}
