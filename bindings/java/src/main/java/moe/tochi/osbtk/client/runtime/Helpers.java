package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.HelpersAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The OsbClient `Helpers` client.
 */
public final class Helpers {
    private final HelpersAPI api;

    /**
     * Creates a Helpers OsbClient.
     *
     * @param api the Helpers API
     */
    public Helpers(HelpersAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Helpers` client.
     *
     * @param value the value to test
     * @return true when the value is a `Helpers` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Helpers;
    }

    /**
     * The shared motion-graphics helper's result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The shared motion-graphics helper's result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * The shared motion-graphics helper's result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The shared motion-graphics helper's result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * The shared motion-graphics helper's result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The shared motion-graphics helper's result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * The helper's result (a command list or scalar)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The helper's result (a command list or scalar)
     */
    public Object commands(String name) throws ApiException {
        return commands(HelperOptions.builder().name(name).build());
    }

    /**
     * The helper's result (a command list or scalar)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The helper's result (a command list or scalar)
     */
    public Object commands(String name, Object input) throws ApiException {
        return commands(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * The helper's result (a command list or scalar)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The helper's result (a command list or scalar)
     */
    public Object commands(HelperOptions options) throws ApiException {
        return api.commands(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The helper's result (a keyframe channel or vectors)
     */
    public Object keyframes(String name) throws ApiException {
        return keyframes(HelperOptions.builder().name(name).build());
    }

    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The helper's result (a keyframe channel or vectors)
     */
    public Object keyframes(String name, Object input) throws ApiException {
        return keyframes(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * The helper's result (a keyframe channel or vectors)
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The helper's result (a keyframe channel or vectors)
     */
    public Object keyframes(HelperOptions options) throws ApiException {
        return api.keyframes(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }
}
