// 2D sprites and scene leaves created from a scene's layer.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites2d.ts

import { Object2d, OsbLayer, OsbOrigin, Scene2d } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const scene = new Scene2d();
  try {
    // Leaves come from a layer; the positional overloads cover the common fields.
    const layer = await scene.getLayer2d('main', OsbLayer.Foreground);
    const sprite2d = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
    const triangle2d = await layer.createTriangle('sb/tri.png', [100, 100], OsbOrigin.TopLeft);
    const line2d = await layer.createLine('sb/line.png', [100, 100], OsbOrigin.CentreLeft);
    const mesh2d = await layer.createMesh('sb/mesh.png', OsbOrigin.TopLeft);
    const node2d = await scene.createNode({
      layer: OsbLayer.Foreground,
      name: 'root',
    });

    const root = new Object2d(node2d.value as never);
    const withChild = await root.addChild(sprite2d.value as never);
    const range = await withChild.timeRange();
    const state = await withChild.stateAt(0);
    root.dispose();

    console.log({
      created: [sprite2d, triangle2d, line2d, mesh2d].map(leaf => leaf.value !== undefined),
      range,
      state,
    });
  } finally {
    scene.dispose();
  }
}

await main();
