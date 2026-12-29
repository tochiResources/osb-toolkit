// Sprite commands, loop/trigger groups, state queries and command editing.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/sprites.ts

import {
    CubicBezierEasing,
    OsbEasing,
    OsbOrigin,
    ParameterType,
    createStoryboard,
} from '@tochii/osb-sdk-js';

function main(): void {
    createStoryboard({ width: 640, height: 480 }, generator => {
        const foreground = generator.getLayer('Foreground');

        // Create a sprite on the Foreground layer, centred on the playfield.
        const sprite = foreground.createSprite('sb/dot.png', OsbOrigin.Centre, {
            x: 320,
            y: 240,
        });

        // `command` is the generic form: a command kind, easing, start/end times and typed start/end
        // values.
        sprite.command(
            'move',
            OsbEasing.OutQuad,
            0,
            1000,
            { kind: 'vector2', value: { x: 0, y: 0 } },
            { kind: 'vector2', value: { x: 100, y: 0 } }
        );
        // Typed helpers follow OsbSprite: (easing, startTime, endTime, start, end),
        // (startTime, endTime, start, end) or (time, value) for an instant command.
        sprite.fade(CubicBezierEasing(0.42, 0, 0.58, 1), 0, 1000, 0, 1);
        sprite.move(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 200, y: 0 });
        sprite.moveX(0, 10);
        sprite.moveY(0, 20);
        sprite.scale(0, 1.2);
        sprite.scaleVec(OsbEasing.None, 0, 1000, { x: 1, y: 1 }, { x: 2, y: 2 });
        sprite.rotate(0, 0.5);
        sprite.fade(0, 1);
        sprite.color(0, { r: 1, g: 1, b: 1, a: 1 });
        sprite.colorHsb(0, { r: 1, g: 0, b: 0, a: 1 });
        sprite.anchor(0, { x: 10, y: 10 });
        sprite.additive(0, 500);
        sprite.flipH(0, 500);
        sprite.flipV(0, 500);
        sprite.parameter(OsbEasing.None, 0, 500, ParameterType.Additive);

        // Loop and trigger groups: the commands added until `endGroup` belong to the group, timed
        // relative to its start.
        sprite.startLoopGroup(1000, 2);
        sprite.fade(0, 1);
        sprite.endGroup();
        sprite.startTriggerGroup('Passing', 1000, 2000, 1);
        sprite.fade(0, 1);
        sprite.endGroup();

        // Read the sprite back: its state at a time, metadata, commands, command statistics and the
        // time range they cover.
        const state = sprite.stateAt(500);
        const spriteInfo = sprite.info();
        const spriteCommands = sprite.commands();
        const spriteStats = sprite.commandStats();
        const spriteTimeRange = sprite.timeRange();
        const active = sprite.isActive(500);

        const inBounds = sprite.inScreenBounds({
            size: { x: 100, y: 100 },
            time: 500,
        });

        // text.
        const initialState = sprite.setInitialState({
            name: 'Dot',
            position: { x: 320, y: 240 },
            exclude: false,
        });

        sprite.setName('DotRenamed');
        sprite.setExclude(false);

        const osbText = sprite.writeOsb({
            exportSettings: { numberPrecision: 3 },
        });

        // Remove the fade commands inside a time window (cutting the ones that cross it), then every
        // command.
        sprite.clearCommands({
            kind: 'fade',
            cleanCut: true,
            fromTime: 0,
            toTime: 500,
        });

        sprite.clearAllCommands();

        // Sample single channels at a time: anchor, position, scale, rotation, opacity, colour and the
        // parameter flags.
        const anchor = sprite.anchorAt(0);
        sprite.setAnchor(anchor);
        const positionAt = sprite.positionAt(0);
        const scaleAt = sprite.scaleAt(0);
        const rotateAt = sprite.rotationAt(0);
        const opacityAt = sprite.opacityAt(0);
        const colorAt = sprite.colorAt(0);
        const additiveAt = sprite.additiveAt(0);
        const flipHAt = sprite.flipHAt(0);
        const flipVAt = sprite.flipVAt(0);

        console.log({
            state: state.position,
            info: spriteInfo.name,
            commands: spriteCommands.commands.length,
            stats: spriteStats.commandCount,
            timeRange: spriteTimeRange,
            active,
            inBounds,
            initialState: initialState.name,
            writeOsbBytes: osbText.length,
            anchor,
            positionAt,
            scaleAt,
            rotateAt,
            opacityAt,
            colorAt,
            additiveAt,
            flipHAt,
            flipVAt,
        });
    });
}

main();
