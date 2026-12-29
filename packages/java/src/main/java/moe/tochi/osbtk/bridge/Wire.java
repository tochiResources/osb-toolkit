package moe.tochi.osbtk.bridge;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/** Binary wire value/frame codec matching the Rust bridge ({@code wire.rs}). */
public final class Wire {
    public static final int TAG_NULL = 0;
    public static final int TAG_FALSE = 1;
    public static final int TAG_TRUE = 2;
    public static final int TAG_I64 = 3;
    public static final int TAG_U64 = 4;
    public static final int TAG_F64 = 5;
    public static final int TAG_STR = 6;
    public static final int TAG_BYTES = 7;
    public static final int TAG_ARRAY = 8;
    public static final int TAG_MAP = 9;

    public static final int FRAME_RESULT = 0;
    public static final int FRAME_PROGRESS = 1;
    public static final int FRAME_ERROR = 2;
    public static final int FRAME_END = 3;

    private Wire() {}

    public static long opId(String name) {
        long hash = 0x811c9dc5L;
        for (byte value : name.getBytes(StandardCharsets.UTF_8)) {
            hash ^= value & 0xffL;
            hash = (hash * 0x01000193L) & 0xffffffffL;
        }
        return hash;
    }

    public static byte[] encode(JsonElement value) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        encodeElement(value, out);
        return out.toByteArray();
    }

    private static void writeU32(ByteArrayOutputStream out, long value) {
        out.write((int) (value & 0xff));
        out.write((int) ((value >>> 8) & 0xff));
        out.write((int) ((value >>> 16) & 0xff));
        out.write((int) ((value >>> 24) & 0xff));
    }

    private static void writeU64(ByteArrayOutputStream out, long value) {
        for (int index = 0; index < 8; index++) {
            out.write((int) ((value >>> (index * 8)) & 0xff));
        }
    }

    private static void writeString(ByteArrayOutputStream out, String value) {
        byte[] encoded = value.getBytes(StandardCharsets.UTF_8);
        writeU32(out, encoded.length);
        out.write(encoded, 0, encoded.length);
    }

    private static void encodeElement(JsonElement value, ByteArrayOutputStream out) {
        if (value == null || value.isJsonNull()) {
            out.write(TAG_NULL);
            return;
        }
        if (value.isJsonArray()) {
            JsonArray array = value.getAsJsonArray();
            out.write(TAG_ARRAY);
            writeU32(out, array.size());
            for (JsonElement item : array) {
                encodeElement(item, out);
            }
            return;
        }
        if (value.isJsonObject()) {
            JsonObject object = value.getAsJsonObject();
            out.write(TAG_MAP);
            writeU32(out, object.size());
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                writeString(out, entry.getKey());
                encodeElement(entry.getValue(), out);
            }
            return;
        }
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (primitive.isBoolean()) {
            out.write(primitive.getAsBoolean() ? TAG_TRUE : TAG_FALSE);
            return;
        }
        if (primitive.isNumber()) {
            String text = primitive.getAsString();
            if (text.indexOf('.') >= 0 || text.indexOf('e') >= 0 || text.indexOf('E') >= 0) {
                double number = primitive.getAsDouble();
                if (Double.isNaN(number) || Double.isInfinite(number)) {
                    out.write(TAG_NULL);
                } else {
                    out.write(TAG_F64);
                    writeU64(out, Double.doubleToRawLongBits(number));
                }
            } else {
                out.write(TAG_I64);
                writeU64(out, primitive.getAsLong());
            }
            return;
        }
        byte[] encoded = primitive.getAsString().getBytes(StandardCharsets.UTF_8);
        out.write(TAG_STR);
        writeU32(out, encoded.length);
        out.write(encoded, 0, encoded.length);
    }

    public record RawFrame(int kind, Object value) {}

    private static final class Reader {
        private final byte[] data;
        private int offset;

        Reader(byte[] data) {
            this.data = data;
        }

        int u8() {
            if (offset >= data.length) {
                throw new IllegalArgumentException("truncated wire value");
            }
            return data[offset++] & 0xff;
        }

        long u32() {
            long value = 0;
            for (int index = 0; index < 4; index++) {
                value |= (long) u8() << (index * 8);
            }
            return value;
        }

        long u64() {
            long value = 0;
            for (int index = 0; index < 8; index++) {
                value |= (long) u8() << (index * 8);
            }
            return value;
        }

        byte[] bytes(int length) {
            if (length < 0 || offset + length > data.length) {
                throw new IllegalArgumentException("truncated wire value");
            }
            byte[] result = new byte[length];
            System.arraycopy(data, offset, result, 0, length);
            offset += length;
            return result;
        }

        String string() {
            return new String(bytes(Math.toIntExact(u32())), StandardCharsets.UTF_8);
        }

        Object value() {
            int tag = u8();
            switch (tag) {
                case TAG_NULL:
                    return null;
                case TAG_FALSE:
                    return Boolean.FALSE;
                case TAG_TRUE:
                    return Boolean.TRUE;
                case TAG_I64:
                    return u64();
                case TAG_U64:
                    return u64();
                case TAG_F64:
                    return Double.longBitsToDouble(u64());
                case TAG_STR:
                    return string();
                case TAG_BYTES:
                    return bytes(Math.toIntExact(u32()));
                case TAG_ARRAY: {
                    int count = Math.toIntExact(u32());
                    List<Object> list = new ArrayList<>(count);
                    for (int index = 0; index < count; index++) {
                        list.add(value());
                    }
                    return list;
                }
                case TAG_MAP: {
                    int count = Math.toIntExact(u32());
                    Map<String, Object> map = new LinkedHashMap<>(count);
                    for (int index = 0; index < count; index++) {
                        String key = string();
                        map.put(key, value());
                    }
                    return map;
                }
                default:
                    throw new IllegalArgumentException("unknown wire value tag: " + tag);
            }
        }
    }

    public static Object decode(byte[] data) {
        return new Reader(data).value();
    }

    public static List<RawFrame> decodeFrames(byte[] data) {
        List<RawFrame> frames = new ArrayList<>();
        int offset = 0;
        while (offset < data.length) {
            if (offset + 5 > data.length) {
                throw new IllegalArgumentException("truncated wire frame header");
            }
            int kind = data[offset] & 0xff;
            long length = (data[offset + 1] & 0xffL)
                    | ((data[offset + 2] & 0xffL) << 8)
                    | ((data[offset + 3] & 0xffL) << 16)
                    | ((data[offset + 4] & 0xffL) << 24);
            int start = offset + 5;
            int end = start + Math.toIntExact(length);
            if (end > data.length) {
                throw new IllegalArgumentException("truncated wire frame payload");
            }
            byte[] payload = new byte[end - start];
            System.arraycopy(data, start, payload, 0, payload.length);
            frames.add(new RawFrame(kind, new Reader(payload).value()));
            offset = end;
        }
        return frames;
    }

    public static JsonElement toJson(Object value) {
        if (value == null) {
            return JsonNull.INSTANCE;
        }
        if (value instanceof byte[] bytes) {
            JsonArray array = new JsonArray();
            for (byte item : bytes) {
                array.add(item & 0xff);
            }
            return array;
        }
        if (value instanceof Map<?, ?> map) {
            JsonObject object = new JsonObject();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                object.add(String.valueOf(entry.getKey()), toJson(entry.getValue()));
            }
            return object;
        }
        if (value instanceof List<?> list) {
            JsonArray array = new JsonArray();
            for (Object item : list) {
                array.add(toJson(item));
            }
            return array;
        }
        if (value instanceof Boolean bool) {
            return new JsonPrimitive(bool);
        }
        if (value instanceof Number number) {
            return new JsonPrimitive(number);
        }
        return new JsonPrimitive(String.valueOf(value));
    }

    /** Pull generator over frames buffered in a native raw session. */
    public static final class RawGenerator implements Iterable<RawFrame>, java.util.Iterator<RawFrame>, AutoCloseable {
        private Integer session;
        private RawFrame pending;
        private boolean finished;

        private RawGenerator(int session) {
            this.session = session;
        }

        public static RawGenerator open(JsonObject request) {
            byte[] response = NativeBridge.callOpen(Wire.encode(request));
            for (RawFrame frame : Wire.decodeFrames(response)) {
                if (frame.kind() == FRAME_ERROR) {
                    throw new IllegalStateException(errorMessage(frame.value()));
                }
                if (frame.kind() != FRAME_RESULT) {
                    continue;
                }
                if (frame.value() instanceof Map<?, ?> map) {
                    Object error = map.get("error");
                    if (error instanceof String message) {
                        throw new IllegalStateException(message);
                    }
                    Object session = map.get("session");
                    if (session instanceof Number number) {
                        return new RawGenerator(number.intValue());
                    }
                }
                throw new IllegalStateException("raw session open returned no session id");
            }
            throw new IllegalStateException("raw session open returned no result frame");
        }

        private static String errorMessage(Object value) {
            if (value instanceof Map<?, ?> map && map.get("error") instanceof String message) {
                return message;
            }
            return value == null ? "binary bridge operation failed" : String.valueOf(value);
        }

        @Override
        public boolean hasNext() {
            if (pending != null) {
                return true;
            }
            if (finished || session == null) {
                return false;
            }
            byte[] data = NativeBridge.callNext(session);
            if (data.length == 0) {
                close();
                return false;
            }
            List<RawFrame> frames = Wire.decodeFrames(data);
            if (frames.isEmpty() || frames.get(0).kind() == FRAME_END) {
                close();
                return false;
            }
            pending = frames.get(0);
            if (pending.kind() == FRAME_RESULT || pending.kind() == FRAME_ERROR) {
                release();
            }
            return true;
        }

        @Override
        public RawFrame next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            RawFrame frame = pending;
            pending = null;
            return frame;
        }

        private void release() {
            finished = true;
            Integer current = session;
            session = null;
            if (current != null) {
                try {
                    NativeBridge.callClose(current);
                } catch (RuntimeException ignored) {
                    // best-effort session release
                }
            }
        }

        @Override
        public void close() {
            release();
        }

        @Override
        public java.util.Iterator<RawFrame> iterator() {
            return this;
        }
    }

    /** Raw binary client: operations return frame generators/lists. */
    public static final class RawClient {
        private final JsonObject base;

        public RawClient() {
            this(new JsonObject());
        }

        public RawClient(JsonObject baseRequest) {
            this.base = baseRequest == null ? new JsonObject() : baseRequest.deepCopy();
        }

        private JsonObject merged(JsonObject request) {
            JsonObject merged = base.deepCopy();
            for (Map.Entry<String, JsonElement> entry : request.entrySet()) {
                merged.add(entry.getKey(), entry.getValue().deepCopy());
            }
            if (!merged.has("filesystem")) {
                merged.addProperty("filesystem", BridgeInterceptor.filesystemContext());
            }
            if (merged.has("op")) {
                JsonElement opValue = merged.remove("op");
                if (opValue.isJsonPrimitive() && opValue.getAsJsonPrimitive().isString()) {
                    String op = opValue.getAsString();
                    if (op.startsWith("call.")) {
                        merged.addProperty("op", op);
                    } else {
                        merged.addProperty("opId", Wire.opId(op));
                    }
                }
            }
            return merged;
        }

        public RawGenerator open(JsonObject request) {
            return RawGenerator.open(merged(request));
        }

        public List<RawFrame> call(JsonObject request) {
            List<RawFrame> frames = new ArrayList<>();
            try (RawGenerator generator = open(request)) {
                while (generator.hasNext()) {
                    frames.add(generator.next());
                }
            }
            return frames;
        }
    }
}
