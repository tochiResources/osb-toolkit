// `@tochii/osb-sdk-js` - the package entry point.
//
// The runtime SDK is exported as `client` from the `client` wrapper; the
// non-runtime `Core` subpath is re-exported from `core` (and is also available
// on its own at `@tochii/osb-sdk-js/core`). The generated client lives in
// `generated/` and the one hand-written transport seam in `interceptor.ts`.
export * from './client';
// Re-export the stateless surface explicitly: `client` already re-exports the
// generated models/options, and star-exporting `core` as well would make shared
// names (such as `Beatmap` or `Scene2d`) ambiguous in both JS and `.d.ts` output.
export {
  Engine,
  EngineColor,
  EngineCommand,
  EngineEasing,
  EngineKeyframe,
  EngineMath,
  EngineOrigin,
  EngineOsuPlayfield,
  EngineStoryboardField,
  EngineTimeline,
  Origin,
  CoreColor,
  CoreCommand,
  CoreEasing,
  CoreKeyframe,
  CoreMath,
  CoreVector2,
  CoreVector3,
  CoreVector4,
  CoreMatrix4,
  CoreQuaternion,
  CoreBox2,
  CoreOrigin,
  CoreOsuPlayfield,
  CoreStoryboardField,
  CoreTimeline,
  Curve,
  Parsing,
} from './core';
export { FetchError, RequiredError, ResponseError } from './generated/runtime';
export type { BridgeExec } from './interceptor';
export {
  bridgeFetch,
  nativeConfiguration,
  nativeFetch,
  runtimeConfiguration,
  runtimeFetch,
} from './interceptor';
