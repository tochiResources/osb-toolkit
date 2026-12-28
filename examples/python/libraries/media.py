"""Media library: probing, frame extraction, encoding, audio extraction and video export.

Run from the repository root:
    python examples/python/libraries/media.py
"""

from __future__ import annotations

import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parents[1]))

from helpers import (
    OSB,
    attempt,
    create_temp_root,
    remove_tree,
    write_wav,
)

from osbtk import client

from osbtk.client.options import (
    EncodeVideoOptions,
    ExtractAudioOptions,
    ExtractFramesOptions,
    PathOptions,
    RenderShapesOptions,
    StoryboardVideoOptions,
)

from osbtk.models import (
    RgbaColor,
    Shape,
    ShapeKind,
    Vector2,
)


def main() -> None:
    root = create_temp_root("libraries-media")
    shape_output = root / "shape.png"
    wav_path = root / "tone.wav"
    write_wav(wav_path)

    try:

        def run_media() -> dict[str, object]:
            rendered = client.image_gen.render_shapes(
                RenderShapesOptions(
                    width=32,
                    height=32,
                    output=str(shape_output),
                    shapes=[
                        Shape(
                            kind=ShapeKind.RECT,
                            center=Vector2(x=16, y=16),
                            size=Vector2(x=16, y=16),
                            fill=RgbaColor(r=255, g=80, b=40, a=255),
                        )
                    ],
                )
            )

            texture_path = root / "sb" / "dot.png"
            texture_path.parent.mkdir(parents=True, exist_ok=True)
            texture_path.write_bytes(shape_output.read_bytes())

            # Media helpers use ffmpeg: file info, frame extraction, encoding frames to video and
            # extracting audio.
            info = client.media.info(PathOptions(path=str(shape_output)))
            frames_dir = root / "frames"
            frames_dir.mkdir(parents=True, exist_ok=True)

            frames = client.media.extract_frames(
                ExtractFramesOptions(
                    input=str(shape_output),
                    outputDir=str(frames_dir),
                )
            )

            clip_path = root / "clip.mp4"

            clip = client.media.encode_video(
                EncodeVideoOptions(
                    inputPattern=str(frames_dir / "frame_%04d.png"),
                    output=str(clip_path),
                    fps=2,
                )
            )

            storyboard_path = root / "storyboard.mp4"
            # Export an audio-bearing storyboard video so extract_audio has a
            # stream to probe.
            storyboard = client.media.export_storyboard(
                StoryboardVideoOptions(
                    text=OSB,
                    resourceDir=str(root),
                    output=str(storyboard_path),
                    width=320,
                    height=180,
                    end=0.1,
                    fps=10,
                    audioPath=str(wav_path),
                )
            )

            client.media.extract_audio(
                ExtractAudioOptions(
                    input=str(storyboard_path),
                    output=str(root / "extracted.wav"),
                )
            )

            return {
                "rendered": rendered.width,
                "info": info.format,
                "frames": frames.count,
                "clip": clip.duration,
                "audio": "ok",
                "storyboard": storyboard.duration,
            }

        results = attempt("Media", run_media)
        print(results)
    finally:
        remove_tree(root)


if __name__ == "__main__":
    main()
