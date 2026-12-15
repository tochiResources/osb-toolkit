// Stateless libraries tour for the osbClient TypeScript SDK.
//
// Covers the generated core surface (Core, Curve, Parsing, and the Keyframe /
// Timeline / Color / Command / Origin / Easing helper clients), plus the
// generated library clients exposed on `osb` (audio, diagnostics, optimize,
// image, image generation, media, loop detection, orientation resolution,
// procedural/subdivision/text, 2D/3D scenes, helpers and IO).
//
// Run from the repository root:
//   yarn tsx examples/typescript/stateless-libraries.ts

import { tmpdir } from 'node:os';
import { join } from 'node:path';

import {
  BooleanOperation,
  Core,
  CoreColor,
  CoreCommand,
  CoreEasing,
  CoreKeyframe,
  CoreOrigin,
  CoreTimeline,
  Curve,
  CurveKind,
  Easing,
  OsbOrigin,
  Parsing,
  HelpersClient,
  ShapeKind,
  type StoryboardCommand,
  type Timeline,
  nativeConfiguration,
  osb,
} from '@tochii/osb-sdk-js';
import { HelpersAPI } from '@tochii/osb-sdk-js/lib';

const OSU = `osu file format v14

[General]
AudioFilename: audio/song.mp3
Mode: 0

[Metadata]
Title:Stateless Tour
Artist:osbTK
Creator:T0chi
Version:Normal

[TimingPoints]
0,500,4,2,1,100,1,0

[HitObjects]
256,192,1000,1,0
`;

const OSB = `[Events]
Sprite,Foreground,Centre,"sb/dot.png",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,420,240
`;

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

const RGB = { r: 1, g: 0.5, b: 0.25, a: 1 };
const IDENTITY = {
  m: [1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1],
};

function writeWav(path: string): void {
  const sampleRate = 8000;
  const samples = 800;
  const bytes = new Uint8Array(44 + samples * 2);
  const view = new DataView(bytes.buffer);
  const write = (offset: number, text: string) => {
    for (let i = 0; i < text.length; i += 1) bytes[offset + i] = text.charCodeAt(i);
  };
  write(0, 'RIFF');
  view.setUint32(4, 36 + samples * 2, true);
  write(8, 'WAVEfmt ');
  view.setUint32(16, 16, true);
  view.setUint16(20, 1, true);
  view.setUint16(22, 1, true);
  view.setUint32(24, sampleRate, true);
  view.setUint32(28, sampleRate * 2, true);
  view.setUint16(32, 2, true);
  view.setUint16(34, 16, true);
  write(36, 'data');
  view.setUint32(40, samples * 2, true);
  for (let i = 0; i < samples; i += 1) {
    view.setInt16(
      44 + i * 2,
      Math.round(Math.sin((i / sampleRate) * 2 * Math.PI * 440) * 12000),
      true
    );
  }
  osb.io.write(path, bytes);
}

async function main(): Promise<void> {
  const root = join(tmpdir(), `osbtk-ts-libraries-${Date.now()}`);
  osb.io.createDirAll(root);
  const wavPath = join(root, 'tone.wav');
  writeWav(wavPath);
  const osuPath = join(root, 'map.osu');
  osb.io.writeText(osuPath, OSU);

  try {
    // Core: version, easing, origins, bounds and raw math.
    const version = osb.version();
    const eased = await Core.applyEasing({ easing: Easing.InQuad, t: 0.5 });
    const customEased = await Core.easingValue({
      t: 0.5,
      cubicBezier: [0.42, 0, 0.58, 1],
    });
    const originVector = await Core.getOriginVector({
      origin: OsbOrigin.Centre,
      width: 100,
      height: 100,
    });
    const inBounds = await Core.inScreenBounds({
      position: { x: 427, y: 240 },
      size: { x: 100, y: 100 },
      rotation: 0,
      origin: originVector,
    });
    const math = await Core.math({
      name: 'vec2.add',
      args: [
        { x: 1, y: 2 },
        { x: 3, y: 4 },
      ],
    });

    // Curve library: all 16 operations.
    const line = {
      kind: CurveKind.Bezier,
      points: [
        { x: 0, y: 0 },
        { x: 25, y: 50 },
        { x: 75, y: 50 },
        { x: 100, y: 0 },
      ],
    };
    const curveBounds = await Curve.boundingBox({ curve: line });
    const curveLength = await Curve.length({ curve: line });
    const curvePoint = await Curve.point({ curve: line, t: 0.5 });
    const curveTangent = await Curve.tangent({ curve: line, t: 0.5 });
    const curveNormal = await Curve.normal({ curve: line, t: 0.5 });
    const curveCurvature = await Curve.curvature({ curve: line, t: 0.5 });
    const curveSample = await Curve.sample({ curve: line, count: 9 });
    const curveFlatten = await Curve.flatten({ curve: line });
    const curveDistance = await Curve.distanceTo({
      curve: line,
      point: { x: 50, y: 20 },
    });
    const curveOffset = await Curve.offset({ curve: line, distance: 4 });
    const arc = await Curve.arc({
      center: { x: 0, y: 0 },
      radius: 20,
      startAngle: 0,
      sweepAngle: 180,
      count: 9,
    });
    const ellipse = await Curve.ellipse({
      center: { x: 0, y: 0 },
      radiusX: 20,
      radiusY: 10,
      count: 12,
    });
    const intersection = await Curve.lineIntersect({
      a1: { x: 0, y: 0 },
      a2: { x: 10, y: 10 },
      b1: { x: 0, y: 10 },
      b2: { x: 10, y: 0 },
    });
    const fit = await Curve.fit({ points: curveSample.points, tolerance: 0.5 });
    const stroke = await Curve.stroke({
      points: [
        { x: 0, y: 0 },
        { x: 10, y: 0 },
        { x: 10, y: 10 },
      ],
      width: 2,
      closed: false,
    });
    const square = (x: number) => [
      { x, y: 0 },
      { x: x + 10, y: 0 },
      { x: x + 10, y: 10 },
      { x, y: 10 },
    ];
    const boolean = await Curve.boolean({
      subject: square(0),
      clip: square(5),
      operation: BooleanOperation.Intersection,
    });

    // Parsing: inline text, files, exports and simplification.
    const beatmap = await Parsing.parseOsu({ text: OSU });
    const parsedFile = await attempt('Parsing.parseOsuFile', () =>
      Parsing.parseOsuFile({ path: osuPath })
    );
    const parsedOsb = await Parsing.parseOsb({ text: OSB });
    const simplified = await Parsing.simplify({
      points: [
        { x: 0, y: 0 },
        { x: 1, y: 0.05 },
        { x: 2, y: 0 },
      ],
      tolerance: 0.1,
    });
    const exportedOsu = await Parsing.exportOsu({ beatmap });
    const oszPath = join(root, 'map.osz');
    const oszDir = join(root, 'osz');
    osb.io.createDirAll(oszDir);
    const exportArchive = await Parsing.exportOsz({
      output: oszPath,
      files: [osuPath],
    }).catch(error => ({ error: String(error) }));
    const importArchive = await Parsing.importOsz({
      path: oszPath,
      outputDir: oszDir,
    }).catch(error => ({ error: String(error) }));

    // Keyframe helper client: constructors and channel transforms.
    const channel = {
      keys: [
        { time: 0, value: [0, 0] },
        { time: 1000, value: [100, 50] },
      ],
    };
    const keyframeResults = {
      align: await CoreKeyframe.alignKeyframes({ channel, beat: 250 }),
      ease: await CoreKeyframe.easeKeyframes({ channel, easing: Easing.OutQuad }),
      flatten: await CoreKeyframe.flatten({ channel, mode: 'mean' }),
      loop: await CoreKeyframe.loopKeyframes({ channel, count: 2 }),
      merge: await CoreKeyframe.mergeKeyframes({ channel, other: channel }),
      mirror: await CoreKeyframe.mirror({ channel, pivot: 100 }),
      offset: await CoreKeyframe.offsetKeyframes({ channel, delta: 10 }),
      pulse: await CoreKeyframe.pulse({ channel, amplitude: 10, frequency: 2 }),
      randomize: await CoreKeyframe.randomize({ channel, seed: 1, min: [0], max: [10] }),
      repeat: await CoreKeyframe.repeatKeyframes({ channel, count: 2 }),
      resample: await CoreKeyframe.resampleKeyframes({ channel, count: 5 }),
      reverse: await CoreKeyframe.reverseKeyframes({ channel }),
      scale: await CoreKeyframe.scaleKeyframes({ channel, factor: 2 }),
      scatter: await CoreKeyframe.scatter({ seed: 1, count: 5 }),
      simplify: await CoreKeyframe.simplifyKeyframes({ channel, tolerance: 0.5 }),
      smooth: await CoreKeyframe.smoothKeyframes({ channel, window: 3 }),
      stagger: await CoreKeyframe.stagger({ index: 3, step: 100 }),
      call: await CoreKeyframe.call({
        name: 'keyframe.scaleKeyframes',
        input: { channel, factor: 2 },
      }),
    };

    // Timeline helper client.
    const timeline: Timeline = {
      clips: [
        {
          start: 0,
          channel: {
            keys: [
              { time: 0, value: [0] },
              { time: 100, value: [1] },
            ],
          },
        },
        { start: 200, channel },
      ],
    };
    const timelineResults = {
      add: await CoreTimeline.add({
        timeline,
        channel,
        start: 500,
      }),
      allClips: await CoreTimeline.allClips({ timeline }),
      childCount: await CoreTimeline.childCount({ timeline }),
      clipCount: await CoreTimeline.clipCount({ timeline }),
      duration: await CoreTimeline.duration({ timeline }),
      flush: await CoreTimeline.flush({ timeline }),
      group: await CoreTimeline.group({ child: timeline }),
      merge: await CoreTimeline.merge({ timeline, other: timeline }),
      create: await CoreTimeline.new({ channel }),
      repeat: await CoreTimeline.repeat({ timeline, count: 2 }),
      reverse: await CoreTimeline.reverse({ timeline }),
      scale: await CoreTimeline.scale({ timeline, factor: 2 }),
      shift: await CoreTimeline.shift({ timeline, delta: 100 }),
      slice: await CoreTimeline.slice({ timeline, start: 0, end: 100 }),
      stagger: await CoreTimeline.stagger({ timeline, start: 0, step: 100, count: 3 }),
      timeRange: await CoreTimeline.timeRange({ timeline }),
      call: await CoreTimeline.call({ name: 'timeline.durationOf', input: { timeline } }),
    };

    // Color helper client.
    const colorOptions = {
      color: RGB,
      other: { r: 0, g: 0, b: 1, a: 1 },
      amount: 0.2,
      weight: 0.5,
      degrees: 90,
      alpha: 0.8,
      component: 0,
      value: [1, 0, 0, 0],
      space: 'rgb',
      delta: [0.1, 0, 0, 0],
      factor: [1.1, 1, 1, 1],
      min: [0, 0, 0, 0],
      max: [1, 1, 1, 1],
      seed: 1,
      op: 'lighten',
      t: 0.5,
      stops: [
        { offset: 0, color: { r: 0, g: 0, b: 0, a: 1 } },
        { offset: 1, color: { r: 1, g: 1, b: 1, a: 1 } },
      ],
      count: 5,
      start: 0,
      end: 100,
      repeat: false,
      channel: {
        keys: [
          { time: 0, value: [1, 0, 0, 1] },
          { time: 100, value: [0, 0, 1, 1] },
        ],
      },
    };
    const colorResults = {
      adjustHue: await CoreColor.adjustHue({ color: RGB, degrees: 120 }),
      // The typed `ColorRequest.op` field collides with the flattened bridge
      // operation key, so these two calls are reported as unavailable; the
      // equivalent working path is `osb.helpers.color.apply(...)` below.
      apply: await attempt('Color.apply', () =>
        CoreColor.apply({ color: RGB, op: 'lighten', amount: 0.2 })
      ),
      applyChannel: await attempt('Color.applyChannel', () =>
        CoreColor.applyChannel({
          channel: colorOptions.channel,
          op: 'lighten',
          amount: 0.2,
        })
      ),
      call: await CoreColor.call({ name: 'color.grayscale', input: { color: RGB } }),
      complement: await CoreColor.complement({ color: RGB }),
      darken: await CoreColor.darken({ color: RGB, amount: 0.2 }),
      desaturate: await CoreColor.desaturate({ color: RGB, amount: 0.2 }),
      fade: await CoreColor.fade({ color: RGB, amount: 0.2 }),
      fadeIn: await CoreColor.fadeIn({ color: RGB, amount: 0.2 }),
      fadeOut: await CoreColor.fadeOut({ color: RGB, amount: 0.2 }),
      fromSpace: await CoreColor.fromSpace({ value: [1, 0, 0, 1], space: 'rgb' }),
      gradient: await CoreColor.gradient({
        stops: colorOptions.stops,
        t: 0.5,
        space: 'rgb',
      }),
      gradientChannel: await CoreColor.gradientChannel({
        stops: colorOptions.stops,
        count: 5,
        start: 0,
        end: 100,
      }),
      grayscale: await CoreColor.grayscale({ color: RGB }),
      invert: await CoreColor.invert({ color: RGB }),
      lighten: await CoreColor.lighten({ color: RGB, amount: 0.2 }),
      mix: await CoreColor.mix({ color: RGB, other: colorOptions.other, weight: 0.5 }),
      offset: await CoreColor.offset({ color: RGB, space: 'rgb', delta: [0.1, 0, 0, 0] }),
      offsetChannel: await CoreColor.offsetChannel({
        channel: colorOptions.channel,
        space: 'rgb',
        delta: [0.1, 0, 0, 0],
      }),
      opacify: await CoreColor.opacify({ color: RGB, amount: 0.2 }),
      randomize: await CoreColor.randomize({
        color: RGB,
        seed: 1,
        min: [0, 0, 0, 0],
        max: [1, 1, 1, 1],
      }),
      randomizeChannel: await CoreColor.randomizeChannel({
        channel: colorOptions.channel,
        seed: 1,
        min: [0, 0, 0, 0],
        max: [1, 1, 1, 1],
      }),
      rotateHue: await CoreColor.rotateHue({ color: RGB, degrees: 45 }),
      saturate: await CoreColor.saturate({ color: RGB, amount: 0.2 }),
      scale: await CoreColor.scale({ color: RGB, space: 'rgb', factor: [1.1, 1, 1, 1] }),
      scaleChannel: await CoreColor.scaleChannel({
        channel: colorOptions.channel,
        space: 'rgb',
        factor: [1.1, 1, 1, 1],
      }),
      setComponent: await CoreColor.setComponent({ color: RGB, component: 0, value: 0.5 }),
      shade: await CoreColor.shade({ color: RGB, weight: 0.5 }),
      tint: await CoreColor.tint({ color: RGB, weight: 0.5 }),
      toSpace: await CoreColor.toSpace({ color: RGB, space: 'hsl' }),
      transparentize: await CoreColor.transparentize({ color: RGB, amount: 0.2 }),
      withAlpha: await CoreColor.withAlpha({ color: RGB, alpha: 0.5 }),
    };

    // Command helper client.
    const commands: StoryboardCommand[] = [
      {
        kind: 'fade',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        cubicBezier: undefined,
        start: { kind: 'scalar', value: 0 },
        end: { kind: 'scalar', value: 1 },
      },
      {
        kind: 'fade',
        startTime: 200,
        endTime: 300,
        easing: Easing.None,
        cubicBezier: undefined,
        start: { kind: 'scalar', value: 1 },
        end: { kind: 'scalar', value: 0 },
      },
    ] as StoryboardCommand[];
    const commandOptions = { commands };
    const commandResults = {
      align: await CoreCommand.alignCommands({
        ...commandOptions,
        beat: 500,
        offset: 0,
        subdivision: 4,
        valueStep: 0,
      }),
      applyBezier: await CoreCommand.applyBezier({
        ...commandOptions,
        kind: 'fade',
        x1: 0.42,
        y1: 0,
        x2: 0.58,
        y2: 1,
        samples: 4,
      }),
      applyEasing: await CoreCommand.applyEasing({
        ...commandOptions,
        kind: 'fade',
        easing: Easing.OutQuad,
        samples: 4,
      }),
      call: await CoreCommand.call({
        name: 'command.shiftCommands',
        input: { ...commandOptions, delta: 50 },
      }),
      duplicate: await CoreCommand.duplicateCommands({
        ...commandOptions,
        offset: 1000,
        count: 2,
      }),
      filter: await CoreCommand.filterCommands({
        ...commandOptions,
        kind: 'fade',
        start: 0,
        end: 150,
      }),
      flatten: await CoreCommand.flattenCommands({ ...commandOptions, mode: 'mean' }),
      map: await CoreCommand.mapCommands({
        ...commandOptions,
        kind: 'fade',
        valueScale: 2,
        valueOffset: 0,
      }),
      merge: await CoreCommand.mergeCommands({ ...commandOptions, tolerance: 0 }),
      quantize: await CoreCommand.quantizeCommands({
        ...commandOptions,
        timeStep: 50,
        valueStep: 0.1,
      }),
      randomize: await CoreCommand.randomizeCommands({
        ...commandOptions,
        seed: 1,
        min: 0,
        max: 1,
      }),
      remove: await CoreCommand.removeCommands({
        ...commandOptions,
        kind: 'fade',
        start: 0,
        end: 100,
      }),
      reverse: await CoreCommand.reverseCommands({ ...commandOptions }),
      scale: await CoreCommand.scaleCommands({
        ...commandOptions,
        factor: 2,
        anchor: 0,
      }),
      select: await CoreCommand.selectCommands({ ...commandOptions, start: 150 }),
      setEasing: await CoreCommand.setEasing({ ...commandOptions, easing: Easing.OutQuad }),
      shift: await CoreCommand.shiftCommands({ ...commandOptions, delta: 100 }),
      split: await CoreCommand.splitCommands({ ...commandOptions, at: 150 }),
    };

    // Origin helper client.
    const originResults = {
      call: await CoreOrigin.call({
        name: 'origin.resolveAnchor',
        input: {
          origin: OsbOrigin.Centre,
          anchorOffset: { x: 10, y: -5 },
          width: 100,
          height: 100,
        },
      }).catch(error => String(error)),
      getOriginVector: await CoreOrigin.getOriginVector({
        origin: OsbOrigin.Centre,
        width: 100,
        height: 100,
      }),
      inScreenBounds: await CoreOrigin.inScreenBounds({
        position: { x: 427, y: 240 },
        size: { x: 100, y: 100 },
        rotation: 0,
        originOffset: { x: 50, y: 50 },
      }),
      resolveAnchor: await CoreOrigin.resolveAnchor({
        origin: OsbOrigin.Centre,
        anchor: { x: 10, y: -5, z: 0 },
        width: 100,
        height: 100,
      }),
      resolveAnchor3d: await CoreOrigin.resolveAnchor3d({
        origin: OsbOrigin.Centre,
        anchor: { x: 10, y: -5, z: 42 },
        width: 100,
        height: 100,
      }),
    };

    // Easing helper client.
    const easingResults = {
      amplify: await CoreEasing.amplifyEasing({
        easing: Easing.InQuad,
        t: 0.5,
        amount: 2,
      }),
      amplifyBezier: await CoreEasing.amplifyBezier({
        x1: 0.42,
        y1: 0,
        x2: 0.58,
        y2: 1,
        t: 0.5,
        amount: 2,
      }),
      bezier: await CoreEasing.bezierValue({
        x1: 0.42,
        y1: 0,
        x2: 0.58,
        y2: 1,
        t: 0.5,
      }),
      blend: await CoreEasing.blendEasing({
        a: Easing.InQuad,
        b: Easing.OutQuad,
        t: 0.5,
        amount: 0.5,
      }),
      call: await CoreEasing.call({
        name: 'easing.reverseEasing',
        input: { easing: Easing.InQuad, t: 0.5 },
      }),
      compose: await CoreEasing.composeEasing({
        outer: Easing.OutQuad,
        inner: Easing.InQuad,
        t: 0.5,
      }),
      mirror: await CoreEasing.mirrorEasing({ easing: Easing.InQuad, t: 0.25 }),
      pingPong: await CoreEasing.pingPongEasing({ easing: Easing.InQuad, t: 0.75 }),
      remap: await CoreEasing.remapEasing({
        segments: [
          { start: 0, end: 0.5, from: 0, to: 0.5, easing: Easing.InQuad },
          { start: 0.5, end: 1, from: 0.5, to: 1, easing: Easing.OutQuad },
        ],
        t: 0.5,
      }),
      repeat: await CoreEasing.repeatEasing({ easing: Easing.InQuad, t: 1.25, count: 2 }),
      reverse: await CoreEasing.reverseEasing({ easing: Easing.InQuad, t: 0.25 }),
      sample: await CoreEasing.sampleEasing({ easing: Easing.InQuad, count: 5 }),
      sampleBezier: await CoreEasing.sampleBezier({
        x1: 0.42,
        y1: 0,
        x2: 0.58,
        y2: 1,
        count: 5,
      }),
      stagger: await CoreEasing.staggerEasing({ index: 3, step: 100 }),
      stretch: await CoreEasing.stretchEasing({
        easing: Easing.InQuad,
        t: 50,
        from: 0,
        to: 100,
      }),
    };

    // Typed motion-graphics helper namespace and generic helper call.
    const helperResults = {
      call: await osb.helpers.call('easing.stretchEasing', {
        easing: Easing.InQuad,
        t: 50,
        from: 0,
        to: 100,
      }),
      keyframeCall: await osb.helpers.keyframe.scaleKeyframes(channel, 2),
      commandCall: await osb.helpers.command.shiftCommands(commands, 50),
      colorCall: await osb.helpers.color.lighten(RGB, 0.2),
      originCall: await osb.helpers.origin.resolveAnchor(
        OsbOrigin.Centre,
        { x: 10, y: -5 },
        100,
        100
      ),
      easingCall: await osb.helpers.easing.stretch(Easing.InQuad, 50, 0, 100),
      timelineCall: await osb.helpers.timeline.duration(timeline),
      scene2dCall: await osb.helpers.scene2d.resolve({
        root: { name: 'root', children: [] },
      }),
      scene3dCall: await osb.helpers.scene3d.orbit({ radius: 10, count: 5 }),
    };
    const helperClient = new HelpersClient(new HelpersAPI(nativeConfiguration()));
    const helperService = {
      call: await helperClient.call({
        name: 'easing.stretchEasing',
        input: { easing: Easing.InQuad, t: 50, from: 0, to: 100 },
      }),
      commands: await helperClient.commands({
        name: 'command.shiftCommands',
        input: { commands, delta: 50 },
      }),
      keyframes: await helperClient.keyframes({
        name: 'keyframe.scaleKeyframes',
        input: { channel, factor: 2 },
      }),
    };

    // Audio, diagnostics, optimize and export.
    const audioFft = await attempt('Audio.fft', () =>
      osb.audio.fft({ path: wavPath, magnitudes: 4 })
    );
    const audioFrequency = await attempt('Audio.getFftFrequency', () =>
      osb.audio.getFftFrequency({ customFrequency: 800 })
    );
    const diagnostics = {
      osu: await osb.diagnostics.diagnoseOsu({ text: OSU }),
      osb: await osb.diagnostics.diagnoseOsb({ text: OSB }),
      beatmap: await osb.diagnostics.diagnoseBeatmap({ beatmap }),
      storyboard: await osb.diagnostics.diagnoseStoryboard({
        storyboard: {
          layers: [],
        },
      }),
    };
    const optimizeOptions = {
      deduplicate: true,
      removeRedundant: false,
      mergeAdjacent: false,
      splitThreshold: null,
      flattenLoops: false,
      flattenTriggers: false,
      deduplicateSprites: false,
      sortSprites: false,
    };
    const optimizedOsb = await osb.optimize.optimizeOsb({
      text: OSB,
      options: optimizeOptions,
    });
    const optimizedOsu = await osb.optimize.optimizeOsu({ text: OSU });
    const exportedOsb = await osb.optimize.exportOsb({
      text: OSB,
      exportSettings: { numberPrecision: 3 },
    });
    const exportedStoryboard = await osb.optimize.exportStoryboard({
      storyboard: {
        layers: [],
      },
      exportSettings: { useFloatForMove: true },
    });
    const optimizedStoryboard = await osb.optimize.optimizeStoryboard({
      storyboard: {
        layers: [],
      },
      options: optimizeOptions,
      exportSettings: { numberPrecision: 3 },
    });

    // Image generation, image processing and shape rendering.
    const shapeOutput = join(root, 'shape.png');
    const processedPath = join(root, 'processed.png');
    const imageResults = await attempt('Image/ImageGen', async () => {
      const rendered = await osb.imageGen.renderShapes({
        width: 32,
        height: 32,
        output: shapeOutput,
        shapes: [
          {
            kind: ShapeKind.Rect,
            center: { x: 16, y: 16 },
            size: { x: 16, y: 16 },
            fill: { r: 255, g: 80, b: 40, a: 255 },
          },
        ],
        background: { r: 0, g: 0, b: 0, a: 0 },
        supersample: 2,
      });
      const processed = await osb.image.process({
        path: shapeOutput,
        output: processedPath,
        options: { grayscale: true },
      });
      const info = await osb.image.info({ path: processedPath });
      const atlas = await osb.imageGen.packAtlas({
        maxWidth: 64,
        output: join(root, 'atlas.png'),
        paths: [shapeOutput, processedPath],
        padding: 1,
      });
      return {
        rendered: rendered.width,
        processed: processed.format,
        info: info.width,
        atlas,
      };
    });

    // Media probing, frame extraction, encoding, audio extraction and storyboard video.
    const mediaResults = await attempt('Media', async () => {
      const info = await osb.media.info({ path: shapeOutput });
      const framesDir = join(root, 'frames');
      osb.io.createDirAll(framesDir);
      const frames = await osb.media.extractFrames({
        input: shapeOutput,
        outputDir: framesDir,
      });
      const clipPath = join(root, 'clip.mp4');
      const clip = await osb.media.encodeVideo({
        inputPattern: join(framesDir, 'frame_%04d.png'),
        output: clipPath,
        fps: 2,
      });
      const audioPath = join(root, 'extracted.wav');
      await osb.media.extractAudio({
        input: clipPath,
        output: audioPath,
      });
      const storyboard = await osb.media.exportStoryboard({
        text: OSB,
        resourceDir: root,
        output: join(root, 'storyboard.mp4'),
        width: 320,
        height: 180,
        end: 0.1,
        fps: 2,
      });
      return {
        info: info.format,
        frames: frames.count,
        clip: clip.duration,
        audio: 'ok',
        storyboard: storyboard.duration,
      };
    });

    // Loop detection, orientation, procedural generation, subdivision and text.
    const loop = await osb.loop.detect({
      samples: [
        { time: 0, value: 0 },
        { time: 10, value: 0.5 },
        { time: 20, value: 0 },
        { time: 30, value: 0.5 },
        { time: 40, value: 0 },
      ],
      minPeriod: 10,
      maxPeriod: 40,
      tolerance: 0.01,
    });
    const cameraContext = {
      wvp: IDENTITY,
      camera: {
        viewProjection: IDENTITY,
        aspectRatio: 1,
        focusDistance: 1,
        resolutionScale: 1,
        nearClip: 0,
        nearFade: 0,
        farFade: 100,
        farClip: 100,
        dofFocus: 0,
        dofRange: 0,
        dofMaxBlur: 0,
      },
      spriteScale: { x: 1, y: 1 },
      worldScale: { x: 1, y: 1, z: 1 },
      rotationXyz: { x: 0, y: 0, z: 0 },
      w: 1,
    };
    const orientation = await osb.orientation.resolve({
      orientation: { mode: 'legacy', axis: 'unitX' },
      context: cameraContext,
    });
    const projection = { mode: 'grid', slicesX: 2, slicesY: 2 } as const;
    const subdivided = await attempt('Subdivision.sprite', () =>
      osb.subdivision.sprite({
        anchor: [0.5, 0.5],
        bitmapSize: { x: 100, y: 100 },
        context: cameraContext,
        projection,
      })
    );
    const procedural = await attempt('Procedural.generate', () =>
      osb.procedural.generate({
        anchor: [0.5, 0.5],
        bitmapSize: { x: 100, y: 100 },
        context: cameraContext,
        projection,
        sourcePath: shapeOutput,
        outDir: join(root, 'procedural'),
      })
    );
    const atlasInput = {
      lineHeight: 16,
      glyphs: {
        A: { sprite: shapeOutput, advance: 12, width: 10, height: 12 },
        B: { sprite: shapeOutput, advance: 11, width: 10, height: 12 },
      },
    };
    const textLayout = await osb.text.layout({ atlas: atlasInput, text: 'AB' });
    const textPlane = await osb.text.plane({ atlas: atlasInput, text: 'AB' });

    // 2D scene value library.
    const sceneRoot = await osb.scene2d.createNode({
      layer: 'Foreground',
      name: 'root',
    });
    const sceneSprite = await osb.scene2d.createSprite({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const sceneCamera = await osb.scene2d.createCamera();
    void sceneCamera;
    const sceneLine = await osb.line2d.create({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    const sceneTriangle = await osb.triangle2d.create({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const sceneMesh = await osb.mesh2d.create({
      texturePath: 'sb/mesh.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const sceneWithSprite = await osb.scene2d.addChild({
      child: sceneSprite,
      scene: { root: sceneRoot },
    });
    const sceneWithLine = await osb.scene2d.addChild({
      child: sceneLine,
      scene: sceneWithSprite,
    });
    const baked2d = await osb.scene2d.generate(sceneWithLine);
    const scene2dRange = await osb.scene2d.timeRange(sceneWithLine);

    // 3D scene value library.
    const node3d = await osb.scene3d.createNode({
      layer: 'Foreground',
      name: 'root3d',
    });
    const sprite3d = await osb.scene3d.createSprite({
      texturePath: 'sb/dot3d.png',
      origin: 4,
    });
    const line3d = await osb.scene3d.createLine({ texturePath: 'sb/line3d.png' });
    const triangle3d = await osb.scene3d.createTriangle({
      texturePath: 'sb/tri3d.png',
    });
    const mesh3d = await osb.scene3d.createMesh({ name: 'mesh3d' });
    const camera3d = await osb.scene3d.createCamera();
    let scene3d = await osb.scene3d.addChild({
      child: sprite3d,
      scene: {
        nodes: [node3d],
        camera: camera3d,
      },
    });
    scene3d = await osb.scene3d.addChild({ child: line3d, scene: scene3d });
    scene3d = await osb.scene3d.addChild({ child: triangle3d, scene: scene3d });
    const scene3dComplete = await osb.scene3d.addChild({
      child: mesh3d,
      scene: scene3d,
    });
    const baked3d = await osb.scene3d.generate(scene3dComplete);
    const scene3dRange = await osb.scene3d.timeRange(scene3dComplete);

    // Filesystem IO surface.
    const ioDir = join(root, 'io');
    osb.io.createDirAll(ioDir);
    const ioPath = join(ioDir, 'a.txt');
    osb.io.writeText(ioPath, 'hello');
    const copied = join(ioDir, 'b.txt');
    osb.io.copy(ioPath, copied);
    const renamed = join(ioDir, 'c.txt');
    osb.io.rename(copied, renamed);
    const ioSummary = {
      environment: osb.io.environment(),
      globalHost: osb.io.installGlobalHost(),
      exists: osb.io.exists(renamed),
      isFile: osb.io.isFile(renamed),
      isDir: osb.io.isDir(ioDir),
      size: osb.io.fileSize(renamed),
      text: osb.io.readText(renamed),
      bytes: osb.io.read(renamed).length,
      entries: osb.io.list(ioDir),
    };
    osb.io.removeFile(renamed);
    osb.io.removeFile(ioPath);

    console.log({
      version,
      core: { eased, customEased, originVector, inBounds, math },
      curve: {
        bounds: curveBounds,
        length: curveLength,
        point: curvePoint,
        tangent: curveTangent,
        normal: curveNormal,
        curvature: curveCurvature,
        sample: curveSample.points.length,
        flatten: curveFlatten.points.length,
        distance: curveDistance,
        offset: curveOffset.points.length,
        arc: arc.points.length,
        ellipse: ellipse.points.length,
        intersection,
        fit: fit.curves.length,
        stroke: stroke.points.length,
        boolean: boolean.contours.length,
      },
      parsing: {
        audio: beatmap.audioFilename,
        parsedFile: 'title' in parsedFile ? parsedFile.title : parsedFile.unavailable,
        parsedOsb: parsedOsb.spriteCount,
        simplified: simplified.points.length,
        exportedOsu: exportedOsu.text.length,
        importArchive,
        exportArchive,
      },
      keyframeResults,
      timelineResults,
      colorResults,
      commandResults,
      originResults,
      easingResults,
      helperResults,
      helperService,
      audio: {
        audioFft: 'unavailable' in audioFft ? audioFft.unavailable : audioFft.magnitudes.length,
        audioFrequency:
          typeof audioFrequency === 'number' ? audioFrequency : audioFrequency.unavailable,
      },
      diagnostics,
      optimize: {
        osb: optimizedOsb.osb.length,
        osu: optimizedOsu.text.length,
        exportedOsb: exportedOsb.length,
        exportedStoryboard: exportedStoryboard.length,
        optimizedStoryboard: optimizedStoryboard.osb.length,
      },
      image: imageResults,
      media: mediaResults,
      library: {
        loop,
        orientation,
        subdivided: 'unavailable' in subdivided ? subdivided.unavailable : subdivided.cells.length,
        procedural: 'unavailable' in procedural ? procedural.unavailable : procedural.cells.length,
        text: { layout: textLayout.glyphs.length, plane: textPlane.kind },
        scene2d: { sprites: baked2d.layers.length, range: scene2dRange },
        scene3d: { sprites: baked3d.sprites.length, range: scene3dRange },
      },
      ioSummary,
    });
  } finally {
    osb.io.removeDirAll(root);
  }
}

await main();
