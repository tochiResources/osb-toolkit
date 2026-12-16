package runtime;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.Line3dAPI;
import moe.tochi.osbtk.api.Mesh3dAPI;
import moe.tochi.osbtk.api.Node3dAPI;
import moe.tochi.osbtk.api.Object3dAPI;
import moe.tochi.osbtk.api.Triangle3dAPI;
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Line3dExCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node3dAddChildOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Object3dStateOptions;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Scene3dTimeRangeResult;
import moe.tochi.osbtk.model.SceneKind;
import shared.Examples;

/** 3D scene value clients: sprite, triangle, line, mesh, node and object. */
public final class ValueClients3d {
    private ValueClients3d() {}

    private static String kindOf(Object result) {
        if (result instanceof Node3d node) {
            return node.getKind() == null ? null : node.getKind().getValue();
        }
        return String.valueOf(result);
    }

    private static List<Integer> bytesOf(String text) {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        List<Integer> values = new ArrayList<>(bytes.length);
        for (byte value : bytes) {
            values.add(value & 0xff);
        }
        return values;
    }

    public static void main(String[] args) throws Exception {
        ApiClient client = Examples.statelessClient();

        var generator = new moe.tochi.osbtk.client.runtime.Generator(moe.tochi.osbtk.client.GeneratorOptions.builder().configuration(client).build());
        Node3d sprite3d =
                generator.createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE3D)
                                        .texturePath("sb/3d.png")
                                        .origin3d(4)
                                        .build())
                        .getNode3d();
        Node3d triangle3d =
                moe.tochi.osbtk.client.runtime.Triangle3d
                        .create("sb/tri3d.png");

        Node3d line3dNode =
                moe.tochi.osbtk.client.runtime.Line3d.create(
                        Line3dCreateOptions.builder().texturePath("sb/body3d.png").build());
        Node3d line3dEx =
                moe.tochi.osbtk.client.runtime.Line3d.createEx(
                        Line3dExCreateOptions.builder()
                                .texturePath("sb/body3d.png")
                                .edgeSprite("sb/edge.png")
                                .capSprite("sb/cap.png")
                                .startThickness(1.0)
                                .endThickness(3.0)
                                .orientedCaps(true)
                                .build());
        Node3d mesh3d =
                moe.tochi.osbtk.client.runtime.Mesh3d
                        .create(Mesh3dCreateOptions.builder().name("mesh").build());


        Node3d node3d =
                moe.tochi.osbtk.client.runtime.Node3d.create(
                        Node3dCreateOptions.builder()
                                .name("root3d")
                                .layer(OsbLayer.FOREGROUND)
                                .build());
        Node3d node3dWithChild =
                moe.tochi.osbtk.client.runtime.Node3d.addChild(
                        Node3dAddChildOptions.builder().child(sprite3d).node(node3d).build());
        moe.tochi.osbtk.model.TimeRangeResult node3dRange =
                moe.tochi.osbtk.client.runtime.Node3d.timeRange(node3dWithChild);

        Node3d object3dWithChild =
                moe.tochi.osbtk.client.runtime.Object3d.addChild(
                        Node3dAddChildOptions.builder().child(sprite3d).node(node3d).build());
        Object3dState object3dState =
                moe.tochi.osbtk.client.runtime.Object3d.stateAt(
                        Object3dStateOptions.builder().node(object3dWithChild).time(0.0).build());
        Object3dState flipped = moe.tochi.osbtk.client.runtime.Object3d.rotationFlip(object3dState, true);
        Node3d parsedObj =
                moe.tochi.osbtk.client.runtime.Object3d.parseObj("v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n");
        Object parsedStl =
                Examples.attempt("Object3d.parseStl", () -> moe.tochi.osbtk.client.runtime.Object3d.parseStl(List.of(0)));
        Object parsedGltf =
                Examples.attempt(
                        "Object3d.parseGltf",
                        () -> moe.tochi.osbtk.client.runtime.Object3d.parseGltf(bytesOf(Examples.GLTF_JSON)));

        System.out.println(
                Examples.map(
                        "created",
                                Examples.map(
                                        "sprite", sprite3d.getKind() != null,
                                        "triangle", triangle3d.getKind() != null,
                                        "line", line3dNode.getKind() != null,
                                        "lineEx", line3dEx.getKind() != null,
                                        "mesh", mesh3d.getKind() != null),
                        "node3dRange",
                                node3dRange == null
                                        ? null
                                        : Examples.map(
                                                "start", node3dRange.getStart(),
                                                "end", node3dRange.getEnd()),
                        "object3dState", object3dState,
                        "flipped", flipped,
                        "parsedObj", parsedObj.getKind().getValue(),
                        "parsedStl", kindOf(parsedStl),
                        "parsedGltf", kindOf(parsedGltf)));
    }
}
