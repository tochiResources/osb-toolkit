package libraries;

import java.util.List;

import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import shared.Examples;

/** 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking. */
public final class Scene3d {
    private Scene3d() {}

    public static void main(String[] args) throws Exception {
        var scene3d =
                new moe.tochi.osbtk.client.runtime.Scene3d(
                        new Scene3dAPI(Examples.statelessClient()));
        Node3dInput node = scene3d.createNode(OsbLayer.FOREGROUND, "root3d");
        var generator =
                new moe.tochi.osbtk.client.runtime.OsbGenerator(
                        new GeneratorAPI(Examples.statelessClient()));
        Node3dInput sprite =
                generator.createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE3D)
                                        .texturePath("sb/dot3d.png")
                                        .origin3d(4)
                                        .build())
                        .getNode3d();
        Node3dInput line = scene3d.createLine("sb/line3d.png");
        Node3dInput triangle = scene3d.createTriangle("sb/tri3d.png");
        Node3dInput mesh = scene3d.createMesh("mesh3d");
        Camera3dInput camera = scene3d.createCamera();

        Scene3dInput scene =
                scene3d.addChild(
                        sprite, new Scene3dInput().nodes(List.of(node)).camera(camera));
        scene = scene3d.addChild(line, scene);
        scene = scene3d.addChild(triangle, scene);
        Scene3dInput complete = scene3d.addChild(mesh, scene);
        BakedStoryboard baked = scene3d.generate(complete);
        Scene3dTimeRangeResult range = scene3d.timeRange(complete);

        System.out.println(
                Examples.map(
                        "sprites", baked.getSprites().size(),
                        "range",
                                Examples.map(
                                        "start", range.getStart(),
                                        "end", range.getEnd())));
    }
}
