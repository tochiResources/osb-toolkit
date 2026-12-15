// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene3d.ts

import { SceneKind, osb } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const node = await osb.scene3d.createNode({ layer: 'Foreground', name: 'root3d' });
  const sprite = (
    await osb.generator.createSprite({
      dimension: SceneKind.Scene3d,
      texturePath: 'sb/dot3d.png',
      origin3d: 4,
    })
  ).node3d!;
  const line = await osb.scene3d.createLine({ texturePath: 'sb/line3d.png' });
  const triangle = await osb.scene3d.createTriangle({ texturePath: 'sb/tri3d.png' });
  const mesh = await osb.scene3d.createMesh({ name: 'mesh3d' });
  const camera = await osb.scene3d.createCamera();

  let scene = await osb.scene3d.addChild({
    child: sprite,
    scene: { nodes: [node], camera },
  });
  scene = await osb.scene3d.addChild({ child: line, scene });
  scene = await osb.scene3d.addChild({ child: triangle, scene });
  const complete = await osb.scene3d.addChild({ child: mesh, scene });
  const baked = await osb.scene3d.generate(complete);
  const range = await osb.scene3d.timeRange(complete);

  console.log({ sprites: baked.sprites.length, range });
}

await main();
