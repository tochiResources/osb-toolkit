// Beatmap-driven section highlight sliders.
//
// Mirrors the Storybrew HitObjectHighlight effect: one spotlight sprite per
// section is animated through the positions of the hit objects inside that
// section, with stack offsets and slider segments sampled at beat divisor 16.

import {
    Color4,
    OsbOrigin,
    type Generator,
    type HitObject,
    type Vector2,
} from "@tochii/osb-sdk-js";

/**
 * Authors the eight highlight sprites across the kiai section of the showcase
 * map. Each sprite owns a cached keyframe position map built from every hit
 * object active in its section.
 */
export function addHitobjectHighlight(generator: Generator, hitObjects: HitObject[]): void {
    generator.seed(0);
    const beatmap = generator.getBeatmap("Astral Voyager");
    const layer = generator.getLayer2d("spotlights highlight", "Foreground");

    // ## Highlight sections

    const sections: [number, number][] = [
        [233613, 236795],
        [237249, 240431],
        [240886, 244067],
        [244522, 247931],
        [248158, 251340],
        [251795, 254976],
        [255431, 258613],
        [259067, 262476],
    ];

    for (const [startTime, endTime] of sections) {
        const sprite = layer.createSprite({
            texturePath: "sb/spotlight.png",
            origin: OsbOrigin.Centre,
        });

        sprite.scale(startTime, 3);
        sprite.fade(startTime, startTime + 200, 0, 0.9);
        sprite.fade(endTime, endTime + 200, 0.9, 0);
        sprite.color(startTime, Color4.Black);

        const positions = new Map<number, Vector2>();

        for (let hitIndex = 0; hitIndex < hitObjects.length; hitIndex++) {
            const hit = hitObjects[hitIndex]!;
            if (startTime !== 0 || endTime !== 0) {
                if (hit.startTime < startTime - 5 || endTime - 5 <= hit.startTime) continue;
            }

            const offset = hit.stackOffset ?? { x: 0, y: 0 };
            const positionAt = (time: number) => {
                const position = beatmap.hitObjectPositionAt(hitIndex, time);
                return {
                    x: position.x + offset.x,
                    y: position.y + offset.y,
                };
            };
            if (hit.kind === "Slider") {
                const timestep = generator.beatDurationAt(hit.startTime) / 16;
                let time = hit.startTime;
                for (;;) {
                    const complete = hit.endTime - (time + timestep) < 5;
                    positions.set(time, positionAt(complete ? hit.endTime : time + timestep));
                    if (complete) break;
                    time += timestep;
                }
            } else {
                positions.set(hit.startTime, positionAt(hit.startTime));
            }
        }

        const keys = [...positions.entries()].sort((a, b) => a[0] - b[0]);
        for (let index = 0; index < keys.length - 1; index++) {
            const [ta, pa] = keys[index]!;
            const [tb, pb] = keys[index + 1]!;
            sprite.move(ta, tb, pa, pb);
        }
    }
}
