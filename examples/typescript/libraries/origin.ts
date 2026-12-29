// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/origin.ts

import { CoreOrigin, OsbOrigin } from '@tochii/osb-sdk-js';

function main(): void {
    let call: unknown;

    try {
        call = CoreOrigin.call({
            name: 'origin.resolveAnchor',
            input: {
                origin: OsbOrigin.Centre,
                anchorOffset: { x: 10, y: -5 },
                width: 100,
                height: 100,
            },
        });
    } catch (error) {
        call = String(error);
    }

    const results = {
        call,

        // The offset from a sprite's top-left corner to its origin point, for a sprite of the given
        // size.
        getOriginVector: CoreOrigin.getOriginVector({
            origin: OsbOrigin.Centre,
            width: 100,
            height: 100,
        }),

        // Whether a sprite at a position, size and rotation shows on the widescreen playfield.
        inScreenBounds: CoreOrigin.inScreenBounds({
            position: { x: 427, y: 240 },
            size: { x: 100, y: 100 },
            rotation: 0,
            origin: { x: 50, y: 50 },
        }),

        // Resolve an origin to an anchor point (0 to 1 on each axis), in 2D and 3D.
        resolveAnchor: CoreOrigin.resolveAnchor({
            origin: OsbOrigin.Centre,
            anchor: { x: 10, y: -5 },
            width: 100,
            height: 100,
        }),

        resolveAnchor3d: CoreOrigin.resolveAnchor3d({
            origin: OsbOrigin.Centre,
            anchor: { x: 10, y: -5, z: 42 },
            width: 100,
            height: 100,
        }),
    };

    console.log(results);
}

main();
