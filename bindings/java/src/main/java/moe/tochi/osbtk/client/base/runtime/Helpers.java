package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.HelpersAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;

/**
 * The abstract OsbClient `Helpers` base client.
 */
public abstract class Helpers implements AutoCloseable {
    private final HelpersAPI api;

    /**
     * Creates a Helpers base client.
     *
     * @param api the Helpers API
     */
    protected Helpers(HelpersAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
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
