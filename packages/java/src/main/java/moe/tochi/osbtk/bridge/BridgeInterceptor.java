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

    /** Runs a binary wire request against the native bridge. */
    public interface BinaryBridge {
        byte[] exec(byte[] request);
    }

    private static final MediaType JSON = MediaType.get("application/json");
    private static final MediaType WIRE = MediaType.get("application/x-osbtk-wire");
    private static volatile String filesystemContext = "native";
    private final Bridge bridge;
    private final BinaryBridge binaryBridge;

    public BridgeInterceptor(Bridge bridge) {
        this(bridge, null);
    }

    public BridgeInterceptor(Bridge bridge, BinaryBridge binaryBridge) {
        this.bridge = bridge;
        this.binaryBridge = binaryBridge;
    }

    /** Whether an IO operation carries raw bytes outside the JSON metadata. */
    public static boolean isRawIoOp(String operation) {
        return switch (operation) {
            case "IO.read",
                    "IO.readSync",
                    "IO.readBuffer",
                    "IO.readBufferSync",
                    "IO.readBlob",
                    "IO.readBlobSync",
                    "IO.write",
                    "IO.writeSync",
                    "IO.writeBuffer",
                    "IO.writeBufferSync",
                    "IO.writeBlob",
                    "IO.writeBlobSync",
                    "IO.append",
                    "IO.appendSync",
                    "IO.appendBuffer",
                    "IO.appendBufferSync",
                    "IO.appendBlob",
                    "IO.appendBlobSync",
                    "IO.readStreamChunk",
                    "IO.readStreamChunkSync",
                    "IO.writeStreamChunk",
                    "IO.writeStreamChunkSync",
                    "IO.closeWriteStream",
                    "IO.closeWriteStreamSync" -> true;
            default -> false;
        };
    }

    /** Selects the global filesystem context attached to bridge requests. */
    public static void setFilesystemContext(String filesystem) {
        filesystemContext = filesystem == null || filesystem.isBlank() ? "native" : filesystem;
    }

    /** Returns the global filesystem context attached to bridge requests. */
    public static String filesystemContext() {
        return filesystemContext;
    }

    /** Whether this interceptor has a binary frame transport configured. */
    public boolean supportsBinary() {
        return binaryBridge != null;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        String path = request.url().encodedPath();
        String op = path.substring(path.lastIndexOf('/') + 1);

        if (binaryBridge != null
                && request.body() != null
                && WIRE.equals(request.body().contentType())) {
            Buffer wireBuffer = new Buffer();
            request.body().writeTo(wireBuffer);
            byte[] framed = binaryBridge.exec(wireBuffer.readByteArray());
            String responseJson = decodeBinaryResponse(framed).toString();
            boolean error = isError(responseJson);
            return new Response.Builder()
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .code(error ? 400 : 200)
                    .message(error ? "Bad Request" : "OK")
                    .body(ResponseBody.create(responseJson, JSON))
                    .build();
        }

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
        if (binaryBridge != null) {
            byte[] encoded = Wire.encode(body);
            byte[] framed = binaryBridge.exec(encoded);
            responseJson = decodeBinaryResponse(framed).toString();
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

    private static JsonElement decodeBinaryResponse(byte[] framed) {
        for (Wire.RawFrame frame : Wire.decodeFrames(framed)) {
            if (frame.kind() == Wire.FRAME_ERROR) {
                JsonObject error = new JsonObject();
                Object value = frame.value();
                if (value instanceof java.util.Map<?, ?> map && map.get("error") instanceof String message) {
                    error.addProperty("error", message);
                } else {
                    error.addProperty("error", "binary bridge operation failed");
                }
                return error;
            }
            if (frame.kind() == Wire.FRAME_RESULT) {
                JsonElement value = Wire.toJson(frame.value());
                return value == null || value.isJsonNull() ? new JsonObject() : value;
            }
        }
        JsonObject error = new JsonObject();
        error.addProperty("error", "binary bridge operation returned no result frame");
        return error;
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
