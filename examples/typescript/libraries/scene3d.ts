// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene3d.ts

import { Generator, Object3d, OsbLayer, Scene3d } from '@tochii/osb-sdk-js';

function main(): void {
    const generator = new Generator();
    const sceneClient = new Scene3d();

    // A 3D scene is a tree of nodes; each passes its transform on to its children.
    try {
        const node = sceneClient.createNode({
            layer: OsbLayer.Foreground,
            name: 'root3d',
        });

        // Leaves come from one of the scene's 3D layers and are projected through the camera when
        // baked.
        const layer = sceneClient.getLayer3d('main');
        const sprite = layer.createSprite('sb/dot3d.png', 4);
        const line = layer.createLine('sb/line3d.png');
        const triangle = layer.createTriangle('sb/tri3d.png');
        const mesh = layer.createMesh('mesh3d');

        const rootObject = new Object3d();
        let withChildren = rootObject.addChild(node.value);
        withChildren = withChildren.addChild(sprite.value);
        withChildren = withChildren.addChild(line.value);
        withChildren = withChildren.addChild(triangle.value);
        withChildren = withChildren.addChild(mesh.value);
        rootObject.dispose();
        const nodes = withChildren.value.children ?? [];

        const scene = {
            nodes,
            options: { endTime: 100 },
        };

        const bound = new Scene3d(scene);
        const range = bound.timeRange();
        bound.dispose();

        // Bake the scene into storyboard sprites.
        const baked = generator.generateScene({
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

main();
