import { describe, expect, it } from 'vitest';

import {
  Animation,
  Core,
  createStoryboard,
  CubicBezierEasing,
  Easing,
  Generator,
  Layer as OsbClientLayer,
  OsbLayer,
  OsbLoopType,
  OsbOrigin,
  client,
  Parsing,
  Sample,
  Sprite as OsbClientSprite,
} from '../../src/index';
import { OSU } from './helpers';
describe('@tochii/osb-sdk-js (core)', () => {
  it('exposes the native version', () => {
    expect(client.version()).toBeTruthy();
  });

  it('parses a beatmap into the typed model', async () => {
    const beatmap = await Parsing.parseOsu({ text: OSU });
    expect(beatmap.audioFilename).toBe('song.mp3');
    expect(beatmap.hitObjects[0]?.kind).toBe('Circle');
  });

  it('exposes the generated scene, object and text surfaces', async () => {
    const sprite = await client.generator.createSprite('scene3d', 'sb/dot.png');
    expect(sprite.node3d?.kind).toBe('sprite');
    const storyboard = await client.generator.generateScene({
      scene3d: {
        nodes: [sprite.node3d!],
        camera: { position: [{ time: 0, value: [0, 0, 5] }] },
        options: { endTime: 0 },
      },
    });
    expect(storyboard.layers.length).toBeGreaterThan(0);

    const mesh = await client.object3d.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
    expect(mesh.kind).toBe('mesh');
    expect(mesh.vertices).toHaveLength(3);

    const layout = await client.text.layout({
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
    const sb = new Generator();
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

  it('allows disposing a generator more than once', () => {
    const sb = new Generator();
    sb.dispose();
    expect(sb.isDisposed).toBe(true);
    expect(() => sb.dispose()).not.toThrow();
    expect(sb.isDisposed).toBe(true);
  });

  it('scopes a runtime with createStoryboard and disposes it automatically', async () => {
    let captured: Generator | undefined;
    const storyboard = await createStoryboard(async sb => {
      captured = sb;
      expect(sb).toBeInstanceOf(Generator);
      const layer = await sb.getLayer('Foreground');
      await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
      return sb.storyboard();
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
    let kept: Generator | undefined;
    await createStoryboard({ width: 640, height: 480, dispose: false }, async sb => {
      kept = sb;
      await (await sb.getLayer('Foreground')).createSprite('sb/kept.png', OsbOrigin.Centre);
    });
    expect(kept?.isDisposed).toBe(false);
    expect(
      (await kept!.storyboard()).layers.find(layer => layer.identifier === 'Foreground')?.sprites
    ).toHaveLength(1);
    kept!.dispose();
    expect(kept?.isDisposed).toBe(true);

    let rejected: Generator | undefined;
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
    let syncRuntime: Generator | undefined;
    await expect(
      createStoryboard(sb => {
        syncRuntime = sb;
        throw new Error('sync failure');
      })
    ).rejects.toThrow('sync failure');
    expect(syncRuntime?.isDisposed).toBe(true);

    let asyncRuntime: Generator | undefined;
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
    const sb = new Generator();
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
    const sb = new Generator();
    try {
      const lyrics = await sb.getLayer('Lyrics', OsbLayer.Overlay);
      await lyrics.createSprite('sb/lyrics.png', OsbOrigin.Centre);
      const storyboard = await sb.storyboard();
      const created = storyboard.layers.find(layer => layer.identifier === 'Lyrics');
      expect(created?.osbLayer).toBe(OsbLayer.Overlay);
      expect(created?.sprites).toHaveLength(1);

      const again = await sb.getLayer({ name: 'Lyrics', osbLayer: OsbLayer.Pass });
      expect(again.handle).toBe((await sb.getLayer('Lyrics')).handle);
      const unchanged = await sb.storyboard();
      expect(unchanged.layers.find(layer => layer.identifier === 'Lyrics')?.osbLayer).toBe(
        OsbLayer.Overlay
      );

      const hudHandle = await sb.getLayer({ name: 'Hud', osbLayer: OsbLayer.Pass });
      const hudAgain = await sb.getLayer({ name: 'Hud', osbLayer: OsbLayer.Fail });
      expect(hudAgain.handle).toBe(hudHandle.handle);
      const updated = await sb.storyboard();
      expect(updated.layers.find(layer => layer.identifier === 'Hud')?.osbLayer).toBe(
        OsbLayer.Pass
      );

      expect((await sb.getLayer(0)).handle).toBe((await sb.getLayer('Background')).handle);
      expect((await sb.getLayer(0, OsbLayer.Foreground)).handle).toBe(
        (await sb.getLayer('Foreground')).handle
      );
      expect(OsbClientLayer.instanceOf(await sb.getLayer('Background'))).toBe(true);

      const foregroundByIndex = await sb.getLayer(0, OsbLayer.Foreground);
      await foregroundByIndex.createSprite('sb/indexed.png', OsbOrigin.Centre);
      const withSprite = await sb.storyboard();
      expect(
        withSprite.layers
          .find(layer => layer.identifier === 'Foreground')
          ?.sprites.some(sprite => sprite.texturePath === 'sb/indexed.png')
      ).toBe(true);

      const dot = await foregroundByIndex.createSprite('sb/named.png', OsbOrigin.Centre);
      await dot.setName('named-dot');
      const found = await sb.getSprite('named-dot');
      expect(found.layer).toBe((await sb.getLayer('Foreground')).handle);
      expect(found.sprite).toBe(1);
      expect(await sb.getSprite(0)).toMatchObject({ layer: found.layer, sprite: 0 });
    } finally {
      sb.dispose();
    }
  });

  it('rolls back and commits runtime transactions', async () => {
    const sb = new Generator();
    try {
      await sb.beginTransaction();
      await (await sb.getLayer('Foreground')).createSprite('sb/temporary.png', OsbOrigin.Centre);
      expect(await sb.spriteCount()).toBe(1);
      expect(await sb.rollbackTransaction()).toBe(true);
      expect(await sb.spriteCount()).toBe(0);

      await sb.beginTransaction();
      await (await sb.getLayer('Foreground')).createSprite('sb/kept.png', OsbOrigin.Centre);
      expect(await sb.commitTransaction()).toBe(true);
      expect(await sb.spriteCount()).toBe(1);
    } finally {
      sb.dispose();
    }
  });

  it('exposes the typed sprite command helpers', async () => {
    const sb = new Generator();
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
    const sb = new Generator();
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
});
