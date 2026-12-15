import {
  Color as ColorClient,
  Command as CommandClient,
  Core as CoreClient,
  Curve as CurveClient,
  Easing as EasingClient,
  Keyframe as KeyframeClient,
  Origin as OriginClient,
  Parsing as ParsingClient,
  Timeline as TimelineClient,
} from '../lib/client';

// The `Core` subpath: the non-runtime static surfaces - math, curves, easing,
// the stateless parsers/converters and the pure helper class namespaces. It
// mirrors the runtime `client` entry and stays disjoint from the runtime by
// construction (no handles, no storyboard state).
export {
  Core as CoreClient,
  Curve as CurveClient,
  Parsing as ParsingClient,
  Keyframe as KeyframeClient,
  Timeline as TimelineClient,
  Color as ColorClient,
  Command as CommandClient,
  Origin as OriginClient,
  Easing as EasingClient,
} from '../lib/client';
export * from '../lib/client/options';
export * from '../lib/models';
export type { FetchAPI } from '../lib/runtime';

/** The default `Core` static surface bound to the stateless native bridge. */
export const Core = CoreClient;

/** The default `Curve` static surface bound to the stateless native bridge. */
export const Curve = CurveClient;

/** The default `Parsing` static surface bound to the stateless native bridge. */
export const Parsing = ParsingClient;

/** The default pure helper classes bound to the stateless native bridge. */
export const CoreKeyframe = KeyframeClient;
export const CoreTimeline = TimelineClient;
export const CoreColor = ColorClient;
export const CoreCommand = CommandClient;
export const CoreOrigin = OriginClient;
export const CoreEasing = EasingClient;
