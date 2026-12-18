// Typed Animation and Sample handles: helpers, metadata and class guards.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/animations-and-samples.ts

import {
  Animation,
  OsbLoopType,
  OsbOrigin,
  createStoryboard,
  Sample,
  Sprite,
} from '@tochii/osb-sdk-js';

async function main(): Promise<void> {
  await createStoryboard({ width: 640, height: 480 }, async generator => {
    const foreground = await generator.getLayer('Foreground');

    const animation = await foreground.createAnimation({
      path: 'sb/frame.png',
      frames: 4,
      frameDelay: 50,
      loopType: OsbLoopType.LoopForever,
      origin: OsbOrigin.Centre,
      position: { x: 100, y: 100 },
    });
    const animationEnd = await animation.endTime();
    const animationFrame = await animation.frameAt(100);
    const animationInfo = await animation.info();
    const loopDuration = await animation.loopDuration();
    const texturePath = await animation.texturePathAt(100);

    const sample = await foreground.createSample('audio/hit.wav', 500, 80);
    const sampleInfo = await sample.info();
    await sample.setExclude(false);
    const sampleLine = await sample.writeOsb({
      exportSettings: { numberPrecision: 2 },
    });
    const sample2 = await sample.create('audio/hit.wav', 750, 70, 'Foreground');
    const guards = [
      Animation.instanceOf(animation),
      Sample.instanceOf(sample),
      Sprite.instanceOf(animation),
      Sample.instanceOf(sample2),
    ];

    console.log({
      animation: {
        end: animationEnd,
        frame: animationFrame.frame,
        info: animationInfo.name,
        loopDuration,
        texturePath,
      },
      sample: { info: sampleInfo.path, line: sampleLine },
      guards,
    });
  });
}

await main();
