// Beatmap-driven spotlight sprites that follow hit objects and sliders.
//
// Mirrors the Storybrew HitobjectFollow effect: each time window turns the
// active hit objects into spotlight sprites that fade in/out, optionally
// rotate, and slide along slider paths sampled by the runtime generator.

import {
    Color4,
    CoreMath,
    OsbEasing,
    OsbOrigin,
    type Generator,
    type HitObject,
} from "@tochii/osb-sdk-js";

/**
 * Authors the spotlight followers for every configured timing window in the
 * showcase map. Each window uses the same independent RNG seed as Storybrew's
 * HitobjectFollow generator.
 */
export function addHitobjectFollow(generator: Generator, hitObjects: HitObject[]): void {
    generator.seed(0);
    const beatmap = generator.getBeatmap("Astral Voyager");
    const layer = generator.getLayer2d("spotlights follow", "Background");

    const follow = (
        startTime: number,
        endTime: number,
        fadeOutThreshold: number,
        opacity = 0.8,
        flicker = 0.1,
        useColor = false,
        paths: string[] | null = null,
        fixedScale = 0,
        fadeTime = 0,
    ) => {
        for (let index = 0; index < hitObjects.length; index++) {
            const hit = hitObjects[index]!;
            if (hit.startTime < startTime - 5 || endTime - 5 <= hit.startTime) continue;

            const fadeOutDisabled = hit.endTime < endTime - fadeOutThreshold;
            const next =
                !fadeOutDisabled || index === hitObjects.length - 1 ? null : hitObjects[index + 1]!;
            const realEnd = next ? next.startTime : hit.endTime + (fadeTime > 0 ? fadeTime : 500);

            const path = paths
                ? paths[generator.randomInt(0, paths.length).value]!
                : `sb/spotlight${generator.randomInt(0, 3).value}.png`.replaceAll("0", "");
            const sprite = layer.createSprite({
                texturePath: path,
                origin: OsbOrigin.Centre,
            });
            if (hit.kind !== "Slider") {
                sprite.move(hit.startTime, { x: hit.x, y: hit.y });
            }

            sprite.scale(
                hit.startTime,
                fixedScale > 0 ? fixedScale : path.endsWith("spotlight.png") ? 4 : 2,
            );
            sprite.fade(
                OsbEasing.InSine,
                hit.startTime,
                realEnd,
                opacity,
                fadeOutDisabled ? opacity + flicker : 0,
            );

            if (useColor) {
                sprite.additive(hit.startTime, realEnd);
                sprite.color(hit.startTime, hit.color);
            } else {
                sprite.color(hit.startTime, Color4.Black);
            }

            sprite.rotate(hit.startTime, CoreMath.radians(generator.random(-70, 70)));

            if (hit.kind === "Slider") {
                const timestep = generator.beatDurationAt(hit.startTime) / 8;
                let time = hit.startTime;
                for (;;) {
                    let segmentEnd = time + timestep;
                    const complete = hit.endTime - segmentEnd < 5;
                    if (complete) segmentEnd = hit.endTime;
                    sprite.move(
                        time,
                        segmentEnd,
                        beatmap.hitObjectPositionAt(index, time),
                        beatmap.hitObjectPositionAt(index, segmentEnd),
                    );
                    if (complete) break;
                    time += timestep;
                }
            }
        }
    };

    // ## Follow windows

    // Short intro/break flashes.
    follow(75431, 77022, 250);
    follow(79976, 80772, 150);
    follow(82704, 84181, 250);
    follow(86795, 88045, 250);

    // First highlight phrase and its shifted repeat.
    follow(91795, 92590, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(92704, 93499, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(93613, 94408, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(94522, 95317, 200, 0.8, 0.02, false);
    follow(95431, 96795, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);

    const offset = 14545;
    follow(91795 + offset, 92590 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(92704 + offset, 93499 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(93613 + offset, 94408 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
    follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, false);
    follow(95431 + offset, 96795 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);

    // Post-kiai passage and outro.
    follow(262704, 284522, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
    follow(284522, 285885, 200, 0.8, 0.02, false, ["sb/spotlight1.png", "sb/spotlight2.png"]);
    follow(285885, 291795, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
}
