// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites2d.ts

import { Object2d, OsbLayer, OsbOrigin, Scene2d } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const scene = new Scene2d();
  try {
    const sprite2d = await scene.createSprite({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const triangle2d = await scene.createTriangle({
      texturePath: 'sb/tri.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const line2d = await scene.createLine({
      texturePath: 'sb/line.png',
      origin: OsbOrigin.CentreLeft,
      bitmapSize: [100, 100],
    });
    const mesh2d = await scene.createMesh({
      texturePath: 'sb/mesh.png',
      origin: OsbOrigin.TopLeft,
      bitmapSize: [100, 100],
    });
    const node2d = await scene.createNode({ layer: OsbLayer.Foreground, name: 'root' });

    const spriteModel = sprite2d.value as never as { sprite?: unknown };
    const triangleModel = triangle2d.value as never as { triangle?: unknown };
    const lineModel = line2d.value as never as { line?: unknown };
    const meshModel = mesh2d.value as never as { mesh?: unknown };
    const root = new Object2d(node2d.value as never);
    const object2dWithChild = await root.addChild(spriteModel as never);
    const node2dRange = await object2dWithChild.timeRange();
    const object2dState = await object2dWithChild.stateAt(0);
    root.dispose();

    console.log({
      created: {
        sprite: spriteModel.sprite !== undefined,
        triangle: triangleModel.triangle !== undefined,
        line: lineModel.line !== undefined,
        mesh: meshModel.mesh !== undefined,
      },
      node2dRange,
      object2dState,
    });
  } finally {
    scene.dispose();
  }
}

await main();
