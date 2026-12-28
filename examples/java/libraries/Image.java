package libraries;

import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

import moe.tochi.osbtk.client.RenderShapesOptions;
import moe.tochi.osbtk.client.libraries.ImageGen;
import moe.tochi.osbtk.model.AtlasResult;
import moe.tochi.osbtk.model.ImageColor;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.ImageOptions;
import moe.tochi.osbtk.model.ImagePatternKind;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Image and ImageGen libraries: shapes, effects, processing, info and atlases. */
public final class Image {
    private Image() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-image");

        try {
            String shape = root.resolve("shape.png").toString();
            Function<String, String> out = name -> root.resolve(name + ".png").toString();
            ImageColor black = new ImageColor().r(0).g(0).b(0).a(255);
            ImageColor white = new ImageColor().r(255).g(255).b(255).a(255);

            Object results =
                    Examples.attempt(
                            "Image/ImageGen",
                            () -> {
                                // Draw a shape to a PNG to work on.
                                ImageInfo rendered =
                                        ImageGen.renderShapes(
                                                64,
                                                64,
                                                List.of(
                                                        new Shape()
                                                                .kind(ShapeKind.RECT)
                                                                .center(new Vector2().x(32.0).y(32.0))
                                                                .size(new Vector2().x(32.0).y(32.0))
                                                                .fill(
                                                                        new RgbaColor().r(255).g(80).b(40).a(255))),

                                                shape,
                                                new RgbaColor().r(0).g(0).b(0).a(0),
                                                RenderShapesOptions.builder().supersample(2));

                                // Each effect has its own operation: source, output, then the effect's values.
                                List<ImageInfo> effects =
                                        List.of(
                                                Images.glow(
                                                        shape,
                                                        out.apply("glow"),
                                                        6,
                                                        new ImageColor().r(255).g(200).b(80).a(255)),

                                                Images.dropShadow(
                                                        shape, out.apply("shadow"), 3, 3, 4, black),

                                                Images.outline(
                                                        shape, out.apply("outline"), 2, white),

                                                Images.bevel(
                                                        shape,
                                                        out.apply("bevel"),
                                                        160,
                                                        white,
                                                        black),

                                                Images.gradientMap(
                                                        shape, out.apply("mapped"), black, white),

                                                Images.pattern(
                                                        shape,
                                                        out.apply("pattern"),
                                                        ImagePatternKind.STRIPES,
                                                        4,
                                                        white,
                                                        0.3),

                                                Images.blur(shape, out.apply("blur"), 2.0));

                                ImageInfo resized = Images.resize(shape, out.apply("small"), 16);

                                // Effect values can also be built once and combined in a single process call.
                                ImageOptions options =
                                        new ImageOptions()
                                                .outline(Images.createOutline(1, black))
                                                .dropShadow(Images.createDropShadow(2, 2, 3, black))
                                                .grayscale(true);

                                ImageInfo processed = Images.process(
                                        shape, out.apply("processed"), options);

                                ImageInfo info = Images.info(out.apply("processed"));

                                // Pack several images into one atlas texture, with the position of
                                // each.
                                AtlasResult atlas =
                                        ImageGen.packAtlas(
                                                List.of(
                                                        shape,
                                                        out.apply("glow"),
                                                        out.apply("shadow")),

                                                out.apply("atlas"),
                                                256);

                                return Examples.map(
                                        "rendered", rendered.getWidth(),
                                        "effects",
                                        effects.stream().map(ImageInfo::getWidth).toList(),
                                        "resized", resized.getWidth() + "x" + resized.getHeight(),
                                        "processed", processed.getFormat(),
                                        "info", info.getWidth(),
                                        "atlasFrames", atlas.getFrames().size());
                            });

            System.out.println(results);
        } finally {
            Examples.removeDir(root);
        }
    }

    /** The SDK image client (this example class shares its name). */
    private abstract static class Images extends moe.tochi.osbtk.client.libraries.Image {}
}
