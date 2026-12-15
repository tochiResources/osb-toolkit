"""2D and 3D camera value clients: creation, sampling and projections.

Run from the repository root:
    python examples/python/runtime/cameras.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import attempt

from osbtk import STATELESS
from osbtk.api.camera2d_api import Camera2dAPI
from osbtk.api.camera3d_api import Camera3dAPI
from osbtk.client import Camera2d, Camera3d
from osbtk.client.options import (
    Camera2dStateOptions,
    Camera3dLinearizeZOptions,
    Camera3dOpacityAtOptions,
    Camera3dStateOptions,
    Camera3dToScreenSpaceOptions,
)
from osbtk.models import Camera2dInput, Vector3


def main() -> None:
    camera2d = Camera2d(Camera2dAPI(STATELESS))
    camera2d_value = camera2d.create()
    camera2d_state = camera2d.state_at(
        Camera2dStateOptions(
            camera=Camera2dInput(
                position={"keys": [{"time": 0, "value": [0, 0]}]},
                zoom={"keys": [{"time": 0, "value": [1, 1]}]},
                rotation={"keys": [{"time": 0, "value": [0]}]},
                anchor={"keys": [{"time": 0, "value": [0, 0]}]},
            ),
            time=0,
        )
    )

    camera3d = Camera3d(Camera3dAPI(STATELESS))
    camera3d_value = camera3d.create()
    camera3d_state = camera3d.state_at(
        Camera3dStateOptions(camera=camera3d_value, time=0)
    )
    screen = attempt(
        "Camera3d.toScreenSpace",
        lambda: camera3d.to_screen_space(
            Camera3dToScreenSpaceOptions(
                camera=camera3d_state,
                point=Vector3(x=0, y=0, z=0),
                transform=camera3d_state.view_projection,
            )
        ),
    )
    linear_z = camera3d.linearize_z(
        Camera3dLinearizeZOptions(camera=camera3d_state, z=0.5)
    )
    camera_opacity = camera3d.opacity_at(
        Camera3dOpacityAtOptions(camera=camera3d_state, distance=5)
    )

    print(
        {
            "camera2d": {
                "created": camera2d_value is not None,
                "state": camera2d_state,
            },
            "camera3d": {
                "created": camera3d_value is not None,
                "screen": screen,
                "linearZ": linear_z,
                "cameraOpacity": camera_opacity,
            },
        }
    )


if __name__ == "__main__":
    main()
