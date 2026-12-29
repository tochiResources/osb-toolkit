package libraries;

import java.util.List;

import moe.tochi.osbtk.api.SubdivisionAPI;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.SpriteProjectionGrid;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Subdivision library: tessellating a quad sprite against a projected grid. */
public final class Subdivision {
    private Subdivision() {}

    public static void main(String[] args) throws Exception {
        SpriteProjection projection =
                new SpriteProjection(
                        new SpriteProjectionGrid()
                                .mode(SpriteProjectionGrid.ModeEnum.GRID)
                                .slicesX(2)
                                .slicesY(2));

        // Split a sprite into a grid of smaller sprites, so each piece can be projected on its own
        // (for 3D or warps).
        Object subdivided =
                Examples.attempt(
                        "Subdivision.sprite",
                        () ->
                                moe.tochi.osbtk.client.libraries.Subdivision
                                        .sprite(
                                                Examples.cameraContext(),
                                                List.of(0.5, 0.5),
                                                projection,
                                                new Vector2().x(100.0).y(100.0))
                                        .getCells()
                                        .size());

        System.out.println(Examples.map("subdivided", subdivided));
    }
}
