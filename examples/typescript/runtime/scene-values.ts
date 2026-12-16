// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, client, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const values = await createStoryboard(async generator => {
    const sprite = await client.scene2d.createSprite({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const line = await client.scene2d.createLine({ texturePath: 'sb/line.png' });
    const triangle = await client.scene2d.createTriangle({ texturePath: 'sb/tri.png' });
    const mesh = await client.scene2d.createMesh({ name: 'mesh' });
    const node = await generator.createNode3d({ name: 'root' });
    const camera = await generator.createCamera3d();
    const scene2d = await generator.createScene2d();
    const world = await generator.createWorld();
    const generatedScene = await generator.generateScene({
      scene: {
        scene2d: {
          root: {
            index: 0,
            name: 'root',
            children: [
              {
                index: 0,
                sprite: { texturePath: 'sb/dot.png', origin: OsbOrigin.Centre },
              },
            ],
          },
        },
      },
    });
    return { sprite, line, triangle, mesh, node, camera, scene2d, world, generatedScene };
  });

  console.log({
    sprite: values.sprite.sprite !== undefined,
    line: values.line.line !== undefined,
    triangle: values.triangle.triangle !== undefined,
    mesh: values.mesh.mesh !== undefined,
    node: values.node.name !== undefined,
    camera: values.camera.index !== undefined,
    scene2d: values.scene2d.root !== undefined,
    world: values.world.space !== undefined,
    generatedScene: values.generatedScene.layers.length,
  });
}

await main();
