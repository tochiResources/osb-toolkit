// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene3d.ts

import { Camera3d, client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const node = await client.scene3d.createNode({ layer: 'Foreground', name: 'root3d' });
  const sprite = await client.scene3d.createSprite({
    texturePath: 'sb/dot3d.png',
    origin: 4,
  });
  const line = await client.scene3d.createLine({ texturePath: 'sb/line3d.png' });
  const triangle = await client.scene3d.createTriangle({ texturePath: 'sb/tri3d.png' });
  const mesh = await client.scene3d.createMesh({ name: 'mesh3d' });
  const camera = await Camera3d.create();
  camera.position = [{ time: 0, value: [0, 0, 5] }];

  let scene = await client.scene3d.addChild({
    child: sprite,
    scene: { nodes: [node] },
  });
  scene = await client.scene3d.addChild({ child: line, scene });
  scene = await client.scene3d.addChild({ child: triangle, scene });
  const complete = await client.scene3d.addChild({ child: mesh, scene });
  let world = await client.world.create({ name: 'scene3d-world' });
  world = await client.world.addScene({ world, scene: { scene3d: complete } });
  world = await client.world.addCamera({ world, camera: { camera3d: camera } });
  const baked = await client.world.generate({ world, options: { endTime: 0 } });
  const range = await client.scene3d.timeRange(complete);

  console.log({ sprites: baked.layers.length, range });
}

await main();
