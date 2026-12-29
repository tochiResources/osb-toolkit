package libraries;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import moe.tochi.osbtk.api.ImageGenAPI;
import moe.tochi.osbtk.api.ProceduralAPI;
import moe.tochi.osbtk.client.RenderShapesOptions;
import moe.tochi.osbtk.client.SpriteGenerateOptions;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.SpriteProjectionGrid;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Procedural library: generating projected sprite cells from a source bitmap. */
public final class Procedural {
    private Procedural() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("libraries-procedural");

        try {
            Path shapeOutput = root.resolve("shape.png");

            // Generate procedural sprite pieces from a source image: here a 2x2 grid projected
            // through the camera, written to the output folder.
            Object proceduralResult =
                    Examples.attempt(
                            "Procedural.generate",
                            () -> {
                                moe.tochi.osbtk.client.libraries.ImageGen.renderShapes(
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
                                                .build());

                                SpriteProjection projection =
                                        new SpriteProjection(
                                                new SpriteProjectionGrid()
                                                        .mode(
                                                                SpriteProjectionGrid.ModeEnum
                                                                        .GRID)
                                                        .slicesX(2)
                                                        .slicesY(2));

                                Path outDir = root.resolve("procedural");
                                Files.createDirectories(outDir);

                                return moe.tochi.osbtk.client.libraries.Procedural
                                        .generate(
                                                SpriteGenerateOptions.builder()
                                                        .anchor(List.of(0.5, 0.5))
                                                        .bitmapSize(
                                                                new Vector2().x(100.0).y(100.0))
                                                        .context(Examples.cameraContext())
                                                        .projection(projection)
                                                        .sourcePath(shapeOutput.toString())
                                                        .outDir(outDir.toString())
                                                        .build())
                                        .getCells()
                                        .size();
                            });

            System.out.println(Examples.map("procedural", proceduralResult));
        } finally {
            Examples.removeDir(root);
        }
    }
}
