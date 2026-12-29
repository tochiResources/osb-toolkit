// Command factories and the command editing helpers.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/command.ts

import { CoreCommand, OsbEasing, ParameterType } from '@tochii/osb-sdk-js';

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
        CoreCommand.createCommand('rotate', 0, {
            kind: 'scalar',
            value: 0.5,
        }),
    ];

    // Select the fade commands; most helpers below edit only these.
    const fades = CoreCommand.selectCommands(commands, { kind: 'fade' });

    // Editing helpers take the command list first, then their main values.
    const results = {
        align: CoreCommand.alignCommands(commands, {
            beat: 500,
            subdivision: 4,
        }),

        // Bake an easing into a command: it is split into `samples` linear steps that follow the
        // curve.
        applyBezier: CoreCommand.applyBezier(fades, 'fade', 0.42, 0, 0.58, 1, { samples: 4 }),
        applyEasing: CoreCommand.applyEasing(fades, 'fade', OsbEasing.OutQuad, { samples: 4 }),
        call: CoreCommand.call('command.shiftCommands', {
            commands,
            delta: 50,
        }),

        // `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
        duplicate: CoreCommand.duplicateCommands(fades, {
            offset: 1000,
            count: 2,
        }),

        // `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a time
        // window.
        filter: CoreCommand.filterCommands(commands, {
            kind: 'fade',
            start: 0,
            end: 150,
        }),

        // `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales
        // them; `mergeCommands` joins neighbours that continue each other.
        flatten: CoreCommand.flattenCommands(fades, { mode: 'mean' }),
        map: CoreCommand.mapCommands(fades, { valueScale: 2 }),
        merge: CoreCommand.mergeCommands(fades),

        // `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the
        // values with seeded random ones between min and max.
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
            kind: 'fade',
            start: 0,
            end: 100,
        }),

        // Time edits: reverse inside a window, scale by a factor, change the easing, shift by a
        // delta or split at a time.
        reverse: CoreCommand.reverseCommands(fades, 0, 300),
        scale: CoreCommand.scaleCommands(fades, 2),
        setEasing: CoreCommand.setEasing(fades, OsbEasing.OutQuad),
        shift: CoreCommand.shiftCommands(commands, 100),
        split: CoreCommand.splitCommands(fades, 150),
    };

    console.log({ created: commands.length, fades: fades.length, results });
}

main();
