"""Generator and generator transaction rollback/commit behavior.

Run from the repository root:
    python examples/python/runtime/transactions.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

import helpers  # noqa: F401  (adds packages/python to sys.path)

from osbtk import Generator, StoryboardOptions, create_storyboard
from osbtk.client.options import CreateSpriteOptions
from osbtk.models import OsbOrigin


def main() -> None:
    def run_example(sb: Generator) -> None:
        foreground = sb.get_layer("Foreground")

        # Changes made inside a transaction are dropped by `rollbackTransaction`...
        sb.begin_transaction()

        foreground.create_sprite(
            CreateSpriteOptions(path="sb/temporary.png", origin=OsbOrigin.CENTRE)
        )

        rolled_back = sb.rollback_transaction()

        sb.begin_transaction()

        # ...and kept by `commitTransaction`.
        foreground.create_sprite(
            CreateSpriteOptions(path="sb/committed.png", origin=OsbOrigin.CENTRE)
        )

        committed = sb.commit_transaction()

        sb.begin_transaction()
        generator_rolled_back = sb.rollback_transaction()
        sb.begin_transaction()
        generator_committed = sb.commit_transaction()

        print(
            {
                "rolledBack": rolled_back,
                "committed": committed,
                "generatorRolledBack": generator_rolled_back,
                "generatorCommitted": generator_committed,
            }
        )

    create_storyboard(StoryboardOptions(width=640, height=480), run_example)


if __name__ == "__main__":
    main()
