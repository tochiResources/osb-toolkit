package libraries;

import java.util.Map;

import moe.tochi.osbtk.api.TextAPI;
import moe.tochi.osbtk.model.GlyphAtlasInput;
import moe.tochi.osbtk.model.GlyphInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.TextLayoutResult;
import shared.Examples;

/** Text library: laying out glyphs into a layout and a 3D plane. */
public final class Text {
    private Text() {}

    public static void main(String[] args) throws Exception {
        var textClient =
                new moe.tochi.osbtk.client.libraries.Text(new TextAPI(Examples.statelessClient()));
        GlyphAtlasInput atlas =
                new GlyphAtlasInput()
                        .lineHeight(16.0)
                        .glyphs(
                                Map.of(
                                        "A",
                                        new GlyphInput()
                                                .sprite("sb/a.png")
                                                .advance(12.0)
                                                .width(10.0)
                                                .height(12.0),
                                        "B",
                                        new GlyphInput()
                                                .sprite("sb/b.png")
                                                .advance(11.0)
                                                .width(10.0)
                                                .height(12.0)));
        TextLayoutResult layout = textClient.layout(atlas, "AB");
        Node3dInput plane = textClient.plane(atlas, "AB");

        System.out.println(
                Examples.map(
                        "layout", layout.getGlyphs().size(),
                        "plane", plane.getKind().getValue()));
    }
}
