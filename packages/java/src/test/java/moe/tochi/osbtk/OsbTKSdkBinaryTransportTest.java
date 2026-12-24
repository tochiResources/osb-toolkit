package moe.tochi.osbtk;

import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import moe.tochi.osbtk.bridge.Wire;
import org.junit.jupiter.api.Test;

public class OsbTKSdkBinaryTransportTest {
    @Test
    public void matchesCrossLanguageConformanceVector() {
        JsonObject value = new JsonObject();
        JsonArray array = new JsonArray();
        array.add(1);
        array.add("x");
        array.add(true);
        array.add(com.google.gson.JsonNull.INSTANCE);
        value.add("a", array);
        value.addProperty("b", -2);
        value.addProperty("c", 1.5);
        byte[] encoded = Wire.encode(value);
        assertEquals(
                "0903000000010000006108040000000301000000000000000601000000780200010000006203feffffffffffffff010000006305000000000000f83f",
                HexFormat.of().formatHex(encoded));
        assertNotNull(Wire.decode(encoded));
    }

    @Test
    public void rawClientPullsOperationFrames() {
        JsonObject request = new JsonObject();
        request.addProperty("op", "Engine.version");
        List<Wire.RawFrame> frames = new Wire.RawClient().call(request);
        Wire.RawFrame result = frames.stream().filter(frame -> frame.kind() == Wire.FRAME_RESULT).findFirst().orElseThrow();
        Map<?, ?> value = assertInstanceOf(Map.class, result.value());
        assertNotNull(value.get("version"));
    }

    @Test
    public void rawGeneratorIteratesFrames() {
        JsonObject request = new JsonObject();
        request.addProperty("op", "Engine.version");
        int count = 0;
        try (Wire.RawGenerator generator = new Wire.RawClient().open(request)) {
            while (generator.hasNext()) {
                generator.next();
                count++;
            }
        }
        assertTrue(count > 0);
    }

    @Test
    public void binaryWirePreservesByteFields() {
        JsonObject entry = new JsonObject();
        entry.addProperty("path", "a.txt");
        JsonArray bytes = new JsonArray();
        bytes.add(1);
        bytes.add(2);
        bytes.add(3);
        entry.add("bytes", bytes);
        JsonArray entries = new JsonArray();
        entries.add(entry);
        JsonObject request = new JsonObject();
        request.addProperty("op", "Project.pack");
        request.add("entries", entries);
        List<Wire.RawFrame> frames = new Wire.RawClient().call(request);
        Wire.RawFrame result = frames.stream().filter(frame -> frame.kind() == Wire.FRAME_RESULT).findFirst().orElseThrow();
        Map<?, ?> packed = assertInstanceOf(Map.class, result.value());
        byte[] packedBytes = assertInstanceOf(byte[].class, packed.get("bytes"));
        assertTrue(packedBytes.length > 0);

        JsonObject listRequest = new JsonObject();
        listRequest.addProperty("op", "Project.list");
        JsonArray requestBytes = new JsonArray();
        for (byte item : packedBytes) {
            requestBytes.add(item & 0xff);
        }
        listRequest.add("bytes", requestBytes);
        List<Wire.RawFrame> listedFrames = new Wire.RawClient().call(listRequest);
        Wire.RawFrame listedFrame =
                listedFrames.stream().filter(frame -> frame.kind() == Wire.FRAME_RESULT).findFirst().orElseThrow();
        Map<?, ?> listed = assertInstanceOf(Map.class, listedFrame.value());
        assertNotNull(listed.get("entries"));
    }
}
