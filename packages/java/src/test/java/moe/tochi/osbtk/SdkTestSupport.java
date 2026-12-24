package moe.tochi.osbtk;

import java.util.Map;

import moe.tochi.osbtk.bridge.BridgeInterceptor;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.bridge.NativeBridge;
import okhttp3.OkHttpClient;

final class SdkTestSupport {
    static <T> T convertModel(Object value, Class<T> model) {
        return JSON.getGson().fromJson(JSON.getGson().toJson(value), model);
    }

    static final String OSU =
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                    + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                    + "[HitObjects]\n256,192,1000,1,0\n";

    private SdkTestSupport() {}

    static ApiClient statelessClient() {
        OkHttpClient httpClient =
                new OkHttpClient.Builder()
                        .addInterceptor(new BridgeInterceptor(NativeBridge::exec, NativeBridge::execBinary))
                        .build();
        ApiClient apiClient = new ApiClient(httpClient);
        apiClient.setBasePath("http://osbtk.invalid");
        return apiClient;
    }

    static Map<String, Object> clipWithStart(Map<String, Object> clip, double start) {
        return Map.of("start", start, "channel", clip.get("channel"));
    }

    static final class Pulse extends osb.Generator {
        @Override
        public Storyboard generate() throws ApiException {
            getLayer("Foreground").createSprite("sb/dot.png", OsbOrigin.CENTRE);
            return super.generate();
        }
    }
}
