// 2D sprites and scene leaves created from a scene's layer.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites2d.ts

import { Object2d, OsbLayer, OsbOrigin, Scene2d } from '@tochii/osb-sdk-js';

function main(): void {
    const scene = new Scene2d();

    try {
        // Leaves come from a layer; the positional overloads cover the common fields.
        const layer = scene.getLayer2d('main', OsbLayer.Foreground);

        // Every 2D object is created on a 2D layer and baked into storyboard sprites.
        const sprite2d = layer.createSprite('sb/dot.png', OsbOrigin.Centre);

        // Triangles, lines and meshes are drawn with stretched sprites.
        const triangle2d = layer.createTriangle('sb/tri.png', [100, 100], OsbOrigin.TopLeft);
        const line2d = layer.createLine('sb/line.png', [100, 100], OsbOrigin.CentreLeft);
        const mesh2d = layer.createMesh('sb/mesh.png', OsbOrigin.TopLeft);

        // Nodes group objects and pass their transform on to their children.
        const node2d = scene.createNode({
            layer: OsbLayer.Foreground,
            name: 'root',
        });

        const root = new Object2d(node2d.value);
        const withChild = root.addChild(sprite2d.value);
        const range = withChild.timeRange();
        const state = withChild.stateAt(0);
        root.dispose();

        console.log({
            created: [sprite2d, triangle2d, line2d, mesh2d].map(leaf => leaf.value !== undefined),
            range,
            state,
        });
    } finally {
        scene.dispose();
    }
}

main();
