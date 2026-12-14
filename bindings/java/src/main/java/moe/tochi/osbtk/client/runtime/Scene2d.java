package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Scene2dAPI;
import moe.tochi.osbtk.model.Scene2dGenerateRequest;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.client.Scene2dGenerateOptions;
import java.util.List;

/**
 * The clean `Scene2d` client.
 */
public final class Scene2d {
    private final Scene2dAPI api;

    public Scene2d(Scene2dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Scene2d;
    }

    /**
     * A `Scene2d.generate` request: a plain 2D scene.
     *
     * @param input The 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public Storyboard generate(Scene2dInput input) throws ApiException {
        return generate(Scene2dGenerateOptions.builder().input(input).build());
    }

    /**
     * A `Scene2d.generate` request: a plain 2D scene.
     *
     * @param options A `Scene2d.generate` request: a plain 2D scene.
     *
     * @return The baked 2D storyboard
     */
    public Storyboard generate(Scene2dGenerateOptions options) throws ApiException {
        return api.generate(new Scene2dGenerateRequest()
            .input(options.input));
    }
}
