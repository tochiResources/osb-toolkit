package libraries;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.LayerTextCreateOptions;
import moe.tochi.osbtk.client.TextStyleCreateOptions;
import moe.tochi.osbtk.client.TextUnitsOptions;
import moe.tochi.osbtk.client.libraries.Image;
import moe.tochi.osbtk.client.runtime.Group;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Glyph;
import moe.tochi.osbtk.model.GlyphAtlas;
import moe.tochi.osbtk.model.ImageColor;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.TextFont;
import moe.tochi.osbtk.model.TextImage;
import moe.tochi.osbtk.model.TextLayoutResult;
import moe.tochi.osbtk.model.TextMetrics;
import moe.tochi.osbtk.model.TextStyle;
import moe.tochi.osbtk.model.TextUnit;
import moe.tochi.osbtk.model.TextUnitsResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import examples.Examples;

/**
 * Text: styled text rendered to PNGs, split into letters, words or lines, and placed as
 * storyboard sprites that can be animated one unit at a time.
 */
public final class Text {
    private Text() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-text");

        try {
            // An empty font uses the built-in bitmap font; effects apply to every image.
            ImageColor black = new ImageColor().r(0).g(0).b(0).a(255);

            TextStyle style =
                    Texts.createStyle(
                            32.0,
                            new Color4(1.0, 1.0, 1.0, 1.0),
                            new TextFont(),
                            TextStyleCreateOptions.builder()
                                    .letterSpacing(2.0)
                                    .effects(
                                            new ImageOptions()
                                                    .outline(Image.createOutline(2, black))
                                                    .dropShadow(Image.createDropShadow(2, 2, 2, black))));

            TextMetrics metrics = Texts.measure("Hello osbTK", style);

            TextImage image = Texts.render(
                    "Hello osbTK", root.resolve("title.png").toString(), style);
            // One PNG per word, named by content so reruns reuse them.
            TextUnitsResult words =
                    Texts.renderUnits(
                            "Hello wide world",
                            root.resolve("words").toString(),
                            TextUnit.WORD,
                            style,
                            TextUnitsOptions.builder().cleanup(true));

            // createText returns a new group holding one sprite per letter, in reading order.
            int[] placed = new int[2];

            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    sb -> {
                        sb.configureContext(
                                null,
                                GeneratorContextOptions.builder().mapsetPath(root.toString()));

                        try (Group text =
                                sb.getLayer("Foreground")
                                        .createText(
                                                "HELLO",
                                                new Vector2().x(320.0).y(240.0),
                                                TextUnit.LETTER,
                                                style,
                                                LayerTextCreateOptions.builder().anchor(OsbOrigin.CENTRE))) {
                            text.fade(0.0, 1.0);
                            List<SpriteInfo> units = text.sprites().getSprites();

                            for (int index = 0; index < units.size(); index++) {
                                double start = index * 80.0;

                                try (Sprite letter = text.getSprite(index)) {
                                    letter.fade(OsbEasing.OUT_QUAD, start, start + 300.0, 0.0, 1.0);

                                    letter.moveY(
                                            OsbEasing.OUT_BACK, start, start + 300.0, 260.0, 240.0);
                                }
                            }
                            // A hard cut to another texture: the sprite ends and a new one continues.
                            try (Sprite first = text.getSprite(0)) {
                                first.switchTexture(1000.0, units.get(1).getTexturePath());
                            }

                            placed[0] = units.size();
                        }

                        placed[1] = sb.spriteCount();
                    });

            // Text can also be laid out from a prepared glyph atlas (one sprite per glyph).
            GlyphAtlas atlas =
                    new GlyphAtlas()
                            .lineHeight(16.0)
                            .glyphs(
                                    Map.of(
                                            "A",
                                            new Glyph().sprite("sb/a.png").advance(12.0).width(10.0).height(12.0),
                                            "B", new Glyph().sprite("sb/b.png").advance(11.0).width(10.0).height(12.0)));

            TextLayoutResult layout = Texts.layout("AB", atlas);

            System.out.println(
                    Examples.map(
                            "size", metrics.getWidth() + "x" + metrics.getHeight(),
                            "image", image.getWidth() + "x" + image.getHeight(),
                            "words", words.getUnits().size(),
                            "layout", layout.getGlyphs().size(),
                            "letters", placed[0],
                            "sprites", placed[1]));
        } finally {
            Examples.removeDir(root);
        }
    }

    /** The SDK text client (this example class shares its name). */
    private abstract static class Texts extends moe.tochi.osbtk.client.libraries.Text {}
}
