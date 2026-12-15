// Runtime and authoring tour for the osbClient TypeScript SDK.
//
// Covers the live runtime, every runtime/tag client, typed handles, scene
// value factories, beatmap queries, transactions, and generator context
// operations. File-backed operations are exercised with temporary files.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime-and-authoring.ts

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import {
  Animation,
  BeatmapClient,
  Camera2d,
  Camera3d,
  ControlPointClient,
  Easing,
  Line2d,
  Line3d,
  Mesh2d,
  Mesh3d,
  Node2d,
  Node3d,
  Object2d,
  Object3d,
  OsbLayer,
  OsbLoopType,
  OsbOrigin,
  ParameterType,
  Runtime,
  Sample,
  SceneKind,
  Sprite,
  Sprite2d,
  Sprite3d,
  Triangle2d,
  Triangle3d,
  nativeConfiguration,
  osb,
} from '@tochii/osb-sdk-js';
import {
  BeatmapAPI,
  Camera2dAPI,
  Camera3dAPI,
  ControlPointAPI,
  Line2dAPI,
  Line3dAPI,
  Mesh2dAPI,
  Mesh3dAPI,
  Node2dAPI,
  Node3dAPI,
  Object2dAPI,
  Object3dAPI,
  Sprite2dAPI,
  Sprite3dAPI,
  Triangle2dAPI,
  Triangle3dAPI,
} from '@tochii/osb-sdk-js/lib';

/** Runs a filesystem-backed operation, capturing host limitations (e.g. WASM). */
async function attempt<T>(
  label: string,
  run: () => Promise<T>
): Promise<T | { unavailable: string }> {
  try {
    return await run();
  } catch (error) {
    return { unavailable: `${label}: ${error instanceof Error ? error.message : String(error)}` };
  }
}

const OSU = `osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Runtime Tour
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0
2000,-50,4,2,1,100,0,0

[HitObjects]
256,192,1000,1,0
`;

function writeWav(path: string): void {
  const sampleRate = 8000;
  const samples = 800;
  const bytes = new Uint8Array(44 + samples * 2);
  const view = new DataView(bytes.buffer);
  const writeString = (offset: number, text: string) => {
    for (let i = 0; i < text.length; i += 1) bytes[offset + i] = text.charCodeAt(i);
  };
  writeString(0, 'RIFF');
  view.setUint32(4, 36 + samples * 2, true);
  writeString(8, 'WAVEfmt ');
  view.setUint32(16, 16, true);
  view.setUint16(20, 1, true);
  view.setUint16(22, 1, true);
  view.setUint32(24, sampleRate, true);
  view.setUint32(28, sampleRate * 2, true);
  view.setUint16(32, 2, true);
  view.setUint16(34, 16, true);
  writeString(36, 'data');
  view.setUint32(40, samples * 2, true);
  for (let i = 0; i < samples; i += 1) {
    const value = Math.round(Math.sin((i / sampleRate) * 2 * Math.PI * 440) * 12000);
    view.setInt16(44 + i * 2, value, true);
  }
  osb.io.write(path, bytes);
}

async function main(): Promise<void> {
  const root = join(tmpdir(), `osbtk-ts-runtime-${Date.now()}`);
  osb.io.createDirAll(root);
  const wavPath = join(root, 'tone.wav');
  writeWav(wavPath);
  const osuPath = join(root, 'map.osu');
  osb.io.writeText(osuPath, OSU);
  const projectFile = join(root, 'project.txt');
  osb.io.writeText(projectFile, 'project metadata');

  const runtime = new Runtime(640, 480);
  try {
    // Generator context and metadata.
    const context = await runtime.generator.configureContext({
      name: 'ExampleEffect',
      baseName: 'map',
      storyboardFolder: 'sb',
      multithreaded: false,
      randomSeed: 42,
      projectPath: root,
      mapsetPath: root,
    });
    const info = await runtime.generator.contextInfo();
    await runtime.generator.log('runtime example');
    await runtime.generator.log({ text: 'second line' });
    const logText = await runtime.generator.logText();
    await runtime.generator.setLog({ text: 'reset' });
    await runtime.generator.addDependency('dep.txt');
    const watched = await runtime.generator.isWatched('dep.txt');
    const seeded = await runtime.generator.seed(123);
    const seed = await runtime.generator.randomSeed();
    const random = await runtime.generator.random({ max: 10, min: 0 });
    const randomInt = await runtime.generator.randomInt({ max: 10, min: 0 });
    const audioDuration = await attempt('Generator.loadAudio', () =>
      runtime.generator.loadAudio(wavPath)
    );
    const fft = await runtime.generator.getFft({ time: 0, magnitudes: 4 });
    const fftFrequency = await runtime.generator.getFftFrequency({ customFrequency: 800 });
    const projectText = await attempt('Generator.readProjectFile', () =>
      runtime.generator.readProjectFile(projectFile)
    );

    // Mapset/beatmap context queries.
    const loaded = await runtime.generator.loadBeatmap({ text: OSU });
    const loadedFile = await attempt('Generator.loadBeatmapFile', () =>
      runtime.generator.loadBeatmapFile(osuPath)
    );
    const beatmapCount = await runtime.generator.beatmapCount();
    const beatmaps = await runtime.generator.beatmaps();
    const selected = await runtime.generator.selectBeatmap('Normal');
    const beatmap = await runtime.generator.getBeatmap('Normal');
    const activeBeatmap = await runtime.generator.beatmap();
    const hitObjects = await runtime.generator.hitObjects();
    const controlPoints = await runtime.generator.controlPoints();
    const timingPoints = await runtime.generator.timingPoints();
    const timingTicks = await runtime.generator.timingTicks({
      startTime: 0,
      endTime: 2000,
      snapDivisor: 4,
    });
    const timingPointAt = await runtime.generator.timingPointAt(1000);
    const controlPointAt = await runtime.generator.controlPointAt(1000);

    // Beatmap and control-point osbClient clients (constructed over the bridge).
    const configuration = nativeConfiguration();
    const beatmapClient = new BeatmapClient(new BeatmapAPI(configuration));
    const beatmapInfo = await beatmapClient.info({ beatmap });
    const beatmapDifficulty = await beatmapClient.difficultyRange({
      difficulty: 5,
      max: 10,
      mid: 6,
      min: 4,
    });
    const bpmAt = await beatmapClient.bpmAt({ beatmap, time: 1000 });
    const beatDurationAt = await beatmapClient.beatDurationAt({ beatmap, time: 1000 });
    const beatmapControlPoint = await beatmapClient.controlPointAt({ beatmap, time: 1000 });
    const beatmapControlPoints = await beatmapClient.controlPoints({ beatmap });
    const beatmapTimingPoint = await beatmapClient.timingPointAt({ beatmap, time: 1000 });
    const beatmapTimingPoints = await beatmapClient.timingPoints({ beatmap });
    const beatmapHitObjects = await beatmapClient.hitObjects({ beatmap });
    const beatmapHitObjectCount = await beatmapClient.hitObjectCount({ beatmap });
    const beatmapTicks = await beatmapClient.timingTicks({
      beatmap,
      startTime: 0,
      endTime: 1000,
      snapDivisor: 4,
    });
    const controlPointClient = new ControlPointClient(new ControlPointAPI(configuration));
    const cpBpm = await controlPointClient.bpm({ controlPoint: beatmap.timingPoints[0]! });
    const cpInherited = await controlPointClient.isInherited({
      controlPoint: beatmap.timingPoints[0]!,
    });

    // Sprite / animation / sample handles and command editing.
    const foreground = await runtime.layer('Foreground');
    const sprite = await foreground.createSprite('sb/dot.png', OsbOrigin.Centre, {
      x: 320,
      y: 240,
    });
    await sprite.command('move', 0, 1000, Easing.OutQuad, { x: 0, y: 0 }, { x: 100, y: 0 });
    await sprite.command({
      kind: 'fade',
      startTime: 0,
      endTime: 1000,
      easing: Easing.None,
      start: 0,
      end: 1,
      cubicBezier: [0.42, 0, 0.58, 1],
    });
    await sprite.move(Easing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 200, y: 0 });
    await sprite.moveX(0, 10);
    await sprite.moveY(0, 20);
    await sprite.scale(0, 1.2);
    await sprite.scaleVec(Easing.None, 0, 1000, { x: 1, y: 1 }, { x: 2, y: 2 });
    await sprite.rotate(0, 0.5);
    await sprite.fade(0, 1);
    await sprite.color(0, { r: 1, g: 1, b: 1, a: 1 });
    await sprite.colorHsb(0, { r: 1, g: 0, b: 0, a: 1 });
    await sprite.anchor(0, { x: 10, y: 10 });
    await sprite.additive(0, 500);
    await sprite.flipH(0, 500);
    await sprite.flipV(0, 500);
    await sprite.parameter(Easing.None, 0, 500, ParameterType.Additive);
    await sprite.startLoopGroup(1000, 2);
    await sprite.fade(0, 1);
    await sprite.endGroup();
    await sprite.startTriggerGroup('Passing', 1000, 2000, 1);
    await sprite.fade(0, 1);
    await sprite.endGroup();
    const state = await sprite.stateAt(500);
    const spriteInfo = await sprite.info();
    const spriteCommands = await sprite.commands();
    const spriteStats = await sprite.commandStats();
    const spriteTimeRange = await sprite.timeRange();
    const active = await sprite.isActive(500);
    const inBounds = await sprite.inScreenBounds({ size: { x: 100, y: 100 }, time: 500 });
    const initialState = await sprite.setInitialState({
      name: 'Dot',
      position: { x: 320, y: 240 },
      exclude: false,
    });
    await sprite.setName('DotRenamed');
    await sprite.setExclude(false);
    await sprite.writeOsb({ exportSettings: { numberPrecision: 3 } });
    await sprite.clearCommands({ kind: 'fade', cleanCut: true, fromTime: 0, toTime: 500 });
    await sprite.clearAllCommands();
    const anchor = await sprite.anchorAt(0);
    await sprite.setAnchor(anchor);
    const positionAt = await sprite.positionAt(0);
    const scaleAt = await sprite.scaleAt(0);
    const rotateAt = await sprite.rotationAt(0);
    const opacityAt = await sprite.opacityAt(0);
    const colorAt = await sprite.colorAt(0);
    const additiveAt = await sprite.additiveAt(0);
    const flipHAt = await sprite.flipHAt(0);
    const flipVAt = await sprite.flipVAt(0);

    const animation = await foreground.createAnimation({
      path: 'sb/frame.png',
      frames: 4,
      frameDelay: 50,
      loopType: OsbLoopType.LoopForever,
      origin: OsbOrigin.Centre,
      position: { x: 100, y: 100 },
    });
    const animationEnd = await animation.endTime();
    const animationFrame = await animation.frameAt(100);
    const animationInfo = await animation.info();
    const loopDuration = await animation.loopDuration();
    const texturePath = await animation.texturePathAt(100);

    const sample = await foreground.createSample('audio/hit.wav', 500, 80);
    const sampleInfo = await sample.info();
    await sample.setExclude(false);
    const sampleLine = await sample.writeOsb({ exportSettings: { numberPrecision: 2 } });

    // Layer operations and nested segments.
    const sprites = await foreground.sprites();
    const samples = await foreground.samples();
    const indexesBefore = await foreground.indexes();
    await foreground.moveToTop();
    await foreground.moveToBottom();
    await foreground.reverseDepth(true);
    await foreground.changePosition(OsbLayer.Foreground);
    const segment = await foreground.createSegment();
    await segment.addIndex(2);
    const segmentIndexes = await segment.indexes();
    const cleaned = await foreground.clean();
    const discardedSprite = await foreground.discardSprite(animationInfo.sprite);
    const segmentChild = await segment.createSprite('sb/segment.png', OsbOrigin.Centre);
    const segmentChildInfo = await segmentChild.info();
    const discardedLayerCount = await segment.discard();

    // Sprite / animation class guards and direct Sample.create on the
    // runtime-bound handle.
    const sample2 = await sample.create('audio/hit.wav', 750, 70, 'Foreground');
    const guards = [
      Animation.instanceOf(animation),
      Sample.instanceOf(sample),
      Sprite.instanceOf(sprite),
      Sample.instanceOf(sample2),
    ];

    // Transactions.
    runtime.beginTransaction();
    await foreground.createSprite('sb/temporary.png', OsbOrigin.Centre);
    const rolledBack = runtime.rollbackTransaction();
    runtime.beginTransaction();
    await foreground.createSprite('sb/committed.png', OsbOrigin.Centre);
    const committed = runtime.commitTransaction();
    await runtime.generator.beginTransaction();
    await runtime.generator.rollbackTransaction();
    await runtime.generator.beginTransaction();
    await runtime.generator.commitTransaction();

    // 2D/3D value factories and osbClient clients.
    const sprite2d = await new Sprite2d(new Sprite2dAPI(configuration)).create({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const triangle2d = await new Triangle2d(new Triangle2dAPI(configuration)).create({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const line2d = await new Line2d(new Line2dAPI(configuration)).create({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    const mesh2d = await new Mesh2d(new Mesh2dAPI(configuration)).create({
      texturePath: 'sb/mesh.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const sprite3d = await new Sprite3d(new Sprite3dAPI(configuration)).create({
      texturePath: 'sb/3d.png',
      origin: 4,
    });
    const triangle3d = await new Triangle3d(new Triangle3dAPI(configuration)).create({
      texturePath: 'sb/tri3d.png',
    });
    const line3d = new Line3d(new Line3dAPI(configuration));
    const line3dNode = await line3d.create({ texturePath: 'sb/body3d.png' });
    const line3dEx = await line3d.createEx({
      texturePath: 'sb/body3d.png',
      edgeSprite: 'sb/edge.png',
      capSprite: 'sb/cap.png',
      startThickness: 1,
      endThickness: 3,
      orientedCaps: true,
    });
    const mesh3d = await new Mesh3d(new Mesh3dAPI(configuration)).create({ name: 'mesh' });

    const node2dClient = new Node2d(new Node2dAPI(configuration));
    const node2d = await node2dClient.create({ layer: OsbLayer.Foreground, name: 'root' });
    const node2dWithChild = await node2dClient.addChild({ child: sprite2d, node: node2d });
    const node2dRange = await node2dClient.timeRange({ node: node2dWithChild });
    const object2d = new Object2d(new Object2dAPI(configuration));
    const object2dWithChild = await object2d.addChild({ child: sprite2d, node: node2d });
    const object2dState = await object2d.stateAt({ node: object2dWithChild, time: 0 });

    const node3dClient = new Node3d(new Node3dAPI(configuration));
    const node3d = await node3dClient.create({ name: 'root3d', layer: OsbLayer.Foreground });
    const node3dWithChild = await node3dClient.addChild({ child: sprite3d, node: node3d });
    const node3dRange = await node3dClient.timeRange({ node: node3dWithChild });
    const object3d = new Object3d(new Object3dAPI(configuration));
    const object3dWithChild = await object3d.addChild({ child: sprite3d, node: node3d });
    const object3dState = await object3d.stateAt({ node: object3dWithChild, time: 0 });
    const flipped = await object3d.rotationFlip({ state: object3dState, flip: true });
    const parsedObj = await object3d.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
    const parsedStl = await attempt('Object3d.parseStl', () => object3d.parseStl([0]));
    const gltfJson = JSON.stringify({
      asset: { version: '2.0' },
      scenes: [{ nodes: [0] }],
      nodes: [{ mesh: 0 }],
      meshes: [{ primitives: [{ attributes: { POSITION: 0 } }] }],
      buffers: [
        {
          byteLength: 36,
          uri: 'data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA==',
        },
      ],
      bufferViews: [{ buffer: 0, byteOffset: 0, byteLength: 36 }],
      accessors: [{ bufferView: 0, componentType: 5126, count: 3, type: 'VEC3' }],
    });
    const parsedGltf = await attempt('Object3d.parseGltf', () =>
      object3d.parseGltf([...new TextEncoder().encode(gltfJson)])
    );

    const camera2d = new Camera2d(new Camera2dAPI(configuration));
    const camera2dValue = await camera2d.create();
    void camera2dValue;
    const camera2dState = await camera2d.stateAt({
      camera: {
        position: { keys: [{ time: 0, value: [0, 0] }] },
        zoom: { keys: [{ time: 0, value: [1, 1] }] },
        rotation: { keys: [{ time: 0, value: [0] }] },
        anchor: { keys: [{ time: 0, value: [0, 0] }] },
      },
      time: 0,
    });
    const camera3d = new Camera3d(new Camera3dAPI(configuration));
    const camera3dValue = await camera3d.create();
    const camera3dState = await camera3d.stateAt({ camera: camera3dValue, time: 0 });
    const screen = await camera3d.toScreenSpace({
      camera: camera3dState,
      point: { x: 0, y: 0, z: 0 },
      transform: camera3dState.viewProjection,
    });
    const linearZ = await camera3d.linearizeZ({ camera: camera3dState, z: 0.5 });
    const cameraOpacity = await camera3d.opacityAt({ camera: camera3dState, distance: 5 });

    // Generator scene value factories (stateless client) then live bake.
    const genSprite = await osb.generator.createSprite({
      dimension: SceneKind.Scene2d,
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const genLine = await osb.generator.createLine({ texturePath: 'sb/line.png' });
    const genTriangle = await osb.generator.createTriangle({ texturePath: 'sb/tri.png' });
    const genMesh = await osb.generator.createMesh({ name: 'mesh' });
    const genNode = await osb.generator.createNode({ dimension: SceneKind.Scene3d, name: 'root' });
    const genCamera = await osb.generator.createCamera({ dimension: SceneKind.Scene3d });
    const scene2d = await osb.generator.createScene(SceneKind.Scene2d);
    const world = await osb.generator.createWorld(SceneKind.Scene3d);
    const generatedScene = await osb.generator.generateScene({
      scene2d: {
        root: {
          name: 'root',
          children: [{ sprite: { texturePath: 'sb/dot.png', origin: OsbOrigin.Centre } }],
        },
      },
    });
    const generated = await runtime.generator.generate();
    const layerHandle = await runtime.generator.layerHandle('Foreground');
    const segmentHandle = await runtime.generator.createSegment({ parent: { layer: layerHandle } });
    const createdLayer = await runtime.generator.createLayer('Overlay');
    const gotLayer = await runtime.generator.getLayer('Overlay');
    const imported = await runtime.generator.importOsb(
      '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n'
    );
    const storyboard = await runtime.generator.storyboard();
    const spriteCount = await runtime.generator.spriteCount();
    const audioDuration2 = await runtime.generator.audioDuration();
    const generatorFftFrequency = await runtime.generator.getFftFrequency({
      customFrequency: 1000,
    });
    const mapset = await attempt('Generator.loadMapset', () => runtime.generator.loadMapset(root));
    const mapsetFile = await attempt('Generator.readMapsetFile', () =>
      runtime.generator.readMapsetFile('map.osu')
    );
    const mapsetBitmap = await attempt('Generator.getMapsetBitmap', () =>
      runtime.generator.getMapsetBitmap('bg.png')
    );
    const projectBitmap = await attempt('Generator.getProjectBitmap', () =>
      runtime.generator.getProjectBitmap(projectFile)
    );
    const anyBitmap = await attempt('Generator.getBitmap', () =>
      runtime.generator.getBitmap(projectFile)
    );

    console.log({
      version: osb.version(),
      context: context.name,
      info: info.name,
      logText: logText,
      watched,
      seeded: seeded.seed,
      seed: seed.seed,
      random,
      randomInt: randomInt.value,
      audioDuration: typeof audioDuration === 'number' ? audioDuration : audioDuration.unavailable,
      fftBins: fft.magnitudes.length,
      fftFrequency,
      projectText,
      beatmap: {
        loaded: loaded.hitObjects,
        loadedFile: 'hitObjects' in loadedFile ? loadedFile.hitObjects : loadedFile.unavailable,
        beatmapCount,
        beatmaps: beatmaps.count,
        selected,
        title: beatmapInfo.title,
        active: activeBeatmap.version,
        hitObjects: hitObjects.hitObjects.length,
        controlPoints: controlPoints.controlPoints.length,
        timingPoints: timingPoints.timingPoints.length,
        timingTicks: timingTicks.ticks.length,
        timingPointAt: timingPointAt.time,
        controlPointAt: controlPointAt.time,
        difficulty: beatmapDifficulty,
        bpmAt,
        beatDurationAt,
        cp: beatmapControlPoint.controlPoint?.time,
        cpCount: beatmapControlPoints.controlPoints.length,
        timingPoint: beatmapTimingPoint.time,
        timingPointCount: beatmapTimingPoints.timingPoints.length,
        hitObjectCount: beatmapHitObjectCount,
        ticks: beatmapTicks.ticks.length,
        cpBpm,
        cpInherited,
      },
      sprite: {
        state: state.position,
        info: spriteInfo.name,
        commands: spriteCommands.commands.length,
        stats: spriteStats.commandCount,
        timeRange: spriteTimeRange,
        active,
        inBounds,
        initialState: initialState.name,
        guards,
      },
      animation: {
        end: animationEnd,
        frame: animationFrame.frame,
        info: animationInfo.name,
        loopDuration,
        texturePath,
      },
      sample: { info: sampleInfo.path, line: sampleLine },
      layer: {
        sprites: sprites.sprites.length,
        samples: samples.samples.length,
        indexesBefore,
        segmentIndexes,
        cleaned,
        discardedSprite,
        segmentChild: segmentChildInfo.texturePath,
        discardedLayerCount,
        rolledBack,
        committed,
      },
      objects: {
        node2dRange,
        object2dState,
        node3dRange,
        object3dState,
        flipped,
        parsedObj: parsedObj.kind,
        parsedStl: 'unavailable' in parsedStl ? parsedStl.unavailable : parsedStl.kind,
        parsedGltf: 'unavailable' in parsedGltf ? parsedGltf.unavailable : parsedGltf.kind,
        screen,
        linearZ,
        cameraOpacity,
      },
      generator: {
        genSprite: genSprite.node2d !== undefined,
        genLine: genLine.kind !== undefined,
        genTriangle: genTriangle.kind !== undefined,
        genMesh: genMesh.kind !== undefined,
        genNode: genNode.node3d !== undefined,
        genCamera: genCamera.camera3d !== undefined,
        scene2d: scene2d.scene2d !== undefined,
        world: world.scene3d !== undefined,
        generatedScene: generatedScene.layers.length,
        generated: generated.layers.length,
        segmentHandle,
        layerHandle,
        createdLayer,
        gotLayer,
        imported,
        storyboard: storyboard.layers.length,
        spriteCount,
        audioDuration2,
        generatorFftFrequency,
        mapset,
        mapsetFile,
        mapsetBitmap,
        projectBitmap,
        anyBitmap,
      },
    });
  } finally {
    runtime.free();
    osb.io.removeDirAll(root);
  }
}

await main();
