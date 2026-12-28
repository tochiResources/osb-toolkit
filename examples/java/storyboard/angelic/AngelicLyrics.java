package storyboard.angelic;

import static moe.tochi.osbtk.client.core.Math.trunc;

import java.util.ArrayList;
import java.util.List;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.client.Layer2dTextCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Layer2d;
import moe.tochi.osbtk.client.runtime.Node2d;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.Vector2;

/**
 * Floating credit lines rendered through the runtime generator layer text API.
 *
 * <p>Each line is a text node whose letters are animated independently on the
 * beat, replacing the source effect's manual glyph lookup and sprites.
 */
final class AngelicLyrics {
    private AngelicLyrics() {}

    private record Line(String text, double y) {}

    static void addLyrics(Generator generator) throws ApiException {
        // ## Text lines

        Layer2d layer = generator.getLayer2d("lyrics", OsbLayer.BACKGROUND);
        double sectionStart = 117249.0;
        double sectionEnd = 204522.0;
        double lyricsBeat = trunc(generator.beatDurationAt(168158.0));

        List<Line> lines =
                List.of(
                        new Line("beatmap : lince cosmico", 200.0),
                        new Line("storyboard : tochiii", 260.0),
                        new Line("hitsounds : ttmnzk", 320.0));

        List<Double> pulseTimes =
                new ArrayList<>(
                        List.of(
                                160886.0,
                                162022.0,
                                162476.0,
                                162704.0,
                                164522.0,
                                166340.0,
                                167476.0));

        for (double time = 168158.0; time < 174295.0; time += lyricsBeat) {
            pulseTimes.add(time);
        }

        for (Line line : lines) {
            Node2d text =
                    layer.createText(
                            Layer2dTextCreateOptions.builder()
                                    .text(line.text())
                                    .position(new Vector2(320.0, line.y()))
                                    .unit(TextUnit.LETTER)
                                    .style(new TextStyle().size(20.0))
                                    .anchor(OsbOrigin.CENTRE)
                                    .directory("sb/lyrics")
                                    .build());

            text.fade(sectionStart, sectionStart + 100.0, 0.0, 1.0);
            text.fade(sectionEnd - 100.0, sectionEnd, 1.0, 0.0);

            text.move(
                    OsbEasing.OUT_SINE,
                    sectionStart,
                    sectionStart + 600.0,
                    new Vector2(340.0, line.y() + 20.0),
                    new Vector2(320.0, line.y()));

            moe.tochi.osbtk.model.Node2d model =
                    (moe.tochi.osbtk.model.Node2d) text.value();

            int letterCount = model.getChildren() == null ? 0 : model.getChildren().size();

            for (int index = 0; index < letterCount; index++) {
                Node2d letter = text.getChild(index);

                for (double base : pulseTimes) {
                    letter.scale(OsbEasing.OUT_EXPO, base + 13.0, base + 143.0, 2.5, 1.0);
                }
            }
        }
    }
}
