// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, SceneKind, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const values = await createStoryboard(async generator => {
    const sprite = await generator.createSprite({
      dimension: SceneKind.Scene2d,
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const line = await generator.createLine({ texturePath: 'sb/line.png' });
    const triangle = await generator.createTriangle({ texturePath: 'sb/tri.png' });
    const mesh = await generator.createMesh({ name: 'mesh' });
    const node = await generator.createNode({ dimension: SceneKind.Scene3d, name: 'root' });
    const camera = await generator.createCamera({ dimension: SceneKind.Scene3d });
    const scene2d = await generator.createScene(SceneKind.Scene2d);
    const world = await generator.createWorld(SceneKind.Scene3d);
    const generatedScene = await generator.generateScene({
      scene2d: {
        root: {
          name: 'root',
          children: [{ sprite: { texturePath: 'sb/dot.png', origin: OsbOrigin.Centre } }],
        },
      },
    });
    return { sprite, line, triangle, mesh, node, camera, scene2d, world, generatedScene };
  });

  console.log({
    sprite: values.sprite.node2d !== undefined,
    line: values.line.kind !== undefined,
    triangle: values.triangle.kind !== undefined,
    mesh: values.mesh.kind !== undefined,
    node: values.node.node3d !== undefined,
    camera: values.camera.camera3d !== undefined,
    scene2d: values.scene2d.scene2d !== undefined,
    world: values.world.space !== undefined,
    generatedScene: values.generatedScene.layers.length,
  });
}

await main();
