package runtime;

import java.util.List;

import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.client.GeneratorCamera3dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.SceneCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.DimensionKind;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Sprite2d;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.World;
import shared.Examples;

/** Generator scene-value factories and stateless scene baking. */
public final class SceneValues {
    private SceneValues() {}

    public static void main(String[] args) throws Exception {
        var generator =
                new moe.tochi.osbtk.client.runtime.Generator(
                        moe.tochi.osbtk.client.GeneratorOptions.builder()
                                .configuration(Examples.statelessClient())
                                .build());

        Node2d sprite =
                moe.tochi.osbtk.client.libraries.Scene2d.createSprite(
                        moe.tochi.osbtk.client.Sprite2dCreateOptions.builder()
                                .texturePath("sb/dot.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());
        Node2d line = moe.tochi.osbtk.client.libraries.Scene2d.createLine("sb/line.png");
        Node2d triangle = moe.tochi.osbtk.client.libraries.Scene2d.createTriangle("sb/tri.png");
        Node2d mesh = moe.tochi.osbtk.client.libraries.Scene2d.createMesh(null, "mesh");
        Node3d node =
                generator.createNode3d(
                        Node3dCreateOptions.builder().name("root").build());
        Camera3d camera =
                generator.createCamera3d(GeneratorCamera3dCreateOptions.builder().build());
        Scene2d scene2d = generator.createScene2d(SceneCreateOptions.builder().build());
        World world =
                generator.createWorld(
                        WorldCreateOptions.builder().kind(DimensionKind._3D).build());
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
                                                                                                new Sprite2d()
                                                                                                        .texturePath(
                                                                                                                "sb/dot.png")
                                                                                                        .origin(
                                                                                                                OsbOrigin
                                                                                                                        .CENTRE)))))));

        System.out.println(
                Examples.map(
                        "sprite", sprite.getSprite() != null,
                        "line", line.getLine() != null,
                        "triangle", triangle.getTriangle() != null,
                        "mesh", mesh.getMesh() != null,
                        "node", node.getName() != null,
                        "camera", camera != null,
                        "scene2d", scene2d.getRoot() != null,
                        "world", world.getSpace() != null,
                        "generatedScene", generatedScene.getLayers().size()));
    }
}
