// Subdivision library: tessellating a quad sprite against a projected grid.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Subdivision
{
    public static void Main()
    {
        SpriteProjectionInput projection = new(
            new SpriteProjectionInputOneOf2(
                mode: SpriteProjectionInputOneOf2.ModeEnum.Grid,
                slicesX: 2,
                slicesY: 2
            )
        );
        object subdivided = ExampleHelpers.Attempt(
            "Subdivision.sprite",
            () =>
                tochiRes.osbTK.Client.Libraries.Subdivision.Sprite(
                    new SubdivisionOptions
                    {
                        Anchor = [0.5, 0.5],
                        BitmapSize = new Vector2(100, 100),
                        Context = ExampleHelpers.CameraContext(),
                        Projection = projection,
                    }
                )
        );

        object subdividedSummary =
            subdivided is SubdivisionResult result ? result.Cells.Count : subdivided;
        ExampleHelpers.Print(new { subdivided = subdividedSummary });
    }
}
