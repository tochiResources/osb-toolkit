// 3D sprites and scene leaves created from a generator layer, plus model parsing.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites3d.ts

import { Generator, Object3d, OsbLayer, Parsing } from '@tochii/osb-sdk-js';

import { attempt } from '../helpers';

function main(): void {
    const generator = new Generator();

    try {
        // 3D leaves come from a layer; the trailing object carries the less common fields.
        const layer = generator.getLayer3d('Foreground');

        // Every 3D object is created on a 3D layer and projected through the camera when baked.
        const sprite3d = layer.createSprite('sb/3d.png', 4);

        // Triangles, lines and meshes are drawn with stretched sprites.
        const triangle3d = layer.createTriangle('sb/tri3d.png');
        const line3dNode = layer.createLine('sb/body3d.png');

        const line3dEx = layer.createLineEx('sb/body3d.png', 'sb/edge.png', 'sb/cap.png', null, {
            startThickness: 1,
            endThickness: 3,
            orientedCaps: true,
        });

        // Meshes take their faces from an OBJ, STL or glTF model.
        const mesh3d = layer.createMesh('mesh');

        // Nodes group objects and pass their transform on to their children.
        const node3d = generator.createNode3d({
            name: 'root3d',
            layer: OsbLayer.Foreground,
        });

        const spriteModel = sprite3d.value;
        const triangleModel = triangle3d.value;
        const lineModel = line3dNode.value;
        const lineExModel = line3dEx.value;
        const meshModel = mesh3d.value;

        const root = new Object3d(node3d.value);
        const object3dWithChild = root.addChild(sprite3d.value);
        const node3dRange = object3dWithChild.timeRange();
        const object3dState = object3dWithChild.stateAt(0);
        root.dispose();

        const flipped = mesh3d.rotationFlip(object3dState, {
            flip: true,
        });

        const parsedObj = Parsing.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
        const parsedStl = attempt('Parsing.parseStl', () => Parsing.parseStl(new Uint8Array([0])));

        const gltfJson = JSON.stringify({
            asset: { version: '2.0' },
            scenes: [{ nodes: [0] }],
            nodes: [{ mesh: 0 }],
            meshes: [{ primitives: [{ attributes: { POSITION: 0 } }] }],
            buffers: [
                {
                    byteLength: 36,
                    uri: 'data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA==',
                },
            ],

            bufferViews: [{ buffer: 0, byteOffset: 0, byteLength: 36 }],
            accessors: [{ bufferView: 0, componentType: 5126, count: 3, type: 'VEC3' }],
        });

        const parsedGltf = attempt('Parsing.parseGltf', () =>
            Parsing.parseGltf(new TextEncoder().encode(gltfJson))
        );

        console.log({
            created: {
                sprite: spriteModel.kind !== undefined,
                triangle: triangleModel.kind !== undefined,
                line: lineModel.kind !== undefined,
                lineEx: lineExModel.kind !== undefined,
                mesh: meshModel.kind !== undefined,
            },

            node3dRange,
            object3dState,
            flipped,
            parsedObj: parsedObj.kind,
            parsedStl: 'unavailable' in parsedStl ? parsedStl.unavailable : parsedStl.kind,
            parsedGltf: 'unavailable' in parsedGltf ? parsedGltf.unavailable : parsedGltf.kind,
        });
    } finally {
        generator.dispose();
    }
}

main();
