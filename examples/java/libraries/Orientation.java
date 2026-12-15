package libraries;

import moe.tochi.osbtk.api.OrientationAPI;
import moe.tochi.osbtk.model.LegacyAxisInput;
import moe.tochi.osbtk.model.ResolvedSpriteOutput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import moe.tochi.osbtk.model.SpriteOrientationInputOneOf;
import shared.Examples;

/** Orientation library: resolving sprite orientation against a 3D camera context. */
public final class Orientation {
    private Orientation() {}

    public static void main(String[] args) throws Exception {

        SpriteOrientationInput orientation =
                new SpriteOrientationInput(
                        new SpriteOrientationInputOneOf()
                                .mode(SpriteOrientationInputOneOf.ModeEnum.LEGACY)
                                .axis(LegacyAxisInput.UNIT_X));
        ResolvedSpriteOutput resolved =
                moe.tochi.osbtk.client.libraries.Orientation.resolve(Examples.cameraContext(), orientation);

        System.out.println(
                Examples.map(
                        "rotation", resolved.getRotation(),
                        "scale", resolved.getScale()));
    }
}
