import * as native from '@tochii/osb-toolkit-native';

import { nativeConfiguration } from '../interceptor';
import {
  AudioAPI,
  Configuration,
  DiagnosticsAPI,
  GeneratorAPI,
  HelpersAPI,
  ImageAPI,
  ImageGenAPI,
  Line2dAPI,
  MediaAPI,
  Mesh2dAPI,
  Object2dAPI,
  Object3dAPI,
  OptimizeAPI,
  OrientationAPI,
  LoopAPI,
  ProceduralAPI,
  Scene2dAPI,
  Scene3dAPI,
  SubdivisionAPI,
  TextAPI,
  TimelineContextAPI,
  Triangle2dAPI,
  WorldAPI,
} from '../lib';
import {
  Audio,
  Diagnostics,
  OsbGenerator as GeneratorClient,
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

// The runtime SDK: the osbClient generated clients plus the conveniences OpenAPI
// cannot express (the effect `OsbGenerator`/`OsbRuntime` lifetime scope, the typed
// helper namespaces and the file-operations bridge). The osbClient clients are the
// primary surface; the `interceptor` remains the only transport seam.
export {
  Audio,
  Diagnostics,
  Image,
  ImageGen,
  Line2d,
  Media,
  Mesh2d,
  Optimize,
  Orientation,
  Loop,
  Scene2d,
  Scene3d,
  TimelineContext,
  Triangle2d,
  World,
  Layer,
  Sprite,
  Procedural,
  Subdivision,
  Text,
} from '../lib/client';
export {
  Animation,
  Beatmap as BeatmapClient,
  Camera2d,
  Camera3d,
  ControlPoint as ControlPointClient,
  Line3d,
  Mesh3d,
  Node2d,
  Node3d,
  Object2d,
  Object3d,
  Sample,
  Triangle3d,
} from '../lib/client/runtime';
export { OsbGenerator as GeneratorClient, Helpers as HelpersClient } from '../lib/client';
export * from '../lib/client/options';
export * from '../lib/models';
export type { FetchAPI } from '../lib/runtime';

export {
  createStoryboard,
  OsbGenerator,
  OsbRuntime,
  run,
  type Disposable,
  type StoryboardCallback,
  type StoryboardOptions,
} from './generator';
export * from './helpers';
export * from './io';

/**
 * The runtime SDK: the storyboarding runtime and the non-core libraries, each a
 * osbClient generated client (or a convenience over one).
 */
export interface Client {
  /** The native runtime version string. */
  version(): string;
  /** The shared motion-graphics helper namespaces. */
  helpers: Helpers;
  /** The generated osbClient OsbGenerator value/factory client. */
  generator: GeneratorClient;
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
    generator: new GeneratorClient(new GeneratorAPI(configuration)),
    audio: new Audio(new AudioAPI(configuration)),
    diagnostics: new Diagnostics(new DiagnosticsAPI(configuration)),
    optimize: new Optimize(new OptimizeAPI(configuration)),
    orientation: new Orientation(new OrientationAPI(configuration)),
    loop: new Loop(new LoopAPI(configuration)),
    image: new Image(new ImageAPI(configuration)),
    imageGen: new ImageGen(new ImageGenAPI(configuration)),
    media: new Media(new MediaAPI(configuration)),
    scene2d: new Scene2d(new Scene2dAPI(configuration)),
    line2d: new Line2d(new Line2dAPI(configuration)),
    triangle2d: new Triangle2d(new Triangle2dAPI(configuration)),
    mesh2d: new Mesh2d(new Mesh2dAPI(configuration)),
    scene3d: new Scene3d(new Scene3dAPI(configuration)),
    world: new World(new WorldAPI(configuration)),
    timelineContext: new TimelineContext(new TimelineContextAPI(configuration)),
    object2d: new Object2d(new Object2dAPI(configuration)),
    object3d: new Object3d(new Object3dAPI(configuration)),
    subdivision: new Subdivision(new SubdivisionAPI(configuration)),
    procedural: new Procedural(new ProceduralAPI(configuration)),
    text: new Text(new TextAPI(configuration)),
    io: createIO(),
  };
}

/** The default runtime SDK, bound to the stateless native bridge. */
export const osb: Client = createClient();
