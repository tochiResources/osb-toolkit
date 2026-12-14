import { nativeConfiguration } from '../interceptor';
import { Configuration, CoreAPI, CurveAPI, ParsingAPI } from '../lib';
import { Core as CoreClient, Curve as CurveClient, Parsing as ParsingClient } from '../lib/client';

// The `Core` subpath: the non-runtime surface - math, curves, easing and the
// stateless parsers/converters. It mirrors the runtime `client` entry and owns
// the generated `Core`, `Curve` and `Parsing` clean clients, so it stays
// disjoint from the runtime by construction (no handles, no storyboard state).
export { Core as CoreClient, Curve as CurveClient, Parsing as ParsingClient } from '../lib/client';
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

/** The default `Parsing` surface, bound to the stateless native bridge. */
export const Parsing: ParsingClient = createParsing();
