package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.OriginAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The clean `Origin` client.
 */
public final class Origin {
    private final OriginAPI api;

    public Origin(OriginAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Origin;
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The origin helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The origin helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * A motion-graphics helper call: a helper `name` plus its input.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The origin helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }
}
