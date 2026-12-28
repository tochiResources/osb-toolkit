// 2D and 3D camera value clients: creation, sampling and projections.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Camera2dRuntime = tochiRes.osbTK.Client.Runtime.Camera2d;
using Camera3dRuntime = tochiRes.osbTK.Client.Runtime.Camera3d;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;

using OsbExamples;

namespace OsbExamples.Runtime;

public static class Cameras
{
    public static void Main()
    {
        using Generator generator = new();

        // A 2D camera: its state (position, zoom, rotation) at a time.
        Camera2dRuntime camera2dValue = generator.CreateCamera2d();

        Camera2d camera2dInput = new(
            position: new Channel2d([new ChannelKeyframe(time: 0, value: [0, 0])]),
            zoom: new Channel2d([new ChannelKeyframe(time: 0, value: [1, 1])]),
            rotation: new Channel2d([new ChannelKeyframe(time: 0, value: [0])]),
            anchor: new Channel2d([new ChannelKeyframe(time: 0, value: [0, 0])])
        );

        Camera2dState camera2dState;
        using (Camera2dRuntime camera2dClient = new(camera2dInput))
        {
            camera2dState = camera2dClient.StateAt(0);
        }

        // A 3D camera projects world points to the screen and reports depth and fade at a time.
        Camera3dRuntime camera3dValue = generator.CreateCamera3d();
        Camera3dState camera3dState = camera3dValue.StateAt(0);

        Vector4 screen = camera3dValue.ToScreenSpace(
            camera3dState,
            camera3dState.ViewProjection,
            new Vector3(0, 0, 0)
        );

        double linearZ = camera3dValue.LinearizeZ(camera3dState, 0.5);
        double cameraOpacity = camera3dValue.OpacityAt(0);

        ExampleHelpers.Print(
            new
            {
                camera2d = new { created = camera2dValue is not null, state = camera2dState },
                camera3d = new
                {
                    created = camera3dValue is not null,
                    screen,
                    linearZ,
                    cameraOpacity,
                },
            }
        );
    }
}
