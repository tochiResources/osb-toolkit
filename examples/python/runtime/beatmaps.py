"""Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.

Run from the repository root:
    python examples/python/runtime/beatmaps.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from shared.helpers import OSU, attempt, create_temp_root, remove_tree, write_text

from osbtk import Runtime, STATELESS, StoryboardOptions, create_storyboard
from osbtk.api.beatmap_api import BeatmapAPI
from osbtk.api.control_point_api import ControlPointAPI
from osbtk.client import Beatmap as BeatmapClient, ControlPoint as ControlPointClient
from osbtk.client.options import (
    BeatmapNameOptions,
    BeatmapTimeOptions,
    BeatmapValueOptions,
    ControlPointValueOptions,
    DifficultyRangeOptions,
    PathOptions,
    TextOptions,
    TimeOptions,
    TimingTickOptions,
    TimingTickSpanOptions,
)


def main() -> None:
    root = create_temp_root("runtime-beatmaps")
    osu_path = root / "map.osu"
    write_text(osu_path, OSU)

    def author(runtime: Runtime) -> None:
        generator = runtime.generator
        loaded = generator.load_beatmap(TextOptions(text=OSU))
        loaded_file = attempt(
            "Generator.loadBeatmapFile",
            lambda: generator.load_beatmap_file(PathOptions(path=str(osu_path))),
        )
        beatmap_count = generator.beatmap_count()
        beatmaps = generator.beatmaps()
        selected = generator.select_beatmap(BeatmapNameOptions(name="Normal"))
        beatmap = generator.get_beatmap(BeatmapNameOptions(name="Normal"))
        active_beatmap = generator.beatmap()
        hit_objects = generator.hit_objects()
        control_points = generator.control_points()
        timing_points = generator.timing_points()
        timing_ticks = generator.timing_ticks(
            TimingTickSpanOptions(startTime=0, endTime=2000, snapDivisor=4)
        )
        timing_point_at = generator.timing_point_at(TimeOptions(time=1000))
        control_point_at = generator.control_point_at(TimeOptions(time=1000))

        beatmap_client = BeatmapClient(BeatmapAPI(STATELESS))
        beatmap_info = beatmap_client.info(BeatmapValueOptions(beatmap=beatmap))
        beatmap_difficulty = beatmap_client.difficulty_range(
            DifficultyRangeOptions(difficulty=5, max=10, mid=6, min=4)
        )
        bpm_at = beatmap_client.bpm_at(
            BeatmapTimeOptions(beatmap=beatmap, time=1000)
        )
        beat_duration_at = beatmap_client.beat_duration_at(
            BeatmapTimeOptions(beatmap=beatmap, time=1000)
        )
        beatmap_control_point = beatmap_client.control_point_at(
            BeatmapTimeOptions(beatmap=beatmap, time=1000)
        )
        beatmap_control_points = beatmap_client.control_points(
            BeatmapValueOptions(beatmap=beatmap)
        )
        beatmap_timing_point = beatmap_client.timing_point_at(
            BeatmapTimeOptions(beatmap=beatmap, time=1000)
        )
        beatmap_timing_points = beatmap_client.timing_points(
            BeatmapValueOptions(beatmap=beatmap)
        )
        beatmap_hit_objects = beatmap_client.hit_objects(
            BeatmapValueOptions(beatmap=beatmap)
        )
        beatmap_hit_object_count = beatmap_client.hit_object_count(
            BeatmapValueOptions(beatmap=beatmap)
        )
        beatmap_ticks = beatmap_client.timing_ticks(
            TimingTickOptions(
                beatmap=beatmap,
                startTime=0,
                endTime=1000,
                snapDivisor=4,
            )
        )

        control_point_client = ControlPointClient(ControlPointAPI(STATELESS))
        control_point = beatmap.timing_points[0]
        cp_bpm = control_point_client.bpm(
            ControlPointValueOptions(controlPoint=control_point)
        )
        cp_inherited = control_point_client.is_inherited(
            ControlPointValueOptions(controlPoint=control_point)
        )

        print(
            {
                "loaded": loaded.hit_objects,
                "loadedFile": (
                    loaded_file["unavailable"]
                    if isinstance(loaded_file, dict)
                    else loaded_file.hit_objects
                ),
                "beatmapCount": beatmap_count,
                "beatmaps": beatmaps.count,
                "selected": selected,
                "title": beatmap_info.title,
                "active": active_beatmap.version,
                "hitObjects": len(hit_objects.hit_objects),
                "controlPoints": len(control_points.control_points),
                "timingPoints": len(timing_points.timing_points),
                "timingTicks": len(timing_ticks.ticks),
                "timingPointAt": timing_point_at.time,
                "controlPointAt": control_point_at.time,
                "difficulty": beatmap_difficulty,
                "bpmAt": bpm_at,
                "beatDurationAt": beat_duration_at,
                "cp": (
                    beatmap_control_point.control_point.time
                    if beatmap_control_point.control_point is not None
                    else None
                ),
                "cpCount": len(beatmap_control_points.control_points),
                "timingPoint": beatmap_timing_point.time,
                "timingPointCount": len(beatmap_timing_points.timing_points),
                "beatmapHitObjects": len(beatmap_hit_objects.hit_objects),
                "hitObjectCount": beatmap_hit_object_count,
                "ticks": len(beatmap_ticks.ticks),
                "cpBpm": cp_bpm,
                "cpInherited": cp_inherited,
            }
        )

    try:
        create_storyboard(
            StoryboardOptions(width=640, height=480), author
        )
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
