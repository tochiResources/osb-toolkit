// Core concepts: version, easing, origin vectors, bounds and typed math.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Core
{
    public static void Main()
    {
        string version = tochiRes.osbTK.Client.Core.Engine.Version();

        // Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
        double eased = tochiRes.osbTK.Client.Core.Easing.ApplyEasing(OsbEasing.InQuad, 0.5);

        double customEased = tochiRes.osbTK.Client.Core.Easing.EasingValue(
            new EasingValueOptions
            {
                T = 0.5,
                Easing = new CubicBezierEasing { X1 = 0.42, Y1 = 0, X2 = 0.58, Y2 = 1 },
            }
        );

        // Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is
        // on screen.
        Vector2 originVector = tochiRes.osbTK.Client.Core.Origin.GetOriginVector(
            OsbOrigin.Centre,
            100,
            100
        );

        bool inBounds = tochiRes.osbTK.Client.Core.Origin.InScreenBounds(
            new Vector2(50, 50),
            new Vector2(427, 240),
            0,
            new Vector2(100, 100)
        );

        var math = new
        {
            Clamp = tochiRes.osbTK.Client.Core.Math.Clamp(5, 0, 1),
            Lerp = tochiRes.osbTK.Client.Core.Math.Lerp(0, 10, 0.25),
            Vec2Add = Vector2.Add(new Vector2(1, 2), new Vector2(3, 4)),
            Vec2Dot = new Vector2(3, 4).Dot(new Vector2(1, 2)),
            Vec2Length = new Vector2(3, 4).Length,
            MatrixIdentity = Matrix4.Identity,
            ColorLerp = Color4.Red.Lerp(Color4.Blue, 0.5),
            Pi = tochiRes.osbTK.Client.Core.Math.PI,
        };

        ExampleHelpers.Print(
            new { version, eased, customEased, originVector, inBounds, math }
        );
    }
}
