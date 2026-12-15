// Layer listings, depth/index controls, clean/discard and nested segments.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/layers-and-segments.ts

import { Easing, OsbLoopType, OsbLayer, OsbOrigin, Runtime } from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  const runtime = new Runtime(640, 480);
  try {
    const foreground = await runtime.layer('Foreground');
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
    await animation.fade(Easing.None, 0, 1000, 0, 1);
    const animationInfo = await animation.info();
    await foreground.createSample('audio/hit.wav', 500, 80);

    const sprites = await foreground.sprites();
    const samples = await foreground.samples();
    const indexesBefore = await foreground.indexes();
    await foreground.moveToTop();
    await foreground.moveToBottom();
    await foreground.reverseDepth(true);
    await foreground.changePosition(OsbLayer.Foreground);
    const segment = await foreground.createSegment();
    await segment.addIndex(2);
    const segmentIndexes = await segment.indexes();
    const cleaned = await foreground.clean();
    const discardTarget = await foreground.createSprite('sb/extra.png', OsbOrigin.Centre);
    const discardTargetInfo = await discardTarget.info();
    const discardedSprite = await foreground.discardSprite(discardTargetInfo.sprite);
    const segmentChild = await segment.createSprite('sb/segment.png', OsbOrigin.Centre);
    const segmentChildInfo = await segmentChild.info();
    const discardedLayerCount = await segment.discard();

    console.log({
      spriteName: spriteInfo.name,
      animation: animationInfo.texturePath,
      sprites: sprites.sprites.length,
      samples: samples.samples.length,
      indexesBefore,
      segmentIndexes,
      cleaned,
      discardedSprite,
      segmentChild: segmentChildInfo.texturePath,
      discardedLayerCount,
    });
  } finally {
    runtime.free();
  }
}

await main();
