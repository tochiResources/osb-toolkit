import * as native from '@tochii/osb-toolkit-native';

import { nativeConfiguration } from '../interceptor';
import { Configuration, HelpersAPI } from '../lib';
import {
  Audio,
  Diagnostics,
  Generator,
  Image,
  ImageGen,
  Line2d,
  Media,
  Mesh2d,
  Object2d,
  Object3d,
  Optimize,
  Orientation,
  Loop,
  Procedural,
  Scene2d,
  Scene3d,
  Subdivision,
  Text,
  TimelineContext,
  Triangle2d,
  World,
} from '../lib/client';
import { createHelpers, type Helpers } from './helpers';
import { createIO, type IO } from './io';

// The runtime SDK: the osbClient generated superset clients plus the
// conveniences OpenAPI cannot express (the effect `EffectGenerator`, the typed
// helper namespaces and the file-operations bridge). The osbClient clients are
// configurable and disposable; the `interceptor` remains the only transport
// seam.
export {
  Generator as GeneratorClient,
  Audio,
  Camera2d,
  Camera3d,
  Diagnostics,
  Generator,
  Image,
  ImageGen,
  Line2d,
  Line3d,
  Media,
  Mesh2d,
  Mesh3d,
  Node2d,
  Node3d,
  Object2d,
  Object3d,
  Optimize,
  Orientation,
  Loop,
  Procedural,
  Scene2d,
  Scene3d,
  Subdivision,
  Text,
  TimelineContext,
  Triangle2d,
  Triangle3d,
  World,
  Layer,
  Group,
  Sprite,
  Animation,
  Sample,
  Beatmap as BeatmapClient,
  ControlPoint as ControlPointClient,
  Helpers as HelpersClient,
} from '../lib/client';
export * from '../lib/client/options';
export * from '../lib/models';
export type { FetchAPI } from '../lib/runtime';
export type { Disposable } from '../lib/bridge';

export {
  createStoryboard,
  EffectGenerator,
  run,
  type StoryboardCallback,
  type StoryboardOptions,
} from './generator';
export * from './helpers';
export * from './io';

/**
 * The runtime SDK: the storyboarding runtime and the non-core libraries, each a
 * generated osbClient superset client (or a convenience over one).
 */
export interface Client {
  /** The native runtime version string. */
  version(): string;
  /** The shared motion-graphics helper namespaces. */
  helpers: Helpers;
  /** The generated osbClient Generator client. */
  generator: Generator;
  /** The audio library: FFT and the loaded audio. */
  audio: Audio;
  /** The diagnostics library: storyboard and mapset analysis. */
  diagnostics: Diagnostics;
  /** The optimization library: storyboard optimization and `.osb` round-trip. */
  optimize: Optimize;
  /** The 3D sprite orientation resolver. */
  orientation: Orientation;
  /** The signal loop detector. */
  loop: Loop;
  /** The image library: decode/encode and processing. */
  image: Image;
  /** The image-generation library: draw primitive shapes. */
  imageGen: ImageGen;
  /** The media library: probing, frame extraction/encoding and audio. */
  media: Media;
  /** The 2D scene library: bake a `Scene2d` into a storyboard. */
  scene2d: Scene2d;
  /** The 2D line value library. */
  line2d: Line2d;
  /** The 2D triangle value library. */
  triangle2d: Triangle2d;
  /** The 2D mesh value library. */
  mesh2d: Mesh2d;
  /** The 3D scene library: generate 2D command spans from a `Scene3d`. */
  scene3d: Scene3d;
  /** The world container library: host scenes, cameras and timelines. */
  world: World;
  /** The timeline context library: switchable mapsets and difficulties. */
  timelineContext: TimelineContext;
  /** The 2D object-value library. */
  object2d: Object2d;
  /** The 3D object-value library (including the parser). */
  object3d: Object3d;
  /** The sprite subdivision service. */
  subdivision: Subdivision;
  /** The procedural sprite service. */
  procedural: Procedural;
  /** The glyph-atlas text layout service. */
  text: Text;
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
    generator: new Generator(configuration),
    audio: new Audio(configuration),
    diagnostics: new Diagnostics(configuration),
    optimize: new Optimize(configuration),
    orientation: new Orientation(configuration),
    loop: new Loop(configuration),
    image: new Image(configuration),
    imageGen: new ImageGen(configuration),
    media: new Media(configuration),
    scene2d: new Scene2d(configuration),
    line2d: new Line2d(configuration),
    triangle2d: new Triangle2d(configuration),
    mesh2d: new Mesh2d(configuration),
    scene3d: new Scene3d(configuration),
    world: new World(configuration),
    timelineContext: new TimelineContext(configuration),
    object2d: new Object2d(configuration),
    object3d: new Object3d(configuration),
    subdivision: new Subdivision(configuration),
    procedural: new Procedural(configuration),
    text: new Text(configuration),
    io: createIO(),
  };
}

/** The default runtime SDK, bound to the stateless native bridge. */
export const osb: Client = createClient();
