package libraries;

import java.util.Map;

import moe.tochi.osbtk.api.OriginAPI;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.client.OriginGetOriginVectorOptions;
import moe.tochi.osbtk.client.OriginInScreenBoundsOptions;
import moe.tochi.osbtk.client.OriginResolveAnchor3dOptions;
import moe.tochi.osbtk.client.OriginResolveAnchorOptions;
import shared.Examples;

/** Origin helper client: vectors, bounds, anchor resolution and 3D anchors. */
public final class Origin {
    private Origin() {}

    public static void main(String[] args) throws Exception {


        Map<String, Object> results =
                Examples.map(
                        "call",
                                Examples.attempt(
                                        "Origin.call",
                                        () ->
                                                moe.tochi.osbtk.client.core.Origin.call(
                                                        "moe.tochi.osbtk.client.core.Origin.resolveAnchor",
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
                                moe.tochi.osbtk.client.core.Origin.getOriginVector(
                                        OriginGetOriginVectorOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .width(100.0)
                                                .height(100.0)
                                                .build()),
                        "inScreenBounds",
                                moe.tochi.osbtk.client.core.Origin.inScreenBounds(
                                        OriginInScreenBoundsOptions.builder()
                                                .position(new Vector2().x(427.0).y(240.0))
                                                .size(new Vector2().x(100.0).y(100.0))
                                                .rotation(0.0)
                                                .origin(new Vector2().x(50.0).y(50.0))
                                                .build()),
                        "resolveAnchor",
                                moe.tochi.osbtk.client.core.Origin.resolveAnchor(
                                        OriginResolveAnchorOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .anchor(new Vector2().x(10.0).y(-5.0))
                                                .width(100.0)
                                                .height(100.0)
                                                .build()),
                        "resolveAnchor3d",
                                moe.tochi.osbtk.client.core.Origin.resolveAnchor3d(
                                        OriginResolveAnchor3dOptions.builder()
                                                .origin(OsbOrigin.CENTRE)
                                                .anchor(new Vector3().x(10.0).y(-5.0).z(42.0))
                                                .width(100.0)
                                                .height(100.0)
                                                .build()));

        System.out.println(results);
    }
}
