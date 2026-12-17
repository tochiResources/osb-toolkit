import {
  Color,
  Command,
  Engine,
  Curve,
  Easing,
  Keyframe,
  Math,
  Origin,
  OsuPlayfield,
  Parsing,
  StoryboardField,
  Timeline,
} from '../generated/client';

// The `Core` subpath: the non-runtime static surfaces - math, curves, easing,
// the stateless parsers/converters and the pure helper class namespaces. It
// mirrors the runtime `client` entry and stays disjoint from the runtime by
// construction (no handles, no storyboard state).
export { Engine, Curve, Math, Parsing, Origin, StoryboardField, OsuPlayfield };
export * from '../generated/client/options';
export * from '../generated/models';
export type { FetchAPI } from '../generated/runtime';

/** The default pure helper classes bound to the stateless native bridge. */
export const EngineKeyframe = Keyframe;
export const EngineTimeline = Timeline;
export const EngineColor = Color;
export const EngineMath = Math;
export const EngineCommand = Command;
export const EngineOrigin = Origin;
export const EngineEasing = Easing;
export const EngineStoryboardField = StoryboardField;
export const EngineOsuPlayfield = OsuPlayfield;
export const CoreKeyframe = Keyframe;
export const CoreTimeline = Timeline;
export const CoreColor = Color;
export const CoreMath = Math;
export const CoreCommand = Command;
export const CoreOrigin = Origin;
export const CoreEasing = Easing;
export const CoreStoryboardField = StoryboardField;
export const CoreOsuPlayfield = OsuPlayfield;
