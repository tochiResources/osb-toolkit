package libraries;

import java.util.List;

import moe.tochi.osbtk.api.CoreAPI;
import moe.tochi.osbtk.client.EasingValueOptions;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.MathResult;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** Core concepts: version, easing, origin vectors, bounds and raw math. */
public final class Core {
    private Core() {}

    public static void main(String[] args) throws Exception {

        String version = moe.tochi.osbtk.client.core.Core.version();
        double eased = moe.tochi.osbtk.client.core.Core.applyEasing(Easing.IN_QUAD, 0.5);
        double customEased =
                moe.tochi.osbtk.client.core.Core.easingValue(
                        EasingValueOptions.builder()
                                .t(0.5)
                                .cubicBezier(new CubicBezierEasing(0.42, 0.0, 0.58, 1.0))
                                .build());
        Vector2 originVector = moe.tochi.osbtk.client.core.Core.getOriginVector(OsbOrigin.CENTRE, 100.0, 100.0);
        boolean inBounds =
                moe.tochi.osbtk.client.core.Core.inScreenBounds(
                        new Vector2().x(427.0).y(240.0),
                        new Vector2().x(100.0).y(100.0),
                        0.0,
                        originVector);
        MathResult math =
                moe.tochi.osbtk.client.core.Core.math(
                        "vec2.add",
                        List.of(new Vector2().x(1.0).y(2.0), new Vector2().x(3.0).y(4.0)));

        System.out.println(
                Examples.map(
                        "version", version,
                        "eased", eased,
                        "customEased", customEased,
                        "originVector", originVector,
                        "inBounds", inBounds,
                        "math", math.getValue()));
    }
}
