package libraries;

import java.util.List;

import moe.tochi.osbtk.client.EasingValueOptions;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import examples.Examples;

/** Core concepts: version, easing, origin vectors, bounds and typed math. */
public final class Core {
    private Core() {}

    public static void main(String[] args) throws Exception {
        String version = moe.tochi.osbtk.client.core.Engine.version();

        // Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
        double eased = moe.tochi.osbtk.client.core.Easing.applyEasing(OsbEasing.IN_QUAD, 0.5);

        double customEased =
                moe.tochi.osbtk.client.core.Easing.easingValue(
                        EasingValueOptions.builder()
                                .t(0.5)
                                .easing(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                                .build());

        // Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is
        // on screen.
        Vector2 originVector =
                moe.tochi.osbtk.client.core.Origin.getOriginVector(OsbOrigin.CENTRE, 100.0, 100.0);

        boolean inBounds =
                moe.tochi.osbtk.client.core.Origin.inScreenBounds(
                        new Vector2(50.0, 50.0),
                        new Vector2(427.0, 240.0),
                        0.0,
                        new Vector2(100.0, 100.0));

        double clamp = moe.tochi.osbtk.client.core.Math.clamp(5.0, 0.0, 1.0);
        Vector2 vec2Add = Vector2.add(new Vector2(1.0, 2.0), new Vector2(3.0, 4.0));
        double vec2Dot = new Vector2(1.0, 2.0).dot(new Vector2(3.0, 4.0));
        Color4 colorLerp = Color4.Red.lerp(Color4.Blue, 0.5);

        System.out.println(
                Examples.map(
                        "version", version,
                        "eased", eased,
                        "customEased", customEased,
                        "originVector", originVector,
                        "inBounds", inBounds,
                        "clamp", clamp,
                        "vec2Add", vec2Add,
                        "vec2Dot", vec2Dot,
                        "colorLerp", colorLerp,
                        "pi", moe.tochi.osbtk.client.core.Math.PI));
    }
}
