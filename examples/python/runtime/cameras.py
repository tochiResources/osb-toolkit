"""2D and 3D camera value clients: creation, sampling and projections.

Run from the repository root:
    python examples/python/runtime/cameras.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import attempt

from osbtk import Generator
from osbtk.client import Camera2d as Camera2dClient

from osbtk.client.options import (
    Camera2dStateOptions,
    Camera3dLinearizeZOptions,
    Camera3dStateOptions,
    Camera3dTimeOptions,
    Camera3dToScreenSpaceOptions,
)

from osbtk.models import Camera2d, Channel2d, ChannelKeyframe, Vector3


def main() -> None:
    with Generator() as generator:
        # A 2D camera: its state (position, zoom, rotation) at a time.
        camera2d_value = generator.create_camera2d()

        camera2d_input = Camera2d(
            position=Channel2d(keys=[ChannelKeyframe(time=0, value=[0, 0])]),
            zoom=Channel2d(keys=[ChannelKeyframe(time=0, value=[1, 1])]),
            rotation=Channel2d(keys=[ChannelKeyframe(time=0, value=[0])]),
            anchor=Channel2d(keys=[ChannelKeyframe(time=0, value=[0, 0])]),
        )

        with Camera2dClient(camera2d_input) as camera2d_client:
            camera2d_state = camera2d_client.state_at(Camera2dStateOptions(time=0))

        # A 3D camera projects world points to the screen and reports depth and fade at a time.
        camera3d_value = generator.create_camera3d()
        camera3d_state = camera3d_value.state_at(Camera3dStateOptions(time=0))

        screen = attempt(
            "Camera3d.toScreenSpace",
            lambda: camera3d_value.to_screen_space(
                Camera3dToScreenSpaceOptions(
                    camera=camera3d_state,
                    point=Vector3(x=0, y=0, z=0),
                    transform=camera3d_state.view_projection,
                )
            ),
        )

        linear_z = camera3d_value.linearize_z(
            Camera3dLinearizeZOptions(camera=camera3d_state, z=0.5)
        )

        camera_opacity = camera3d_value.opacity_at(Camera3dTimeOptions(time=0))

    print(
        {
            "camera2d": {
                "created": camera2d_value.value is not None,
                "state": camera2d_state,
            },
            "camera3d": {
                "created": camera3d_value.value is not None,
                "screen": screen,
                "linearZ": linear_z,
                "cameraOpacity": camera_opacity,
            },
        }
    )


if __name__ == "__main__":
    main()
