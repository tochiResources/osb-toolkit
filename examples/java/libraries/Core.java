package libraries;

import java.util.List;

import moe.tochi.osbtk.client.EasingValueOptions;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** Core concepts: version, easing, origin vectors, bounds and typed math. */
public final class Core {
    private Core() {}

    public static void main(String[] args) throws Exception {

        String version = moe.tochi.osbtk.client.core.Engine.version();
        double eased = moe.tochi.osbtk.client.core.Easing.applyEasing(Easing.IN_QUAD, 0.5);
        double customEased =
                moe.tochi.osbtk.client.core.Easing.easingValue(
                        EasingValueOptions.builder()
                                .t(0.5)
                                .cubicBezier(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                                .build());
        Vector2 originVector =
                moe.tochi.osbtk.client.core.Origin.getOriginVector(100.0, OsbOrigin.CENTRE, 100.0);
        boolean inBounds =
                moe.tochi.osbtk.client.core.Origin.inScreenBounds(
                        new Vector2().x(50.0).y(50.0),
                        new Vector2().x(427.0).y(240.0),
                        0.0,
                        new Vector2().x(100.0).y(100.0));
        double clamp = moe.tochi.osbtk.client.core.Math.clamp(5.0, 0.0, 1.0);
        Vector2 vec2Add =
                moe.tochi.osbtk.client.core.Math.vec2Add(
                        new Vector2().x(1.0).y(2.0), new Vector2().x(3.0).y(4.0));
        Color4 colorLerp =
                moe.tochi.osbtk.client.core.Math.colorLerp(
                        new Color4().r(1.0).g(0.0).b(0.0).a(1.0),
                        new Color4().r(0.0).g(0.0).b(1.0).a(1.0),
                        0.5);

        System.out.println(
                Examples.map(
                        "version", version,
                        "eased", eased,
                        "customEased", customEased,
                        "originVector", originVector,
                        "inBounds", inBounds,
                        "clamp", clamp,
                        "vec2Add", vec2Add,
                        "colorLerp", colorLerp,
                        "pi", moe.tochi.osbtk.client.core.Math.PI));
    }
}
