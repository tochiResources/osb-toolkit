package runtime;

import java.util.List;

import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.client.GeneratorCameraCreateOptions;
import moe.tochi.osbtk.client.GeneratorNodeCreateOptions;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.WorldCreateOptions;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.SceneCameraValue;
import moe.tochi.osbtk.model.SceneInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.SceneNodeValue;
import moe.tochi.osbtk.model.Sprite2dInput;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.WorldInput;
import shared.Examples;

/** Generator scene-value factories and stateless scene baking. */
public final class SceneValues {
    private SceneValues() {}

    public static void main(String[] args) throws Exception {
        var generator =
                new moe.tochi.osbtk.client.runtime.OsbGenerator(
                        new GeneratorAPI(Examples.statelessClient()));

        SceneNodeValue sprite =
                generator.createSprite(
                        GeneratorSpriteCreateOptions.builder()
                                .dimension(SceneKind.SCENE2D)
                                .texturePath("sb/dot.png")
                                .origin(OsbOrigin.CENTRE)
                                .build());
        Node3dInput line = generator.createLine("sb/line.png");
        Node3dInput triangle = generator.createTriangle("sb/tri.png");
        Node3dInput mesh = generator.createMesh("mesh");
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
        SceneInput scene2d = generator.createScene(SceneKind.SCENE2D);
        WorldInput world =
                generator.createWorld(
                        WorldCreateOptions.builder().kind(SceneKind.SCENE3D).build());
        Storyboard generatedScene =
                generator.generateScene(
                        new SceneInput()
                                .scene2d(
                                        new Scene2dInput()
                                                .root(
                                                        new Node2dInput()
                                                                .name("root")
                                                                .children(
                                                                        List.of(
                                                                                new Node2dInput()
                                                                                        .sprite(
                                                                                                new Sprite2dInput()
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
