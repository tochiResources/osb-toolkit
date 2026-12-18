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
    // Leaves come from one of the scene's layers.
    const layer = await sceneClient.getLayer2d('main', OsbLayer.Foreground);
    const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
    const line = await layer.createLine('sb/line.png', [100, 100], OsbOrigin.CentreLeft);
    const triangle = await layer.createTriangle('sb/tri.png', [100, 100], OsbOrigin.TopLeft);
    const mesh = await layer.createMesh('sb/mesh.png', OsbOrigin.TopLeft, null, {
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
    const baked = await generator.generateScene({
      scene2d: scene,
    } as never);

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
