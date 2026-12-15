// Orientation library: resolving sprite orientation against a 3D camera context.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Orientation
{
    public static void Main()
    {
        ResolvedSpriteOutput orientation = tochiRes.osbTK.Client.Libraries.Orientation.Resolve(
            new OrientationResolveOptions
            {
                Orientation = new SpriteOrientationInput(
                    new SpriteOrientationInputOneOf(
                        axis: LegacyAxisInput.UnitX,
                        mode: SpriteOrientationInputOneOf.ModeEnum.Legacy
                    )
                ),
                Context = ExampleHelpers.CameraContext(),
            }
        );

        ExampleHelpers.Print(orientation);
    }
}
