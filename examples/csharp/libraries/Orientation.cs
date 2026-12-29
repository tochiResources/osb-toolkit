// Orientation library: resolving sprite orientation against a 3D camera context.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Orientation
{
    public static void Main()
    {
        // Resolve the camera's orientation (where it looks and which way is up) from its context.
        ResolvedSpriteOutput orientation = tochiRes.osbTK.Client.Libraries.Orientation.Resolve(
            new OrientationResolveOptions
            {
                Orientation = new SpriteOrientation(
                    new SpriteOrientationLegacy(
                        axis: LegacyAxis.UnitX,
                        mode: SpriteOrientationLegacy.ModeEnum.Legacy
                    )
                ),

                Context = ExampleHelpers.CameraContext(),
            }
        );

        ExampleHelpers.Print(orientation);
    }
}
