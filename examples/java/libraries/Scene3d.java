package libraries;

import java.util.List;

import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.TimeRangeResult;
import shared.Examples;

/** 3D scene value library: nodes, sprites, lines, triangles, meshes and baking. */
public final class Scene3d {
    private Scene3d() {}

    public static void main(String[] args) throws Exception {
        try (Generator generator = new Generator();
                moe.tochi.osbtk.client.runtime.Scene3d sceneClient =
                        new moe.tochi.osbtk.client.runtime.Scene3d()) {
            moe.tochi.osbtk.client.runtime.Node3d node =
                    sceneClient.createNode(OsbLayer.FOREGROUND, "root3d");
            moe.tochi.osbtk.client.runtime.Sprite3d sprite =
                    sceneClient.createSprite(
                            Sprite3dCreateOptions.builder()
                                    .texturePath("sb/dot3d.png")
                                    .origin(4)
                                    .build());
            moe.tochi.osbtk.client.runtime.Line3d line =
                    sceneClient.createLine("sb/line3d.png");
            moe.tochi.osbtk.client.runtime.Triangle3d triangle =
                    sceneClient.createTriangle("sb/tri3d.png");
            moe.tochi.osbtk.client.runtime.Mesh3d mesh =
                    sceneClient.createMesh("mesh3d");

            try (moe.tochi.osbtk.client.runtime.Object3d root =
                    new moe.tochi.osbtk.client.runtime.Object3d(
                            new moe.tochi.osbtk.model.Object3d()
                                    .kind(node.value() instanceof Node3d value
                                            ? value.getKind()
                                            : null)
                                    .children(List.of(Examples.asModel(node.value(), Node3d.class))))) {
                moe.tochi.osbtk.client.runtime.Object3d withChildren =
                        root.addChild(Examples.asModel(sprite.value(), Node3d.class))
                                .addChild(Examples.asModel(line.value(), Node3d.class))
                                .addChild(Examples.asModel(triangle.value(), Node3d.class))
                                .addChild(Examples.asModel(mesh.value(), Node3d.class));
                List<Node3d> nodes =
                        Examples.asModel(
                                        withChildren.value(),
                                        moe.tochi.osbtk.model.Object3d.class)
                                .getChildren();
                moe.tochi.osbtk.model.Scene3d model =
                        new moe.tochi.osbtk.model.Scene3d().nodes(nodes);
                try (moe.tochi.osbtk.client.runtime.Scene3d bound =
                        new moe.tochi.osbtk.client.runtime.Scene3d(model)) {
                    TimeRangeResult range = bound.timeRange();
                    Storyboard baked =
                            generator.generateScene(new Scene().scene3d(model));

                    System.out.println(
                            Examples.map(
                                    "sprites", baked.getLayers().stream()
                                            .mapToInt(layer -> layer.getSprites().size())
                                            .sum(),
                                    "range",
                                            Examples.map(
                                                    "start", range.getStart(),
                                                    "end", range.getEnd())));
                }
            }
        }
    }
}
