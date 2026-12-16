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
import moe.tochi.osbtk.model.Camera2d;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.Storyboard;
import shared.Examples;

/** 2D scene value library: nodes, sprites, lines, triangles, meshes and baking. */
public final class Scene2d {
    private Scene2d() {}

    public static void main(String[] args) throws Exception {
        ApiClient client = Examples.statelessClient();

        Node2d root = moe.tochi.osbtk.client.runtime.Scene2d.createNode(OsbLayer.FOREGROUND, "root");
        var generator =
                new moe.tochi.osbtk.client.runtime.Generator(moe.tochi.osbtk.client.GeneratorOptions.builder().configuration(client).build());
        Node2d sprite =
                generator.createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE2D)
                                        .texturePath("sb/dot.png")
                                        .origin(OsbOrigin.CENTRE)
                                        .build())
                        .getNode2d();
        Camera2d camera = moe.tochi.osbtk.client.runtime.Scene2d.createCamera();
        Node2d line =
                moe.tochi.osbtk.client.runtime.Line2d
                        .create(
                                Line2dCreateOptions.builder()
                                        .texturePath("sb/line.png")
                                        .origin(OsbOrigin.CENTRE_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2d triangle =
                moe.tochi.osbtk.client.runtime.Triangle2d
                        .create(
                                Triangle2dCreateOptions.builder()
                                        .texturePath("sb/tri.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        Node2d mesh =
                moe.tochi.osbtk.client.runtime.Mesh2d
                        .create(
                                Mesh2dCreateOptions.builder()
                                        .texturePath("sb/mesh.png")
                                        .origin(OsbOrigin.TOP_LEFT)
                                        .bitmapSize(List.of(100.0, 100.0))
                                        .build());
        moe.tochi.osbtk.model.Scene2d withSprite = moe.tochi.osbtk.client.runtime.Scene2d.addChild(sprite, new moe.tochi.osbtk.model.Scene2d().root(root));
        moe.tochi.osbtk.model.Scene2d withLine = moe.tochi.osbtk.client.runtime.Scene2d.addChild(line, withSprite);
        Storyboard baked = moe.tochi.osbtk.client.runtime.Scene2d.generate(withLine);
        Scene2dTimeRangeResult range = moe.tochi.osbtk.client.runtime.Scene2d.timeRange(withLine);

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
