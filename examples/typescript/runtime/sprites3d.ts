// 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites3d.ts

import { Generator, Object3d, OsbLayer, Parsing } from '@tochii/osb-sdk-js';

import { attempt } from '../shared/helpers';

async function main(): Promise<void> {
  const generator = new Generator();
  try {
    const sprite3d = await generator.createSprite3d({
      texturePath: 'sb/3d.png',
      origin: 4,
    });
    const triangle3d = await generator.createTriangle3d({
      texturePath: 'sb/tri3d.png',
    });
    const line3dNode = await generator.createLine3d({ texturePath: 'sb/body3d.png' });
    const line3dEx = await generator.createLine3dEx({
      texturePath: 'sb/body3d.png',
      edgeSprite: 'sb/edge.png',
      capSprite: 'sb/cap.png',
      startThickness: 1,
      endThickness: 3,
      orientedCaps: true,
    });
    const mesh3d = await generator.createMesh3d({ name: 'mesh' });
    const node3d = await generator.createNode3d({
      name: 'root3d',
      layer: OsbLayer.Foreground,
    });

    const spriteModel = sprite3d.value as never as { kind?: unknown };
    const triangleModel = triangle3d.value as never as { kind?: unknown };
    const lineModel = line3dNode.value as never as { kind?: unknown };
    const lineExModel = line3dEx.value as never as { kind?: unknown };
    const meshModel = mesh3d.value as never as { kind?: unknown };

    const root = new Object3d(node3d.value as never);
    const object3dWithChild = await root.addChild(sprite3d.value as never);
    const node3dRange = await object3dWithChild.timeRange();
    const object3dState = await object3dWithChild.stateAt(0);
    root.dispose();
    const flipped = await mesh3d.rotationFlip({ state: object3dState, flip: true });
    const parsedObj = await Parsing.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
    const parsedStl = await attempt('Parsing.parseStl', () => Parsing.parseStl([0]));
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
    const parsedGltf = await attempt('Parsing.parseGltf', () =>
      Parsing.parseGltf([...new TextEncoder().encode(gltfJson)])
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

await main();
