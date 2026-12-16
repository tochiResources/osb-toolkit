// `@tochii/osb-sdk-js` - the package entry point.
//
// The runtime SDK is exported as `client` from the `client` wrapper; the
// non-runtime `Core` subpath is re-exported from `core` (and is also available
// on its own at `@tochii/osb-sdk-js/core`). The generated client lives in
// `generated/` and the one hand-written transport seam in `interceptor.ts`.
export * from './client';
export * from './core';
export { FetchError, RequiredError, ResponseError } from './generated/runtime';
export type { BridgeExec } from './interceptor';
export {
  bridgeFetch,
  nativeConfiguration,
  nativeFetch,
  runtimeConfiguration,
  runtimeFetch,
} from './interceptor';
