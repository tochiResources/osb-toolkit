package moe.tochi.osbtk.bridge;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/**
 * An OkHttp interceptor that routes the generated client's requests to the native
 * JSON bridge instead of the network. The operation is the last path segment
 * (which is exactly the native {@code op}); the request body is merged with it.
 * Bridge errors come back as a 400, so the client raises {@code ApiException}.
 *
 * <p>The body is handled as a {@link JsonObject} (not a map) so integer fields
 * stay integers on the wire.
 */
public final class BridgeInterceptor implements Interceptor {
    /** Runs a JSON request against the native bridge. */
    public interface Bridge {
        String exec(String request);
    }

    private static final MediaType JSON = MediaType.get("application/json");
    private static final java.util.Set<String> RAW_IO_OPS =
            java.util.Set.of(
                    "IO.read", "IO.readSync", "IO.readBuffer", "IO.readBufferSync",
                    "IO.readBlob", "IO.readBlobSync", "IO.write", "IO.writeSync",
                    "IO.writeBuffer", "IO.writeBufferSync", "IO.writeBlob", "IO.writeBlobSync",
                    "IO.append", "IO.appendSync", "IO.appendBuffer", "IO.appendBufferSync",
                    "IO.appendBlob", "IO.appendBlobSync", "IO.readStreamChunk",
                    "IO.readStreamChunkSync", "IO.writeStreamChunk", "IO.writeStreamChunkSync",
                    "IO.closeWriteStream", "IO.closeWriteStreamSync");
    private static volatile String filesystemContext = "native";
    private final Bridge bridge;

    public BridgeInterceptor(Bridge bridge) {
        this.bridge = bridge;
    }

    /** Selects the global filesystem context attached to bridge requests. */
    public static void setFilesystemContext(String filesystem) {
        filesystemContext = filesystem == null || filesystem.isBlank() ? "native" : filesystem;
    }

    /** Returns the global filesystem context attached to bridge requests. */
    public static String filesystemContext() {
        return filesystemContext;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        String path = request.url().encodedPath();
        String op = path.substring(path.lastIndexOf('/') + 1);

        JsonObject body = new JsonObject();
        if (request.body() != null) {
            Buffer buffer = new Buffer();
            request.body().writeTo(buffer);
            String json = buffer.readUtf8();
            if (!json.isBlank()) {
                JsonElement parsed = JsonParser.parseString(json);
                if (parsed.isJsonObject()) {
                    body = parsed.getAsJsonObject();
                }
            }
        }
        body.addProperty("op", op);
        if (!body.has("filesystem")) {
            body.addProperty("filesystem", filesystemContext);
        }

        String responseJson;
        if (RAW_IO_OPS.contains(op)) {
            java.io.ByteArrayOutputStream input = new java.io.ByteArrayOutputStream();
            JsonElement content = body.remove("content");
            if (content != null && content.isJsonArray()) {
                appendBytes(input, content.getAsJsonArray());
            }
            JsonElement buffer = body.remove("buffer");
            if (buffer != null && buffer.isJsonObject()) {
                JsonObject bufferObject = buffer.getAsJsonObject();
                JsonElement bufferContent = bufferObject.remove("content");
                if (bufferContent != null && bufferContent.isJsonArray()) {
                    appendBytes(input, bufferContent.getAsJsonArray());
                }
            }
            JsonElement blob = body.remove("blob");
            if (blob != null && blob.isJsonObject()) {
                JsonObject blobObject = blob.getAsJsonObject();
                JsonElement blobContent = blobObject.remove("content");
                if (blobContent != null && blobContent.isJsonArray()) {
                    appendBytes(input, blobContent.getAsJsonArray());
                }
                if (!body.has("mimeType") && blobObject.has("mimeType")) {
                    body.add("mimeType", blobObject.get("mimeType"));
                }
            }
            NativeBridge.BlobResult result = NativeBridge.execBlob(body.toString(), input.toByteArray());
            JsonObject meta = JsonParser.parseString(result.meta()).getAsJsonObject();
            if (op.contains("read")
                    || op.contains("write")
                    || op.startsWith("IO.closeWriteStream")) {
                JsonArray bytes = new JsonArray();
                for (byte value : result.bytes()) {
                    bytes.add(value & 0xff);
                }
                meta.add("content", bytes);
            }
            responseJson = meta.toString();
        } else {
            responseJson = bridge.exec(body.toString());
        }
        boolean error = isError(responseJson);

        return new Response.Builder()
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .code(error ? 400 : 200)
                .message(error ? "Bad Request" : "OK")
                .body(ResponseBody.create(responseJson, JSON))
                .build();
    }

    private static void appendBytes(java.io.ByteArrayOutputStream output, JsonArray values) {
        for (JsonElement value : values) {
            if (value != null && value.isJsonPrimitive()) {
                output.write(value.getAsInt() & 0xff);
            }
        }
    }

    private boolean isError(String responseJson) {
        try {
            JsonElement parsed = JsonParser.parseString(responseJson);
            return parsed.isJsonObject() && parsed.getAsJsonObject().has("error");
        } catch (RuntimeException ignored) {
            return false;
        }
    }
}
