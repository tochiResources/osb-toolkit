package libraries;

import java.util.List;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.Line2dAPI;
import moe.tochi.osbtk.api.Mesh2dAPI;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.api.Triangle2dAPI;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.Line2dCreateOptions;
import moe.tochi.osbtk.client.Mesh2dCreateOptions;
import moe.tochi.osbtk.client.Triangle2dCreateOptions;
import moe.tochi.osbtk.model.Camera2dInput;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.Storyboard;
import shared.Examples;

/** 2D scene value library: nodes, sprites, lines, triangles, meshes and baking. */
public final class Scene2d {
    private Scene2d() {}

    public static void main(String[] args) throws Exception {
        ApiClient client = Examples.statelessClient();
        var scene2d =
                new moe.tochi.osbtk.client.runtime.Scene2d(new Scene2dAPI(client));
        Node2dInput root = scene2d.createNode(OsbLayer.FOREGROUND, "root");
        var generator =
                new moe.tochi.osbtk.client.runtime.OsbGenerator(new GeneratorAPI(client));
        Node2dInput sprite =
                generator.createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE2D)
                                        .texturePath("sb/dot.png")
                                        .origin(OsbOrigin.CENTRE)
                                        .build())
                        .getNode2d();
        Camera2dInput camera = scene2d.createCamera();
        Node2dInput line =
                new moe.tochi.osbtk.client.runtime.Line2d(new Line2dAPI(client))
                        .create(
                                Line2dCreateOptions.builder()
                                        .texturePath("sb/line.png")
                                        .origin(OsbOrigin.CENTRE_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2dInput triangle =
                new moe.tochi.osbtk.client.runtime.Triangle2d(new Triangle2dAPI(client))
                        .create(
                                Triangle2dCreateOptions.builder()
                                        .texturePath("sb/tri.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2dInput mesh =
                new moe.tochi.osbtk.client.runtime.Mesh2d(new Mesh2dAPI(client))
                        .create(
                                Mesh2dCreateOptions.builder()
                                        .texturePath("sb/mesh.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Scene2dInput withSprite = scene2d.addChild(sprite, new Scene2dInput().root(root));
        Scene2dInput withLine = scene2d.addChild(line, withSprite);
        Storyboard baked = scene2d.generate(withLine);
        Scene2dTimeRangeResult range = scene2d.timeRange(withLine);

        System.out.println(
                Examples.map(
                        "created",
                                Examples.map(
                                        "camera", camera != null,
                                        "triangle", triangle.getTriangle() != null,
                                        "mesh", mesh.getMesh() != null),
                        "layers", baked.getLayers().size(),
                        "range",
                                Examples.map(
                                        "start", range.getStart(),
                                        "end", range.getEnd())));
    }
}
