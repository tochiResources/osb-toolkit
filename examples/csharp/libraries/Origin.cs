// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Origin
{
    public static void Main()
    {
        var results = new
        {
            call = ExampleHelpers.Attempt(
                "Origin.call",
                () =>
                    osb.Origin.Call(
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
            getOriginVector = osb.Origin.GetOriginVector(
                new OriginGetOriginVectorOptions
                {
                    Origin = OsbOrigin.Centre,
                    Width = 100,
                    Height = 100,
                }
            ),
            inScreenBounds = osb.Origin.InScreenBounds(
                new OriginInScreenBoundsOptions
                {
                    Position = new Vector2(427, 240),
                    Size = new Vector2(100, 100),
                    Rotation = 0,
                    Origin = new Vector2(50, 50),
                }
            ),
            resolveAnchor = osb.Origin.ResolveAnchor(
                new OriginResolveAnchorOptions
                {
                    Origin = OsbOrigin.Centre,
                    Anchor = new Vector2(10, -5),
                    Width = 100,
                    Height = 100,
                }
            ),
            resolveAnchor3d = osb.Origin.ResolveAnchor3d(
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
