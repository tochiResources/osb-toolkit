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
    const layer = await sceneClient.getLayer3d('main');
    const sprite = await layer.createSprite('sb/dot3d.png', 4);
    const line = await layer.createLine('sb/line3d.png');
    const triangle = await layer.createTriangle('sb/tri3d.png');
    const mesh = await layer.createMesh('mesh3d');

    const rootObject = new Object3d();
    let withChildren = await rootObject.addChild(node.value);
    withChildren = await withChildren.addChild(sprite.value);
    withChildren = await withChildren.addChild(line.value);
    withChildren = await withChildren.addChild(triangle.value);
    withChildren = await withChildren.addChild(mesh.value);
    rootObject.dispose();
    const nodes = withChildren.value.children ?? [];
    const scene = {
      nodes,
      options: { endTime: 100 },
    };
    const bound = new Scene3d(scene);
    const range = await bound.timeRange();
    bound.dispose();
    const baked = await generator.generateScene({
      scene3d: scene,
    });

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
