// Subdivision library: tessellating a quad sprite against a projected grid.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Subdivision
{
    public static void Main()
    {
        SpriteProjection projection = new(
            new SpriteProjectionGrid(
                mode: SpriteProjectionGrid.ModeEnum.Grid,
                slicesX: 2,
                slicesY: 2
            )
        );

        // Split a sprite into a grid of smaller sprites, so each piece can be projected on its own
        // (for 3D or warps).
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
