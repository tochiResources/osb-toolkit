// Floating credit lines rendered through the runtime generator layer text API.
//
// Each line is a text node whose letters are animated independently on the
// beat, replacing the source effect's manual glyph lookup and sprites.

import { OsbEasing, OsbOrigin, TextUnit, type Generator } from '@tochii/osb-sdk-js';

export function addLyrics(generator: Generator) {
    // ## Text lines

    const layer = generator.getLayer2d('lyrics', 'Background');
    const sectionStart = 117249;
    const sectionEnd = 204522;
    const lyricsBeat = Math.trunc(generator.beatDurationAt(168158));

    const lines = [
        { text: 'beatmap : lince cosmico', y: 200 },
        { text: 'storyboard : tochiii', y: 260 },
        { text: 'hitsounds : ttmnzk', y: 320 },
    ];

    const pulseTimes = [160886, 162022, 162476, 162704, 164522, 166340, 167476];
    for (let time = 168158; time < 174295; time += lyricsBeat) pulseTimes.push(time);

    for (const line of lines) {
        const text = layer.createText(
            line.text,
            { x: 320, y: line.y },
            TextUnit.Letter,
            { size: 20 },
            { anchor: OsbOrigin.Centre, directory: 'sb/lyrics' }
        );

        text.fade(sectionStart, sectionStart + 100, 0, 1);
        text.fade(sectionEnd - 100, sectionEnd, 1, 0);

        text.move(
            OsbEasing.OutSine,
            sectionStart,
            sectionStart + 600,
            { x: 340, y: line.y + 20 },
            { x: 320, y: line.y }
        );

        const letterCount = text.value.children?.length ?? 0;

        for (let index = 0; index < letterCount; index++) {
            const letter = text.getChild(index);

            for (const base of pulseTimes) {
                letter.scale(OsbEasing.OutExpo, base + 13, base + 143, 2.5, 1);
            }
        }
    }
}
