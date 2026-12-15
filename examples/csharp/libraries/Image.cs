// Image and ImageGen libraries: shape rendering, processing, info and atlases.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Image
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-image");
        string shapeOutput = Path.Combine(root, "shape.png");
        string processedPath = Path.Combine(root, "processed.png");

        try
        {
            object results = ExampleHelpers.Attempt(
                "Image/ImageGen",
                () =>
                {
                    ImageInfo rendered = osb.ImageGen.RenderShapes(
                        new RenderShapesOptions
                        {
                            Width = 32,
                            Height = 32,
                            Output = shapeOutput,
                            Shapes =
                            [
                                new Shape(
                                    kind: ShapeKind.Rect,
                                    center: new Vector2(16, 16),
                                    size: new Vector2(16, 16),
                                    fill: new RgbaColor
                                    {
                                        R = 255,
                                        G = 80,
                                        B = 40,
                                        A = 255,
                                    }
                                ),
                            ],
                            Background = new RgbaColor
                            {
                                R = 0,
                                G = 0,
                                B = 0,
                                A = 0,
                            },
                            Supersample = 2,
                        }
                    );
                    ImageInfo processed = osb.Image.Process(
                        new ImageProcessOptions
                        {
                            Path = shapeOutput,
                            Output = processedPath,
                            Options = new ImageOptions(grayscale: true),
                        }
                    );
                    ImageInfo info = osb.Image.Info(processedPath);
                    AtlasResult atlas = osb.ImageGen.PackAtlas(
                        new AtlasOptions
                        {
                            MaxWidth = 64,
                            Output = Path.Combine(root, "atlas.png"),
                            Paths = [shapeOutput, processedPath],
                            Padding = 1,
                        }
                    );
                    return new
                    {
                        rendered = rendered.Width,
                        processed = processed.Format,
                        info = info.Width,
                        atlas,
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
