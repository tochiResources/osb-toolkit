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

            // CreateText places one sprite per letter inside a group on the layer.
            int letters = 0;
            Storyboarding.CreateStoryboard(sb =>
            {
                sb.ConfigureContext(new GeneratorContextOptions { MapsetPath = root });
                TextGroup text = sb.GetLayer("Foreground")
                    .CreateText(
                        "HELLO",
                        new Vector2(320, 240),
                        TextUnit.Letter,
                        style,
                        new LayerTextCreateOptions { Anchor = OsbOrigin.Centre }
                    );
                var group = sb.GetGroup(text.Group);
                for (int index = 0; index < text.Sprites.Count; index++)
                {
                    double start = index * 80;
                    var sprite = group.GetSprite(text.Sprites[index].Sprite.Sprite);
                    sprite.Fade(OsbEasing.OutQuad, start, start + 300, 0, 1);
                    sprite.MoveY(OsbEasing.OutBack, start, start + 300, 260, 240);
                }
                // A hard cut to another texture: the sprite ends and a new one continues.
                group.GetSprite(text.Sprites[0].Sprite.Sprite).SwitchTexture(1000, text.Sprites[1].Unit.Path);
                letters = text.Sprites.Count;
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
