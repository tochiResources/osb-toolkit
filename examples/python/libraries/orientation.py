"""Orientation library: resolving sprite orientation against a 3D camera context.

Run from the repository root:
    python examples/python/libraries/orientation.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

# Resolve the camera's orientation (where it looks and which way is up) from its context.
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import CAMERA_CONTEXT, STATELESS

from osbtk.api import OrientationAPI
from osbtk.client import Orientation
from osbtk.client.options import OrientationResolveOptions
from osbtk.models import SpriteOrientation


def main() -> None:
    orientation_input = SpriteOrientation.from_json(json.dumps({"mode": "legacy", "axis": "unitX"}))
    orientation = Orientation

    resolved = orientation.resolve(
        OrientationResolveOptions(
            orientation=orientation_input,
            context=CAMERA_CONTEXT,
        )
    )

    print(resolved)


if __name__ == "__main__":
    main()
