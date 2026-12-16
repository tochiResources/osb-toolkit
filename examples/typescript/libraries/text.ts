// Text library: laying out glyphs into a layout and a 3D plane.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/text.ts

import { client } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const atlas = {
    lineHeight: 16,
    glyphs: {
      A: { sprite: 'sb/a.png', advance: 12, width: 10, height: 12 },
      B: { sprite: 'sb/b.png', advance: 11, width: 10, height: 12 },
    },
  };
  const layout = await client.text.layout({ atlas, text: 'AB' });
  const plane = await client.text.plane({ atlas, text: 'AB' });

  console.log({ layout: layout.glyphs.length, plane: plane.kind });
}

await main();
