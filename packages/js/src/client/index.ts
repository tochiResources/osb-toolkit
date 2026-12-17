import * as native from '@tochii/osb-sdk-wasm/runtime';
import type { IOContext } from '@tochii/osb-sdk-wasm/types';

import { type Configuration } from '../generated';
import { resolveIO } from '../generated/bridge';
import {
  Beatmap,
  Camera2d,
  Camera3d,
  Color,
  Command,
  ControlPoint,
  Core,
  Curve,
  Diagnostics,
  Easing,
  IO,
  Image,
  ImageGen,
  Keyframe,
  Line2d,
  Line3d,
  Math,
  Media,
  Mesh2d,
  Mesh3d,
  Node2d,
  Node3d,
  Object2d,
  Object3d,
  Optimize,
  Orientation,
  Origin,
  OsuPlayfield,
  Loop,
  Parsing,
  StoryboardField,
  Procedural,
  Scene2d,
  Scene3d,
  Sprite2d,
  Sprite3d,
  Subdivision,
  Text,
  Timeline,
  TimelineContext,
  Triangle2d,
  Triangle3d,
  World,
} from '../generated/client';
import type { StoryboardOptions } from '../generated/client/options';
import { createStoryboardWithConfiguration, type StoryboardCallback } from './generator';
import { Helpers } from './helpers';

// The runtime SDK: the osbClient generated superset clients plus the
// conveniences OpenAPI cannot express (the effect `EffectGenerator`, the typed
// helper classes and the file-operations facade). The osbClient clients are
// configurable and disposable; the `interceptor` remains the only transport
// seam.
export {
  Beatmap,
  Camera2d,
  Camera3d,
  Diagnostics,
  Generator,
  IO,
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
  OsuPlayfield,
  Loop,
  Procedural,
  Scene2d,
  StoryboardField,
  Scene3d,
  Sprite2d,
  Sprite3d,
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
  ControlPoint,
} from '../generated/client';
export * from '../generated/client/options';
export * from '../generated/models';
export type { FetchAPI } from '../generated/runtime';
export type { Disposable } from '../generated/bridge';

export { createStoryboard, EffectGenerator, run, type StoryboardCallback } from './generator';
export * from './helpers';

/**
 * The runtime SDK: the storyboarding runtime factory, the stateless generated
 * clients and the typed helper/IO classes.
 */
export interface Client {
  /** The native runtime version string. */
  version(): string;
  /** The shared motion-graphics helper classes. */
  helpers: typeof Helpers;
  /** Creates a scoped storyboard generator using this client's configuration as fallback. */
  create<T>(callback: StoryboardCallback<T>): Promise<T>;
  /** Creates a scoped storyboard generator of the given width and default height. */
  create<T>(width: number, callback: StoryboardCallback<T>): Promise<T>;
  /** Creates a scoped storyboard generator of the given resolution. */
  create<T>(width: number, height: number, callback: StoryboardCallback<T>): Promise<T>;
  /** Creates a scoped storyboard generator with explicit options. */
  create<T>(options: StoryboardOptions, callback: StoryboardCallback<T>): Promise<T>;
  /** The beatmap query library: inspect metadata, timing and hit objects. */
  beatmap: typeof Beatmap;
  /** The 2D camera value library. */
  camera2d: typeof Camera2d;
  /** The 3D camera value library. */
  camera3d: typeof Camera3d;
  /** The color library: conversions, transforms and gradients. */
  color: typeof Color;
  /** The command library: select, transform and quantize commands. */
  command: typeof Command;
  /** The control-point query library. */
  controlPoint: typeof ControlPoint;
  /** The core math, easing and origin helpers. */
  core: typeof Core;
  /** The typed math library: scalar, vector, matrix, quaternion, box and color helpers. */
  math: typeof Math;
  /** The curve sampling and geometry library. */
  curve: typeof Curve;
  /** The diagnostics library: storyboard and mapset analysis. */
  diagnostics: typeof Diagnostics;
  /** The easing helper library. */
  easing: typeof Easing;
  /** The keyframe transform library. */
  keyframe: typeof Keyframe;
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
  /** The 3D line value library. */
  line3d: typeof Line3d;
  /** The 2D triangle value library. */
  triangle2d: typeof Triangle2d;
  /** The 3D triangle value library. */
  triangle3d: typeof Triangle3d;
  /** The 2D mesh value library. */
  mesh2d: typeof Mesh2d;
  /** The 3D mesh value library. */
  mesh3d: typeof Mesh3d;
  /** The 2D node value library. */
  node2d: typeof Node2d;
  /** The 3D node value library. */
  node3d: typeof Node3d;
  /** The 3D scene library: generate 2D command spans from a `Scene3d`. */
  scene3d: typeof Scene3d;
  /** The world container library: host scenes, cameras and timelines. */
  world: typeof World;
  /** The timeline context library: switchable mapsets and difficulties. */
  timelineContext: typeof TimelineContext;
  /** The timeline helper library. */
  timeline: typeof Timeline;
  /** The parser and serializer library for `.osu`/`.osb` input and archives. */
  parsing: typeof Parsing;
  /** The origin resolution library. */
  origin: typeof Origin;
  /** The osu! storyboard field constants and stateless convention operations. */
  storyboardField: typeof StoryboardField;
  /** The osu! playfield constants and stateless convention operations. */
  osuPlayfield: typeof OsuPlayfield;
  /** The abstract 2D sprite base class shared by 2D scene leaves. */
  sprite2d: typeof Sprite2d;
  /** The abstract 3D sprite base class shared by 3D scene leaves. */
  sprite3d: typeof Sprite3d;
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
  io: typeof IO;
}

/**
 * Builds the runtime client over a transport. Defaults to the shared stateless
 * native bridge; pass a `Configuration` (e.g. an HTTP one) to talk to
 * `osb-server` instead, and to use as the fallback configuration for `create`.
 */
export function createClient(configuration?: Configuration, context?: IOContext): Client {
  // Resolve and install the shared host-backed IO early for every library class.
  resolveIO(context);

  return {
    version: (): string => (native.Stateless.Core.version() as { version: string }).version,
    helpers: Helpers,
    create<T>(
      first: StoryboardOptions | StoryboardCallback<T> | number,
      second?: StoryboardCallback<T> | number,
      third?: StoryboardCallback<T>
    ): Promise<T> {
      return createStoryboardWithConfiguration(configuration, first, second, third);
    },
    beatmap: Beatmap,
    camera2d: Camera2d,
    camera3d: Camera3d,
    color: Color,
    command: Command,
    controlPoint: ControlPoint,
    core: Core,
    math: Math,
    curve: Curve,
    diagnostics: Diagnostics,
    easing: Easing,
    keyframe: Keyframe,
    optimize: Optimize,
    orientation: Orientation,
    loop: Loop,
    image: Image,
    imageGen: ImageGen,
    media: Media,
    scene2d: Scene2d,
    line2d: Line2d,
    line3d: Line3d,
    triangle2d: Triangle2d,
    triangle3d: Triangle3d,
    mesh2d: Mesh2d,
    mesh3d: Mesh3d,
    node2d: Node2d,
    node3d: Node3d,
    scene3d: Scene3d,
    world: World,
    timelineContext: TimelineContext,
    timeline: Timeline,
    parsing: Parsing,
    origin: Origin,
    storyboardField: StoryboardField,
    osuPlayfield: OsuPlayfield,
    sprite2d: Sprite2d,
    sprite3d: Sprite3d,
    object2d: Object2d,
    object3d: Object3d,
    subdivision: Subdivision,
    procedural: Procedural,
    text: Text,
    io: IO,
  };
}

/** The default runtime SDK, bound to the stateless native bridge. */
export const client: Client = createClient();
