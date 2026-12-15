// 2D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/value-clients-2d.ts

import {
  GeneratorClient,
  Line2dClient,
  Mesh2dClient,
  Node2dClient,
  Object2d,
  OsbLayer,
  OsbOrigin,
  SceneKind,
  Triangle2dClient,
} from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const sprite2d = (
    await new GeneratorClient().createSprite({
      dimension: SceneKind.Scene2d,
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    })
  ).node2d!;
  const triangle2d = await Triangle2dClient.create({
    texturePath: 'sb/tri.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });
  const line2d = await Line2dClient.create({
    texturePath: 'sb/line.png',
    origin: OsbOrigin.CentreLeft,
    bitmapSize: [100, 100],
  });
  const mesh2d = await Mesh2dClient.create({
    texturePath: 'sb/mesh.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });

  const node2dClient = Node2dClient;
  const node2d = await node2dClient.create({ layer: OsbLayer.Foreground, name: 'root' });
  const node2dWithChild = await node2dClient.addChild({ child: sprite2d, node: node2d });
  const node2dRange = await node2dClient.timeRange({ node: node2dWithChild });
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
