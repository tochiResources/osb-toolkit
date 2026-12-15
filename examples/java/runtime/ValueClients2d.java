package runtime;

import java.util.List;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.Line2dAPI;
import moe.tochi.osbtk.api.Mesh2dAPI;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.api.Object2dAPI;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Node2dAddChildOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.TimeRangeResult;
import shared.Examples;

/** 2D scene value clients: sprite, triangle, line, mesh, node and object. */
public final class ValueClients2d {
    private ValueClients2d() {}

    public static void main(String[] args) throws Exception {
        ApiClient client = Examples.statelessClient();

        var generator = new moe.tochi.osbtk.client.runtime.OsbGenerator(new GeneratorAPI(client));
        Node2dInput sprite2d =
                generator.createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE2D)
                                        .texturePath("sb/dot.png")
                                        .origin(OsbOrigin.CENTRE)
                                        .build())
                        .getNode2d();
        Node2dInput triangle2d =
                new moe.tochi.osbtk.client.runtime.Triangle2d(new Triangle2dAPI(client))
                        .create(
                                Triangle2dCreateOptions.builder()
                                        .texturePath("sb/tri.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2dInput line2d =
                new moe.tochi.osbtk.client.runtime.Line2d(new Line2dAPI(client))
                        .create(
                                Line2dCreateOptions.builder()
                                        .texturePath("sb/line.png")
                                        .origin(OsbOrigin.CENTRE_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2dInput mesh2d =
                new moe.tochi.osbtk.client.runtime.Mesh2d(new Mesh2dAPI(client))
                        .create(
                                Mesh2dCreateOptions.builder()
                                        .texturePath("sb/mesh.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());

        var node2dClient =
                new moe.tochi.osbtk.client.runtime.Node2d(new Node2dAPI(client));
        Node2dInput node2d =
                node2dClient.create(
                        Node2dCreateOptions.builder()
                                .layer(OsbLayer.FOREGROUND)
                                .name("root")
                                .build());
        Node2dInput node2dWithChild =
                node2dClient.addChild(
                        Node2dAddChildOptions.builder().child(sprite2d).node(node2d).build());
        moe.tochi.osbtk.model.TimeRangeResult node2dRange =
                node2dClient.timeRange(node2dWithChild);
        var object2d = new moe.tochi.osbtk.client.runtime.Object2d(new Object2dAPI(client));
        Node2dInput object2dWithChild =
                object2d.addChild(
                        Node2dAddChildOptions.builder().child(sprite2d).node(node2d).build());
        Object2dState object2dState =
                object2d.stateAt(
                        Object2dStateOptions.builder().node(object2dWithChild).time(0.0).build());

        System.out.println(
                Examples.map(
                        "created",
                                Examples.map(
                                        "sprite", sprite2d.getSprite() != null,
                                        "triangle", triangle2d.getTriangle() != null,
                                        "line", line2d.getLine() != null,
                                        "mesh", mesh2d.getMesh() != null),
                        "node2dRange",
                                node2dRange == null
                                        ? null
                                        : Examples.map(
                                                "start", node2dRange.getStart(),
                                                "end", node2dRange.getEnd()),
                        "object2dState", object2dState));
    }
}
