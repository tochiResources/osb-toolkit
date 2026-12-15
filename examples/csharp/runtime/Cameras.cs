// 2D and 3D camera value clients: creation, sampling and projections.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Client.Runtime;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class Cameras
{
    public static void Main()
    {
        Camera2dInput camera2dValue = Camera2d.Create();
        Camera2dInput camera2dInput = new(
            position: new Channel2d([new Keyframe2d(time: 0, value: [0, 0])]),
            zoom: new Channel2d([new Keyframe2d(time: 0, value: [1, 1])]),
            rotation: new Channel2d([new Keyframe2d(time: 0, value: [0])]),
            anchor: new Channel2d([new Keyframe2d(time: 0, value: [0, 0])])
        );
        Camera2dState camera2dState = Camera2d.StateAt(camera2dInput, 0);

        Camera3dInput camera3dValue = Camera3d.Create();
        camera3dValue.Position = [new Keyframe3(time: 0, value: [0, 0, 5])];
        camera3dValue.NearClip = [new Keyframe1(time: 0, value: 1)];
        camera3dValue.FarClip = [new Keyframe1(time: 0, value: 10)];
        Camera3dState camera3dState = Camera3d.StateAt(camera3dValue, 0);
        Vector4 screen = Camera3d.ToScreenSpace(
            new Camera3dToScreenSpaceOptions
            {
                Camera = camera3dState,
                Point = new Vector3(0, 0, 0),
                Transform = camera3dState.ViewProjection,
            }
        );
        double linearZ = Camera3d.LinearizeZ(camera3dState, 0.5);
        double cameraOpacity = Camera3d.OpacityAt(camera3dState, 5);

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
