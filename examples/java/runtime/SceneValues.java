package runtime;

import java.util.List;

import examples.Examples;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.GeneratorCamera3dCreateOptions;
import moe.tochi.osbtk.client.Layer2dMeshCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.World;
import moe.tochi.osbtk.osb;

/** Generator scene-value factories and scene baking. */
public final class SceneValues {
    private SceneValues() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                generator -> {
                    moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                            generator

                                    // 2D layers create sprites, lines, triangles and meshes that
                                    // are baked when the storyboard is generated.
                                    .getLayer2d("Foreground")
                                    .createSprite("sb/dot.png", OsbOrigin.CENTRE);

                    moe.tochi.osbtk.client.runtime.Line2d line =
                            generator.getLayer2d("Foreground").createLine("sb/line.png");

                    moe.tochi.osbtk.client.runtime.Triangle2d triangle =
                            generator.getLayer2d("Foreground").createTriangle("sb/tri.png");

                    moe.tochi.osbtk.client.runtime.Mesh2d mesh =
                            generator
                                    .getLayer2d("Foreground")
                                    .createMesh(
                                            Layer2dMeshCreateOptions.builder()
                                                    .name("mesh")
                                                    .build());

                    moe.tochi.osbtk.client.runtime.Node3d node =
                            // them.
                            generator.createNode3d(
                                    Node3dCreateOptions.builder().name("root").build());

                    moe.tochi.osbtk.client.runtime.Camera3d camera =
                            generator.createCamera3d(
                                    GeneratorCamera3dCreateOptions.builder().build());

                    moe.tochi.osbtk.client.runtime.Scene2d scene2d =
                            generator.createScene2d(SceneCreateOptions.builder().build());

                    moe.tochi.osbtk.client.runtime.World3d world = generator.createWorld3d();
                    Node2d spriteModel = Examples.asModel(sprite.value(), Node2d.class);
                    Node2d lineModel = Examples.asModel(line.value(), Node2d.class);
                    Node2d triangleModel = Examples.asModel(triangle.value(), Node2d.class);
                    Node2d meshModel = Examples.asModel(mesh.value(), Node2d.class);

                    // Bake a scene into storyboard sprites.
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
                                            Examples.asModel(
                                                    scene2d.value(), Scene2d.class).getRoot()
                                                    != null,

                                    "world",
                                            Examples.asModel(world.value(), World.class).getSpace()
                                                    != null,

                                    "generatedScene", generatedScene.getLayers().size()));
                });
    }
}
