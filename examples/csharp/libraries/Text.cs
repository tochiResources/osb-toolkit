// Text library: laying out glyphs into a layout and a 3D plane.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Text
{
    public static void Main()
    {
        GlyphAtlasInput atlas = new(
            glyphs: new Dictionary<string, GlyphInput>
            {
                ["A"] = new(sprite: "sb/a.png", advance: 12, width: 10, height: 12),
                ["B"] = new(sprite: "sb/b.png", advance: 11, width: 10, height: 12),
            },
            lineHeight: 16
        );
        TextLayoutResult layout = tochiRes.osbTK.Client.Libraries.Text.Layout(atlas, "AB");
        Node3dInput plane = tochiRes.osbTK.Client.Libraries.Text.Plane(atlas, "AB");

        ExampleHelpers.Print(new { layout = layout.Glyphs.Count, plane = plane.Kind });
    }
}
