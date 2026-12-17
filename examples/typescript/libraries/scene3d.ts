// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene3d.ts

import { Generator, Object3d, OsbLayer, Scene3d } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const generator = new Generator();
  const sceneClient = new Scene3d();
  try {
    const node = await sceneClient.createNode({
      layer: OsbLayer.Foreground,
      name: 'root3d',
    });
    const sprite = await sceneClient.createSprite({
      texturePath: 'sb/dot3d.png',
      origin: 4,
    });
    const line = await sceneClient.createLine({ texturePath: 'sb/line3d.png' });
    const triangle = await sceneClient.createTriangle({ texturePath: 'sb/tri3d.png' });
    const mesh = await sceneClient.createMesh({ name: 'mesh3d' });

    const rootObject = new Object3d({ children: [node.value] } as never);
    let withChildren = await rootObject.addChild(sprite.value as never);
    withChildren = await withChildren.addChild(line.value as never);
    withChildren = await withChildren.addChild(triangle.value as never);
    withChildren = await withChildren.addChild(mesh.value as never);
    rootObject.dispose();
    const nodes = (withChildren.value as never as { children?: unknown[] }).children ?? [];
    const scene = {
      nodes,
      options: { endTime: 100 },
    };
    const bound = new Scene3d(scene as never);
    const range = await bound.timeRange();
    bound.dispose();
    const baked = await generator.generateScene({ scene3d: scene } as never);

    console.log({
      sprites: baked.layers.reduce((count, layer) => count + layer.sprites.length, 0),
      range,
    });
  } finally {
    sceneClient.dispose();
    generator.dispose();
  }
}

await main();
