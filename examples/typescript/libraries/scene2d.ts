// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene2d.ts

import { Generator, Object2d, OsbLayer, OsbOrigin, Scene2d } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const generator = new Generator();
  const sceneClient = new Scene2d();
  try {
    const root = await sceneClient.createNode({
      layer: OsbLayer.Foreground,
      name: 'root',
    });
    const sprite = await sceneClient.createSprite({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const line = await sceneClient.createLine({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    const triangle = await sceneClient.createTriangle({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const mesh = await sceneClient.createMesh({
      texturePath: 'sb/mesh.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });

    const rootObject = new Object2d(root.value as never);
    let withChildren = await rootObject.addChild(sprite.value as never);
    withChildren = await withChildren.addChild(line.value as never);
    withChildren = await withChildren.addChild(triangle.value as never);
    withChildren = await withChildren.addChild(mesh.value as never);
    rootObject.dispose();

    const scene = { root: withChildren.value };
    const bound = new Scene2d(scene as never);
    const range = await bound.timeRange();
    bound.dispose();
    const baked = await generator.generateScene({ scene2d: scene } as never);

    console.log({
      created: {
        triangle: (triangle.value as never as { triangle?: unknown }).triangle !== undefined,
        mesh: (mesh.value as never as { mesh?: unknown }).mesh !== undefined,
      },
      layers: baked.layers.length,
      range,
    });
  } finally {
    sceneClient.dispose();
    generator.dispose();
  }
}

await main();
