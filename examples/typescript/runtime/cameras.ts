// 2D and 3D camera value clients: creation, sampling and projections.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/cameras.ts

import { Camera2d as Camera2dClient, Generator } from '@tochii/osb-sdk-js';

function main(): void {
    const generator = new Generator();

    // A 2D camera: its state (position, zoom, rotation) at a time.
    try {
        const camera2dValue = generator.createCamera2d();

        const camera2dInput = {
            position: { keys: [{ time: 0, value: [0, 0] }] },
            zoom: { keys: [{ time: 0, value: [1, 1] }] },
            rotation: { keys: [{ time: 0, value: [0] }] },
            anchor: { keys: [{ time: 0, value: [0, 0] }] },
        };

        const camera2d = new Camera2dClient(camera2dInput);
        const camera2dState = camera2d.stateAt(0);
        camera2d.dispose();

        // A 3D camera projects world points to the screen and reports depth and fade at a time.
        const camera3dValue = generator.createCamera3d();
        const camera3dState = camera3dValue.stateAt(0);

        const screen = camera3dValue.toScreenSpace({
            camera: camera3dState,
            point: { x: 0, y: 0, z: 0 },
            transform: camera3dState.viewProjection!,
        });

        const linearZ = camera3dValue.linearizeZ({
            camera: camera3dState,
            z: 0.5,
        });

        const cameraOpacity = camera3dValue.opacityAt(0);

        console.log({
            camera2d: {
                created: camera2dValue.value !== undefined,
                state: camera2dState,
            },

            camera3d: {
                created: camera3dValue.value !== undefined,
                screen,
                linearZ,
                cameraOpacity,
            },
        });
    } finally {
        generator.dispose();
    }
}

main();
