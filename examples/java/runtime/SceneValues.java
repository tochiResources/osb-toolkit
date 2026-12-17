package runtime;

import java.util.List;

import moe.tochi.osbtk.client.GeneratorCamera3dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.Sprite2dCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.DimensionKind;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.World;
import shared.Examples;

/** Generator scene-value factories and stateless scene baking. */
public final class SceneValues {
    private SceneValues() {}

    public static void main(String[] args) throws Exception {
        try (moe.tochi.osbtk.client.runtime.Generator generator =
                new moe.tochi.osbtk.client.runtime.Generator(
                        moe.tochi.osbtk.client.GeneratorOptions.builder()
                                .configuration(Examples.statelessClient())
                                .build())) {
            moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                    generator.createSprite2d(
                            Sprite2dCreateOptions.builder()
                                    .texturePath("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            moe.tochi.osbtk.client.runtime.Line2d line =
                    generator.createLine2d("sb/line.png");
            moe.tochi.osbtk.client.runtime.Triangle2d triangle =
                    generator.createTriangle2d("sb/tri.png");
            moe.tochi.osbtk.client.runtime.Mesh2d mesh =
                    generator.createMesh2d(
                            Mesh2dCreateOptions.builder().name("mesh").build());
            moe.tochi.osbtk.client.runtime.Node3d node =
                    generator.createNode3d(
                            Node3dCreateOptions.builder().name("root").build());
            moe.tochi.osbtk.client.runtime.Camera3d camera =
                    generator.createCamera3d(
                            GeneratorCamera3dCreateOptions.builder().build());
            moe.tochi.osbtk.client.runtime.Scene2d scene2d =
                    generator.createScene2d(SceneCreateOptions.builder().build());
            moe.tochi.osbtk.client.runtime.World world =
                    generator.createWorld(
                            WorldCreateOptions.builder()
                                    .kind(DimensionKind._3D)
                                    .build());
            Node2d spriteModel = Examples.asModel(sprite.value(), Node2d.class);
            Node2d lineModel = Examples.asModel(line.value(), Node2d.class);
            Node2d triangleModel = Examples.asModel(triangle.value(), Node2d.class);
            Node2d meshModel = Examples.asModel(mesh.value(), Node2d.class);
            Storyboard generatedScene =
                    generator.generateScene(
                            new Scene()
                                    .scene2d(
                                            new Scene2d()
                                                    .root(
                                                            new Node2d()
                                                                    .name("root")
                                                                    .children(
                                                                            List.of(
                                                                                    new Node2d()
                                                                                            .sprite(
                                                                                                    new moe.tochi.osbtk.model.Sprite2d()
                                                                                                            .texturePath(
                                                                                                                    "sb/dot.png")
                                                                                                            .origin(
                                                                                                                    OsbOrigin
                                                                                                                            .CENTRE)))))));

            System.out.println(
                    Examples.map(
                            "sprite", spriteModel.getSprite() != null,
                            "line", lineModel.getLine() != null,
                            "triangle", triangleModel.getTriangle() != null,
                            "mesh", meshModel.getMesh() != null,
                            "node",
                                    Examples.asModel(node.value(), Node3d.class).getName()
                                            != null,
                            "camera", camera.value() instanceof Camera3d,
                            "scene2d",
                                    Examples.asModel(scene2d.value(), Scene2d.class).getRoot()
                                            != null,
                            "world",
                                    Examples.asModel(world.value(), World.class).getSpace()
                                            != null,
                            "generatedScene", generatedScene.getLayers().size()));
        }
    }
}
