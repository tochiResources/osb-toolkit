package libraries;

import moe.tochi.osbtk.client.Layer2dMeshCreateOptions;
import java.util.List;

import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import examples.Examples;

/** 2D scene value library: nodes, sprites, lines, triangles, meshes and baking. */
public final class Scene2d {
    private Scene2d() {}

    public static void main(String[] args) throws Exception {
        try (Generator generator = new Generator();
                moe.tochi.osbtk.client.runtime.Scene2d sceneClient =
                        new moe.tochi.osbtk.client.runtime.Scene2d()) {
            // A 2D scene is a tree of nodes; each passes its transform on to its children.
            moe.tochi.osbtk.client.runtime.Node2d root =
                    sceneClient.createNode(OsbLayer.FOREGROUND, "root");

            moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                    sceneClient.getLayer2d("main").createSprite("sb/dot.png", OsbOrigin.CENTRE);

            moe.tochi.osbtk.client.runtime.Line2d line =
                    sceneClient.getLayer2d("main").createLine(
                            "sb/line.png", List.of(100.0, 100.0), OsbOrigin.CENTRE_LEFT);

            moe.tochi.osbtk.client.runtime.Triangle2d triangle =
                    sceneClient.getLayer2d("main").createTriangle(
                            "sb/tri.png", List.of(100.0, 100.0), OsbOrigin.TOP_LEFT);

            moe.tochi.osbtk.client.runtime.Mesh2d mesh =
                    sceneClient.getLayer2d("main").createMesh(
                            "sb/mesh.png",
                            OsbOrigin.TOP_LEFT,
                            null,
                            Layer2dMeshCreateOptions.builder().bitmapSize(List.of(100.0, 100.0)));

            try (moe.tochi.osbtk.client.runtime.Object2d rootObject =
                    new moe.tochi.osbtk.client.runtime.Object2d(root.value())) {
                moe.tochi.osbtk.client.runtime.Object2d withChildren =
                        rootObject
                                .addChild(Examples.asModel(sprite.value(), Node2d.class))
                                .addChild(Examples.asModel(line.value(), Node2d.class))
                                .addChild(Examples.asModel(triangle.value(), Node2d.class))
                                .addChild(Examples.asModel(mesh.value(), Node2d.class));

                moe.tochi.osbtk.model.Scene2d scene =
                        new moe.tochi.osbtk.model.Scene2d()
                                .root(
                                        Examples.asModel(
                                                withChildren.value(), Node2d.class));

                try (moe.tochi.osbtk.client.runtime.Scene2d bound =
                        new moe.tochi.osbtk.client.runtime.Scene2d(scene)) {
                    TimeRangeResult range = bound.timeRange();

                    // Bake the scene into storyboard sprites.
                    Storyboard baked =
                            generator.generateScene(new Scene().scene2d(scene));

                    System.out.println(
                            Examples.map(
                                    "created",
                                            Examples.map(
                                                    "triangle",
                                                            Examples.asModel(
                                                                            triangle
                                                                                    .value(),

                                                                            Node2d.class)
                                                                    .getTriangle()
                                                                    != null,

                                                    "mesh",
                                                            Examples.asModel(
                                                                            mesh.value(),
                                                                            Node2d.class)
                                                                    .getMesh()
                                                                    != null),

                                    "layers", baked.getLayers().size(),
                                    "range",
                                            Examples.map(
                                                    "start", range.getStart(),
                                                    "end", range.getEnd())));
                }
            }
        }
    }
}
