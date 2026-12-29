package moe.tochi.osbtk.bridge;

import java.io.IOException;
import java.io.InputStream;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;

/**
 * The native bridge: loads the {@code osb-native} cdylib and calls the C ABI
 * ({@code osbtk_exec} / {@code osbtk_runtime_exec}) with the Foreign Function &amp;
 * Memory API, so no JNI glue is required.
 */
public final class NativeBridge {
    private static final Linker LINKER = Linker.nativeLinker();
    private static final SymbolLookup LOOKUP;
    private static final MethodHandle VERSION;
    private static final MethodHandle EXEC;
    private static final MethodHandle EXEC_BINARY;
    private static final MethodHandle CALL_OPEN;
    private static final MethodHandle CALL_NEXT;
    private static final MethodHandle CALL_CLOSE;
    private static final MethodHandle EXEC_BLOB;
    private static final MethodHandle BYTES_FREE;
    private static final MethodHandle STRING_FREE;
    private static final MethodHandle RUNTIME_NEW;
    private static final MethodHandle RUNTIME_FREE;
    private static final MethodHandle RUNTIME_EXEC;
    private static final MethodHandle RUNTIME_EXEC_BINARY;

    static {
        String library = findLibrary();
        if (library != null) {
            System.load(library);
        } else {
            try {
                System.loadLibrary("osb_native");
            } catch (UnsatisfiedLinkError error) {
                throw new IllegalStateException(
                        "osbtk: osb_native shared library not found; build with `cargo build -p osb-native`, "
                                + "bundle it under moe/tochi/osbtk/native/<platform>/ in the JAR, or set OSBTK_NATIVE_LIB",
                        error);
            }
        }
        LOOKUP = SymbolLookup.loaderLookup();
        VERSION = downcall("osbtk_version", FunctionDescriptor.of(ValueLayout.ADDRESS));
        EXEC = downcall("osbtk_exec", FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS));
        EXEC_BINARY =
                downcall(
                        "osbtk_exec_binary",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.JAVA_LONG,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
        CALL_OPEN =
                downcall(
                        "osbtk_call_open",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.JAVA_LONG,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
        CALL_NEXT =
                downcall(
                        "osbtk_call_next",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
        CALL_CLOSE =
                downcall(
                        "osbtk_call_close",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
        EXEC_BLOB =
                downcall(
                        "osbtk_exec_blob",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS,
                                ValueLayout.JAVA_LONG,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
        BYTES_FREE =
                downcall(
                        "osbtk_bytes_free",
                        FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.JAVA_LONG));
        STRING_FREE = downcall("osbtk_string_free", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
        RUNTIME_NEW =
                downcall(
                        "osbtk_runtime_new",
                        FunctionDescriptor.of(
                                ValueLayout.ADDRESS, ValueLayout.JAVA_DOUBLE, ValueLayout.JAVA_DOUBLE));
        RUNTIME_FREE = downcall("osbtk_runtime_free", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS));
        RUNTIME_EXEC =
                downcall(
                        "osbtk_runtime_exec",
                        FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS));
        RUNTIME_EXEC_BINARY =
                downcall(
                        "osbtk_runtime_exec_binary",
                        FunctionDescriptor.of(
                                ValueLayout.JAVA_INT,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS,
                                ValueLayout.JAVA_LONG,
                                ValueLayout.ADDRESS,
                                ValueLayout.ADDRESS));
    }

    private NativeBridge() {}

    /** The runtime version string. */
    public static String version() {
        try {
            return take((MemorySegment) VERSION.invoke());
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /** Runs a stateless JSON request against the bridge. */
    public static String exec(String request) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment argument = arena.allocateFrom(request);
            return take((MemorySegment) EXEC.invoke(argument));
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /** Runs a stateless binary wire request and returns framed response bytes. */
    public static byte[] execBinary(byte[] request) {
        return binaryCall(EXEC_BINARY, request);
    }

    /** Opens a raw pull session for a binary wire request. */
    public static byte[] callOpen(byte[] request) {
        return binaryCall(CALL_OPEN, request);
    }

    /** Pulls the next frame from a raw session. */
    public static byte[] callNext(int session) {
        return sessionCall(CALL_NEXT, session);
    }

    /** Releases a raw session. */
    public static byte[] callClose(int session) {
        return sessionCall(CALL_CLOSE, session);
    }

    private static byte[] binaryCall(MethodHandle function, byte[] request) {
        byte[] payload = request == null ? new byte[0] : request;
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment input = arena.allocate(Math.max(payload.length, 1));
            if (payload.length > 0) {
                MemorySegment.copy(payload, 0, input, ValueLayout.JAVA_BYTE, 0, payload.length);
            }
            MemorySegment outData = arena.allocate(ValueLayout.ADDRESS);
            MemorySegment outLen = arena.allocate(ValueLayout.JAVA_LONG);
            function.invoke(input, (long) payload.length, outData, outLen);
            return takeBytes(outData, outLen);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    private static byte[] sessionCall(MethodHandle function, int session) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment outData = arena.allocate(ValueLayout.ADDRESS);
            MemorySegment outLen = arena.allocate(ValueLayout.JAVA_LONG);
            function.invoke(session, outData, outLen);
            return takeBytes(outData, outLen);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    private static byte[] takeBytes(MemorySegment outData, MemorySegment outLen) throws Throwable {
        MemorySegment pointer = outData.get(ValueLayout.ADDRESS, 0);
        long length = outLen.get(ValueLayout.JAVA_LONG, 0);
        byte[] bytes = new byte[(int) Math.max(length, 0)];
        if (pointer != null && !pointer.equals(MemorySegment.NULL) && length > 0) {
            try {
                MemorySegment.copy(pointer.reinterpret(length), ValueLayout.JAVA_BYTE, 0, bytes, 0, (int) length);
            } finally {
                BYTES_FREE.invoke(pointer, length);
            }
        }
        return bytes;
    }

    /** The metadata JSON and raw payload bytes of a byte-carrying request. */
    public record BlobResult(String meta, byte[] bytes) {}

    /** Runs a byte-carrying IO request over the raw in-process transport. */
    public static BlobResult execBlob(String request, byte[] input) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment argument = arena.allocateFrom(request);
            byte[] payload = input == null ? new byte[0] : input;
            MemorySegment inputSegment = arena.allocate(Math.max(payload.length, 1));
            if (payload.length > 0) {
                MemorySegment.copy(payload, 0, inputSegment, ValueLayout.JAVA_BYTE, 0, payload.length);
            }
            MemorySegment outJson = arena.allocate(ValueLayout.ADDRESS);
            MemorySegment outData = arena.allocate(ValueLayout.ADDRESS);
            MemorySegment outLen = arena.allocate(ValueLayout.JAVA_LONG);
            EXEC_BLOB.invoke(
                    argument,
                    inputSegment,
                    (long) payload.length,
                    outJson,
                    outData,
                    outLen);
            MemorySegment jsonPointer = outJson.get(ValueLayout.ADDRESS, 0);
            String meta = take(jsonPointer);
            MemorySegment dataPointer = outData.get(ValueLayout.ADDRESS, 0);
            long length = outLen.get(ValueLayout.JAVA_LONG, 0);
            byte[] bytes = new byte[(int) Math.max(length, 0)];
            if (dataPointer != null && !dataPointer.equals(MemorySegment.NULL) && length > 0) {
                try {
                    MemorySegment.copy(dataPointer.reinterpret(length), ValueLayout.JAVA_BYTE, 0, bytes, 0, (int) length);
                } finally {
                    BYTES_FREE.invoke(dataPointer, length);
                }
            }
            return new BlobResult(meta, bytes);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /** Creates a runtime handle (storyboard + context). */
    public static MemorySegment runtimeNew(double width, double height) {
        try {
            return (MemorySegment) RUNTIME_NEW.invoke(width, height);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /** Releases a runtime handle. */
    public static void runtimeFree(MemorySegment handle) {
        try {
            RUNTIME_FREE.invoke(handle);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /** Runs a JSON request against a runtime handle. */
    public static String runtimeExec(MemorySegment handle, String request) {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment argument = arena.allocateFrom(request);
            return take((MemorySegment) RUNTIME_EXEC.invoke(handle, argument));
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    /**
     * Runs a binary wire request against a runtime handle and returns framed
     * response bytes. Operations the runtime does not handle itself skip its
     * JSON value tree.
     */
    public static byte[] runtimeExecBinary(MemorySegment handle, byte[] request) {
        byte[] payload = request == null ? new byte[0] : request;
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment input = arena.allocate(Math.max(payload.length, 1));
            if (payload.length > 0) {
                MemorySegment.copy(payload, 0, input, ValueLayout.JAVA_BYTE, 0, payload.length);
            }
            MemorySegment outData = arena.allocate(ValueLayout.ADDRESS);
            MemorySegment outLen = arena.allocate(ValueLayout.JAVA_LONG);
            RUNTIME_EXEC_BINARY.invoke(handle, input, (long) payload.length, outData, outLen);
            return takeBytes(outData, outLen);
        } catch (Throwable error) {
            throw new IllegalStateException(error);
        }
    }

    private static MethodHandle downcall(String name, FunctionDescriptor descriptor) {
        MemorySegment address =
                LOOKUP.find(name).orElseThrow(() -> new IllegalStateException("osbtk: missing symbol " + name));
        return LINKER.downcallHandle(address, descriptor);
    }

    private static String take(MemorySegment result) throws Throwable {
        if (result.equals(MemorySegment.NULL)) {
            return "";
        }
        String text = result.reinterpret(Long.MAX_VALUE).getString(0);
        STRING_FREE.invoke(result);
        return text;
    }

    private static String findLibrary() {
        String override = System.getenv("OSBTK_NATIVE_LIB");
        if (override == null || override.isBlank()) {
            override = System.getProperty("osbtk.native.lib");
        }
        if (override != null && !override.isBlank() && Files.isRegularFile(Path.of(override))) {
            return override;
        }
        List<String> names =
                System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")
                        ? List.of("osb_native.dll")
                        : List.of("libosb_native.dylib", "libosb_native.so");
        Path directory = Path.of("").toAbsolutePath();
        for (int depth = 0; depth < 8 && directory != null; depth++) {
            for (String name : names) {
                for (String profile : new String[] {"debug", "release"}) {
                    Path candidate = directory.resolve("target").resolve(profile).resolve(name);
                    if (Files.isRegularFile(candidate)) {
                        return candidate.toString();
                    }
                }
            }
            directory = directory.getParent();
        }
        String platformTag = platformTag();
        for (String name : names) {
            for (String resource :
                    new String[] {
                        "/moe/tochi/osbtk/native/" + platformTag + "/" + name,
                        "/moe/tochi/osbtk/native/" + name
                    }) {
                String extracted = extractResource(resource, name);
                if (extracted != null) {
                    return extracted;
                }
            }
        }
        return null;
    }

    private static String platformTag() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String osTag = os.contains("win") ? "windows" : os.contains("mac") ? "macos" : "linux";
        // `os.arch` is the JVM's architecture, so a 32-bit JVM on a 64-bit OS
        // reports its own (32-bit) arch.
        String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        String archTag =
                switch (arch) {
                    case "amd64", "x86_64" -> "x64";
                    case "x86", "i386", "i486", "i586", "i686" -> "x86";
                    case "aarch64", "arm64" -> "arm64";
                    case "arm", "armv7", "armv7l", "armhf" -> "arm";
                    default -> arch;
                };
        return osTag + "-" + archTag;
    }

    private static String extractResource(String resource, String name) {
        try (InputStream stream = NativeBridge.class.getResourceAsStream(resource)) {
            if (stream == null) {
                return null;
            }
            Path directory = Files.createTempDirectory("osbtk-native-");
            Path target = directory.resolve(name);
            Files.copy(stream, target, StandardCopyOption.REPLACE_EXISTING);
            target.toFile().deleteOnExit();
            directory.toFile().deleteOnExit();
            return target.toAbsolutePath().toString();
        } catch (IOException error) {
            throw new IllegalStateException("osbtk: failed to extract " + resource, error);
        }
    }
}
