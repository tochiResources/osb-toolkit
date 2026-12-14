package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Scene3dAPI;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Scene3dGenerateRequest;
import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.client.Scene3dGenerateOptions;
import java.util.List;

/**
 * The clean `Scene3d` client.
 */
public final class Scene3d {
    private final Scene3dAPI api;

    public Scene3d(Scene3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Scene3d;
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param input The 3D scene.
     *
     * @return Baked command spans
     */
    public BakedStoryboard generate(Scene3dInput input) throws ApiException {
        return generate(Scene3dGenerateOptions.builder().input(input).build());
    }

    /**
     * A `Scene3d.generate` request: a plain 3D scene.
     *
     * @param options A `Scene3d.generate` request: a plain 3D scene.
     *
     * @return Baked command spans
     */
    public BakedStoryboard generate(Scene3dGenerateOptions options) throws ApiException {
        return api.generate(new Scene3dGenerateRequest()
            .input(options.input));
    }
}
