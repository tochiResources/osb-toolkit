// Core concepts: version, easing, origin vectors, bounds and raw math.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using EasingValue = tochiRes.osbTK.Model.Easing;

namespace OsbExamples.Libraries;

public static class Core
{
    public static void Main()
    {
        string version = osb.Version;
        double eased = tochiRes.osbTK.Client.Core.Core.ApplyEasing(EasingValue.InQuad, 0.5);
        double customEased = tochiRes.osbTK.Client.Core.Core.EasingValue(
            new EasingValueOptions
            {
                T = 0.5,
                CubicBezier = new CubicBezierEasing { X1 = 0.42, Y1 = 0, X2 = 0.58, Y2 = 1 },
            }
        );
        Vector2 originVector = tochiRes.osbTK.Client.Core.Core.GetOriginVector(
            new GetOriginVectorOptions
            {
                Origin = OsbOrigin.Centre,
                Width = 100,
                Height = 100,
            }
        );
        bool inBounds = tochiRes.osbTK.Client.Core.Core.InScreenBounds(
            new InScreenBoundsOptions
            {
                Position = new Vector2(427, 240),
                Size = new Vector2(100, 100),
                Rotation = 0,
                Origin = originVector,
            }
        );
        MathResult math = tochiRes.osbTK.Client.Core.Core.Math(
            new MathOptions
            {
                Name = "vec2.add",
                Args = [new Vector2(1, 2), new Vector2(3, 4)],
            }
        );

        ExampleHelpers.Print(
            new { version, eased, customEased, originVector, inBounds, math }
        );
    }
}
