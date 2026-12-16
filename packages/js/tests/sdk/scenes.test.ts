import { describe, expect, it } from 'vitest';

import {
  Camera3d,
  Easing,
  Generator,
  Line3d,
  Object3d,
  OsbOrigin,
  client,
  Parsing,
  DimensionKind,
} from '../../src/index';
describe('@tochii/osb-sdk-js (scenes)', () => {
  it('supports 3D rotation, Line3dEx and camera/state helpers', async () => {
    const camera = Camera3d;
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

    const line = Line3d;
    const extended = await line.createEx({
      texturePath: 'sb/body.png',
      edgeSprite: 'sb/edge.png',
      capSprite: 'sb/cap.png',
      startThickness: 1,
      endThickness: 3,
      orientedCaps: true,
    });
    expect(extended.kind).toBe('lineEx');
    expect(extended.index).toBe(0);
    expect(extended.edgeSprite).toBe('sb/edge.png');
    expect(extended.endThickness?.[0]?.value).toBe(3);

    const object3d = Object3d;
    const objectState = await object3d.stateAt({
      node: {
        index: 0,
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

    // Read-only collection indexes are populated from collection position,
    // while sortIndex is the separate sorter key.
    const sorted = await client.scene3d.generate({
      nodes: [
        {
          index: 0,
          kind: 'group',
          sorter: 'byIndex',
          children: [
            { index: 0, sprite: 'sb/low.png', sortIndex: 1 },
            { index: 1, sprite: 'sb/high.png', sortIndex: 5 },
          ],
        },
      ],
      options: { endTime: 0 },
    });
    expect(sorted.sprites.map(sprite => sprite.spritePath)).toEqual(['sb/high.png', 'sb/low.png']);
  });

  it('adds generic storyboard sprites and layers as 2D and 3D children', async () => {
    const sb = new Generator();
    try {
      const layer = await sb.getLayer('Foreground');
      await layer.createSprite('sb/dot.png', OsbOrigin.Centre, { x: 10, y: 20 });
      const storyboard = await sb.storyboard();
      const genericLayer = storyboard.layers.find(entry => entry.identifier === 'Foreground')!;
      const genericSprite = genericLayer.sprites[0]!;

      const scene2d = await client.scene2d.addChildren([genericSprite, genericLayer], {
        root: { index: 0 },
      });
      const children2d = scene2d.root?.children ?? [];
      expect(children2d.map(child => child.index)).toEqual([0, 1]);
      expect(children2d[0]?.sprite?.texturePath).toBe('sb/dot.png');
      expect(children2d[1]?.layer).toBe('Foreground');
      expect(children2d[1]?.children?.[0]?.sprite?.texturePath).toBe('sb/dot.png');
      const baked2d = await client.scene2d.generate(scene2d);
      expect(
        baked2d.layers
          .flatMap(entry => entry.sprites)
          .some(sprite => sprite.texturePath === 'sb/dot.png')
      ).toBe(true);

      const node2d = await client.node2d.addChild(genericSprite, { index: 0, name: 'root' });
      expect(node2d.children?.[0]?.transform?.position?.keys?.[0]?.value).toEqual([10, 20]);
      const object2d = await client.object2d.addChildren([genericLayer], {
        index: 0,
        name: 'object',
      });
      expect(object2d.children?.[0]?.children?.[0]?.sprite?.texturePath).toBe('sb/dot.png');

      const scene3d = await client.scene3d.addChildren([genericSprite, genericLayer], {
        nodes: [],
      });
      expect(scene3d.nodes.map(node => node.index)).toEqual([0, 1]);
      expect(scene3d.nodes[0]?.kind).toBe('sprite');
      expect(scene3d.nodes[0]?.sprite).toBe('sb/dot.png');
      expect(scene3d.nodes[0]?.position?.[0]?.value).toEqual([10, 20, 0]);
      expect(scene3d.nodes[1]?.kind).toBe('group');
      expect(scene3d.nodes[1]?.layer).toBe('Foreground');
      expect(scene3d.nodes[1]?.childrenInheritLayer).toBe(true);
      expect(scene3d.nodes[1]?.children?.[0]?.sprite).toBe('sb/dot.png');
      const baked3d = await client.scene3d.generate({ ...scene3d, options: { endTime: 0 } });
      expect(baked3d.sprites.map(sprite => sprite.spritePath)).toContain('sb/dot.png');

      const node3d = await client.node3d.addChildren([genericSprite], { index: 0, kind: 'group' });
      expect(node3d.children?.[0]?.kind).toBe('sprite');
      const object3d = await client.object3d.addChild(genericLayer, { index: 0, kind: 'group' });
      expect(object3d.children?.[0]?.kind).toBe('group');

      await expect(
        client.scene3d.addChildren([{ index: 0, name: 'camera', isCamera: true }], { nodes: [] })
      ).rejects.toThrow();
    } finally {
      sb.dispose();
    }
  });

  it('supports writer/export settings, command-count splitting and writeOsb', async () => {
    const sb = new Generator();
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

      const exported = await client.optimize.exportOsb({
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
    const created = await client.world.create({ name: 'main' });
    const space = await client.world.space({ world: created });
    expect(space.scale).toBeGreaterThanOrEqual(10);
    expect(space.scale).toBeLessThanOrEqual(50);
    expect(space.lodLevels).toBeGreaterThan(1);
    const sharp = await client.world.dofAt({ world: created, distance: space.dofFocus });
    expect(sharp.opacity).toBe(1);
    const blurred = await client.world.dofAt({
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
    let world = await client.world.addCamera({
      world: created,
      camera: animated(1, 'low', 0, 100),
    });
    world = await client.world.addCamera({
      world,
      camera: animated(5, 'high', 0, 100),
    });
    const active = await client.world.activeCamera({ world, time: 50 });
    expect(active.found).toBe(true);
    expect(active.name).toBe('high');
    expect(active.index).toBe(5);

    const beatmapText = (version: string, beatMs: number) =>
      `osu file format v14\n\n[General]\nAudioFilename: a.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
    const easy = await Parsing.parseOsu({ text: beatmapText('Easy', 500) });
    const hard = await Parsing.parseOsu({ text: beatmapText('Hard', 400) });
    let timeline = await client.timelineContext.create({ name: 'context' });
    timeline = await client.timelineContext.assignMapset({
      timeline,
      mapset: { name: 'set', beatmaps: [easy, hard] },
    });
    expect(timeline.activeDifficulty).toBe('Easy');
    timeline = await client.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
    const info = await client.timelineContext.contextInfo({ timeline, time: 0 });
    expect(info.activeDifficulty).toBe('Hard');
    expect(info.bpm).toBeCloseTo(150, 6);
    const activeMap = await client.timelineContext.activeBeatmap({ timeline });
    expect(activeMap.beatmap?.version).toBe('Hard');

    const sb = new Generator();
    try {
      await sb.createWorld({ name: 'live', kind: DimensionKind._2d });
      const scene2d = await sb.createScene2d();
      expect(scene2d.root).toBeDefined();
      await sb.createScene2d();
      const scene3d = await sb.createScene3d();
      expect(scene3d.nodes).toEqual([]);
      expect((await sb.scenes()).count).toBe(4);
      await sb.createTimeline({ name: 'live-context' });
      await sb.assignMapset({
        mapset: { name: 'set', beatmaps: [easy, hard] },
      });
      expect(await sb.selectDifficulty({ difficulty: 'Hard' })).toBe(true);
      expect(await sb.bpmAt({ time: 0 })).toBeCloseTo(150, 6);
      expect((await sb.activeContext({ time: 0 })).activeDifficulty).toBe('Hard');
      expect((await sb.beatmap()).version).toBe('Hard');
    } finally {
      sb.dispose();
    }
  });
  it('keeps world space covering camera clips and unbounded explicit world sizes', async () => {
    const huge = await client.world.create({
      space: { size: { x: 1_000_000, y: 2_000_000, z: 3_000_000 } },
    });
    const hugeSpace = await client.world.space({ world: huge });
    expect(hugeSpace.size).toEqual({ x: 1_000_000, y: 2_000_000, z: 3_000_000 });
    expect(hugeSpace.scale).toBe(20);

    const clamped = await client.world.create({ space: { scale: 500 } });
    expect((await client.world.space({ world: clamped })).scale).toBe(50);

    const withCamera = await client.world.addCamera({
      world: huge,
      camera: {
        camera3d: {
          position: [{ time: 0, value: [0, 0, 5] }],
          nearClip: [{ time: 0, value: 0.1 }],
          farClip: [{ time: 0, value: 1_000_000 }],
        },
      },
    });
    const covered = await client.world.space({ world: withCamera });
    expect(covered.nearClip).toBeLessThanOrEqual(0.1);
    expect(covered.farClip).toBeGreaterThanOrEqual(1_000_000);
  });
});
