"""Runtime and generator transaction rollback/commit behavior.

Run from the repository root:
    python examples/python/runtime/transactions.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import runtime_layer

from osbtk import Runtime, StoryboardOptions, create_storyboard
from osbtk.client.options import CreateSpriteOptions
from osbtk.models import OsbOrigin


def main() -> None:

    def author(runtime: Runtime) -> None:
        foreground = runtime_layer(runtime, "Foreground")

        runtime.begin_transaction()
        foreground.create_sprite(
            CreateSpriteOptions(path="sb/temporary.png", origin=OsbOrigin.CENTRE)
        )
        rolled_back = runtime.rollback_transaction()

        runtime.begin_transaction()
        foreground.create_sprite(
            CreateSpriteOptions(path="sb/committed.png", origin=OsbOrigin.CENTRE)
        )
        committed = runtime.commit_transaction()

        runtime.generator.begin_transaction()
        generator_rolled_back = runtime.generator.rollback_transaction()
        runtime.generator.begin_transaction()
        generator_committed = runtime.generator.commit_transaction()

        print(
            {
                "rolledBack": rolled_back,
                "committed": committed,
                "generatorRolledBack": generator_rolled_back,
                "generatorCommitted": generator_committed,
            }
        )

    create_storyboard(StoryboardOptions(width=640, height=480), author)


if __name__ == "__main__":
    main()
