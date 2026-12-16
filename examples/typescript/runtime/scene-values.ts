// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, SceneKind, client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const sprite = await client.generator.createSprite({
    dimension: SceneKind.Scene2d,
    texturePath: 'sb/dot.png',
    origin: OsbOrigin.Centre,
  });
  const line = await client.generator.createLine({ texturePath: 'sb/line.png' });
  const triangle = await client.generator.createTriangle({ texturePath: 'sb/tri.png' });
  const mesh = await client.generator.createMesh({ name: 'mesh' });
  const node = await client.generator.createNode({ dimension: SceneKind.Scene3d, name: 'root' });
  const camera = await client.generator.createCamera({ dimension: SceneKind.Scene3d });
  const scene2d = await client.generator.createScene(SceneKind.Scene2d);
  const world = await client.generator.createWorld(SceneKind.Scene3d);
  const generatedScene = await client.generator.generateScene({
    scene2d: {
      root: {
        name: 'root',
        children: [{ sprite: { texturePath: 'sb/dot.png', origin: OsbOrigin.Centre } }],
      },
    },
  });

  console.log({
    sprite: sprite.node2d !== undefined,
    line: line.kind !== undefined,
    triangle: triangle.kind !== undefined,
    mesh: mesh.kind !== undefined,
    node: node.node3d !== undefined,
    camera: camera.camera3d !== undefined,
    scene2d: scene2d.scene2d !== undefined,
    world: world.space !== undefined,
    generatedScene: generatedScene.layers.length,
  });
}

await main();
