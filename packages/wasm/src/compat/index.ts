/**
 * `@tochii/osb-sdk-wasm/compat` - the runtime on the WebAssembly 1.0 (MVP)
 * build, for engines that predate the post-MVP features the default build uses
 * (Node 12-16, such as Adobe CEP 10 and 11 panels).
 *
 * It exposes the same API as `@tochii/osb-sdk-wasm/runtime`. Import it before
 * the first runtime call; the main entry never imports it, so the full build's
 * consumers do not ship it.
 */
import { selectWasmBuild } from '../runtime/wasm.js';

selectWasmBuild('compat');

export * from '../runtime/index.js';
