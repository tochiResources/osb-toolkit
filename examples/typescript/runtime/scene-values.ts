// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, SceneKind, osb } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const sprite = await osb.generator.createSprite({
    dimension: SceneKind.Scene2d,
    texturePath: 'sb/dot.png',
    origin: OsbOrigin.Centre,
  });
  const line = await osb.generator.createLine({ texturePath: 'sb/line.png' });
  const triangle = await osb.generator.createTriangle({ texturePath: 'sb/tri.png' });
  const mesh = await osb.generator.createMesh({ name: 'mesh' });
  const node = await osb.generator.createNode({ dimension: SceneKind.Scene3d, name: 'root' });
  const camera = await osb.generator.createCamera({ dimension: SceneKind.Scene3d });
  const scene2d = await osb.generator.createScene(SceneKind.Scene2d);
  const world = await osb.generator.createWorld(SceneKind.Scene3d);
  const generatedScene = await osb.generator.generateScene({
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
    world: world.scene3d !== undefined,
    generatedScene: generatedScene.layers.length,
  });
}

await main();
