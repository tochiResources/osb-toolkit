// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/origin.ts

import { CoreOrigin, OsbOrigin } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const results = {
    call: await CoreOrigin.call({
      name: 'origin.resolveAnchor',
      input: {
        origin: OsbOrigin.Centre,
        anchorOffset: { x: 10, y: -5 },
        width: 100,
        height: 100,
      },
    }).catch(error => String(error)),
    getOriginVector: await CoreOrigin.getOriginVector({
      origin: OsbOrigin.Centre,
      width: 100,
      height: 100,
    }),
    inScreenBounds: await CoreOrigin.inScreenBounds({
      position: { x: 427, y: 240 },
      size: { x: 100, y: 100 },
      rotation: 0,
      originOffset: { x: 50, y: 50 },
    }),
    resolveAnchor: await CoreOrigin.resolveAnchor({
      origin: OsbOrigin.Centre,
      anchor: { x: 10, y: -5, z: 0 },
      width: 100,
      height: 100,
    }),
    resolveAnchor3d: await CoreOrigin.resolveAnchor3d({
      origin: OsbOrigin.Centre,
      anchor: { x: 10, y: -5, z: 42 },
      width: 100,
      height: 100,
    }),
  };

  console.log(results);
}

await main();
