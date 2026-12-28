// Image and ImageGen libraries: shapes, effects, processing, info and atlases.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;
using ImageGen = tochiRes.osbTK.Client.Libraries.ImageGen;
using ImageLib = tochiRes.osbTK.Client.Libraries.Image;

namespace OsbExamples.Libraries;

public static class Image
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-image");
        string shape = Path.Combine(root, "shape.png");
        string Out(string name) => Path.Combine(root, name + ".png");
        var black = new ImageColor(r: 0, g: 0, b: 0, a: 255);
        var white = new ImageColor(r: 255, g: 255, b: 255, a: 255);

        try
        {
            object results = ExampleHelpers.Attempt(
                "Image/ImageGen",
                () =>
                {
                    // Draw a shape to a PNG to work on.
                    ImageInfo rendered = ImageGen.RenderShapes(
                        64,
                        64,
                        [
                            new Shape(
                                kind: ShapeKind.Rect,
                                center: new Vector2(32, 32),
                                size: new Vector2(32, 32),
                                fill: new RgbaColor { R = 255, G = 80, B = 40, A = 255 }
                            ),
                        ],

                        shape,
                        new RgbaColor { R = 0, G = 0, B = 0, A = 0 }
                    );

                    // Each effect has its own operation: source, output, then the effect's values.
                    ImageInfo[] effects =
                    [
                        ImageLib.Glow(
                            shape,
                            Out("glow"),
                            6,
                            new ImageColor(r: 255, g: 200, b: 80, a: 255)
                        ),

                        ImageLib.DropShadow(shape, Out("shadow"), 3, 3, 4, black),
                        ImageLib.Outline(shape, Out("outline"), 2, white),
                        ImageLib.Bevel(shape, Out("bevel"), 160, white, black),
                        ImageLib.GradientMap(shape, Out("mapped"), black, white),
                        ImageLib.Pattern(
                            shape,
                            Out("pattern"),
                            ImagePatternKind.Stripes,
                            4,
                            white,
                            0.3
                        ),

                        ImageLib.Blur(shape, Out("blur"), 2),
                    ];

                    ImageInfo resized = ImageLib.Resize(shape, Out("small"), 16);

                    // Effect values can also be built once and combined in a single Process call.
                    var options = new ImageOptions(
                        outline: ImageLib.CreateOutline(1, black),
                        dropShadow: ImageLib.CreateDropShadow(2, 2, 3, black),
                        grayscale: true
                    );

                    ImageInfo processed = ImageLib.Process(shape, Out("processed"), options);
                    ImageInfo info = ImageLib.Info(Out("processed"));

                    // Pack several images into one atlas texture, with the position of each.
                    AtlasResult atlas = ImageGen.PackAtlas(
                        [shape, Out("glow"), Out("shadow")],
                        Out("atlas"),
                        256
                    );

                    return new
                    {
                        rendered = rendered.Width,
                        effects = effects.Select(image => image.Width).ToArray(),
                        resized = new[] { resized.Width, resized.Height },
                        processed = processed.Format,
                        info = info.Width,
                        atlasFrames = atlas.Frames.Count,
                    };
                }
            );

            ExampleHelpers.Print(results);
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
