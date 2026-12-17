package shared;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.JSON;
import moe.tochi.osbtk.bridge.BridgeInterceptor;
import moe.tochi.osbtk.bridge.NativeBridge;
import moe.tochi.osbtk.model.Camera3dState;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.Matrix4;
import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.TimelineTree;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import okhttp3.OkHttpClient;

/** Shared fixtures and host helpers for the Java SDK examples. */
public final class Examples {
    private Examples() {}

    public static final String OSU =
            """
            osu file format v14

            [General]
            AudioFilename: audio/song.mp3
            Mode: 0

            [Metadata]
            Title:Java Examples
            Artist:osbTK
            Creator:T0chi
            Version:Normal

            [TimingPoints]
            0,500,4,2,1,100,1,0
            2000,-50,4,2,1,100,0,0

            [HitObjects]
            256,192,1000,1,0
            """;

    public static final String OSB =
            """
            [Events]
            Sprite,Foreground,Centre,"sb/dot.png",320,240
             F,0,0,1000,0,1
             M,0,0,1000,320,240,420,240
            """;

    public static final String GLTF_JSON =
            """
            {
              "asset": { "version": "2.0" },
              "scenes": [{ "nodes": [0] }],
              "nodes": [{ "mesh": 0 }],
              "meshes": [{ "primitives": [{ "attributes": { "POSITION": 0 } }] }],
              "buffers": [
                {
                  "byteLength": 36,
                  "uri": "data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA=="
                }
              ],
              "bufferViews": [{ "buffer": 0, "byteOffset": 0, "byteLength": 36 }],
              "accessors": [{ "bufferView": 0, "componentType": 5126, "count": 3, "type": "VEC3" }]
            }
            """;

    /** Converts a runtime value wrapper into its generated model class. */
    public static <T> T asModel(Object value, Class<T> model) {
        return JSON.getGson().fromJson(JSON.getGson().toJson(value), model);
    }

    /** A stateless generated client routed through the native JSON bridge. */
    public static ApiClient statelessClient() {
        OkHttpClient httpClient =
                new OkHttpClient.Builder()
                        .addInterceptor(new BridgeInterceptor(NativeBridge::exec))
                        .build();
        ApiClient apiClient = new ApiClient(httpClient);
        apiClient.setBasePath("http://osbtk.invalid");
        return apiClient;
    }

    public static Color4 rgb() {
        return new Color4().r(1.0).g(0.5).b(0.25).a(1.0);
    }

    public static Channel2d channel() {
        return JSON.getGson()
                .fromJson(
                        "{\"keys\":[{\"time\":0,\"value\":[0,0]},{\"time\":1000,\"value\":[100,50]}]}",
                        Channel2d.class);
    }

    public static Channel2d colorChannel() {
        return JSON.getGson()
                .fromJson(
                        "{\"keys\":[{\"time\":0,\"value\":[1,0,0,1]},{\"time\":100,\"value\":[0,0,1,1]}]}",
                        Channel2d.class);
    }

    public static TimelineTree timeline() {
        return JSON.getGson()
                .fromJson(
                        """
                        {"clips":[
                          {"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},
                          {"start":200,"channel":{"keys":[{"time":0,"value":[0,0]},{"time":100,"value":[100,50]}]}}
                        ]}
                        """,
                        TimelineTree.class);
    }

    public static Matrix4 identity() {
        return new Matrix4()
                .m(List.of(1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 1.0));
    }

    public static Camera3dState cameraState() {
        return new Camera3dState()
                .viewProjection(identity())
                .aspectRatio(1.0)
                .focusDistance(1.0)
                .resolutionScale(1.0)
                .nearClip(0.0)
                .nearFade(0.0)
                .farFade(100.0)
                .farClip(100.0)
                .dofFocus(0.0)
                .dofRange(0.0)
                .dofMaxBlur(0.0);
    }

    public static ProjectionContext cameraContext() {
        return new ProjectionContext()
                .wvp(identity())
                .camera(cameraState())
                .spriteScale(new Vector2().x(1.0).y(1.0))
                .worldScale(new Vector3().x(1.0).y(1.0).z(1.0))
                .rotationXyz(new Vector3().x(0.0).y(0.0).z(0.0))
                .w(1.0);
    }

    @FunctionalInterface
    public interface Run<T> {
        T run() throws Exception;
    }

    /** Runs an operation, capturing host limitations instead of aborting the example. */
    public static Object attempt(String label, Run<?> run) {
        try {
            return run.run();
        } catch (Exception | LinkageError error) {
            String message = error.getMessage();
            if (message == null || message.isBlank()) {
                message = error.getClass().getSimpleName();
            }
            return "unavailable (" + label + "): " + message;
        }
    }

    /** Creates a deterministic temporary working directory for a file-backed example. */
    public static Path createTempRoot(String name) throws IOException {
        Path root = Path.of(System.getProperty("java.io.tmpdir"), "osbtk-java-examples", name);
        removeDir(root);
        Files.createDirectories(root);
        return root;
    }

    /** Removes a temporary directory and everything beneath it. */
    public static void removeDir(Path root) {
        if (root == null || !Files.exists(root)) {
            return;
        }
        try (Stream<Path> paths = Files.walk(root)) {
            paths.sorted(Comparator.reverseOrder())
                    .forEach(
                            path -> {
                                try {
                                    Files.deleteIfExists(path);
                                } catch (IOException ignored) {
                                    // Best-effort cleanup.
                                }
                            });
        } catch (IOException ignored) {
            // Best-effort cleanup.
        }
    }

    /** Writes a short mono 440 Hz WAV file for audio examples. */
    public static void writeWav(Path path) throws IOException {
        int sampleRate = 8000;
        int samples = 800;
        byte[] bytes = new byte[44 + samples * 2];
        ByteBuffer buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        buffer.put("RIFF".getBytes(StandardCharsets.US_ASCII));
        buffer.putInt(36 + samples * 2);
        buffer.put("WAVEfmt ".getBytes(StandardCharsets.US_ASCII));
        buffer.putInt(16);
        buffer.putShort((short) 1);
        buffer.putShort((short) 1);
        buffer.putInt(sampleRate);
        buffer.putInt(sampleRate * 2);
        buffer.putShort((short) 2);
        buffer.putShort((short) 16);
        buffer.put("data".getBytes(StandardCharsets.US_ASCII));
        buffer.putInt(samples * 2);
        for (int i = 0; i < samples; i += 1) {
            double value = Math.sin((i / (double) sampleRate) * 2.0 * Math.PI * 440.0) * 12000.0;
            buffer.putShort((short) Math.round(value));
        }
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.write(path, bytes);
    }

    /** Ordered string-keyed map for readable, deterministic console output. */
    public static Map<String, Object> map(Object... pairs) {
        if (pairs.length % 2 != 0) {
            throw new IllegalArgumentException("map() requires key/value pairs");
        }
        Map<String, Object> result = new LinkedHashMap<>();
        for (int i = 0; i < pairs.length; i += 2) {
            result.put(String.valueOf(pairs[i]), pairs[i + 1]);
        }
        return result;
    }
}
