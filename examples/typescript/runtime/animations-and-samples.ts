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
} from "@tochii/osb-sdk-js";

function main(): void {
    createStoryboard({ width: 640, height: 480 }, (generator) => {
        const foreground = generator.getLayer("Foreground");

        const animation = foreground.createAnimation({
            path: "sb/frame.png",
            frames: 4,
            frameDelay: 50,
            loopType: OsbLoopType.LoopForever,
            origin: OsbOrigin.Centre,
            position: { x: 100, y: 100 },
        });
        const animationEnd = animation.endTime();
        const animationFrame = animation.frameAt(100);
        const animationInfo = animation.info();
        const loopDuration = animation.loopDuration();
        const texturePath = animation.texturePathAt(100);

        const sample = foreground.createSample("audio/hit.wav", 500, 80);
        const sampleInfo = sample.info();
        sample.setExclude(false);
        const sampleLine = sample.writeOsb({
            exportSettings: { numberPrecision: 2 },
        });
        const sample2 = sample.create("audio/hit.wav", 750, 70, "Foreground");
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

main();
