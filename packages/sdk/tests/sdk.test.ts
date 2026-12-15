import { readFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

import { ErrorCode, TochiResError } from '@tochii/errors';

import {
  Animation,
  BeatmapClient,
  BooleanOperation,
  Camera3d,
  Core,
  CoreColor,
  CoreCommand,
  CoreEasing,
  CoreKeyframe,
  CoreOrigin,
  CoreTimeline,
  createStoryboard,
  Curve,
  CurveKind,
  CubicBezierEasing,
  Easing,
  OsbGenerator,
  Layer as OsbClientLayer,
  Line3d,
  Object3d,
  OsbLayer,
  OsbLoopType,
  OsbOrigin,
  nativeConfiguration,
  osb,
  Parsing,
  ResponseError,
  OsbRuntime,
  Sample,
  SceneKind,
  Sprite as OsbClientSprite,
  type StoryboardCommand,
  type Timeline,
  type TimelineClip,
} from '../src/index';
import { BeatmapAPI, Camera3dAPI, Line3dAPI, Object3dAPI } from '../src/lib';

const OSU =
  'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n256,192,1000,1,0\n';

describe('@tochii/osb-sdk-js', () => {
  it('exposes the native version', () => {
    expect(osb.version()).toBeTruthy();
  });

  it('parses a beatmap into the typed model', async () => {
    const beatmap = await Parsing.parseOsu({ text: OSU });
    expect(beatmap.audioFilename).toBe('song.mp3');
    expect(beatmap.hitObjects[0]?.kind).toBe('Circle');
  });

  it('exposes the generated scene, object and text surfaces', async () => {
    const sprite = await osb.generator.createSprite('scene3d', 'sb/dot.png');
    expect(sprite.node3d?.kind).toBe('sprite');
    const storyboard = await osb.generator.generateScene({
      scene3d: {
        nodes: [sprite.node3d!],
        camera: { position: [{ time: 0, value: [0, 0, 5] }] },
        options: { endTime: 0 },
      },
    });
    expect(storyboard.layers.length).toBeGreaterThan(0);

    const mesh = await osb.object3d.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
    expect(mesh.kind).toBe('mesh');
    expect(mesh.vertices).toHaveLength(3);

    const layout = await osb.text.layout({
      text: 'a',
      atlas: {
        lineHeight: 10,
        glyphs: { a: { sprite: 'sb/a.png', width: 10, height: 10 } },
      },
    });
    expect(layout.glyphs).toHaveLength(1);
  });

  it('exposes the non-runtime Core subpath', async () => {
    const beatmap = await Parsing.parseOsu({ text: OSU });
    expect(beatmap.audioFilename).toBe('song.mp3');
  });

  it('computes origin vectors and screen bounds', async () => {
    const origin = await Core.getOriginVector({
      origin: OsbOrigin.Centre,
      width: 100,
      height: 100,
    });
    expect(origin.x).toBeCloseTo(50, 6);
    const inBounds = await Core.inScreenBounds({
      position: { x: 427, y: 240 },
      size: { x: 100, y: 100 },
      rotation: 0,
      origin: { x: 50, y: 50 },
    });
    expect(inBounds).toBe(true);
  });

  it('applies easing', async () => {
    expect(await Core.applyEasing({ easing: Easing.InQuad, t: 0.5 })).toBeCloseTo(0.25, 6);
    expect(
      await Core.easingValue({
        cubicBezier: CubicBezierEasing(0.42, 0.0, 0.58, 1.0),
        t: 1.0,
      })
    ).toBeCloseTo(1.0, 6);
  });

  it('drives the storyboard through the osbClient runtime client', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      await sprite.command('move', 0, 1000, Easing.None, { x: 0, y: 0 }, { x: 100, y: 0 });
      const state = await sprite.stateAt(500);
      expect(state.position.x).toBeCloseTo(50, 4);
    } finally {
      sb.dispose();
    }
  });

  it('scopes a runtime with createStoryboard and disposes it automatically', async () => {
    let captured: OsbRuntime | undefined;
    const storyboard = await createStoryboard(async sb => {
      captured = sb;
      expect(sb).toBeInstanceOf(OsbRuntime);
      const layer = await sb.getLayer('Foreground');
      await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      return sb.generator.storyboard();
    });
    expect(
      storyboard.layers.find(layer => layer.identifier === 'Foreground')?.sprites
    ).toHaveLength(1);
    expect(captured?.isDisposed).toBe(true);

    const custom = await createStoryboard({ width: 800, height: 600 }, async sb => {
      captured = sb;
      await (await sb.getLayer('Foreground')).createSprite('sb/custom.png', OsbOrigin.Centre);
      // A manual dispose inside the callback is harmless; the helper disposes again.
      sb.dispose();
      return sb.isDisposed;
    });
    expect(custom).toBe(true);
    expect(captured?.isDisposed).toBe(true);
  });

  it('keeps the runtime alive when createStoryboard dispose is false', async () => {
    let kept: OsbRuntime | undefined;
    await createStoryboard({ width: 640, height: 480, dispose: false }, async sb => {
      kept = sb;
      await (await sb.getLayer('Foreground')).createSprite('sb/kept.png', OsbOrigin.Centre);
    });
    expect(kept?.isDisposed).toBe(false);
    expect(
      (await kept!.generator.storyboard()).layers.find(layer => layer.identifier === 'Foreground')
        ?.sprites
    ).toHaveLength(1);
    kept!.dispose();
    expect(kept?.isDisposed).toBe(true);

    let rejected: OsbRuntime | undefined;
    await expect(
      createStoryboard({ dispose: false }, async sb => {
        rejected = sb;
        await sb.getLayer('Foreground');
        throw new Error('kept failure');
      })
    ).rejects.toThrow('kept failure');
    expect(rejected?.isDisposed).toBe(false);
    rejected?.dispose();
    expect(rejected?.isDisposed).toBe(true);
  });

  it('disposes the runtime when a createStoryboard callback throws or rejects', async () => {
    let syncRuntime: OsbRuntime | undefined;
    await expect(
      createStoryboard(sb => {
        syncRuntime = sb;
        throw new Error('sync failure');
      })
    ).rejects.toThrow('sync failure');
    expect(syncRuntime?.isDisposed).toBe(true);

    let asyncRuntime: OsbRuntime | undefined;
    await expect(
      createStoryboard({ width: 640, height: 480 }, async sb => {
        asyncRuntime = sb;
        await sb.getLayer('Foreground');
        throw new Error('async failure');
      })
    ).rejects.toThrow('async failure');
    expect(asyncRuntime?.isDisposed).toBe(true);
  });

  it('accepts inline and amplified cubic-bezier command easings', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      await sprite.fade(CubicBezierEasing(0.42, 0, 0.58, 1, 2), 0, 1000, 0, 1);
      await sprite.moveX([0.42, 0, 0.58, 1], 0, 1000, 0, 1);
      const early = await sprite.stateAt(250);
      expect(early.opacity).toBeLessThan(0.05);
      expect(early.position.x).toBeGreaterThan(0.1);
      expect(early.position.x).toBeLessThan(0.16);
      const commands = await sprite.commands();
      const fade = commands.commands.find(command => command.kind === 'fade');
      expect(fade?.cubicBezier).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1, amplify: 2 });
      const moveX = commands.commands.find(command => command.kind === 'moveX');
      expect(moveX?.cubicBezier).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1 });
    } finally {
      sb.dispose();
    }
  });

  it('resolves layers by name or index through generator getLayer', async () => {
    const sb = new OsbRuntime();
    try {
      const lyrics = await sb.getLayer('Lyrics', OsbLayer.Overlay);
      await lyrics.createSprite('sb/lyrics.png', OsbOrigin.Centre);
      const storyboard = await sb.generator.storyboard();
      const created = storyboard.layers.find(layer => layer.identifier === 'Lyrics');
      expect(created?.osbLayer).toBe(OsbLayer.Overlay);
      expect(created?.sprites).toHaveLength(1);

      const again = await sb.generator.getLayer({ name: 'Lyrics', osbLayer: OsbLayer.Pass });
      expect(again).toBe(await sb.generator.getLayer('Lyrics'));
      const unchanged = await sb.generator.storyboard();
      expect(unchanged.layers.find(layer => layer.identifier === 'Lyrics')?.osbLayer).toBe(
        OsbLayer.Overlay
      );

      const hudHandle = await sb.generator.getLayer({ name: 'Hud', osbLayer: OsbLayer.Pass });
      const hudAgain = await sb.generator.getLayer({ name: 'Hud', osbLayer: OsbLayer.Fail });
      expect(hudAgain).toBe(hudHandle);
      const updated = await sb.generator.storyboard();
      expect(updated.layers.find(layer => layer.identifier === 'Hud')?.osbLayer).toBe(
        OsbLayer.Pass
      );

      expect(await sb.generator.getLayer(0)).toBe(await sb.generator.getLayer('Background'));
      expect(await sb.generator.getLayer(0, OsbLayer.Foreground)).toBe(
        await sb.generator.getLayer('Foreground')
      );
      expect(typeof (await sb.generator.getLayer('Background'))).toBe('number');

      const foregroundByIndex = await sb.getLayer(0, OsbLayer.Foreground);
      await foregroundByIndex.createSprite('sb/indexed.png', OsbOrigin.Centre);
      const withSprite = await sb.generator.storyboard();
      expect(
        withSprite.layers
          .find(layer => layer.identifier === 'Foreground')
          ?.sprites.some(sprite => sprite.texturePath === 'sb/indexed.png')
      ).toBe(true);

      const dot = await foregroundByIndex.createSprite('sb/named.png', OsbOrigin.Centre);
      await dot.setName('named-dot');
      const found = await sb.generator.getSprite('named-dot');
      expect(found.layer).toBe(await sb.generator.getLayer('Foreground'));
      expect(found.sprite).toBe(1);
      expect(await sb.generator.getSprite(0)).toMatchObject({ layer: found.layer, sprite: 0 });
    } finally {
      sb.dispose();
    }
  });

  it('rolls back and commits runtime transactions', async () => {
    const sb = new OsbRuntime();
    try {
      sb.beginTransaction();
      await (await sb.getLayer('Foreground')).createSprite('sb/temporary.png', OsbOrigin.Centre);
      expect(await sb.generator.spriteCount()).toBe(1);
      expect(sb.rollbackTransaction()).toBe(true);
      expect(await sb.generator.spriteCount()).toBe(0);

      sb.beginTransaction();
      await (await sb.getLayer('Foreground')).createSprite('sb/kept.png', OsbOrigin.Centre);
      expect(sb.commitTransaction()).toBe(true);
      expect(await sb.generator.spriteCount()).toBe(1);
    } finally {
      sb.dispose();
    }
  });

  it('exposes the typed sprite command helpers', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);

      await sprite.move(Easing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 200, y: 0 });
      await sprite.scale(Easing.None, 0, 1000, 1, 2);
      await sprite.scaleVec(0, { x: 1, y: 1 });
      await sprite.rotate(0, 0.5);
      await sprite.fade(Easing.OutQuad, 0, 400, 0, 1);
      await sprite.color(0, { r: 1, g: 0, b: 0, a: 1 });
      await sprite.colorHsb(0, { r: 1, g: 0, b: 0, a: 1 });
      await sprite.anchor(0, { x: 10, y: 10 });
      await sprite.additive(0, 100);
      await sprite.flipH(0);
      await sprite.flipV(0);
      await sprite.parameter(Easing.None, 0, 0, 'Additive');

      const axis = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      await axis.moveX(0, 50);
      await axis.moveY(0, 240);

      const state = await sprite.stateAt(0);
      expect(state.anchor.x).toBeCloseTo(10, 4);
      expect(state.color.r).toBeCloseTo(1, 4);
      expect(state.additive).toBe(true);
      expect(state.flipH).toBe(true);
      expect(state.flipV).toBe(true);
      expect(await sprite.flipHAt(0)).toBe(true);
      expect(await sprite.flipVAt(0)).toBe(true);

      const axisState = await axis.stateAt(0);
      expect(axisState.position.x).toBeCloseTo(50, 4);
      expect(axisState.position.y).toBeCloseTo(240, 4);
    } finally {
      sb.dispose();
    }
  });

  it('returns typed animation and sample handles with listings and helpers', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Pass');
      const animation = await layer.createAnimation({
        path: 'sb/frame.png',
        frames: 4,
        frameDelay: 50,
        loopType: OsbLoopType.LoopForever,
        origin: OsbOrigin.Centre,
        position: { x: 0, y: 0 },
      });
      expect(Animation.instanceOf(animation)).toBe(true);
      expect(OsbClientSprite.instanceOf(animation)).toBe(true);
      expect(await animation.loopDuration()).toBe(200);
      expect(await animation.texturePathAt(100)).toBe('sb/frame2.png');
      expect(await animation.endTime()).toBe(0);
      await animation.fade(0, 100, 0, 1);
      const listed = await layer.sprites();
      expect(listed.sprites[0]?.sprite).toBe(0);
      expect(listed.sprites[0]?.animation?.frames).toBe(4);

      const sample = await layer.createSample('audio/hit.wav', 100, 80);
      expect(Sample.instanceOf(sample)).toBe(true);
      const info = await sample.info();
      expect(info.path).toBe('audio/hit.wav');
      expect(info.volume).toBe(80);
      expect(info.exclude).toBe(false);
      await sample.setExclude(true);
      expect((await layer.samples()).samples[0]?.exclude).toBe(true);
    } finally {
      sb.dispose();
    }
  });

  it('edits sprite commands, stats, bounds and initial state', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, { x: 320, y: 240 });
      await sprite.command({
        kind: 'move',
        startTime: 0,
        endTime: 1000,
        easing: Easing.None,
        start: { x: 0, y: 0 },
        end: { x: 100, y: 0 },
      });
      await sprite.command({
        kind: 'fade',
        startTime: 0,
        endTime: 1000,
        easing: Easing.OutQuad,
        start: 0,
        end: 1,
        cubicBezier: CubicBezierEasing(0.42, 0, 0.58, 1),
      });
      const state = await sprite.stateAt(500);
      expect(state.position.x).toBeCloseTo(50, 6);
      const commands = await sprite.commands();
      expect(commands.commands).toHaveLength(2);
      const fade = commands.commands.find(command => command.kind === 'fade');
      expect(fade?.cubicBezier).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1 });
      const stats = await sprite.commandStats();
      expect(stats.commandCount).toBe(2);
      expect(stats.commandCost).toBe(2);
      expect(stats.hasMoveCommand).toBe(true);
      expect(stats.hasFadeCommand).toBe(true);
      expect(await sprite.isActive(500)).toBe(true);
      expect(await sprite.isActive(1500)).toBe(false);
      const range = await sprite.timeRange();
      expect(range.start).toBe(0);
      expect(range.end).toBe(1000);
      expect(await sprite.inScreenBounds({ size: { x: 100, y: 100 }, time: 500 })).toBe(true);

      const updated = await sprite.setInitialState({
        name: 'Dot',
        texturePath: 'sb/new.png',
        position: { x: 10, y: 20 },
        exclude: true,
        commandSplitThreshold: 5,
        opacity: 0.5,
      });
      expect(updated.name).toBe('Dot');
      expect(updated.texturePath).toBe('sb/new.png');
      expect(updated.exclude).toBe(true);
      expect(updated.commandSplitThreshold).toBe(5);
      await sprite.setName('Renamed');
      await sprite.setExclude(false);
      const info = await sprite.info();
      expect(info.name).toBe('Renamed');
      expect(info.exclude).toBe(false);

      expect(
        await sprite.clearCommands({ kind: 'fade', fromTime: 200, toTime: 800, cleanCut: true })
      ).toBe(true);
      const afterCut = await sprite.commandStats();
      expect(afterCut.byKind.find(entry => entry.kind === 'fade')?.count).toBe(2);
      expect(await sprite.clearAllCommands()).toBe(true);
      expect((await sprite.commands()).commands).toHaveLength(0);
    } finally {
      sb.dispose();
    }
  });

  it('exposes generator context random, fft and authoring helpers', async () => {
    const sb = new OsbRuntime();
    try {
      const configured = await sb.generator.configureContext({
        name: 'Effect',
        baseName: 'base',
        storyboardFolder: 'sb',
        multithreaded: true,
        randomSeed: 42,
      });
      expect(configured.name).toBe('Effect');
      expect(configured.baseName).toBe('base');
      expect(configured.storyboardFolder).toBe('sb');
      expect(configured.multithreaded).toBe(true);
      expect(configured.randomSeed).toBe(42);

      expect((await sb.generator.seed(99)).seed).toBe(99);
      expect((await sb.generator.randomSeed()).seed).toBe(99);
      const firstInt = (await sb.generator.randomInt({ min: 0, max: 1000 })).value;
      await sb.generator.seed(99);
      const secondInt = (await sb.generator.randomInt({ min: 0, max: 1000 })).value;
      expect(secondInt).toBe(firstInt);

      expect(await sb.generator.getFftFrequency({ customFrequency: 1000 })).toBe(1000);
      expect(await sb.audio.getFftFrequency({ customFrequency: 2000 })).toBe(2000);
      const fft = await sb.generator.getFft({
        time: 0,
        magnitudes: 4,
        floatingPointValues: 16,
        lengthMultiplier: 2,
      });
      expect(fft.magnitudes).toHaveLength(8);

      await sb.generator.addDependency('dep.txt');
      expect(await sb.generator.isWatched('dep.txt')).toBe(true);
      await sb.generator.log('one');
      await sb.generator.log({ text: 'two' });
      expect(await sb.generator.logText()).toBe('one\ntwo\n');
      await sb.generator.setLog({ text: 'reset' });
      expect(await sb.generator.logText()).toBe('reset\n');
      const info = await sb.generator.contextInfo();
      expect(info.dependencies).toContain('dep.txt');
      expect(info.log).toBe('reset\n');
    } finally {
      sb.dispose();
    }
  });

  it('runs typed keyframe and helper clients', async () => {
    const channel = {
      keys: [
        { time: 0, value: [1] },
        { time: 100, value: [2] },
      ],
    };
    const scaled = (await CoreKeyframe.scaleKeyframes({ channel, factor: 3 })) as unknown as {
      keys: { time: number; value: number[] }[];
    };
    expect(scaled.keys[0]?.value[0]).toBeCloseTo(3, 6);
    expect(scaled.keys[1]?.value[0]).toBeCloseTo(6, 6);
    const flattened = (await CoreKeyframe.flatten({
      channel: {
        keys: [
          { time: 0, value: [0, 2] },
          { time: 100, value: [2, 4] },
        ],
      },
      mode: 'mean',
    })) as unknown as { keys: { value: number[] }[] };
    expect(flattened.keys[0]?.value[0]).toBeCloseTo(1, 6);

    const command = {
      kind: 'fade',
      startTime: 0,
      endTime: 100,
      easing: Easing.None,
      cubicBezier: null,
      start: { kind: 'scalar', value: 0 },
      end: { kind: 'scalar', value: 1 },
    } as unknown as StoryboardCommand;
    const shifted = (await CoreCommand.shiftCommands({
      commands: [command],
      delta: 100,
    })) as StoryboardCommand[];
    expect(shifted[0]?.startTime).toBe(100);
    expect(shifted[0]?.endTime).toBe(200);

    const lightened = (await CoreColor.lighten({
      color: { r: 0.5, g: 0.5, b: 0.5, a: 1 },
      amount: 0.1,
    })) as { r: number };
    expect(lightened.r).toBeGreaterThan(0.5);

    const anchor = (await CoreOrigin.resolveAnchor({
      origin: OsbOrigin.Centre,
      anchor: { x: 10, y: -5 },
      width: 100,
      height: 100,
    })) as { x: number; y: number };
    expect(anchor.x).toBeCloseTo(60, 6);
    expect(anchor.y).toBeCloseTo(45, 6);

    expect(
      await CoreEasing.stretchEasing({
        easing: Easing.InQuad,
        t: 50,
        from: 0,
        to: 100,
      })
    ).toBeCloseTo(0.25, 6);

    const timeline = (await CoreTimeline.shift({
      timeline: { clips: [{ start: 0, channel }] },
      delta: 100,
    })) as { clips: { start: number }[] };
    expect(timeline.clips[0]?.start).toBe(100);
  });

  it('accepts options objects for the handle-bound osbClient', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      expect(OsbClientLayer.instanceOf(layer)).toBe(true);

      const sprite = await layer.createSprite({
        path: 'sb/dot.png',
        origin: OsbOrigin.Centre,
      });
      expect(OsbClientSprite.instanceOf(sprite)).toBe(true);

      await sprite.command({
        kind: 'move',
        startTime: 0,
        endTime: 1000,
        easing: Easing.None,
        start: { x: 0, y: 0 },
        end: { x: 100, y: 0 },
      });
      const state = await sprite.stateAt({ time: 500 });
      expect(state.position.x).toBeCloseTo(50, 4);
    } finally {
      sb.dispose();
    }
  });

  it('surfaces bridge errors', async () => {
    await expect(osb.audio.fft({ path: 'does-not-exist.wav' })).rejects.toThrow();
  });

  it('raises typed errors for bridge failures', async () => {
    const error = await osb.audio
      .fft({ path: 'does-not-exist.wav' })
      .catch((value: unknown) => value);
    expect(error).toBeInstanceOf(TochiResError);
    expect(error).toBeInstanceOf(ResponseError);
    expect(error).toMatchObject({
      code: ErrorCode.ApiBadRequest,
      category: 'api',
      name: 'ResponseError',
    });
  });

  it('drives the curve library', async () => {
    const curve = {
      kind: CurveKind.Linear,
      points: [
        { x: 0, y: 0 },
        { x: 100, y: 0 },
      ],
    };
    expect(await Curve.length({ curve })).toBeCloseTo(100, 6);
    expect((await Curve.point({ curve, t: 0.5 })).x).toBeCloseTo(50, 6);
    expect((await Curve.sample({ curve, count: 3 })).points).toHaveLength(3);
    expect((await Curve.boundingBox({ curve })).max.x).toBeCloseTo(100, 6);
    const simplified = await Parsing.simplify({
      points: [
        { x: 0, y: 0 },
        { x: 1, y: 0.05 },
        { x: 2, y: 0 },
        { x: 3, y: 0 },
      ],
      tolerance: 0.1,
    });
    expect(simplified.points).toHaveLength(2);
    expect((await Curve.normal({ curve, t: 0.5 })).x).toBeCloseTo(0, 6);
    expect(await Curve.curvature({ curve, t: 0.5 })).toBeCloseTo(0, 6);
    expect(await Curve.distanceTo({ curve, point: { x: 50, y: 10 } })).toBeCloseTo(10, 6);
    expect((await Curve.offset({ curve, distance: 5 })).points).toHaveLength(2);
    expect(
      (
        await Curve.arc({
          center: { x: 0, y: 0 },
          radius: 10,
          startAngle: 0,
          sweepAngle: 180,
          count: 3,
        })
      ).points
    ).toHaveLength(3);
    expect(
      (await Curve.ellipse({ center: { x: 0, y: 0 }, radiusX: 4, radiusY: 2, count: 4 })).points
    ).toHaveLength(4);
    const hit = await Curve.lineIntersect({
      a1: { x: 0, y: 0 },
      a2: { x: 10, y: 10 },
      b1: { x: 0, y: 10 },
      b2: { x: 10, y: 0 },
    });
    expect(hit?.x).toBeCloseTo(5, 6);
    const fit = await Curve.fit({
      points: [
        { x: 0, y: 0 },
        { x: 25, y: 0 },
        { x: 50, y: 0 },
        { x: 75, y: 0 },
        { x: 100, y: 0 },
      ],
      tolerance: 0.5,
    });
    expect(fit.curves).toHaveLength(1);
    expect(
      (
        await Curve.stroke({
          points: [
            { x: 0, y: 0 },
            { x: 10, y: 0 },
          ],
          width: 2,
        })
      ).points
    ).toHaveLength(4);
    const square = (x: number) => [
      { x, y: 0 },
      { x: x + 10, y: 0 },
      { x: x + 10, y: 10 },
      { x, y: 10 },
    ];
    const intersection = await Curve.boolean({
      subject: square(0),
      clip: square(5),
      operation: BooleanOperation.Intersection,
    });
    expect(intersection.contours).toHaveLength(1);
  });

  it('unwraps osbClient single-field results', async () => {
    expect(typeof (await Core.version())).toBe('string');
    expect(typeof (await Core.applyEasing({ easing: Easing.None, t: 0.5 }))).toBe('number');
    expect(
      typeof (await Core.inScreenBounds({
        position: { x: 427, y: 240 },
        size: { x: 100, y: 100 },
        rotation: 0,
        origin: { x: 50, y: 50 },
      }))
    ).toBe('boolean');
    expect(
      await Curve.lineIntersect({
        a1: { x: 0, y: 0 },
        a2: { x: 10, y: 0 },
        b1: { x: 0, y: 10 },
        b2: { x: 10, y: 10 },
      })
    ).toBeNull();
  });

  it('diagnoses storyboards and mapsets', async () => {
    const report = await osb.diagnostics.diagnoseOsu({
      text: 'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n',
    });
    expect(report.errorCount).toBeGreaterThanOrEqual(1);
  });

  it('optimizes storyboards', async () => {
    const result = await osb.optimize.optimizeOsb({
      text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n',
      options: { deduplicate: true },
    });
    expect(result.stats.deduplicated).toBe(1);
    expect(result.osb).toContain('Sprite');
  });

  it('exports a rich authored storyboard through optimizeStoryboard and round-trips', async () => {
    class Rich extends OsbGenerator {
      async generate(): Promise<void> {
        const background = await this.getLayer('Background');
        const bg = await background.createSprite('sb/bg.png', OsbOrigin.Centre, {
          x: 320,
          y: 240,
        });
        await bg.move(Easing.OutQuad, 0, 5000, { x: 320, y: 240 }, { x: 320, y: 230 });
        await bg.scale(Easing.OutQuad, 0, 5000, 1, 1.1);
        await bg.fade(Easing.None, 0, 1000, 0, 1);
        await bg.colorHsb(
          Easing.InOutSine,
          0,
          1000,
          { r: 0, g: 1, b: 1, a: 1 },
          { r: 1 / 3, g: 1, b: 1, a: 1 }
        );

        const foreground = await this.getLayer('Foreground');
        for (let i = 0; i < 4; i += 1) {
          const x = 40 + i * 20;
          const bar = await foreground.createSprite('sb/bar.png', OsbOrigin.BottomCentre, {
            x,
            y: 430,
          });
          await bar.scaleVec(Easing.OutQuart, 0, 5000, { x: 0, y: 0.1 }, { x: 0, y: 1 });
          await bar.rotate(Easing.InOutCubic, 0, 5000, 0, 6.283185307179586);
          await bar.additive(0, 1000);
          await bar.flipH(100, 500);
          await bar.flipV(200, 600);
          await bar.moveX(Easing.InOutQuad, 0, 2500, x, x + 3);
          await bar.moveY(Easing.OutQuad, 0, 2500, 430, 420);
          await bar.startLoopGroup(3000, 2);
          await bar.fade(Easing.OutQuad, 0, 250, 0.2, 1);
          await bar.fade(Easing.InQuad, 250, 500, 1, 0.2);
          await bar.scale(Easing.OutQuad, 0, 500, 0.5, 1.5);
          await bar.endGroup();
          await bar.startTriggerGroup('Passing', 1000, 2000, 1);
          await bar.fade(Easing.None, 0, 100, 1, 0);
          await bar.endGroup();
        }

        const pass = await this.getLayer('Pass');
        for (let i = 0; i < 2; i += 1) {
          const particle = await pass.createAnimation({
            path: 'sb/particle.png',
            frames: 4,
            frameDelay: 50,
            loopType: OsbLoopType.LoopForever,
            origin: OsbOrigin.Centre,
            position: { x: 100 + i * 25, y: 200 },
          });
          await particle.move(
            Easing.OutExpo,
            0,
            4000,
            { x: 100 + i * 25, y: 240 },
            { x: 120 + i * 25, y: 0 }
          );
          await particle.scale(Easing.InCirc, 0, 4000, 1, 0);
          await particle.fade(Easing.OutQuad, 0, 4000, 1, 0);
          await pass.createSample('audio/hit.wav', 1500 + i * 100, 80);
        }

        const lyrics = await this.getLayer('Lyrics');
        for (const [i, name] of ['hello', 'world'].entries()) {
          const line = await lyrics.createSprite(`sb/${name}.png`, OsbOrigin.Centre, {
            x: 320,
            y: 200 + i * 40,
          });
          await line.scaleVec(Easing.OutBack, 0, 80, { x: 0.8, y: 0.8 }, { x: 1, y: 1 });
          await line.fade(Easing.OutQuad, 0, 500, 0, 1);
          await line.fade(Easing.InQuad, 1500, 2000, 1, 0);
          await line.moveY(Easing.OutSine, 0, 2000, 240, 200);
        }

        const group = await this.getLayer('Group');
        const child = await group.createGroup();
        await child.reverseDepth(true);
        await child.addIndex(3);
        const groupSprite = await child.createSprite('sb/group-child.png', OsbOrigin.TopLeft, {
          x: 10,
          y: 10,
        });
        await groupSprite.anchor(Easing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 20, y: 10 });
        await groupSprite.fade(Easing.None, 0, 1000, 0, 1);
      }
    }
    const effect = new Rich();
    try {
      await effect.generate();
      const storyboard = await effect.storyboard();
      const result = await osb.optimize.optimizeStoryboard({}, storyboard);
      expect(result.osb).toContain('"sb/hello.png"');
      expect(result.osb).toContain('L,');
      expect(result.osb).toContain('T,Passing');
      expect(result.osb).toContain('P,');
      const report = await osb.diagnostics.diagnoseOsb(result.osb);
      expect(report.errorCount).toBe(0);
      expect(report.warningCount).toBe(0);
      const parsed = await Parsing.parseOsb({ text: result.osb });
      expect(parsed.spriteCount).toBe(10);

      const flat = await osb.optimize.optimizeStoryboard(
        { flattenLoops: true, flattenTriggers: true, sortSprites: true },
        storyboard
      );
      expect(flat.osb).not.toMatch(/^\s*L,/m);
      expect(flat.osb).not.toMatch(/^\s*T,/m);
      expect(flat.stats.loopsFlattened).toBeGreaterThan(0);
      expect(flat.stats.triggersFlattened).toBeGreaterThan(0);

      const sb = new OsbRuntime();
      try {
        await sb.generator.importOsb(result.osb);
        const reimported = await sb.generator.storyboard();
        const again = await osb.optimize.optimizeStoryboard({}, reimported);
        expect(again.osb).toBe(result.osb);
      } finally {
        sb.dispose();
      }
    } finally {
      effect.dispose();
    }
  });

  it('preserves parameter subtypes through command-channel helpers', async () => {
    const commands = [
      {
        kind: 'parameter',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        start: { kind: 'parameter', value: { additive: 1 } },
        end: { kind: 'parameter', value: { additive: 1 } },
      },
      {
        kind: 'parameter',
        startTime: 100,
        endTime: 200,
        easing: Easing.None,
        start: { kind: 'parameter', value: { flipHorizontal: 1 } },
        end: { kind: 'parameter', value: { flipHorizontal: 1 } },
      },
    ] as unknown as StoryboardCommand[];
    const scaled = await osb.helpers.keyframe.transformCommands(
      commands,
      'parameter',
      'keyframe.scaleKeyframes',
      { factor: 2 }
    );
    expect(scaled).toHaveLength(2);
    const scaledStart = (index: number) =>
      (
        scaled[index]?.start as
          | { value?: { additive?: number; flipHorizontal?: number } }
          | undefined
      )?.value;
    const scaledEnd = (index: number) =>
      (scaled[index]?.end as { value?: { additive?: number; flipHorizontal?: number } } | undefined)
        ?.value;
    expect(scaledStart(0)).toEqual({ additive: 2 });
    expect(scaledEnd(0)).toEqual({ additive: 2 });
    expect(scaledStart(1)).toEqual({ flipHorizontal: 2 });
    expect(scaledEnd(1)).toEqual({ flipHorizontal: 2 });
  });

  it('honours sprite transforms and inheritance flags in 2D helper scenes', async () => {
    const scene = {
      root: {
        transform: {
          position: { keys: [{ time: 0, value: [10, 0] }] },
          opacity: { keys: [{ time: 0, value: [0.5] }] },
          color: { keys: [{ time: 0, value: [1, 0, 0, 1] }] },
        },
        inheritsOpacity: false,
        inheritsColor: false,
        inheritsTransform: false,
        children: [
          {
            sprite: {
              texturePath: 'sb/dot.png',
              origin: OsbOrigin.Centre,
              transform: {
                position: {
                  keys: [
                    { time: 0, value: [0, 0] },
                    { time: 100, value: [100, 0] },
                  ],
                },
              },
            },
          },
        ],
      },
    };
    const resolved = await osb.helpers.scene2d.resolve(scene, {
      startTime: 0,
      endTime: 100,
      timeStep: 100,
    });
    const move = resolved[0]?.commands.find(command => command.kind === 'move');
    const start = (move?.start as { value?: { x: number } } | undefined)?.value;
    const end = (move?.end as { value?: { x: number } } | undefined)?.value;
    expect(start?.x).toBeCloseTo(0, 6);
    expect(end?.x).toBeCloseTo(100, 6);
    const fade = resolved[0]?.commands.find(command => command.kind === 'fade');
    expect((fade?.start as { value?: number } | undefined)?.value).toBeCloseTo(1, 6);
    const color = resolved[0]?.commands.find(command => command.kind === 'color');
    const colorValue = (color?.start as { value?: { r: number; g: number } } | undefined)?.value;
    expect(colorValue?.r).toBeCloseTo(1, 6);
    expect(colorValue?.g).toBeCloseTo(1, 6);
  });

  it('round-trips a rich osu beatmap preserving format and timing flags', async () => {
    const text =
      'osu file format v13\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n' +
      '[Events]\n0,0,"bg.jpg",0,0\nVideo,0,"vid.mp4",0,0\n' +
      '[TimingPoints]\n1000,500,4,2,0,60,1,8\n5000,-50,4,2,0,60,0,8\n' +
      '[Colours]\nCombo1 : 255, 0, 0\nCombo2 : 0, 255, 0\n' +
      '[HitObjects]\n' +
      '200,200,1500,2,0,B|300:300|400:200,2,140\n' +
      '256,192,3000,8,0,4000,0:0:0:0:\n' +
      '100,100,4500,128,0,5000:0:0:0:0:\n' +
      '50,50,6000,5,0,0:0:0:0:\n';
    const beatmap = await Parsing.parseOsu({ text });
    expect(beatmap.formatVersion).toBe(13);
    expect(beatmap.backgroundPath).toBe('bg.jpg');
    expect(beatmap.comboColors).toHaveLength(2);
    expect(beatmap.timingPoints[0]?.omitFirstBarLine).toBe(true);
    expect(beatmap.timingPoints[0]?.effectFlags).toBe(8);
    expect(beatmap.timingPoints[0]?.sampleSet).toBe('Soft');
    expect(beatmap.timingPoints[0]?.volume).toBe(60);
    expect(beatmap.hitObjects[0]?.endPosition).toBeDefined();
    expect(beatmap.hitObjects[0]?.slider?.travelCount).toBe(2);
    const exported = await Parsing.exportOsu({ beatmap });
    expect(exported.text).toContain('osu file format v13');
    expect(exported.text).toContain('1000,500,4,2,0,60,1,8');
    expect(exported.text).toContain('5000,-50,4,2,0,60,0,8');
    const reparsed = await Parsing.parseOsu({ text: exported.text });
    expect(reparsed.formatVersion).toBe(13);
    expect(reparsed.timingPoints[0]?.sampleSet).toBe('Soft');
    expect(reparsed.timingPoints[0]?.volume).toBe(60);
    expect(reparsed.hitObjects).toHaveLength(beatmap.hitObjects.length);
    expect(reparsed.hitObjects[0]?.slider?.repeats).toBe(2);
    expect(reparsed.hitObjects[0]?.slider?.tipPosition).toEqual(
      beatmap.hitObjects[0]?.slider?.tipPosition
    );
    const report = await osb.diagnostics.diagnoseOsu({ text: exported.text });
    expect(report.errorCount).toBe(0);
  });

  it('surfaces image errors', async () => {
    await expect(osb.image.info({ path: 'does-not-exist.png' })).rejects.toThrow();
  });

  it('surfaces media errors', async () => {
    await expect(osb.media.info({ path: 'does-not-exist.mp4' })).rejects.toThrow();
  });

  it('runs a generator-backed effect', async () => {
    class Pulse extends OsbGenerator {
      async generate(): Promise<void> {
        await this.createSprite('Foreground', 'sb/dot.png', OsbOrigin.Centre);
      }
    }
    const effect = new Pulse();
    try {
      await effect.generate();
      expect(await effect.spriteCount()).toBe(1);
    } finally {
      effect.dispose();
    }
  });

  it('reads back the built storyboard', async () => {
    class Effect extends OsbGenerator {
      async generate(): Promise<void> {
        const layer = await this.getLayer('Foreground');
        const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
        await sprite.command('fade', 0, 1000, Easing.None, 0, 1);
      }
    }
    const effect = new Effect();
    try {
      await effect.generate();
      const storyboard = await effect.storyboard();
      const foreground = storyboard.layers.find(layer => layer.identifier === 'Foreground');
      expect(foreground?.sprites[0]?.texturePath).toBe('sb/dot.png');
      expect(foreground?.sprites[0]?.commands[0]?.kind).toBe('fade');
    } finally {
      effect.dispose();
    }
  });

  it('authors a sprite through the layer/sprite facade', async () => {
    class Effect extends OsbGenerator {
      async generate(): Promise<void> {
        const layer = await this.getLayer('Foreground');
        const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
        await sprite.command('move', 0, 1000, Easing.None, { x: 0, y: 0 }, { x: 100, y: 0 });
        await sprite.startLoopGroup(1000, 2);
        await sprite.command('fade', 0, 100, Easing.None, 0, 1);
        await sprite.command('fade', 150, 150, Easing.None, 1, 1);
        await sprite.endGroup();
        expect((await sprite.stateAt(500)).position.x).toBeCloseTo(50, 4);
        expect(await this.spriteCount()).toBe(1);
      }
    }
    const effect = new Effect();
    try {
      await effect.generate();
    } finally {
      effect.dispose();
    }
  });

  it('animates and samples a sprite anchor', async () => {
    class Effect extends OsbGenerator {
      async generate(): Promise<void> {
        const layer = await this.getLayer('Foreground');
        const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
        await sprite.command('anchor', 0, 1000, Easing.None, { x: 0, y: 0 }, { x: 100, y: 50 });
        const mid = (await sprite.stateAt(500)).anchor;
        expect(mid.x).toBeCloseTo(50, 4);
        expect(mid.y).toBeCloseTo(25, 4);
      }
    }
    const effect = new Effect();
    try {
      await effect.generate();
    } finally {
      effect.dispose();
    }
  });

  it('nests groups through the object facade', async () => {
    class Effect extends OsbGenerator {
      async generate(): Promise<void> {
        const group = await this.getLayer('Group');
        await group.createSprite('sb/group.png', OsbOrigin.Centre);
        const child = await group.createGroup();
        await child.createSprite('sb/child.png', OsbOrigin.Centre);
        await child.reverseDepth(true);
        await child.addIndex(3);
        await child.addIndex(-1);
        const indexes = await child.indexes();
        expect(indexes.highest).toBe(3);
        expect(indexes.lowest).toBe(-1);
        expect(await this.spriteCount()).toBe(2);
        await child.discard();
        expect(await this.spriteCount()).toBe(1);
      }
    }
    const effect = new Effect();
    try {
      await effect.generate();
    } finally {
      effect.dispose();
    }
  });

  it('applies group transforms to descendant sprites', async () => {
    class Effect extends OsbGenerator {
      async generate(): Promise<void> {
        const foreground = await this.getLayer('Foreground');
        const group = await foreground.createGroup();
        await group.move(Easing.None, 0, 1000, { x: 0, y: 0 }, { x: 100, y: 0 });
        await group.rotate(Easing.None, 0, 1000, 0, Math.PI / 2);
        await group.scale(Easing.None, 0, 1000, 1, 2);
        await group.fade(Easing.None, 0, 1000, 1, 0.5);
        const child = await group.createSprite('sb/dot.png', OsbOrigin.Centre, {
          x: 10,
          y: 0,
        });
        const mid = await child.stateAt(500);
        const quarterTurn = Math.PI / 4;
        expect(mid.position.x).toBeCloseTo(50 + 15 * Math.cos(quarterTurn), 4);
        expect(mid.position.y).toBeCloseTo(15 * Math.sin(quarterTurn), 4);
        expect(mid.rotation).toBeCloseTo(quarterTurn, 4);
        expect(mid.scale.x).toBeCloseTo(1.5, 4);
        expect(mid.opacity).toBeCloseTo(0.75, 4);
        const groupState = await group.stateAt(500);
        expect(groupState.position.x).toBeCloseTo(50, 4);
        expect(groupState.rotation).toBeCloseTo(quarterTurn, 4);
        expect(await group.isActive(500)).toBe(true);
        await group.clearAllCommands();
        expect(await group.isActive(500)).toBe(false);
      }
    }
    const effect = new Effect();
    try {
      await effect.generate();
    } finally {
      effect.dispose();
    }
  });

  it('runs the 3D motion-graphics keyframe helpers', async () => {
    const scaled = await osb.helpers.keyframe.scaleKeyframes(
      {
        keys: [
          { time: 0, value: [1, 2] },
          { time: 100, value: [3, 4] },
        ],
      },
      2
    );
    expect(scaled.keys[1]?.value[0]).toBeCloseTo(6, 6);
    expect(scaled.keys[1]?.value[1]).toBeCloseTo(8, 6);

    const mirrored = await osb.helpers.keyframe.mirror(
      {
        keys: [
          { time: 0, value: [10] },
          { time: 10, value: [20] },
        ],
      },
      { pivot: 100 }
    );
    expect(mirrored.keys[0]?.value[0]).toBeCloseTo(190, 6);

    const orbit = await osb.helpers.scene3d.orbit({ radius: 10, count: 5 });
    expect(orbit.keys).toHaveLength(5);

    const points = await osb.helpers.keyframe.scatter({ seed: 1, count: 3 });
    expect(points).toHaveLength(3);

    expect(await osb.helpers.keyframe.stagger(3, 100)).toBe(300);
  });

  it('matches the shared easing and timeline golden corpus', async () => {
    const corpus = JSON.parse(
      readFileSync(
        fileURLToPath(
          new URL(
            '../../../crates/osb-runtime/tests/golden/helpers/easing_timeline.json',
            import.meta.url
          )
        ),
        'utf8'
      )
    ) as {
      easing: { name: string; input: Record<string, any>; expected: number | number[] }[];
      timeline: {
        input: { clips: unknown[] };
        duration: number;
        flush: { clips: { start: number; channel: { keys: { time: number }[] } }[] };
      };
    };
    for (const testCase of corpus.easing) {
      const easing = (Easing as Record<string, Easing>)[testCase.input.easing] ?? Easing.None;
      let actual: number | number[];
      switch (testCase.name) {
        case 'amplifyEasing':
          actual = await osb.helpers.easing.amplify(
            easing,
            testCase.input.t,
            testCase.input.amount
          );
          break;
        case 'stretchEasing':
          actual = await osb.helpers.easing.stretch(
            easing,
            testCase.input.t,
            testCase.input.from,
            testCase.input.to
          );
          break;
        case 'reverseEasing':
          actual = await osb.helpers.easing.reverse(easing, testCase.input.t);
          break;
        case 'mirrorEasing':
          actual = await osb.helpers.easing.mirror(easing, testCase.input.t);
          break;
        case 'pingPongEasing':
          actual = await osb.helpers.easing.pingPong(easing, testCase.input.t);
          break;
        case 'sampleEasing':
          actual = await osb.helpers.easing.sample(easing, testCase.input.count);
          break;
        case 'sampleBezier':
          actual = await osb.helpers.easing.sampleBezier(
            testCase.input.x1,
            testCase.input.y1,
            testCase.input.x2,
            testCase.input.y2,
            testCase.input.count
          );
          break;
        default:
          throw new Error(`unknown easing case ${testCase.name}`);
      }
      if (Array.isArray(testCase.expected)) {
        const expected = testCase.expected as number[];
        const values = actual as number[];
        expect(values).toHaveLength(expected.length);
        values.forEach((value, index) => expect(value).toBeCloseTo(expected[index]!, 6));
      } else {
        expect(actual as number).toBeCloseTo(testCase.expected, 6);
      }
    }

    const timeline = corpus.timeline.input as never;
    expect(await osb.helpers.timeline.duration(timeline)).toBeCloseTo(corpus.timeline.duration, 6);
    const flushed = await osb.helpers.timeline.flush(timeline);
    expect(flushed.clips.map(clip => clip.channel.keys.map(key => key.time))).toEqual(
      corpus.timeline.flush.clips.map(clip => clip.channel.keys.map(key => key.time))
    );
  });

  it('re-eases and retimes a whole 3D scene', async () => {
    const scene = {
      nodes: [
        {
          sprite: 'sb/dot.png',
          position: [
            { time: 0, value: [0, 0, 0] },
            { time: 100, value: [100, 0, 0] },
          ],
          children: [
            {
              sprite: 'sb/child.png',
              zDepth: [
                { time: 0, value: 0 },
                { time: 100, value: 10 },
              ],
            },
          ],
        },
      ],
      camera: {
        position: [
          { time: 0, value: [0, 0, 5] },
          { time: 100, value: [0, 0, 10] },
        ],
      },
    };
    const eased = (await osb.helpers.scene3d.applyEasing(scene, {
      easing: 'InQuad',
      samples: 4,
    })) as typeof scene;
    expect(eased.nodes[0]!.children[0]!.zDepth.length).toBeGreaterThan(2);
    expect(eased.camera.position.length).toBeGreaterThan(2);
    const retimed = (await osb.helpers.scene3d.retime(eased, {
      factor: 2,
    })) as typeof scene;
    expect(retimed.nodes[0]!.position.at(-1)!.time).toBe(200);
    const bezier = (await osb.helpers.scene3d.applyBezier(scene, {
      x1: 0.42,
      y1: 0,
      x2: 0.58,
      y2: 1,
      samples: 4,
    })) as typeof scene;
    expect(bezier.nodes[0]!.position.length).toBeGreaterThan(2);

    const look = await osb.helpers.scene3d.lookAt([0, 0, 0], [0, 0, 10], {
      up: [0, 1, 0],
    });
    expect(look[0]).toBeCloseTo(0, 6);
    expect(look[1]).toBeCloseTo(0, 6);
    expect(look[2]).toBeCloseTo(0, 6);
    const positions = {
      keys: [
        { time: 0, value: [0, 0, 0] },
        { time: 100, value: [10, 0, 0] },
      ],
    };
    const facing = await osb.helpers.scene3d.lookAtChannel(positions, [0, 0, 10]);
    expect(facing.keys).toHaveLength(2);
    const trails = await osb.helpers.scene3d.trail(positions, { count: 3, spacing: 100 });
    expect(trails).toHaveLength(3);
    expect(trails[2]!.keys[0]!.time).toBe(200);
    const billboard = await osb.helpers.scene3d.billboard([0, 0, 0], [0, 0, 5], { up: [0, 1, 0] });
    expect(billboard.every(value => Math.abs(value) < 1e-6)).toBe(true);
    const text = (await osb.helpers.scene3d.text('AB', {
      lineHeight: 16,
      glyphs: {
        A: { sprite: 'sb/a.png', advance: 10, width: 8, height: 12 },
        B: { sprite: 'sb/b.png', advance: 9, width: 8, height: 12 },
      },
    })) as { glyphs: unknown[] };
    expect(text.glyphs).toHaveLength(2);
  });

  it('runs the 2D command helpers', async () => {
    const commands = [
      {
        kind: 'fade',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        start: { kind: 'scalar', value: 0 },
        end: { kind: 'scalar', value: 1 },
      },
      {
        kind: 'fade',
        startTime: 200,
        endTime: 300,
        easing: Easing.None,
        start: { kind: 'scalar', value: 1 },
        end: { kind: 'scalar', value: 0 },
      },
    ] as unknown as StoryboardCommand[];

    const shifted = await osb.helpers.command.shiftCommands(commands, 50);
    expect(shifted[0]?.startTime).toBe(50);

    const selected = await osb.helpers.command.selectCommands(commands, {
      start: 150,
    });
    expect(selected).toHaveLength(1);
    expect(selected[0]?.startTime).toBe(200);

    const merged = await osb.helpers.command.mergeCommands(commands);
    expect(merged).toHaveLength(2);

    const duplicated = await osb.helpers.command.duplicateCommands(commands, {
      offset: 1000,
      count: 2,
    });
    expect(duplicated).toHaveLength(4);
  });

  it('shares the motion-graphics helpers between 2D and 3D', async () => {
    // A 2D channel (no Z): the Z axis is optional.
    const scaled = await osb.helpers.keyframe.scaleKeyframes(
      {
        keys: [
          { time: 0, value: [1, 2] },
          { time: 100, value: [3, 4] },
        ],
      },
      2
    );
    expect(scaled.keys[1]?.value).toEqual([6, 8]);

    // A 3D channel uses the same helper.
    const moved = await osb.helpers.keyframe.offsetKeyframes(
      { keys: [{ time: 0, value: [1, 2, 3] }] },
      1
    );
    expect(moved.keys[0]?.value).toEqual([2, 3, 4]);

    // The 3D constructor and the shared origin/anchor helper.
    const orbit = await osb.helpers.scene3d.orbit({ radius: 10, count: 5 });
    expect(orbit.keys).toHaveLength(5);
    const resolved = await osb.helpers.origin.resolveAnchor(
      OsbOrigin.Centre,
      { x: 10, y: -5 },
      100,
      100
    );
    expect(resolved.x).toBeCloseTo(60, 6);
    expect(resolved.y).toBeCloseTo(45, 6);

    // The same keyframe helper applied to a 2D command channel.
    const commands = [
      {
        kind: 'fade',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        start: { kind: 'scalar', value: 0 },
        end: { kind: 'scalar', value: 1 },
      },
      {
        kind: 'fade',
        startTime: 100,
        endTime: 200,
        easing: Easing.None,
        start: { kind: 'scalar', value: 1 },
        end: { kind: 'scalar', value: 0 },
      },
    ] as unknown as StoryboardCommand[];
    const flattened = await osb.helpers.keyframe.transformCommands(
      commands,
      'fade',
      'keyframe.flatten',
      { mode: 'mean' }
    );
    expect(flattened).toHaveLength(1);
    expect(flattened[0]?.startTime).toBe(0);
    expect(flattened[0]?.endTime).toBe(200);

    // The command group is the same object as the shared helper group.
    expect(typeof osb.helpers.command.shiftCommands).toBe('function');
  });

  it('manipulates easings, timelines and depth anchors', async () => {
    // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
    expect(await osb.helpers.easing.amplify(Easing.InQuad, 0.5, 2)).toBeCloseTo(0, 6);
    expect((await osb.helpers.easing.sample(Easing.OutQuad, 5)).length).toBe(5);

    const clip = (start: number): TimelineClip => ({
      start,
      channel: {
        keys: [
          { time: 0, value: [0] },
          { time: 100, value: [1] },
        ],
      },
    });
    const timeline: Timeline = { clips: [clip(0), clip(200)] };
    expect(await osb.helpers.timeline.duration(timeline)).toBeCloseTo(300, 6);
    const flushed = await osb.helpers.timeline.flush(timeline);
    expect(flushed.clips[1]?.channel.keys[0]?.time).toBe(200);
    expect((await osb.helpers.timeline.merge(timeline, timeline)).clips).toHaveLength(4);

    const anchor = await osb.helpers.origin.resolveAnchor3d(
      OsbOrigin.Centre,
      { x: 10, y: -5, z: 42 },
      100,
      100
    );
    expect(anchor.z).toBeCloseTo(42, 6);

    const commands = [
      {
        kind: 'fade',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        start: { kind: 'scalar', value: 0 },
        end: { kind: 'scalar', value: 1 },
      },
    ] as unknown as StoryboardCommand[];
    const withEasing = await osb.helpers.command.setEasing(commands, Easing.InQuad);
    expect(withEasing[0]?.easing).toBe(Easing.InQuad);
    expect(
      (await osb.helpers.command.applyEasing(commands, 'fade', Easing.InQuad, 4)).length
    ).toBeGreaterThan(1);
  });

  it('manipulates colors across spaces and gradients', async () => {
    const gray = { r: 0.5, g: 0.5, b: 0.5, a: 1 };
    const lighter = await osb.helpers.color.lighten(gray, 0.25);
    expect(lighter.r).toBeCloseTo(0.75, 6);

    const red = { r: 1, g: 0, b: 0, a: 1 };
    const green = await osb.helpers.color.adjustHue(red, 120);
    expect(green.g).toBeGreaterThan(0.9);
    expect(green.r).toBeLessThan(0.1);

    // Offset in HSB (brightness +0.2).
    const offset = await osb.helpers.color.offset(
      { r: 0.2, g: 0.2, b: 0.2, a: 1 },
      { space: 'hsb', delta: [0, 0, 0.2, 0] }
    );
    expect(offset.r).toBeGreaterThan(0.3);

    // A two-stop gradient sampled halfway is the RGB midpoint.
    const stops = [
      { offset: 0, color: { r: 0, g: 0, b: 0, a: 1 } },
      { offset: 1, color: { r: 1, g: 1, b: 1, a: 1 } },
    ];
    const mid = await osb.helpers.color.gradient(stops, 0.5, { space: 'rgb' });
    expect(mid.r).toBeCloseTo(0.5, 6);

    const gradientChannel = await osb.helpers.color.gradientChannel(stops, {
      count: 5,
      start: 0,
      end: 100,
    });
    expect(gradientChannel.keys).toHaveLength(5);
    expect(gradientChannel.keys[0]?.value).toHaveLength(4);

    // A color command channel flattens through the shared keyframe helper.
    const colorCommands = [
      {
        kind: 'color',
        startTime: 0,
        endTime: 100,
        easing: Easing.None,
        start: { kind: 'color', value: { r: 0, g: 0, b: 0, a: 1 } },
        end: { kind: 'color', value: { r: 1, g: 1, b: 1, a: 1 } },
      },
    ] as unknown as StoryboardCommand[];
    const flattened = await osb.helpers.keyframe.transformCommands(
      colorCommands,
      'color',
      'keyframe.flatten',
      { mode: 'mean' }
    );
    expect(flattened).toHaveLength(1);
  });

  it('bakes a typed 2D scene through Scene2d.generate', async () => {
    const root = await osb.scene2d.createNode({ name: 'root' });
    const sprite = (
      await osb.generator.createSprite({
        dimension: SceneKind.Scene2d,
        texturePath: 'sb/dot.png',
        origin: OsbOrigin.Centre,
      })
    ).node2d!;
    const line = await osb.line2d.create({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    line.line!.start = { keys: [{ time: 0, value: [10, 20] }] };
    line.line!.end = { keys: [{ time: 0, value: [110, 20] }] };
    line.line!.thickness = { keys: [{ time: 0, value: [4] }] };
    const triangle = await osb.triangle2d.create({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    triangle.triangle!.points = [
      { keys: [{ time: 0, value: [0, 0] }] },
      { keys: [{ time: 0, value: [100, 0] }] },
      { keys: [{ time: 0, value: [0, 100] }] },
    ];
    const mesh = await osb.mesh2d.create({
      texturePath: 'sb/mesh.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    mesh.mesh!.vertices = [
      { x: 0, y: 0 },
      { x: 100, y: 0 },
      { x: 0, y: 100 },
    ];
    mesh.mesh!.faces = [{ indices: [0, 1, 2] }];
    const withSprite = await osb.scene2d.addChild(sprite, { root });
    const withLine = await osb.scene2d.addChild(line, { root: withSprite.root });
    const withTriangle = await osb.scene2d.addChild(triangle, { root: withLine.root });
    const scene = await osb.scene2d.addChild(mesh, { root: withTriangle.root });
    const range = await osb.scene2d.timeRange(scene);
    expect(range).toBeDefined();
    const storyboard = await osb.scene2d.generate(scene);
    const total = storyboard.layers.reduce((sum, layer) => sum + layer.sprites.length, 0);
    expect(total).toBe(6);
  });

  it('builds and bakes a 3D scene through Scene3d value ops', async () => {
    await osb.scene3d.createNode();
    const sprite = (
      await osb.generator.createSprite({
        dimension: SceneKind.Scene3d,
        texturePath: 'sb/3d.png',
        origin3d: 4,
      })
    ).node3d!;
    const scene = await osb.scene3d.addChild({ child: sprite, scene: { nodes: [] } });
    const range = await osb.scene3d.timeRange(scene);
    expect(range).toBeDefined();
    const baked = await osb.scene3d.generate({
      ...scene,
      camera: { position: [{ time: 0, value: [0, 0, 5] }] },
      options: { endTime: 0 },
    });
    expect(baked.sprites).toHaveLength(1);
  });

  it('embeds a 2D scene inside a 3D node', async () => {
    const leaf = (
      await osb.generator.createSprite({
        dimension: SceneKind.Scene2d,
        texturePath: 'sb/2d.png',
        origin: OsbOrigin.Centre,
      })
    ).node2d!;
    const scene2d = await osb.scene2d.addChild(leaf, { root: { name: 'root' } });
    const baked = await osb.scene3d.generate({
      nodes: [{ sprite: 'sb/3d.png', scene2d }],
      camera: { position: [{ time: 0, value: [0, 0, 5] }] },
      options: { endTime: 0 },
    });
    const paths = baked.sprites.map(sprite => sprite.spritePath);
    expect(paths).toEqual(expect.arrayContaining(['sb/3d.png', 'sb/2d.png']));
  });

  it('resolves a 2D scene and controls it from the top', async () => {
    const scene = {
      root: {
        name: 'root',
        children: [
          {
            name: 'leaf',
            sprite: {
              texturePath: 'sb/dot.png',
              origin: OsbOrigin.Centre,
              transform: {
                position: {
                  keys: [
                    { time: 0, value: [0, 0] },
                    { time: 100, value: [100, 0] },
                  ],
                },
              },
            },
          },
        ],
      },
    };
    const resolved = await osb.helpers.scene2d.resolve(scene);
    expect(resolved).toHaveLength(1);
    expect(resolved[0]?.texturePath).toBe('sb/dot.png');

    // Translating the root cascades into the nested leaf.
    const moved = await osb.helpers.scene2d.translate(scene, [10, 20]);
    const after = await osb.helpers.scene2d.resolve(moved);
    const move = after[0]?.commands.find(c => c.kind === 'move');
    expect(move).toBeTruthy();
    if (!move) {
      throw new Error('expected a move command');
    }
    const start = (move.start as { value?: { x: number; y: number } }).value;
    expect(start?.x).toBeCloseTo(10, 6);
    expect(start?.y).toBeCloseTo(20, 6);

    // A hierarchical timeline flushes its children too.
    const clip = (start: number): TimelineClip => ({
      start,
      channel: {
        keys: [
          { time: 0, value: [0] },
          { time: 100, value: [1] },
        ],
      },
    });
    const tree: Timeline = { clips: [clip(0)], children: [{ clips: [clip(100)] }] };
    expect(await osb.helpers.timeline.clipCount(tree)).toBe(2);
    const flushed = await osb.helpers.timeline.flush(tree);
    expect(flushed.clips).toHaveLength(2);
    expect(flushed.children ?? []).toHaveLength(0);

    // Baking a 2D scene yields a full storyboard with the sprite on its layer.
    const baked = await osb.helpers.scene2d.bake(scene);
    const total = baked.layers.reduce((sum, layer) => sum + layer.sprites.length, 0);
    expect(total).toBe(1);

    // A unified 2D + 3D bake composes into one storyboard.
    const combined = await osb.helpers.scene3d.bakeScene({
      worlds2d: [scene],
      worlds3d: [
        {
          nodes: [{ sprite: 'sb/3d.png' }],
          camera: { position: [{ time: 0, value: [0, 0, 5] }] },
        },
      ],
      options: { endTime: 0 },
      options2d: { startTime: 0, endTime: 100 },
    });
    const combinedTotal = combined.layers.reduce((sum, layer) => sum + layer.sprites.length, 0);
    expect(combinedTotal).toBe(2);
  });

  it('exposes the file-operations library', () => {
    expect(osb.io.environment()).toBe('node');

    const path = join(tmpdir(), `osbtk-io-${Date.now()}.txt`);
    try {
      osb.io.writeText(path, 'hello');
      expect(osb.io.exists(path)).toBe(true);
      expect(osb.io.isFile(path)).toBe(true);
      expect(osb.io.isDir(path)).toBe(false);
      expect(osb.io.readText(path)).toBe('hello');
      expect(osb.io.fileSize(path)).toBe(5);
    } finally {
      osb.io.removeFile(path);
    }
    expect(osb.io.exists(path)).toBe(false);
  });

  it('resolves orientation and detects loops', async () => {
    expect(typeof Parsing.parseOsuFile).toBe('function');
    const identity = { m: [1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1] };
    const orientation = await osb.orientation.resolve({
      orientation: { mode: 'legacy', axis: 'unitX' },
      context: {
        wvp: identity,
        camera: {
          viewProjection: identity,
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
      },
    });
    expect(Number.isFinite(orientation.rotation)).toBe(true);
    expect(orientation.scale.x).toBeCloseTo(1, 6);

    const detected = await osb.loop.detect({
      samples: [
        { time: 0, value: 0 },
        { time: 10, value: 0 },
        { time: 20, value: 0 },
        { time: 30, value: 0 },
      ],
      minPeriod: 10,
      maxPeriod: 40,
      tolerance: 0.001,
    });
    expect(detected.detection?.period).toBe(10);
  });

  it('queries beatmap metadata, timing views and mapset context', async () => {
    const rich =
      'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n' +
      '[Editor]\nBookmarks: 1000,2500\n' +
      '[Metadata]\nTitle:Test\nArtist:Artist\nCreator:Creator\nVersion:Hard\nBeatmapID:42\nBeatmapSetID:7\n' +
      '[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:7\nSliderMultiplier:1.4\nSliderTickRate:1\n' +
      '[Events]\n0,0,"bg.jpg",0,0\n2,1000,2500\n' +
      '[TimingPoints]\n0,500,4,2,1,100,1,0\n5000,-50,4,2,1,100,0,0\n' +
      '[HitObjects]\n100,100,1000,1,0\n';
    const beatmap = await Parsing.parseOsu({ text: rich });
    expect(beatmap.id).toBe(42);
    expect(beatmap.hpDrainRate).toBe(5);
    expect(beatmap.bookmarks).toEqual([1000, 2500]);
    expect(beatmap.breaks).toHaveLength(1);
    expect(beatmap.timingPoints[0]?.volume).toBe(100);

    const client = new BeatmapClient(new BeatmapAPI(nativeConfiguration()));
    expect(await client.difficultyRange({ difficulty: 5, max: 10, mid: 6, min: 4 })).toBeCloseTo(
      6,
      6
    );
    expect(await client.bpmAt({ beatmap, time: 100 })).toBeCloseTo(120, 6);
    expect(await client.beatDurationAt({ beatmap, time: 100 })).toBeCloseTo(500, 6);
    expect((await client.info({ beatmap })).title).toBe('Test');
    expect((await client.hitObjects({ beatmap })).hitObjects).toHaveLength(1);
    expect((await client.controlPoints({ beatmap })).controlPoints).toHaveLength(2);
    expect((await client.timingPoints({ beatmap })).timingPoints).toHaveLength(1);
    expect(
      (await client.timingTicks({ beatmap, startTime: 0, endTime: 1000, snapDivisor: 4 })).ticks
        .length
    ).toBeGreaterThanOrEqual(5);

    const sb = new OsbRuntime();
    try {
      const loaded = await sb.generator.loadBeatmap({ text: rich });
      expect(loaded.hitObjects).toBe(1);
      expect(await sb.generator.beatmapCount()).toBe(1);
      expect((await sb.generator.beatmaps()).count).toBe(1);
      expect((await sb.generator.getBeatmap('Hard')).id).toBe(42);
      expect((await sb.generator.hitObjects()).hitObjects).toHaveLength(1);
      expect((await sb.generator.controlPoints()).controlPoints).toHaveLength(2);
      expect((await sb.generator.timingPoints()).timingPoints).toHaveLength(1);
      expect(
        (await sb.generator.timingTicks({ startTime: 0, endTime: 1000, snapDivisor: 4 })).ticks
          .length
      ).toBeGreaterThanOrEqual(5);
      expect(await sb.generator.selectBeatmap('Hard')).toBe(true);
      expect(await sb.generator.selectBeatmap('Insane')).toBe(false);
    } finally {
      sb.dispose();
    }
  });

  it('supports 3D rotation, Line3dEx and camera/state helpers', async () => {
    const camera = new Camera3d(new Camera3dAPI(nativeConfiguration()));
    const state = await camera.stateAt({
      camera: {
        position: [{ time: 0, value: [0, 0, 5] }],
        nearClip: [{ time: 0, value: 1 }],
        farClip: [{ time: 0, value: 10 }],
      },
      time: 0,
    });
    const projected = await camera.toScreenSpace({
      camera: state,
      transform: state.viewProjection,
      point: { x: 0, y: 0, z: 0 },
    });
    expect(projected.x).toBeCloseTo(427, 0);
    expect(projected.y).toBeCloseTo(240, 0);
    const expectedLinear = (2 * 1) / (10 + 1 - 0.5 * (10 - 1));
    expect(await camera.linearizeZ({ camera: state, z: 0.5 })).toBeCloseTo(expectedLinear, 6);
    expect(await camera.opacityAt({ camera: state, distance: 5 })).toBeCloseTo(1, 6);

    const line = new Line3d(new Line3dAPI(nativeConfiguration()));
    const extended = await line.createEx({
      texturePath: 'sb/body.png',
      edgeSprite: 'sb/edge.png',
      capSprite: 'sb/cap.png',
      startThickness: 1,
      endThickness: 3,
      orientedCaps: true,
    });
    expect(extended.kind).toBe('lineEx');
    expect(extended.edgeSprite).toBe('sb/edge.png');
    expect(extended.endThickness?.[0]?.value).toBe(3);

    const object3d = new Object3d(new Object3dAPI(nativeConfiguration()));
    const objectState = await object3d.stateAt({
      node: {
        sprite: 'sb/dot.png',
        rotationX: [
          { time: 0, value: 0 },
          { time: 1000, value: 1 },
        ],
        rotationQuaternion: [{ time: 0, value: [0, 0, 0, 1] }],
        sorter: 'byIndex',
        drawBelowParent: true,
      },
      time: 500,
    });
    expect(objectState.time).toBe(500);
    expect(objectState.rotationXyz.x).toBeCloseTo(0.5, 6);
    expect(objectState.rotationBefore.x).toBeCloseTo(0.4667, 3);
    const flipped = await object3d.rotationFlip({ state: objectState, flip: true });
    expect(flipped.rotationXyz.x).toBeCloseTo(-0.5, 6);
  });

  it('supports writer/export settings, command-count splitting and writeOsb', async () => {
    const sb = new OsbRuntime();
    try {
      const layer = await sb.getLayer('Foreground');
      const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, {
        x: 10.26,
        y: 40.74,
      });
      await sprite.move(Easing.None, 0.7, 100.2, { x: 10.55, y: 20.45 }, { x: 30.25, y: 40.75 });
      const written = await sprite.writeOsb({
        exportSettings: {
          useFloatForMove: false,
          useFloatForTime: false,
          numberPrecision: 1,
        },
      });
      expect(written).toContain('Sprite,Foreground,Centre,"sb/dot.png",10.3,40.7');
      expect(written).toContain('M,0,0,100,11,20,30,41');

      const sample = await layer.createSample('audio/hit.wav', 50.8, 80.6);
      const sampleText = await sample.writeOsb({ exportSettings: { useFloatForTime: false } });
      expect(sampleText.trim()).toBe('Sample,50,Foreground,"audio/hit.wav",80.6');

      const split = await layer.createSprite('sb/split.png', OsbOrigin.Centre);
      await split.setInitialState({ commandSplitThreshold: 2 });
      for (let index = 0; index < 5; index += 1) {
        await split.fade(Easing.None, index * 100, (index + 1) * 100, 0, 1);
      }
      const splitText = await split.writeOsb();
      expect(splitText.match(/^Sprite,/gm)).toHaveLength(3);

      const exported = await osb.optimize.exportOsb({
        text: 'osu file format v14\n\n[Events]\nSprite,Foreground,Centre,"sb/dot.png",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n',
        exportSettings: {
          useFloatForMove: false,
          useFloatForTime: false,
          numberPrecision: 1,
        },
      });
      expect(exported).toContain('M,0,0,100,11,20,30,41');
    } finally {
      sb.dispose();
    }
  });

  it('supports worlds, camera selection and timeline mapset/difficulty context', async () => {
    const created = await osb.world.create({ name: 'main' });
    const space = await osb.world.space({ world: created });
    expect(space.scale).toBeGreaterThanOrEqual(10);
    expect(space.scale).toBeLessThanOrEqual(50);
    expect(space.lodLevels).toBeGreaterThan(1);
    const sharp = await osb.world.dofAt({ world: created, distance: space.dofFocus });
    expect(sharp.opacity).toBe(1);
    const blurred = await osb.world.dofAt({
      world: created,
      distance: space.dofFocus + space.dofRange * 2,
    });
    expect(blurred.opacity).toBeLessThan(1);

    const animated = (index: number, name: string, start: number, end: number) => ({
      camera2d: {
        name,
        index,
        position: {
          keys: [
            { time: start, value: [0, 0] },
            { time: end, value: [10, 0] },
          ],
        },
      },
    });
    let world = await osb.world.addCamera({
      world: created,
      camera: animated(1, 'low', 0, 100),
    });
    world = await osb.world.addCamera({
      world,
      camera: animated(5, 'high', 0, 100),
    });
    const active = await osb.world.activeCamera({ world, time: 50 });
    expect(active.found).toBe(true);
    expect(active.name).toBe('high');
    expect(active.index).toBe(5);

    const beatmapText = (version: string, beatMs: number) =>
      `osu file format v14\n\n[General]\nAudioFilename: a.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
    const easy = await Parsing.parseOsu({ text: beatmapText('Easy', 500) });
    const hard = await Parsing.parseOsu({ text: beatmapText('Hard', 400) });
    let timeline = await osb.timelineContext.create({ name: 'context' });
    timeline = await osb.timelineContext.assignMapset({
      timeline,
      mapset: { name: 'set', beatmaps: [easy, hard] },
    });
    expect(timeline.activeDifficulty).toBe('Easy');
    timeline = await osb.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
    const info = await osb.timelineContext.contextInfo({ timeline, time: 0 });
    expect(info.activeDifficulty).toBe('Hard');
    expect(info.bpm).toBeCloseTo(150, 6);
    const activeMap = await osb.timelineContext.activeBeatmap({ timeline });
    expect(activeMap.beatmap?.version).toBe('Hard');

    const sb = new OsbRuntime();
    try {
      await sb.generator.createWorld({ name: 'live' });
      await sb.generator.createScene(SceneKind.Scene2d);
      await sb.generator.createScene(SceneKind.Scene2d);
      expect((await sb.generator.scenes()).count).toBe(2);
      await sb.generator.createTimeline({ name: 'live-context' });
      await sb.generator.assignMapset({
        mapset: { name: 'set', beatmaps: [easy, hard] },
      });
      expect(await sb.generator.selectDifficulty({ difficulty: 'Hard' })).toBe(true);
      expect(await sb.generator.bpmAt({ time: 0 })).toBeCloseTo(150, 6);
      expect((await sb.generator.activeContext({ time: 0 })).activeDifficulty).toBe('Hard');
      expect((await sb.generator.beatmap()).version).toBe('Hard');
    } finally {
      sb.dispose();
    }
  });
});
