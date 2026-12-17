// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const values = await createStoryboard(async generator => {
    const sprite = await generator.createSprite2d({
      texturePath: 'sb/dot.png',
      origin: OsbOrigin.Centre,
    });
    const line = await generator.createLine2d({ texturePath: 'sb/line.png' });
    const triangle = await generator.createTriangle2d({ texturePath: 'sb/tri.png' });
    const mesh = await generator.createMesh2d({ name: 'mesh' });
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

  const nodeValue = values.node.value as never as { name?: unknown };
  const sceneValue = values.scene2d.value as never as { root?: unknown };
  const worldValue = values.world.value as never as { space?: unknown };
  console.log({
    sprite: values.sprite.value.sprite !== undefined,
    line: values.line.value.line !== undefined,
    triangle: values.triangle.value.triangle !== undefined,
    mesh: values.mesh.value.mesh !== undefined,
    node: nodeValue.name !== undefined,
    camera: values.camera.value !== undefined,
    scene2d: sceneValue.root !== undefined,
    world: worldValue.space !== undefined,
    generatedScene: values.generatedScene.layers.length,
  });
}

await main();
