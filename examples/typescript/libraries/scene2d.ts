// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/scene2d.ts

import { Generator, Object2d, OsbLayer, OsbOrigin, Scene2d } from '@tochii/osb-sdk-js';

function main(): void {
    const generator = new Generator();
    const sceneClient = new Scene2d();

    // A 2D scene is a tree of nodes; each passes its transform on to its children.
    try {
        const root = sceneClient.createNode({
            layer: OsbLayer.Foreground,
            name: 'root',
        });
        // Leaves come from one of the scene's layers.
        const layer = sceneClient.getLayer2d('main', OsbLayer.Foreground);
        const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
        const line = layer.createLine('sb/line.png', [100, 100], OsbOrigin.CentreLeft);
        const triangle = layer.createTriangle('sb/tri.png', [100, 100], OsbOrigin.TopLeft);

        const mesh = layer.createMesh('sb/mesh.png', OsbOrigin.TopLeft, null, {
            bitmapSize: [100, 100],
        });

        const rootObject = new Object2d(root.value);
        let withChildren = rootObject.addChild(sprite.value);
        withChildren = withChildren.addChild(line.value);
        withChildren = withChildren.addChild(triangle.value);
        withChildren = withChildren.addChild(mesh.value);
        rootObject.dispose();

        const scene = { root: withChildren.value };
        const bound = new Scene2d(scene);
        const range = bound.timeRange();
        bound.dispose();

        // Bake the scene into storyboard sprites.
        const baked = generator.generateScene({
            scene2d: scene,
        });

        console.log({
            created: {
                triangle: triangle.value.triangle !== undefined,
                mesh: mesh.value.mesh !== undefined,
            },

            layers: baked.layers.length,
            range,
        });
    } finally {
        sceneClient.dispose();
        generator.dispose();
    }
}

main();
