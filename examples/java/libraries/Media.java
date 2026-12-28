package libraries;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.api.ImageGenAPI;
import moe.tochi.osbtk.api.MediaAPI;
import moe.tochi.osbtk.client.EncodeVideoOptions;
import moe.tochi.osbtk.client.ExtractFramesOptions;
import moe.tochi.osbtk.client.RenderShapesOptions;
import moe.tochi.osbtk.client.StoryboardVideoOptions;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Media library: probing, frame extraction, encoding, audio extraction and video export. */
public final class Media {
    private Media() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-media");

        try {
            Path shapeOutput = root.resolve("shape.png");
            Path framesDir = root.resolve("frames");
            Path clipPath = root.resolve("clip.mp4");
            Path audioPath = root.resolve("extracted.wav");

            Object rendered =
                    Examples.attempt(
                            "ImageGen.renderShapes",
                            () ->
                                    moe.tochi.osbtk.client.libraries.ImageGen
                                            .renderShapes(
                                                    RenderShapesOptions.builder()
                                                            .width(32)
                                                            .height(32)
                                                            .output(shapeOutput.toString())
                                                            .shapes(
                                                                    List.of(
                                                                            new Shape()
                                                                                    .kind(
                                                                                            ShapeKind
                                                                                                    .RECT)
                                                                                    .center(
                                                                                            new Vector2()
                                                                                                    .x(16.0)
                                                                                                    .y(16.0))
                                                                                    .size(
                                                                                            new Vector2()
                                                                                                    .x(16.0)
                                                                                                    .y(16.0))
                                                                                    .fill(
                                                                                            new RgbaColor()
                                                                                                    .r(255)
                                                                                                    .g(80)
                                                                                                    .b(40)
                                                                                                    .a(255))))
                                                            .build())
                                            .getWidth());

            // Media helpers use ffmpeg: file info, frame extraction, encoding frames to video and
            // extracting audio.
            Object info =
                    Examples.attempt(
                            "Media.info",
                            () -> moe.tochi.osbtk.client.libraries.Media.info(shapeOutput.toString()).getFormat());

            Object frames =
                    Examples.attempt(
                            "Media.extractFrames",
                            () -> {
                                Files.createDirectories(framesDir);

                                return moe.tochi.osbtk.client.libraries.Media.extractFrames(
                                                ExtractFramesOptions.builder()
                                                        .input(shapeOutput.toString())
                                                        .outputDir(framesDir.toString())
                                                        .build())
                                        .getCount();
                            });

            Object clip =
                    Examples.attempt(
                            "Media.encodeVideo",
                            () ->
                                    moe.tochi.osbtk.client.libraries.Media.encodeVideo(
                                                    EncodeVideoOptions.builder()
                                                            .inputPattern(
                                                                    framesDir
                                                                            .resolve(
                                                                                    "frame_%04d.png")
                                                                            .toString())
                                                            .output(clipPath.toString())
                                                            .fps(2.0)
                                                            .build())
                                            .getDuration());

            Object audio =
                    Examples.attempt(
                            "Media.extractAudio",
                            () -> {
                                moe.tochi.osbtk.client.libraries.Media.extractAudio(
                                        clipPath.toString(), audioPath.toString());

                                return Examples.map("status", "ok");
                            });

            if (!(audio instanceof java.util.Map)) {
                audio = "unavailable (Media.extractAudio)";
            }

            // Render storyboard text to a video, here only its first 0.1 s at 2 frames per second.
            Object storyboard =
                    Examples.attempt(
                            "Media.exportStoryboardVideo",
                            () ->
                                    moe.tochi.osbtk.client.libraries.Media.exportStoryboardVideo(
                                                    Examples.OSB,
                                                    root.toString(),
                                                    root.resolve("storyboard.mp4").toString(),
                                                    320,
                                                    180,
                                                    StoryboardVideoOptions.builder()
                                                            .end(0.1)
                                                            .fps(2.0))
                                            .getDuration());

            System.out.println(
                    Examples.map(
                            "rendered", rendered,
                            "info", info,
                            "frames", frames,
                            "clip", clip,
                            "audio", audio,
                            "storyboard", storyboard));
        } finally {
            Examples.removeDir(root);
        }
    }
}
