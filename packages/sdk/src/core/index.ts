import {
  Color,
  Command,
  Core,
  Curve,
  Easing,
  Keyframe,
  Origin,
  Parsing,
  Timeline,
} from '../lib/client';

// The `Core` subpath: the non-runtime static surfaces - math, curves, easing,
// the stateless parsers/converters and the pure helper class namespaces. It
// mirrors the runtime `client` entry and stays disjoint from the runtime by
// construction (no handles, no storyboard state).
export { Core, Curve, Parsing };
export * from '../lib/client/options';
export * from '../lib/models';
export type { FetchAPI } from '../lib/runtime';

/** The default pure helper classes bound to the stateless native bridge. */
export const CoreKeyframe = Keyframe;
export const CoreTimeline = Timeline;
export const CoreColor = Color;
export const CoreCommand = Command;
export const CoreOrigin = Origin;
export const CoreEasing = Easing;
