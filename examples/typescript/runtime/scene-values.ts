// Generator scene-value factories and stateless scene baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/scene-values.ts

import { OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

function main(): void {
    const values = createStoryboard(generator => {
        // 2D layers create sprites, lines, triangles and meshes that are baked when the storyboard is
        // generated.
        const layer = generator.getLayer2d('Foreground');
        const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
        const line = layer.createLine('sb/line.png');
        const triangle = layer.createTriangle('sb/tri.png');
        const mesh = layer.createMesh(null, null, 'mesh');

        // Scene values: 3D nodes, a camera, a 2D scene and the world that hosts them.
        const node = generator.createNode3d('root');
        const camera = generator.createCamera3d();
        const scene2d = generator.createScene2d();
        const world = generator.createWorld();

        // Bake a scene into storyboard sprites.
        const generatedScene = generator.generateScene({
            scene: {
                scene2d: {
                    root: {
                        index: 0,
                        name: 'root',
                        children: [
                            {
                                index: 0,
                                sprite: {
                                    texturePath: 'sb/dot.png',
                                    origin: OsbOrigin.Centre,
                                },
                            },
                        ],
                    },
                },
            },
        });

        return {
            sprite,
            line,
            triangle,
            mesh,
            node,
            camera,
            scene2d,
            world,
            generatedScene,
        };
    });

    const nodeValue = values.node.value;
    const sceneValue = values.scene2d.value;
    const worldValue = values.world.value;

    console.log({
        sprite: values.sprite.value !== undefined,
        line: values.line.value !== undefined,
        triangle: values.triangle.value !== undefined,
        mesh: values.mesh.value !== undefined,
        node: nodeValue.name !== undefined,
        camera: values.camera.value !== undefined,
        scene2d: sceneValue.root !== undefined,
        world: worldValue.space !== undefined,
        generatedScene: values.generatedScene.layers.length,
    });
}

main();
