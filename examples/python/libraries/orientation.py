"""Orientation library: resolving sprite orientation against a 3D camera context.

Run from the repository root:
    python examples/python/libraries/orientation.py
"""

from __future__ import annotations

import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import CAMERA_CONTEXT, STATELESS

from osbtk.api.orientation_api import OrientationAPI
from osbtk.client import Orientation
from osbtk.client.options import OrientationResolveOptions
from osbtk.models import SpriteOrientationInput


def main() -> None:
    orientation_input = SpriteOrientationInput.from_json(
        json.dumps({"mode": "legacy", "axis": "unitX"})
    )
    orientation = Orientation(OrientationAPI(STATELESS))
    resolved = orientation.resolve(
        OrientationResolveOptions(
            orientation=orientation_input,
            context=CAMERA_CONTEXT,
        )
    )

    print(resolved)


if __name__ == "__main__":
    main()
