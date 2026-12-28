// Layer listings, depth/index controls, flush/discard and nested groups.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/layers-and-groups.ts

import { OsbEasing, OsbLoopType, OsbLayer, OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

function main(): void {
    createStoryboard({ width: 640, height: 480 }, generator => {
        const foreground = generator.getLayer('Foreground');

        // Layers hold sprites, animations and samples.
        const sprite = foreground.createSprite('sb/dot.png', OsbOrigin.Centre, {
            x: 320,
            y: 240,
        });

        const spriteInfo = sprite.info();

        const animation = foreground.createAnimation({
            path: 'sb/frame.png',
            frames: 4,
            frameDelay: 50,
            loopType: OsbLoopType.LoopForever,
            origin: OsbOrigin.Centre,
            position: { x: 100, y: 100 },
        });

        animation.fade(OsbEasing.None, 0, 1000, 0, 1);
        const animationInfo = animation.info();
        foreground.createSample('audio/hit.wav', 500, 80);

        // List what the layer holds, then change its draw order among the other layers.
        const sprites = foreground.sprites();
        const samples = foreground.samples();
        const indexesBefore = foreground.indexes();
        foreground.moveToTop();
        foreground.moveToBottom();
        foreground.reverseDepth(true);
        foreground.changePosition(OsbLayer.Foreground);

        // A group collects sprites inside the layer and is moved, flushed or discarded as one.
        const group = foreground.createGroup();
        group.addIndex(2);
        const groupIndexes = group.indexes();

        // `flush` writes pending objects to the storyboard; `discardSprite` and `discard` remove them
        // instead.
        const flushed = foreground.flush();
        const discardTarget = foreground.createSprite('sb/extra.png', OsbOrigin.Centre);
        const discardTargetInfo = discardTarget.info();
        const discardedSprite = foreground.discardSprite(discardTargetInfo.sprite);
        const groupChild = group.createSprite('sb/group.png', OsbOrigin.Centre);
        const groupChildInfo = groupChild.info();
        const discardedLayerCount = group.discard();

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

main();
