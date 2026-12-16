import * as native from '@tochii/osb-toolkit-native/runtime';

import { nativeConfiguration } from '../interceptor';
import { Configuration, HelpersAPI } from '../lib';
import {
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
  Camera2d as Camera2dClient,
  Camera3d as Camera3dClient,
  Diagnostics,
  Generator,
  Image,
  ImageGen,
  Line2d as Line2dClient,
  Line3d,
  Media,
  Mesh2d as Mesh2dClient,
  Mesh3d,
  Node2d as Node2dClient,
  Node3d as Node3dClient,
  Object2d,
  Object3d,
  Optimize,
  Orientation,
  Loop,
  Procedural,
  Scene2d as Scene2dClient,
  Scene3d as Scene3dClient,
  Subdivision,
  Text,
  TimelineContext as TimelineContextClient,
  Triangle2d as Triangle2dClient,
  Triangle3d,
  World as WorldClient,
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
  /** Releases the runtime resources owned by this client. */
  dispose(): void;
  /** The diagnostics library: storyboard and mapset analysis. */
  diagnostics: typeof Diagnostics;
  /** The optimization library: storyboard optimization and `.osb` round-trip. */
  optimize: typeof Optimize;
  /** The 3D sprite orientation resolver. */
  orientation: typeof Orientation;
  /** The signal loop detector. */
  loop: typeof Loop;
  /** The image library: decode/encode and processing. */
  image: typeof Image;
  /** The image-generation library: draw primitive shapes. */
  imageGen: typeof ImageGen;
  /** The media library: probing, frame extraction/encoding and audio. */
  media: typeof Media;
  /** The 2D scene library: bake a `Scene2d` into a storyboard. */
  scene2d: typeof Scene2d;
  /** The 2D line value library. */
  line2d: typeof Line2d;
  /** The 2D triangle value library. */
  triangle2d: typeof Triangle2d;
  /** The 2D mesh value library. */
  mesh2d: typeof Mesh2d;
  /** The 3D scene library: generate 2D command spans from a `Scene3d`. */
  scene3d: typeof Scene3d;
  /** The world container library: host scenes, cameras and timelines. */
  world: typeof World;
  /** The timeline context library: switchable mapsets and difficulties. */
  timelineContext: typeof TimelineContext;
  /** The 2D object-value library. */
  object2d: typeof Object2d;
  /** The 3D object-value library (including the parser). */
  object3d: typeof Object3d;
  /** The sprite subdivision service. */
  subdivision: typeof Subdivision;
  /** The procedural sprite service. */
  procedural: typeof Procedural;
  /** The glyph-atlas text layout service. */
  text: typeof Text;
  /** The file-operations library (`osb-core`): the toolkit's filesystem API. */
  io: IO;
}

/**
 * Builds the runtime client over a transport. Defaults to the stateless native
 * bridge; pass a `Configuration` (e.g. an HTTP one) to talk to `osb-server`
 * instead.
 */
export function createClient(configuration: Configuration = nativeConfiguration()): Client {
  const generator = new Generator(configuration);
  return {
    version: (): string => (native.Stateless.Core.version() as { version: string }).version,
    helpers: createHelpers(new HelpersAPI(configuration)),
    generator,
    dispose: (): void => {
      generator.dispose();
    },
    diagnostics: Diagnostics,
    optimize: Optimize,
    orientation: Orientation,
    loop: Loop,
    image: Image,
    imageGen: ImageGen,
    media: Media,
    scene2d: Scene2d,
    line2d: Line2d,
    triangle2d: Triangle2d,
    mesh2d: Mesh2d,
    scene3d: Scene3d,
    world: World,
    timelineContext: TimelineContext,
    object2d: Object2d,
    object3d: Object3d,
    subdivision: Subdivision,
    procedural: Procedural,
    text: Text,
    io: createIO(),
  };
}

/** The default runtime SDK, bound to the stateless native bridge. */
export const client: Client = createClient();
