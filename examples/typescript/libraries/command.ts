// Command factories and the command editing helpers.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/command.ts

import { CoreCommand, OsbEasing, ParameterType } from "@tochii/osb-sdk-js";

function main(): void {
    // Factories follow the OsbSprite argument order: easing, startTime, endTime, start, end.
    // Shorter forms drop the easing, or give one time and value for an instant command.
    const commands = [
        CoreCommand.createFade(0, 100, 0, 1),
        CoreCommand.createFade(OsbEasing.OutQuad, 200, 300, 1, 0),
        CoreCommand.createMove(0, { x: 320, y: 240 }),
        CoreCommand.createMoveX(OsbEasing.InOutSine, 0, 500, 100, 540),
        CoreCommand.createColor(0, { r: 1, g: 0.5, b: 0.2, a: 1 }),
        CoreCommand.createParameter(0, 300, ParameterType.Additive),
        CoreCommand.createCommand("rotate", 0, {
            kind: "scalar",
            value: 0.5,
        }),
    ];
    const fades = CoreCommand.selectCommands(commands, { kind: "fade" });

    // Editing helpers take the command list first, then their main values.
    const results = {
        align: CoreCommand.alignCommands(commands, {
            beat: 500,
            subdivision: 4,
        }),
        applyBezier: CoreCommand.applyBezier(fades, "fade", 0.42, 0, 0.58, 1, { samples: 4 }),
        applyEasing: CoreCommand.applyEasing(fades, "fade", OsbEasing.OutQuad, { samples: 4 }),
        call: CoreCommand.call("command.shiftCommands", {
            commands,
            delta: 50,
        }),
        duplicate: CoreCommand.duplicateCommands(fades, {
            offset: 1000,
            count: 2,
        }),
        filter: CoreCommand.filterCommands(commands, {
            kind: "fade",
            start: 0,
            end: 150,
        }),
        flatten: CoreCommand.flattenCommands(fades, { mode: "mean" }),
        map: CoreCommand.mapCommands(fades, { valueScale: 2 }),
        merge: CoreCommand.mergeCommands(fades),
        quantize: CoreCommand.quantizeCommands(fades, {
            timeStep: 50,
            valueStep: 0.1,
        }),
        randomize: CoreCommand.randomizeCommands(fades, {
            seed: 1,
            min: 0,
            max: 1,
        }),
        remove: CoreCommand.removeCommands(commands, {
            kind: "fade",
            start: 0,
            end: 100,
        }),
        reverse: CoreCommand.reverseCommands(fades, 0, 300),
        scale: CoreCommand.scaleCommands(fades, 2),
        setEasing: CoreCommand.setEasing(fades, OsbEasing.OutQuad),
        shift: CoreCommand.shiftCommands(commands, 100),
        split: CoreCommand.splitCommands(fades, 150),
    };

    console.log({ created: commands.length, fades: fades.length, results });
}

main();
