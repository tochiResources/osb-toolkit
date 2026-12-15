package moe.tochi.osbtk;

import java.lang.foreign.MemorySegment;
import java.lang.ref.Cleaner;
import moe.tochi.osbtk.api.AudioAPI;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.LayerAPI;
import moe.tochi.osbtk.api.SpriteAPI;
import moe.tochi.osbtk.bridge.BridgeInterceptor;
import moe.tochi.osbtk.bridge.NativeBridge;
import moe.tochi.osbtk.model.OsbLayer;
import okhttp3.OkHttpClient;

/**
 * A live storyboard runtime bound to a native handle. Its clients are driven
 * through the bridge transport; {@link #close()} releases the native runtime (a
 * {@link Cleaner} frees it as a fallback if you forget).
 */
public final class OsbRuntime implements AutoCloseable {
    private static final Cleaner CLEANER = Cleaner.create();

    private final Cleaner.Cleanable cleanable;
    private final MemorySegment handle;
    private final moe.tochi.osbtk.client.runtime.OsbGenerator generator;
    private final LayerAPI layerApi;
    private final SpriteAPI sprite;
    private final moe.tochi.osbtk.client.runtime.Audio audio;
    private volatile boolean closed;

    public OsbRuntime() {
        this(640, 480);
    }

    public OsbRuntime(double width, double height) {
        MemorySegment handle = NativeBridge.runtimeNew(width, height);
        this.handle = handle;
        this.cleanable = CLEANER.register(this, new NativeState(handle));

        OkHttpClient httpClient =
                new OkHttpClient.Builder()
                        .addInterceptor(
                                new BridgeInterceptor(request -> NativeBridge.runtimeExec(handle, request)))
                        .build();
        ApiClient apiClient = new ApiClient(httpClient);
        apiClient.setBasePath("http://osbtk.invalid");
        this.generator = new moe.tochi.osbtk.client.runtime.OsbGenerator(new GeneratorAPI(apiClient));
        this.layerApi = new LayerAPI(apiClient);
        this.sprite = new SpriteAPI(apiClient);
        this.audio = new moe.tochi.osbtk.client.runtime.Audio(new AudioAPI(apiClient));
    }

    /** The OsbClient generator client bound to this runtime. */
    public moe.tochi.osbtk.client.runtime.OsbGenerator generator() {
        return generator;
    }

    /** The generated layer client bound to this runtime. */
    public LayerAPI layerApi() {
        return layerApi;
    }

    /** Resolves or creates a layer by name. */
    public osb.Layer getLayer(String name) throws ApiException {
        return getLayer(name, null);
    }

    /** Resolves or creates a layer by name with an optional osu! layer assignment. */
    public osb.Layer getLayer(String name, OsbLayer osbLayer) throws ApiException {
        int handle = osbLayer == null
                ? generator.getLayer(name)
                : generator.getLayer(name, osbLayer);
        return new osb.Layer(layerApi, sprite, name, handle);
    }

    /** Resolves a layer by index with an optional osu! layer filter. */
    public osb.Layer getLayer(int index) throws ApiException {
        return getLayer(index, null);
    }

    /** Resolves a layer by index with an optional osu! layer filter. */
    public osb.Layer getLayer(int index, OsbLayer osbLayer) throws ApiException {
        int handle = osbLayer == null
                ? generator.getLayer(index)
                : generator.getLayer(index, osbLayer);
        return new osb.Layer(layerApi, sprite, "", handle);
    }

    /** The generated sprite client bound to this runtime. */
    public SpriteAPI sprite() {
        return sprite;
    }

    /** The OsbClient audio client bound to this runtime. */
    public moe.tochi.osbtk.client.runtime.Audio audio() {
        return audio;
    }

    /** Starts a transaction: changes can be rolled back or committed. */
    public void beginTransaction() {
        transactionOp("Generator.beginTransaction");
    }

    /** Accepts the most recent transaction. */
    public boolean commitTransaction() {
        return transactionOp("Generator.commitTransaction").get("value").getAsBoolean();
    }

    /** Restores the storyboard to the most recent transaction's start. */
    public boolean rollbackTransaction() {
        return transactionOp("Generator.rollbackTransaction").get("value").getAsBoolean();
    }

    private com.google.gson.JsonObject transactionOp(String op) {
        String text = NativeBridge.runtimeExec(handle, "{\"op\":\"" + op + "\"}");
        com.google.gson.JsonObject json =
                com.google.gson.JsonParser.parseString(text).getAsJsonObject();
        if (json.has("error")) {
            throw new IllegalStateException(json.get("error").getAsString());
        }
        return json;
    }

    /** Whether {@link #close()} has released this runtime. */
    public boolean isClosed() {
        return closed;
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        cleanable.clean();
    }

    private static final class NativeState implements Runnable {
        private MemorySegment handle;

        NativeState(MemorySegment handle) {
            this.handle = handle;
        }

        @Override
        public void run() {
            if (handle != null) {
                NativeBridge.runtimeFree(handle);
                handle = null;
            }
        }
    }
}
