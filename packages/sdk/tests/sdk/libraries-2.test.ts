import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
  Beatmap,
  Easing,
  Generator,
  createStoryboard,
  OsbOrigin,
  client,
  Parsing,
  SceneKind,
  type StoryboardCommand,
  type TimelineClipItem,
  type TimelineTree,
} from '../../src/index';
describe('@tochii/osb-sdk-js (libraries-2)', () => {
  it('manipulates colors across spaces and gradients', async () => {
    const gray = { r: 0.5, g: 0.5, b: 0.5, a: 1 };
    const lighter = await client.helpers.color.lighten(gray, 0.25);
    expect(lighter.r).toBeCloseTo(0.75, 6);

    const red = { r: 1, g: 0, b: 0, a: 1 };
    const green = await client.helpers.color.adjustHue(red, 120);
    expect(green.g).toBeGreaterThan(0.9);
    expect(green.r).toBeLessThan(0.1);

    // Offset in HSB (brightness +0.2).
    const offset = await client.helpers.color.offset(
      { r: 0.2, g: 0.2, b: 0.2, a: 1 },
      { space: 'hsb', delta: [0, 0, 0.2, 0] }
    );
    expect(offset.r).toBeGreaterThan(0.3);

    // A two-stop gradient sampled halfway is the RGB midpoint.
    const stops = [
      { offset: 0, color: { r: 0, g: 0, b: 0, a: 1 } },
      { offset: 1, color: { r: 1, g: 1, b: 1, a: 1 } },
    ];
    const mid = await client.helpers.color.gradient(stops, 0.5, { space: 'rgb' });
    expect(mid.r).toBeCloseTo(0.5, 6);

    const gradientChannel = await client.helpers.color.gradientChannel(stops, {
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
    const flattened = await client.helpers.keyframe.transformCommands(
      colorCommands,
      'color',
      'keyframe.flatten',
      { mode: 'mean' }
    );
    expect(flattened).toHaveLength(1);
  });

  it('bakes a typed 2D scene through Scene2d.generate', async () => {
    const root = await client.scene2d.createNode({ name: 'root' });
    const sprite = (
      await createStoryboard(async generator =>
        generator.createSprite({
          dimension: SceneKind.Scene2d,
          texturePath: 'sb/dot.png',
          origin: OsbOrigin.Centre,
        })
      )
    ).node2d!;
    const line = await client.line2d.create({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    line.line!.start = { keys: [{ time: 0, value: [10, 20] }] };
    line.line!.end = { keys: [{ time: 0, value: [110, 20] }] };
    line.line!.thickness = { keys: [{ time: 0, value: [4] }] };
    const triangle = await client.triangle2d.create({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    triangle.triangle!.points = [
      { keys: [{ time: 0, value: [0, 0] }] },
      { keys: [{ time: 0, value: [100, 0] }] },
      { keys: [{ time: 0, value: [0, 100] }] },
    ];
    const mesh = await client.mesh2d.create({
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
    const withSprite = await client.scene2d.addChild(sprite, { root });
    const withLine = await client.scene2d.addChild(line, { root: withSprite.root });
    const withTriangle = await client.scene2d.addChild(triangle, { root: withLine.root });
    const scene = await client.scene2d.addChild(mesh, { root: withTriangle.root });
    const range = await client.scene2d.timeRange(scene);
    expect(range).toBeDefined();
    const storyboard = await client.scene2d.generate(scene);
    const total = storyboard.layers.reduce((sum, layer) => sum + layer.sprites.length, 0);
    expect(total).toBe(6);
  });

  it('builds and bakes a 3D scene through Scene3d value ops', async () => {
    await client.scene3d.createNode();
    const sprite = (
      await createStoryboard(async generator =>
        generator.createSprite({
          dimension: SceneKind.Scene3d,
          texturePath: 'sb/3d.png',
          origin3d: 4,
        })
      )
    ).node3d!;
    const scene = await client.scene3d.addChild({ child: sprite, scene: { nodes: [] } });
    const range = await client.scene3d.timeRange(scene);
    expect(range).toBeDefined();
    const baked = await client.scene3d.generate({
      ...scene,
      camera: { position: [{ time: 0, value: [0, 0, 5] }] },
      options: { endTime: 0 },
    });
    expect(baked.sprites).toHaveLength(1);
  });

  it('embeds a 2D scene inside a 3D node', async () => {
    const leaf = (
      await createStoryboard(async generator =>
        generator.createSprite({
          dimension: SceneKind.Scene2d,
          texturePath: 'sb/2d.png',
          origin: OsbOrigin.Centre,
        })
      )
    ).node2d!;
    const scene2d = await client.scene2d.addChild(leaf, { root: { name: 'root' } });
    const baked = await client.scene3d.generate({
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
    const resolved = await client.helpers.scene2d.resolve(scene);
    expect(resolved).toHaveLength(1);
    expect(resolved[0]?.texturePath).toBe('sb/dot.png');

    // Translating the root cascades into the nested leaf.
    const moved = await client.helpers.scene2d.translate(scene, [10, 20]);
    const after = await client.helpers.scene2d.resolve(moved);
    const move = after[0]?.commands.find(c => c.kind === 'move');
    expect(move).toBeTruthy();
    if (!move) {
      throw new Error('expected a move command');
    }
    const start = (move.start as { value?: { x: number; y: number } }).value;
    expect(start?.x).toBeCloseTo(10, 6);
    expect(start?.y).toBeCloseTo(20, 6);

    // A hierarchical timeline flushes its children too.
    const clip = (start: number): TimelineClipItem => ({
      start,
      channel: {
        keys: [
          { time: 0, value: [0] },
          { time: 100, value: [1] },
        ],
      },
    });
    const tree: TimelineTree = { clips: [clip(0)], children: [{ clips: [clip(100)] }] };
    expect(await client.helpers.timeline.clipCount(tree)).toBe(2);
    const flushed = await client.helpers.timeline.flush(tree);
    expect(flushed.clips).toHaveLength(2);
    expect(flushed.children ?? []).toHaveLength(0);

    // Baking a 2D scene yields a full storyboard with the sprite on its layer.
    const baked = await client.helpers.scene2d.bake(scene);
    const total = baked.layers.reduce((sum, layer) => sum + layer.sprites.length, 0);
    expect(total).toBe(1);

    // A unified 2D + 3D bake composes into one storyboard.
    const combined = await client.helpers.scene3d.bakeScene({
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

  it('exposes the file-operations library', async () => {
    expect(await client.io.environment()).toBe('node');

    const path = join(tmpdir(), `osbtk-io-${Date.now()}.txt`);
    try {
      const written = await client.io.writeString({ path, content: 'hello' });
      expect(written.content).toBe('hello');
      expect(written.filepath).toBe(path);
      expect(written.written).toBe(true);
      expect(await client.io.exists({ path })).toBe(true);
      expect(await client.io.isFile({ path })).toBe(true);
      expect(await client.io.isDir({ path })).toBe(false);
      expect(await client.io.readString({ path })).toBe('hello');
      expect(await client.io.fileSize({ path })).toBe(5);
    } finally {
      await client.io.removeFile({ path });
    }
    expect(await client.io.exists({ path })).toBe(false);
  });

  it('resolves orientation and detects loops', async () => {
    expect(typeof Parsing.parseOsuFile).toBe('function');
    const identity = { m: [1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1] };
    const orientation = await client.orientation.resolve({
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

    const detected = await client.loop.detect({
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

    expect(await Beatmap.difficultyRange({ difficulty: 5, max: 10, mid: 6, min: 4 })).toBeCloseTo(
      6,
      6
    );
    expect(await Beatmap.bpmAt({ beatmap, time: 100 })).toBeCloseTo(120, 6);
    expect(await Beatmap.beatDurationAt({ beatmap, time: 100 })).toBeCloseTo(500, 6);
    expect((await Beatmap.info({ beatmap })).title).toBe('Test');
    expect((await Beatmap.hitObjects({ beatmap })).hitObjects).toHaveLength(1);
    expect((await Beatmap.controlPoints({ beatmap })).controlPoints).toHaveLength(2);
    expect((await Beatmap.timingPoints({ beatmap })).timingPoints).toHaveLength(1);
    expect(
      (await Beatmap.timingTicks({ beatmap, startTime: 0, endTime: 1000, snapDivisor: 4 })).ticks
        .length
    ).toBeGreaterThanOrEqual(5);

    const sb = new Generator();
    try {
      const loaded = await sb.loadBeatmap({ text: rich });
      expect(loaded.hitObjects).toBe(1);
      expect(await sb.beatmapCount()).toBe(1);
      expect((await sb.beatmaps()).count).toBe(1);
      expect((await sb.getBeatmap('Hard')).id).toBe(42);
      expect((await sb.hitObjects()).hitObjects).toHaveLength(1);
      expect((await sb.controlPoints()).controlPoints).toHaveLength(2);
      expect((await sb.timingPoints()).timingPoints).toHaveLength(1);
      expect(
        (await sb.timingTicks({ startTime: 0, endTime: 1000, snapDivisor: 4 })).ticks.length
      ).toBeGreaterThanOrEqual(5);
      expect(await sb.selectBeatmap('Hard')).toBe(true);
      expect(await sb.selectBeatmap('Insane')).toBe(false);
    } finally {
      sb.dispose();
    }
  });
});
