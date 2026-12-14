import * as native from '@tochii/osb-toolkit-native';

import { nativeConfiguration } from '../interceptor';
import {
  AudioAPI,
  Configuration,
  DiagnosticsAPI,
  HelpersAPI,
  ImageAPI,
  ImageGenAPI,
  MediaAPI,
  OptimizeAPI,
  Scene2dAPI,
  Scene3dAPI,
} from '../lib';
import {
  Audio,
  Diagnostics,
  Image,
  ImageGen,
  Media,
  Optimize,
  Scene2d,
  Scene3d,
} from '../lib/client';
import { createHelpers, type Helpers } from './helpers';
import { createIO, type IO } from './io';

// The runtime SDK: the clean generated clients plus the conveniences OpenAPI
// cannot express (the effect `Generator`/`Runtime` lifetime scope, the typed
// helper namespaces and the file-operations bridge). The clean clients are the
// primary surface; the `interceptor` remains the only transport seam.
export {
  Audio,
  Diagnostics,
  Image,
  ImageGen,
  Media,
  Optimize,
  Scene2d,
  Scene3d,
  Layer,
  Sprite,
} from '../lib/client';
export { Generator as GeneratorClient, Helpers as HelpersClient } from '../lib/client';
export * from '../lib/client/options';
export * from '../lib/models';
export type { FetchAPI } from '../lib/runtime';

export { Generator, Runtime, run } from './generator';
export * from './helpers';
export * from './io';

/**
 * The runtime SDK: the storyboarding runtime and the non-core libraries, each a
 * clean generated client (or a convenience over one).
 */
export interface Client {
  /** The native runtime version string. */
  version(): string;
  /** The shared motion-graphics helper namespaces. */
  helpers: Helpers;
  /** The audio library: FFT and the loaded audio. */
  audio: Audio;
  /** The diagnostics library: storyboard and mapset analysis. */
  diagnostics: Diagnostics;
  /** The optimization library: storyboard optimization and `.osb` round-trip. */
  optimize: Optimize;
  /** The image library: decode/encode and processing. */
  image: Image;
  /** The image-generation library: draw primitive shapes. */
  imageGen: ImageGen;
  /** The media library: probing, frame extraction/encoding and audio. */
  media: Media;
  /** The 2D scene library: bake a `Scene2d` into a storyboard. */
  scene2d: Scene2d;
  /** The 3D scene library: generate 2D command spans from a `Scene3d`. */
  scene3d: Scene3d;
  /** The file-operations library (`osb-core`): the toolkit's filesystem API. */
  io: IO;
}

/**
 * Builds the runtime client over a transport. Defaults to the stateless native
 * bridge; pass a `Configuration` (e.g. an HTTP one) to talk to `osb-server`
 * instead.
 */
export function createClient(configuration: Configuration = nativeConfiguration()): Client {
  return {
    version: (): string => native.version(),
    helpers: createHelpers(new HelpersAPI(configuration)),
    audio: new Audio(new AudioAPI(configuration)),
    diagnostics: new Diagnostics(new DiagnosticsAPI(configuration)),
    optimize: new Optimize(new OptimizeAPI(configuration)),
    image: new Image(new ImageAPI(configuration)),
    imageGen: new ImageGen(new ImageGenAPI(configuration)),
    media: new Media(new MediaAPI(configuration)),
    scene2d: new Scene2d(new Scene2dAPI(configuration)),
    scene3d: new Scene3d(new Scene3dAPI(configuration)),
    io: createIO(),
  };
}

/** The default runtime SDK, bound to the stateless native bridge. */
export const osb: Client = createClient();
