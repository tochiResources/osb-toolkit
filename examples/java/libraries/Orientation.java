package libraries;

import moe.tochi.osbtk.api.OrientationAPI;
import moe.tochi.osbtk.model.LegacyAxis;
import moe.tochi.osbtk.model.ResolvedSpriteOutput;
import moe.tochi.osbtk.model.SpriteOrientation;
import moe.tochi.osbtk.model.SpriteOrientationLegacy;
import examples.Examples;

/** Orientation library: resolving sprite orientation against a 3D camera context. */
public final class Orientation {
    private Orientation() {}

    public static void main(String[] args) throws Exception {
        SpriteOrientation orientation =
                new SpriteOrientation(
                        new SpriteOrientationLegacy()
                                .mode(SpriteOrientationLegacy.ModeEnum.LEGACY)
                                .axis(LegacyAxis.UNIT_X));

        // Resolve the camera's orientation (where it looks and which way is up) from its context.
        ResolvedSpriteOutput resolved =
                moe.tochi.osbtk.client.libraries.Orientation.resolve(
                        orientation, Examples.cameraContext());

        System.out.println(
                Examples.map(
                        "rotation", resolved.getRotation(),
                        "scale", resolved.getScale()));
    }
}
