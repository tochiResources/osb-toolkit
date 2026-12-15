// 2D and 3D camera value clients: creation, sampling and projections.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/cameras.ts

import { Camera2d, Camera3d, nativeConfiguration } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const configuration = nativeConfiguration();

  const camera2d = new Camera2d(configuration);
  const camera2dValue = await camera2d.create();
  const camera2dState = await camera2d.stateAt({
    camera: {
      position: { keys: [{ time: 0, value: [0, 0] }] },
      zoom: { keys: [{ time: 0, value: [1, 1] }] },
      rotation: { keys: [{ time: 0, value: [0] }] },
      anchor: { keys: [{ time: 0, value: [0, 0] }] },
    },
    time: 0,
  });

  const camera3d = new Camera3d(configuration);
  const camera3dValue = await camera3d.create();
  const camera3dState = await camera3d.stateAt({ camera: camera3dValue, time: 0 });
  const screen = await camera3d.toScreenSpace({
    camera: camera3dState,
    point: { x: 0, y: 0, z: 0 },
    transform: camera3dState.viewProjection,
  });
  const linearZ = await camera3d.linearizeZ({ camera: camera3dState, z: 0.5 });
  const cameraOpacity = await camera3d.opacityAt({ camera: camera3dState, distance: 5 });

  console.log({
    camera2d: { created: camera2dValue !== undefined, state: camera2dState },
    camera3d: { created: camera3dValue !== undefined, screen, linearZ, cameraOpacity },
  });
}

await main();
