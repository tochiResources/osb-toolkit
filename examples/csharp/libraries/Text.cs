// Text: styled text rendered to PNGs, split into letters, words or lines,
// and placed as storyboard sprites that can be animated one unit at a time.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

using ImageLib = tochiRes.osbTK.Client.Libraries.Image;
using TextLib = tochiRes.osbTK.Client.Libraries.Text;

namespace OsbExamples.Libraries;

public static class Text
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-text");
        ImageColor black = new(r: 0, g: 0, b: 0, a: 255);
        try
        {
            // An empty font uses the built-in bitmap font; set Family for a system font
            // or Path for a font file. Effects apply to every rendered image.
            TextStyle style = TextLib.CreateStyle(
                32,
                Color4.White,
                new TextFont(),
                new TextStyleCreateOptions
                {
                    LetterSpacing = 2,
                    Effects = new ImageOptions(
                        outline: ImageLib.CreateOutline(2, black),
                        dropShadow: ImageLib.CreateDropShadow(2, 2, 2, black)
                    ),
                }
            );

            TextMetrics metrics = TextLib.Measure("Hello osbTK", style);
            TextImage image = TextLib.Render("Hello osbTK", Path.Combine(root, "title.png"), style);
            // One PNG per word, named by content so reruns reuse them.
            TextUnitsResult words = TextLib.RenderUnits(
                "Hello wide world",
                Path.Combine(root, "words"),
                TextUnit.Word,
                style,
                new TextUnitsOptions { Cleanup = true }
            );

            // CreateText returns a new group holding one sprite per letter, in reading order.
            int letters = 0;
            Storyboarding.CreateStoryboard(sb =>
            {
                sb.ConfigureContext(new GeneratorContextOptions { MapsetPath = root });
                using var text = sb.GetLayer("Foreground")
                    .CreateText(
                        "HELLO",
                        new Vector2(320, 240),
                        TextUnit.Letter,
                        style,
                        new LayerTextCreateOptions { Anchor = OsbOrigin.Centre }
                    );
                text.Fade(0, 1);
                var units = text.Sprites().Sprites;
                for (int index = 0; index < units.Count; index++)
                {
                    double start = index * 80;
                    using var letter = text.GetSprite(index);
                    letter.Fade(OsbEasing.OutQuad, start, start + 300, 0, 1);
                    letter.MoveY(OsbEasing.OutBack, start, start + 300, 260, 240);
                }
                // A hard cut to another texture: the sprite ends and a new one continues.
                using (var first = text.GetSprite(0))
                    first.SwitchTexture(1000, units[1].TexturePath);
                letters = units.Count;
            });

            ExampleHelpers.Print(
                new
                {
                    size = new[] { metrics.Width, metrics.Height },
                    image = new[] { image.Width, image.Height },
                    words = words.Units.Select(unit => unit.Text).ToList(),
                    letters,
                }
            );
        }
        finally
        {
            Directory.Delete(root, recursive: true);
        }
    }
}
