// Procedural library: generating projected sprite cells from a source bitmap.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Procedural
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-procedural");
        string shapeOutput = Path.Combine(root, "shape.png");

        try
        {
            object procedural = ExampleHelpers.Attempt(
                "Procedural.generate",
                () =>
                {
                    tochiRes.osbTK.Client.Libraries.ImageGen.RenderShapes(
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
                        }
                    );
                    return tochiRes.osbTK.Client.Libraries.Procedural.Generate(
                        new SpriteGenerateOptions
                        {
                            Anchor = [0.5, 0.5],
                            BitmapSize = new Vector2(100, 100),
                            Context = ExampleHelpers.CameraContext(),
                            Projection = new SpriteProjectionInput(
                                new SpriteProjectionInputOneOf2(
                                    mode: SpriteProjectionInputOneOf2.ModeEnum.Grid,
                                    slicesX: 2,
                                    slicesY: 2
                                )
                            ),
                            SourcePath = shapeOutput,
                            OutDir = Path.Combine(root, "procedural"),
                        }
                    );
                }
            );

            object proceduralSummary =
                procedural is SpriteManifestResult manifest ? manifest.Cells.Count : procedural;
            ExampleHelpers.Print(new { procedural = proceduralSummary });
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
