package runtime;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import moe.tochi.osbtk.client.Line3dCreateOptions;
import moe.tochi.osbtk.client.Line3dExCreateOptions;
import moe.tochi.osbtk.client.Mesh3dCreateOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Sprite3dCreateOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.Object3dState;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import shared.Examples;

/** 3D scene value clients: sprite, triangle, line, mesh, node and object. */
public final class Sprites3d {
    private Sprites3d() {}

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
        try (Generator generator = new Generator()) {
            moe.tochi.osbtk.client.runtime.Sprite3d sprite3d =
                    generator.createSprite3d(
                            Sprite3dCreateOptions.builder()
                                    .texturePath("sb/3d.png")
                                    .origin(4)
                                    .build());
            moe.tochi.osbtk.client.runtime.Triangle3d triangle3d =
                    generator.createTriangle3d("sb/tri3d.png");

            moe.tochi.osbtk.client.runtime.Line3d line3dNode =
                    generator.createLine3d(
                            Line3dCreateOptions.builder()
                                    .texturePath("sb/body3d.png")
                                    .build());
            moe.tochi.osbtk.client.runtime.Line3d line3dEx =
                    generator.createLine3dEx(
                            Line3dExCreateOptions.builder()
                                    .texturePath("sb/body3d.png")
                                    .edgeSprite("sb/edge.png")
                                    .capSprite("sb/cap.png")
                                    .startThickness(1.0)
                                    .endThickness(3.0)
                                    .orientedCaps(true)
                                    .build());
            moe.tochi.osbtk.client.runtime.Mesh3d mesh3d =
                    generator.createMesh3d(
                            Mesh3dCreateOptions.builder().name("mesh").build());

            moe.tochi.osbtk.client.runtime.Node3d node3d =
                    generator.createNode3d(
                            Node3dCreateOptions.builder()
                                    .name("root3d")
                                    .layer(OsbLayer.FOREGROUND)
                                    .build());
            Node3d spriteModel = Examples.asModel(sprite3d.value(), Node3d.class);
            Node3d triangleModel = Examples.asModel(triangle3d.value(), Node3d.class);
            Node3d lineModel = Examples.asModel(line3dNode.value(), Node3d.class);
            Node3d lineExModel = Examples.asModel(line3dEx.value(), Node3d.class);
            Node3d meshModel = Examples.asModel(mesh3d.value(), Node3d.class);
            try (moe.tochi.osbtk.client.runtime.Object3d root =
                    new moe.tochi.osbtk.client.runtime.Object3d(node3d.value())) {
                moe.tochi.osbtk.client.runtime.Object3d object3dWithChild =
                        root.addChild(spriteModel);
                TimeRangeResult node3dRange = object3dWithChild.timeRange();
                Object3dState object3dState = object3dWithChild.stateAt(0.0);
                Object3dState flipped = mesh3d.rotationFlip(object3dState, true);
                Node3d parsedObj =
                        moe.tochi.osbtk.client.core.Parsing.parseObj(
                                "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n");
                Object parsedStl =
                        Examples.attempt(
                                "Parsing.parseStl",
                                () ->
                                        moe.tochi.osbtk.client.core.Parsing.parseStl(
                                                List.of(0)));
                Object parsedGltf =
                        Examples.attempt(
                                "Parsing.parseGltf",
                                () ->
                                        moe.tochi.osbtk.client.core.Parsing.parseGltf(
                                                bytesOf(Examples.GLTF_JSON)));

                System.out.println(
                        Examples.map(
                                "created",
                                        Examples.map(
                                                "sprite", spriteModel.getKind() != null,
                                                "triangle",
                                                        triangleModel.getKind() != null,
                                                "line", lineModel.getKind() != null,
                                                "lineEx", lineExModel.getKind() != null,
                                                "mesh", meshModel.getKind() != null),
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
    }
}
