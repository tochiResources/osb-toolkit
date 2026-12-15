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
import shared.Examples;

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
            var media =
                    new moe.tochi.osbtk.client.libraries.Media(
                            new MediaAPI(Examples.statelessClient()));
            var imageGen =
                    new moe.tochi.osbtk.client.libraries.ImageGen(
                            new ImageGenAPI(Examples.statelessClient()));

            Object rendered =
                    Examples.attempt(
                            "ImageGen.renderShapes",
                            () ->
                                    imageGen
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
            Object info =
                    Examples.attempt(
                            "Media.info",
                            () -> media.info(shapeOutput.toString()).getFormat());
            Object frames =
                    Examples.attempt(
                            "Media.extractFrames",
                            () -> {
                                Files.createDirectories(framesDir);
                                return media.extractFrames(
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
                                    media.encodeVideo(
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
                                media.extractAudio(clipPath.toString(), audioPath.toString());
                                return Examples.map("status", "ok");
                            });
            if (!(audio instanceof java.util.Map)) {
                audio = "unavailable (Media.extractAudio)";
            }
            Object storyboard =
                    Examples.attempt(
                            "Media.exportStoryboard",
                            () ->
                                    media.exportStoryboard(
                                                    StoryboardVideoOptions.builder()
                                                            .text(Examples.OSB)
                                                            .resourceDir(root.toString())
                                                            .output(
                                                                    root.resolve("storyboard.mp4")
                                                                            .toString())
                                                            .width(320)
                                                            .height(180)
                                                            .end(0.1)
                                                            .fps(2.0)
                                                            .build())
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
