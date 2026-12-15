package libraries;

import java.util.Map;

import moe.tochi.osbtk.api.OriginAPI;
import moe.tochi.osbtk.client.OriginHelperOptions;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import shared.Examples;

/** Origin helper client: vectors, bounds, anchor resolution and 3D anchors. */
public final class Origin {
    private Origin() {}

    public static void main(String[] args) throws Exception {
        var origin =
                new moe.tochi.osbtk.client.core.Origin(new OriginAPI(Examples.statelessClient()));

        Map<String, Object> results =
                Examples.map(
                        "call",
                                Examples.attempt(
                                        "Origin.call",
                                        () ->
                                                origin.call(
                                                        "origin.resolveAnchor",
                                                        Map.of(
                                                                "origin",
                                                                "Centre",
                                                                "anchorOffset",
                                                                Map.of("x", 10.0, "y", -5.0),
                                                                "width",
                                                                100.0,
                                                                "height",
                                                                100.0))),
                        "getOriginVector",
                                origin.getOriginVector(
                                        OriginHelperOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .width(100.0)
                                                .height(100.0)
                                                .build()),
                        "inScreenBounds",
                                origin.inScreenBounds(
                                        OriginHelperOptions.builder()
                                                .position(new Vector2().x(427.0).y(240.0))
                                                .size(new Vector2().x(100.0).y(100.0))
                                                .rotation(0.0)
                                                .originOffset(new Vector2().x(50.0).y(50.0))
                                                .build()),
                        "resolveAnchor",
                                origin.resolveAnchor(
                                        OriginHelperOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .anchor(new Vector3().x(10.0).y(-5.0).z(0.0))
                                                .width(100.0)
                                                .height(100.0)
                                                .build()),
                        "resolveAnchor3d",
                                origin.resolveAnchor3d(
                                        OriginHelperOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .anchor(new Vector3().x(10.0).y(-5.0).z(42.0))
                                                .width(100.0)
                                                .height(100.0)
                                                .build()));

        System.out.println(results);
    }
}
