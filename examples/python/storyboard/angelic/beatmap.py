"""Showcase mapset fixture location for the Angelic Layer pipeline."""

from __future__ import annotations

from pathlib import Path

MAPSET_DIRECTORY = (
    Path(__file__).resolve().parents[4] / "fixtures" / "storyboards" / "2301567"
)
