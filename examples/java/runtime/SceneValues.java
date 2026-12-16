package runtime;

import java.util.List;

import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.client.GeneratorCameraCreateOptions;
import moe.tochi.osbtk.client.GeneratorNodeCreateOptions;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.Scene;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.SceneNodeValue;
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

        SceneNodeValue sprite =
                generator.createSprite(
                        GeneratorSpriteCreateOptions.builder()
                                .dimension(SceneKind.SCENE2D)
                                .texturePath("sb/dot.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());
        Node3d line = generator.createLine("sb/line.png");
        Node3d triangle = generator.createTriangle("sb/tri.png");
        Node3d mesh = generator.createMesh("mesh");
        SceneNodeValue node =
                generator.createNode(
                        GeneratorNodeCreateOptions.builder()
                                .dimension(SceneKind.SCENE3D)
                                .name("root")
                                .build());
        SceneCameraValue camera =
                generator.createCamera(
                        GeneratorCameraCreateOptions.builder()
                                .dimension(SceneKind.SCENE3D)
                                .build());
        Scene scene2d = generator.createScene(SceneKind.SCENE2D);
        World world =
                generator.createWorld(
                        WorldCreateOptions.builder().kind(SceneKind.SCENE3D).build());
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
                        "sprite", sprite.getNode2d() != null,
                        "line", line.getKind() != null,
                        "triangle", triangle.getKind() != null,
                        "mesh", mesh.getKind() != null,
                        "node", node.getNode3d() != null,
                        "camera", camera.getCamera3d() != null,
                        "scene2d", scene2d.getScene2d() != null,
                        "world", world.getSpace() != null,
                        "generatedScene", generatedScene.getLayers().size()));
    }
}
