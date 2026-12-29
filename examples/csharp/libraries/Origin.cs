// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Origin
{
    public static void Main()
    {
        var results = new
        {
            call = ExampleHelpers.Attempt(
                // Resolve an origin to an anchor point (0 to 1 on each axis), in 2D and 3D.
                "Origin.call",
                () =>
                    tochiRes.osbTK.Client.Core.Origin.Call(
                        "origin.resolveAnchor",
                        new JObject
                        {
                            ["origin"] = "Centre",
                            ["anchorOffset"] = new JObject { ["x"] = 10, ["y"] = -5 },
                            ["width"] = 100,
                            ["height"] = 100,
                        }
                    )
            ),

            // The offset from a sprite's top-left corner to its origin point, for a sprite of the
            // given size.
            getOriginVector = tochiRes.osbTK.Client.Core.Origin.GetOriginVector(
                new OriginGetOriginVectorOptions
                {
                    Origin = OsbOrigin.Centre,
                    Width = 100,
                    Height = 100,
                }
            ),

            // Whether a sprite at a position, size and rotation shows on the widescreen playfield.
            inScreenBounds = tochiRes.osbTK.Client.Core.Origin.InScreenBounds(
                new OriginInScreenBoundsOptions
                {
                    Position = new Vector2(427, 240),
                    Size = new Vector2(100, 100),
                    Rotation = 0,
                    Origin = new Vector2(50, 50),
                }
            ),

            resolveAnchor = tochiRes.osbTK.Client.Core.Origin.ResolveAnchor(
                new OriginResolveAnchorOptions
                {
                    Origin = OsbOrigin.Centre,
                    Anchor = new Vector2(10, -5),
                    Width = 100,
                    Height = 100,
                }
            ),

            resolveAnchor3d = tochiRes.osbTK.Client.Core.Origin.ResolveAnchor3d(
                new OriginResolveAnchor3dOptions
                {
                    Origin = OsbOrigin.Centre,
                    Anchor = new Vector3(10, -5, 42),
                    Width = 100,
                    Height = 100,
                }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
