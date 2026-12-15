package runtime;

import java.util.List;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.api.Camera2dAPI;
import moe.tochi.osbtk.api.Camera3dAPI;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Keyframe2d;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import shared.Examples;

/** 2D and 3D camera value clients: creation, sampling and projections. */
public final class Cameras {
    private Cameras() {}

    public static void main(String[] args) throws Exception {
        ApiClient client = Examples.statelessClient();


        Camera2dInput camera2dValue = moe.tochi.osbtk.client.runtime.Camera2d.create();
        Camera2dInput cameraInput =
                new Camera2dInput()
                        .position(
                                new Channel2d()
                                        .keys(
                                                List.of(
                                                        new Keyframe2d()
                                                                .time(0.0)
                                                                .value(List.of(0.0, 0.0)))))
                        .zoom(
                                new Channel2d()
                                        .keys(
                                                List.of(
                                                        new Keyframe2d()
                                                                .time(0.0)
                                                                .value(List.of(1.0, 1.0)))))
                        .rotation(
                                new Channel2d()
                                        .keys(
                                                List.of(
                                                        new Keyframe2d()
                                                                .time(0.0)
                                                                .value(List.of(0.0)))))
                        .anchor(
                                new Channel2d()
                                        .keys(
                                                List.of(
                                                        new Keyframe2d()
                                                                .time(0.0)
                                                                .value(List.of(0.0, 0.0)))));
        Camera2dState camera2dState = moe.tochi.osbtk.client.runtime.Camera2d.stateAt(cameraInput, 0.0);


        Camera3dInput camera3dValue = moe.tochi.osbtk.client.runtime.Camera3d.create();
        Camera3dState camera3dState = moe.tochi.osbtk.client.runtime.Camera3d.stateAt(camera3dValue, 0.0);
        Vector4 screen =
                moe.tochi.osbtk.client.runtime.Camera3d.toScreenSpace(
                        camera3dState,
                        new Vector3().x(0.0).y(0.0).z(0.0),
                        camera3dState.getViewProjection());
        double linearZ = moe.tochi.osbtk.client.runtime.Camera3d.linearizeZ(camera3dState, 0.5);
        double cameraOpacity = moe.tochi.osbtk.client.runtime.Camera3d.opacityAt(camera3dState, 5.0);

        System.out.println(
                Examples.map(
                        "camera2d",
                                Examples.map(
                                        "created", camera2dValue != null,
                                        "state", camera2dState),
                        "camera3d",
                                Examples.map(
                                        "created", camera3dValue != null,
                                        "screen", screen,
                                        "linearZ", linearZ,
                                        "cameraOpacity", cameraOpacity)));
    }
}
