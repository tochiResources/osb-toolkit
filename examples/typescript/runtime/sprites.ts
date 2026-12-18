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

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async generator => {
    const foreground = await generator.getLayer('Foreground');
    const sprite = await foreground.createSprite('sb/dot.png', OsbOrigin.Centre, {
      x: 320,
      y: 240,
    });

    await sprite.command(
      'move',
      0,
      1000,
      OsbEasing.OutQuad,
      { kind: 'vector2', value: { x: 0, y: 0 } },
      { kind: 'vector2', value: { x: 100, y: 0 } }
    );
    // Typed helpers follow OsbSprite: (easing, startTime, endTime, start, end),
    // (startTime, endTime, start, end) or (time, value) for an instant command.
    await sprite.fade(CubicBezierEasing(0.42, 0, 0.58, 1), 0, 1000, 0, 1);
    await sprite.move(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 200, y: 0 });
    await sprite.moveX(0, 10);
    await sprite.moveY(0, 20);
    await sprite.scale(0, 1.2);
    await sprite.scaleVec(OsbEasing.None, 0, 1000, { x: 1, y: 1 }, { x: 2, y: 2 });
    await sprite.rotate(0, 0.5);
    await sprite.fade(0, 1);
    await sprite.color(0, { r: 1, g: 1, b: 1, a: 1 });
    await sprite.colorHsb(0, { r: 1, g: 0, b: 0, a: 1 });
    await sprite.anchor(0, { x: 10, y: 10 });
    await sprite.additive(0, 500);
    await sprite.flipH(0, 500);
    await sprite.flipV(0, 500);
    await sprite.parameter(OsbEasing.None, 0, 500, ParameterType.Additive);
    await sprite.startLoopGroup(1000, 2);
    await sprite.fade(0, 1);
    await sprite.endGroup();
    await sprite.startTriggerGroup('Passing', 1000, 2000, 1);
    await sprite.fade(0, 1);
    await sprite.endGroup();

    const state = await sprite.stateAt(500);
    const spriteInfo = await sprite.info();
    const spriteCommands = await sprite.commands();
    const spriteStats = await sprite.commandStats();
    const spriteTimeRange = await sprite.timeRange();
    const active = await sprite.isActive(500);
    const inBounds = await sprite.inScreenBounds({
      size: { x: 100, y: 100 },
      time: 500,
    });
    const initialState = await sprite.setInitialState({
      name: 'Dot',
      position: { x: 320, y: 240 },
      exclude: false,
    });
    await sprite.setName('DotRenamed');
    await sprite.setExclude(false);
    const osbText = await sprite.writeOsb({
      exportSettings: { numberPrecision: 3 },
    });
    await sprite.clearCommands({
      kind: 'fade',
      cleanCut: true,
      fromTime: 0,
      toTime: 500,
    });
    await sprite.clearAllCommands();

    const anchor = await sprite.anchorAt(0);
    await sprite.setAnchor(anchor);
    const positionAt = await sprite.positionAt(0);
    const scaleAt = await sprite.scaleAt(0);
    const rotateAt = await sprite.rotationAt(0);
    const opacityAt = await sprite.opacityAt(0);
    const colorAt = await sprite.colorAt(0);
    const additiveAt = await sprite.additiveAt(0);
    const flipHAt = await sprite.flipHAt(0);
    const flipVAt = await sprite.flipVAt(0);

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

await main();
