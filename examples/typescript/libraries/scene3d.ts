// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene3d.ts

import { SceneKind, client, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const node = await client.scene3d.createNode({ layer: 'Foreground', name: 'root3d' });
  const sprite = (
    await createStoryboard(async generator =>
      generator.createSprite({
        dimension: SceneKind.Scene3d,
        texturePath: 'sb/dot3d.png',
        origin3d: 4,
      })
    )
  ).node3d!;
  const line = await client.scene3d.createLine({ texturePath: 'sb/line3d.png' });
  const triangle = await client.scene3d.createTriangle({ texturePath: 'sb/tri3d.png' });
  const mesh = await client.scene3d.createMesh({ name: 'mesh3d' });
  const camera = await client.scene3d.createCamera();

  let scene = await client.scene3d.addChild({
    child: sprite,
    scene: { nodes: [node], camera },
  });
  scene = await client.scene3d.addChild({ child: line, scene });
  scene = await client.scene3d.addChild({ child: triangle, scene });
  const complete = await client.scene3d.addChild({ child: mesh, scene });
  const baked = await client.scene3d.generate(complete);
  const range = await client.scene3d.timeRange(complete);

  console.log({ sprites: baked.sprites.length, range });
}

await main();
