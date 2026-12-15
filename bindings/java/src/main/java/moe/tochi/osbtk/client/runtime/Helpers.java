package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.HelpersAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.StoryboardCommand;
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
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The transformed command list
     */
    public List<moe.tochi.osbtk.model.StoryboardCommand> commands(String name) throws ApiException {
        return commands(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The transformed command list
     */
    public List<moe.tochi.osbtk.model.StoryboardCommand> commands(String name, Object input) throws ApiException {
        return commands(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The transformed command list
     */
    public List<moe.tochi.osbtk.model.StoryboardCommand> commands(HelperOptions options) throws ApiException {
        return api.commands(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public Object keyframes(String name) throws ApiException {
        return keyframes(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public Object keyframes(String name, Object input) throws ApiException {
        return keyframes(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public Object keyframes(HelperOptions options) throws ApiException {
        return api.keyframes(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }
}
