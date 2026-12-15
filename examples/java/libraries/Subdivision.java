package libraries;

import java.util.List;

import moe.tochi.osbtk.api.SubdivisionAPI;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.SpriteProjectionOneOf2;
import moe.tochi.osbtk.model.Vector2;
import shared.Examples;

/** Subdivision library: tessellating a quad sprite against a projected grid. */
public final class Subdivision {
    private Subdivision() {}

    public static void main(String[] args) throws Exception {

        SpriteProjection projection =
                new SpriteProjection(
                        new SpriteProjectionOneOf2()
                                .mode(SpriteProjectionOneOf2.ModeEnum.GRID)
                                .slicesX(2)
                                .slicesY(2));
        Object subdivided =
                Examples.attempt(
                        "Subdivision.sprite",
                        () ->
                                moe.tochi.osbtk.client.libraries.Subdivision
                                        .sprite(
                                                List.of(0.5, 0.5),
                                                new Vector2().x(100.0).y(100.0),
                                                Examples.cameraContext(),
                                                projection)
                                        .getCells()
                                        .size());

        System.out.println(Examples.map("subdivided", subdivided));
    }
}
