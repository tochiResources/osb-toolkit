package runtime;

import moe.tochi.osbtk.client.Layer2dMeshCreateOptions;
import java.util.List;

import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.TimeRangeResult;
import examples.Examples;

/** 2D scene value clients: sprite, triangle, line, mesh, node and object. */
public final class Sprites2d {
    private Sprites2d() {}

    public static void main(String[] args) throws Exception {
        try (moe.tochi.osbtk.client.runtime.Scene2d scene =
                new moe.tochi.osbtk.client.runtime.Scene2d()) {
            // Every 2D object is created on a 2D layer and baked into storyboard sprites.
            moe.tochi.osbtk.client.runtime.Sprite2d sprite2d =
                    scene.getLayer2d("main").createSprite("sb/dot.png", OsbOrigin.CENTRE);

            // Triangles, lines and meshes are drawn with stretched sprites.
            moe.tochi.osbtk.client.runtime.Triangle2d triangle2d =
                    scene.getLayer2d("main").createTriangle(
                            "sb/tri.png", List.of(100.0, 100.0), OsbOrigin.TOP_LEFT);

            moe.tochi.osbtk.client.runtime.Line2d line2d =
                    scene.getLayer2d("main").createLine(
                            "sb/line.png", List.of(100.0, 100.0), OsbOrigin.CENTRE_LEFT);

            moe.tochi.osbtk.client.runtime.Mesh2d mesh2d =
                    scene.getLayer2d("main").createMesh(
                            "sb/mesh.png",
                            OsbOrigin.TOP_LEFT,
                            null,
                            Layer2dMeshCreateOptions.builder().bitmapSize(List.of(100.0, 100.0)));

            // Nodes group objects and pass their transform on to their children.
            moe.tochi.osbtk.client.runtime.Node2d node2d =
                    scene.createNode(
                            Node2dCreateOptions.builder()
                                    .layer(OsbLayer.FOREGROUND)
                                    .name("root")
                                    .build());

            Node2d spriteModel = Examples.asModel(sprite2d.value(), Node2d.class);
            Node2d triangleModel = Examples.asModel(triangle2d.value(), Node2d.class);
            Node2d lineModel = Examples.asModel(line2d.value(), Node2d.class);
            Node2d meshModel = Examples.asModel(mesh2d.value(), Node2d.class);

            try (moe.tochi.osbtk.client.runtime.Object2d root =
                    new moe.tochi.osbtk.client.runtime.Object2d(
                            Examples.asModel(node2d.value(), Node2d.class))) {
                moe.tochi.osbtk.client.runtime.Object2d object2dWithChild =
                        root.addChild(spriteModel);

                TimeRangeResult node2dRange = object2dWithChild.timeRange();
                Object2dState object2dState = object2dWithChild.stateAt(0.0);

                System.out.println(
                        Examples.map(
                                "created",
                                        Examples.map(
                                                "sprite", spriteModel.getSprite() != null,
                                                "triangle",
                                                        triangleModel.getTriangle() != null,

                                                "line", lineModel.getLine() != null,
                                                "mesh", meshModel.getMesh() != null),

                                "node2dRange",
                                        node2dRange == null
                                                ? null
                                                : Examples.map(
                                                        "start", node2dRange.getStart(),
                                                        "end", node2dRange.getEnd()),

                                "object2dState", object2dState));
            }
        }
    }
}
