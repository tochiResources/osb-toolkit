/**
 * `@tochii/osb-toolkit-native/runtime` - the host-agnostic WASM runtime.
 *
 * It drives the same Rust engine as the other bindings and exposes the
 * generated stateless bridge API plus the live `Runtime` class. Context-specific
 * filesystem hosts live in the `node/io` and `browser/io` subpaths.
 */
import { createNativeRuntime, type Json } from './wasm.js';

export { invoke } from './wasm.js';
export type { Json } from './wasm.js';
export * from './stateless.js';

export interface Disposable {
  dispose(): void;
}

export interface SpriteHandle {
  layer: number;
  sprite: number;
}

/** A live runtime (storyboard + context) - the storyboard API. */
export class Runtime implements Disposable {
  private readonly inner: ReturnType<typeof createNativeRuntime>;
  private disposed = false;

  constructor(width = 640, height = 480) {
    this.inner = createNativeRuntime(width, height);
  }

  /** Whether {@link dispose} has released the underlying native runtime. */
  get isDisposed(): boolean {
    return this.disposed;
  }

  /** Runs a JSON request against this runtime. */
  exec(request: Json): Json {
    return JSON.parse(this.inner.exec(JSON.stringify(request))) as Json;
  }

  /** Creates a sprite and returns its `{ layer, sprite }` handle. */
  createSprite(layer: string, path: string, origin = 4): SpriteHandle {
    return this.exec({ op: 'Layer.createSprite', layer, path, origin }) as SpriteHandle;
  }

  /** Releases the underlying native runtime. Safe to call more than once. */
  dispose(): void {
    if (this.disposed) {
      return;
    }
    this.disposed = true;
    this.inner.free();
  }
}
