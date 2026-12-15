package libraries;

import java.util.Map;

import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.GlyphAtlas;
import moe.tochi.osbtk.model.Glyph;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.TextLayoutResult;
import shared.Examples;

/** Text library: laying out glyphs into a layout and a 3D plane. */
public final class Text {
    private Text() {}

    public static void main(String[] args) throws Exception {

        GlyphAtlas atlas =
                new GlyphAtlas()
                        .lineHeight(16.0)
                        .glyphs(
                                Map.of(
                                        "A",
                                        new Glyph()
                                                .sprite("sb/a.png")
                                                .advance(12.0)
                                                .width(10.0)
                                                .height(12.0),
                                        "B",
                                        new Glyph()
                                                .sprite("sb/b.png")
                                                .advance(11.0)
                                                .width(10.0)
                                                .height(12.0)));
        TextLayoutResult layout = moe.tochi.osbtk.client.libraries.Text.layout(atlas, "AB");
        Node3d plane = moe.tochi.osbtk.client.libraries.Text.plane(atlas, "AB");

        System.out.println(
                Examples.map(
                        "layout", layout.getGlyphs().size(),
                        "plane", plane.getKind().getValue()));
    }
}
