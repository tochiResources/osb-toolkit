// 2D and 3D camera value clients: creation, sampling and projections.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Camera2dRuntime = tochiRes.osbTK.Client.Libraries.Camera2d;
using Camera3dRuntime = tochiRes.osbTK.Client.Libraries.Camera3d;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Cameras
{
    public static void Main()
    {
        Camera2d camera2dValue = Camera2dRuntime.Create();
        Camera2d camera2dInput = new(
            position: new Channel2d([new ChannelKeyframe(time: 0, value: [0, 0])]),
            zoom: new Channel2d([new ChannelKeyframe(time: 0, value: [1, 1])]),
            rotation: new Channel2d([new ChannelKeyframe(time: 0, value: [0])]),
            anchor: new Channel2d([new ChannelKeyframe(time: 0, value: [0, 0])])
        );
        Camera2dState camera2dState = Camera2dRuntime.StateAt(camera2dInput, 0);

        Camera3d camera3dValue = Camera3dRuntime.Create();
        camera3dValue.Position = [new Keyframe3(time: 0, value: [0, 0, 5])];
        camera3dValue.NearClip = [new Keyframe1(time: 0, value: 1)];
        camera3dValue.FarClip = [new Keyframe1(time: 0, value: 10)];
        Camera3dState camera3dState = Camera3dRuntime.StateAt(camera3dValue, 0);
        Vector4 screen = Camera3dRuntime.ToScreenSpace(
            new Camera3dToScreenSpaceOptions
            {
                Camera = camera3dState,
                Point = new Vector3(0, 0, 0),
                Transform = camera3dState.ViewProjection,
            }
        );
        double linearZ = Camera3dRuntime.LinearizeZ(camera3dState, 0.5);
        double cameraOpacity = Camera3dRuntime.OpacityAt(camera3dState, 5);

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
