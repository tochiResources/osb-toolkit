package libraries;

import java.util.List;

import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import shared.Examples;

/** 2D scene value library: nodes, sprites, lines, triangles, meshes and baking. */
public final class Scene2d {
    private Scene2d() {}

    public static void main(String[] args) throws Exception {
        try (Generator generator = new Generator();
                moe.tochi.osbtk.client.runtime.Scene2d sceneClient =
                        new moe.tochi.osbtk.client.runtime.Scene2d()) {
            moe.tochi.osbtk.client.runtime.Node2d root =
                    sceneClient.createNode(OsbLayer.FOREGROUND, "root");
            moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                    sceneClient.createSprite(
                            Sprite2dCreateOptions.builder()
                                    .texturePath("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            moe.tochi.osbtk.client.runtime.Line2d line =
                    sceneClient.createLine(
                            Line2dCreateOptions.builder()
                                    .texturePath("sb/line.png")
                                    .origin(OsbOrigin.CENTRE_LEFT)
                                    .bitmapSize(List.of(100.0, 100.0))
                                    .build());
            moe.tochi.osbtk.client.runtime.Triangle2d triangle =
                    sceneClient.createTriangle(
                            Triangle2dCreateOptions.builder()
                                    .texturePath("sb/tri.png")
                                    .origin(OsbOrigin.TOP_LEFT)
                                    .bitmapSize(List.of(100.0, 100.0))
                                    .build());
            moe.tochi.osbtk.client.runtime.Mesh2d mesh =
                    sceneClient.createMesh(
                            Mesh2dCreateOptions.builder()
                                    .texturePath("sb/mesh.png")
                                    .origin(OsbOrigin.TOP_LEFT)
                                    .bitmapSize(List.of(100.0, 100.0))
                                    .build());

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
