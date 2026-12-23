// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/diagnostics.ts

import { Parsing, createClient } from "@tochii/osb-sdk-js";

import { OSB, OSU } from "../helpers";

const client = createClient();

function main(): void {
    const beatmap = Parsing.parseOsu(OSU);
    const results = {
        osu: client.diagnostics.diagnoseOsu(OSU),
        osb: client.diagnostics.diagnoseOsb(OSB),
        beatmap: client.diagnostics.diagnoseBeatmap({ beatmap }),
        storyboard: client.diagnostics.diagnoseStoryboard({
            storyboard: { layers: [] },
        }),
    };

    console.log(results);
}

main();
