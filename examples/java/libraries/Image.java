package libraries;

import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.api.ImageAPI;
import moe.tochi.osbtk.api.ImageGenAPI;
import moe.tochi.osbtk.client.AtlasOptions;
import moe.tochi.osbtk.client.ImageProcessOptions;
import moe.tochi.osbtk.client.RenderShapesOptions;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.Vector2;
import shared.Examples;

/** Image and ImageGen libraries: shape rendering, processing, info and atlases. */
public final class Image {
    private Image() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-image");
        try {
            Path shapeOutput = root.resolve("shape.png");
            Path processedPath = root.resolve("processed.png");
            var image =
                    new moe.tochi.osbtk.client.libraries.Image(
                            new ImageAPI(Examples.statelessClient()));
            var imageGen =
                    new moe.tochi.osbtk.client.libraries.ImageGen(
                            new ImageGenAPI(Examples.statelessClient()));

            Object results =
                    Examples.attempt(
                            "Image/ImageGen",
                            () -> {
                                ImageInfo rendered =
                                        imageGen.renderShapes(
                                                RenderShapesOptions.builder()
                                                        .width(32)
                                                        .height(32)
                                                        .output(shapeOutput.toString())
                                                        .shapes(
                                                                List.of(
                                                                        new Shape()
                                                                                .kind(ShapeKind.RECT)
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
                                                        .background(
                                                                new RgbaColor()
                                                                        .r(0)
                                                                        .g(0)
                                                                        .b(0)
                                                                        .a(0))
                                                        .supersample(2)
                                                        .build());
                                ImageInfo processed =
                                        image.process(
                                                ImageProcessOptions.builder()
                                                        .path(shapeOutput.toString())
                                                        .output(processedPath.toString())
                                                        .options(
                                                                new ImageOptions()
                                                                        .grayscale(true))
                                                        .build());
                                ImageInfo info = image.info(processedPath.toString());
                                var atlas =
                                        imageGen.packAtlas(
                                                AtlasOptions.builder()
                                                        .maxWidth(64)
                                                        .output(
                                                                root.resolve("atlas.png")
                                                                        .toString())
                                                        .paths(
                                                                List.of(
                                                                        shapeOutput.toString(),
                                                                        processedPath
                                                                                .toString()))
                                                        .padding(1)
                                                        .build());
                                return Examples.map(
                                        "rendered", rendered.getWidth(),
                                        "processed", processed.getFormat(),
                                        "info", info.getWidth(),
                                        "atlas",
                                                Examples.map(
                                                        "width", atlas.getWidth(),
                                                        "height", atlas.getHeight(),
                                                        "frames",
                                                                atlas.getFrames().size()));
                            });

            System.out.println(results);
        } finally {
            Examples.removeDir(root);
        }
    }
}
