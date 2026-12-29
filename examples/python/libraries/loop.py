"""Loop library: detecting periodic signals in sampled values.

Run from the repository root:
    python examples/python/libraries/loop.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import STATELESS

from osbtk.api import LoopAPI
from osbtk.client import Loop
from osbtk.client.options import LoopDetectOptions
from osbtk.models import LoopSample


def main() -> None:
    loop = Loop

    # Look for a repeating pattern in sampled values: the shortest period between min and max that
    # repeats within the tolerance, so the commands can become a loop.
    result = loop.detect(
        LoopDetectOptions(
            samples=[
                LoopSample(time=0, value=0),
                LoopSample(time=10, value=0.5),
                LoopSample(time=20, value=0),
                LoopSample(time=30, value=0.5),
                LoopSample(time=40, value=0),
            ],
            minPeriod=10,
            maxPeriod=40,
            tolerance=0.01,
        )
    )

    print(result.detection)


if __name__ == "__main__":
    main()
