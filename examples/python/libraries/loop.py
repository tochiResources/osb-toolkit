"""Loop library: detecting periodic signals in sampled values.

Run from the repository root:
    python examples/python/libraries/loop.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import STATELESS

from osbtk.api.loop_api import LoopAPI
from osbtk.client import Loop
from osbtk.client.options import LoopDetectOptions
from osbtk.models import LoopSampleInput


def main() -> None:
    loop = Loop(LoopAPI(STATELESS))
    result = loop.detect(
        LoopDetectOptions(
            samples=[
                LoopSampleInput(time=0, value=0),
                LoopSampleInput(time=10, value=0.5),
                LoopSampleInput(time=20, value=0),
                LoopSampleInput(time=30, value=0.5),
                LoopSampleInput(time=40, value=0),
            ],
            minPeriod=10,
            maxPeriod=40,
            tolerance=0.01,
        )
    )

    print(result.detection)


if __name__ == "__main__":
    main()
