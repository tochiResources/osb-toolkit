// 2D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/value-clients-2d.ts

import {
  GeneratorClient,
  Line2d,
  Mesh2d,
  Node2d,
  Object2d,
  OsbLayer,
  OsbOrigin,
  SceneKind,
  Triangle2d,
  nativeConfiguration,
} from '@tochii/osb-sdk-js';
import {
  GeneratorAPI,
  Line2dAPI,
  Mesh2dAPI,
  Node2dAPI,
  Object2dAPI,
  Triangle2dAPI,
} from '@tochii/osb-sdk-js/lib';

async function main(): Promise<void> {
  const configuration = nativeConfiguration();

  const sprite2d = (
    await new GeneratorClient(new GeneratorAPI(configuration)).createSprite({
      dimension: SceneKind.Scene2d,
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    })
  ).node2d!;
  const triangle2d = await new Triangle2d(new Triangle2dAPI(configuration)).create({
    texturePath: 'sb/tri.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });
  const line2d = await new Line2d(new Line2dAPI(configuration)).create({
    texturePath: 'sb/line.png',
    origin: OsbOrigin.CentreLeft,
    bitmapSize: [100, 100],
  });
  const mesh2d = await new Mesh2d(new Mesh2dAPI(configuration)).create({
    texturePath: 'sb/mesh.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });

  const node2dClient = new Node2d(new Node2dAPI(configuration));
  const node2d = await node2dClient.create({ layer: OsbLayer.Foreground, name: 'root' });
  const node2dWithChild = await node2dClient.addChild({ child: sprite2d, node: node2d });
  const node2dRange = await node2dClient.timeRange({ node: node2dWithChild });
  const object2d = new Object2d(new Object2dAPI(configuration));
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
