// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene2d.ts

import { OsbOrigin, SceneKind, client, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const root = await client.scene2d.createNode({ layer: 'Foreground', name: 'root' });
  const sprite = (
    await createStoryboard(async generator =>
      generator.createSprite({
        dimension: SceneKind.Scene2d,
        texturePath: 'sb/dot.png',
        origin: OsbOrigin.Centre,
      })
    )
  ).node2d!;
  const camera = await client.scene2d.createCamera();
  const line = await client.line2d.create({
    texturePath: 'sb/line.png',
    origin: OsbOrigin.CentreLeft,
    bitmapSize: [100, 100],
  });
  const triangle = await client.triangle2d.create({
    texturePath: 'sb/tri.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });
  const mesh = await client.mesh2d.create({
    texturePath: 'sb/mesh.png',
    origin: OsbOrigin.TopLeft,
    bitmapSize: [100, 100],
  });
  const withSprite = await client.scene2d.addChild({
    child: sprite,
    scene: { root },
  });
  const withLine = await client.scene2d.addChild({ child: line, scene: withSprite });
  const baked = await client.scene2d.generate(withLine);
  const range = await client.scene2d.timeRange(withLine);

  console.log({
    created: {
      camera: camera !== undefined,
      triangle: triangle.triangle !== undefined,
      mesh: mesh.mesh !== undefined,
    },
    layers: baked.layers.length,
    range,
  });
}

await main();
