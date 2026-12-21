// The SDK surface shared by every entry point (`.`, `/node`, `/native`,
// `/browser`). It installs no IO host: each entry point installs its own, so a
// browser bundle never ships the Node host.
//
// The runtime SDK is exported as `client` from the `client` wrapper; the
// non-runtime `Core` subpath is re-exported from `core/api` (and is also
// available on its own at `@tochii/osb-sdk-js/core`). The generated client lives
// in `generated/` and the one hand-written transport seam in `interceptor.ts`.
import { createClient } from './client';

export * from './client';

/** The default runtime SDK, bound to the stateless native bridge. */
export const client = createClient();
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
} from './core/api';
export { FetchError, RequiredError, ResponseError } from './generated/runtime';
export type { BridgeExec } from './interceptor';
export {
  bridgeFetch,
  nativeConfiguration,
  nativeFetch,
  runtimeConfiguration,
  runtimeFetch,
} from './interceptor';
