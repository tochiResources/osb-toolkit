// 3D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/value-clients-3d.ts

import {
  GeneratorClient,
  Line3d,
  Mesh3d,
  Node3dClient,
  Object3d,
  OsbLayer,
  SceneKind,
  Triangle3d,
} from '@tochii/osb-sdk-js';

import { attempt } from '../shared/helpers';

async function main(): Promise<void> {
  const sprite3d = (
    await new GeneratorClient().createSprite({
      dimension: SceneKind.Scene3d,
      texturePath: 'sb/3d.png',
      origin3d: 4,
    })
  ).node3d!;
  const triangle3d = await Triangle3d.create({
    texturePath: 'sb/tri3d.png',
  });
  const line3d = Line3d;
  const line3dNode = await line3d.create({ texturePath: 'sb/body3d.png' });
  const line3dEx = await line3d.createEx({
    texturePath: 'sb/body3d.png',
    edgeSprite: 'sb/edge.png',
    capSprite: 'sb/cap.png',
    startThickness: 1,
    endThickness: 3,
    orientedCaps: true,
  });
  const mesh3d = await Mesh3d.create({ name: 'mesh' });

  const node3dClient = Node3dClient;
  const node3d = await node3dClient.create({ name: 'root3d', layer: OsbLayer.Foreground });
  const node3dWithChild = await node3dClient.addChild({ child: sprite3d, node: node3d });
  const node3dRange = await node3dClient.timeRange({ node: node3dWithChild });
  const object3d = Object3d;
  const object3dWithChild = await object3d.addChild({ child: sprite3d, node: node3d });
  const object3dState = await object3d.stateAt({ node: object3dWithChild, time: 0 });
  const flipped = await object3d.rotationFlip({ state: object3dState, flip: true });
  const parsedObj = await object3d.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
  const parsedStl = await attempt('Object3d.parseStl', () => object3d.parseStl([0]));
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
  const parsedGltf = await attempt('Object3d.parseGltf', () =>
    object3d.parseGltf([...new TextEncoder().encode(gltfJson)])
  );

  console.log({
    created: {
      sprite: sprite3d.kind !== undefined,
      triangle: triangle3d.kind !== undefined,
      line: line3dNode.kind !== undefined,
      lineEx: line3dEx.kind !== undefined,
      mesh: mesh3d.kind !== undefined,
    },
    node3dRange,
    object3dState,
    flipped,
    parsedObj: parsedObj.kind,
    parsedStl: 'unavailable' in parsedStl ? parsedStl.unavailable : parsedStl.kind,
    parsedGltf: 'unavailable' in parsedGltf ? parsedGltf.unavailable : parsedGltf.kind,
  });
}

await main();
