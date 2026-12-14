import { nativeConfiguration } from '../interceptor';
import {
  ColorAPI,
  CommandAPI,
  Configuration,
  CoreAPI,
  CurveAPI,
  EasingAPI,
  KeyframeAPI,
  OriginAPI,
  ParsingAPI,
  TimelineAPI,
} from '../lib';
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

// The `Core` subpath: the non-runtime surface - math, curves, easing, the
// stateless parsers/converters and the pure helper class namespaces. It mirrors
// the runtime `client` entry and stays disjoint from the runtime by construction
// (no handles, no storyboard state).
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

/** Builds the `Core` surface over a transport (defaults to the native bridge). */
export function createCore(configuration: Configuration = nativeConfiguration()): CoreClient {
  return new CoreClient(new CoreAPI(configuration));
}

/** Builds the `Curve` surface over a transport (defaults to the native bridge). */
export function createCurve(configuration: Configuration = nativeConfiguration()): CurveClient {
  return new CurveClient(new CurveAPI(configuration));
}

/** Builds the `Parsing` surface over a transport (defaults to the native bridge). */
export function createParsing(configuration: Configuration = nativeConfiguration()): ParsingClient {
  return new ParsingClient(new ParsingAPI(configuration));
}

/** The default `Core` surface, bound to the stateless native bridge. */
export const Core: CoreClient = createCore();

/** The default `Curve` surface, bound to the stateless native bridge. */
export const Curve: CurveClient = createCurve();

/** Builds the keyframe helper surface. */
export function createKeyframe(
  configuration: Configuration = nativeConfiguration()
): KeyframeClient {
  return new KeyframeClient(new KeyframeAPI(configuration));
}

/** Builds the timeline helper surface. */
export function createTimeline(
  configuration: Configuration = nativeConfiguration()
): TimelineClient {
  return new TimelineClient(new TimelineAPI(configuration));
}

/** Builds the color helper surface. */
export function createColor(configuration: Configuration = nativeConfiguration()): ColorClient {
  return new ColorClient(new ColorAPI(configuration));
}

/** Builds the command helper surface. */
export function createCommand(
  configuration: Configuration = nativeConfiguration()
): CommandClient {
  return new CommandClient(new CommandAPI(configuration));
}

/** Builds the origin helper surface. */
export function createOrigin(configuration: Configuration = nativeConfiguration()): OriginClient {
  return new OriginClient(new OriginAPI(configuration));
}

/** Builds the easing helper surface. */
export function createEasing(configuration: Configuration = nativeConfiguration()): EasingClient {
  return new EasingClient(new EasingAPI(configuration));
}

/** The default `Parsing` surface, bound to the stateless native bridge. */
export const Parsing: ParsingClient = createParsing();

/** The default pure helper classes, bound to the stateless native bridge. */
export const CoreKeyframe: KeyframeClient = createKeyframe();
export const CoreTimeline: TimelineClient = createTimeline();
export const CoreColor: ColorClient = createColor();
export const CoreCommand: CommandClient = createCommand();
export const CoreOrigin: OriginClient = createOrigin();
export const CoreEasing: EasingClient = createEasing();
