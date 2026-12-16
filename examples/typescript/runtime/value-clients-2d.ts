// 2D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/value-clients-2d.ts

import {
  createStoryboard,
  Line2d,
  Mesh2d,
  Node2d,
  Object2d,
  OsbLayer,
  OsbOrigin,
  SceneKind,
  Triangle2d,
} from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const sprite2d = (
    await createStoryboard(async generator =>
      generator.createSprite({
        dimension: SceneKind.Scene2d,
        texturePath: 'sb/dot.png',
        origin: OsbOrigin.Centre,
      })
    )
  ).node2d!;
  const triangle2d = await Triangle2d.create({
    texturePath: 'sb/tri.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });
  const line2d = await Line2d.create({
    texturePath: 'sb/line.png',
    origin: OsbOrigin.CentreLeft,
    bitmapSize: [100, 100],
  });
  const mesh2d = await Mesh2d.create({
    texturePath: 'sb/mesh.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });

  const node2d = await Node2d.create({ layer: OsbLayer.Foreground, name: 'root' });
  const node2dWithChild = await Node2d.addChild({ child: sprite2d, node: node2d });
  const node2dRange = await Node2d.timeRange({ node: node2dWithChild });
  const object2d = Object2d;
  const object2dWithChild = await object2d.addChild({ child: sprite2d, node: node2d });
  const object2dState = await object2d.stateAt({ node: object2dWithChild, time: 0 });

  console.log({
    created: {
      sprite: sprite2d.sprite !== undefined,
      triangle: triangle2d.triangle !== undefined,
      line: line2d.line !== undefined,
      mesh: mesh2d.mesh !== undefined,
    },
    node2dRange,
    object2dState,
  });
}

await main();
