// Layer listings, depth/index controls, flush/discard and nested groups.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/layers-and-groups.ts

import { OsbEasing, OsbLoopType, OsbLayer, OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async generator => {
    const foreground = await generator.getLayer('Foreground');
    const sprite = await foreground.createSprite('sb/dot.png', OsbOrigin.Centre, {
      x: 320,
      y: 240,
    });
    const spriteInfo = await sprite.info();
    const animation = await foreground.createAnimation({
      path: 'sb/frame.png',
      frames: 4,
      frameDelay: 50,
      loopType: OsbLoopType.LoopForever,
      origin: OsbOrigin.Centre,
      position: { x: 100, y: 100 },
    });
    await animation.fade(OsbEasing.None, 0, 1000, 0, 1);
    const animationInfo = await animation.info();
    await foreground.createSample('audio/hit.wav', 500, 80);

    const sprites = await foreground.sprites();
    const samples = await foreground.samples();
    const indexesBefore = await foreground.indexes();
    await foreground.moveToTop();
    await foreground.moveToBottom();
    await foreground.reverseDepth(true);
    await foreground.changePosition(OsbLayer.Foreground);
    const group = await foreground.createGroup();
    await group.addIndex(2);
    const groupIndexes = await group.indexes();
    const flushed = await foreground.flush();
    const discardTarget = await foreground.createSprite('sb/extra.png', OsbOrigin.Centre);
    const discardTargetInfo = await discardTarget.info();
    const discardedSprite = await foreground.discardSprite(discardTargetInfo.sprite);
    const groupChild = await group.createSprite('sb/group.png', OsbOrigin.Centre);
    const groupChildInfo = await groupChild.info();
    const discardedLayerCount = await group.discard();

    console.log({
      spriteName: spriteInfo.name,
      animation: animationInfo.texturePath,
      sprites: sprites.sprites.length,
      samples: samples.samples.length,
      indexesBefore,
      groupIndexes,
      flushed,
      discardedSprite,
      groupChild: groupChildInfo.texturePath,
      discardedLayerCount,
    });
  });
}

await main();
