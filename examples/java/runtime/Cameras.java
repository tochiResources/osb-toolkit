package runtime;

import java.util.List;

import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Camera2d;
import moe.tochi.osbtk.model.Camera2dState;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ChannelKeyframe;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import examples.Examples;

/** 2D and 3D camera value clients: creation, sampling and projections. */
public final class Cameras {
    private Cameras() {}

    public static void main(String[] args) throws Exception {
        try (Generator generator = new Generator()) {
            // A 2D camera: its state (position, zoom, rotation) at a time.
            moe.tochi.osbtk.client.runtime.Camera2d camera2dValue =
                    generator.createCamera2d();

            Camera2d cameraInput =
                    new Camera2d()
                            .position(
                                    new Channel2d()
                                            .keys(
                                                    List.of(
                                                            new ChannelKeyframe()
                                                                    .time(0.0)
                                                                    .value(List.of(0.0, 0.0)))))
                            .zoom(
                                    new Channel2d()
                                            .keys(
                                                    List.of(
                                                            new ChannelKeyframe()
                                                                    .time(0.0)
                                                                    .value(List.of(1.0, 1.0)))))
                            .rotation(
                                    new Channel2d()
                                            .keys(
                                                    List.of(
                                                            new ChannelKeyframe()
                                                                    .time(0.0)
                                                                    .value(List.of(0.0)))))
                            .anchor(
                                    new Channel2d()
                                            .keys(
                                                    List.of(
                                                            new ChannelKeyframe()
                                                                    .time(0.0)
                                                                    .value(List.of(0.0, 0.0)))));

            Camera2dState camera2dState;

            try (moe.tochi.osbtk.client.runtime.Camera2d cameraClient =
                    new moe.tochi.osbtk.client.runtime.Camera2d(cameraInput)) {
                camera2dState = cameraClient.stateAt(0.0);
            }

            // A 3D camera projects world points to the screen and reports depth and fade at a time.
            moe.tochi.osbtk.client.runtime.Camera3d camera3dValue =
                    generator.createCamera3d();

            Camera3dState camera3dState = camera3dValue.stateAt(0.0);

            Vector4 screen =
                    camera3dValue.toScreenSpace(
                            camera3dState,
                            camera3dState.getViewProjection(),
                            new Vector3().x(0.0).y(0.0).z(0.0));

            double linearZ = camera3dValue.linearizeZ(camera3dState, 0.5);
            double cameraOpacity = camera3dValue.opacityAt(0.0);

            System.out.println(
                    Examples.map(
                            "camera2d",
                                    Examples.map(
                                            "created", camera2dValue.value() instanceof Camera2d,
                                            "state", camera2dState),

                            "camera3d",
                                    Examples.map(
                                            "created", camera3dValue.value() instanceof Camera3d,
                                            "screen", screen,
                                            "linearZ", linearZ,
                                            "cameraOpacity", cameraOpacity)));
        }
    }
}
