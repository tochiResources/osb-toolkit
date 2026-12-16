package libraries;

import java.util.List;

import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import shared.Examples;

/** 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking. */
public final class Scene3d {
    private Scene3d() {}

    public static void main(String[] args) throws Exception {

        Node3d node = moe.tochi.osbtk.client.runtime.Scene3d.createNode(OsbLayer.FOREGROUND, "root3d");
        Node3d sprite =
                moe.tochi.osbtk.client.runtime.Scene3d.createSprite(
                        moe.tochi.osbtk.client.Sprite3dCreateOptions.builder()
                                .texturePath("sb/dot3d.png")
                                .origin(4)
                                .build());
        Node3d line = moe.tochi.osbtk.client.runtime.Scene3d.createLine("sb/line3d.png");
        Node3d triangle = moe.tochi.osbtk.client.runtime.Scene3d.createTriangle("sb/tri3d.png");
        Node3d mesh = moe.tochi.osbtk.client.runtime.Scene3d.createMesh("mesh3d");
        Camera3d camera = moe.tochi.osbtk.client.runtime.Scene3d.createCamera();

        moe.tochi.osbtk.model.Scene3d scene =
                moe.tochi.osbtk.client.runtime.Scene3d.addChild(
                        sprite, new moe.tochi.osbtk.model.Scene3d().nodes(List.of(node)).camera(camera));
        scene = moe.tochi.osbtk.client.runtime.Scene3d.addChild(line, scene);
        scene = moe.tochi.osbtk.client.runtime.Scene3d.addChild(triangle, scene);
        moe.tochi.osbtk.model.Scene3d complete = moe.tochi.osbtk.client.runtime.Scene3d.addChild(mesh, scene);
        BakedStoryboard baked = moe.tochi.osbtk.client.runtime.Scene3d.generate(complete);
        Scene3dTimeRangeResult range = moe.tochi.osbtk.client.runtime.Scene3d.timeRange(complete);

        System.out.println(
                Examples.map(
                        "sprites", baked.getSprites().size(),
                        "range",
                                Examples.map(
                                        "start", range.getStart(),
                                        "end", range.getEnd())));
    }
}
